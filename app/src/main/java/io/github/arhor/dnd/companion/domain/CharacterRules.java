package io.github.arhor.dnd.companion.domain;

/**
 * Pure character rules used by the legacy character sheet.
 *
 * <p>The calculations deliberately mirror the behaviour of the original code, including
 * its differences from the calculations embedded in some fragments.</p>
 */
public final class CharacterRules {
    private CharacterRules() {
    }

    public static int calculateTotalArmor(final Character character) {
        final int dexModifier = character.maxDex != 0
            ? Math.min(character.abilityScores.getMod(1), character.maxDex)
            : 0;

        final int unarmoredDefenseModifier = character.unarmoredDefense > 0
            && character.unarmoredDefense < 7
            ? character.abilityScores.getMod(character.unarmoredDefense - 1)
            : 0;

        return character.armorBonus
            + character.shieldBonus
            + dexModifier
            + character.miscArmorBonus
            + unarmoredDefenseModifier;
    }

    public static int calculateInitiative(final Character character) {
        int modifier = character.abilityScores.getMod(1) + character.initMiscMod;
        if (character.skillInfo.getSkill(18)) {
            modifier += character.proficiencyBonus;
            if (character.skillInfo.getDouble(18)) {
                modifier += character.proficiencyBonus;
            }
        } else if (character.skillInfo.getHalf(18)) {
            if (character.skillInfo.getRoundUp(18)) {
                modifier += (int) Math.ceil(character.proficiencyBonus / 2.0d);
            } else {
                modifier += character.proficiencyBonus / 2;
            }
        }
        final int extraAbilityModifier = character.customData.getExtraAbilityModifierToInitiative() - 1;
        if (extraAbilityModifier >= 0 && extraAbilityModifier < 6) {
            modifier += character.abilityScores.getMod(extraAbilityModifier);
        }
        return modifier;
    }

    public static int calculateSkillBonus(final Character character, final int skillIndex) {
        int bonus = character.skillInfo.getBonus(skillIndex) + getAbilityModifierForSkill(character, skillIndex);
        if (character.skillInfo.getSkill(skillIndex)) {
            bonus += character.proficiencyBonus;
            if (character.skillInfo.getDouble(skillIndex)) {
                bonus += character.proficiencyBonus;
            }
        } else if (character.skillInfo.getHalf(skillIndex)) {
            int proficiencyPart = (int) Math.floor(character.proficiencyBonus / 2.0d);
            if (character.skillInfo.getRoundUp(skillIndex)) {
                proficiencyPart = (int) Math.ceil(character.proficiencyBonus / 2.0d);
            }
            bonus += proficiencyPart;
        }
        return bonus;
    }

    public static int getAbilityModifierForSkill(final Character character, final int skillIndex) {
        if (skillIndex == 0) {
            return character.abilityScores.getMod(0);
        }
        if (skillIndex < 4) {
            return character.abilityScores.getMod(1);
        }
        if (skillIndex < 9) {
            return character.abilityScores.getMod(3);
        }
        if (skillIndex < 14) {
            return character.abilityScores.getMod(4);
        }
        return character.abilityScores.getMod(5);
    }

    public static int calculateWeaponAttackModifier(final Character character, final Weapon weapon) {
        int modifier = character.abilityScores.getMod(weapon.abilityCode)
            + weapon.attackMagicBonus
            + weapon.attackMiscBonus
            + character.customData.getTotalGlobalAttackBonusForWeaponTypes(
                weapon.getHandedType(),
                weapon.getRangeType()
            );
        if (weapon.proficient) {
            modifier += character.proficiencyBonus;
        }
        return modifier;
    }

    public static String calculateWeaponDamageExpression(final Character character, final Weapon weapon) {
        int damageBonus = weapon.damageMagicBonus
            + weapon.damageMiscBonus
            + character.customData.getTotalGlobalDamageBonusForWeaponTypes(
                weapon.getHandedType(),
                weapon.getRangeType()
            );
        if (weapon.damageAddAbility) {
            damageBonus += character.abilityScores.getMod(weapon.abilityCode);
        }

        if (weapon.totalDamageDice < 1 || weapon.getDieNumber(0) == 0) {
            return "0";
        }

        final StringBuilder expression = new StringBuilder();
        for (int i = 0; i < weapon.totalDamageDice; i++) {
            if (weapon.getDieSize(i) != 1) {
                expression.append(weapon.getDieNumber(i))
                    .append('d')
                    .append(weapon.getDieSize(i))
                    .append('+');
            } else {
                damageBonus += weapon.getDieNumber(i);
            }
        }
        if (damageBonus <= 0 && !expression.isEmpty()) {
            expression.deleteCharAt(expression.length() - 1);
        }
        if (damageBonus != 0) {
            expression.append(damageBonus);
        }
        return expression.toString();
    }

    public static void applyRest(final Character character, final boolean longRest) {
        for (int i = 0; i < character.customData.resourceList.size(); i++) {
            final ResourceEntry resource = character.customData.resourceList.get(i);
            final int restored;
            if (resource.reset == 0) {
                restored = longRest ? resource.restoreLong : resource.restoreShort;
            } else if (resource.reset == 1) {
                restored = resource.max;
            } else if (resource.reset == 2) {
                restored = longRest ? resource.max : resource.restoreShort;
            } else {
                restored = 0;
            }
            resource.current = Math.min(resource.current + restored, resource.max);
        }

        if (!longRest) {
            character.spellList.restoreCustomSlotsFromRest();
        }
        if (longRest) {
            character.currentHealth = character.maxHealth;
            int restHitDice = character.customData.getTotalLevel() / 2;
            if (restHitDice < 1) {
                restHitDice = 1;
            }
            character.hitDiceList.restoreHitDice(restHitDice);
            for (int level = 1; level < 10; level++) {
                character.spellList.resetRemainingSlots(level);
            }
        }
    }
}
