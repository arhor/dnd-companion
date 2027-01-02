package io.github.arhor.dnd.companion.data.local.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import io.github.arhor.dnd.companion.data.local.database.entity.CharacterEntity
import io.github.arhor.dnd.companion.data.local.database.model.CharacterSummary
import kotlinx.coroutines.flow.Flow

@Dao
interface CharacterDao {
    @Query("SELECT id, name, levelText FROM characters ORDER BY id ASC")
    fun observeSummaries(): Flow<List<CharacterSummary>>

    @Query("SELECT id, name, levelText FROM characters ORDER BY id ASC")
    suspend fun getSummaries(): List<CharacterSummary>

    @Query("SELECT id FROM characters ORDER BY id ASC")
    suspend fun getAllIds(): List<Long>

    @Query("SELECT * FROM characters ORDER BY id ASC")
    suspend fun getAll(): List<CharacterEntity>

    @Query("SELECT * FROM characters WHERE id = :id")
    suspend fun getById(id: Long): CharacterEntity?

    @Query("SELECT COUNT(*) FROM characters")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(entity: CharacterEntity): Long

    @Update
    suspend fun update(entity: CharacterEntity)

    @Query("DELETE FROM characters WHERE id = :id")
    suspend fun deleteById(id: Long)
}
