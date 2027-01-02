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

    @Query(
        """
        DELETE FROM character_backups
        WHERE id NOT IN (
            SELECT id FROM character_backups
            ORDER BY createdAt DESC, id DESC
            LIMIT :maxEntries
        )
        """,
    )
    suspend fun trimTo(maxEntries: Int)

    @Transaction
    suspend fun insertWithRetention(entity: CharacterBackupEntity, maxEntries: Int): Long {
        val id = insert(entity)
        trimTo(maxEntries)
        return id
    }
}
