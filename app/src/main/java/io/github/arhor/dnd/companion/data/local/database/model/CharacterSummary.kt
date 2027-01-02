package io.github.arhor.dnd.companion.data.local.database.model

data class CharacterSummary(
    val id: Long,
    val name: String,
    val levelText: String,
)

data class BackupSummary(
    val id: Long,
    val name: String,
    val levelText: String,
    val createdAt: Long,
)
