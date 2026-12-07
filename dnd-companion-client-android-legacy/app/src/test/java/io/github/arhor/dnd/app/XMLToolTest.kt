package io.github.arhor.dnd.app

import io.github.arhor.dnd.companion.domain.Character
import io.github.arhor.dnd.companion.util.XMLTool
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class XMLToolTest {
    @Test
    fun `characterToXMLCharacterSheet should serialize sheet values when character is populated`() {
        // Given
        val tool = XMLTool(null)
        val source = Character().apply {
            noteList.setNote(15, "Mira")
            pagePosition = intArrayOf(2, 3, 4, 5, 1)
        }

        // When
        val xml = tool.characterToXMLCharacterSheet(source, 3)

        // Then
        assertTrue(xml.startsWith("<?xml"))
        assertTrue(xml.contains("<version>3</version>"))
        assertTrue(xml.contains("<name>Mira</name>"))
        assertTrue(xml.endsWith("</character>\n"))
    }

    @Test
    fun `xmlStringToHashMap should map character data and preserve valid page positions when version is supported`() {
        // Given
        val tool = XMLTool(null)
        val xml = "<character>" +
                "<version>1</version>" +
                "<currentHealth>12</currentHealth>" +
                "<pagePosition0>-1</pagePosition0>" +
                "<pagePosition1>2</pagePosition1>" +
                "<pagePosition2>-3</pagePosition2>" +
                "<pagePosition3>4</pagePosition3>" +
                "<pagePosition4>5</pagePosition4>" +
                "<featCode>feat</featCode>" +
                "<classData>data</classData>" +
                "</character>"

        // When
        val result = tool.xmlStringToHashMap(xml, 4)

        // Then
        assertEquals("5", result["dataId"])
        assertEquals("12", result["currentHealth"])
        assertEquals("-1", result["pagePosition0"])
        assertEquals("feat⊟data", result["featCode"])
    }

    @Test
    fun `xmlStringToHashMap should return empty map when version is unsupported`() {
        // Given
        val tool = XMLTool(null)

        // When
        val result = tool.xmlStringToHashMap("<character><version>0</version></character>", 0)

        // Then
        assertTrue(result.isEmpty())
    }

    @Test
    fun `updateCharacterWithXML should restore values and default invalid page positions when version is supported`() {
        // Given
        val tool = XMLTool(null)
        val target = Character()
        val xml = "<character>" +
                "<version>1</version>" +
                "<currentHealth>22</currentHealth>" +
                "<maxHealth>30</maxHealth>" +
                "<movementMode>Swim</movementMode>" +
                "<pagePosition0>1</pagePosition0>" +
                "<pagePosition1>2</pagePosition1>" +
                "<pagePosition2>3</pagePosition2>" +
                "<pagePosition3>4</pagePosition3>" +
                "<pagePosition4>5</pagePosition4>" +
                "<noteList></noteList>" +
                "</character>"

        // When
        tool.updateCharacterWithXML(target, xml)

        // Then
        assertEquals(22, target.currentHealth)
        assertEquals(30, target.maxHealth)
        assertEquals("Swim", target.movementMode)
        assertEquals(listOf(1, 2, 3, 4, 5), target.pagePosition.toList())
    }

    @Test
    fun `safeParseInt should return zero when input is not an integer`() {
        // Given
        val tool = XMLTool(null)

        // When
        val result = tool.safeParseInt("not a number")

        // Then
        assertEquals(0, result)
    }
}
