package io.github.arhor.dnd.companion.domain;

import android.util.Log;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class CustomFeature {
    public static final String NAME = "name";
    public static final String VALUE = "value";

    public static String[] abilityStrings = {"strength", "dexterity", "constitution", "intelligence", "wisdom", "charisma"};
    public static String[] skillStrings = {"athletics", "acrobatics", "sleight of hand", "stealth", "arcana", "history", "investigation", "nature", "religion", "animal handling", "insight", "medicine", "perception", "survival", "deception", "intimidation", "performance", "persuasion"};
    public static String[] currencyStrings = {"cp", "sp", "ep", "gp", "pp"};

    public String name;
    public String text;
    public int value;

    public CustomFeature() {
        this.name = "";
        this.text = "";
        this.value = 0;
    }

    public CustomFeature(final String name, final String text) {
        this.name = name;
        this.text = text;
        this.value = 0;
    }

    public static CustomFeature parseJSONObjectIntoCustomFeature(JSONObject jSONObject) {
        CustomString objectIntoCustomString;
        Object objOpt;
        CustomString objectIntoCustomString2;
        CustomDoubleCompoundFeature objectsIntoCustomDoubleCompoundFeature;
        CustomCompoundFeature objectIntoCustomCompoundFeature;
        CustomAdvancedFeature objectIntoCustomAdvancedFeature;
        CustomAdvancedFeature objectIntoCustomAdvancedFeature2;
        CustomAdvancedFeature objectIntoCustomAdvancedFeature3;
        CustomAdvancedBooleanFeature objectIntoCustomAdvancedBooleanFeature;
        CustomAdvancedBooleanFeature objectIntoCustomAdvancedBooleanFeature2;
        CustomAdvancedBooleanFeature objectIntoCustomAdvancedBooleanFeature3;
        String[] strArr = {"setextraabilitymodifiertoarmorclass", "setabilitymodifiertoallsaves", "setextraabilitymodifiertoinitiative", "setspellcastingability", "setspellprogression", "useunarmedstrikedamageforclassweapons", "meleeclassweaponscanusedexterity", "showresource", "archetypemenu", "abilityscoreimprovement", "selectfeat", "addclassfeatureflag", "removeclassfeatureflag"};
        String[] strArr2 = {"setinitiativeproficiency", "setinitiativedoubleproficiency", "setinitiativehalfproficiency", "setinitiativehalfproficiencyroundup"};
        String[] strArr3 = {"sethitpoints", "modifyhitpoints", "sethitpointslevelupbonus", "modifyhitpointslevelupbonus", "setbasespeed", "modifybasespeed", "setspeedbonus", "modifyspeedbonus", "setarmorclassbonus", "modifyarmorclassbonus", "setarmorclassmaxdex", "modifyarmorclassmaxdex", "setproficiencybonus", "modifyproficiencybonus", "setinitiativebonus", "modifyinitiativebonus", "setspellattackbonus", "modifyspellattackbonus", "setspelldcbonus", "modifyspelldcbonus", "setcasterlevel", "modifycasterlevel", "setarmorclass", "modifyarmorclass", "setmediumarmormaxdex", "modifymediumarmormaxdex"};
        String[] strArr4 = {"featuretext", "featuretextwithbullet", "armorproficiencytext", "weaponproficiencytext", "toolproficiencytext", "languagesknowntext"};
        String[] strArr5 = {"setskillproficiency", "setskilldoubleproficiency", "setskillhalfproficiency", "setskillhalfproficiencyroundup"};
        String[] strArr6 = {"sethalfproficiencyabilitycheck", "sethalfproficiencyabilitycheckroundup"};
        String[] strArr7 = {"setabilityscore", "modifyabilityscore", "setabilityscoremax", "modifyabilityscoremax", "setsavebonus", "modifysavebonus"};
        String[] strArr8 = {"setskillbonus", "modifyskillbonus"};
        String[] strArr9 = {"setcurrency", "modifycurrency"};
        String[] strArr10 = {"addweaponproficiencies", "addarmorproficiencies", "addtoolproficiencies", "addlanguagesknown"};
        int i = 0;
        for (int i2 = 13; i < i2; i2 = 13) {
            Object objOpt2 = jSONObject.opt(strArr[i]);
            if (objOpt2 instanceof String) {
                return new CustomFeature(strArr[i], (String) objOpt2);
            }
            i++;
        }
        for (int i3 = 0; i3 < 4; i3++) {
            Object objOpt3 = jSONObject.opt(strArr2[i3]);
            if (objOpt3 != null) {
                return CustomAdvancedBooleanFeature.parseObjectIntoCustomAdvancedBooleanFeature(strArr2[i3], objOpt3);
            }
        }
        for (int i4 = 0; i4 < 26; i4++) {
            Object objOpt4 = jSONObject.opt(strArr3[i4]);
            if (objOpt4 != null) {
                return CustomAdvancedFeature.parseObjectIntoCustomAdvancedFeature(strArr3[i4], objOpt4);
            }
        }
        for (int i5 = 0; i5 < 6; i5++) {
            Object objOpt5 = jSONObject.opt(strArr4[i5]);
            if (objOpt5 != null) {
                return CustomCompoundFeature.parseObjectIntoCustomCompoundFeature(strArr4[i5], objOpt5);
            }
        }
        for (int i6 = 0; i6 < 4; i6++) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(strArr5[i6]);
            if (jSONObjectOptJSONObject != null) {
                for (String str : skillStrings) {
                    Object objOpt6 = jSONObjectOptJSONObject.opt(str);
                    if (objOpt6 != null && (objectIntoCustomAdvancedBooleanFeature3 = CustomAdvancedBooleanFeature.parseObjectIntoCustomAdvancedBooleanFeature(strArr5[i6], objOpt6)) != null) {
                        objectIntoCustomAdvancedBooleanFeature3.text = str;
                        return objectIntoCustomAdvancedBooleanFeature3;
                    }
                }
            }
        }
        for (int i7 = 0; i7 < 2; i7++) {
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(strArr6[i7]);
            if (jSONObjectOptJSONObject2 != null) {
                for (String str2 : abilityStrings) {
                    Object objOpt7 = jSONObjectOptJSONObject2.opt(str2);
                    if (objOpt7 != null && (objectIntoCustomAdvancedBooleanFeature2 = CustomAdvancedBooleanFeature.parseObjectIntoCustomAdvancedBooleanFeature(strArr6[i7], objOpt7)) != null) {
                        objectIntoCustomAdvancedBooleanFeature2.text = str2;
                        return objectIntoCustomAdvancedBooleanFeature2;
                    }
                }
            }
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("setsaveproficiency");
        if (jSONObjectOptJSONObject3 != null) {
            for (String str3 : abilityStrings) {
                Object objOpt8 = jSONObjectOptJSONObject3.opt(str3);
                if (objOpt8 != null && (objectIntoCustomAdvancedBooleanFeature = CustomAdvancedBooleanFeature.parseObjectIntoCustomAdvancedBooleanFeature("setsaveproficiency", objOpt8)) != null) {
                    objectIntoCustomAdvancedBooleanFeature.text = str3;
                    return objectIntoCustomAdvancedBooleanFeature;
                }
            }
        }
        for (int i8 = 0; i8 < 6; i8++) {
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject(strArr7[i8]);
            if (jSONObjectOptJSONObject4 != null) {
                for (String str4 : abilityStrings) {
                    Object objOpt9 = jSONObjectOptJSONObject4.opt(str4);
                    if (objOpt9 != null && (objectIntoCustomAdvancedFeature3 = CustomAdvancedFeature.parseObjectIntoCustomAdvancedFeature(strArr7[i8], objOpt9)) != null) {
                        objectIntoCustomAdvancedFeature3.text = str4;
                        return objectIntoCustomAdvancedFeature3;
                    }
                }
            }
        }
        int i9 = 0;
        while (true) {
            int i10 = 2;
            if (i9 < 2) {
                JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject(strArr8[i9]);
                if (jSONObjectOptJSONObject5 != null) {
                    for (String str5 : skillStrings) {
                        Object objOpt10 = jSONObjectOptJSONObject5.opt(str5);
                        if (objOpt10 != null && (objectIntoCustomAdvancedFeature2 = CustomAdvancedFeature.parseObjectIntoCustomAdvancedFeature(strArr8[i9], objOpt10)) != null) {
                            objectIntoCustomAdvancedFeature2.text = str5;
                            return objectIntoCustomAdvancedFeature2;
                        }
                    }
                }
                i9++;
            } else {
                int i11 = 0;
                while (i11 < i10) {
                    JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject(strArr9[i11]);
                    if (jSONObjectOptJSONObject6 != null) {
                        for (String str6 : currencyStrings) {
                            Object objOpt11 = jSONObjectOptJSONObject6.opt(str6);
                            if (objOpt11 != null && (objectIntoCustomAdvancedFeature = CustomAdvancedFeature.parseObjectIntoCustomAdvancedFeature(strArr9[i11], objOpt11)) != null) {
                                objectIntoCustomAdvancedFeature.text = str6;
                                return objectIntoCustomAdvancedFeature;
                            }
                        }
                    }
                    i11++;
                    i10 = 2;
                }
                String[] strArr11 = new String[i10];
                strArr11[0] = "set";
                strArr11[1] = "modify";
                String[] strArr12 = new String[3];
                strArr12[0] = "";
                strArr12[1] = "onehanded";
                strArr12[i10] = "twohanded";
                String[] strArr13 = new String[3];
                strArr13[0] = "";
                strArr13[1] = "melee";
                strArr13[i10] = "ranged";
                String[] strArr14 = new String[i10];
                strArr14[0] = "attackbonus";
                strArr14[1] = "damagebonus";
                int i12 = 0;
                while (i12 < i10) {
                    String str7 = strArr11[i12];
                    int i13 = 0;
                    while (true) {
                        if (i13 < 3) {
                            String str8 = strArr12[i13];
                            int i14 = 0;
                            for (int i15 = 3; i14 < i15; i15 = 3) {
                                String str9 = strArr13[i14];
                                if (!str8.equals(str9)) {
                                    int i16 = 0;
                                    while (i16 < i10) {
                                        String str10 = strArr14[i16];
                                        Object objOpt12 = jSONObject.opt(str7 + str8 + str9 + str10);
                                        if (objOpt12 != null) {
                                            return CustomAdvancedFeature.parseObjectIntoCustomAdvancedFeature(str7 + str8 + str9 + str10, objOpt12);
                                        }
                                        i16++;
                                        i10 = 2;
                                    }
                                }
                                i14++;
                                i10 = 2;
                            }
                            i13++;
                            i10 = 2;
                        } else {
                            break;
                        }
                    }
                    i12++;
                    i10 = 2;
                }
                JSONObject jSONObjectOptJSONObject7 = jSONObject.optJSONObject("ifthenelse");
                if (jSONObjectOptJSONObject7 != null) {
                    return CustomIfThenElse.parseJSONObjectIntoCustomIfThenElse(jSONObjectOptJSONObject7);
                }
                JSONObject jSONObjectOptJSONObject8 = jSONObject.optJSONObject("menu");
                if (jSONObjectOptJSONObject8 != null) {
                    return CustomMenu.parseJSONObjectIntoCustomMenu(jSONObjectOptJSONObject8);
                }
                JSONObject jSONObjectOptJSONObject9 = jSONObject.optJSONObject("setresource");
                if (jSONObjectOptJSONObject9 != null) {
                    CustomComplexOptionsFeature customComplexOptionsFeature = new CustomComplexOptionsFeature();
                    Object objOpt13 = jSONObjectOptJSONObject9.opt("amount");
                    if (objOpt13 != null) {
                        customComplexOptionsFeature.addCustomFeature("amount", CustomAdvancedFeature.parseObjectIntoCustomAdvancedFeature("amount", objOpt13));
                    }
                    Object objOpt14 = jSONObjectOptJSONObject9.opt("diesize");
                    if (objOpt14 != null) {
                        customComplexOptionsFeature.addCustomFeature("diesize", CustomAdvancedFeature.parseObjectIntoCustomAdvancedFeature("diesize", objOpt14));
                    }
                    Object objOpt15 = jSONObjectOptJSONObject9.opt("reset");
                    if (objOpt15 instanceof String) {
                        customComplexOptionsFeature.addCustomFeature("reset", new CustomFeature("reset", (String) objOpt15));
                    }
                    Object objOpt16 = jSONObjectOptJSONObject9.opt("restoreshortrest");
                    if (objOpt16 != null) {
                        customComplexOptionsFeature.addCustomFeature("restoreshortrest", CustomAdvancedFeature.parseObjectIntoCustomAdvancedFeature("restoreshortrest", objOpt16));
                    }
                    Object objOpt17 = jSONObjectOptJSONObject9.opt("restorelongrest");
                    if (objOpt17 != null) {
                        customComplexOptionsFeature.addCustomFeature("restorelongrest", CustomAdvancedFeature.parseObjectIntoCustomAdvancedFeature("restorelongrest", objOpt17));
                    }
                    Object objOpt18 = jSONObjectOptJSONObject9.opt("spendable");
                    if (objOpt18 instanceof String) {
                        customComplexOptionsFeature.addCustomFeature("spendable", new CustomFeature("spendable", (String) objOpt18));
                    } else if (objOpt18 instanceof Boolean) {
                        customComplexOptionsFeature.addCustomFeature("spendable", new CustomFeature("spendable", Boolean.toString(((Boolean) objOpt18).booleanValue())));
                    }
                    Object objOpt19 = jSONObjectOptJSONObject9.opt("displayname");
                    if (objOpt19 instanceof String) {
                        customComplexOptionsFeature.addCustomFeature("displayname", new CustomFeature("displayname", (String) objOpt19));
                    }
                    String strOptString = jSONObjectOptJSONObject9.optString(NAME);
                    if (customComplexOptionsFeature.complexOptions.size() <= 0 || strOptString.isEmpty()) {
                        return null;
                    }
                    customComplexOptionsFeature.text = strOptString;
                    customComplexOptionsFeature.name = "setresource";
                    return customComplexOptionsFeature;
                }
                JSONObject jSONObjectOptJSONObject10 = jSONObject.optJSONObject("modifyresource");
                if (jSONObjectOptJSONObject10 != null) {
                    CustomAdvancedFeature objectIntoCustomAdvancedFeature4 = CustomAdvancedFeature.parseObjectIntoCustomAdvancedFeature("modifyresource", jSONObjectOptJSONObject10.opt("amount"));
                    String strOptString2 = jSONObjectOptJSONObject10.optString(NAME);
                    if (objectIntoCustomAdvancedFeature4 == null || strOptString2.isEmpty()) {
                        return null;
                    }
                    objectIntoCustomAdvancedFeature4.text = strOptString2;
                    return objectIntoCustomAdvancedFeature4;
                }
                jSONObject.opt("addweapon");
                jSONObject.opt("modifyweapon");
                int i17 = 0;
                while (true) {
                    if (i17 < 2) {
                        String str11 = strArr11[i17];
                        JSONObject jSONObjectOptJSONObject11 = jSONObject.optJSONObject(str11 + "customspellslots");
                        if (jSONObjectOptJSONObject11 != null) {
                            CustomComplexOptionsFeature customComplexOptionsFeature2 = new CustomComplexOptionsFeature();
                            customComplexOptionsFeature2.name = str11 + "customspellslots";
                            for (int i18 = 0; i18 < 10; i18++) {
                                Object objOpt20 = jSONObjectOptJSONObject11.opt("level" + i18);
                                if (objOpt20 != null) {
                                    customComplexOptionsFeature2.addCustomFeature("level" + i18, CustomAdvancedFeature.parseObjectIntoCustomAdvancedFeature("level" + i18, objOpt20));
                                }
                            }
                            if (customComplexOptionsFeature2.complexOptions.size() > 0) {
                                return customComplexOptionsFeature2;
                            }
                            return null;
                        }
                        i17++;
                    } else {
                        int i19 = 0;
                        for (int i20 = 2; i19 < i20; i20 = 2) {
                            String str12 = strArr11[i19];
                            JSONObject jSONObjectOptJSONObject12 = jSONObject.optJSONObject(str12 + "restorecustomspellslotsonshortrest");
                            if (jSONObjectOptJSONObject12 != null) {
                                CustomComplexOptionsFeature customComplexOptionsFeature3 = new CustomComplexOptionsFeature();
                                customComplexOptionsFeature3.name = str12 + "restorecustomspellslotsonshortrest";
                                for (int i21 = 0; i21 < 10; i21++) {
                                    Object objOpt21 = jSONObjectOptJSONObject12.opt("level" + i21);
                                    if (objOpt21 != null) {
                                        customComplexOptionsFeature3.addCustomFeature("level" + i21, CustomAdvancedFeature.parseObjectIntoCustomAdvancedFeature("level" + i21, objOpt21));
                                    }
                                }
                                if (customComplexOptionsFeature3.complexOptions.size() > 0) {
                                    return customComplexOptionsFeature3;
                                }
                                return null;
                            }
                            i19++;
                        }
                        JSONObject jSONObjectOptJSONObject13 = jSONObject.optJSONObject("addspell");
                        if (jSONObjectOptJSONObject13 != null) {
                            CustomComplexOptionsFeature customComplexOptionsFeature4 = new CustomComplexOptionsFeature();
                            Object objOpt22 = jSONObjectOptJSONObject13.opt(NAME);
                            if (!(objOpt22 instanceof String)) {
                                return null;
                            }
                            customComplexOptionsFeature4.addCustomFeature(NAME, new CustomFeature(NAME, (String) objOpt22));
                            int iOptInt = jSONObjectOptJSONObject13.optInt("spelllevel", -1);
                            if (iOptInt >= 0 && iOptInt < 10) {
                                customComplexOptionsFeature4.addCustomFeature("spelllevel", new CustomFeature("spelllevel", Integer.toString(iOptInt)));
                            }
                            customComplexOptionsFeature4.name = "addspell";
                            return customComplexOptionsFeature4;
                        }
                        int i22 = 3;
                        String[] strArr15 = {"set", "modify", "increase"};
                        int i23 = 0;
                        while (i23 < i22) {
                            String str13 = strArr15[i23];
                            JSONObject jSONObjectOptJSONObject14 = jSONObject.optJSONObject(str13 + "unarmedstrikedamage");
                            if (jSONObjectOptJSONObject14 != null) {
                                CustomComplexOptionsFeature customComplexOptionsFeature5 = new CustomComplexOptionsFeature();
                                customComplexOptionsFeature5.name = str13 + "unarmedstrikedamage";
                                Object objOpt23 = jSONObjectOptJSONObject14.opt("dienumber");
                                if (objOpt23 != null) {
                                    customComplexOptionsFeature5.addCustomFeature("dienumber", CustomAdvancedFeature.parseObjectIntoCustomAdvancedFeature("dienumber", objOpt23));
                                }
                                Object objOpt24 = jSONObjectOptJSONObject14.opt("diesize");
                                if (objOpt24 != null) {
                                    customComplexOptionsFeature5.addCustomFeature("diesize", CustomAdvancedFeature.parseObjectIntoCustomAdvancedFeature("diesize", objOpt24));
                                }
                                if (customComplexOptionsFeature5.complexOptions.size() > 0) {
                                    return customComplexOptionsFeature5;
                                }
                                return null;
                            }
                            i23++;
                            i22 = 3;
                        }
                        String[] strArr16 = new String[i22];
                        strArr16[0] = "class";
                        strArr16[1] = "selections";
                        int i24 = 2;
                        strArr16[2] = "replace";
                        String[] strArr17 = {"sharedclassfeature", "sharedclassfeaturemenu"};
                        int i25 = 0;
                        while (i25 < i24) {
                            String str14 = strArr17[i25];
                            Object objOpt25 = jSONObject.opt(str14);
                            if (objOpt25 instanceof JSONObject jSONObject2) {
                                CustomComplexOptionsFeature customComplexOptionsFeature6 = new CustomComplexOptionsFeature();
                                customComplexOptionsFeature6.name = str14;
                                String strOptString3 = jSONObject2.optString(NAME);
                                if (!strOptString3.isEmpty()) {
                                    customComplexOptionsFeature6.text = strOptString3;
                                    for (int i26 = 0; i26 < 3; i26++) {
                                        String str15 = strArr16[i26];
                                        String strOptString4 = jSONObject2.optString(str15);
                                        if (!strOptString4.isEmpty()) {
                                            customComplexOptionsFeature6.addCustomFeature(str15, new CustomFeature(str15, strOptString4));
                                        }
                                    }
                                    return customComplexOptionsFeature6;
                                }
                            } else if (objOpt25 instanceof String) {
                                CustomComplexOptionsFeature customComplexOptionsFeature7 = new CustomComplexOptionsFeature();
                                customComplexOptionsFeature7.name = str14;
                                customComplexOptionsFeature7.text = (String) objOpt25;
                                return customComplexOptionsFeature7;
                            }
                            i25++;
                            i24 = 2;
                        }
                        String[] strArr18 = new String[i24];
                        strArr18[0] = "storestring";
                        strArr18[1] = "appendstoredstring";
                        for (int i27 = 0; i27 < i24; i27++) {
                            String str16 = strArr18[i27];
                            JSONObject jSONObjectOptJSONObject15 = jSONObject.optJSONObject(str16);
                            if (jSONObjectOptJSONObject15 != null) {
                                String strOptString5 = jSONObjectOptJSONObject15.optString(NAME);
                                if (!strOptString5.isEmpty() && (objectIntoCustomCompoundFeature = CustomCompoundFeature.parseObjectIntoCustomCompoundFeature(str16, jSONObjectOptJSONObject15.opt("text"))) != null) {
                                    objectIntoCustomCompoundFeature.text = strOptString5;
                                    return objectIntoCustomCompoundFeature;
                                }
                            }
                        }
                        JSONObject jSONObjectOptJSONObject16 = jSONObject.optJSONObject("appendstoredstringwithseparator");
                        if (jSONObjectOptJSONObject16 != null) {
                            Object objOpt26 = jSONObjectOptJSONObject16.opt(NAME);
                            if ((objOpt26 instanceof String) && (objectsIntoCustomDoubleCompoundFeature = CustomDoubleCompoundFeature.parseObjectsIntoCustomDoubleCompoundFeature("appendstoredstringwithseparator", jSONObjectOptJSONObject16.opt("text"), jSONObjectOptJSONObject16.opt("separator"))) != null) {
                                objectsIntoCustomDoubleCompoundFeature.text = (String) objOpt26;
                                return objectsIntoCustomDoubleCompoundFeature;
                            }
                        }
                        JSONObject jSONObjectOptJSONObject17 = jSONObject.optJSONObject("showyesnodialog");
                        if (jSONObjectOptJSONObject17 != null) {
                            return CustomFeatureDialog.parseJSONObjectIntoCustomFeatureDialog(jSONObjectOptJSONObject17);
                        }
                        JSONObject jSONObjectOptJSONObject18 = jSONObject.optJSONObject("skillmenu");
                        if (jSONObjectOptJSONObject18 != null) {
                            return CustomSkillMenu.parseJSONObjectIntoCustomSkillMenu(jSONObjectOptJSONObject18);
                        }
                        JSONObject jSONObjectOptJSONObject19 = jSONObject.optJSONObject("replacestringfromfeaturetext");
                        if (jSONObjectOptJSONObject19 != null) {
                            CustomComplexOptionsFeature customComplexOptionsFeature8 = new CustomComplexOptionsFeature();
                            Object objOpt27 = jSONObjectOptJSONObject19.opt("find");
                            if (objOpt27 == null || (objectIntoCustomString = CustomString.parseObjectIntoCustomString(objOpt27)) == null || (objOpt = jSONObjectOptJSONObject19.opt("replacementtext")) == null || (objectIntoCustomString2 = CustomString.parseObjectIntoCustomString(objOpt)) == null) {
                                return null;
                            }
                            customComplexOptionsFeature8.name = "replacestringfromfeaturetext";
                            customComplexOptionsFeature8.addCustomFeature("find", objectIntoCustomString);
                            customComplexOptionsFeature8.addCustomFeature("replacementtext", objectIntoCustomString2);
                            if (jSONObjectOptJSONObject19.optBoolean("replaceall", false)) {
                                customComplexOptionsFeature8.addCustomFeature("replaceall", new CustomFeature("replaceall", "true"));
                            }
                            return customComplexOptionsFeature8;
                        }
                        int i28 = 0;
                        JSONObject jSONObjectOptJSONObject20 = jSONObject.optJSONObject("replacelinefromfeaturetext");
                        if (jSONObjectOptJSONObject20 != null) {
                            CustomComplexOptionsFeature customComplexOptionsFeature9 = new CustomComplexOptionsFeature();
                            Object objOpt28 = jSONObjectOptJSONObject20.opt("linestarts");
                            Object objOpt29 = jSONObjectOptJSONObject20.opt("lineends");
                            Object objOpt30 = jSONObjectOptJSONObject20.opt("replacementtext");
                            if (objOpt28 != null && objOpt30 != null) {
                                CustomString objectIntoCustomString3 = CustomString.parseObjectIntoCustomString(objOpt28);
                                CustomString objectIntoCustomString4 = CustomString.parseObjectIntoCustomString(objOpt30);
                                if (objectIntoCustomString3 != null && objectIntoCustomString4 != null) {
                                    customComplexOptionsFeature9.name = "replacelinefromfeaturetext";
                                    customComplexOptionsFeature9.addCustomFeature("linestarts", objectIntoCustomString3);
                                    customComplexOptionsFeature9.addCustomFeature("replacementtext", objectIntoCustomString4);
                                    if (objOpt29 != null) {
                                        customComplexOptionsFeature9.addCustomFeature("lineends", CustomString.parseObjectIntoCustomString(objOpt29));
                                    }
                                    return customComplexOptionsFeature9;
                                }
                            }
                            return null;
                        }
                        for (int i29 = 0; i29 < 4; i29++) {
                            String str17 = strArr10[i29];
                            Object objOpt31 = jSONObject.opt(str17);
                            if (objOpt31 instanceof JSONArray jSONArray) {
                                CustomStringListFeature customStringListFeature = new CustomStringListFeature();
                                customStringListFeature.name = str17;
                                while (true) {
                                    if (i28 >= jSONArray.length()) {
                                        break;
                                    }
                                    Object objOpt32 = jSONArray.opt(i28);
                                    if (objOpt32 instanceof String) {
                                        customStringListFeature.stringList.add((String) objOpt32);
                                    }
                                    i28++;
                                }
                                if (customStringListFeature.stringList.size() > 0) {
                                    return customStringListFeature;
                                }
                                return null;
                            }
                            if (objOpt31 instanceof String) {
                                CustomStringListFeature customStringListFeature2 = new CustomStringListFeature();
                                customStringListFeature2.name = str17;
                                customStringListFeature2.stringList.add((String) objOpt31);
                                return customStringListFeature2;
                            }
                        }
                        Log.i("Parse Custom Feature", "NULL: " + jSONObject);
                        return null;
                    }
                }
            }
        }
    }

    public JSONObject getCustomFeatureAsJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(this.name, this.text);
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    public boolean performFeatureChange(CustomManager customManager) {
        int i = 0;
        if (this.name.equalsIgnoreCase("setextraabilitymodifiertoarmorclass")) {
            while (true) {
                String[] strArr = abilityStrings;
                if (i >= strArr.length) {
                    break;
                }
                if (this.text.equalsIgnoreCase(strArr[i])) {
                    customManager.getCharacter().unarmoredDefense = i + 1;
                    return true;
                }
                i++;
            }
        } else if (this.name.equalsIgnoreCase("setabilitymodifiertoallsaves")) {
            while (true) {
                String[] strArr2 = abilityStrings;
                if (i < strArr2.length) {
                    if (this.text.equalsIgnoreCase(strArr2[i])) {
                        customManager.getCharacter().abilityScores.setAbilityToAllSaves(i + 1);
                        return true;
                    }
                    i++;
                }
            }
        } else if (this.name.equalsIgnoreCase("setextraabilitymodifiertoinitiative")) {
            while (true) {
                String[] strArr3 = abilityStrings;
                if (i >= strArr3.length) {
                    break;
                }
                if (this.text.equalsIgnoreCase(strArr3[i])) {
                    customManager.getCharacter().setExtraAbilityModifierToInitiative(i + 1);
                    return true;
                }
                i++;
            }
        } else if (this.name.equalsIgnoreCase("setspellcastingability")) {
            while (true) {
                String[] strArr4 = abilityStrings;
                if (i >= strArr4.length) {
                    break;
                }
                if (this.text.equalsIgnoreCase(strArr4[i])) {
                    customManager.getCharacter().castingStatCode = i;
                    return true;
                }
                i++;
            }
        } else if (this.name.equalsIgnoreCase("setspellprogression")) {
            String[] strArr5 = {"full", "half", "third", "custom"};
            while (i < 4) {
                if (this.text.equalsIgnoreCase(strArr5[i])) {
                    customManager.getCharacter().spellList.setSpellProgression(i);
                    return true;
                }
                i++;
            }
        } else if (this.name.equalsIgnoreCase("useunarmedstrikedamageforclassweapons")) {
            customManager.getCharacter().customData.addClassToUseUnarmedDamage(this.text);
            customManager.unarmedStrikeDamageHasChanged();
        } else if (this.name.equalsIgnoreCase("meleeclassweaponscanusedexterity")) {
            customManager.getCharacter().customData.addClassToMeleeCanUseDex(this.text);
        } else if (this.name.equalsIgnoreCase("showresource")) {
            customManager.getCharacter().showResourceByName(this.text);
        } else {
            if (this.name.equalsIgnoreCase("archetypemenu")) {
                return customManager.showArchetypeMenu();
            }
            if (this.name.equalsIgnoreCase("abilityscoreimprovement")) {
                customManager.showCustomAbilityScoreImprovementDialog();
                return false;
            }
            if (this.name.equalsIgnoreCase("selectfeat")) {
                return customManager.showCustomFeatMenu(false);
            }
            if (this.name.equalsIgnoreCase("addclassfeatureflag")) {
                customManager.getCharacter().addClassFeature(this.text);
            } else if (this.name.equalsIgnoreCase("removeclassfeatureflag")) {
                customManager.getCharacter().removeClassFeature(this.text);
            }
        }
        return true;
    }


}
