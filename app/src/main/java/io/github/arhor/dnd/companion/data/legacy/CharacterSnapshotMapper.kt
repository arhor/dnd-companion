package io.github.arhor.dnd.companion.data.legacy

import io.github.arhor.dnd.companion.data.local.database.model.AbilityScoresState
import io.github.arhor.dnd.companion.data.local.database.model.CharacterSnapshot
import io.github.arhor.dnd.companion.data.local.database.model.ClassEntryState
import io.github.arhor.dnd.companion.data.local.database.model.ClassState
import io.github.arhor.dnd.companion.data.local.database.model.CustomDataState
import io.github.arhor.dnd.companion.data.local.database.model.DamageDieState
import io.github.arhor.dnd.companion.data.local.database.model.HitDieState
import io.github.arhor.dnd.companion.data.local.database.model.NotesState
import io.github.arhor.dnd.companion.data.local.database.model.ResourceEntryState
import io.github.arhor.dnd.companion.data.local.database.model.ResourceState
import io.github.arhor.dnd.companion.data.local.database.model.ResourcesState
import io.github.arhor.dnd.companion.data.local.database.model.SkillState
import io.github.arhor.dnd.companion.data.local.database.model.SkillsState
import io.github.arhor.dnd.companion.data.local.database.model.SpellState
import io.github.arhor.dnd.companion.data.local.database.model.SpellsState
import io.github.arhor.dnd.companion.data.local.database.model.WeaponState
import io.github.arhor.dnd.companion.domain.AttackPane
import io.github.arhor.dnd.companion.domain.Character
import io.github.arhor.dnd.companion.domain.CharacterFeats
import io.github.arhor.dnd.companion.domain.CharacterHitDice
import io.github.arhor.dnd.companion.domain.CharacterNotes
import io.github.arhor.dnd.companion.domain.CharacterResources
import io.github.arhor.dnd.companion.domain.CharacterSkills
import io.github.arhor.dnd.companion.domain.CharacterSpells
import io.github.arhor.dnd.companion.domain.CharacterStats
import io.github.arhor.dnd.companion.domain.ClassEntry
import io.github.arhor.dnd.companion.domain.CustomData
import io.github.arhor.dnd.companion.domain.DamageDie
import io.github.arhor.dnd.companion.domain.MulticlassData
import io.github.arhor.dnd.companion.domain.Resource
import io.github.arhor.dnd.companion.domain.ResourceEntry
import io.github.arhor.dnd.companion.domain.SingleClass
import io.github.arhor.dnd.companion.domain.Spell
import io.github.arhor.dnd.companion.domain.Weapon

