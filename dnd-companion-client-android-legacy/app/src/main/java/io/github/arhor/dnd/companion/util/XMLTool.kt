package io.github.arhor.dnd.companion.util

import android.content.Context
import android.widget.Toast
import io.github.arhor.dnd.companion.domain.AttackPane
import io.github.arhor.dnd.companion.domain.Character
import io.github.arhor.dnd.companion.domain.CharacterFeats
import io.github.arhor.dnd.companion.domain.CharacterHitDice
import io.github.arhor.dnd.companion.domain.CharacterNotes
import io.github.arhor.dnd.companion.domain.CharacterResources
import io.github.arhor.dnd.companion.domain.CharacterSkills
import io.github.arhor.dnd.companion.domain.CharacterSpells
import io.github.arhor.dnd.companion.domain.CharacterStats
import io.github.arhor.dnd.companion.domain.CustomData
import io.github.arhor.dnd.companion.domain.MulticlassData
import kotlin.math.abs

class XMLTool(private val application: Context?) {
    fun characterToXMLCharacterSheet(character: Character, version: Int): String {
        val xml = XMLParser()
        xml.startNewFile()
        xml.startTag("character", true)

        fun tag(name: String, value: Any?) = xml.addTagWithText(name, value?.toString())

        tag("version", version)
        tag("name", character.noteList.getNote(15))
        tag("level", character.noteList.getNote(16))

        listOf(
            "class",
            "race",
            "background",
            "alignment"
        ).forEachIndexed { index, name -> tag(name, character.noteList.getNote(index + 7)) }

        tag("experience", character.noteList.getResource(5))

        listOf(
            "features",
            "armor_proficiencies",
            "weapon_proficiencies",
            "tool_proficiencies",
            "languages",
            "equipment"
        ).forEachIndexed { index, name -> tag(name, character.noteList.getNote(index)) }

        listOf(
            "copper",
            "silver",
            "electrum",
            "gold",
            "platinum"
        ).forEachIndexed { index, name -> tag(name, character.noteList.getResource(index)) }

        listOf(
            "notes",
            "personality_traits",
            "ideals",
            "bonds",
            "flaws"
        ).forEachIndexed { index, name -> tag(name, character.noteList.getNote(index + 6)) }

        val abilities =
            listOf("strength", "dexterity", "constitution", "intelligence", "wisdom", "charisma")

        abilities.forEachIndexed { index, name ->
            tag("${name}_score", character.abilityScores.getScore(index))
        }
        abilities.forEachIndexed { index, name ->
            tag("${name}_proficiency", character.abilityScores.getSave(index))
        }
        abilities.forEachIndexed { index, name ->
            tag("${name}_save_bonus", character.abilityScores.getBonus(index))
        }

        tag("ability_to_all_saves", character.abilityScores.getAbilityToAllSaves())

        xml.endTag("character")

        return xml.file
    }

    fun exportCharacterToXML(character: Character, version: Int): String {
        val xml = XMLParser()
        xml.startNewFile()
        xml.startTag("character", true)
        fun tag(name: String, value: Any?) = xml.addTagWithText(name, value?.toString())
        tag("version", version)
        val values = linkedMapOf(
            "initMiscMod" to character.initMiscMod,
            "improvedInitiative" to character.improvedInitiative,
            "currentHealth" to character.currentHealth,
            "maxHealth" to character.maxHealth,
            "currentTempHP" to character.currentTempHP,
            "armorBonus" to character.armorBonus,
            "shieldBonus" to character.shieldBonus,
            "miscArmorBonus" to character.miscArmorBonus,
            "maxDex" to character.maxDex,
            "proficiencyBonus" to character.proficiencyBonus,
            "miscSpellAttackBonus" to character.miscSpellAttackBonus,
            "miscSpellDCBonus" to character.miscSpellDCBonus,
            "castingStatCode" to character.castingStatCode,
            "offenseAbilityDisplay" to character.offenseAbilityDisplay,
            "deathSaveSuccesses" to character.deathSaveSuccesses,
            "deathSaveFailures" to character.deathSaveFailures,
            "showDeathSaves" to character.showDeathSaves,
            "baseSpeed" to character.baseSpeed,
            "speedMiscMod" to character.speedMiscMod,
            "movementMode" to character.movementMode,
            "raceCode" to character.raceCode,
            "subraceCode" to character.subraceCode,
            "backgroundCode" to character.backgroundCode
        )
        values.forEach { (name, value) -> tag(name, value) }
        character.pagePosition.forEachIndexed { index, value -> tag("pagePosition$index", value) }
        tag("unarmoredDefense", character.unarmoredDefense)
        tag("featCode", character.featCode.print(false))
        tag("classData", character.customData.print())
        tag("multiclassFeatures", character.classTracker.print(false))
        tag("weaponList", character.weaponList.print(false))
        tag("abilityScores", character.abilityScores.print(false))
        tag("skillInfo", character.skillInfo.print(false))
        tag("spellList", character.spellList.print(false))
        tag("noteList", character.noteList.print(false))
        tag("hitDiceList", character.hitDiceList.print(false))
        tag("classResource", character.classResource.print(false))
        xml.endTag("character")
        return xml.file
    }

