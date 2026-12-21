package io.github.arhor.dnd.companion.data

import android.content.ContentValues
import android.content.Context
import android.database.DatabaseUtils
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import io.github.arhor.dnd.companion.domain.BackupStub

class DBTools(context: Context?) : SQLiteOpenHelper(context, "charactersheetdata.db", null, 13) {
    override fun onCreate(db: SQLiteDatabase) {
        db.createCharacterDataTable()
        db.execSQL(
            """
            CREATE TABLE characterlist (
                dataId          INTEGER PRIMARY KEY,
                characterNumber TEXT,
                totalCharacters TEXT,
                backgroundColor TEXT
            )
            """.trimIndent()
        )
        db.execSQL(
            """
            CREATE TABLE characterbackups (
                dataId                INTEGER  PRIMARY KEY,
                initMiscMod           TEXT     NOT NULL DEFAULT '',
                improvedInitiative    TEXT     NOT NULL DEFAULT '',
                currentHealth         TEXT     NOT NULL DEFAULT '',
                maxHealth             TEXT     NOT NULL DEFAULT '',
                currentTempHP         TEXT     NOT NULL DEFAULT '',
                armorBonus            TEXT     NOT NULL DEFAULT '',
                shieldBonus           TEXT     NOT NULL DEFAULT '',
                miscArmorBonus        TEXT     NOT NULL DEFAULT '',
                maxDex                TEXT     NOT NULL DEFAULT '',
                proficiencyBonus      TEXT     NOT NULL DEFAULT '',
                miscSpellAttackBonus  TEXT     NOT NULL DEFAULT '',
                miscSpellDCBonus      TEXT     NOT NULL DEFAULT '',
                castingStatCode       TEXT     NOT NULL DEFAULT '',
                offenseAbilityDisplay TEXT     NOT NULL DEFAULT '',
                deathSaveSuccesses    TEXT     NOT NULL DEFAULT '',
                deathSaveFailures     TEXT     NOT NULL DEFAULT '',
                showDeathSaves        TEXT     NOT NULL DEFAULT '',
                baseSpeed             TEXT     NOT NULL DEFAULT '',
                speedMiscMod          TEXT     NOT NULL DEFAULT '',
                movementMode          TEXT     NOT NULL DEFAULT '',
                raceCode              TEXT     NOT NULL DEFAULT '',
                subraceCode           TEXT     NOT NULL DEFAULT '',
                backgroundCode        TEXT     NOT NULL DEFAULT '',
                pagePosition0         TEXT     NOT NULL DEFAULT '1',
                pagePosition1         TEXT     NOT NULL DEFAULT '2',
                pagePosition2         TEXT     NOT NULL DEFAULT '3',
                pagePosition3         TEXT     NOT NULL DEFAULT '4',
                pagePosition4         TEXT     NOT NULL DEFAULT '5',
                unarmoredDefense      TEXT     NOT NULL DEFAULT '',
                featCode              TEXT     NOT NULL DEFAULT '',
                multiclassFeatures    TEXT     NOT NULL DEFAULT '',
                weaponList            TEXT     NOT NULL DEFAULT '',
                abilityScores         TEXT     NOT NULL DEFAULT '',
                skillInfo             TEXT     NOT NULL DEFAULT '',
                spellList             TEXT     NOT NULL DEFAULT '',
                noteList              TEXT     NOT NULL DEFAULT '',
                hitDiceList           TEXT     NOT NULL DEFAULT '',
                classResource         TEXT     NOT NULL DEFAULT '',
                spellSlotProgression  TEXT     NOT NULL DEFAULT '0',
                customSpellsPerLevel0 TEXT     NOT NULL DEFAULT '0',
                customSpellsPerLevel1 TEXT     NOT NULL DEFAULT '0',
                customSpellsPerLevel2 TEXT     NOT NULL DEFAULT '0',
                customSpellsPerLevel3 TEXT     NOT NULL DEFAULT '0',
                customSpellsPerLevel4 TEXT     NOT NULL DEFAULT '0',
                customSpellsPerLevel5 TEXT     NOT NULL DEFAULT '0',
                customSpellsPerLevel6 TEXT     NOT NULL DEFAULT '0',
                customSpellsPerLevel7 TEXT     NOT NULL DEFAULT '0',
                customSpellsPerLevel8 TEXT     NOT NULL DEFAULT '0',
                timestamp             DATETIME DEFAULT CURRENT_TIMESTAMP
            )
            """.trimIndent()
        )
        db.execSQL(
            """
            CREATE TABLE "spelllist" (
                "dataId"           INTEGER PRIMARY KEY,
                "name"             TEXT    NOT NULL DEFAULT '',
                "school"           TEXT    NOT NULL DEFAULT '',
                "range"            TEXT    NOT NULL DEFAULT '',
                "castingTime"      TEXT    NOT NULL DEFAULT '',
                "save"             TEXT    NOT NULL DEFAULT '',
                "duration"         TEXT    NOT NULL DEFAULT '',
                "components"       TEXT    NOT NULL DEFAULT '',
                "text"             TEXT    NOT NULL DEFAULT '',
                "spellListClasses" TEXT    NOT NULL DEFAULT '',
                "ritual"           TEXT    NOT NULL DEFAULT '0',
                "level"            TEXT    NOT NULL DEFAULT '0'
            )
            """.trimIndent()
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        /* No-op */
    }

    override fun onDowngrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        /* No-op */
    }

