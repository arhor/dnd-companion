package io.github.arhor.dnd.companion.domain;

import android.util.Log;

import org.json.JSONException;
import org.json.JSONObject;

public class CustomAdvancedFeature extends CustomFeature {
    CustomConditionValue advancedValue = new CustomConditionValue();

    public static CustomAdvancedFeature parseObjectIntoCustomAdvancedFeature(String str, Object obj) {
        CustomAdvancedFeature customAdvancedFeature = new CustomAdvancedFeature();
        customAdvancedFeature.name = str;
        CustomConditionValue objectIntoCustomConditionValue = CustomConditionValue.parseObjectIntoCustomConditionValue(obj);
        customAdvancedFeature.advancedValue = objectIntoCustomConditionValue;
        if (objectIntoCustomConditionValue != null) {
            return customAdvancedFeature;
        }
        Log.i("Parse Advanced Feature", "NULL: " + str);
        if (obj == null) {
            return null;
        }
        Log.i("Parse Advanced Feature", obj.toString());
        return null;
    }

    @Override // io.github.arhor.dnd.companion.domain.CustomFeature
    public JSONObject getCustomFeatureAsJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Object customFeatureAsObject = this.advancedValue.getCustomFeatureAsObject();
            if (this.text.isEmpty()) {
                jSONObject.put(this.name, customFeatureAsObject);
                return jSONObject;
            }
            if (this.name.equalsIgnoreCase("modifyresource")) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(NAME, this.text);
                jSONObject2.put("amount", customFeatureAsObject);
                jSONObject.put(this.name, jSONObject2);
                return jSONObject;
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(this.text, customFeatureAsObject);
            jSONObject.put(this.name, jSONObject3);
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    @Override // io.github.arhor.dnd.companion.domain.CustomFeature
    public boolean performFeatureChange(CustomManager customManager) {
        if (this.name.equalsIgnoreCase("sethitpoints")) {
            customManager.getCharacter().maxHealth = this.advancedValue.getIntValue(customManager);
        } else if (this.name.equalsIgnoreCase("modifyhitpoints")) {
            customManager.getCharacter().maxHealth += this.advancedValue.getIntValue(customManager);
        } else if (this.name.equalsIgnoreCase("sethitpointslevelupbonus")) {
            customManager.getCharacter().setOrModifyHitPointLevelUpBonus(true, this.advancedValue.getIntValue(customManager));
        } else {
            int i = 0;
            if (this.name.equalsIgnoreCase("modifyhitpointslevelupbonus")) {
                customManager.getCharacter().setOrModifyHitPointLevelUpBonus(false, this.advancedValue.getIntValue(customManager));
            } else if (this.name.equalsIgnoreCase("setbasespeed")) {
                customManager.getCharacter().baseSpeed = this.advancedValue.getIntValue(customManager);
            } else if (this.name.equalsIgnoreCase("modifybasespeed")) {
                customManager.getCharacter().baseSpeed += this.advancedValue.getIntValue(customManager);
            } else if (this.name.equalsIgnoreCase("setspeedbonus")) {
                customManager.getCharacter().speedMiscMod = this.advancedValue.getIntValue(customManager);
            } else if (this.name.equalsIgnoreCase("modifyspeedbonus")) {
                customManager.getCharacter().speedMiscMod += this.advancedValue.getIntValue(customManager);
            } else if (this.name.equalsIgnoreCase("setarmorclass")) {
                customManager.getCharacter().armorBonus = this.advancedValue.getIntValue(customManager);
            } else if (this.name.equalsIgnoreCase("modifyarmorclass")) {
                customManager.getCharacter().armorBonus += this.advancedValue.getIntValue(customManager);
            } else if (this.name.equalsIgnoreCase("setarmorclassbonus")) {
                customManager.getCharacter().miscArmorBonus = this.advancedValue.getIntValue(customManager);
            } else if (this.name.equalsIgnoreCase("modifyarmorclassbonus")) {
                customManager.getCharacter().miscArmorBonus += this.advancedValue.getIntValue(customManager);
            } else if (this.name.equalsIgnoreCase("setarmorclassmaxdex")) {
                customManager.getCharacter().maxDex = this.advancedValue.getIntValue(customManager);
            } else if (this.name.equalsIgnoreCase("modifyarmorclassmaxdex")) {
                customManager.getCharacter().maxDex += this.advancedValue.getIntValue(customManager);
            } else if (this.name.equalsIgnoreCase("setmediumarmormaxdex")) {
                customManager.getCharacter().customData.setOrModifyMediumArmorMaxDex(true, this.advancedValue.getIntValue(customManager));
            } else if (this.name.equalsIgnoreCase("modifymediumarmormaxdex")) {
                customManager.getCharacter().customData.setOrModifyMediumArmorMaxDex(false, this.advancedValue.getIntValue(customManager));
            } else if (this.name.equalsIgnoreCase("setproficiencybonus")) {
                customManager.getCharacter().proficiencyBonus = this.advancedValue.getIntValue(customManager);
            } else if (this.name.equalsIgnoreCase("modifyproficiencybonus")) {
                customManager.getCharacter().proficiencyBonus += this.advancedValue.getIntValue(customManager);
            } else if (this.name.equalsIgnoreCase("setinitiativebonus")) {
                customManager.getCharacter().initMiscMod = this.advancedValue.getIntValue(customManager);
            } else if (this.name.equalsIgnoreCase("modifyinitiativebonus")) {
                customManager.getCharacter().initMiscMod += this.advancedValue.getIntValue(customManager);
            } else if (this.name.equalsIgnoreCase("setspellattackbonus")) {
                customManager.getCharacter().miscSpellAttackBonus = this.advancedValue.getIntValue(customManager);
            } else if (this.name.equalsIgnoreCase("modifyspellattackbonus")) {
                customManager.getCharacter().miscSpellAttackBonus += this.advancedValue.getIntValue(customManager);
            } else if (this.name.equalsIgnoreCase("setspelldcbonus")) {
                customManager.getCharacter().miscSpellDCBonus = this.advancedValue.getIntValue(customManager);
            } else if (this.name.equalsIgnoreCase("modifyspelldcbonus")) {
                customManager.getCharacter().miscSpellDCBonus += this.advancedValue.getIntValue(customManager);
            } else if (this.name.equalsIgnoreCase("setcasterlevel")) {
                customManager.getCharacter().spellList.setCasterLevel(this.advancedValue.getIntValue(customManager));
            } else if (this.name.equalsIgnoreCase("modifycasterlevel")) {
                customManager.getCharacter().spellList.setCasterLevel(customManager.getCharacter().spellList.getCasterLevel() + this.advancedValue.getIntValue(customManager));
            } else if (this.name.equalsIgnoreCase("setabilityscore")) {
                while (i < abilityStrings.length) {
                    if (this.text.equalsIgnoreCase(abilityStrings[i])) {
                        customManager.getCharacter().abilityScores.setScore(i, this.advancedValue.getIntValue(customManager));
                        return true;
                    }
                    i++;
                }
            } else if (this.name.equalsIgnoreCase("modifyabilityscore")) {
                while (i < abilityStrings.length) {
                    if (this.text.equalsIgnoreCase(abilityStrings[i])) {
                        customManager.getCharacter().abilityScores.setScore(i, customManager.getCharacter().abilityScores.getScore(i) + this.advancedValue.getIntValue(customManager));
                        return true;
                    }
                    i++;
                }
            } else if (this.name.equalsIgnoreCase("setabilityscoremax")) {
                while (i < abilityStrings.length) {
                    if (this.text.equalsIgnoreCase(abilityStrings[i])) {
                        customManager.getCharacter().setOrModifyAbilityScoreMax(true, i, this.advancedValue.getIntValue(customManager));
                        return true;
                    }
                    i++;
                }
            } else if (this.name.equalsIgnoreCase("modifyabilityscoremax")) {
                for (int i2 = 0; i2 < abilityStrings.length; i2++) {
                    if (this.text.equalsIgnoreCase(abilityStrings[i2])) {
                        customManager.getCharacter().setOrModifyAbilityScoreMax(false, i2, this.advancedValue.getIntValue(customManager));
                        return true;
                    }
                }
            } else if (this.name.equalsIgnoreCase("setsavebonus")) {
                while (i < abilityStrings.length) {
                    if (this.text.equalsIgnoreCase(abilityStrings[i])) {
                        customManager.getCharacter().abilityScores.setBonus(i, this.advancedValue.getIntValue(customManager));
                        return true;
                    }
                    i++;
                }
            } else if (this.name.equalsIgnoreCase("modifysavebonus")) {
                while (i < abilityStrings.length) {
                    if (this.text.equalsIgnoreCase(abilityStrings[i])) {
                        customManager.getCharacter().abilityScores.setBonus(i, customManager.getCharacter().abilityScores.getBonus(i) + this.advancedValue.getIntValue(customManager));
                        return true;
                    }
                    i++;
                }
            } else if (this.name.equalsIgnoreCase("setskillbonus")) {
                while (i < skillStrings.length) {
                    if (this.text.equalsIgnoreCase(skillStrings[i])) {
                        customManager.getCharacter().skillInfo.setBonus(i, this.advancedValue.getIntValue(customManager));
                        return true;
                    }
                    i++;
                }
            } else if (this.name.equalsIgnoreCase("modifyskillbonus")) {
                while (i < skillStrings.length) {
                    if (this.text.equalsIgnoreCase(skillStrings[i])) {
                        customManager.getCharacter().skillInfo.setBonus(i, customManager.getCharacter().skillInfo.getBonus(i) + this.advancedValue.getIntValue(customManager));
                        return true;
                    }
                    i++;
                }
            } else if (this.name.equalsIgnoreCase("setcurrency")) {
                while (i < currencyStrings.length) {
                    if (this.text.equalsIgnoreCase(currencyStrings[i])) {
                        customManager.getCharacter().noteList.setResource(i, this.advancedValue.getIntValue(customManager));
                        return true;
                    }
                    i++;
                }
            } else if (this.name.equalsIgnoreCase("modifycurrency")) {
                while (i < currencyStrings.length) {
                    if (this.text.equalsIgnoreCase(currencyStrings[i])) {
                        customManager.getCharacter().noteList.setResource(i, customManager.getCharacter().noteList.getResource(i) + this.advancedValue.getIntValue(customManager));
                        return true;
                    }
                    i++;
                }
            } else if (this.name.equalsIgnoreCase("modifyresource")) {
                customManager.getCharacter().customData.modifyResource(this.text, this.advancedValue.getIntValue(customManager));
            } else if (this.name.contains("bonus")) {
                int i3 = 2;
                String[] strArr = {"set", "modify"};
                String[] strArr2 = {"", "onehanded", "twohanded"};
                String[] strArr3 = {"", "melee", "ranged"};
                String[] strArr4 = {"attackbonus", "damagebonus"};
                int i4 = 0;
                while (i4 < i3) {
                    int i5 = 0;
                    while (i5 < 3) {
                        int i6 = 0;
                        while (i6 < 3) {
                            if (i4 != 0 || i5 != 0) {
                                int i7 = 0;
                                while (i7 < i3) {
                                    if (this.name.equalsIgnoreCase(strArr[i4] + strArr2[i5] + strArr3[i6] + strArr4[i7])) {
                                        customManager.getCharacter().setOrModifyGlobalAttackBonus(i4 == 0, i5, i6, i7 == 0, this.advancedValue.getIntValue(customManager));
                                        return true;
                                    }
                                    i7++;
                                    i3 = 2;
                                }
                            }
                            i6++;
                            i3 = 2;
                        }
                        i5++;
                        i3 = 2;
                    }
                    i4++;
                    i3 = 2;
                }
            }
        }
        return true;
    }
}
