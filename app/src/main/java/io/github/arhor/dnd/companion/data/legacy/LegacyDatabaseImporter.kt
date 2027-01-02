package io.github.arhor.dnd.companion.data.legacy

import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteException
import androidx.room.withTransaction
import dagger.hilt.android.qualifiers.ApplicationContext
import io.github.arhor.dnd.companion.data.local.database.CharacterDatabase
import io.github.arhor.dnd.companion.data.local.database.entity.CharacterBackupEntity
import io.github.arhor.dnd.companion.data.local.database.entity.CharacterEntity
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
        if (preferences.getBoolean(KEY_IMPORTED, false)) {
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
        } catch (_: SQLiteException) {
            return
        }

        val characters: List<CharacterSnapshot>
        val backups: List<LegacyBackup>
        val selection: Int?
        try {
            characters = readCharacters(legacyDatabase)
            backups = readBackups(legacyDatabase)
            selection = readSelection(legacyDatabase)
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
        try {
            database.rawQuery(
                "SELECT characterNumber FROM characterlist WHERE dataId = 1",
                null,
            ).use { cursor ->
                if (cursor.moveToFirst() && !cursor.isNull(0)) {
                    return cursor.getString(0)?.toIntOrNull()
                }
            }
        } catch (_: SQLiteException) {
            return null
        }
        return null
    }

    private fun <T> readRows(
        database: SQLiteDatabase,
        table: String,
        mapper: (Cursor) -> T,
    ): List<T> {
        val rows = mutableListOf<T>()
        try {
            database.rawQuery("SELECT * FROM $table ORDER BY dataId ASC", null).use { cursor ->
                while (cursor.moveToNext()) {
                    rows.add(mapper(cursor))
                }
            }
        } catch (_: SQLiteException) {
            return emptyList()
        }
        return rows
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
        const val LEGACY_DATABASE_NAME = "charactersheetdata.db"
        const val PREFERENCES_NAME = "FifthEditionCharacterSheetPreferences"
        const val KEY_IMPORTED = "legacyDatabaseImported"
    }
}