    fun insertData(data: Map<String?, String?>) {
        writableDatabase.use { db ->
            db.insert("characterdata", null, data.toContentValues())
        }
    }

    fun updateData(data: Map<String?, String?>) {
        writableDatabase.use { db ->
            val values = data.toContentValues()
            val params = arrayOf(data["dataId"])

            db.update("characterdata", values, "dataId = ?", params)
        }
    }

    val allData: MutableList<MutableMap<String, String?>>
        get() = buildList {
            writableDatabase.use { db ->
                db.rawQuery("SELECT * FROM characterdata", null).use { cursor ->
                    if (cursor.moveToFirst()) {
                        do {
                            add(
                                buildMap {
                                    put("dataId", cursor.getString(0))
                                    put("charNumber", cursor.getString(1))
                                    put("varName", cursor.getString(2))
                                    put("varValue", cursor.getString(3))
                                }.toMutableMap()
                            )
                        } while (cursor.moveToNext())
                    }
                }
            }
        }.toMutableList()

    fun getCharacterInfo(
        characterNumber: String?,
        tableName: String?
    ): MutableMap<String, String?> {
        val result = HashMap<String, String?>()
        readableDatabase.use { db ->
            db.rawQuery(
                "SELECT * FROM $tableName where dataId = '$characterNumber'",
                null
            ).use { cursor ->
                if (cursor.moveToFirst()) {
                    do {
                        result["dataId"] = cursor.getString(0)
                        result["initMiscMod"] = cursor.getString(1)
                        result["improvedInitiative"] = cursor.getString(2)
                        result["currentHealth"] = cursor.getString(3)
                        result["maxHealth"] = cursor.getString(4)
                        result["currentTempHP"] = cursor.getString(5)
                        result["armorBonus"] = cursor.getString(6)
                        result["shieldBonus"] = cursor.getString(7)
                        result["miscArmorBonus"] = cursor.getString(8)
                        result["maxDex"] = cursor.getString(9)
                        result["proficiencyBonus"] = cursor.getString(10)
                        result["miscSpellAttackBonus"] = cursor.getString(11)
                        result["miscSpellDCBonus"] = cursor.getString(12)
                        result["castingStatCode"] = cursor.getString(13)
                        result["offenseAbilityDisplay"] = cursor.getString(14)
                        result["deathSaveSuccesses"] = cursor.getString(15)
                        result["deathSaveFailures"] = cursor.getString(16)
                        result["showDeathSaves"] = cursor.getString(17)
                        result["baseSpeed"] = cursor.getString(18)
                        result["speedMiscMod"] = cursor.getString(19)
                        result["movementMode"] = cursor.getString(20)
                        result["raceCode"] = cursor.getString(21)
                        result["subraceCode"] = cursor.getString(22)
                        result["backgroundCode"] = cursor.getString(23)

                        var i = 0
                        var j = 24
                        while (i < 5) {
                            result["pagePosition$i"] = cursor.getString(j)
                            i++
                            j++
                        }
                        result["unarmoredDefense"] = cursor.getString(j)
                        result["featCode"] = cursor.getString(j + 1)
                        result["multiclassFeatures"] = cursor.getString(j + 2)
                        result["weaponList"] = cursor.getString(j + 3)
                        result["abilityScores"] = cursor.getString(j + 4)
                        result["skillInfo"] = cursor.getString(j + 5)
                        result["spellList"] = cursor.getString(j + 6)
                        result["noteList"] = cursor.getString(j + 7)
                        result["hitDiceList"] = cursor.getString(j + 8)
                        result["classResource"] = cursor.getString(j + 9)
                    } while (cursor.moveToNext())
                }
            }
        }
        return result
    }

