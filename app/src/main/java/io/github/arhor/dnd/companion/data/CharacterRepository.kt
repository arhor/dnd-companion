package io.github.arhor.dnd.companion.data

import io.github.arhor.dnd.companion.data.legacy.CharacterSelectionStore
import io.github.arhor.dnd.companion.data.legacy.CharacterSnapshotMapper
import io.github.arhor.dnd.companion.data.legacy.characterName
import io.github.arhor.dnd.companion.data.legacy.levelText
import io.github.arhor.dnd.companion.data.repository.RoomCharacterRepository
import io.github.arhor.dnd.companion.domain.BackupStub
import io.github.arhor.dnd.companion.domain.Character
import kotlinx.coroutines.runBlocking
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Compatibility facade over the Room-backed repository.
 *
 * The rest of the legacy application works with synchronous calls and zero-based character
 * indices. This class keeps those call sites working while all persistence is implemented by
 * [RoomCharacterRepository].
 */
@Singleton
class CharacterRepository @Inject constructor(
    private val store: RoomCharacterRepository,
    private val selectionStore: CharacterSelectionStore,
) {
    fun getListInfo(): IntArray = runBlocking {
        val ids = store.getCharacterIds()
        val selectedIndex = selectionStore.selectedCharacterIndex ?: NO_SELECTION
        intArrayOf(selectedIndex, ids.size, 0)
    }

    fun initializeListInfo(characterNumber: Int, totalCharacters: Int) {
        selectionStore.selectedCharacterIndex = characterNumber
    }

    fun updateListInfo(characterNumber: Int, totalCharacters: Int) {
        selectionStore.selectedCharacterIndex = characterNumber
    }

    fun loadCharacter(dataId: Int, character: Character) {
        runBlocking {
            val id = store.getCharacterIds().getOrNull(dataId - 1) ?: return@runBlocking
            val snapshot = store.getCharacter(id) ?: return@runBlocking
            CharacterSnapshotMapper.apply(snapshot, character)
        }
    }

    fun insertCharacter(character: Character) {
        val snapshot = CharacterSnapshotMapper.toSnapshot(character)
        runBlocking {
            store.createCharacter(
                snapshot = snapshot,
                name = snapshot.characterName(),
                levelText = snapshot.levelText(),
            )
        }
        character.saveToDB = 0
    }

    fun saveCharacter(character: Character) {
        val snapshot = CharacterSnapshotMapper.toSnapshot(character)
        runBlocking {
            val id = store.getCharacterIds().getOrNull(character.characterNumber) ?: return@runBlocking
            store.updateCharacter(
                id = id,
                snapshot = snapshot,
                name = snapshot.characterName(),
                levelText = snapshot.levelText(),
            )
        }
    }

    fun getCharacterNames(): MutableList<String> = runBlocking {
        store.getCharacterSummaries()
            .map { summary -> "${summary.name}, ${summary.levelText}" }
            .toMutableList()
    }

    fun deleteCharacter(dataId: Int) {
        runBlocking {
            val ids = store.getCharacterIds()
            val deletedId = ids.getOrNull(dataId - 1) ?: return@runBlocking
            store.deleteCharacter(deletedId)
        }
    }

    fun getBackupListInfo(): MutableList<BackupStub> = runBlocking {
        store.getBackupSummaries()
            .map { summary ->
                BackupStub(
                    dataId = summary.id.toInt(),
                    name = summary.name,
                    levelText = summary.levelText,
                    createdAt = summary.createdAt,
                )
            }
            .toMutableList()
    }

    fun insertBackup(character: Character, maxBackupEntries: Long) {
        val snapshot = CharacterSnapshotMapper.toSnapshot(character)
        val maxEntries = maxBackupEntries.coerceIn(0L, Int.MAX_VALUE.toLong()).toInt()
        runBlocking {
            store.createBackup(
                snapshot = snapshot,
                name = snapshot.characterName(),
                levelText = snapshot.levelText(),
                maxEntries = maxEntries,
            )
        }
    }

    fun restoreBackup(dataId: Int): Boolean = runBlocking {
        // Legacy raw-map restore inserted a blank character for a missing id; keep a safe
        // no-op guard for stale backup ids instead of creating corrupt rows.
        store.restoreBackup(dataId.toLong()) != null
    }

    fun deleteBackup(dataId: Int) {
        runBlocking {
            store.deleteBackup(dataId.toLong())
        }
    }

    private companion object {
        const val NO_SELECTION = -1
    }
}
