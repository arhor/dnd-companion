package io.github.arhor.dnd.companion.data.local.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import io.github.arhor.dnd.companion.data.local.database.entity.CharacterBackupEntity
import io.github.arhor.dnd.companion.data.local.database.model.BackupSummary
import kotlinx.coroutines.flow.Flow

@Dao
interface CharacterBackupDao {
    @Query("SELECT id, name, levelText, createdAt FROM character_backups ORDER BY createdAt DESC, id DESC")
    fun observeSummaries(): Flow<List<BackupSummary>>

    @Query("SELECT id, name, levelText, createdAt FROM character_backups ORDER BY createdAt DESC, id DESC")
    suspend fun getSummaries(): List<BackupSummary>

    @Query("SELECT * FROM character_backups WHERE id = :id")
    suspend fun getById(id: Long): CharacterBackupEntity?

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(entity: CharacterBackupEntity): Long

    @Query("DELETE FROM character_backups WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("SELECT COUNT(*) FROM character_backups")
    suspend fun count(): Int

    @Query(
        """
        DELETE FROM character_backups
        WHERE createdAt = (SELECT MIN(createdAt) FROM character_backups)
        """,
    )
    suspend fun deleteOldestTimestampGroup()

    @Transaction
    suspend fun insertWithRetention(entity: CharacterBackupEntity, maxEntries: Int): Long {
        val id = insert(entity)
        if (count() > maxEntries) {
            deleteOldestTimestampGroup()
        }
        return id
    }
}
