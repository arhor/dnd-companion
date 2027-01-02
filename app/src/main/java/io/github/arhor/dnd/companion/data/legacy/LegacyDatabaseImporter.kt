package io.github.arhor.dnd.companion.data.legacy

import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteException
import android.util.Log
import androidx.room.withTransaction
import dagger.hilt.android.qualifiers.ApplicationContext
import io.github.arhor.dnd.companion.data.local.database.CharacterDatabase
import io.github.arhor.dnd.companion.data.local.database.entity.CharacterBackupEntity
import io.github.arhor.dnd.companion.data.local.database.entity.CharacterEntity
import io.github.arhor.dnd.companion.data.local.database.entity.LegacyImportStateEntity
import io.github.arhor.dnd.companion.data.local.database.model.CharacterSnapshot
import kotlinx.coroutines.runBlocking
import java.io.File
import java.time.Clock
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LegacyDatabaseImporter @Inject constructor(
    @ApplicationContext private val context: Context,
    private val selectionStore: CharacterSelectionStore,
    private val clock: Clock,
) {
    private val preferences = context.getSharedPreferences(
        PREFERENCES_NAME,
        Context.MODE_PRIVATE,
    )

    fun importIfNeeded(database: CharacterDatabase) {
        val importStateDao = database.legacyImportStateDao()
        val existingState = runBlocking { importStateDao.get() }
        if (existingState != null) {
            if (selectionStore.selectedCharacterIndex == null) {
                selectionStore.selectedCharacterIndex = existingState.selectedCharacterIndex
            }
            archiveLegacyDatabaseIfPresent()
            return
        }
        if (preferences.getBoolean(KEY_IMPORTED, false)) {
            archiveLegacyDatabaseIfPresent()
            return
        }
        val legacyFile = context.getDatabasePath(LEGACY_DATABASE_NAME)
        if (!legacyFile.exists()) {
            return
        }

        val legacyDatabase = try {
            SQLiteDatabase.openDatabase(
                legacyFile.path,
                null,
                SQLiteDatabase.OPEN_READONLY,
            )
        } catch (exception: SQLiteException) {
            Log.w(TAG, "Failed to open legacy database; leaving it untouched", exception)
            return
        }

        val characters: List<CharacterSnapshot>
        val backups: List<LegacyBackup>
        val selection: Int?
        try {
            characters = readCharacters(legacyDatabase)
            backups = readBackups(legacyDatabase)
            selection = readSelection(legacyDatabase)
        } catch (exception: Exception) {
            Log.w(TAG, "Failed to read legacy database; leaving it untouched", exception)
            return
        } finally {
            legacyDatabase.close()
        }

        val now = clock.millis()
        runBlocking {
            database.withTransaction {
                val characterDao = database.characterDao()
                characters.forEach { snapshot ->
                    characterDao.insert(
                        CharacterEntity(
                            name = snapshot.characterName(),
                            levelText = snapshot.levelText(),
                            state = snapshot,
                            createdAt = now,
                            updatedAt = now,
                        ),
                    )
                }

                val backupDao = database.characterBackupDao()
                backups.forEach { backup ->
                    backupDao.insert(
                        CharacterBackupEntity(
                            name = backup.snapshot.characterName(),
                            levelText = backup.snapshot.levelText(),
                            createdAt = backup.createdAt,
                            state = backup.snapshot,
                        ),
                    )
                }
                importStateDao.upsert(
                    LegacyImportStateEntity(selectedCharacterIndex = selection),
                )
            }
        }

        selectionStore.selectedCharacterIndex = selection
        preferences.edit().putBoolean(KEY_IMPORTED, true).commit()
        archiveLegacyDatabase(legacyFile)
    }

    private fun readCharacters(database: SQLiteDatabase): List<CharacterSnapshot> =
        readRows(database, "characterdata") { cursor ->
            LegacyCharacterSnapshotReader.toSnapshot { column -> cursor.string(column) }
        }

    private fun readBackups(database: SQLiteDatabase): List<LegacyBackup> =
        readRows(database, "characterbackups") { cursor ->
            LegacyBackup(
                snapshot = LegacyCharacterSnapshotReader.toSnapshot { column -> cursor.string(column) },
                createdAt = LegacyCharacterSnapshotReader.timestampToMillis(cursor.string("timestamp")),
            )
        }

    private fun readSelection(database: SQLiteDatabase): Int? {
        if (!tableExists(database, "characterlist")) {
            return null
        }
        database.rawQuery(
            "SELECT characterNumber FROM characterlist WHERE dataId = 1",
            null,
        ).use { cursor ->
            if (cursor.moveToFirst() && !cursor.isNull(0)) {
                return cursor.getString(0)?.toIntOrNull()
            }
        }
        return null
    }

    private fun <T> readRows(
        database: SQLiteDatabase,
        table: String,
        mapper: (Cursor) -> T,
    ): List<T> {
        if (!tableExists(database, table)) {
            return emptyList()
        }
        val rows = mutableListOf<T>()
        database.rawQuery("SELECT * FROM $table ORDER BY dataId ASC", null).use { cursor ->
            while (cursor.moveToNext()) {
                rows.add(mapper(cursor))
            }
        }
        return rows
    }

    private fun tableExists(database: SQLiteDatabase, table: String): Boolean =
        database.rawQuery(
            "SELECT 1 FROM sqlite_master WHERE type = 'table' AND name = ?",
            arrayOf(table),
        ).use { cursor -> cursor.moveToFirst() }

    private fun archiveLegacyDatabaseIfPresent() {
        val legacyFile = context.getDatabasePath(LEGACY_DATABASE_NAME)
        if (legacyFile.exists()) {
            archiveLegacyDatabase(legacyFile)
        }
    }

    private fun archiveLegacyDatabase(legacyFile: File) {
        val archivedFile = File(legacyFile.parentFile, "${legacyFile.name}.migrated")
        if (archivedFile.exists()) {
            archivedFile.delete()
        }
        if (legacyFile.renameTo(archivedFile)) {
            File("${legacyFile.path}-wal").delete()
            File("${legacyFile.path}-shm").delete()
        }
    }

    private fun Cursor.string(column: String): String? {
        val index = getColumnIndex(column)
        return if (index >= 0 && !isNull(index)) getString(index) else null
    }

    private data class LegacyBackup(
        val snapshot: CharacterSnapshot,
        val createdAt: Long,
    )

    private companion object {
        const val TAG = "LegacyDatabaseImporter"
        const val LEGACY_DATABASE_NAME = "charactersheetdata.db"
        const val PREFERENCES_NAME = "FifthEditionCharacterSheetPreferences"
        const val KEY_IMPORTED = "legacyDatabaseImported"
    }
}
