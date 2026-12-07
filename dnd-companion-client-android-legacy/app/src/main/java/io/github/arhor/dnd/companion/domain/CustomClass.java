package io.github.arhor.dnd.companion.domain;

import android.util.Log;

import androidx.room.FtsOptions;

import com.google.android.gms.measurement.api.AppMeasurementSdk;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class CustomClass implements Comparable<CustomClass> {
    public static String[] abilityStrings = {"strength", "dexterity", "constitution", "intelligence", "wisdom", "charisma"};
    public static String[] skillStrings = {"athletics", "acrobatics", "sleight of hand", "stealth", "arcana", "history", "investigation", "nature", "religion", "animal handling", "insight", "medicine", "perception", "survival", "deception", "intimidation", "performance", "persuasion"};
    public static String[] castStrings = {"full", "half", "third", "custom"};

    public int maxLevel;
    public String name = "";
    public String displayName = "";
    public boolean defaultClass = false;
    public int hitDie = 0;
    public List<String> armor = new ArrayList();
    public List<String> weapons = new ArrayList();
    public List<String> tools = new ArrayList();
    public List<String> languages = new ArrayList();
    public List<Equipment> equipment = new ArrayList();
    public boolean[] saves = {false, false, false, false, false, false};
    public List<String> classSkills = new ArrayList();
    public int skillCount = 0;
    public int spellProgression = -1;
    public boolean spellRoundUp = false;
    public int spellcastingAbility = -1;
    public CustomCondition.CustomAndCondition multiclassAbilities = new CustomCondition.CustomAndCondition();
    public List<String> multiclassArmor = new ArrayList();
    public List<String> multiclassWeapons = new ArrayList();
    public List<String> multiclassTools = new ArrayList();
    public List<String> multiclassLanguages = new ArrayList();
    public boolean[] multiclassSaves = {false, false, false, false, false, false};
    public List<String> multiclassSkills = new ArrayList();
    public int multiclassSkillCount = 0;
    public List<ClassLevel> levels = new ArrayList();

    public static void parseJSONObjectAndFillLevelsList(JSONObject jSONObject, List<ClassLevel> list) {
        int iOptInt = jSONObject.optInt("maxlevel", 20);
        for (int i = 1; i <= iOptInt; i++) {
            Object objOpt = jSONObject.opt(Integer.toString(i));
            if (objOpt != null) {
                ClassLevel objectIntoClassLevel = ClassLevel.parseObjectIntoClassLevel(i, objOpt);
                if (!objectIntoClassLevel.isEmpty()) {
                    list.add(objectIntoClassLevel);
                }
            }
        }
        Object objOpt2 = jSONObject.opt("all");
        if (objOpt2 != null) {
            ClassLevel objectIntoClassLevel2 = ClassLevel.parseObjectIntoClassLevel(-1, objOpt2);
            if (objectIntoClassLevel2.isEmpty()) {
                return;
            }
            list.add(objectIntoClassLevel2);
        }
    }

    public String print() {
        return this.name + ", hitdie: " + this.hitDie + ", armor " + this.armor.size() + ", weapons " + this.weapons.size() + ", tools " + this.tools.size() + ", languages " + this.languages.size() + ", equipment " + this.equipment.size() + ", skills " + this.skillCount + ", progression " + this.spellProgression + ", levels " + this.levels.size();
    }

    @Override // java.lang.Comparable
    public int compareTo(CustomClass customClass) {
        if (customClass == null) {
            return 0;
        }
        return getName().compareTo(customClass.getName());
    }

    public String getName() {
        if (this.displayName.isEmpty()) {
            return this.name;
        }
        return this.displayName;
    }

    public boolean importCustomClassAsJSONObject(JSONObject jSONObject) throws JSONException {
        this.armor = new ArrayList();
        this.weapons = new ArrayList();
        this.tools = new ArrayList();
        this.languages = new ArrayList();
        this.equipment = new ArrayList();
        this.multiclassAbilities = new CustomCondition.CustomAndCondition();
        this.multiclassArmor = new ArrayList();
        this.multiclassWeapons = new ArrayList();
        this.multiclassTools = new ArrayList();
        this.multiclassLanguages = new ArrayList();
        this.levels = new ArrayList();
        try {
            if (jSONObject.length() == 1 && jSONObject.has("license")) {
                return true;
            }
            this.name = jSONObject.getString(AppMeasurementSdk.ConditionalUserProperty.NAME);
            this.displayName = jSONObject.optString("displayname");
            this.defaultClass = jSONObject.optBoolean("default", false);
            this.hitDie = jSONObject.optInt("hitdie", 8);
            this.skillCount = jSONObject.optInt("skillcount");
            Object objOpt = jSONObject.opt("spellprogression");
            if (objOpt instanceof String) {
                int i = 0;
                while (i < 4) {
                    if (((String) objOpt).equalsIgnoreCase(castStrings[i])) {
                        this.spellProgression = i;
                        i = 5;
                    }
                    i++;
                }
            }
            this.spellRoundUp = jSONObject.optBoolean("spellroundup");
            String strOptString = jSONObject.optString("spellcastingability");
            if (strOptString.length() > 0) {
                int i2 = 0;
                while (true) {
                    String[] strArr = abilityStrings;
                    if (i2 >= strArr.length) {
                        break;
                    }
                    if (strOptString.equalsIgnoreCase(strArr[i2])) {
                        this.spellcastingAbility = i2;
                        i2 = 6;
                    }
                    i2++;
                }
            }
            String[] strArr2 = {"armorproficiencies", "weaponproficiencies", "toolproficiencies", "languages"};
            List<List<String>> stringLists = parseStringLists(jSONObject, strArr2);
            if (stringLists.size() == 4) {
                this.armor = stringLists.get(0);
                this.weapons = stringLists.get(1);
                this.tools = stringLists.get(2);
                this.languages = stringLists.get(3);
            }
            Object objOpt2 = jSONObject.opt("equipment");
            if (objOpt2 instanceof JSONArray) {
                for (int i3 = 0; i3 < ((JSONArray) objOpt2).length(); i3++) {
                    Equipment objectIntoEquipment = Equipment.parseObjectIntoEquipment(((JSONArray) objOpt2).opt(i3));
                    if (objectIntoEquipment != null && !objectIntoEquipment.isEmpty()) {
                        this.equipment.add(objectIntoEquipment);
                    }
                }
            } else if (objOpt2 instanceof JSONObject) {
                Equipment objectIntoEquipment2 = Equipment.parseObjectIntoEquipment(objOpt2);
                if (objectIntoEquipment2 != null && !objectIntoEquipment2.isEmpty()) {
                    this.equipment.add(objectIntoEquipment2);
                }
            } else if ((objOpt2 instanceof String) && !((String) objOpt2).isEmpty()) {
                this.equipment.add(new Equipment((String) objOpt2));
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("saveproficiencies");
            if (jSONArrayOptJSONArray != null) {
                ArrayList arrayList = new ArrayList();
                for (int i4 = 0; i4 < jSONArrayOptJSONArray.length(); i4++) {
                    arrayList.add(jSONArrayOptJSONArray.getString(i4).toLowerCase());
                }
                int i5 = 0;
                while (true) {
                    String[] strArr3 = abilityStrings;
                    if (i5 >= strArr3.length) {
                        break;
                    }
                    this.saves[i5] = arrayList.contains(strArr3[i5]);
                    i5++;
                }
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("classskills");
            if (jSONArrayOptJSONArray2 != null) {
                ArrayList arrayList2 = new ArrayList();
                for (int i6 = 0; i6 < jSONArrayOptJSONArray2.length(); i6++) {
                    arrayList2.add(jSONArrayOptJSONArray2.getString(i6).toLowerCase());
                }
                int i7 = 0;
                while (true) {
                    String[] strArr4 = skillStrings;
                    if (i7 >= strArr4.length) {
                        break;
                    }
                    if (arrayList2.contains(strArr4[i7])) {
                        this.classSkills.add(skillStrings[i7]);
                    }
                    i7++;
                }
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("multiclass");
            if (jSONObjectOptJSONObject != null) {
                Object objOpt3 = jSONObjectOptJSONObject.opt("abilityscoreprerequisites");
                if (objOpt3 != null) {
                    this.multiclassAbilities = CustomCondition.CustomAndCondition.parseObjectIntoCustomAndCondition(objOpt3);
                }
                List<List<String>> stringLists2 = parseStringLists(jSONObjectOptJSONObject, strArr2);
                if (stringLists2.size() == 4) {
                    this.multiclassArmor = stringLists2.get(0);
                    this.multiclassWeapons = stringLists2.get(1);
                    this.multiclassTools = stringLists2.get(2);
                    this.multiclassLanguages = stringLists2.get(3);
                }
                this.multiclassSkillCount = jSONObjectOptJSONObject.optInt("skillcount");
                JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject.optJSONArray("saveproficiencies");
                if (jSONArrayOptJSONArray3 != null) {
                    ArrayList arrayList3 = new ArrayList();
                    for (int i8 = 0; i8 < jSONArrayOptJSONArray3.length(); i8++) {
                        arrayList3.add(jSONArrayOptJSONArray3.getString(i8).toLowerCase());
                    }
                    int i9 = 0;
                    while (true) {
                        String[] strArr5 = abilityStrings;
                        if (i9 >= strArr5.length) {
                            break;
                        }
                        this.multiclassSaves[i9] = arrayList3.contains(strArr5[i9]);
                        i9++;
                    }
                }
                JSONArray jSONArrayOptJSONArray4 = jSONObjectOptJSONObject.optJSONArray("skillproficiencies");
                if (jSONArrayOptJSONArray4 != null) {
                    ArrayList arrayList4 = new ArrayList();
                    for (int i10 = 0; i10 < jSONArrayOptJSONArray4.length(); i10++) {
                        arrayList4.add(jSONArrayOptJSONArray4.getString(i10).toLowerCase());
                    }
                    int i11 = 0;
                    while (true) {
                        String[] strArr6 = skillStrings;
                        if (i11 >= strArr6.length) {
                            break;
                        }
                        if (arrayList4.contains(strArr6[i11])) {
                            this.multiclassSkills.add(skillStrings[i11]);
                        }
                        i11++;
                    }
                }
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("level");
            if (jSONObjectOptJSONObject2 != null) {
                this.maxLevel = jSONObjectOptJSONObject2.optInt("maxlevel", 20);
                parseJSONObjectAndFillLevelsList(jSONObjectOptJSONObject2, this.levels);
            } else {
                Log.i("Class Json", "level is NULL");
            }
            return false;
        } catch (JSONException e) {
            Log.i("JSON", "Class Exception");
            throw e;
        } catch (Exception e2) {
            Log.i("Exception?", e2.toString());
            return false;
        }
    }

    public JSONObject getCustomClassAsJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(AppMeasurementSdk.ConditionalUserProperty.NAME, this.name);
            if (!this.displayName.isEmpty()) {
                jSONObject.put("displayname", this.displayName);
            }
            if (this.defaultClass) {
                jSONObject.put("default", "true");
            }
            jSONObject.put("hitdie", Integer.toString(this.hitDie));
            if (this.armor.size() > 0) {
                jSONObject.put("armorproficiencies", new JSONArray((Collection) this.armor));
            }
            if (this.weapons.size() > 0) {
                jSONObject.put("weaponproficiencies", new JSONArray((Collection) this.weapons));
            }
            if (this.tools.size() > 0) {
                jSONObject.put("toolproficiencies", new JSONArray((Collection) this.tools));
            }
            if (this.languages.size() > 0) {
                jSONObject.put("languages", new JSONArray((Collection) this.languages));
            }
            if (this.equipment.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < this.equipment.size(); i++) {
                    jSONArray.put(this.equipment.get(i).getEquipmentAsObject());
                }
                jSONObject.put("equipment", jSONArray);
            }
            JSONArray jSONArray2 = new JSONArray();
            for (int i2 = 0; i2 < 6; i2++) {
                if (this.saves[i2]) {
                    jSONArray2.put(abilityStrings[i2]);
                }
            }
            if (jSONArray2.length() > 0) {
                jSONObject.put("saveproficiencies", jSONArray2);
            }
            if (this.classSkills.size() > 0) {
                ArrayList arrayList = new ArrayList(this.classSkills);
                Collections.sort(arrayList);
                jSONObject.put("classskills", new JSONArray((Collection) arrayList));
            }
            int i3 = this.skillCount;
            if (i3 > 0) {
                jSONObject.put("skillcount", Integer.toString(i3));
            }
            int i4 = this.spellProgression;
            if (i4 >= 0 && i4 < 4) {
                jSONObject.put("spellprogression", castStrings[i4]);
            }
            if (this.spellRoundUp) {
                jSONObject.put("spellroundup", "true");
            }
            int i5 = this.spellcastingAbility;
            if (i5 >= 0 && i5 < 6) {
                jSONObject.put("spellcastingability", abilityStrings[i5]);
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("abilityscoreprerequisites", this.multiclassAbilities.getConditionsAsJSONArray());
            if (this.multiclassArmor.size() > 0) {
                jSONObject2.put("armorproficiencies", new JSONArray((Collection) this.multiclassArmor));
            }
            if (this.multiclassWeapons.size() > 0) {
                jSONObject2.put("weaponproficiencies", new JSONArray((Collection) this.multiclassWeapons));
            }
            if (this.multiclassTools.size() > 0) {
                jSONObject2.put("toolproficiencies", new JSONArray((Collection) this.multiclassTools));
            }
            if (this.multiclassLanguages.size() > 0) {
                jSONObject2.put("languages", new JSONArray((Collection) this.multiclassLanguages));
            }
            int i6 = this.multiclassSkillCount;
            if (i6 > 0) {
                jSONObject2.put("skillcount", Integer.toString(i6));
            }
            JSONArray jSONArray3 = new JSONArray();
            for (int i7 = 0; i7 < 6; i7++) {
                if (this.multiclassSaves[i7]) {
                    jSONArray3.put(abilityStrings[i7]);
                }
            }
            if (jSONArray3.length() > 0) {
                jSONObject2.put("saveproficiencies", jSONArray3);
            }
            if (this.multiclassSkills.size() > 0) {
                ArrayList arrayList2 = new ArrayList(this.multiclassSkills);
                Collections.sort(arrayList2);
                jSONObject2.put("skillproficiencies", new JSONArray((Collection) arrayList2));
            }
            if (jSONObject2.length() > 0) {
                jSONObject.put("multiclass", jSONObject2);
            }
            if (this.levels.size() > 0) {
                JSONObject jSONObject3 = new JSONObject();
                JSONArray jSONArray4 = null;
                for (int i8 = 0; i8 < this.levels.size(); i8++) {
                    if (this.levels.get(i8).level == -1) {
                        jSONArray4 = new JSONArray();
                        for (int i9 = 0; i9 < this.levels.get(i8).features.size(); i9++) {
                            jSONArray4.put(this.levels.get(i8).features.get(i9).getCustomFeatureAsJSON());
                        }
                    } else {
                        JSONArray jSONArray5 = new JSONArray();
                        for (int i10 = 0; i10 < this.levels.get(i8).features.size(); i10++) {
                            jSONArray5.put(this.levels.get(i8).features.get(i10).getCustomFeatureAsJSON());
                        }
                        jSONObject3.put(Integer.toString(this.levels.get(i8).level), jSONArray5);
                    }
                }
                if (jSONArray4 != null) {
                    jSONObject3.put("all", jSONArray4);
                }
                if (jSONObject3.length() > 0) {
                    jSONObject.put("level", jSONObject3);
                }
            }
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    public List<List<String>> parseStringLists(JSONObject jSONObject, String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            ArrayList arrayList2 = new ArrayList();
            Object objOpt = jSONObject.opt(str);
            if (objOpt instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) objOpt;
                for (int i = 0; i < jSONArray.length(); i++) {
                    Object objOpt2 = jSONArray.opt(i);
                    if (objOpt2 instanceof String) {
                        arrayList2.add(jSONArray.optString(i));
                    } else if (objOpt2 instanceof JSONObject) {
                        arrayList2.add(parseComplexString((JSONObject) objOpt2));
                    }
                }
            } else if (objOpt instanceof String) {
                arrayList2.add(objOpt);
            }
            arrayList.add(arrayList2);
        }
        return arrayList;
    }

    public String parseComplexString(JSONObject jSONObject) {
        return "";
    }

    public static class Equipment {
        public String name;
        public int quantity;

        public Equipment() {
            this.name = "";
            this.quantity = 1;
        }

        public Equipment(String str) {
            this.name = str;
            this.quantity = 1;
        }

        public static Equipment parseObjectIntoEquipment(Object obj) {
            if (obj instanceof String) {
                return new Equipment((String) obj);
            }
            if (obj instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) obj;
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("armor");
                if (jSONObjectOptJSONObject != null) {
                    return ArmorEquipment.parseJSONObjectIntoArmorEquipment(jSONObjectOptJSONObject);
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("weapon");
                if (jSONObjectOptJSONObject2 != null) {
                    return WeaponEquipment.parseJSONObjectIntoWeaponEquipment(jSONObjectOptJSONObject2);
                }
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("selection");
                if (jSONArrayOptJSONArray != null) {
                    return SelectEquipment.parseJSONArrayIntoSelectEquipment(jSONArrayOptJSONArray, true);
                }
                return null;
            }
            if (obj instanceof JSONArray) {
                return SelectEquipment.parseJSONArrayIntoSelectEquipment((JSONArray) obj, false);
            }
            return null;
        }

        public String getName() {
            if (this.quantity > 1) {
                return this.name + " (" + this.quantity + ")";
            }
            return this.name;
        }

        public boolean isEmpty() {
            return this.name.isEmpty();
        }

        public Object getEquipmentAsObject() {
            return this.name;
        }
    }

    public static class ArmorEquipment extends Equipment {
        public String type = "";
        public boolean showOnlyIfProficient = false;

        public static ArmorEquipment parseJSONObjectIntoArmorEquipment(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            ArmorEquipment armorEquipment = new ArmorEquipment();
            armorEquipment.showOnlyIfProficient = jSONObject.optBoolean("checkforproficiency");
            armorEquipment.quantity = jSONObject.optInt("quantity", 1);
            Object objOpt = jSONObject.opt(AppMeasurementSdk.ConditionalUserProperty.NAME);
            if (objOpt instanceof String) {
                String str = (String) objOpt;
                if (!str.isEmpty()) {
                    armorEquipment.name = str;
                    return armorEquipment;
                }
            }
            Object objOpt2 = jSONObject.opt("type");
            if (objOpt2 instanceof String) {
                String str2 = (String) objOpt2;
                if (!str2.isEmpty()) {
                    armorEquipment.type = str2;
                    return armorEquipment;
                }
            }
            return null;
        }

        @Override // io.github.arhor.dnd.companion.domain.CustomClass.Equipment
        public boolean isEmpty() {
            return this.type.isEmpty() && super.isEmpty();
        }

        @Override // io.github.arhor.dnd.companion.domain.CustomClass.Equipment
        public Object getEquipmentAsObject() {
            JSONObject jSONObject = new JSONObject();
            try {
                JSONObject jSONObject2 = new JSONObject();
                if (this.type.isEmpty()) {
                    jSONObject2.put(AppMeasurementSdk.ConditionalUserProperty.NAME, this.name);
                } else {
                    jSONObject2.put("type", this.type);
                }
                if (this.showOnlyIfProficient) {
                    jSONObject2.put("checkforproficiency", "true");
                }
                if (this.quantity > 1) {
                    jSONObject2.put("quantity", Integer.toString(this.quantity));
                }
                jSONObject.put("armor", jSONObject2);
                return jSONObject;
            } catch (JSONException e) {
                e.printStackTrace();
                return jSONObject;
            }
        }
    }

    public static class WeaponEquipment extends ArmorEquipment {
        String range = "";

        /* JADX WARN: Code duplicated, block: B:16:0x0045  */
        /* JADX WARN: Code duplicated, block: B:22:0x005b  */
        public static WeaponEquipment parseJSONObjectIntoWeaponEquipment(JSONObject jSONObject) {
            boolean z;
            if (jSONObject == null) {
                return null;
            }
            WeaponEquipment weaponEquipment = new WeaponEquipment();
            weaponEquipment.showOnlyIfProficient = jSONObject.optBoolean("checkforproficiency");
            boolean z2 = true;
            weaponEquipment.quantity = jSONObject.optInt("quantity", 1);
            Object objOpt = jSONObject.opt(AppMeasurementSdk.ConditionalUserProperty.NAME);
            if (objOpt instanceof String) {
                String str = (String) objOpt;
                if (!str.isEmpty()) {
                    weaponEquipment.name = str;
                    return weaponEquipment;
                }
            }
            Object objOpt2 = jSONObject.opt("type");
            if (objOpt2 instanceof String) {
                String str2 = (String) objOpt2;
                if (str2.isEmpty()) {
                    z = false;
                } else {
                    weaponEquipment.type = str2;
                    z = true;
                }
            } else {
                z = false;
            }
            Object objOpt3 = jSONObject.opt("range");
            if (objOpt3 instanceof String) {
                String str3 = (String) objOpt3;
                if (str3.isEmpty()) {
                    z2 = z;
                } else {
                    weaponEquipment.range = str3;
                }
            } else {
                z2 = z;
            }
            if (z2) {
                return weaponEquipment;
            }
            return null;
        }

        @Override
        // io.github.arhor.dnd.companion.domain.CustomClass.ArmorEquipment, io.github.arhor.dnd.companion.domain.CustomClass.Equipment
        public Object getEquipmentAsObject() {
            JSONObject jSONObject = new JSONObject();
            try {
                JSONObject jSONObject2 = new JSONObject();
                if (this.type.isEmpty() && this.range.isEmpty()) {
                    jSONObject2.put(AppMeasurementSdk.ConditionalUserProperty.NAME, this.name);
                } else {
                    if (!this.type.isEmpty()) {
                        jSONObject2.put("type", this.type);
                    }
                    if (!this.range.isEmpty()) {
                        jSONObject2.put("range", this.range);
                    }
                }
                if (this.showOnlyIfProficient) {
                    jSONObject2.put("checkforproficiency", "true");
                }
                if (this.quantity > 1) {
                    jSONObject2.put("quantity", Integer.toString(this.quantity));
                }
                jSONObject.put("weapon", jSONObject2);
                return jSONObject;
            } catch (JSONException e) {
                e.printStackTrace();
                return jSONObject;
            }
        }

        @Override // io.github.arhor.dnd.companion.domain.CustomClass.Equipment
        public String getName() {
            if (!this.name.isEmpty()) {
                return super.getName();
            }
            String str = this.type;
            String strConcat = FtsOptions.TOKENIZER_SIMPLE;
            if (!str.equalsIgnoreCase(FtsOptions.TOKENIZER_SIMPLE)) {
                strConcat = "martial";
                if (!this.type.equalsIgnoreCase("martial")) {
                    strConcat = "";
                }
            }
            if (this.range.equalsIgnoreCase("melee")) {
                if (!strConcat.isEmpty()) {
                    strConcat = strConcat.concat(" ");
                }
                strConcat = strConcat + "melee";
            } else if (this.range.equalsIgnoreCase("ranged")) {
                if (!strConcat.isEmpty()) {
                    strConcat = strConcat.concat(" ");
                }
                strConcat = strConcat + "ranged";
            }
            return !strConcat.isEmpty() ? strConcat + " weapon" : "";
        }

        public int getType() {
            if (this.type.equalsIgnoreCase(FtsOptions.TOKENIZER_SIMPLE)) {
                return 1;
            }
            return this.type.equalsIgnoreCase("martial") ? 2 : 0;
        }

        public int getRange() {
            if (this.range.equalsIgnoreCase("melee")) {
                return 1;
            }
            return this.range.equalsIgnoreCase("ranged") ? 2 : 0;
        }

        public boolean weaponChoice() {
            if (this.name.isEmpty()) {
                return getType() > 0 || getRange() > 0;
            }
            return false;
        }

        @Override
        // io.github.arhor.dnd.companion.domain.CustomClass.ArmorEquipment, io.github.arhor.dnd.companion.domain.CustomClass.Equipment
        public boolean isEmpty() {
            return this.range.isEmpty() && super.isEmpty();
        }
    }

    public static class SelectEquipment extends Equipment {
        public List<Equipment> entries = new ArrayList();
        public boolean selection = false;

        public static SelectEquipment parseJSONArrayIntoSelectEquipment(JSONArray jSONArray, boolean z) {
            if (jSONArray == null) {
                return null;
            }
            SelectEquipment selectEquipment = new SelectEquipment();
            selectEquipment.selection = z;
            for (int i = 0; i < jSONArray.length(); i++) {
                Equipment objectIntoEquipment = Equipment.parseObjectIntoEquipment(jSONArray.opt(i));
                if (objectIntoEquipment != null) {
                    selectEquipment.entries.add(objectIntoEquipment);
                }
            }
            if (selectEquipment.entries.size() > 0) {
                return selectEquipment;
            }
            return null;
        }

        @Override // io.github.arhor.dnd.companion.domain.CustomClass.Equipment
        public Object getEquipmentAsObject() {
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < this.entries.size(); i++) {
                jSONArray.put(this.entries.get(i).getEquipmentAsObject());
            }
            if (!this.selection) {
                return jSONArray;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("selection", jSONArray);
                return jSONObject;
            } catch (JSONException e) {
                e.printStackTrace();
                return jSONObject;
            }
        }

        @Override // io.github.arhor.dnd.companion.domain.CustomClass.Equipment
        public String getName() {
            String str = "";
            if (!this.selection) {
                for (int i = 0; i < this.entries.size(); i++) {
                    if (this.entries.get(i) != null) {
                        String name = this.entries.get(i).getName();
                        if (!name.isEmpty()) {
                            if (!str.isEmpty()) {
                                str = str + ", ";
                            }
                            str = str + name;
                        }
                    }
                }
            }
            return str;
        }

        public int totalWeaponChoices() {
            int i = 0;
            for (int i2 = 0; i2 < this.entries.size(); i2++) {
                if (this.entries.get(i2) instanceof WeaponEquipment) {
                    if (((WeaponEquipment) this.entries.get(i2)).weaponChoice()) {
                        i++;
                    }
                } else if (this.selection && (this.entries.get(i2) instanceof SelectEquipment)) {
                    i += ((SelectEquipment) this.entries.get(i2)).totalWeaponChoices();
                }
            }
            return i;
        }

        @Override // io.github.arhor.dnd.companion.domain.CustomClass.Equipment
        public boolean isEmpty() {
            for (int i = 0; i < this.entries.size(); i++) {
                if (!this.entries.get(i).isEmpty()) {
                    return false;
                }
            }
            return true;
        }
    }

    public static class ClassLevel implements Comparable<ClassLevel> {
        List<CustomFeature> features;
        int level;

        public ClassLevel() {
            this.level = 0;
            this.features = new ArrayList();
        }

        public ClassLevel(int i) {
            this.level = i;
            this.features = new ArrayList();
        }

        public static ClassLevel parseObjectIntoClassLevel(int i, Object obj) {
            ClassLevel classLevel = new ClassLevel(i);
            if (obj instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) obj;
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i2);
                    if (jSONObjectOptJSONObject != null) {
                        classLevel.addFeatureFromJSONObject(jSONObjectOptJSONObject);
                    }
                }
            } else if (obj instanceof JSONObject) {
                classLevel.addFeatureFromJSONObject((JSONObject) obj);
            }
            return classLevel;
        }

        @Override // java.lang.Comparable
        public int compareTo(ClassLevel classLevel) {
            return this.level - classLevel.level;
        }

        public void addFeatureFromJSONObject(JSONObject jSONObject) {
            CustomFeature jSONObjectIntoCustomFeature = CustomFeature.parseJSONObjectIntoCustomFeature(jSONObject);
            if (jSONObjectIntoCustomFeature != null) {
                this.features.add(jSONObjectIntoCustomFeature);
            }
        }

        public boolean isEmpty() {
            return this.features.isEmpty();
        }
    }

    public static class CustomArchetype extends CustomClass {
        public String className = "";
        public String previewText = "";

        @Override
        // io.github.arhor.dnd.companion.domain.CustomClass, java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(CustomClass customClass) {
            return super.compareTo(customClass);
        }

        public boolean importCustomArchetypeAsJSONObject(JSONObject jSONObject) throws JSONException {
            try {
                this.className = jSONObject.optString("class");
                this.previewText = jSONObject.optString("previewtext");
                return super.importCustomClassAsJSONObject(jSONObject);
            } catch (JSONException e) {
                Log.i("JSON", "Class Exception");
                throw e;
            }
        }

        public JSONObject getCustomArchetypeAsJSON() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(AppMeasurementSdk.ConditionalUserProperty.NAME, this.name);
                if (!this.displayName.isEmpty()) {
                    jSONObject.put("displayname", this.displayName);
                }
                jSONObject.put("class", this.className);
                if (!this.previewText.isEmpty()) {
                    jSONObject.put("previewtext", this.previewText);
                }
                jSONObject.put("hitdie", Integer.toString(this.hitDie));
                if (this.spellProgression >= 0 && this.spellProgression < 4) {
                    jSONObject.put("spellprogression", castStrings[this.spellProgression]);
                }
                if (this.spellcastingAbility >= 0 && this.spellcastingAbility < 6) {
                    jSONObject.put("spellcastingability", abilityStrings[this.spellcastingAbility]);
                }
                if (this.levels.size() > 0) {
                    JSONObject jSONObject2 = new JSONObject();
                    JSONArray jSONArray = null;
                    for (int i = 0; i < this.levels.size(); i++) {
                        if (this.levels.get(i).level == -1) {
                            jSONArray = new JSONArray();
                            for (int i2 = 0; i2 < this.levels.get(i).features.size(); i2++) {
                                jSONArray.put(this.levels.get(i).features.get(i2).getCustomFeatureAsJSON());
                            }
                        } else {
                            JSONArray jSONArray2 = new JSONArray();
                            for (int i3 = 0; i3 < this.levels.get(i).features.size(); i3++) {
                                jSONArray2.put(this.levels.get(i).features.get(i3).getCustomFeatureAsJSON());
                            }
                            jSONObject2.put(Integer.toString(this.levels.get(i).level), jSONArray2);
                        }
                    }
                    if (jSONArray != null) {
                        jSONObject2.put("all", jSONArray);
                    }
                    if (jSONObject2.length() > 0) {
                        jSONObject.put("level", jSONObject2);
                    }
                }
                return jSONObject;
            } catch (JSONException e) {
                e.printStackTrace();
                return jSONObject;
            }
        }
    }

    public class CustomResource extends CustomFeature {
        public CustomResource() {
        }
    }
}
