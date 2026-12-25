package io.github.arhor.dnd.companion.data;

import java.util.HashMap;

import io.github.arhor.dnd.companion.domain.Character;

/** Serializes a character using the legacy characterdata and characterbackups column names. */
public final class CharacterDataMapper {
    private CharacterDataMapper() {}

    public static HashMap<String, String> toMap(
        Character character,
        int characterNumber,
        boolean includeDataId,
        boolean includeCurrentState
    ) {
        HashMap<String, String> map = new HashMap<>();
        if (includeDataId) {
            map.put("dataId", Integer.toString(characterNumber + 1));
        }
        map.put("initMiscMod", Integer.toString(character.initMiscMod));
        map.put("improvedInitiative", Integer.toString(character.improvedInitiative));
        map.put("currentHealth", Integer.toString(character.currentHealth));
        map.put("maxHealth", Integer.toString(character.maxHealth));
        map.put("currentTempHP", Integer.toString(character.currentTempHP));
        map.put("armorBonus", Integer.toString(character.armorBonus));
        map.put("shieldBonus", Integer.toString(character.shieldBonus));
        map.put("miscArmorBonus", Integer.toString(character.miscArmorBonus));
        map.put("maxDex", Integer.toString(character.maxDex));
        map.put("proficiencyBonus", Integer.toString(character.proficiencyBonus));
        map.put("miscSpellAttackBonus", Integer.toString(character.miscSpellAttackBonus));
        map.put("miscSpellDCBonus", Integer.toString(character.miscSpellDCBonus));
        map.put("castingStatCode", Integer.toString(character.castingStatCode));
        map.put("offenseAbilityDisplay", Integer.toString(character.offenseAbilityDisplay));
        map.put("deathSaveSuccesses", Integer.toString(character.deathSaveSuccesses));
        map.put("deathSaveFailures", Integer.toString(character.deathSaveFailures));
        map.put("showDeathSaves", Boolean.toString(character.showDeathSaves));
        map.put("baseSpeed", Integer.toString(character.baseSpeed));
        map.put("speedMiscMod", Integer.toString(character.speedMiscMod));
        map.put("movementMode", character.movementMode);
        map.put("raceCode", Integer.toString(character.raceCode));
        map.put("subraceCode", Integer.toString(character.subraceCode));
        map.put("backgroundCode", Integer.toString(character.backgroundCode));
        for (int i = 0; i < 5; i++) {
            map.put("pagePosition" + i, Integer.toString(character.pagePosition[i]));
        }
        map.put("unarmoredDefense", Integer.toString(character.unarmoredDefense));
        map.put("featCode", character.printFeatCodeAndCustomData(includeCurrentState));
        map.put("multiclassFeatures", character.classTracker.print(includeCurrentState));
        map.put("weaponList", character.weaponList.print(includeCurrentState));
        map.put("abilityScores", character.abilityScores.print(includeCurrentState));
        map.put("skillInfo", character.skillInfo.print(includeCurrentState));
        map.put("spellList", character.spellList.print(includeCurrentState));
        map.put("noteList", character.noteList.print(includeCurrentState));
        map.put("hitDiceList", character.hitDiceList.print(includeCurrentState));
        map.put("classResource", character.classResource.print(includeCurrentState));
        return map;
    }
}
