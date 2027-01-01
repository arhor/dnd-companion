package io.github.arhor.dnd.companion.data;

import android.content.Context;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import io.github.arhor.dnd.companion.domain.AttackPane;
import io.github.arhor.dnd.companion.domain.BackupStub;
import io.github.arhor.dnd.companion.domain.Character;
import io.github.arhor.dnd.companion.domain.CharacterHitDice;
import io.github.arhor.dnd.companion.domain.CharacterNotes;
import io.github.arhor.dnd.companion.domain.CharacterResources;
import io.github.arhor.dnd.companion.domain.CharacterSkills;
import io.github.arhor.dnd.companion.domain.CharacterSpells;
import io.github.arhor.dnd.companion.domain.CharacterStats;
import io.github.arhor.dnd.companion.domain.MulticlassData;

/**
 * Translates between the legacy character aggregate and the SQLite tables.
 */
public final class CharacterRepository {
    private final DBTools dbTools;

    public CharacterRepository(final Context context) {
        this.dbTools = new DBTools(context);
    }

    public int[] getListInfo() {
        return dbTools.getListInfo();
    }

    public void initializeListInfo(final int characterNumber, final int totalCharacters) {
        dbTools.setListInfo(characterNumber, totalCharacters);
        dbTools.setBackground(0);
    }

    public void updateListInfo(final int characterNumber, final int totalCharacters) {
        dbTools.updateListInfo(characterNumber, totalCharacters);
    }

    /**
     * Loads a stored character into the supplied aggregate. The instance is updated in
     * place because the custom-data manager and open dialogs keep a reference to it.
     */
    public void loadCharacter(final int dataId, final Character character) {
        final Map<String, String> dataInfo = dbTools.getDataInfo(Integer.toString(dataId));
        character.initMiscMod = safeParseInt(dataInfo.get("initMiscMod"));
        character.improvedInitiative = safeParseInt(dataInfo.get("improvedInitiative"));
        character.currentHealth = safeParseInt(dataInfo.get("currentHealth"));
        character.maxHealth = safeParseInt(dataInfo.get("maxHealth"));
        character.currentTempHP = safeParseInt(dataInfo.get("currentTempHP"));
        character.armorBonus = safeParseInt(dataInfo.get("armorBonus"));
        character.shieldBonus = safeParseInt(dataInfo.get("shieldBonus"));
        character.miscArmorBonus = safeParseInt(dataInfo.get("miscArmorBonus"));
        character.maxDex = safeParseInt(dataInfo.get("maxDex"));
        character.proficiencyBonus = safeParseInt(dataInfo.get("proficiencyBonus"));
        character.miscSpellAttackBonus = safeParseInt(dataInfo.get("miscSpellAttackBonus"));
        character.miscSpellDCBonus = safeParseInt(dataInfo.get("miscSpellDCBonus"));
        character.castingStatCode = safeParseInt(dataInfo.get("castingStatCode"));
        character.offenseAbilityDisplay = safeParseInt(dataInfo.get("offenseAbilityDisplay"));
        character.deathSaveSuccesses = safeParseInt(dataInfo.get("deathSaveSuccesses"));
        character.deathSaveFailures = safeParseInt(dataInfo.get("deathSaveFailures"));
        character.showDeathSaves = fullParseBoolean(dataInfo.get("showDeathSaves"));
        character.baseSpeed = safeParseInt(dataInfo.get("baseSpeed"));
        character.speedMiscMod = safeParseInt(dataInfo.get("speedMiscMod"));
        character.movementMode = dataInfo.get("movementMode");
        character.raceCode = safeParseInt(dataInfo.get("raceCode"));
        character.subraceCode = safeParseInt(dataInfo.get("subraceCode"));
        character.backgroundCode = safeParseInt(dataInfo.get("backgroundCode"));
        for (int i = 0; i < 5; i++) {
            character.pagePosition[i] = safeParseInt(dataInfo.get("pagePosition" + i));
        }
        character.unarmoredDefense = safeParseInt(dataInfo.get("unarmoredDefense"));
        character.updateFeatCodesAndCustomData(dataInfo.get("featCode"));
        character.classTracker = new MulticlassData(dataInfo.get("multiclassFeatures"));
        character.weaponList = new AttackPane(dataInfo.get("weaponList"));
        character.abilityScores = new CharacterStats(dataInfo.get("abilityScores"));
        character.skillInfo = new CharacterSkills(dataInfo.get("skillInfo"));
        character.spellList = new CharacterSpells(dataInfo.get("spellList"));
        character.noteList = new CharacterNotes(dataInfo.get("noteList"));
        character.hitDiceList = new CharacterHitDice(dataInfo.get("hitDiceList"));
        character.classResource = new CharacterResources(dataInfo.get("classResource"));
        character.transferResourcesToCustomData();
    }

    public void insertCharacter(final Character character) {
        dbTools.insertData(CharacterDataMapper.toMap(character, character.characterNumber, true, true));
        character.saveToDB = 0;
    }

    public void saveCharacter(final Character character) {
        dbTools.updateData(CharacterDataMapper.toMap(character, character.characterNumber, true, true));
    }

    public List<String> getCharacterNames() {
        return new ArrayList<>(dbTools.getCharacterNames());
    }

    public void deleteCharacter(final int dataId) {
        dbTools.deleteCharacter(dataId);
        dbTools.changeCharacterNumber(dataId);
    }

    public List<BackupStub> getBackupListInfo() {
        return new ArrayList<>(dbTools.getBackupListInfo());
    }

    public Map<String, String> getBackupInfo(final int dataId) {
        return new java.util.HashMap<>(dbTools.getBackupInfo(Integer.toString(dataId)));
    }

    public void insertBackup(final Character character, final long maxBackupEntries) {
        dbTools.insertBackup(
            CharacterDataMapper.toMap(character, character.characterNumber, false, false),
            maxBackupEntries
        );
    }

    public void insertRawCharacter(final Map<String, String> data) {
        dbTools.insertData(data);
    }

    public void deleteBackup(final int dataId) {
        dbTools.deleteBackup(dataId);
    }

    private static int safeParseInt(final String value) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException ignored) {
            return 0;
        }
    }

    private static boolean fullParseBoolean(final String value) {
        return Boolean.parseBoolean(value) || safeParseInt(value) > 0;
    }
}
