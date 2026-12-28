package io.github.arhor.dnd.companion.domain;

import android.util.Log;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class CustomConditionValue extends CustomCondition {
    public CustomConditionValue() {
    }

    public CustomConditionValue(String str, String str2) {
        super(str, str2);
    }

    public CustomConditionValue(String str) {
        if (str == null) {
            return;
        }
        this.name = str;
        try {
            this.value = Integer.parseInt(str);
            this.name = VALUE;
        } catch (NumberFormatException e) {
            // Not a literal number: the string is a condition value reference such as
            // "strength" or "proficiencybonus". getIntValue() resolves those by name,
            // so a non-numeric string must not be treated as a parse failure.
            Log.d(getClass().getSimpleName(), "Condition value reference: " + str);
        }
    }

    public static CustomConditionValue parseObjectIntoCustomConditionValue(Object obj) {
        int i = 0;
        String[] strArr = {"add", "subtract", "multiply", "divide", "power", "modulo"};
        if (obj instanceof Integer) {
            return new CustomConditionValue(Integer.toString((Integer) obj));
        }
        if (obj instanceof String) {
            return new CustomConditionValue((String) obj);
        }
        if (obj instanceof JSONObject jSONObject) {
            for (int i2 = 0; i2 < 6; i2++) {
                Object objOpt = jSONObject.opt(strArr[i2]);
                if (objOpt instanceof JSONObject jSONObject2) {
                    Object objOpt2 = jSONObject2.opt("first");
                    if (objOpt2 != null) {
                        CustomConditionValueOperation customConditionValueOperation = new CustomConditionValueOperation();
                        customConditionValueOperation.name = strArr[i2];
                        customConditionValueOperation.addConditionValue(parseObjectIntoCustomConditionValue(objOpt2));
                        Object objOpt3 = jSONObject2.opt("second");
                        if (objOpt3 != null) {
                            customConditionValueOperation.name = strArr[i2];
                            customConditionValueOperation.addConditionValue(parseObjectIntoCustomConditionValue(objOpt3));
                        }
                        return customConditionValueOperation;
                    }
                } else if (objOpt instanceof JSONArray jSONArray) {
                    CustomConditionValueOperation customConditionValueOperation2 = new CustomConditionValueOperation();
                    customConditionValueOperation2.name = strArr[i2];
                    while (i < jSONArray.length()) {
                        Object objOpt4 = jSONArray.opt(i);
                        if (objOpt4 != null) {
                            customConditionValueOperation2.addConditionValue(
                                parseObjectIntoCustomConditionValue(objOpt4)
                            );
                        }
                        i++;
                    }
                    if (!customConditionValueOperation2.values.isEmpty()) {
                        return customConditionValueOperation2;
                    }
                    return null;
                }
            }
            String strOptString = jSONObject.optString("classlevel");
            if (!strOptString.isEmpty()) {
                return new CustomConditionValue("classlevel", strOptString);
            }
            Object objOpt5 = jSONObject.opt("customspellslots");
            if (objOpt5 instanceof Integer) {
                CustomConditionValue customConditionValue = new CustomConditionValue();
                customConditionValue.name = "customspellslots";
                customConditionValue.value = (Integer) objOpt5;
                return customConditionValue;
            }
            if (objOpt5 instanceof String) {
                CustomConditionValue customConditionValue2 = new CustomConditionValue();
                customConditionValue2.name = "customspellslots";
                try {
                    i = Integer.parseInt((String) objOpt5);
                } catch (Exception e) {
                    Log.w("CustomConditionValue", e);
                }
                customConditionValue2.value = i;
                return customConditionValue2;
            }
        }
        Log.i("Parse Condition Value", "NULL");
        if (obj != null) {
            Log.i("Parse Condition Value", obj.toString());
        }
        return null;
    }

    @Override
    public JSONObject getCustomFeatureAsJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.name.equals(VALUE)) {
                jSONObject.put(this.name, Integer.toString(this.value));
                return jSONObject;
            }
            jSONObject.put(this.name, this.text);
            return jSONObject;
        } catch (JSONException e) {
            Log.w(getClass().getSimpleName(), e);
            return jSONObject;
        }
    }

    @Override
    public Object getCustomFeatureAsObject() {
        if (this.name.equalsIgnoreCase(VALUE)) {
            return Integer.toString(this.value);
        }
        if (this.name.equalsIgnoreCase("classlevel")) {
            return getCustomFeatureAsJSON();
        }
        return this.name;
    }

    public int getIntValue(CustomManager customManager) {
        int i = 0;
        String[] strArr = {"strength", "dexterity", "constitution", "intelligence", "wisdom", "charisma"};
        if (this.name.equalsIgnoreCase(VALUE)) {
            return this.value;
        }
        for (int i2 = 0; i2 < 6; i2++) {
            if (this.name.equalsIgnoreCase(strArr[i2]) || this.name.equalsIgnoreCase(strArr[i2] + "score")) {
                return customManager.getCharacter().abilityScores.getScore(i2);
            }
            if (this.name.equalsIgnoreCase(strArr[i2] + "modifier")) {
                return customManager.getCharacter().abilityScores.getMod(i2);
            }
        }
        if (this.name.equalsIgnoreCase("hitpoints")) {
            return customManager.getCharacter().maxHealth;
        }
        if (this.name.equalsIgnoreCase("largesthitdie")) {
            int[] allSizes = customManager.getCharacter().hitDiceList.getAllSizes();
            int i3 = 0;
            while (i < allSizes.length) {
                int i4 = allSizes[i];
                if (i4 > i3) {
                    i3 = i4;
                }
                i++;
            }
            return i3;
        }
        if (this.name.equalsIgnoreCase("hitdienumber")) {
            int[] allSizes2 = customManager.getCharacter().hitDiceList.getAllSizes();
            int i5 = 0;
            while (i < allSizes2.length) {
                i5 += allSizes2[i];
                i++;
            }
            return i5;
        }
        if (this.name.equalsIgnoreCase("proficiencybonus")) {
            return customManager.getCharacter().proficiencyBonus;
        }
        if (this.name.equalsIgnoreCase("level")) {
            return customManager.getCharacter().customData.getTotalLevel();
        }
        if (this.name.equalsIgnoreCase("casterlevel")) {
            return customManager.getCharacter().spellList.getCasterLevel();
        }
        if (this.name.equalsIgnoreCase("highestspellslot")) {
            return customManager.getCharacter().getHighestSpellSlot();
        }
        if (this.name.equalsIgnoreCase("classlevel")) {
            return customManager.getCharacter().getClassLevel(this.text);
        }
        if (this.name.equalsIgnoreCase("customspellslots")) {
            return customManager.getCharacter().getCustomSpellSlotsAtLevel(this.value);
        }
        return 0;
    }
}
