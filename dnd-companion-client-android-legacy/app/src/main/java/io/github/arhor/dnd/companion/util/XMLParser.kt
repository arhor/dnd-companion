package io.github.arhor.dnd.companion.util

class XMLParser {
    var file: String = ""
        private set

    fun startNewFile() {
        file = "<?xml version='1.0' encoding='UTF-8' standalone='yes' ?>\n"
    }

    fun startTag(str: String?, z: Boolean) {
        file += "<$str>"
        if (z) {
            file += "\n"
        }
    }

    fun endTag(str: String?) {
        file += "</$str>\n"
    }

    fun addText(str: String?) {
        file += str
    }

    fun addTagWithText(str: String?, str2: String?) {
        startTag(str, false)
        addText(str2)
        endTag(str)
    }
}