object CharacterSnapshotMapper {
    fun toSnapshot(character: Character): CharacterSnapshot {
        val stats = character.abilityScores
        val skills = character.skillInfo
        val spells = character.spellList
        val notes = character.noteList
        val resources = character.classResource
        val customData = character.customData

        return CharacterSnapshot(
            initMiscMod = character.initMiscMod,
            improvedInitiative = character.improvedInitiative,
            currentHealth = character.currentHealth,
            maxHealth = character.maxHealth,
            currentTempHP = character.currentTempHP,
            armorBonus = character.armorBonus,
            shieldBonus = character.shieldBonus,
            miscArmorBonus = character.miscArmorBonus,
            maxDex = character.maxDex,
            proficiencyBonus = character.proficiencyBonus,
            miscSpellAttackBonus = character.miscSpellAttackBonus,
            miscSpellDCBonus = character.miscSpellDCBonus,
            castingStatCode = character.castingStatCode,
            offenseAbilityDisplay = character.offenseAbilityDisplay,
            deathSaveSuccesses = character.deathSaveSuccesses,
            deathSaveFailures = character.deathSaveFailures,
            showDeathSaves = character.showDeathSaves,
            baseSpeed = character.baseSpeed,
            speedMiscMod = character.speedMiscMod,
            movementMode = character.movementMode,
            raceCode = character.raceCode,
            subraceCode = character.subraceCode,
            backgroundCode = character.backgroundCode,
            pagePositions = character.pagePosition.toList(),
            unarmoredDefense = character.unarmoredDefense,
            featCodes = character.featCode.getFeats().filter { it >= 0 }.toList(),
            multiclass = character.classTracker.data.map { singleClass ->
                ClassState(
                    level = singleClass.level,
                    classCode = singleClass.classCode,
                    archetypeCode = singleClass.archetypeCode,
                    featureACodes = singleClass.featureA.filterNotNull().filter { it >= 0 },
                    featureBCodes = singleClass.featureB.filterNotNull().filter { it >= 0 },
                )
            },
            weapons = character.weaponList.weaponList.map { weapon ->
                WeaponState(
                    name = weapon.name,
                    range = weapon.range,
                    type = weapon.type,
                    abilityCode = weapon.abilityCode,
                    attackMagicBonus = weapon.attackMagicBonus,
                    attackMiscBonus = weapon.attackMiscBonus,
                    damageMagicBonus = weapon.damageMagicBonus,
                    damageMiscBonus = weapon.damageMiscBonus,
                    proficient = weapon.proficient,
                    damageAddAbility = weapon.damageAddAbility,
                    damageDice = weapon.damageDice.map { die ->
                        DamageDieState(number = die.number, size = die.size)
                    },
                    totalDamageDice = weapon.totalDamageDice,
                )
            },
            abilityScores = AbilityScoresState(
                scores = stats.getAllScores().toList(),
                saves = stats.getAllSaves().toList(),
                saveBonuses = stats.getAllBonus().toList(),
                abilityToAllSaves = stats.getAbilityToAllSaves(),
            ),
            skills = SkillsState(
                skills = List(19) { index ->
                    SkillState(
                        proficient = skills.getSkill(index),
                        bonus = skills.getBonus(index),
                        doubleProficiency = skills.getDouble(index),
                        halfProficiency = skills.getHalf(index),
                        roundUp = skills.getRoundUp(index),
                    )
                },
            ),
            spells = SpellsState(
                remaining = spells.remaining.toList(),
                showLevel = spells.show_level.toList(),
                customSlots = spells.custom_slots.toList(),
                customRestoreOnRest = spells.custom_restore_on_rest.toList(),
                progression = spells.progression,
                casterLevel = spells.caster_level,
                hideCantrips = spells.hide_cantrips,
                spells = spells.spells_known.flatMap { levelSpells ->
                    levelSpells.map { spell ->
                        SpellState(
                            level = spell.level,
                            name = spell.name,
                            range = spell.range,
                            castingTime = spell.casting_time,
                            save = spell.save,
                            duration = spell.duration,
                            text = spell.text,
                            prepared = spell.prepared,
                            color = spell.color,
                        )
                    }
                },
            ),
            notes = NotesState(
                notes = notes.getAllNotes().toList(),
                resources = notes.getAllResources().toList(),
            ),
            hitDice = List(character.hitDiceList.count()) { index ->
                HitDieState(
                    number = character.hitDiceList.getNumber(index),
                    size = character.hitDiceList.getSize(index),
                    remaining = character.hitDiceList.getRemaining(index),
                )
            },
            resources = ResourcesState(
                defense = List(6) { index -> resources.getDefenseResource(index) },
                offense = List(3) { index -> resources.getOffenseResource(index) },
                spells = List(3) { index -> resources.getSpellResource(index) },
                resources = resources.resources.map { resource ->
                    ResourceState(
                        id = resource.id,
                        value = resource.value,
                        name = resource.name,
                        remaining = resource.remaining,
                        extra = resource.extra,
                    )
                },
            ),
            customData = CustomDataState(
                abilityModifierToInitiative = customData.abilityModifierToInitiative,
                abilityScoreMaximum = customData.abilityScoreMaximum.toList(),
                armorType = customData.armorType,
                background = customData.background,
                classFeatures = customData.classFeatures.toList(),
                classList = customData.classList.map { classEntry ->
                    ClassEntryState(
                        className = classEntry.className,
                        archetype = classEntry.archetype,
                        level = classEntry.level,
                        spellProgression = classEntry.spellProgression,
                        roundUp = classEntry.roundUp,
                    )
                },
                classWeaponsMeleeCanUseDex = customData.classWeaponsMeleeCanUseDex.toList(),
                classWeaponsUseUnarmedDamage = customData.classWeaponsUseUnarmedDamage.toList(),
                feats = customData.feats.toList(),
                globalAttackBonus = customData.globalAttackBonus.map { it.toList() },
                globalDamageBonus = customData.globalDamageBonus.map { it.toList() },
                hitPointsLevelUpBonus = customData.hitPointsLevelUpBonus,
                mediumArmorMaxDex = customData.mediumArmorMaxDex,
                menuSelections = customData.menuSelections.mapValues { it.value.toMutableList() },
                race = customData.race,
                resourceList = customData.resourceList.map { resource ->
                    ResourceEntryState(
                        name = resource.name,
                        displayName = resource.displayName,
                        max = resource.max,
                        current = resource.current,
                        dieSize = resource.dieSize,
                        reset = resource.reset,
                        restoreShort = resource.restoreShort,
                        restoreLong = resource.restoreLong,
                        displayCode = resource.displayCode,
                        typeCode = resource.typeCode,
                    )
                },
                subRace = customData.subRace,
                unarmoredStrikeDieNumber = customData.unarmoredStrikeDieNumber,
                unarmoredStrikeDieSize = customData.unarmoredStrikeDieSize,
            ),
        )
    }

