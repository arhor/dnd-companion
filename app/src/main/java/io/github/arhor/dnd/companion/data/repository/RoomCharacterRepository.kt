package io.github.arhor.dnd.companion.data.repository

import io.github.arhor.dnd.companion.data.local.database.dao.CharacterBackupDao
import io.github.arhor.dnd.companion.data.local.database.dao.CharacterDao
import io.github.arhor.dnd.companion.data.local.database.entity.CharacterBackupEntity
import io.github.arhor.dnd.companion.data.local.database.entity.CharacterEntity
import io.github.arhor.dnd.companion.data.local.database.model.BackupSummary
import io.github.arhor.dnd.companion.data.local.database.model.CharacterSnapshot
import io.github.arhor.dnd.companion.data.local.database.model.CharacterSummary
import kotlinx.coroutines.flow.Flow
import java.time.Clock
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RoomCharacterRepository @Inject constructor(
    private val characterDao: CharacterDao,
    private val characterBackupDao: CharacterBackupDao,
    private val clock: Clock,
) {
    fun observeCharacters(): Flow<List<CharacterSummary>> = characterDao.observeSummaries()

    fun observeBackups(): Flow<List<BackupSummary>> = characterBackupDao.observeSummaries()

    suspend fun getCharacterSummaries(): List<CharacterSummary> = characterDao.getSummaries()

    suspend fun getCharacterIds(): List<Long> = characterDao.getAllIds()

    suspend fun getCharacter(id: Long): CharacterSnapshot? = characterDao.getById(id)?.state

    suspend fun createCharacter(
        snapshot: CharacterSnapshot,
        name: String,
        levelText: String,
    ): Long {
        val now = clock.millis()
        return characterDao.insert(
            CharacterEntity(
                name = name,
                levelText = levelText,
                state = snapshot,
                createdAt = now,
                updatedAt = now,
            ),
        )
    }

    suspend fun updateCharacter(
        id: Long,
        snapshot: CharacterSnapshot,
        name: String,
        levelText: String,
    ) {
        val existing = characterDao.getById(id) ?: return
        characterDao.update(
            existing.copy(
                name = name,
                levelText = levelText,
                state = snapshot,
                updatedAt = clock.millis(),
            ),
        )
    }

    suspend fun deleteCharacter(id: Long) {
        characterDao.deleteById(id)
    }

    suspend fun countCharacters(): Int = characterDao.count()

    suspend fun getBackupSummaries(): List<BackupSummary> = characterBackupDao.getSummaries()

    suspend fun getBackup(id: Long): CharacterBackupEntity? = characterBackupDao.getById(id)

    suspend fun createBackup(
        snapshot: CharacterSnapshot,
        name: String,
        levelText: String,
        maxEntries: Int,
    ) {
        characterBackupDao.insertWithRetention(
            CharacterBackupEntity(
                name = name,
                levelText = levelText,
                createdAt = clock.millis(),
                state = snapshot,
            ),
            maxEntries.coerceAtLeast(0),
        )
    }

    suspend fun restoreBackup(backupId: Long): Long? {
        val backup = characterBackupDao.getById(backupId) ?: return null
        val now = clock.millis()
        return characterDao.insert(
            CharacterEntity(
                name = backup.name,
                levelText = backup.levelText,
                state = backup.state,
                createdAt = now,
                updatedAt = now,
            ),
        )
    }

    suspend fun deleteBackup(id: Long) {
        characterBackupDao.deleteById(id)
    }
}
