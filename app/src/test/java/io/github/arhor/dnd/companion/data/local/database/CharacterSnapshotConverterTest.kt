package io.github.arhor.dnd.companion.data.local.database

import io.github.arhor.dnd.companion.data.legacy.characterName
import io.github.arhor.dnd.companion.data.legacy.levelText
import io.github.arhor.dnd.companion.data.local.database.converter.CharacterSnapshotConverter
import io.github.arhor.dnd.companion.data.local.database.model.CharacterSnapshot
import io.github.arhor.dnd.companion.data.local.database.model.NotesState
import kotlinx.serialization.json.Json
import org.junit.Assert.assertEquals
import org.junit.Test

class CharacterSnapshotConverterTest {
    @Test
    fun roundTripsSnapshotJson() {
        val converter = CharacterSnapshotConverter(
            Json {
                encodeDefaults = true
                ignoreUnknownKeys = true
            },
        )
        val snapshot = CharacterSnapshot(
            currentHealth = 7,
            notes = NotesState(
                notes = List(15) { "" } + listOf("Aria", "Wizard 3"),
            ),
        )

        val encoded = converter.fromSnapshot(snapshot)
        val decoded = converter.toSnapshot(encoded)

        assertEquals(snapshot, decoded)
        assertEquals("Aria", decoded.characterName())
        assertEquals("Wizard 3", decoded.levelText())
    }
}
