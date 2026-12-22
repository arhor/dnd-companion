package io.github.arhor.dnd.companion.domain;

import android.util.Log;

import org.json.JSONException;
import org.json.JSONObject;

public class CustomAdvancedBooleanFeature extends CustomFeature {
    CustomCondition booleanValue = new CustomCondition();

    public static CustomAdvancedBooleanFeature parseObjectIntoCustomAdvancedBooleanFeature(String str, Object obj) {
        CustomAdvancedBooleanFeature customAdvancedBooleanFeature = new CustomAdvancedBooleanFeature();
        customAdvancedBooleanFeature.name = str;
        if (obj instanceof Boolean) {
            customAdvancedBooleanFeature.booleanValue = new CustomCondition(Boolean.toString(((Boolean) obj).booleanValue()), "");
            return customAdvancedBooleanFeature;
        }
        if (obj instanceof String) {
            String lowerCase = ((String) obj).toLowerCase();
            if (lowerCase.equalsIgnoreCase("true") || lowerCase.equalsIgnoreCase("false")) {
                customAdvancedBooleanFeature.booleanValue = new CustomCondition(lowerCase, "");
                return customAdvancedBooleanFeature;
            }
        } else if (obj instanceof JSONObject) {
            CustomCondition jSONObjectIntoCustomCondition = CustomCondition.parseJSONObjectIntoCustomCondition((JSONObject) obj);
            customAdvancedBooleanFeature.booleanValue = jSONObjectIntoCustomCondition;
            if (jSONObjectIntoCustomCondition != null) {
                return customAdvancedBooleanFeature;
            }
        }
        Log.i("Parse Adv Bool Feature", "NULL: " + str);
        return null;
    }

    @Override // io.github.arhor.dnd.companion.domain.CustomFeature
    public JSONObject getCustomFeatureAsJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Object customFeatureAsObject = this.booleanValue.getCustomFeatureAsObject();
            if (this.text.isEmpty()) {
                jSONObject.put(this.name, customFeatureAsObject);
                return jSONObject;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(this.text, customFeatureAsObject);
            jSONObject.put(this.name, jSONObject2);
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    @Override // io.github.arhor.dnd.companion.domain.CustomFeature
    public boolean performFeatureChange(CustomManager customManager) {
        if (this.name.equalsIgnoreCase("setinitiativeproficiency")) {
            customManager.getCharacter().skillInfo.setSkill(18, this.booleanValue.areConditionsMet(customManager));
        } else if (this.name.equalsIgnoreCase("setinitiativedoubleproficiency")) {
            customManager.getCharacter().skillInfo.setDouble(18, this.booleanValue.areConditionsMet(customManager));
        } else if (this.name.equalsIgnoreCase("setinitiativehalfproficiency")) {
            customManager.getCharacter().skillInfo.setHalf(18, this.booleanValue.areConditionsMet(customManager));
        } else if (this.name.equalsIgnoreCase("setinitiativehalfproficiencyroundup")) {
            customManager.getCharacter().skillInfo.setRoundUp(18, this.booleanValue.areConditionsMet(customManager));
        } else {
            int i = 0;
            if (this.name.equalsIgnoreCase("setskillproficiency")) {
                while (i < skillStrings.length) {
                    if (this.text.equalsIgnoreCase(skillStrings[i])) {
                        customManager.getCharacter().skillInfo.setSkill(i, this.booleanValue.areConditionsMet(customManager));
                        return true;
                    }
                    i++;
                }
            } else if (this.name.equalsIgnoreCase("setskilldoubleproficiency")) {
                while (i < skillStrings.length) {
                    if (this.text.equalsIgnoreCase(skillStrings[i])) {
                        customManager.getCharacter().skillInfo.setDouble(i, this.booleanValue.areConditionsMet(customManager));
                        return true;
                    }
                    i++;
                }
            } else if (this.name.equalsIgnoreCase("setskillhalfproficiency")) {
                while (i < skillStrings.length) {
                    if (this.text.equalsIgnoreCase(skillStrings[i])) {
                        customManager.getCharacter().skillInfo.setHalf(i, this.booleanValue.areConditionsMet(customManager));
                        return true;
                    }
                    i++;
                }
            } else if (this.name.equalsIgnoreCase("setskillhalfproficiencyroundup")) {
                while (i < skillStrings.length) {
                    if (this.text.equalsIgnoreCase(skillStrings[i])) {
                        customManager.getCharacter().skillInfo.setRoundUp(i, this.booleanValue.areConditionsMet(customManager));
                        return true;
                    }
                    i++;
                }
            } else if (this.name.equalsIgnoreCase("sethalfproficiencyabilitycheck")) {
                for (int i2 = 0; i2 < abilityStrings.length; i2++) {
                    if (this.text.equalsIgnoreCase(abilityStrings[i2])) {
                        customManager.getCharacter().skillInfo.setHalfProficiencyForAllSkillsWithAbility(i2, false);
                        return true;
                    }
                }
            } else if (this.name.equalsIgnoreCase("sethalfproficiencyabilitycheckroundup")) {
                while (i < abilityStrings.length) {
                    if (this.text.equalsIgnoreCase(abilityStrings[i])) {
                        customManager.getCharacter().skillInfo.setHalfProficiencyForAllSkillsWithAbility(i, true);
                        return true;
                    }
                    i++;
                }
            } else if (this.name.equalsIgnoreCase("setsaveproficiency")) {
                while (i < abilityStrings.length) {
                    if (this.text.equalsIgnoreCase(abilityStrings[i])) {
                        customManager.getCharacter().abilityScores.setSave(i, this.booleanValue.areConditionsMet(customManager));
                        return true;
                    }
                    i++;
                }
            }
        }
        return true;
    }
}
