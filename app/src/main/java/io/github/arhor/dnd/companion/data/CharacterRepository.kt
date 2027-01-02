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
        if (ids.isEmpty()) {
            return@runBlocking intArrayOf(-1, 0, 0)
        }
        val selectedId = selectionStore.selectedCharacterId
        val selectedIndex = selectedId
            ?.let(ids::indexOf)
            ?.takeIf { it >= 0 }
            ?: 0
        intArrayOf(selectedIndex, ids.size, 0)
    }

    fun initializeListInfo(characterNumber: Int, totalCharacters: Int) {
        selectionStore.selectedCharacterId = null
    }

    fun updateListInfo(characterNumber: Int, totalCharacters: Int) {
        runBlocking {
            val id = store.getCharacterIds().getOrNull(characterNumber)
            if (id != null) {
                selectionStore.selectedCharacterId = id
            }
        }
    }

    fun loadCharacter(dataId: Int, character: Character) {
        runBlocking {
            val id = store.getCharacterIds().getOrNull(dataId - 1) ?: return@runBlocking
            val snapshot = store.getCharacter(id) ?: return@runBlocking
            CharacterSnapshotMapper.apply(snapshot, character)
            selectionStore.selectedCharacterId = id
        }
    }

    fun insertCharacter(character: Character) {
        val snapshot = CharacterSnapshotMapper.toSnapshot(character)
        val id = runBlocking {
            store.createCharacter(
                snapshot = snapshot,
                name = snapshot.characterName(),
                levelText = snapshot.levelText(),
            )
        }
        selectionStore.selectedCharacterId = id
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
            .map { summary ->
                if (summary.name.isBlank() && summary.levelText.isBlank()) {
                    " , "
                } else {
                    "${summary.name}, ${summary.levelText}"
                }
            }
            .toMutableList()
    }

    fun deleteCharacter(dataId: Int) {
        runBlocking {
            val ids = store.getCharacterIds()
            val deletedIndex = dataId - 1
            val deletedId = ids.getOrNull(deletedIndex) ?: return@runBlocking
            store.deleteCharacter(deletedId)
            if (selectionStore.selectedCharacterId == deletedId) {
                val remainingIds = store.getCharacterIds()
                selectionStore.selectedCharacterId =
                    remainingIds.getOrNull(deletedIndex) ?: remainingIds.firstOrNull()
            }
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
        store.restoreBackup(dataId.toLong()) != null
    }

    fun deleteBackup(dataId: Int) {
        runBlocking {
            store.deleteBackup(dataId.toLong())
        }
    }
}