    fun getDataInfo(characterNumber: String?): MutableMap<String, String?> {
        return getCharacterInfo(characterNumber, "characterdata")
    }

    fun deleteCharacter(characterNumber: Int) {
        writableDatabase.use { db ->
            db.execSQL(
                """
                DELETE FROM characterdata
                WHERE dataId = '$characterNumber'
                """.trimIndent()
            )
        }
    }

    fun changeCharacterNumber(characterNumber: Int) {
        writableDatabase.use { db ->
            db.execSQL(
                """
                UPDATE characterdata
                SET dataId = dataId - 1
                WHERE dataId > '$characterNumber'
                """.trimIndent()
            )
        }
    }

    fun getListInfo(): IntArray {
        val result = intArrayOf(-1, -1, 0)
        readableDatabase.use { db ->
            db.rawQuery("SELECT * FROM characterlist where dataId='1'", null).use {
                if (it.moveToFirst()) {
                    do {
                        result[0] = it.getString(1).toInt()
                        result[2] = runCatching { it.getString(3).toInt() }.getOrDefault(0)
                    } while (it.moveToNext())
                }
            }
            db.rawQuery("SELECT Count(*) FROM characterdata", null).use {
                if (it.moveToFirst()) {
                    result[1] = it.getInt(0)
                }
            }
        }
        return result
    }

    fun setListInfo(characterNumber: Int, totalCharacters: Int) {
        readableDatabase.use { db ->
            val values = ContentValues(2).apply {
                put("characterNumber", characterNumber.toString())
                put("totalCharacters", totalCharacters.toString())
            }
            db.insert("characterlist", null, values)
        }
    }

    fun updateListInfo(characterNumber: Int, totalCharacters: Int) {
        readableDatabase.use { db ->
            val values = ContentValues(2).apply {
                put("characterNumber", characterNumber.toString())
                put("totalCharacters", totalCharacters.toString())
            }
            db.update("characterlist", values, "dataId = '1'", null)
        }
    }

    fun getCharacterNames(): List<String?> = buildList {
        readableDatabase.use { db ->
            db.rawQuery("SELECT * FROM characterdata", null).use { cursor ->
                if (cursor.moveToFirst()) {
                    do {
                        add(cursor.getString(36))
                    } while (cursor.moveToNext())
                }
            }
        }
    }.toMutableList()

    fun setBackground(colorCode: Int) {
        readableDatabase.use { db ->
            val values = ContentValues(1).apply {
                put("backgroundColor", colorCode.toString())
            }
            db.insert("characterlist", null, values)
        }
    }

    fun insertBackup(data: Map<String?, String?>, maxBackupEntries: Long) {
        writableDatabase.use { db ->
            db.insert("characterbackups", null, data.toContentValues())
            if (DatabaseUtils.queryNumEntries(db, "characterbackups") > maxBackupEntries) {
                db.execSQL(
                    """
                    DELETE FROM characterbackups
                    WHERE timestamp = (SELECT MIN(timestamp) FROM characterbackups)
                    """.trimIndent()
                )
            }
        }
    }

    fun deleteBackup(characterNumber: Int) {
        writableDatabase.use { db ->
            db.execSQL(
                """
                DELETE FROM characterbackups 
                WHERE dataId = '$characterNumber'
                """.trimIndent()
            )
        }
    }

    fun getBackupInfo(characterNumber: String?): MutableMap<String, String?> {
        return getCharacterInfo(characterNumber, "characterbackups")
    }

