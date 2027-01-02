package io.github.arhor.dnd.companion.data.local.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "legacy_import_state")
data class LegacyImportStateEntity(
    @PrimaryKey val id: Int = 1,
    val selectedCharacterIndex: Int? = null,
)
