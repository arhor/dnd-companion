package io.github.arhor.dnd.companion.domain;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class CharacterRulesTest {
    @Test
    public void calculatesUnarmoredAndArmoredDefense() {
        final Character character = CharacterFactory.create();

        assertEquals(11, CharacterRules.calculateTotalArmor(character));

        character.maxDex = 0;
        assertEquals(10, CharacterRules.calculateTotalArmor(character));

        character.shieldBonus = 2;
        character.miscArmorBonus = 1;
        character.unarmoredDefense = 2;
        character.abilityScores = new CharacterStats(10, 14, 10, 10, 10, 10);
        // 10 armor + 2 shield + 1 misc + 2 Dex unarmored defense
        assertEquals(15, CharacterRules.calculateTotalArmor(character));
    }

    @Test
    public void calculatesInitiativeWithProficiencyAndHalfProficiency() {
        final Character character = CharacterFactory.create();

        assertEquals(1, CharacterRules.calculateInitiative(character));

        character.skillInfo.setSkill(18, true);
        assertEquals(3, CharacterRules.calculateInitiative(character));

        character.skillInfo.setDouble(18, true);
        assertEquals(5, CharacterRules.calculateInitiative(character));

        character.skillInfo.setSkill(18, false);
        character.skillInfo.setDouble(18, false);
        character.proficiencyBonus = 3;
        character.skillInfo.setHalf(18, true);
        assertEquals(2, CharacterRules.calculateInitiative(character));

        character.skillInfo.setRoundUp(18, true);
        assertEquals(3, CharacterRules.calculateInitiative(character));
    }

    @Test
    public void calculatesSkillBonusFromAbilityProficiencyAndExpertise() {
        final Character character = CharacterFactory.create();

        assertEquals(0, CharacterRules.calculateSkillBonus(character, 0));

        character.skillInfo.setSkill(0, true);
        assertEquals(2, CharacterRules.calculateSkillBonus(character, 0));

        character.skillInfo.setDouble(0, true);
        assertEquals(4, CharacterRules.calculateSkillBonus(character, 0));

        character.skillInfo.setSkill(0, false);
        character.skillInfo.setDouble(0, false);
        character.proficiencyBonus = 3;
        character.skillInfo.setHalf(0, true);
        assertEquals(1, CharacterRules.calculateSkillBonus(character, 0));

        character.skillInfo.setRoundUp(0, true);
        assertEquals(2, CharacterRules.calculateSkillBonus(character, 0));
    }
}
