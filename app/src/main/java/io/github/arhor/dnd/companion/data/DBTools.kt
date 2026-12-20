package io.github.arhor.dnd.companion.data

import android.content.ContentValues
import android.content.Context
import android.database.DatabaseUtils
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import io.github.arhor.dnd.companion.domain.BackupStub

class DBTools(context: Context?) : SQLiteOpenHelper(context, "charactersheetdata.db", null, 13) {
    override fun onDowngrade(sQLiteDatabase: SQLiteDatabase?, i: Int, i2: Int) {
    }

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
                $commonCharacterColumns,
                timestamp DATETIME DEFAULT CURRENT_TIMESTAMP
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
        if (oldVersion == 1 && newVersion == 2) {
            migrateFrom1to2(db)
            return
        }
        if (oldVersion == 2 && newVersion == 3) {
            migrateFrom2to3(db)
            return
        }
        if (newVersion >= 6) {
            if (oldVersion == 3) {
                for (i in 0..17) {
                    db.execSQL("ALTER TABLE characterdata ADD COLUMN doubleSkillProficiency$i TEXT DEFAULT 'false'")
                }
                for (i in 0..9) {
                    for (j in 0..9) {
                        db.execSQL("ALTER TABLE characterdata ADD COLUMN spellPrepared${i}_${j} TEXT DEFAULT 'true'")
                    }
                }
                db.execSQL("ALTER TABLE characterdata ADD COLUMN hideCantrips TEXT DEFAULT 'false'")
                for (i8 in 5..9) {
                    db.execSQL("ALTER TABLE characterdata ADD COLUMN weaponName$i8 TEXT DEFAULT ''")
                    db.execSQL("ALTER TABLE characterdata ADD COLUMN weaponRange$i8 TEXT DEFAULT ''")
                    db.execSQL("ALTER TABLE characterdata ADD COLUMN weaponCrit$i8 TEXT DEFAULT '0'")
                    db.execSQL("ALTER TABLE characterdata ADD COLUMN weaponAbility$i8 TEXT DEFAULT '0'")
                    db.execSQL("ALTER TABLE characterdata ADD COLUMN weaponAttackMagicBonus$i8 TEXT DEFAULT '0'")
                    db.execSQL("ALTER TABLE characterdata ADD COLUMN weaponAttackMiscBonus$i8 TEXT DEFAULT '0'")
                    db.execSQL("ALTER TABLE characterdata ADD COLUMN weaponDamageMagicBonus$i8 TEXT DEFAULT '0'")
                    db.execSQL("ALTER TABLE characterdata ADD COLUMN weaponDamageMiscBonus$i8 TEXT DEFAULT '0'")
                    db.execSQL("ALTER TABLE characterdata ADD COLUMN weaponProficient$i8 TEXT DEFAULT 'true'")
                    db.execSQL("ALTER TABLE characterdata ADD COLUMN weaponDamageAddAbility$i8 TEXT DEFAULT 'true'")
                    db.execSQL("ALTER TABLE characterdata ADD COLUMN weaponDamageTotalDice$i8 TEXT DEFAULT '1'")
                    for (i9 in 0..3) {
                        db.execSQL("ALTER TABLE characterdata ADD COLUMN weaponDamageDiceNumber${i8}_${i9} TEXT DEFAULT '1'")
                        db.execSQL("ALTER TABLE characterdata ADD COLUMN weaponDamageDiceSize${i8}_${i9} TEXT DEFAULT '6'")
                    }
                }
                for (i10 in 0..19) {
                    db.execSQL("ALTER TABLE characterdata ADD COLUMN classFeature$i10 TEXT DEFAULT '0'")
                }
                db.execSQL("ALTER TABLE characterlist ADD COLUMN backgroundColor TEXT DEFAULT '0'")
            }
            if (oldVersion <= 4) {
                db.execSQL("ALTER TABLE characterdata ADD COLUMN archetypeCode TEXT DEFAULT '-1'")
                db.execSQL("ALTER TABLE characterdata ADD COLUMN unarmoredDefense TEXT DEFAULT '0'")
                db.execSQL("ALTER TABLE characterdata ADD COLUMN auraOfProtection TEXT DEFAULT '0'")
                db.execSQL("ALTER TABLE characterdata ADD COLUMN experience TEXT DEFAULT '0'")
                var i11 = 7
                var i12 = 15
                while (i11 < i12) {
                    db.execSQL("ALTER TABLE characterdata ADD COLUMN notesEntry$i11 TEXT DEFAULT ''")
                    i11++
                    i12 = 15
                }
                for (i13 in 0..5) {
                    db.execSQL("ALTER TABLE characterdata ADD COLUMN miscSaveBonus$i13 TEXT DEFAULT '0'")
                }
                for (i14 in 0..9) {
                    db.execSQL("ALTER TABLE characterdata ADD COLUMN classFeaturesA$i14 TEXT DEFAULT '-1'")
                    db.execSQL("ALTER TABLE characterdata ADD COLUMN classFeaturesB$i14 TEXT DEFAULT '-1'")
                }
                for (i15 in 0..17) {
                    db.execSQL("ALTER TABLE characterdata ADD COLUMN halfSkillProficiency$i15 TEXT DEFAULT 'false'")
                    db.execSQL("ALTER TABLE characterdata ADD COLUMN roundUpHalfSkillProficiency$i15 TEXT DEFAULT 'false'")
                }
            }
            if (oldVersion <= 5) {
                for (i16 in 0..9) {
                    for (i17 in 11..25) {
                        db.execSQL("ALTER TABLE characterdata ADD COLUMN spellNames${i16}_$i17 TEXT DEFAULT ''")
                    }
                }
                for (i18 in 0..9) {
                    for (i19 in 10..24) {
                        db.execSQL("ALTER TABLE characterdata ADD COLUMN spellPrepared${i18}_$i19 TEXT DEFAULT 'true'")
                    }
                }
            }
            if (oldVersion <= 6) {
                db.execSQL("ALTER TABLE characterdata ADD COLUMN featCode TEXT DEFAULT ''")
                db.execSQL("ALTER TABLE characterdata ADD COLUMN multiclassFeatures TEXT DEFAULT ''")
                db.execSQL(
                    "UPDATE characterdata SET multiclassFeatures = currentLevel || ',' || classCode || ',' || archetypeCode || ',10,10' || ',' || classFeaturesA0 || ',' || classFeaturesA1 || ',' || classFeaturesA2 || ',' || classFeaturesA3 || ',' || classFeaturesA4 || ',' || classFeaturesA5 || ',' || classFeaturesA6 || ',' || classFeaturesA7 || ',' || classFeaturesA8 || ',' || classFeaturesA9 || ',' || classFeaturesB0 || ',' || classFeaturesB1 || ',' || classFeaturesB2 || ',' || classFeaturesB3 || ',' || classFeaturesB4 || ',' || classFeaturesB5 || ',' || classFeaturesB6 || ',' || classFeaturesB7 || ',' || classFeaturesB8 || ',' || classFeaturesB9"
                )
            }
            if (oldVersion <= 7) {
                db.execSQL("ALTER TABLE characterdata ADD COLUMN weaponList TEXT DEFAULT ''")
                db.execSQL(WEAPON_LIST_MIGRATION)
                db.execSQL("ALTER TABLE characterdata ADD COLUMN abilityScores TEXT DEFAULT ''")
                db.execSQL(
                    "UPDATE characterdata SET abilityScores = strScore || '⊠' || dexScore || '⊠' || conScore || '⊠' || intScore || '⊠' || wisScore || '⊠' || chaScore || '⊠' || saveProficiency0 || '⊠' || saveProficiency1 || '⊠' || saveProficiency2 || '⊠' || saveProficiency3 || '⊠' || saveProficiency4 || '⊠' || saveProficiency5 || '⊠' || miscSaveBonus0 || '⊠' || miscSaveBonus1 || '⊠' || miscSaveBonus2 || '⊠' || miscSaveBonus3 || '⊠' || miscSaveBonus4 || '⊠' || miscSaveBonus5 || '⊠' || auraOfProtection"
                )
                db.execSQL("ALTER TABLE characterdata ADD COLUMN skillInfo TEXT DEFAULT ''")
                db.execSQL(
                    "UPDATE characterdata SET skillInfo = proficientSkills0 || '⊠' || proficientSkills1 || '⊠' || proficientSkills2 || '⊠' || proficientSkills3 || '⊠' || proficientSkills4 || '⊠' || proficientSkills5 || '⊠' || proficientSkills6 || '⊠' || proficientSkills7 || '⊠' || proficientSkills8 || '⊠' || proficientSkills9 || '⊠' || proficientSkills10 || '⊠' || proficientSkills11 || '⊠' || proficientSkills12 || '⊠' || proficientSkills13 || '⊠' || proficientSkills14 || '⊠' || proficientSkills15 || '⊠' || proficientSkills16 || '⊠' || proficientSkills17" +
                        " || '⊠' || miscSkillBonus0 || '⊠' || miscSkillBonus1 || '⊠' || miscSkillBonus2 || '⊠' || miscSkillBonus3 || '⊠' || miscSkillBonus4 || '⊠' || miscSkillBonus5 || '⊠' || miscSkillBonus6 || '⊠' || miscSkillBonus7 || '⊠' || miscSkillBonus8 || '⊠' || miscSkillBonus9 || '⊠' || miscSkillBonus10 || '⊠' || miscSkillBonus11 || '⊠' || miscSkillBonus12 || '⊠' || miscSkillBonus13 || '⊠' || miscSkillBonus14 || '⊠' || miscSkillBonus15 || '⊠' || miscSkillBonus16 || '⊠' || miscSkillBonus17" +
                        " || '⊠' || doubleSkillProficiency0 || '⊠' || doubleSkillProficiency1 || '⊠' || doubleSkillProficiency2 || '⊠' || doubleSkillProficiency3 || '⊠' || doubleSkillProficiency4 || '⊠' || doubleSkillProficiency5 || '⊠' || doubleSkillProficiency6 || '⊠' || doubleSkillProficiency7 || '⊠' || doubleSkillProficiency8 || '⊠' || doubleSkillProficiency9 || '⊠' || doubleSkillProficiency10 || '⊠' || doubleSkillProficiency11 || '⊠' || doubleSkillProficiency12 || '⊠' || doubleSkillProficiency13 || '⊠' || doubleSkillProficiency14 || '⊠' || doubleSkillProficiency15 || '⊠' || doubleSkillProficiency16 || '⊠' || doubleSkillProficiency17" +
                        " || '⊠' || halfSkillProficiency0 || '⊠' || halfSkillProficiency1 || '⊠' || halfSkillProficiency2 || '⊠' || halfSkillProficiency3 || '⊠' || halfSkillProficiency4 || '⊠' || halfSkillProficiency5 || '⊠' || halfSkillProficiency6 || '⊠' || halfSkillProficiency7 || '⊠' || halfSkillProficiency8 || '⊠' || halfSkillProficiency9 || '⊠' || halfSkillProficiency10 || '⊠' || halfSkillProficiency11 || '⊠' || halfSkillProficiency12 || '⊠' || halfSkillProficiency13 || '⊠' || halfSkillProficiency14 || '⊠' || halfSkillProficiency15 || '⊠' || halfSkillProficiency16 || '⊠' || halfSkillProficiency17" +
                        " || '⊠' || roundUpHalfSkillProficiency0 || '⊠' || roundUpHalfSkillProficiency1 || '⊠' || roundUpHalfSkillProficiency2 || '⊠' || roundUpHalfSkillProficiency3 || '⊠' || roundUpHalfSkillProficiency4 || '⊠' || roundUpHalfSkillProficiency5 || '⊠' || roundUpHalfSkillProficiency6 || '⊠' || roundUpHalfSkillProficiency7 || '⊠' || roundUpHalfSkillProficiency8 || '⊠' || roundUpHalfSkillProficiency9 || '⊠' || roundUpHalfSkillProficiency10 || '⊠' || roundUpHalfSkillProficiency11 || '⊠' || roundUpHalfSkillProficiency12 || '⊠' || roundUpHalfSkillProficiency13 || '⊠' || roundUpHalfSkillProficiency14 || '⊠' || roundUpHalfSkillProficiency15 || '⊠' || roundUpHalfSkillProficiency16 || '⊠' || roundUpHalfSkillProficiency17"
                )
                db.execSQL("ALTER TABLE characterdata ADD COLUMN spellList TEXT DEFAULT ''")
                db.execSQL(
                    "UPDATE characterdata SET spellList = spellsRemainingToday0 || '⊠' || spellsRemainingToday1 || '⊠' || spellsRemainingToday2 || '⊠' || spellsRemainingToday3 || '⊠' || spellsRemainingToday4 || '⊠' || spellsRemainingToday5 || '⊠' || spellsRemainingToday6 || '⊠' || spellsRemainingToday7 || '⊠' || spellsRemainingToday8 || '⊠' || spellsRemainingToday9 || '⊠' || " +
                        "showSpellLevelSpells0 || '⊠' || showSpellLevelSpells1 || '⊠' || showSpellLevelSpells2 || '⊠' || showSpellLevelSpells3 || '⊠' || showSpellLevelSpells4 || '⊠' || showSpellLevelSpells5 || '⊠' || showSpellLevelSpells6 || '⊠' || showSpellLevelSpells7 || '⊠' || showSpellLevelSpells8 || '⊠' || showSpellLevelSpells9 || '⊠' || " +
                        "customSpellsPerLevel0 || '⊠' || customSpellsPerLevel1 || '⊠' || customSpellsPerLevel2 || '⊠' || customSpellsPerLevel3 || '⊠' || customSpellsPerLevel4 || '⊠' || customSpellsPerLevel5 || '⊠' || customSpellsPerLevel6 || '⊠' || customSpellsPerLevel7 || '⊠' || customSpellsPerLevel8 || '⊠' || " +
                        "spellSlotProgression || '⊠' || casterLevel || '⊠' || hideCantrips"
                )
                for (i34 in 0..9) {
                    val str7 = StringBuilder("spellList || '")
                    for (i35 in 0..24) {
                        str7.append(8864.toChar()).append(i34).append("⊠' || spellNames")
                            .append(i34).append("_").append(i35)
                            .append(" || '⊠⊠⊠⊠⊠⊠' || spellPrepared").append(i34).append("_")
                            .append(i35).append(" || '⊠0")
                    }
                    db.execSQL("UPDATE characterdata SET spellList = $str7'")
                }
            }
            if (oldVersion <= 8) {
                db.execSQL("ALTER TABLE characterdata ADD COLUMN noteList TEXT DEFAULT ''")
                db.execSQL("ALTER TABLE characterdata ADD COLUMN hitDiceList TEXT DEFAULT ''")
                db.execSQL(
                    "UPDATE characterdata SET noteList = notesEntry0 || '⊠' || notesEntry1 || '⊠' || notesEntry2 || '⊠' || notesEntry3 || '⊠' || notesEntry4 || '⊠' || notesEntry5 || '⊠' || notesEntry6 || '⊠' || notesEntry7 || '⊠' || notesEntry8 || '⊠' || notesEntry9 || '⊠' || notesEntry10 || '⊠' || notesEntry11 || '⊠' || notesEntry12 || '⊠' || notesEntry13 || '⊠' || notesEntry14 || '⊠' || characterName || '⊠' || characterLevel || '⊠' || coinCurrency0 || '⊠' || coinCurrency1 || '⊠' || coinCurrency2 || '⊠' || coinCurrency3 || '⊠' || coinCurrency4 || '⊠' || experience"
                )
                db.execSQL(
                    "UPDATE characterdata SET hitDiceList = totalHitDiceTypes || '⊠' || hitDieDiceNumber0 || '⊠' || hitDieDiceSize0 || '⊠' || hitDieDiceNumber0 || '⊠' || hitDieDiceNumber1 || '⊠' || hitDieDiceSize1 || '⊠' || hitDieDiceNumber1 || '⊠' || hitDieDiceNumber2 || '⊠' || hitDieDiceSize2 || '⊠' || hitDieDiceNumber2 || '⊠' || hitDieDiceNumber3 || '⊠' || hitDieDiceSize3 || '⊠' || hitDieDiceNumber3"
                )
                db.execSQL("ALTER TABLE characterdata ADD COLUMN classResource TEXT DEFAULT ''")
                db.execSQL("ALTER TABLE characterdata RENAME TO old_data")
                db.createCharacterDataTable()
                db.execSQL(
                    "INSERT INTO characterdata SELECT dataId, initMiscMod, improvedInitiative, currentHealth, maxHealth, currentTempHP, armorBonus, shieldBonus, miscArmorBonus, maxDex, proficiencyBonus, miscSpellAttackBonus, miscSpellDCBonus, castingStatCode, offenseAbilityDisplay, deathSaveSuccesses, deathSaveFailures, showDeathSaves, baseSpeed, speedMiscMod, movementMode, raceCode, subraceCode, backgroundCode, pagePosition0, pagePosition1, pagePosition2, pagePosition3, pagePosition4, unarmoredDefense, featCode, multiclassFeatures, weaponList, abilityScores, skillInfo, spellList, noteList, hitDiceList, classResource FROM old_data"
                )
                db.execSQL("DROP TABLE IF EXISTS old_data")
            } else if (oldVersion == 9) {
                db.execSQL("ALTER TABLE characterdata ADD COLUMN classResource TEXT DEFAULT ''")
            }
            if (oldVersion <= 10) {
                db.execSQL(
                    """
                    CREATE TABLE characterbackups (
                        $commonCharacterColumns,
                        timestamp DATETIME DEFAULT CURRENT_TIMESTAMP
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
            if (oldVersion <= 12) {
                return
            }
            return
        }
        db.execSQL("DROP TABLE IF EXISTS characterdata")
        db.execSQL("DROP TABLE IF EXISTS characterlist")
        onCreate(db)
    }

    private fun migrateFrom2to3(db: SQLiteDatabase) {
        db.execSQL("ALTER TABLE characterdata ADD COLUMN spellSlotProgression TEXT DEFAULT '0'")
        db.execSQL("ALTER TABLE characterdata ADD COLUMN customSpellsPerLevel0 TEXT DEFAULT '0'")
        db.execSQL("ALTER TABLE characterdata ADD COLUMN customSpellsPerLevel1 TEXT DEFAULT '0'")
        db.execSQL("ALTER TABLE characterdata ADD COLUMN customSpellsPerLevel2 TEXT DEFAULT '0'")
        db.execSQL("ALTER TABLE characterdata ADD COLUMN customSpellsPerLevel3 TEXT DEFAULT '0'")
        db.execSQL("ALTER TABLE characterdata ADD COLUMN customSpellsPerLevel4 TEXT DEFAULT '0'")
        db.execSQL("ALTER TABLE characterdata ADD COLUMN customSpellsPerLevel5 TEXT DEFAULT '0'")
        db.execSQL("ALTER TABLE characterdata ADD COLUMN customSpellsPerLevel6 TEXT DEFAULT '0'")
        db.execSQL("ALTER TABLE characterdata ADD COLUMN customSpellsPerLevel7 TEXT DEFAULT '0'")
        db.execSQL("ALTER TABLE characterdata ADD COLUMN customSpellsPerLevel8 TEXT DEFAULT '0'")
    }

    private fun migrateFrom1to2(db: SQLiteDatabase) {
        db.execSQL("ALTER TABLE characterdata ADD COLUMN pagePosition0 TEXT DEFAULT '1'")
        db.execSQL("ALTER TABLE characterdata ADD COLUMN pagePosition1 TEXT DEFAULT '2'")
        db.execSQL("ALTER TABLE characterdata ADD COLUMN pagePosition2 TEXT DEFAULT '3'")
        db.execSQL("ALTER TABLE characterdata ADD COLUMN pagePosition3 TEXT DEFAULT '4'")
        db.execSQL("ALTER TABLE characterdata ADD COLUMN pagePosition4 TEXT DEFAULT '5'")
    }

    private fun SQLiteDatabase.createCharacterDataTable() {
        execSQL(
            """
            CREATE TABLE characterdata (
                $commonCharacterColumns
            )
            """.trimIndent()
        )
    }

    fun insertData(data: Map<String?, String?>) {
        writableDatabase.use { db ->
            val values = ContentValues()
            data.forEach { (key, value) -> values.put(key, value) }
            db.insert("characterdata", null, values)
        }
    }

    fun updateData(data: Map<String?, String?>) {
        writableDatabase.use { db ->
            val values = ContentValues()
            data.forEach { (key, value) -> values.put(key, value) }
            db.update("characterdata", values, "dataId = ?", arrayOf(data["dataId"]))
        }
    }

    val allData: MutableList<MutableMap<String, String?>>
        get() = ArrayList<MutableMap<String, String?>>().apply {
            writableDatabase.use { db ->
                db.rawQuery("SELECT * FROM characterdata", null).use { cursor ->
                    if (cursor.moveToFirst()) {
                        do {
                            add(
                                HashMap<String, String?>(4).apply {
                                    put("dataId", cursor.getString(0))
                                    put("charNumber", cursor.getString(1))
                                    put("varName", cursor.getString(2))
                                    put("varValue", cursor.getString(3))
                                }
                            )
                        } while (cursor.moveToNext())
                    }
                }
            }
        }

    fun getCharacterInfo(
        characterNumber: String?,
        tableName: String?
    ): MutableMap<String, String?> {
        val result = HashMap<String, String?>()
        readableDatabase.use { db ->
            val query = when (tableName) {
                "characterdata" -> SELECT_CHARACTER_DATA_BY_ID
                "characterbackups" -> SELECT_CHARACTER_BACKUP_BY_ID
                else -> throw IllegalArgumentException("Unsupported character table: $tableName")
            }
            db.rawQuery(query, arrayOf(characterNumber)).use { cursor ->
                if (cursor.moveToFirst()) {
                    do {
                        var i = 0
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
                        var i2 = 24
                        while (i < 5) {
                            result["pagePosition$i"] = cursor.getString(i2)
                            i++
                            i2++
                        }
                        result["unarmoredDefense"] = cursor.getString(i2)
                        result["featCode"] = cursor.getString(i2 + 1)
                        result["multiclassFeatures"] = cursor.getString(i2 + 2)
                        result["weaponList"] = cursor.getString(i2 + 3)
                        result["abilityScores"] = cursor.getString(i2 + 4)
                        result["skillInfo"] = cursor.getString(i2 + 5)
                        result["spellList"] = cursor.getString(i2 + 6)
                        result["noteList"] = cursor.getString(i2 + 7)
                        result["hitDiceList"] = cursor.getString(i2 + 8)
                        result["classResource"] = cursor.getString(i2 + 9)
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
            db.execSQL("DELETE FROM characterdata WHERE dataId=?", arrayOf(characterNumber))
        }
    }

    fun changeCharacterNumber(characterNumber: Int) {
        writableDatabase.use { db ->
            db.execSQL(
                "UPDATE characterdata SET dataId = dataId - 1 WHERE dataId>?",
                arrayOf(characterNumber)
            )
        }
    }

    val listInfo: IntArray
        get() {
            val result = intArrayOf(-1, -1, 0)
            readableDatabase.use { db ->
                db.rawQuery("SELECT * FROM characterlist where dataId='1'", null).use {
                    if (it.moveToFirst()) {
                        do {
                            result[0] = it.getString(1).toInt()
                            try {
                                result[2] = it.getString(3).toInt()
                            } catch (_: Exception) {
                                result[2] = 0
                            }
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
            val values = ContentValues()
            values.put("characterNumber", characterNumber.toString())
            values.put("totalCharacters", totalCharacters.toString())
            db.insert("characterlist", null, values)
        }
    }

    fun updateListInfo(characterNumber: Int, totalCharacters: Int) {
        readableDatabase.use { db ->
            val values = ContentValues().apply {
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
            val values = ContentValues().apply {
                put("backgroundColor", colorCode.toString())
            }
            db.insert("characterlist", null, values)
        }
    }

    fun insertBackup(data: MutableMap<String?, String?>, maxBackupEntries: Long) {
        writableDatabase.use { db ->
            val values = ContentValues().apply {
                data.forEach { (key, value) -> put(key, value) }
            }
            db.insert("characterbackups", null, values)
            if (DatabaseUtils.queryNumEntries(db, "characterbackups") > maxBackupEntries) {
                db.execSQL("DELETE FROM characterbackups WHERE timestamp = (SELECT MIN(timestamp) FROM characterbackups)")
            }
        }
    }

    fun deleteBackup(characterNumber: Int) {
        writableDatabase.use { db ->
            db.execSQL("DELETE FROM characterbackups WHERE dataId=?", arrayOf(characterNumber))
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

    companion object {
        private const val SELECT_CHARACTER_DATA_BY_ID =
            "SELECT * FROM characterdata WHERE dataId=?"

        private const val SELECT_CHARACTER_BACKUP_BY_ID =
            "SELECT * FROM characterbackups WHERE dataId=?"

        private const val WEAPON_LIST_MIGRATION =
            "UPDATE characterdata SET weaponList = totalWeapons || '00' || '⊠' || weaponName0 || '⊠' || weaponRange0 || '⊠' || weaponCrit0 || '⊠' || weaponAbility0 || '⊠' || weaponAttackMagicBonus0 || '⊠' || weaponAttackMiscBonus0 || '⊠' || weaponDamageMagicBonus0 || '⊠' || weaponDamageMiscBonus0 || '⊠' || weaponProficient0 || '⊠' || weaponDamageAddAbility0 || '⊠' || weaponDamageTotalDice0 || '⊠' || weaponDamageDiceNumber0_0 || '⊠' || weaponDamageDiceSize0_0 || '⊠' || weaponDamageDiceNumber0_1 || '⊠' || weaponDamageDiceSize0_1 || '⊠' || weaponDamageDiceNumber0_2 || '⊠' || weaponDamageDiceSize0_2 || '⊠' || weaponDamageDiceNumber0_3 || '⊠' || weaponDamageDiceSize0_3" +
                " || '⊠' || weaponName1 || '⊠' || weaponRange1 || '⊠' || weaponCrit1 || '⊠' || weaponAbility1 || '⊠' || weaponAttackMagicBonus1 || '⊠' || weaponAttackMiscBonus1 || '⊠' || weaponDamageMagicBonus1 || '⊠' || weaponDamageMiscBonus1 || '⊠' || weaponProficient1 || '⊠' || weaponDamageAddAbility1 || '⊠' || weaponDamageTotalDice1 || '⊠' || weaponDamageDiceNumber1_0 || '⊠' || weaponDamageDiceSize1_0 || '⊠' || weaponDamageDiceNumber1_1 || '⊠' || weaponDamageDiceSize1_1 || '⊠' || weaponDamageDiceNumber1_2 || '⊠' || weaponDamageDiceSize1_2 || '⊠' || weaponDamageDiceNumber1_3 || '⊠' || weaponDamageDiceSize1_3" +
                " || '⊠' || weaponName2 || '⊠' || weaponRange2 || '⊠' || weaponCrit2 || '⊠' || weaponAbility2 || '⊠' || weaponAttackMagicBonus2 || '⊠' || weaponAttackMiscBonus2 || '⊠' || weaponDamageMagicBonus2 || '⊠' || weaponDamageMiscBonus2 || '⊠' || weaponProficient2 || '⊠' || weaponDamageAddAbility2 || '⊠' || weaponDamageTotalDice2 || '⊠' || weaponDamageDiceNumber2_0 || '⊠' || weaponDamageDiceSize2_0 || '⊠' || weaponDamageDiceNumber2_1 || '⊠' || weaponDamageDiceSize2_1 || '⊠' || weaponDamageDiceNumber2_2 || '⊠' || weaponDamageDiceSize2_2 || '⊠' || weaponDamageDiceNumber2_3 || '⊠' || weaponDamageDiceSize2_3" +
                " || '⊠' || weaponName3 || '⊠' || weaponRange3 || '⊠' || weaponCrit3 || '⊠' || weaponAbility3 || '⊠' || weaponAttackMagicBonus3 || '⊠' || weaponAttackMiscBonus3 || '⊠' || weaponDamageMagicBonus3 || '⊠' || weaponDamageMiscBonus3 || '⊠' || weaponProficient3 || '⊠' || weaponDamageAddAbility3 || '⊠' || weaponDamageTotalDice3 || '⊠' || weaponDamageDiceNumber3_0 || '⊠' || weaponDamageDiceSize3_0 || '⊠' || weaponDamageDiceNumber3_1 || '⊠' || weaponDamageDiceSize3_1 || '⊠' || weaponDamageDiceNumber3_2 || '⊠' || weaponDamageDiceSize3_2 || '⊠' || weaponDamageDiceNumber3_3 || '⊠' || weaponDamageDiceSize3_3" +
                " || '⊠' || weaponName4 || '⊠' || weaponRange4 || '⊠' || weaponCrit4 || '⊠' || weaponAbility4 || '⊠' || weaponAttackMagicBonus4 || '⊠' || weaponAttackMiscBonus4 || '⊠' || weaponDamageMagicBonus4 || '⊠' || weaponDamageMiscBonus4 || '⊠' || weaponProficient4 || '⊠' || weaponDamageAddAbility4 || '⊠' || weaponDamageTotalDice4 || '⊠' || weaponDamageDiceNumber4_0 || '⊠' || weaponDamageDiceSize4_0 || '⊠' || weaponDamageDiceNumber4_1 || '⊠' || weaponDamageDiceSize4_1 || '⊠' || weaponDamageDiceNumber4_2 || '⊠' || weaponDamageDiceSize4_2 || '⊠' || weaponDamageDiceNumber4_3 || '⊠' || weaponDamageDiceSize4_3" +
                " || '⊠' || weaponName5 || '⊠' || weaponRange5 || '⊠' || weaponCrit5 || '⊠' || weaponAbility5 || '⊠' || weaponAttackMagicBonus5 || '⊠' || weaponAttackMiscBonus5 || '⊠' || weaponDamageMagicBonus5 || '⊠' || weaponDamageMiscBonus5 || '⊠' || weaponProficient5 || '⊠' || weaponDamageAddAbility5 || '⊠' || weaponDamageTotalDice5 || '⊠' || weaponDamageDiceNumber5_0 || '⊠' || weaponDamageDiceSize5_0 || '⊠' || weaponDamageDiceNumber5_1 || '⊠' || weaponDamageDiceSize5_1 || '⊠' || weaponDamageDiceNumber5_2 || '⊠' || weaponDamageDiceSize5_2 || '⊠' || weaponDamageDiceNumber5_3 || '⊠' || weaponDamageDiceSize5_3" +
                " || '⊠' || weaponName6 || '⊠' || weaponRange6 || '⊠' || weaponCrit6 || '⊠' || weaponAbility6 || '⊠' || weaponAttackMagicBonus6 || '⊠' || weaponAttackMiscBonus6 || '⊠' || weaponDamageMagicBonus6 || '⊠' || weaponDamageMiscBonus6 || '⊠' || weaponProficient6 || '⊠' || weaponDamageAddAbility6 || '⊠' || weaponDamageTotalDice6 || '⊠' || weaponDamageDiceNumber6_0 || '⊠' || weaponDamageDiceSize6_0 || '⊠' || weaponDamageDiceNumber6_1 || '⊠' || weaponDamageDiceSize6_1 || '⊠' || weaponDamageDiceNumber6_2 || '⊠' || weaponDamageDiceSize6_2 || '⊠' || weaponDamageDiceNumber6_3 || '⊠' || weaponDamageDiceSize6_3" +
                " || '⊠' || weaponName7 || '⊠' || weaponRange7 || '⊠' || weaponCrit7 || '⊠' || weaponAbility7 || '⊠' || weaponAttackMagicBonus7 || '⊠' || weaponAttackMiscBonus7 || '⊠' || weaponDamageMagicBonus7 || '⊠' || weaponDamageMiscBonus7 || '⊠' || weaponProficient7 || '⊠' || weaponDamageAddAbility7 || '⊠' || weaponDamageTotalDice7 || '⊠' || weaponDamageDiceNumber7_0 || '⊠' || weaponDamageDiceSize7_0 || '⊠' || weaponDamageDiceNumber7_1 || '⊠' || weaponDamageDiceSize7_1 || '⊠' || weaponDamageDiceNumber7_2 || '⊠' || weaponDamageDiceSize7_2 || '⊠' || weaponDamageDiceNumber7_3 || '⊠' || weaponDamageDiceSize7_3" +
                " || '⊠' || weaponName8 || '⊠' || weaponRange8 || '⊠' || weaponCrit8 || '⊠' || weaponAbility8 || '⊠' || weaponAttackMagicBonus8 || '⊠' || weaponAttackMiscBonus8 || '⊠' || weaponDamageMagicBonus8 || '⊠' || weaponDamageMiscBonus8 || '⊠' || weaponProficient8 || '⊠' || weaponDamageAddAbility8 || '⊠' || weaponDamageTotalDice8 || '⊠' || weaponDamageDiceNumber8_0 || '⊠' || weaponDamageDiceSize8_0 || '⊠' || weaponDamageDiceNumber8_1 || '⊠' || weaponDamageDiceSize8_1 || '⊠' || weaponDamageDiceNumber8_2 || '⊠' || weaponDamageDiceSize8_2 || '⊠' || weaponDamageDiceNumber8_3 || '⊠' || weaponDamageDiceSize8_3" +
                " || '⊠' || weaponName9 || '⊠' || weaponRange9 || '⊠' || weaponCrit9 || '⊠' || weaponAbility9 || '⊠' || weaponAttackMagicBonus9 || '⊠' || weaponAttackMiscBonus9 || '⊠' || weaponDamageMagicBonus9 || '⊠' || weaponDamageMiscBonus9 || '⊠' || weaponProficient9 || '⊠' || weaponDamageAddAbility9 || '⊠' || weaponDamageTotalDice9 || '⊠' || weaponDamageDiceNumber9_0 || '⊠' || weaponDamageDiceSize9_0 || '⊠' || weaponDamageDiceNumber9_1 || '⊠' || weaponDamageDiceSize9_1 || '⊠' || weaponDamageDiceNumber9_2 || '⊠' || weaponDamageDiceSize9_2 || '⊠' || weaponDamageDiceNumber9_3 || '⊠' || weaponDamageDiceSize9_3"

        private val commonCharacterColumns = """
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
        """.trimIndent()
    }
}
