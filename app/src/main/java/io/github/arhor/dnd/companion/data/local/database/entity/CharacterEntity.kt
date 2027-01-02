package io.github.arhor.dnd.companion.data.local.database.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import io.github.arhor.dnd.companion.data.local.database.model.CharacterSnapshot

@Entity(
    tableName = "characters",
    indices = [Index(value = ["name"])],
)
data class CharacterEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val levelText: String,
    val state: CharacterSnapshot,
    val createdAt: Long,
    val updatedAt: Long,
)
