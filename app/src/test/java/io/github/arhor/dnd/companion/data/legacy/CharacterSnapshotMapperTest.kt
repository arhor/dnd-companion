package io.github.arhor.dnd.companion.data.legacy

import io.github.arhor.dnd.companion.domain.Character
import io.github.arhor.dnd.companion.domain.ClassEntry
import io.github.arhor.dnd.companion.domain.DamageDie
import io.github.arhor.dnd.companion.domain.ResourceEntry
import io.github.arhor.dnd.companion.domain.SingleClass
import io.github.arhor.dnd.companion.data.local.database.model.SpellState
import io.github.arhor.dnd.companion.domain.Spell
import io.github.arhor.dnd.companion.domain.Weapon
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class CharacterSnapshotMapperTest {
    @Test
    fun roundTripsCharacterState() {
        val character = Character().apply {
            initMiscMod = 2
            improvedInitiative = 1
            currentHealth = 17
            maxHealth = 24
            currentTempHP = 3
            armorBonus = 12
            shieldBonus = 2
            miscArmorBonus = 1
            maxDex = 3
            proficiencyBonus = 4
            miscSpellAttackBonus = 1
            miscSpellDCBonus = 2
            castingStatCode = 4
            offenseAbilityDisplay = 1
            deathSaveSuccesses = 2
            deathSaveFailures = 1
            showDeathSaves = false
            baseSpeed = 25
            speedMiscMod = 5
            movementMode = "Swim"
            raceCode = 3
            subraceCode = 7
            backgroundCode = 2
            pagePosition = intArrayOf(2, -1, 3, 4, 5)
            unarmoredDefense = 1
            saveToDB = 4095
            featCode.add(4)
            featCode.add(11)
            classTracker.data.add(
                SingleClass(
                    level = 3,
                    classCode = 2,
                    archetypeCode = 1,
                    featureACodesCount = 0,
                    featureBCodesCount = 0,
                    featureACodes = mutableListOf(),
                    featureBCodes = mutableListOf(),
                ).apply {
                    featureA.add(5)
                    featureB.add(9)
                },
            )
            classTracker.totalClasses = 1
            classTracker.totalLevel = 3
            weaponList.addWeapon(
                Weapon("Longsword", "Melee", 1, 0, 1, 8).apply {
                    attackMagicBonus = 1
                    damageMiscBonus = 2
                    damageDice = mutableListOf(DamageDie(1, 8), DamageDie(1, 6))
                    totalDamageDice = 2
                },
            )
            abilityScores.setScore(0, 18)
            abilityScores.setSave(0, true)
            abilityScores.setBonus(0, 3)
            abilityScores.setAbilityToAllSaves(2)
            skillInfo.setSkill(0, true)
            skillInfo.setBonus(0, 5)
            skillInfo.setDouble(0, true)
            skillInfo.setHalf(1, true)
            skillInfo.setRoundUp(1, true)
            spellList.remaining[1] = 2
            spellList.show_level[1] = true
            spellList.custom_slots[0] = 1
            spellList.custom_restore_on_rest[0] = 1
            spellList.progression = 1
            spellList.caster_level = 5
            spellList.hide_cantrips = true
            spellList.spells_known[1].add(
                Spell(1, "Magic Missile").apply {
                    range = "120 feet"
                    casting_time = "1 action"
                    save = ""
                    duration = "Instantaneous"
                    text = "Three glowing darts"
                    prepared = false
                    color = 3
                },
            )
            noteList.setNote(15, "Aria")
            noteList.setNote(16, "Wizard 3")
            noteList.setResource(0, 25)
            hitDiceList.removeDie(0)
            hitDiceList.addDie(2, 10)
            hitDiceList.setRemaining(0, 1)
            classResource.setDefenseResource(0, 2)
            classResource.setOffenseResource(0, 4)
            classResource.setSpellResource(0, 6)
            classResource.setResources(listOf(io.github.arhor.dnd.companion.domain.Resource(1, 3, "Rage", 2, 1)))
            customData.abilityModifierToInitiative = 1
            customData.abilityScoreMaximum[0] = 22
            customData.armorType = 2
            customData.background = "Sage"
            customData.classFeatures = mutableListOf("Feature")
            customData.classList = mutableListOf(
                ClassEntry().apply {
                    className = "Wizard"
                    archetype = "Evoker"
                    level = 3
                    spellProgression = 1
                    roundUp = true
                },
            )
            customData.classWeaponsMeleeCanUseDex = mutableListOf("rapier")
            customData.classWeaponsUseUnarmedDamage = mutableListOf("monk")
            customData.feats = mutableListOf("Lucky")
            customData.globalAttackBonus[0][0] = 1
            customData.globalDamageBonus[0][0] = 2
            customData.hitPointsLevelUpBonus = 3
            customData.mediumArmorMaxDex = 1
            customData.menuSelections["menu"] = mutableListOf("a", "b")
            customData.race = "Elf"
            customData.resourceList = mutableListOf(
                ResourceEntry().apply {
                    name = "Ki"
                    displayName = "Ki Points"
                    max = 5
                    current = 4
                    dieSize = 6
                    reset = 2
                    restoreShort = 1
                    restoreLong = 5
                    displayCode = 303
                    typeCode = 1
                },
            )
            customData.subRace = "High Elf"
            customData.unarmoredStrikeDieNumber = 1
            customData.unarmoredStrikeDieSize = 4
        }
        character.transferResourcesToCustomData()

        val snapshot = CharacterSnapshotMapper.toSnapshot(character)
        assertEquals("Aria", snapshot.characterName())
        assertEquals("Wizard 3", snapshot.levelText())

        val restored = Character()
        CharacterSnapshotMapper.apply(snapshot, restored)

        assertEquals(snapshot, CharacterSnapshotMapper.toSnapshot(restored))
        assertEquals(2, restored.initMiscMod)
        assertEquals(17, restored.currentHealth)
        assertFalse(restored.showDeathSaves)
        assertEquals("Swim", restored.movementMode)
        assertArrayEquals(intArrayOf(2, -1, 3, 4, 5), restored.pagePosition)
        assertEquals(2, restored.featCode.size())
        assertEquals(3, restored.classTracker.totalLevel)
        assertEquals(5, restored.classTracker.getFeature(2, 0, 0))
        assertEquals(9, restored.classTracker.getFeature(2, 1, 0))
        assertEquals("Longsword", restored.weaponList.getWeaponName(0))
        assertEquals(1, restored.weaponList.getWeapon(0).attackMagicBonus)
        assertEquals(2, restored.weaponList.getWeapon(0).damageMiscBonus)
        assertEquals(2, restored.weaponList.getWeapon(0).totalDamageDice)
        assertEquals(18, restored.abilityScores.getScore(0))
        assertTrue(restored.abilityScores.getSave(0))
        assertEquals(3, restored.abilityScores.getBonus(0))
        assertEquals(2, restored.abilityScores.getAbilityToAllSaves())
        assertTrue(restored.skillInfo.getSkill(0))
        assertEquals(5, restored.skillInfo.getBonus(0))
        assertTrue(restored.skillInfo.getDouble(0))
        assertTrue(restored.skillInfo.getHalf(1))
        assertTrue(restored.skillInfo.getRoundUp(1))
        assertEquals(2, restored.spellList.getSpellSlotsRemaining(1))
        assertTrue(restored.spellList.spellLevelIsShown(1))
        assertEquals(1, restored.spellList.getCustomSlots(0))
        assertEquals("Magic Missile", restored.spellList.getSpellName(1, 0))
        assertFalse(restored.spellList.getLevelSpellsPrepared(1)[0])
        assertEquals("Aria", restored.noteList.getNote(15))
        assertEquals(25, restored.noteList.getResource(0))
        assertEquals(2, restored.hitDiceList.getNumber(0))
        assertEquals(10, restored.hitDiceList.getSize(0))
        assertEquals(1, restored.hitDiceList.getRemaining(0))
        assertEquals(2, restored.classResource.getDefenseResource(0))
        assertEquals(4, restored.classResource.getOffenseResource(0))
        assertEquals(6, restored.classResource.getSpellResource(0))
        assertTrue(restored.classResource.getResources().isEmpty())
        assertEquals(1, restored.customData.abilityModifierToInitiative)
        assertEquals(22, restored.customData.abilityScoreMaximum[0])
        assertEquals("Sage", restored.customData.background)
        assertEquals("Feature", restored.customData.classFeatures.single())
        assertEquals("Evoker", restored.customData.classList.single().archetype)
        assertEquals(listOf("a", "b"), restored.customData.menuSelections["menu"])
        assertEquals(listOf("Ki", "Rage"), restored.customData.resourceList.map { it.name })
        assertEquals(1, restored.customData.globalAttackBonus[0][0])
        assertEquals(2, restored.customData.globalDamageBonus[0][0])
    }

    @Test
    fun applyTransfersLegacyClassResourcesToCustomData() {
        val character = Character().apply {
            classResource.setResources(
                listOf(io.github.arhor.dnd.companion.domain.Resource(1, 3, "Rage", 2, 1)),
            )
        }

        val snapshot = CharacterSnapshotMapper.toSnapshot(character)
        val restored = Character()
        CharacterSnapshotMapper.apply(snapshot, restored)

        assertTrue(restored.classResource.getResources().isEmpty())
        assertEquals("Rage", restored.customData.resourceList.last().name)
        assertEquals(3, restored.customData.resourceList.last().max)
        assertEquals(2, restored.customData.resourceList.last().current)
    }

    @Test
    fun applyRestoresMutableMenuSelectionLists() {
        val character = Character().apply {
            customData.menuSelections["single"] = mutableListOf("Defense")
            customData.menuSelections["empty"] = mutableListOf()
        }
        val snapshot = CharacterSnapshotMapper.toSnapshot(character)
        val restored = Character()
        CharacterSnapshotMapper.apply(snapshot, restored)

        val single = restored.customData.menuSelections.getValue("single")
        single.add("Archery")
        val empty = restored.customData.menuSelections.getValue("empty")
        empty.add("Dueling")

        assertEquals(listOf("Defense", "Archery"), single)
        assertEquals(listOf("Dueling"), empty)
    }

    @Test
    fun applyMatchesLegacyNormalizationForEdgeValues() {
        val character = Character().apply {
            hitDiceList.removeDie(0)
            featCode.add(4)
            weaponList.addWeapon(Weapon("Longsword", "Melee", 1, 0, 1, 6))
        }
        val base = CharacterSnapshotMapper.toSnapshot(character)
        val snapshot = base.copy(
            featCodes = listOf(-1, 4),
            weapons = base.weapons.map { it.copy(totalDamageDice = 3) },
            abilityScores = base.abilityScores.copy(abilityToAllSaves = 9),
            spells = base.spells.copy(
                spells = listOf(
                    SpellState(
                        level = 1,
                        name = "",
                        range = "",
                        castingTime = "",
                        save = "",
                        duration = "",
                        text = "",
                        prepared = true,
                        color = 0,
                    ),
                    SpellState(
                        level = 1,
                        name = "Magic Missile",
                        range = "",
                        castingTime = "",
                        save = "",
                        duration = "",
                        text = "",
                        prepared = true,
                        color = 0,
                    ),
                ),
            ),
        )

        val restored = Character()
        CharacterSnapshotMapper.apply(snapshot, restored)

        assertEquals(0, restored.hitDiceList.count())
        assertEquals(9, restored.abilityScores.getAbilityToAllSaves())
        assertEquals(1, restored.featCode.size())
        assertEquals(4, restored.featCode.get(0))
        assertEquals(3, restored.weaponList.getWeapon(0).totalDamageDice)
        assertEquals(1, restored.weaponList.getWeapon(0).damageDice.size)
        assertEquals(1, restored.spellList.getSlotsUsed(1))
        assertEquals("Magic Missile", restored.spellList.getSpellName(1, 0))
    }
}
