package io.github.arhor.dnd.companion.data

import android.annotation.SuppressLint
import android.content.ContentValues
import android.content.Context
import android.database.DatabaseUtils
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import io.github.arhor.dnd.companion.domain.BackupStub
import java.io.FileOutputStream
import java.io.IOException
import java.io.InputStream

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
        db.execSQL(
            """
            CREATE TABLE customimportdata (
                dataId     INTEGER PRIMARY KEY,
                jsonString TEXT    NOT NULL DEFAULT ''
            )
            """.trimIndent()
        )
        db.execSQL(
            """
            CREATE TABLE contentupdatedata (
                dataId     INTEGER PRIMARY KEY,
                jsonString TEXT    NOT NULL DEFAULT ''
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
                val str =
                    StringBuilder("currentLevel || ',' || classCode || ',' || archetypeCode || ',10,10'")

                for (i20 in 0..9) {
                    str.append(" || ',' || classFeaturesA").append(i20)
                }
                for (i21 in 0..9) {
                    str.append(" || ',' || classFeaturesB").append(i21)
                }
                db.execSQL("UPDATE characterdata SET multiclassFeatures = $str")
            }
            val str2 = StringBuilder()
            if (oldVersion <= 7) {
                db.execSQL("ALTER TABLE characterdata ADD COLUMN weaponList TEXT DEFAULT ''")
                val str3 = StringBuilder("totalWeapons || '00'")
                for (i22 in 0..9) {
                    str3.append(" || '⊠' || weaponName").append(i22)
                        .append(" || '⊠' || weaponRange").append(i22)
                        .append(" || '⊠' || weaponCrit").append(i22)
                        .append(" || '⊠' || weaponAbility").append(i22)
                        .append(" || '⊠' || weaponAttackMagicBonus").append(i22)
                        .append(" || '⊠' || weaponAttackMiscBonus").append(i22)
                        .append(" || '⊠' || weaponDamageMagicBonus").append(i22)
                        .append(" || '⊠' || weaponDamageMiscBonus").append(i22)
                        .append(" || '⊠' || weaponProficient").append(i22)
                        .append(" || '⊠' || weaponDamageAddAbility").append(i22)
                        .append(" || '⊠' || weaponDamageTotalDice").append(i22)
                    for (i23 in 0..3) {
                        str3.append(" || '⊠' || weaponDamageDiceNumber").append(i22).append("_")
                            .append(i23).append(" || '⊠' || weaponDamageDiceSize").append(i22)
                            .append("_").append(i23)
                    }
                }
                db.execSQL("UPDATE characterdata SET weaponList = $str3")
                db.execSQL("ALTER TABLE characterdata ADD COLUMN abilityScores TEXT DEFAULT ''")
                val str4 =
                    StringBuilder("strScore || '⊠' || dexScore || '⊠' || conScore || '⊠' || intScore || '⊠' || wisScore || '⊠' || chaScore")
                for (i24 in 0..5) {
                    str4.append(" || '⊠' || saveProficiency").append(i24)
                }
                for (i25 in 0..5) {
                    str4.append(" || '⊠' || miscSaveBonus").append(i25)
                }
                db.execSQL("UPDATE characterdata SET abilityScores = " + str4.append(" || '⊠' || auraOfProtection"))
                db.execSQL("ALTER TABLE characterdata ADD COLUMN skillInfo TEXT DEFAULT ''")
                val str5 = StringBuilder("proficientSkills0")
                for (i26 in 1..17) {
                    str5.append(" || '⊠' || proficientSkills").append(i26)
                }
                for (i27 in 0..17) {
                    str5.append(" || '⊠' || miscSkillBonus").append(i27)
                }
                for (i28 in 0..17) {
                    str5.append(" || '⊠' || doubleSkillProficiency").append(i28)
                }
                for (i29 in 0..17) {
                    str5.append(" || '⊠' || halfSkillProficiency").append(i29)
                }
                for (i30 in 0..17) {
                    str5.append(" || '⊠' || roundUpHalfSkillProficiency").append(i30)
                }
                db.execSQL("UPDATE characterdata SET skillInfo = $str5")
                db.execSQL("ALTER TABLE characterdata ADD COLUMN spellList TEXT DEFAULT ''")
                val str6 = StringBuilder()
                for (i31 in 0..9) {
                    str6.append("spellsRemainingToday").append(i31).append(" || '⊠' || ")
                }
                for (i32 in 0..9) {
                    str6.append("showSpellLevelSpells").append(i32).append(" || '⊠' || ")
                }
                for (i33 in 0..8) {
                    str6.append("customSpellsPerLevel").append(i33).append(" || '⊠' || ")
                }
                db.execSQL("UPDATE characterdata SET spellList = " + (str6.toString() + "spellSlotProgression || '⊠' || casterLevel || '⊠' || hideCantrips"))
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
                for (i36 in 0..14) {
                    str2.append("notesEntry").append(i36).append(" || '⊠' || ")
                }
                val str8 =
                    StringBuilder((str2.toString() + "characterName || '⊠' || ") + "characterLevel || '⊠' || ")
                for (i37 in 0..4) {
                    str8.append("coinCurrency").append(i37).append(" || '⊠' || ")
                }
                db.execSQL("UPDATE characterdata SET noteList = " + (str8.toString() + "experience"))
                val str9 = StringBuilder("totalHitDiceTypes")
                for (i38 in 0..3) {
                    str9.append(" || '⊠' || hitDieDiceNumber").append(i38)
                        .append(" || '⊠' || hitDieDiceSize").append(i38)
                        .append(" || '⊠' || hitDieDiceNumber").append(i38)
                }
                db.execSQL("UPDATE characterdata SET hitDiceList = $str9")
                db.execSQL("ALTER TABLE characterdata ADD COLUMN classResource TEXT DEFAULT ''")
                db.execSQL("ALTER TABLE characterdata RENAME TO old_data")
                db.createCharacterDataTable()
                val str10 =
                    StringBuilder("INSERT INTO characterdata SELECT dataId, initMiscMod, improvedInitiative, currentHealth, maxHealth, currentTempHP, armorBonus, shieldBonus, miscArmorBonus, maxDex, proficiencyBonus, miscSpellAttackBonus, miscSpellDCBonus, castingStatCode, offenseAbilityDisplay, deathSaveSuccesses, deathSaveFailures, showDeathSaves, baseSpeed, speedMiscMod, movementMode, raceCode, subraceCode, backgroundCode")
                for (i39 in 0..4) {
                    str10.append(", pagePosition").append(i39)
                }
                db.execSQL(
                    str10.append(", unarmoredDefense, featCode, multiclassFeatures, weaponList, abilityScores, skillInfo, spellList, noteList, hitDiceList, classResource FROM old_data")
                        .toString()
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
            if (oldVersion <= 11) {
                db.execSQL("CREATE TABLE customimportdata ( dataId INTEGER PRIMARY KEY, jsonString TEXT NOT NULL DEFAULT '')")
            }
            if (oldVersion <= 12) {
                db.execSQL("CREATE TABLE contentupdatedata ( dataId INTEGER PRIMARY KEY, jsonString TEXT NOT NULL DEFAULT '')")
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
        for (i4 in 0..8) {
            db.execSQL("ALTER TABLE characterdata ADD COLUMN customSpellsPerLevel$i4 TEXT DEFAULT '0'")
        }
    }

    private fun migrateFrom1to2(db: SQLiteDatabase) {
        repeat(5) {
            db.execSQL(
                "ALTER TABLE characterdata ADD COLUMN pagePosition$it TEXT DEFAULT '${it + 1}'"
            )
        }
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

    fun insertData(data: java.util.HashMap<String?, String?>) {
        writableDatabase.use { db ->
            val values = ContentValues()
            data.forEach { (key, value) -> values.put(key, value) }
            db.insert("characterdata", null, values)
        }
    }

    fun updateData(data: java.util.HashMap<String?, String?>) {
        writableDatabase.use { db ->
            val values = ContentValues()
            data.forEach { (key: String?, value: String?) -> values.put(key, value) }
            db.update("characterdata", values, "dataId = ?", arrayOf(data["dataId"]))
        }
    }

    val allData: ArrayList<HashMap<String?, String?>?>
        get() {
            val result = java.util.ArrayList<java.util.HashMap<String?, String?>?>()
            writableDatabase.use { db ->
                db.rawQuery("SELECT * FROM characterdata", null).use { cursor ->
                    if (cursor.moveToFirst()) {
                        do {
                            val map = HashMap<String?, String?>()
                            map["dataId"] = cursor.getString(0)
                            map["charNumber"] = cursor.getString(1)
                            map["varName"] = cursor.getString(2)
                            map["varValue"] = cursor.getString(3)
                            result.add(map)
                        } while (cursor.moveToNext())
                    }
                }
            }
            return result
        }

    fun getCharacterInfo(
        characterNumber: String?,
        tableName: String?
    ): java.util.HashMap<String?, String?> {
        val result = java.util.HashMap<String?, String?>()
        readableDatabase.use { db ->
            db.rawQuery(
                "SELECT * FROM $tableName where dataId='$characterNumber'",
                null
            ).use { cursor ->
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

    fun getDataInfo(characterNumber: String?): java.util.HashMap<String?, String?> {
        return getCharacterInfo(characterNumber, "characterdata")
    }

    fun deleteCharacter(characterNumber: Int) {
        writableDatabase.use { db ->
            db.execSQL("DELETE FROM  characterdata where dataId='$characterNumber'")
        }
    }

    fun changeCharacterNumber(characterNumber: Int) {
        writableDatabase.use { db ->
            db.execSQL("UPDATE characterdata SET dataId = dataId - 1 where dataId>'$characterNumber'")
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
    }

    fun setBackground(colorCode: Int) {
        readableDatabase.use { db ->
            val values = ContentValues().apply {
                put("backgroundColor", colorCode.toString())
            }
            db.insert("characterlist", null, values)
        }
    }

    fun updateBackground(colorCode: Int) {
        readableDatabase.use { db ->
            val values = ContentValues().apply {
                put("backgroundColor", colorCode.toString())
            }
            db.update("characterlist", values, "dataId = '1'", null)
        }
    }

    @Throws(IOException::class)
    fun importDatabase(source: InputStream) {
        close()
        FileOutputStream(DB_FILEPATH).use { target ->
            val buff = ByteArray(8192)
            var numBytesRead: Int
            do {
                numBytesRead = source.read(buff).also {
                    if (it > 0) {
                        target.write(buff, 0, it)
                    }
                }
            } while (numBytesRead > 0)
            writableDatabase.close()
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
            db.execSQL("DELETE FROM  characterbackups where dataId='$characterNumber'")
        }
    }

    fun getBackupInfo(characterNumber: String?): java.util.HashMap<String?, String?> {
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
                }
            }
        }

    var customJSONString: String?
        get() = readableDatabase.use { db ->
            db.rawQuery("SELECT * FROM customimportdata where dataId='1'", null).use {
                if (it.moveToFirst()) {
                    it.getString(1)
                } else {
                    "TABLE_IS_EMPTY"
                }
            }
        }
        set(jsonString) {
            readableDatabase.use { db ->
                val contentValues = ContentValues()
                contentValues.put("jsonString", jsonString)
                db.insert("customimportdata", null, contentValues)
            }
        }

    fun updateCustomJSONString(jsonString: String?) {
        readableDatabase.use { db ->
            val contentValues = ContentValues()
            contentValues.put("jsonString", jsonString)
            db.update("customimportdata", contentValues, "dataId = '1'", null)
        }
    }

    var contentUpdateJSONString: String?
        get() = readableDatabase.use { db ->
            db.rawQuery("SELECT * FROM contentupdatedata where dataId='1'", null).use {
                if (it.moveToFirst()) {
                    it.getString(1)
                } else {
                    "TABLE_IS_EMPTY"
                }
            }
        }
        set(jsonString) {
            readableDatabase.use { db ->
                val contentValues = ContentValues()
                contentValues.put("jsonString", jsonString)
                db.insert("contentupdatedata", null, contentValues)
            }
        }

    fun updateContentUpdateJSONString(jsonString: String?) {
        readableDatabase.use { db ->
            val contentValues = ContentValues()
            contentValues.put("jsonString", jsonString)
            db.update("contentupdatedata", contentValues, "dataId = '1'", null)
        }
    }

    companion object {
        @SuppressLint("SdCardPath")
        const val DB_FILEPATH =
            "/data/data/io.github.arhor.dnd.companion/databases/charactersheetdata.db"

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
