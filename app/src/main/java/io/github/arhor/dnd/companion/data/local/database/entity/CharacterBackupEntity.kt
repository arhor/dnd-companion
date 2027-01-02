package io.github.arhor.dnd.companion.data.local.database.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import io.github.arhor.dnd.companion.data.local.database.model.CharacterSnapshot

@Entity(
    tableName = "character_backups",
    indices = [Index(value = ["createdAt"])],
)
data class CharacterBackupEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val levelText: String,
    val createdAt: Long,
    val state: CharacterSnapshot,
)
