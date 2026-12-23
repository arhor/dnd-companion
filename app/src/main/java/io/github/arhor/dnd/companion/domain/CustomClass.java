package io.github.arhor.dnd.companion.domain;

import android.util.Log;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class CustomClass implements Comparable<CustomClass> {
    public static final String NAME = "name";
    public static String[] abilityStrings = {"strength", "dexterity", "constitution", "intelligence", "wisdom", "charisma"};
    public static String[] skillStrings = {"athletics", "acrobatics", "sleight of hand", "stealth", "arcana", "history", "investigation", "nature", "religion", "animal handling", "insight", "medicine", "perception", "survival", "deception", "intimidation", "performance", "persuasion"};
    public static String[] castStrings = {"full", "half", "third", "custom"};

    public int maxLevel;
    public String name = "";
    public String displayName = "";
    public boolean defaultClass = false;
    public int hitDie = 0;
    public List<String> armor = new ArrayList<>();
    public List<String> weapons = new ArrayList<>();
    public List<String> tools = new ArrayList<>();
    public List<String> languages = new ArrayList<>();
    public List<Equipment> equipment = new ArrayList<>();
    public boolean[] saves = {false, false, false, false, false, false};
    public List<String> classSkills = new ArrayList<>();
    public int skillCount = 0;
    public int spellProgression = -1;
    public boolean spellRoundUp = false;
    public int spellcastingAbility = -1;
    public CustomAndCondition multiclassAbilities = new CustomAndCondition();
    public List<String> multiclassArmor = new ArrayList<>();
    public List<String> multiclassWeapons = new ArrayList<>();
    public List<String> multiclassTools = new ArrayList<>();
    public List<String> multiclassLanguages = new ArrayList<>();
    public boolean[] multiclassSaves = {false, false, false, false, false, false};
    public List<String> multiclassSkills = new ArrayList<>();
    public int multiclassSkillCount = 0;
    public List<ClassLevel> levels = new ArrayList<>();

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

    @Override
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
        this.armor = new ArrayList<>();
        this.weapons = new ArrayList<>();
        this.tools = new ArrayList<>();
        this.languages = new ArrayList<>();
        this.equipment = new ArrayList<>();
        this.multiclassAbilities = new CustomAndCondition();
        this.multiclassArmor = new ArrayList<>();
        this.multiclassWeapons = new ArrayList<>();
        this.multiclassTools = new ArrayList<>();
        this.multiclassLanguages = new ArrayList<>();
        this.levels = new ArrayList<>();
        try {
            if (jSONObject.length() == 1 && jSONObject.has("license")) {
                return true;
            }
            this.name = jSONObject.getString(NAME);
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
                ArrayList<String> arrayList = new ArrayList<>();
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
                ArrayList<String> arrayList2 = new ArrayList<>();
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
                    this.multiclassAbilities = CustomAndCondition.parseObjectIntoCustomAndCondition(objOpt3);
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
                    ArrayList<String> arrayList3 = new ArrayList<>();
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
                    ArrayList<String> arrayList4 = new ArrayList<>();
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
            jSONObject.put(NAME, this.name);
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
                ArrayList<String> arrayList = new ArrayList<>(this.classSkills);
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
                ArrayList<String> arrayList2 = new ArrayList<>(this.multiclassSkills);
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
            Log.w(getClass().getSimpleName(), e);
            return jSONObject;
        }
    }

    public List<List<String>> parseStringLists(JSONObject jSONObject, String[] strArr) {
        ArrayList<List<String>> arrayList = new ArrayList<>();
        for (String str : strArr) {
            ArrayList<String> arrayList2 = new ArrayList<>();
            Object objOpt = jSONObject.opt(str);
            if (objOpt instanceof JSONArray jSONArray) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    Object objOpt2 = jSONArray.opt(i);
                    if (objOpt2 instanceof String) {
                        arrayList2.add(jSONArray.optString(i));
                    } else if (objOpt2 instanceof JSONObject) {
                        arrayList2.add(parseComplexString((JSONObject) objOpt2));
                    }
                }
            } else if (objOpt instanceof String) {
                arrayList2.add((String) objOpt);
            }
            arrayList.add(arrayList2);
        }
        return arrayList;
    }

    public String parseComplexString(JSONObject jSONObject) {
        return "";
    }


}