    fun updateCharacterWithXML(character: Character, xml: String) {
        if (safeParseInt(getTagValue(xml, "version")) < 1) {
            application?.let {
                Toast.makeText(
                    it,
                    "Failed to load: Invalid character format",
                    Toast.LENGTH_LONG
                ).show()
            }
            return
        }
        fun int(name: String) = safeParseInt(getTagValue(xml, name))
        character.initMiscMod = int("initMiscMod")
        character.improvedInitiative = int("improvedInitiative")
        character.currentHealth = int("currentHealth")
        character.maxHealth = int("maxHealth")
        character.currentTempHP = int("currentTempHP")
        character.armorBonus = int("armorBonus")
        character.shieldBonus = int("shieldBonus")
        character.miscArmorBonus = int("miscArmorBonus")
        character.maxDex = int("maxDex")
        character.proficiencyBonus = int("proficiencyBonus")
        character.miscSpellAttackBonus = int("miscSpellAttackBonus")
        character.miscSpellDCBonus = int("miscSpellDCBonus")
        character.castingStatCode = int("castingStatCode")
        character.offenseAbilityDisplay = int("offenseAbilityDisplay")
        character.deathSaveSuccesses = int("deathSaveSuccesses")
        character.deathSaveFailures = int("deathSaveFailures")
        character.showDeathSaves = getTagValue(xml, "showDeathSaves").toBoolean()
        character.baseSpeed = int("baseSpeed")
        character.speedMiscMod = int("speedMiscMod")
        character.movementMode = getTagValue(xml, "movementMode")
        character.raceCode = int("raceCode")
        character.subraceCode = int("subraceCode")
        character.backgroundCode = int("backgroundCode")

        val positions = (0..4).map { int("pagePosition$it") }
        if (positions.all { it != 0 && it in -5..5 } && positions.sumOf { abs(it) } == 15) {
            positions.forEachIndexed { i, value -> character.pagePosition[i] = value }
        } else {
            (0..4).forEach { character.pagePosition[it] = it + 1 }
        }

        character.unarmoredDefense = int("unarmoredDefense")
        character.featCode = CharacterFeats(getTagValue(xml, "featCode"))
        character.classTracker = MulticlassData(getTagValue(xml, "multiclassFeatures"))
        character.weaponList = AttackPane(getTagValue(xml, "weaponList"))
        character.abilityScores = CharacterStats(getTagValue(xml, "abilityScores"))
        character.skillInfo = CharacterSkills(getTagValue(xml, "skillInfo"))
        character.spellList = CharacterSpells(getTagValue(xml, "spellList"))
        character.noteList = CharacterNotes(getTagValue(xml, "noteList"))
        character.hitDiceList = CharacterHitDice(getTagValue(xml, "hitDiceList"))
        character.classResource = CharacterResources(getTagValue(xml, "classResource"))
    }

    fun xmlStringToHashMap(xml: String, index: Int): HashMap<String, String> {
        val map = HashMap<String, String>()
        if (safeParseInt(getTagValue(xml, "version")) < 1) return map
        val fields = listOf(
            "initMiscMod",
            "improvedInitiative",
            "currentHealth",
            "maxHealth",
            "currentTempHP",
            "armorBonus",
            "shieldBonus",
            "miscArmorBonus",
            "maxDex",
            "proficiencyBonus",
            "miscSpellAttackBonus",
            "miscSpellDCBonus",
            "castingStatCode",
            "offenseAbilityDisplay",
            "deathSaveSuccesses",
            "deathSaveFailures",
            "showDeathSaves",
            "baseSpeed",
            "speedMiscMod",
            "movementMode",
            "raceCode",
            "subraceCode",
            "backgroundCode"
        )
        map["dataId"] = (index + 1).toString()
        fields.forEach { map[it] = getTagValue(xml, it) }
        val positions = (0..4).map { safeParseInt(getTagValue(xml, "pagePosition$it")) }
        val valid =
            positions.all { it != 0 && it in -5..5 } && positions.sumOf { abs(it) } == 15
        (0..4).forEach {
            map["pagePosition$it"] = (if (valid) positions[it] else it + 1).toString()
        }
        map["unarmoredDefense"] = getTagValue(xml, "unarmoredDefense")
        var feat = getTagValue(xml, "featCode")
        val classData = getTagValue(xml, "classData")
        if (classData.isNotEmpty()) feat += CustomData.separator + classData
        map["featCode"] = feat
        listOf(
            "multiclassFeatures",
            "weaponList",
            "abilityScores",
            "skillInfo",
            "spellList",
            "noteList",
            "hitDiceList",
            "classResource"
        ).forEach { map[it] = getTagValue(xml, it) }
        return map
    }

    private fun getTagValue(xml: String, tag: String): String {
        val start = xml.indexOf("<$tag>")
        if (start < 0) return ""
        val contentStart = start + tag.length + 2
        val end = xml.indexOf("</$tag>", contentStart)
        return if (end < 0) "" else xml.substring(contentStart, end)
    }

    fun safeParseInt(value: String): Int = value.toIntOrNull() ?: 0
}
