package io.github.arhor.dnd.companion.character;

import androidx.fragment.app.FragmentActivity;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import io.github.arhor.dnd.companion.data.CharacterRepository;
import io.github.arhor.dnd.companion.domain.BackupStub;
import io.github.arhor.dnd.companion.domain.Character;
import io.github.arhor.dnd.companion.domain.CharacterFactory;
import io.github.arhor.dnd.companion.domain.CharacterRules;
import io.github.arhor.dnd.companion.domain.CustomManager;

/**
 * Owns the active character and coordinates character-sheet use cases.
 *
 * <p>This component does not know about fragments, dialogs, the pager, or which page is
 * currently visible. Callers explicitly persist, refresh the UI, and open dialogs in the
 * same places the original activity did.</p>
 */
public final class CharacterSession {
    private final CharacterRepository repository;
    private final Character character;
    private final CustomManager customManager;
    private long maxBackupEntries = 20;

    public CharacterSession(final FragmentActivity activity, final CharacterRepository repository) {
        this.repository = repository;
        this.character = new Character();
        this.customManager = new CustomManager(activity, character);
    }

    public Character currentCharacter() {
        return character;
    }

    public CustomManager customManager() {
        return customManager;
    }

    public long getMaxBackupEntries() {
        return maxBackupEntries;
    }

    public void setMaxBackupEntries(final long maxBackupEntries) {
        this.maxBackupEntries = maxBackupEntries;
    }

    /**
     * Restores the active character, or creates the initial character when the database
     * has no active entry yet.
     */
    public OpenResult open() {
        final int[] listInfo = repository.getListInfo();
        final int characterNumber = listInfo[0];
        if (characterNumber >= 0) {
            character.characterNumber = characterNumber;
            character.totalCharacters = listInfo[1];
            loadCharacterData(character.characterNumber + 1);
            return new OpenResult(true, false);
        }

        character.characterNumber = 0;
        character.totalCharacters = 1;
        repository.initializeListInfo(character.characterNumber, character.totalCharacters);
        CharacterFactory.initialize(character);
        setUpNewCharacter();
        return new OpenResult(false, true);
    }

    public void persistOnPause() {
        repository.updateListInfo(character.characterNumber, character.totalCharacters);
        saveCharacterData();
    }

    public void saveCharacterData() {
        repository.saveCharacter(character);
    }

    public void selectCharacter(final int characterNumber) {
        if (character.characterNumber == characterNumber) {
            return;
        }
        saveCharacterData();
        character.characterNumber = characterNumber;
        loadCharacterData(character.characterNumber + 1);
    }

    public void beginNewCharacter() {
        saveCharacterData();
        character.characterNumber = character.totalCharacters;
        character.totalCharacters++;
        CharacterFactory.initialize(character);
    }

    public void persistNewCharacter() {
        setUpNewCharacter();
    }

    /**
     * Deletes a character and renumbers the remaining database rows exactly like the
     * original sheet did.
     *
     * @return whether the caller must show the creation wizard
     */
    public boolean deleteCharacter(final int characterNumber) {
        if (character.characterNumber != characterNumber) {
            saveCharacterData();
        }
        final int dataId = characterNumber + 1;
        repository.deleteCharacter(dataId);
        character.totalCharacters--;
        if (character.totalCharacters == 0) {
            character.characterNumber = 0;
            character.totalCharacters = 1;
            CharacterFactory.initialize(character);
            setUpNewCharacter();
            return true;
        }
        if (character.characterNumber == characterNumber) {
            character.characterNumber = 0;
            loadCharacterData(character.characterNumber + 1);
        } else if (character.characterNumber > characterNumber) {
            character.characterNumber--;
        }
        return false;
    }

