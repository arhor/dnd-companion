package io.github.arhor.dnd.companion.domain;

/**
 * Creates and resets characters without depending on Android UI state.
 */
public final class CharacterFactory {
    private CharacterFactory() {
    }

    public static Character create() {
        final Character character = new Character();
        initialize(character);
        return character;
    }

    /**
     * Resets a character to the values used for a newly created sheet.
     * The character instance is modified in place so existing references remain valid.
     */
    public static void initialize(final Character character) {
        character.proficiencyBonus = 2;
        character.miscSpellAttackBonus = 0;
        character.miscSpellDCBonus = 0;
        character.castingStatCode = 3;
        character.offenseAbilityDisplay = 0;
        character.weaponList = new AttackPane();
        character.initMiscMod = 0;
        character.improvedInitiative = 0;
        character.currentHealth = 10;
        character.maxHealth = 10;
        character.currentTempHP = 0;
        character.armorBonus = 10;
        character.shieldBonus = 0;
        character.miscArmorBonus = 0;
        character.maxDex = 10;
        character.baseSpeed = 30;
        character.speedMiscMod = 0;
        character.movementMode = "Speed";
        character.showDeathSaves = true;
        character.deathSaveSuccesses = 0;
        character.deathSaveFailures = 0;
        character.raceCode = -1;
        character.subraceCode = -1;
        character.backgroundCode = -1;
        for (int i = 0; i < 5; i++) {
            character.pagePosition[i] = i + 1;
        }
        character.unarmoredDefense = 0;
        character.classTracker = new MulticlassData();
        character.abilityScores = new CharacterStats(11, 12, 13, 14, 15, 16);
        character.skillInfo = new CharacterSkills();
        character.spellList = new CharacterSpells();
        character.featCode = new CharacterFeats();
        character.noteList = new CharacterNotes();
        character.hitDiceList = new CharacterHitDice();
        character.classResource = new CharacterResources();
        character.saveToDB = 4095;
    }
}
