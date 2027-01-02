package io.github.arhor.dnd.companion.data.legacy

import io.github.arhor.dnd.companion.data.local.database.model.CharacterSnapshot
import io.github.arhor.dnd.companion.domain.AttackPane
import io.github.arhor.dnd.companion.domain.Character
import io.github.arhor.dnd.companion.domain.CharacterHitDice
import io.github.arhor.dnd.companion.domain.CharacterNotes
import io.github.arhor.dnd.companion.domain.CharacterResources
import io.github.arhor.dnd.companion.domain.CharacterSkills
import io.github.arhor.dnd.companion.domain.CharacterSpells
import io.github.arhor.dnd.companion.domain.CharacterStats
import io.github.arhor.dnd.companion.domain.MulticlassData
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.Locale
import java.util.TimeZone

object LegacyCharacterSnapshotReader {
    fun toSnapshot(row: (String) -> String?): CharacterSnapshot {
        val character = Character()
        character.initMiscMod = parseInt(row("initMiscMod"))
        character.improvedInitiative = parseInt(row("improvedInitiative"))
        character.currentHealth = parseInt(row("currentHealth"))
        character.maxHealth = parseInt(row("maxHealth"))
        character.currentTempHP = parseInt(row("currentTempHP"))
        character.armorBonus = parseInt(row("armorBonus"))
        character.shieldBonus = parseInt(row("shieldBonus"))
        character.miscArmorBonus = parseInt(row("miscArmorBonus"))
        character.maxDex = parseInt(row("maxDex"))
        character.proficiencyBonus = parseInt(row("proficiencyBonus"))
        character.miscSpellAttackBonus = parseInt(row("miscSpellAttackBonus"))
        character.miscSpellDCBonus = parseInt(row("miscSpellDCBonus"))
        character.castingStatCode = parseInt(row("castingStatCode"))
        character.offenseAbilityDisplay = parseInt(row("offenseAbilityDisplay"))
        character.deathSaveSuccesses = parseInt(row("deathSaveSuccesses"))
        character.deathSaveFailures = parseInt(row("deathSaveFailures"))
        character.showDeathSaves = parseBoolean(row("showDeathSaves"))
        character.baseSpeed = parseInt(row("baseSpeed"))
        character.speedMiscMod = parseInt(row("speedMiscMod"))
        character.movementMode = row("movementMode") ?: ""
        character.raceCode = parseInt(row("raceCode"))
        character.subraceCode = parseInt(row("subraceCode"))
        character.backgroundCode = parseInt(row("backgroundCode"))
        for (index in 0 until 5) {
            character.pagePosition[index] = parseInt(row("pagePosition$index"))
        }
        character.unarmoredDefense = parseInt(row("unarmoredDefense"))
        character.updateFeatCodesAndCustomData(row("featCode"))
        character.classTracker = MulticlassData(row("multiclassFeatures"))
        character.weaponList = AttackPane(row("weaponList"))
        character.abilityScores = CharacterStats(row("abilityScores"))
        character.skillInfo = CharacterSkills(row("skillInfo"))
        character.spellList = CharacterSpells(row("spellList"))
        character.noteList = CharacterNotes(row("noteList"))
        character.hitDiceList = CharacterHitDice(row("hitDiceList"))
        character.classResource = CharacterResources(row("classResource"))
        character.transferResourcesToCustomData()
        return CharacterSnapshotMapper.toSnapshot(character)
    }

    fun timestampToMillis(value: String?): Long {
        if (value.isNullOrBlank()) {
            return 0L
        }
        val formats = listOf("yyyy-MM-dd HH:mm:ss", "yyyy-MM-dd HH:mm:ss.SSS")
        for (pattern in formats) {
            val parsed = try {
                SimpleDateFormat(pattern, Locale.US)
                    .apply {
                        isLenient = false
                        timeZone = TimeZone.getTimeZone("UTC")
                    }
                    .parse(value)
            } catch (_: ParseException) {
                null
            }
            if (parsed != null) {
                return parsed.time
            }
        }
        return 0L
    }

    private fun parseInt(value: String?): Int = value?.toIntOrNull() ?: 0

    private fun parseBoolean(value: String?): Boolean =
        value?.toBoolean() == true || parseInt(value) > 0
}
