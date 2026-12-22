package io.github.arhor.dnd.companion.domain;

import android.util.Log;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Objects;

public class CustomComplexOptionsFeature extends CustomFeature {
    HashMap<String, CustomFeature> complexOptions = new HashMap<>();

    @Override // io.github.arhor.dnd.companion.domain.CustomFeature
    public JSONObject getCustomFeatureAsJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (!this.text.isEmpty()) {
                jSONObject2.put(NAME, this.text);
            }
            for (String str : this.complexOptions.keySet()) {
                if (this.complexOptions.get(str) instanceof CustomString) {
                    jSONObject2.put(str, ((CustomString) this.complexOptions.get(str)).getCustomFeatureAsObject());
                } else {
                    JSONObject customFeatureAsJSON = this.complexOptions.get(str).getCustomFeatureAsJSON();
                    if (customFeatureAsJSON.has(str)) {
                        jSONObject2.put(str, customFeatureAsJSON.get(str));
                    }
                }
            }
            jSONObject.put(this.name, jSONObject2);
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    /* JADX WARN: Code duplicated, block: B:166:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:186:0x0466  */
    /* JADX WARN: Code duplicated, block: B:192:0x0486  */
    @Override // io.github.arhor.dnd.companion.domain.CustomFeature
    public boolean performFeatureChange(CustomManager customManager) {
        int intValue;
        boolean z;
        int intValue2;
        boolean z2;
        String string;
        int i = -1;
        if (this.name.equalsIgnoreCase("setcustomspellslots")) {
            for (int i2 = 1; i2 < 10; i2++) {
                CustomFeature customFeature = this.complexOptions.get("level" + i2);
                if (customFeature instanceof CustomAdvancedFeature) {
                    int intValue3 = ((CustomAdvancedFeature) customFeature).advancedValue.getIntValue(customManager);
                    int i3 = i2 - 1;
                    int customSlots = customManager.getCharacter().spellList.getCustomSlots(i3);
                    if (intValue3 == 0 && customSlots != -1 && customSlots != 0) {
                        intValue3 = -1;
                    }
                    customManager.getCharacter().spellList.setCustomSlots(i3, intValue3);
                }
            }
        } else {
            String string2 = "";
            if (this.name.equalsIgnoreCase("modifycustomspellslots")) {
                for (int i4 = 1; i4 < 10; i4++) {
                    CustomFeature customFeature2 = this.complexOptions.get("level" + i4);
                    if (customFeature2 instanceof CustomAdvancedFeature) {
                        int intValue4 = ((CustomAdvancedFeature) customFeature2).advancedValue.getIntValue(customManager);
                        int i5 = i4 - 1;
                        int customSlots2 = customManager.getCharacter().spellList.getCustomSlots(i5);
                        if (customSlots2 == -1) {
                            customSlots2 = 0;
                        }
                        int i6 = intValue4 + customSlots2;
                        if (i6 < -1 || (customSlots2 > 0 && i6 <= 0)) {
                            i6 = -1;
                        }
                        customManager.getCharacter().spellList.setCustomSlots(i5, i6);
                        Log.i("Mod Custom", "" + i6);
                    }
                }
            } else if (this.name.equalsIgnoreCase("setrestorecustomspellslotsonshortrest")) {
                for (int i7 = 1; i7 < 10; i7++) {
                    CustomFeature customFeature3 = this.complexOptions.get("level" + i7);
                    if (customFeature3 instanceof CustomAdvancedFeature) {
                        customManager.getCharacter().spellList.setCustomRestoreOnRestAtLevel(i7, ((CustomAdvancedFeature) customFeature3).advancedValue.getIntValue(customManager));
                    }
                }
            } else if (this.name.equalsIgnoreCase("modifyrestorecustomspellslotsonshortrest")) {
                for (int i8 = 1; i8 < 10; i8++) {
                    CustomFeature customFeature4 = this.complexOptions.get("level" + i8);
                    if (customFeature4 instanceof CustomAdvancedFeature) {
                        customManager.getCharacter().spellList.setCustomRestoreOnRestAtLevel(i8, customManager.getCharacter().spellList.getCustomRestoreOnRestAtLevel(i8) + ((CustomAdvancedFeature) customFeature4).advancedValue.getIntValue(customManager));
                    }
                }
            } else if (this.name.equalsIgnoreCase("sharedclassfeature")) {
                String str = this.text;
                HashMap<String, String> map = new HashMap<>();
                CustomFeature customFeature5 = this.complexOptions.get("class");
                if (customFeature5 != null) {
                    map.put("class", customFeature5.text);
                }
                CustomFeature customFeature6 = this.complexOptions.get("selections");
                if (customFeature6 != null) {
                    try {
                        Integer.parseInt(customFeature6.text);
                        map.put("selections", customFeature6.text);
                    } catch (Exception unused) {
                    }
                }
                CustomFeature customFeature7 = this.complexOptions.get("replace");
                if (customFeature7 != null) {
                    try {
                        Integer.parseInt(customFeature7.text);
                        map.put("replace", customFeature7.text);
                    } catch (Exception unused2) {
                    }
                }
                customManager.pushSharedClassFeatureToStack(str, map.isEmpty() ? null : map);
            } else if (this.name.equalsIgnoreCase("sharedclassfeaturemenu")) {
                String str2 = this.text;
                HashMap<String, String> map2 = new HashMap<>();
                CustomFeature customFeature8 = this.complexOptions.get("class");
                if (customFeature8 != null) {
                    map2.put("class", customFeature8.text);
                }
                CustomFeature customFeature9 = this.complexOptions.get("selections");
                if (customFeature9 != null) {
                    try {
                        Integer.parseInt(customFeature9.text);
                        map2.put("selections", customFeature9.text);
                    } catch (Exception unused3) {
                    }
                }
                CustomFeature customFeature10 = this.complexOptions.get("replace");
                if (customFeature10 != null) {
                    try {
                        Integer.parseInt(customFeature10.text);
                        map2.put("replace", customFeature10.text);
                    } catch (Exception unused4) {
                    }
                }
                customManager.pushSharedClassFeatureMenuToStack(str2, map2.isEmpty() ? null : map2);
            } else if (this.name.equalsIgnoreCase("setresource")) {
                if (!this.text.isEmpty()) {
                    if (!customManager.getCharacter().customData.hasResource(this.text)) {
                        customManager.getCharacter().customData.addResource(this.text);
                    }
                    ResourceEntry resourceByName = customManager.getCharacter().customData.getResourceByName(this.text);
                    CustomFeature customFeature11 = this.complexOptions.get("displayname");
                    if (customFeature11 != null) {
                        resourceByName.displayName = customFeature11.text;
                    }
                    CustomFeature customFeature12 = this.complexOptions.get("amount");
                    if (customFeature12 instanceof CustomAdvancedFeature customAdvancedFeature) {
                        resourceByName.max = customAdvancedFeature.advancedValue.getIntValue(customManager);
                        resourceByName.current = customAdvancedFeature.advancedValue.getIntValue(customManager);
                    }
                    CustomFeature customFeature13 = this.complexOptions.get("diesize");
                    if (customFeature13 instanceof CustomAdvancedFeature) {
                        resourceByName.dieSize = ((CustomAdvancedFeature) customFeature13).advancedValue.getIntValue(customManager);
                    }
                    CustomFeature customFeature14 = this.complexOptions.get("reset");
                    if (customFeature14 != null) {
                        if (customFeature14.text.equalsIgnoreCase("never")) {
                            resourceByName.reset = 0;
                        } else if (customFeature14.text.equalsIgnoreCase("shortrest")) {
                            resourceByName.reset = 1;
                        } else if (customFeature14.text.equalsIgnoreCase("longrest")) {
                            resourceByName.reset = 2;
                        }
                    }
                    CustomFeature customFeature15 = this.complexOptions.get("spendable");
                    if (customFeature15 != null) {
                        if (customFeature15.text.equalsIgnoreCase("false")) {
                            resourceByName.typeCode = 1;
                        } else {
                            resourceByName.typeCode = 0;
                        }
                    }
                    CustomFeature customFeature16 = this.complexOptions.get("restoreshortrest");
                    if (customFeature16 instanceof CustomAdvancedFeature) {
                        resourceByName.restoreShort = ((CustomAdvancedFeature) customFeature16).advancedValue.getIntValue(customManager);
                    }
                    CustomFeature customFeature17 = this.complexOptions.get("restorelongrest");
                    if (customFeature17 instanceof CustomAdvancedFeature) {
                        resourceByName.restoreLong = ((CustomAdvancedFeature) customFeature17).advancedValue.getIntValue(customManager);
                    }
                }
            } else if (this.name.equalsIgnoreCase("addspell")) {
                try {
                    i = Integer.parseInt(Objects.requireNonNull(this.complexOptions.get("spelllevel")).text);
                    string2 = Objects.requireNonNull(this.complexOptions.get(NAME)).text;
                } catch (Exception e) {
                    Log.i("AddSpell Exception", e.toString());
                }
                if (i >= 0 && i < 10 && !string2.isEmpty()) {
                    customManager.getCharacter().spellList.addSpell(i, string2);
                }
            } else if (this.name.equalsIgnoreCase("replacestringfromfeaturetext")) {
                if (this.complexOptions.containsKey("find")) {
                    CustomFeature customFeature18 = this.complexOptions.get("find");
                    String string3 = customFeature18 instanceof CustomString ? ((CustomString) customFeature18).getString(customManager) : "";
                    if (this.complexOptions.containsKey("replacementtext")) {
                        CustomFeature customFeature19 = this.complexOptions.get("replacementtext");
                        string2 = customFeature19 instanceof CustomString ? ((CustomString) customFeature19).getString(customManager) : "";
                        if (this.complexOptions.containsKey("replaceall") && Boolean.parseBoolean(this.complexOptions.get("replaceall").text)) {
                            customManager.getCharacter().noteList.replacePartOfNote(0, string3, string2);
                        } else {
                            customManager.getCharacter().noteList.replaceFirstPartOfNote(0, string3, string2);
                        }
                    } else {
                        Log.i("Replace String", "Missing Replacement String");
                        return true;
                    }
                } else {
                    Log.i("Replace String", "Missing Find String");
                    return true;
                }
            } else if (this.name.equalsIgnoreCase("replacelinefromfeaturetext")) {
                if (this.complexOptions.containsKey("linestarts")) {
                    CustomFeature customFeature20 = this.complexOptions.get("linestarts");
                    String string4 = customFeature20 instanceof CustomString ? ((CustomString) customFeature20).getString(customManager) : "";
                    if (this.complexOptions.containsKey("lineends")) {
                        CustomFeature customFeature21 = this.complexOptions.get("lineends");
                        if (customFeature21 instanceof CustomString) {
                            string = ((CustomString) customFeature21).getString(customManager);
                        } else {
                            string = "";
                        }
                    } else {
                        string = "";
                    }
                    if (this.complexOptions.containsKey("replacementtext")) {
                        CustomFeature customFeature22 = this.complexOptions.get("replacementtext");
                        customManager.getCharacter().noteList.replaceLineFromNote(0, string4, string, customFeature22 instanceof CustomString ? ((CustomString) customFeature22).getString(customManager) : "");
                    } else {
                        Log.i("Replace String", "Missing Replacement String");
                        return true;
                    }
                } else {
                    Log.i("Replace Line", "Missing Line Start String");
                    return true;
                }
            } else if (this.name.length() >= 19 && this.name.substring(this.name.length() - 19).equals("unarmedstrikedamage")) {
                if (this.complexOptions.containsKey("dienumber")) {
                    CustomFeature customFeature23 = this.complexOptions.get("dienumber");
                    if (customFeature23 instanceof CustomAdvancedFeature) {
                        intValue = ((CustomAdvancedFeature) customFeature23).advancedValue.getIntValue(customManager);
                        z = true;
                    } else {
                        intValue = 0;
                        z = false;
                    }
                } else {
                    intValue = 0;
                    z = false;
                }
                if (this.complexOptions.containsKey("diesize")) {
                    CustomFeature customFeature24 = this.complexOptions.get("diesize");
                    if (customFeature24 instanceof CustomAdvancedFeature) {
                        intValue2 = ((CustomAdvancedFeature) customFeature24).advancedValue.getIntValue(customManager);
                        z2 = true;
                    } else {
                        intValue2 = 0;
                        z2 = false;
                    }
                } else {
                    intValue2 = 0;
                    z2 = false;
                }
                if (this.name.startsWith("set")) {
                    if (z) {
                        customManager.getCharacter().customData.unarmoredStrikeDieNumber = intValue;
                    }
                    if (z2) {
                        customManager.getCharacter().customData.unarmoredStrikeDieSize = intValue2;
                    }
                }
                if (this.name.startsWith("modify")) {
                    if (z) {
                        customManager.getCharacter().customData.unarmoredStrikeDieNumber += intValue;
                    }
                    if (z2) {
                        customManager.getCharacter().customData.unarmoredStrikeDieSize += intValue2;
                    }
                }
                if (this.name.startsWith("increase")) {
                    if (z && z2) {
                        int i9 = intValue * intValue2;
                        if (customManager.getCharacter().customData.unarmoredStrikeDieNumber * customManager.getCharacter().customData.unarmoredStrikeDieSize < i9 || (customManager.getCharacter().customData.unarmoredStrikeDieNumber * customManager.getCharacter().customData.unarmoredStrikeDieSize == i9 && intValue > customManager.getCharacter().customData.unarmoredStrikeDieNumber)) {
                            customManager.getCharacter().customData.unarmoredStrikeDieNumber = intValue;
                            customManager.getCharacter().customData.unarmoredStrikeDieSize = intValue2;
                        }
                    } else if (z) {
                        if (customManager.getCharacter().customData.unarmoredStrikeDieNumber < intValue) {
                            customManager.getCharacter().customData.unarmoredStrikeDieNumber = intValue;
                        }
                    } else if (z2 && customManager.getCharacter().customData.unarmoredStrikeDieSize < intValue2) {
                        customManager.getCharacter().customData.unarmoredStrikeDieSize = intValue2;
                    }
                }
                customManager.unarmedStrikeDamageHasChanged();
            }
        }
        return true;
    }

    public void addCustomFeature(String str, CustomFeature customFeature) {
        if (customFeature != null) {
            this.complexOptions.put(str, customFeature);
        }
    }
}
