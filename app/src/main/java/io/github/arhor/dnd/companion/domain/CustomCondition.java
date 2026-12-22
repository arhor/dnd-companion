package io.github.arhor.dnd.companion.domain;

import android.util.Log;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;


public class CustomCondition extends CustomFeature {
    public static final String NAME = "name";
    public static final String VALUE = "value";
    public String[] abilityStrings = {"strength", "dexterity", "constitution", "intelligence", "wisdom", "charisma"};

    public CustomCondition() {
    }

    public CustomCondition(String str, String str2) {
        this.name = str;
        this.text = str2;
        this.value = 0;
    }

    public static CustomCondition parseJSONObjectIntoCustomCondition(JSONObject jSONObject) {
        String[] strArr = {"equal", "greaterthan", "greaterthanorequal", "lessthan", "lessthanorequal"};
        String[] strArr2 = {"true", "false", "class", "race", "subrace", "background", "saveproficiency", "skillproficiency", "skilldoubleproficiency", "skillhalfproficiency", "skillhalfproficiencyroundup", "armorproficiency", "weaponproficiency", "toolproficiency", "language", "spellslot", "sharedclassfeatureclass", "resource"};
        String[] strArr3 = {"archetype", "classfeature"};
        if (jSONObject == null) {
            return null;
        }
        Object objOpt = jSONObject.opt("and");
        if (objOpt != null) {
            return CustomAndCondition.parseObjectIntoCustomAndCondition(objOpt);
        }
        Object objOpt2 = jSONObject.opt("or");
        if (objOpt2 != null) {
            return new CustomOrCondition(CustomAndCondition.parseObjectIntoCustomAndCondition(objOpt2));
        }
        Object objOpt3 = jSONObject.opt("not");
        if (objOpt3 instanceof JSONObject) {
            CustomCondition jSONObjectIntoCustomCondition = parseJSONObjectIntoCustomCondition((JSONObject) objOpt3);
            if (jSONObjectIntoCustomCondition != null) {
                return new CustomNotCondition(jSONObjectIntoCustomCondition);
            }
            return null;
        }
        if (objOpt3 instanceof JSONArray) {
            CustomAndCondition objectIntoCustomAndCondition = CustomAndCondition.parseObjectIntoCustomAndCondition(objOpt3);
            if (objectIntoCustomAndCondition != null) {
                return new CustomNotCondition(objectIntoCustomAndCondition);
            }
            return null;
        }
        for (int i = 0; i < 5; i++) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(strArr[i]);
            if (jSONObjectOptJSONObject != null) {
                return CustomComparisonCondition.parseJSONObjectIntoCustomComparisonCondition(strArr[i], jSONObjectOptJSONObject);
            }
        }
        for (int i2 = 0; i2 < 18; i2++) {
            Object objOpt4 = jSONObject.opt(strArr2[i2]);
            if (objOpt4 instanceof String) {
                return new CustomCondition(strArr2[i2], (String) objOpt4);
            }
        }
        for (int i3 = 0; i3 < 2; i3++) {
            Object objOpt5 = jSONObject.opt(strArr3[i3]);
            if (objOpt5 instanceof JSONObject jSONObject2) {
                String strOptString = jSONObject2.optString(NAME);
                String strOptString2 = jSONObject2.optString("class");
                if (strOptString.isEmpty()) {
                    return null;
                }
                return new CustomAdvancedCondition(strArr3[i3], strOptString, strOptString2);
            }
            if (objOpt5 instanceof String) {
                return new CustomAdvancedCondition(strArr3[i3], (String) objOpt5, "");
            }
        }
        Log.i("Parse Custom Condition", "NULL: " + jSONObject);
        return null;
    }

    public boolean areConditionsMet(CustomManager customManager) {
        if (this.name.equalsIgnoreCase("true")) {
            return true;
        }
        if (this.name.equalsIgnoreCase("false")) {
            return false;
        }
        if (this.name.equalsIgnoreCase("class")) {
            return customManager.getCharacter().isClass(this.text);
        }
        if (this.name.equalsIgnoreCase("race")) {
            return customManager.getCharacter().isRace(this.text);
        }
        if (this.name.equalsIgnoreCase("subrace")) {
            return customManager.getCharacter().isSubrace(this.text);
        }
        if (this.name.equalsIgnoreCase("background")) {
            return customManager.getCharacter().isBackground(this.text);
        }
        if (this.name.equalsIgnoreCase("saveproficiency")) {
            for (int i = 0; i < this.abilityStrings.length; i++) {
                if (this.text.equalsIgnoreCase(this.abilityStrings[i])) {
                    return customManager.getCharacter().abilityScores.getSave(i);
                }
            }
            return false;
        }
        if (this.name.equalsIgnoreCase("skillproficiency")) {
            int skillCodeFromName = CharacterSkills.getSkillCodeFromName(this.text);
            if (skillCodeFromName >= 0) {
                return customManager.getCharacter().skillInfo.getSkill(skillCodeFromName);
            }
            return false;
        }
        if (this.name.equalsIgnoreCase("skilldoubleproficiency")) {
            int skillCodeFromName2 = CharacterSkills.getSkillCodeFromName(this.text);
            if (skillCodeFromName2 >= 0) {
                return customManager.getCharacter().skillInfo.getDouble(skillCodeFromName2);
            }
            return false;
        }
        if (this.name.equalsIgnoreCase("skillhalfproficiency")) {
            int skillCodeFromName3 = CharacterSkills.getSkillCodeFromName(this.text);
            if (skillCodeFromName3 >= 0) {
                return customManager.getCharacter().skillInfo.getHalf(skillCodeFromName3);
            }
            return false;
        }
        if (this.name.equalsIgnoreCase("skillhalfproficiencyroundup")) {
            int skillCodeFromName4 = CharacterSkills.getSkillCodeFromName(this.text);
            if (skillCodeFromName4 >= 0) {
                return customManager.getCharacter().skillInfo.getRoundUp(skillCodeFromName4);
            }
            return false;
        }
        if (this.name.equalsIgnoreCase("armorproficiency")) {
            return customManager.getCharacter().hasArmorProficiency(this.text);
        }
        if (this.name.equalsIgnoreCase("weaponproficiency")) {
            return customManager.getCharacter().hasWeaponProficiency(this.text, customManager);
        }
        if (this.name.equalsIgnoreCase("toolproficiency")) {
            return customManager.getCharacter().noteList.getNote(3).toLowerCase().contains(this.text.toLowerCase());
        }
        if (this.name.equalsIgnoreCase("language")) {
            return customManager.getCharacter().noteList.getNote(4).toLowerCase().contains(this.text.toLowerCase());
        }
        if (!this.name.equalsIgnoreCase("spellslot")) {
            if (this.name.equalsIgnoreCase("archetype")) {
                return customManager.getCharacter().isArchetype(this.text);
            }
            if (this.name.equalsIgnoreCase("classfeature")) {
                return customManager.getCharacter().hasClassFeature(this.text);
            }
            if (this.name.equalsIgnoreCase("sharedclassfeatureclass")) {
                String sharedVariable = customManager.getSharedVariable("class");
                if (sharedVariable.isEmpty()) {
                    return false;
                }
                return sharedVariable.equalsIgnoreCase(this.text);
            }
            if (this.name.equalsIgnoreCase("resource")) {
                return customManager.getCharacter().customData.hasResource(this.text);
            }
            return true;
        }
        try {
            return customManager.getCharacter().spellList.getSlotsUsed(Integer.parseInt(this.text)) > 0;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // io.github.arhor.dnd.companion.domain.CustomFeature
    public JSONObject getCustomFeatureAsJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(this.name, this.text);
            return jSONObject;
        } catch (JSONException e) {
            Log.w(getClass().getSimpleName(), e);
            return jSONObject;
        }
    }

    public Object getCustomFeatureAsObject() {
        if (this.name.equalsIgnoreCase("true") || this.name.equalsIgnoreCase("false")) {
            return this.name;
        }
        return getCustomFeatureAsJSON();
    }


}