    fun getBackupListInfo(): List<BackupStub?> =
        readableDatabase.use { db ->
            db.rawQuery("SELECT  * FROM characterbackups", null).use {
                buildList {
                    if (it.moveToFirst()) {
                        do {
                            add(
                                BackupStub(
                                    it.getInt(0),
                                    it.getString(36),
                                    it.getString(39),
                                )
                            )
                        } while (it.moveToNext())
                    }
                }.toMutableList()
            }
        }

    // --- Internals ---------------------------------------------------------------------------------------------------

    private fun SQLiteDatabase.createCharacterDataTable() {
        execSQL(
            """
            CREATE TABLE characterdata (
                dataId                INTEGER PRIMARY KEY,
                initMiscMod           TEXT    NOT NULL DEFAULT '',
                improvedInitiative    TEXT    NOT NULL DEFAULT '',
                currentHealth         TEXT    NOT NULL DEFAULT '',
                maxHealth             TEXT    NOT NULL DEFAULT '',
                currentTempHP         TEXT    NOT NULL DEFAULT '',
                armorBonus            TEXT    NOT NULL DEFAULT '',
                shieldBonus           TEXT    NOT NULL DEFAULT '',
                miscArmorBonus        TEXT    NOT NULL DEFAULT '',
                maxDex                TEXT    NOT NULL DEFAULT '',
                proficiencyBonus      TEXT    NOT NULL DEFAULT '',
                miscSpellAttackBonus  TEXT    NOT NULL DEFAULT '',
                miscSpellDCBonus      TEXT    NOT NULL DEFAULT '',
                castingStatCode       TEXT    NOT NULL DEFAULT '',
                offenseAbilityDisplay TEXT    NOT NULL DEFAULT '',
                deathSaveSuccesses    TEXT    NOT NULL DEFAULT '',
                deathSaveFailures     TEXT    NOT NULL DEFAULT '',
                showDeathSaves        TEXT    NOT NULL DEFAULT '',
                baseSpeed             TEXT    NOT NULL DEFAULT '',
                speedMiscMod          TEXT    NOT NULL DEFAULT '',
                movementMode          TEXT    NOT NULL DEFAULT '',
                raceCode              TEXT    NOT NULL DEFAULT '',
                subraceCode           TEXT    NOT NULL DEFAULT '',
                backgroundCode        TEXT    NOT NULL DEFAULT '',
                pagePosition0         TEXT    NOT NULL DEFAULT '1',
                pagePosition1         TEXT    NOT NULL DEFAULT '2',
                pagePosition2         TEXT    NOT NULL DEFAULT '3',
                pagePosition3         TEXT    NOT NULL DEFAULT '4',
                pagePosition4         TEXT    NOT NULL DEFAULT '5',
                unarmoredDefense      TEXT    NOT NULL DEFAULT '',
                featCode              TEXT    NOT NULL DEFAULT '',
                multiclassFeatures    TEXT    NOT NULL DEFAULT '',
                weaponList            TEXT    NOT NULL DEFAULT '',
                abilityScores         TEXT    NOT NULL DEFAULT '',
                skillInfo             TEXT    NOT NULL DEFAULT '',
                spellList             TEXT    NOT NULL DEFAULT '',
                noteList              TEXT    NOT NULL DEFAULT '',
                hitDiceList           TEXT    NOT NULL DEFAULT '',
                classResource         TEXT    NOT NULL DEFAULT '',
                spellSlotProgression  TEXT    NOT NULL DEFAULT '0',
                customSpellsPerLevel0 TEXT    NOT NULL DEFAULT '0',
                customSpellsPerLevel1 TEXT    NOT NULL DEFAULT '0',
                customSpellsPerLevel2 TEXT    NOT NULL DEFAULT '0',
                customSpellsPerLevel3 TEXT    NOT NULL DEFAULT '0',
                customSpellsPerLevel4 TEXT    NOT NULL DEFAULT '0',
                customSpellsPerLevel5 TEXT    NOT NULL DEFAULT '0',
                customSpellsPerLevel6 TEXT    NOT NULL DEFAULT '0',
                customSpellsPerLevel7 TEXT    NOT NULL DEFAULT '0',
                customSpellsPerLevel8 TEXT    NOT NULL DEFAULT '0'
            )
            """.trimIndent()
        )
    }

    private fun Map<String?, String?>.toContentValues() =
        ContentValues(size).apply { forEach { (key, value) -> put(key, value) } }
}