    fun apply(snapshot: CharacterSnapshot, character: Character) {
        character.initMiscMod = snapshot.initMiscMod
        character.improvedInitiative = snapshot.improvedInitiative
        character.currentHealth = snapshot.currentHealth
        character.maxHealth = snapshot.maxHealth
        character.currentTempHP = snapshot.currentTempHP
        character.armorBonus = snapshot.armorBonus
        character.shieldBonus = snapshot.shieldBonus
        character.miscArmorBonus = snapshot.miscArmorBonus
        character.maxDex = snapshot.maxDex
        character.proficiencyBonus = snapshot.proficiencyBonus
        character.miscSpellAttackBonus = snapshot.miscSpellAttackBonus
        character.miscSpellDCBonus = snapshot.miscSpellDCBonus
        character.castingStatCode = snapshot.castingStatCode
        character.offenseAbilityDisplay = snapshot.offenseAbilityDisplay
        character.deathSaveSuccesses = snapshot.deathSaveSuccesses
        character.deathSaveFailures = snapshot.deathSaveFailures
        character.showDeathSaves = snapshot.showDeathSaves
        character.baseSpeed = snapshot.baseSpeed
        character.speedMiscMod = snapshot.speedMiscMod
        character.movementMode = snapshot.movementMode
        character.raceCode = snapshot.raceCode
        character.subraceCode = snapshot.subraceCode
        character.backgroundCode = snapshot.backgroundCode
        character.pagePosition = snapshot.pagePositions.padded(5, 1).toIntArray()
        character.unarmoredDefense = snapshot.unarmoredDefense

        val characterFeats = CharacterFeats()
        snapshot.featCodes.filter { it >= 0 }.forEach(characterFeats::add)
        character.featCode = characterFeats

        val multiclass = MulticlassData()
        snapshot.multiclass.forEach { state ->
            val singleClass = SingleClass(
                level = state.level,
                classCode = state.classCode,
                archetypeCode = state.archetypeCode,
                featureACodesCount = 0,
                featureBCodesCount = 0,
                featureACodes = mutableListOf(),
                featureBCodes = mutableListOf(),
            )
            singleClass.featureA.addAll(state.featureACodes.filter { it >= 0 })
            singleClass.featureB.addAll(state.featureBCodes.filter { it >= 0 })
            multiclass.data.add(singleClass)
        }
        multiclass.totalClasses = multiclass.data.size
        multiclass.totalLevel = multiclass.data.sumOf { it.level }
        character.classTracker = multiclass

        val attackPane = AttackPane()
        snapshot.weapons.forEach { state ->
            val weapon = Weapon().apply {
                name = state.name
                range = state.range
                type = state.type
                abilityCode = state.abilityCode
                attackMagicBonus = state.attackMagicBonus
                attackMiscBonus = state.attackMiscBonus
                damageMagicBonus = state.damageMagicBonus
                damageMiscBonus = state.damageMiscBonus
                proficient = state.proficient
                damageAddAbility = state.damageAddAbility
                damageDice = state.damageDice.map { DamageDie(it.number, it.size) }.toMutableList()
                totalDamageDice = state.totalDamageDice
            }
            attackPane.addWeapon(weapon)
        }
        character.weaponList = attackPane

        val scores = snapshot.abilityScores
        val scoreValues = scores.scores.padded(6, 10)
        val stats = CharacterStats(
            scoreValues[0],
            scoreValues[1],
            scoreValues[2],
            scoreValues[3],
            scoreValues[4],
            scoreValues[5],
        )
        val saves = scores.saves.padded(6, false)
        val bonuses = scores.saveBonuses.padded(6, 0)
        for (index in 0 until 6) {
            stats.setSave(index, saves[index])
            stats.setBonus(index, bonuses[index])
        }
        stats.restoreAbilityToAllSaves(scores.abilityToAllSaves)
        character.abilityScores = stats

        val skillSnapshot = snapshot.skills.skills
        val skillInfo = CharacterSkills()
        for (index in 0 until 19) {
            val skill = skillSnapshot.getOrElse(index) { SkillState() }
            skillInfo.setSkill(index, skill.proficient)
            skillInfo.setBonus(index, skill.bonus)
            skillInfo.setDouble(index, skill.doubleProficiency)
            skillInfo.setHalf(index, skill.halfProficiency)
            skillInfo.setRoundUp(index, skill.roundUp)
        }
        character.skillInfo = skillInfo

        val spellSnapshot = snapshot.spells
        val spellList = CharacterSpells()
        spellList.remaining = spellSnapshot.remaining.padded(10, 0).toIntArray()
        spellList.show_level = spellSnapshot.showLevel.padded(10, false).toBooleanArray()
        spellList.custom_slots = spellSnapshot.customSlots.padded(9, 0).toIntArray()
        spellList.custom_restore_on_rest = spellSnapshot.customRestoreOnRest.padded(9, 0).toIntArray()
        spellList.progression = spellSnapshot.progression
        spellList.caster_level = spellSnapshot.casterLevel
        spellList.hide_cantrips = spellSnapshot.hideCantrips
        val spellsByLevel = MutableList(10) { mutableListOf<Spell>() }
        spellSnapshot.spells.forEach { state ->
            if (state.name.isEmpty()) {
                return@forEach
            }
            val spell = Spell(state.level, state.name).apply {
                range = state.range
                casting_time = state.castingTime
                save = state.save
                duration = state.duration
                text = state.text
                prepared = state.prepared
                color = state.color
            }
            spellsByLevel[state.level.coerceIn(0, 9)].add(spell)
        }
        spellList.spells_known = spellsByLevel
        character.spellList = spellList

        val notes = CharacterNotes()
        snapshot.notes.notes.forEachIndexed { index, value ->
            if (index < 17) {
                notes.setNote(index, value)
            }
        }
        snapshot.notes.resources.padded(6, 0).forEachIndexed { index, value ->
            notes.setResource(index, value)
        }
        character.noteList = notes

        val hitDice = CharacterHitDice()
        while (hitDice.count() > 0) {
            hitDice.removeDie(0)
        }
        snapshot.hitDice.forEachIndexed { index, die ->
            hitDice.addDie(die.number, die.size)
            hitDice.setRemaining(index, die.remaining)
        }
        character.hitDiceList = hitDice

        val resources = CharacterResources()
        snapshot.resources.defense.padded(6, -1).forEachIndexed { index, value ->
            resources.setDefenseResource(index, value)
        }
        snapshot.resources.offense.padded(3, 0).forEachIndexed { index, value ->
            resources.setOffenseResource(index, value)
        }
        snapshot.resources.spells.padded(3, 0).forEachIndexed { index, value ->
            resources.setSpellResource(index, value)
        }
        resources.setResources(
            snapshot.resources.resources.map { state ->
                Resource(state.id, state.value, state.name, state.remaining, state.extra)
            },
        )
        character.classResource = resources

        val customData = snapshot.customData
        val data = CustomData().apply {
            abilityModifierToInitiative = customData.abilityModifierToInitiative
            abilityScoreMaximum = customData.abilityScoreMaximum.padded(6, 20).toIntArray()
            armorType = customData.armorType
            background = customData.background
            classFeatures = customData.classFeatures.toMutableList()
            classList = customData.classList.map { state ->
                ClassEntry().apply {
                    className = state.className
                    archetype = state.archetype
                    level = state.level
                    spellProgression = state.spellProgression
                    roundUp = state.roundUp
                }
            }.toMutableList()
            classWeaponsMeleeCanUseDex = customData.classWeaponsMeleeCanUseDex.toMutableList()
            classWeaponsUseUnarmedDamage = customData.classWeaponsUseUnarmedDamage.toMutableList()
            feats = customData.feats.toMutableList()
            globalAttackBonus = Array(3) { row ->
                (customData.globalAttackBonus.getOrNull(row)?.padded(3, 0) ?: List(3) { 0 }).toIntArray()
            }
            globalDamageBonus = Array(3) { row ->
                (customData.globalDamageBonus.getOrNull(row)?.padded(3, 0) ?: List(3) { 0 }).toIntArray()
            }
            hitPointsLevelUpBonus = customData.hitPointsLevelUpBonus
            mediumArmorMaxDex = customData.mediumArmorMaxDex
            menuSelections = HashMap<String, List<String>>().apply {
                customData.menuSelections.forEach { (key, value) -> put(key, value.toMutableList()) }
            }
            race = customData.race
            resourceList = customData.resourceList.map { state ->
                ResourceEntry().apply {
                    name = state.name
                    displayName = state.displayName
                    max = state.max
                    current = state.current
                    dieSize = state.dieSize
                    reset = state.reset
                    restoreShort = state.restoreShort
                    restoreLong = state.restoreLong
                    displayCode = state.displayCode
                    typeCode = state.typeCode
                }
            }.toMutableList()
            subRace = customData.subRace
            unarmoredStrikeDieNumber = customData.unarmoredStrikeDieNumber
            unarmoredStrikeDieSize = customData.unarmoredStrikeDieSize
        }
        character.customData = data
        character.transferResourcesToCustomData()
    }

    private fun List<Int>.padded(size: Int, defaultValue: Int): List<Int> =
        List(size) { index -> getOrElse(index) { defaultValue } }

    private fun List<Boolean>.padded(size: Int, defaultValue: Boolean): List<Boolean> =
        List(size) { index -> getOrElse(index) { defaultValue } }
}

fun CharacterSnapshot.characterName(): String = notes.notes.getOrNull(15).orEmpty()

fun CharacterSnapshot.levelText(): String = notes.notes.getOrNull(16).orEmpty()