    public List<String> getCharacterNames() {
        final List<String> characterNames = repository.getCharacterNames();
        for (int i = 0; i < characterNames.size(); i++) {
            String name;
            try {
                name = characterNames.get(i).split("⊠")[15]
                    + ", "
                    + characterNames.get(i).split("⊠")[16];
            } catch (Exception ignored) {
                name = " , ";
            }
            characterNames.set(i, name);
        }
        if (characterNames.size() > character.characterNumber) {
            characterNames.set(
                character.characterNumber,
                character.noteList.getNote(15) + ", " + character.noteList.getNote(16)
            );
        }
        return characterNames;
    }

    public List<BackupStub> getBackupInfo() {
        final List<BackupStub> backups = repository.getBackupListInfo();
        Collections.reverse(backups);
        return backups;
    }

    public ArrayList<String> getBackupNames(final List<BackupStub> backups) {
        final ArrayList<String> names = new ArrayList<>();
        for (final BackupStub backup : backups) {
            if (backup == null || backup.getName() == null) {
                continue;
            }
            String date;
            String name;
            try {
                final String[] parts = backup.getName().split("⊠");
                name = parts[15] + ", " + parts[16];
                date = formatBackupDate(Timestamp.valueOf(backup.getTime()));
            } catch (Exception ignored) {
                date = "";
                name = " , ";
            }
            names.add(date + " " + name);
        }
        return names;
    }

    public void createCharacterBackup() {
        repository.insertBackup(character, maxBackupEntries);
    }

    public void loadCharacterBackup(final int dataId) {
        final Map<String, String> backupInfo = repository.getBackupInfo(dataId);
        backupInfo.put("dataId", Integer.toString(character.totalCharacters + 1));
        character.totalCharacters++;
        repository.insertRawCharacter(backupInfo);
    }

    public void deleteBackup(final int characterNumber) {
        repository.deleteBackup(characterNumber);
    }

    public void applyRest(final boolean longRest) {
        CharacterRules.applyRest(character, longRest);
    }

    public void removeWeapon(final int weaponNumber) {
        character.weaponList.removeWeapon(weaponNumber);
    }

    public boolean canSpendOffenseResource() {
        return character.getResourceWithDisplayCodeIsSpendable(303);
    }

    public void clearName() {
        character.noteList.setNote(15, "");
    }

    public void updateNote(final int index, final String text) {
        character.noteList.setNote(index, text);
    }

    public void updateCurrency(final int index, final int value) {
        character.noteList.setResource(index, value);
    }

    public void toggleSpellPrepared(final int spellLevel, final int spellIndex) {
        character.spellList.toggleSpellisPrepared(spellLevel, spellIndex);
    }

    public void toggleSpellLevelShown(final int spellLevel) {
        character.spellList.toggleShowSpellLevel(spellLevel);
    }

    public boolean isSpellLevelShown(final int spellLevel) {
        return character.spellList.spellLevelIsShown(spellLevel);
    }

    public void resetRemainingSpellSlots(final int spellLevel) {
        character.spellList.resetRemainingSlots(spellLevel);
    }

    private void loadCharacterData(final int dataId) {
        repository.loadCharacter(dataId, character);
        if (character.customData.hasNoRace() && character.raceCode >= 0) {
            customManager.updateCharacterToUseCustomData();
        }
        character.saveToDB = 0;
    }

    private void setUpNewCharacter() {
        repository.insertCharacter(character);
    }

    private static String formatBackupDate(final Date timestamp) {
        return new SimpleDateFormat("MMM dd, yyyy h:mm a", Locale.getDefault()).format(timestamp);
    }

    public static final class OpenResult {
        private final boolean restoredExistingCharacter;
        private final boolean creationWizardRequired;

        private OpenResult(
            final boolean restoredExistingCharacter,
            final boolean creationWizardRequired
        ) {
            this.restoredExistingCharacter = restoredExistingCharacter;
            this.creationWizardRequired = creationWizardRequired;
        }

        public boolean restoredExistingCharacter() {
            return restoredExistingCharacter;
        }

        public boolean creationWizardRequired() {
            return creationWizardRequired;
        }
    }
}
