package io.github.arhor.dnd.companion.data.legacy

import io.github.arhor.dnd.companion.domain.Character
import io.github.arhor.dnd.companion.domain.ClassEntry
import io.github.arhor.dnd.companion.domain.Resource
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.Instant

class LegacyCharacterSnapshotReaderTest {
    @Test
    fun readsLegacyCharacterRow() {
        val character = Character().apply {
            initMiscMod = 2
            currentHealth = 17
            maxHealth = 24
            showDeathSaves = false
            movementMode = "Speed"
            pagePosition = intArrayOf(2, 3, 4, 5, 1)
            noteList.setNote(15, "Aria")
            noteList.setNote(16, "Wizard 3")
            noteList.setResource(0, 25)
            featCode.add(4)
            customData.race = "Elf"
            customData.background = "Sage"
            customData.classFeatures = mutableListOf("Feature")
            customData.classList.add(
                ClassEntry().apply {
                    className = "Wizard"
                    archetype = "Evoker"
                    level = 3
                    spellProgression = 1
                    roundUp = true
                },
            )
            classResource.setResources(listOf(Resource(1, 3, "Rage", 2, 1)))
        }

        val row = legacyRow(character)
        val snapshot = LegacyCharacterSnapshotReader.toSnapshot { row[it] }

        assertEquals("Aria", snapshot.characterName())
        assertEquals("Wizard 3", snapshot.levelText())
        assertEquals(2, snapshot.initMiscMod)
        assertEquals(17, snapshot.currentHealth)
        assertEquals(24, snapshot.maxHealth)
        assertFalse(snapshot.showDeathSaves)
        assertEquals(listOf(2, 3, 4, 5, 1), snapshot.pagePositions)
        assertEquals(25, snapshot.notes.resources[0])
        assertEquals(listOf(4), snapshot.featCodes)
        assertEquals("Elf", snapshot.customData.race)
        assertEquals("Sage", snapshot.customData.background)
        assertEquals("Evoker", snapshot.customData.classList.single().archetype)
        assertTrue(snapshot.resources.resources.isEmpty())
        assertEquals("Rage", snapshot.customData.resourceList.last().name)
    }

    @Test
    fun parsesLegacyTimestampAsUtc() {
        assertEquals(
            Instant.parse("2026-12-31T23:59:58Z").toEpochMilli(),
            LegacyCharacterSnapshotReader.timestampToMillis("2026-12-31 23:59:58"),
        )
        assertEquals(0L, LegacyCharacterSnapshotReader.timestampToMillis("not-a-date"))
        assertEquals(0L, LegacyCharacterSnapshotReader.timestampToMillis(null))
    }

    private fun legacyRow(character: Character): Map<String, String?> = mapOf(
        "initMiscMod" to character.initMiscMod.toString(),
        "improvedInitiative" to character.improvedInitiative.toString(),
        "currentHealth" to character.currentHealth.toString(),
        "maxHealth" to character.maxHealth.toString(),
        "currentTempHP" to character.currentTempHP.toString(),
        "armorBonus" to character.armorBonus.toString(),
        "shieldBonus" to character.shieldBonus.toString(),
        "miscArmorBonus" to character.miscArmorBonus.toString(),
        "maxDex" to character.maxDex.toString(),
        "proficiencyBonus" to character.proficiencyBonus.toString(),
        "miscSpellAttackBonus" to character.miscSpellAttackBonus.toString(),
        "miscSpellDCBonus" to character.miscSpellDCBonus.toString(),
        "castingStatCode" to character.castingStatCode.toString(),
        "offenseAbilityDisplay" to character.offenseAbilityDisplay.toString(),
        "deathSaveSuccesses" to character.deathSaveSuccesses.toString(),
        "deathSaveFailures" to character.deathSaveFailures.toString(),
        "showDeathSaves" to character.showDeathSaves.toString(),
        "baseSpeed" to character.baseSpeed.toString(),
        "speedMiscMod" to character.speedMiscMod.toString(),
        "movementMode" to character.movementMode,
        "raceCode" to character.raceCode.toString(),
        "subraceCode" to character.subraceCode.toString(),
        "backgroundCode" to character.backgroundCode.toString(),
        "pagePosition0" to character.pagePosition[0].toString(),
        "pagePosition1" to character.pagePosition[1].toString(),
        "pagePosition2" to character.pagePosition[2].toString(),
        "pagePosition3" to character.pagePosition[3].toString(),
        "pagePosition4" to character.pagePosition[4].toString(),
        "unarmoredDefense" to character.unarmoredDefense.toString(),
        "featCode" to "4⊟" + legacyCustomDataString(character),
        "multiclassFeatures" to character.classTracker.print(false),
        "weaponList" to character.weaponList.print(false),
        "abilityScores" to character.abilityScores.print(false),
        "skillInfo" to character.skillInfo.print(false),
        "spellList" to character.spellList.print(false),
        "noteList" to character.noteList.print(false),
        "hitDiceList" to character.hitDiceList.print(false),
        "classResource" to character.classResource.print(false),
    )

    private fun legacyCustomDataString(character: Character): String {
        val customData = character.customData
        val zeros = List(9) { "0" }.joinToString("⊠")
        return listOf(
            customData.classList.joinToString("⊠"),
            customData.classFeatures.joinToString("⊠"),
            "",
            customData.feats.joinToString("⊠"),
            "",
            customData.classWeaponsUseUnarmedDamage.joinToString("⊠"),
            customData.classWeaponsMeleeCanUseDex.joinToString("⊠"),
            customData.race,
            customData.subRace,
            customData.background,
            zeros,
            zeros,
            customData.abilityScoreMaximum.joinToString("⊠"),
            customData.abilityModifierToInitiative.toString(),
            customData.mediumArmorMaxDex.toString(),
            customData.hitPointsLevelUpBonus.toString(),
            customData.unarmoredStrikeDieNumber.toString(),
            customData.unarmoredStrikeDieSize.toString(),
            customData.armorType.toString(),
        ).joinToString("⊟")
    }
}
