package io.github.arhor.dnd.companion.data.local.database.model

import kotlinx.serialization.Serializable

/**
 * Persisted representation of a character.
 *
 * The snapshot is intentionally typed and independent from the legacy delimiter-based
 * serialization formats. Mapping to and from the legacy [io.github.arhor.dnd.companion.domain.Character]
 * aggregate lives in the compatibility layer.
 */
@Serializable
data class CharacterSnapshot(
    val initMiscMod: Int = 0,
    val improvedInitiative: Int = 0,
    val currentHealth: Int = 10,
    val maxHealth: Int = 10,
    val currentTempHP: Int = 0,
    val armorBonus: Int = 10,
    val shieldBonus: Int = 0,
    val miscArmorBonus: Int = 0,
    val maxDex: Int = 10,
    val proficiencyBonus: Int = 2,
    val miscSpellAttackBonus: Int = 0,
    val miscSpellDCBonus: Int = 0,
    val castingStatCode: Int = 3,
    val offenseAbilityDisplay: Int = 0,
    val deathSaveSuccesses: Int = 0,
    val deathSaveFailures: Int = 0,
    val showDeathSaves: Boolean = true,
    val baseSpeed: Int = 30,
    val speedMiscMod: Int = 0,
    val movementMode: String = "Speed",
    val raceCode: Int = -1,
    val subraceCode: Int = -1,
    val backgroundCode: Int = -1,
    val pagePositions: List<Int> = listOf(1, 2, 3, 4, 5),
    val unarmoredDefense: Int = 0,
    val featCodes: List<Int> = emptyList(),
    val multiclass: List<ClassState> = emptyList(),
    val weapons: List<WeaponState> = emptyList(),
    val abilityScores: AbilityScoresState = AbilityScoresState(),
    val skills: SkillsState = SkillsState(),
    val spells: SpellsState = SpellsState(),
    val notes: NotesState = NotesState(),
    val hitDice: List<HitDieState> = listOf(HitDieState(number = 1, size = 8, remaining = 1)),
    val resources: ResourcesState = ResourcesState(),
    val customData: CustomDataState = CustomDataState(),
)

@Serializable
data class AbilityScoresState(
    val scores: List<Int> = listOf(10, 11, 12, 13, 14, 15),
    val saves: List<Boolean> = List(6) { false },
    val saveBonuses: List<Int> = List(6) { 0 },
    val abilityToAllSaves: Int = 0,
)

@Serializable
data class SkillState(
    val proficient: Boolean = false,
    val bonus: Int = 0,
    val doubleProficiency: Boolean = false,
    val halfProficiency: Boolean = false,
    val roundUp: Boolean = false,
)

@Serializable
data class SkillsState(
    val skills: List<SkillState> = List(19) { SkillState() },
)

@Serializable
data class SpellState(
    val level: Int,
    val name: String,
    val range: String,
    val castingTime: String,
    val save: String,
    val duration: String,
    val text: String,
    val prepared: Boolean,
    val color: Int,
)

@Serializable
data class SpellsState(
    val remaining: List<Int> = List(10) { 0 },
    val showLevel: List<Boolean> = List(10) { false },
    val customSlots: List<Int> = List(9) { 0 },
    val customRestoreOnRest: List<Int> = List(9) { 0 },
    val progression: Int = 0,
    val casterLevel: Int = 0,
    val hideCantrips: Boolean = false,
    val spells: List<SpellState> = emptyList(),
)

@Serializable
data class NotesState(
    val notes: List<String> = List(15) { "" } + listOf("Name", "Level"),
    val resources: List<Int> = List(6) { 0 },
)

@Serializable
data class HitDieState(
    val number: Int,
    val size: Int,
    val remaining: Int,
)

@Serializable
data class ResourceState(
    val id: Int,
    val value: Int,
    val name: String,
    val remaining: Int,
    val extra: Int,
)

@Serializable
data class ResourcesState(
    val defense: List<Int> = listOf(-1, -1, -1, -1, -1, -1),
    val offense: List<Int> = listOf(1, 2, 1000),
    val spells: List<Int> = listOf(3, 4, 5),
    val resources: List<ResourceState> = emptyList(),
)

@Serializable
data class ClassState(
    val level: Int,
    val classCode: Int,
    val archetypeCode: Int,
    val featureACodes: List<Int>,
    val featureBCodes: List<Int>,
)

@Serializable
data class DamageDieState(
    val number: Int,
    val size: Int,
)

@Serializable
data class WeaponState(
    val name: String,
    val range: String,
    val type: Int,
    val abilityCode: Int,
    val attackMagicBonus: Int,
    val attackMiscBonus: Int,
    val damageMagicBonus: Int,
    val damageMiscBonus: Int,
    val proficient: Boolean,
    val damageAddAbility: Boolean,
    val damageDice: List<DamageDieState>,
    val totalDamageDice: Int = damageDice.size,
)

@Serializable
data class ClassEntryState(
    val className: String,
    val archetype: String,
    val level: Int,
    val spellProgression: Int,
    val roundUp: Boolean,
)

@Serializable
data class ResourceEntryState(
    val name: String,
    val displayName: String,
    val max: Int,
    val current: Int,
    val dieSize: Int,
    val reset: Int,
    val restoreShort: Int,
    val restoreLong: Int,
    val displayCode: Int,
    val typeCode: Int,
)

@Serializable
data class CustomDataState(
    val abilityModifierToInitiative: Int = 0,
    val abilityScoreMaximum: List<Int> = List(6) { 20 },
    val armorType: Int = 0,
    val background: String = "",
    val classFeatures: List<String> = emptyList(),
    val classList: List<ClassEntryState> = emptyList(),
    val classWeaponsMeleeCanUseDex: List<String> = emptyList(),
    val classWeaponsUseUnarmedDamage: List<String> = emptyList(),
    val feats: List<String> = emptyList(),
    val globalAttackBonus: List<List<Int>> = List(3) { List(3) { 0 } },
    val globalDamageBonus: List<List<Int>> = List(3) { List(3) { 0 } },
    val hitPointsLevelUpBonus: Int = 0,
    val mediumArmorMaxDex: Int = 2,
    val menuSelections: Map<String, List<String>> = emptyMap(),
    val race: String = "",
    val resourceList: List<ResourceEntryState> = listOf(
        ResourceEntryState(
            name = "Resource",
            displayName = "Resource",
            max = 0,
            current = 0,
            dieSize = 0,
            reset = 2,
            restoreShort = 0,
            restoreLong = 0,
            displayCode = 303,
            typeCode = 0,
        ),
    ),
    val subRace: String = "",
    val unarmoredStrikeDieNumber: Int = 1,
    val unarmoredStrikeDieSize: Int = 1,
)
