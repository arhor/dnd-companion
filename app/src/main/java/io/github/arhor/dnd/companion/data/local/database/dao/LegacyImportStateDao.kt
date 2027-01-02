package io.github.arhor.dnd.companion.data.local.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import io.github.arhor.dnd.companion.data.local.database.entity.LegacyImportStateEntity

@Dao
interface LegacyImportStateDao {
    @Query("SELECT * FROM legacy_import_state WHERE id = 1")
    suspend fun get(): LegacyImportStateEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entity: LegacyImportStateEntity)
}
