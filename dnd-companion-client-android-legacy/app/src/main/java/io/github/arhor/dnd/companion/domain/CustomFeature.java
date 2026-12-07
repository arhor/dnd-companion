package io.github.arhor.dnd.companion.domain;

import android.util.Log;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.common.net.HttpHeaders;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class CustomFeature {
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

    public CustomFeature(String str, String str2) {
        this.name = str;
        this.text = str2;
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
                    return CustomCondition.CustomIfThenElse.parseJSONObjectIntoCustomIfThenElse(jSONObjectOptJSONObject7);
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
                    String strOptString = jSONObjectOptJSONObject9.optString(AppMeasurementSdk.ConditionalUserProperty.NAME);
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
                    String strOptString2 = jSONObjectOptJSONObject10.optString(AppMeasurementSdk.ConditionalUserProperty.NAME);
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
                            Object objOpt22 = jSONObjectOptJSONObject13.opt(AppMeasurementSdk.ConditionalUserProperty.NAME);
                            if (!(objOpt22 instanceof String)) {
                                return null;
                            }
                            customComplexOptionsFeature4.addCustomFeature(AppMeasurementSdk.ConditionalUserProperty.NAME, new CustomFeature(AppMeasurementSdk.ConditionalUserProperty.NAME, (String) objOpt22));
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
                            if (objOpt25 instanceof JSONObject) {
                                CustomComplexOptionsFeature customComplexOptionsFeature6 = new CustomComplexOptionsFeature();
                                customComplexOptionsFeature6.name = str14;
                                JSONObject jSONObject2 = (JSONObject) objOpt25;
                                String strOptString3 = jSONObject2.optString(AppMeasurementSdk.ConditionalUserProperty.NAME);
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
                                String strOptString5 = jSONObjectOptJSONObject15.optString(AppMeasurementSdk.ConditionalUserProperty.NAME);
                                if (!strOptString5.isEmpty() && (objectIntoCustomCompoundFeature = CustomCompoundFeature.parseObjectIntoCustomCompoundFeature(str16, jSONObjectOptJSONObject15.opt("text"))) != null) {
                                    objectIntoCustomCompoundFeature.text = strOptString5;
                                    return objectIntoCustomCompoundFeature;
                                }
                            }
                        }
                        JSONObject jSONObjectOptJSONObject16 = jSONObject.optJSONObject("appendstoredstringwithseparator");
                        if (jSONObjectOptJSONObject16 != null) {
                            Object objOpt26 = jSONObjectOptJSONObject16.opt(AppMeasurementSdk.ConditionalUserProperty.NAME);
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
                            if (objOpt31 instanceof JSONArray) {
                                CustomStringListFeature customStringListFeature = new CustomStringListFeature();
                                customStringListFeature.name = str17;
                                while (true) {
                                    JSONArray jSONArray = (JSONArray) objOpt31;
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

    public static class CustomMenu extends CustomFeature {
        public List<CustomMenuEntry> entries = new ArrayList<>();
        public int selections = 0;
        public int maxSelections = 0;
        public int replacements = 0;
        public boolean singleSelection = false;
        public boolean hidePreviewText = false;
        public boolean advancedFeatures = false;
        public boolean useEntryPreviewText = false;
        public boolean useBullet = false;
        public boolean prefixWithEntryName = false;
        public String prefixSeperator = "";
        public boolean removeFeatureTextIfReplaced = false;
        public boolean sharedClassFeatureMenu = false;
        public List<CustomCompoundFeature> storeString = new ArrayList<>();
        public List<CustomFeature> effects = new ArrayList<>();

        public static CustomMenu parseJSONObjectIntoCustomMenu(JSONObject jSONObject) {
            Object objOpt;
            CustomCompoundFeature objectIntoCustomCompoundFeature;
            Object objOpt2;
            CustomCompoundFeature objectIntoCustomCompoundFeature2;
            CustomMenu customMenu = new CustomMenu();
            customMenu.name = jSONObject.optString(AppMeasurementSdk.ConditionalUserProperty.NAME, "");
            String strOptString = jSONObject.optString("title");
            if (!strOptString.isEmpty()) {
                customMenu.text = strOptString;
            }
            customMenu.selections = jSONObject.optInt("selections");
            customMenu.replacements = jSONObject.optInt("replace", 0);
            customMenu.singleSelection = jSONObject.optBoolean("singleselectionmenu");
            customMenu.hidePreviewText = jSONObject.optBoolean("hidepreviewtext");
            Object objOpt3 = jSONObject.opt("storestring");
            if (objOpt3 instanceof JSONObject) {
                JSONObject jSONObject2 = (JSONObject) objOpt3;
                String strOptString2 = jSONObject2.optString(AppMeasurementSdk.ConditionalUserProperty.NAME);
                if (!strOptString2.isEmpty() && (objOpt2 = jSONObject2.opt("text")) != null && (objectIntoCustomCompoundFeature2 = CustomCompoundFeature.parseObjectIntoCustomCompoundFeature("storestring", objOpt2)) != null) {
                    objectIntoCustomCompoundFeature2.text = strOptString2;
                    customMenu.storeString.add(objectIntoCustomCompoundFeature2);
                }
            } else if (objOpt3 instanceof JSONArray) {
                int i = 0;
                while (true) {
                    JSONArray jSONArray = (JSONArray) objOpt3;
                    if (i >= jSONArray.length()) {
                        break;
                    }
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString3 = jSONObjectOptJSONObject.optString(AppMeasurementSdk.ConditionalUserProperty.NAME);
                        if (!strOptString3.isEmpty() && (objOpt = jSONObjectOptJSONObject.opt("text")) != null && (objectIntoCustomCompoundFeature = CustomCompoundFeature.parseObjectIntoCustomCompoundFeature("storestring", objOpt)) != null) {
                            objectIntoCustomCompoundFeature.text = strOptString3;
                            customMenu.storeString.add(objectIntoCustomCompoundFeature);
                        }
                    }
                    i++;
                }
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("advancedfeaturetext");
            if (jSONObjectOptJSONObject2 != null) {
                customMenu.advancedFeatures = true;
                customMenu.useEntryPreviewText = jSONObjectOptJSONObject2.optBoolean("useentrypreviewtext", false);
                customMenu.useBullet = jSONObjectOptJSONObject2.optBoolean("usebullet", false);
                customMenu.prefixWithEntryName = jSONObjectOptJSONObject2.optBoolean("prefixwithentryname", false);
                String strOptString4 = jSONObjectOptJSONObject2.optString("prefixseperator");
                if (strOptString4.equals("")) {
                    strOptString4 = jSONObjectOptJSONObject2.optString("prefixseparator");
                }
                customMenu.prefixSeperator = strOptString4;
                customMenu.removeFeatureTextIfReplaced = jSONObjectOptJSONObject2.optBoolean("removefeaturetextifreplaced", false);
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("entries");
            if (jSONArrayOptJSONArray != null) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                    customMenu.addEntry(CustomMenuEntry.parseJSONObjectIntoCustomMenuEntry(jSONArrayOptJSONArray.optJSONObject(i2)));
                }
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("effects");
            if (jSONArrayOptJSONArray2 != null) {
                for (int i3 = 0; i3 < jSONArrayOptJSONArray2.length(); i3++) {
                    customMenu.addEffect(CustomFeature.parseJSONObjectIntoCustomFeature(jSONArrayOptJSONArray2.optJSONObject(i3)));
                }
            }
            if (customMenu.entries.size() > 0) {
                return customMenu;
            }
            Log.i("Parse Custom Menu", "NULL: " + jSONObject);
            return null;
        }

        public JSONObject getMenuAsJSON() {
            JSONObject jSONObject = new JSONObject();
            try {
                if (!this.name.isEmpty()) {
                    jSONObject.put(AppMeasurementSdk.ConditionalUserProperty.NAME, this.name);
                }
                if (!this.text.isEmpty()) {
                    jSONObject.put("title", this.text);
                }
                int i = this.selections;
                if (i > 0) {
                    jSONObject.put("selections", Integer.toString(i));
                }
                int i2 = this.replacements;
                if (i2 > 0) {
                    jSONObject.put("replace", Integer.toString(i2));
                }
                if (this.singleSelection) {
                    jSONObject.put("singleselectionmenu", "true");
                }
                if (this.hidePreviewText) {
                    jSONObject.put("hidepreviewtext", "true");
                }
                if (this.storeString.size() > 0) {
                    JSONArray jSONArray = new JSONArray();
                    for (int i3 = 0; i3 < this.storeString.size(); i3++) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put(AppMeasurementSdk.ConditionalUserProperty.NAME, this.storeString.get(i3).text);
                        jSONObject2.put("text", this.storeString.get(i3).complexString.getCustomFeatureAsObject());
                        jSONArray.put(jSONObject2);
                    }
                    jSONObject.put("storestring", jSONArray);
                }
                if (this.advancedFeatures) {
                    JSONObject jSONObject3 = new JSONObject();
                    if (this.useEntryPreviewText) {
                        jSONObject3.put("useentrypreviewtext", "true");
                    }
                    if (this.useBullet) {
                        jSONObject3.put("usebullet", "true");
                    }
                    if (this.prefixWithEntryName) {
                        jSONObject3.put("prefixwithentryname", "true");
                    }
                    if (!this.prefixSeperator.isEmpty()) {
                        jSONObject3.put("prefixseparator", this.prefixSeperator);
                    }
                    if (this.removeFeatureTextIfReplaced) {
                        jSONObject3.put("removefeaturetextifreplaced", "true");
                    }
                    jSONObject.put("advancedfeaturetext", jSONObject3);
                }
                if (this.entries.size() > 0) {
                    JSONArray jSONArray2 = new JSONArray();
                    for (int i4 = 0; i4 < this.entries.size(); i4++) {
                        jSONArray2.put(this.entries.get(i4).getCustomMenuEntryAsJSON());
                    }
                    jSONObject.put("entries", jSONArray2);
                }
                if (this.effects.size() > 0) {
                    JSONArray jSONArray3 = new JSONArray();
                    for (int i5 = 0; i5 < this.effects.size(); i5++) {
                        jSONArray3.put(this.effects.get(i5).getCustomFeatureAsJSON());
                    }
                    jSONObject.put("effects", jSONArray3);
                }
                return jSONObject;
            } catch (JSONException e) {
                e.printStackTrace();
                return jSONObject;
            }
        }

        @Override // io.github.arhor.dnd.companion.domain.CustomFeature
        public JSONObject getCustomFeatureAsJSON() {
            JSONObject menuAsJSON = getMenuAsJSON();
            if (this.sharedClassFeatureMenu) {
                return menuAsJSON;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("menu", menuAsJSON);
                return jSONObject;
            } catch (JSONException e) {
                e.printStackTrace();
                return jSONObject;
            }
        }

        public void addEntry(CustomMenuEntry customMenuEntry) {
            if (customMenuEntry != null) {
                this.entries.add(customMenuEntry);
            }
        }

        public void addEffect(CustomFeature customFeature) {
            if (customFeature != null) {
                this.effects.add(customFeature);
            }
        }

        @Override // io.github.arhor.dnd.companion.domain.CustomFeature
        public boolean performFeatureChange(CustomManager customManager) {
            return customManager.showCustomMenu(this);
        }

        public CustomMenuEntry getMenuEntryByName(String str) {
            for (int i = 0; i < this.entries.size(); i++) {
                if (this.entries.get(i).name.equalsIgnoreCase(str)) {
                    return this.entries.get(i);
                }
            }
            return null;
        }
    }

    public static class CustomMenuEntry {
        public String name = "";
        public String displayName = "";
        public String menuName = "";
        public CustomCondition.CustomAndCondition prerequisites = new CustomCondition.CustomAndCondition();
        public boolean hideIfNotEligible = false;
        public CustomString previewText = new CustomString();
        public List<CustomFeature> features = new ArrayList();
        public List<CustomFeature> replacementActions = new ArrayList();

        public static CustomMenuEntry parseJSONObjectIntoCustomMenuEntry(JSONObject jSONObject) {
            CustomCondition.CustomAndCondition objectIntoCustomAndCondition;
            CustomString objectIntoCustomString;
            CustomMenuEntry customMenuEntry = new CustomMenuEntry();
            customMenuEntry.name = jSONObject.optString(AppMeasurementSdk.ConditionalUserProperty.NAME);
            customMenuEntry.displayName = jSONObject.optString("displayname");
            customMenuEntry.menuName = jSONObject.optString("menuname");
            if (customMenuEntry.name.isEmpty()) {
                Log.i("Parse Custom Feature", "NULL (No Name): " + jSONObject);
                return null;
            }
            Object objOpt = jSONObject.opt("previewtext");
            if (objOpt != null && (objectIntoCustomString = CustomString.parseObjectIntoCustomString(objOpt)) != null) {
                customMenuEntry.previewText = objectIntoCustomString;
            }
            Object objOpt2 = jSONObject.opt("prerequisites");
            if (objOpt2 != null && (objectIntoCustomAndCondition = CustomCondition.CustomAndCondition.parseObjectIntoCustomAndCondition(objOpt2)) != null) {
                customMenuEntry.prerequisites = objectIntoCustomAndCondition;
            }
            customMenuEntry.hideIfNotEligible = jSONObject.optBoolean("hideifprerequisitesnotmet");
            Object objOpt3 = jSONObject.opt("effects");
            int i = 0;
            if (objOpt3 instanceof JSONArray) {
                int i2 = 0;
                while (true) {
                    JSONArray jSONArray = (JSONArray) objOpt3;
                    if (i2 >= jSONArray.length()) {
                        break;
                    }
                    customMenuEntry.addFeature(CustomFeature.parseJSONObjectIntoCustomFeature(jSONArray.optJSONObject(i2)));
                    i2++;
                }
            } else if (objOpt3 instanceof JSONObject) {
                customMenuEntry.addFeature(CustomFeature.parseJSONObjectIntoCustomFeature((JSONObject) objOpt3));
            }
            Object objOpt4 = jSONObject.opt("replacementeffects");
            if (objOpt4 instanceof JSONArray) {
                while (true) {
                    JSONArray jSONArray2 = (JSONArray) objOpt4;
                    if (i >= jSONArray2.length()) {
                        break;
                    }
                    customMenuEntry.addReplacementFeature(CustomFeature.parseJSONObjectIntoCustomFeature(jSONArray2.optJSONObject(i)));
                    i++;
                }
            } else if (objOpt4 instanceof JSONObject) {
                customMenuEntry.addReplacementFeature(CustomFeature.parseJSONObjectIntoCustomFeature((JSONObject) objOpt4));
            }
            return customMenuEntry;
        }

        public JSONObject getCustomMenuEntryAsJSON() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(AppMeasurementSdk.ConditionalUserProperty.NAME, this.name);
                if (!this.displayName.isEmpty()) {
                    jSONObject.put("displayname", this.displayName);
                }
                if (!this.menuName.isEmpty()) {
                    jSONObject.put("menuname", this.menuName);
                }
                if (!this.previewText.isEmpty()) {
                    jSONObject.put("previewtext", this.previewText.getCustomFeatureAsObject());
                }
                if (this.prerequisites.conditions.size() > 0) {
                    jSONObject.put("prerequisites", this.prerequisites.getConditionsAsJSONArray());
                }
                if (this.hideIfNotEligible) {
                    jSONObject.put("hideifprerequisitesnotmet", "true");
                }
                if (this.features.size() > 0) {
                    JSONArray jSONArray = new JSONArray();
                    for (int i = 0; i < this.features.size(); i++) {
                        jSONArray.put(this.features.get(i).getCustomFeatureAsJSON());
                    }
                    jSONObject.put("effects", jSONArray);
                }
                if (this.replacementActions.size() > 0) {
                    JSONArray jSONArray2 = new JSONArray();
                    for (int i2 = 0; i2 < this.replacementActions.size(); i2++) {
                        jSONArray2.put(this.replacementActions.get(i2).getCustomFeatureAsJSON());
                    }
                    jSONObject.put("replacementeffects", jSONArray2);
                }
                return jSONObject;
            } catch (JSONException e) {
                e.printStackTrace();
                return jSONObject;
            }
        }

        public String getName() {
            if (this.displayName.isEmpty()) {
                return this.name;
            }
            return this.displayName;
        }

        public void addFeature(CustomFeature customFeature) {
            if (customFeature != null) {
                this.features.add(customFeature);
            }
        }

        public void addReplacementFeature(CustomFeature customFeature) {
            if (customFeature != null) {
                this.replacementActions.add(customFeature);
            }
        }
    }

    public static class CustomFeat extends CustomMenuEntry implements Comparable<CustomFeat> {
        boolean previewAsFeatureText = false;

        public static CustomFeat parseJSONObjectIntoCustomFeat(JSONObject jSONObject) {
            CustomCondition.CustomAndCondition objectIntoCustomAndCondition;
            CustomString objectIntoCustomString;
            CustomFeat customFeat = new CustomFeat();
            customFeat.name = jSONObject.optString(AppMeasurementSdk.ConditionalUserProperty.NAME);
            customFeat.displayName = jSONObject.optString("displayname");
            if (customFeat.name.isEmpty()) {
                Log.i("Parse Custom Feature", "NULL (No Name): " + jSONObject);
                return null;
            }
            Object objOpt = jSONObject.opt("previewtext");
            if (objOpt != null && (objectIntoCustomString = CustomString.parseObjectIntoCustomString(objOpt)) != null) {
                customFeat.previewText = objectIntoCustomString;
            }
            Object objOpt2 = jSONObject.opt("prerequisites");
            if (objOpt2 != null && (objectIntoCustomAndCondition = CustomCondition.CustomAndCondition.parseObjectIntoCustomAndCondition(objOpt2)) != null) {
                customFeat.prerequisites = objectIntoCustomAndCondition;
            }
            customFeat.hideIfNotEligible = jSONObject.optBoolean("hideifprerequisitesnotmet");
            customFeat.previewAsFeatureText = jSONObject.optBoolean("usepreviewtextasfeaturetext");
            Object objOpt3 = jSONObject.opt("effects");
            if (objOpt3 instanceof JSONArray) {
                int i = 0;
                while (true) {
                    JSONArray jSONArray = (JSONArray) objOpt3;
                    if (i >= jSONArray.length()) {
                        break;
                    }
                    customFeat.addFeature(CustomFeature.parseJSONObjectIntoCustomFeature(jSONArray.optJSONObject(i)));
                    i++;
                }
            } else if (objOpt3 instanceof JSONObject) {
                customFeat.addFeature(CustomFeature.parseJSONObjectIntoCustomFeature((JSONObject) objOpt3));
            }
            return customFeat;
        }

        public JSONObject getCustomFeatAsJSON() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(AppMeasurementSdk.ConditionalUserProperty.NAME, this.name);
                if (!this.displayName.isEmpty()) {
                    jSONObject.put("displayname", this.displayName);
                }
                if (!this.previewText.isEmpty()) {
                    jSONObject.put("previewtext", this.previewText.getCustomFeatureAsObject());
                }
                if (this.prerequisites.conditions.size() > 0) {
                    jSONObject.put("prerequisites", this.prerequisites.getConditionsAsJSONArray());
                }
                if (this.hideIfNotEligible) {
                    jSONObject.put("hideifprerequisitesnotmet", "true");
                }
                if (this.previewAsFeatureText) {
                    jSONObject.put("usepreviewtextasfeaturetext", "true");
                }
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < this.features.size(); i++) {
                    jSONArray.put(this.features.get(i).getCustomFeatureAsJSON());
                }
                if (jSONArray.length() > 0) {
                    jSONObject.put("effects", jSONArray);
                }
                return jSONObject;
            } catch (JSONException e) {
                e.printStackTrace();
                return jSONObject;
            }
        }

        @Override // java.lang.Comparable
        public int compareTo(CustomFeat customFeat) {
            if (customFeat == null) {
                return 0;
            }
            return this.name.compareTo(customFeat.name);
        }
    }

    public static class CustomString extends CustomFeature {
        public CustomString() {
        }

        public CustomString(String str, String str2) {
            super(str, str2);
        }

        public static CustomString parseObjectIntoCustomString(Object obj) {
            if (obj instanceof String) {
                return new CustomString("string", (String) obj);
            }
            if (obj instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) obj;
                String strOptString = jSONObject.optString("string");
                if (!strOptString.isEmpty()) {
                    return parseObjectIntoCustomString(strOptString);
                }
                Object objOpt = jSONObject.opt(AppMeasurementSdk.ConditionalUserProperty.VALUE);
                if (objOpt != null) {
                    return CustomStringValue.parseObjectIntoCustomStringValue(objOpt);
                }
                String strOptString2 = jSONObject.optString("getstoredstring");
                if (!strOptString2.isEmpty()) {
                    CustomStoredString customStoredString = new CustomStoredString();
                    customStoredString.name = "getstoredstring";
                    customStoredString.stored = strOptString2;
                    return customStoredString;
                }
                String strOptString3 = jSONObject.optString("characterstring");
                if (!strOptString3.isEmpty()) {
                    return new CustomString("characterstring", strOptString3);
                }
                Object objOpt2 = jSONObject.opt("combinestrings");
                if (objOpt2 != null) {
                    return CustomComplexString.parseObjectIntoCustomComplexString(objOpt2);
                }
            }
            Log.i("Parse Custom String", "NULL");
            return null;
        }

        public Object getCustomFeatureAsObject() {
            if (this.name.equals("string")) {
                return this.text;
            }
            return getCustomFeatureAsJSON();
        }

        @Override // io.github.arhor.dnd.companion.domain.CustomFeature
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

        public String getString(CustomManager customManager) {
            if (this.name.equalsIgnoreCase("string")) {
                return this.text;
            }
            this.name.equalsIgnoreCase("characterstring");
            return "";
        }

        public boolean isEmpty() {
            return this.name.isEmpty() && this.text.isEmpty();
        }
    }

    public static class CustomStoredString extends CustomString {
        String stored = "";

        @Override
        // io.github.arhor.dnd.companion.domain.CustomFeature.CustomString, io.github.arhor.dnd.companion.domain.CustomFeature
        public JSONObject getCustomFeatureAsJSON() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(this.name, this.stored);
                return jSONObject;
            } catch (JSONException e) {
                e.printStackTrace();
                return jSONObject;
            }
        }

        @Override // io.github.arhor.dnd.companion.domain.CustomFeature.CustomString
        public String getString(CustomManager customManager) {
            String str = customManager.getCharacter().storedStrings.get(this.stored);
            return str == null ? "" : str;
        }
    }

    public static class CustomComplexString extends CustomString {
        List<CustomString> stringList = new ArrayList();

        public static CustomComplexString parseObjectIntoCustomComplexString(Object obj) {
            CustomComplexString customComplexString = new CustomComplexString();
            if ((obj instanceof String) || (obj instanceof JSONObject)) {
                customComplexString.addCustomString(CustomString.parseObjectIntoCustomString(obj));
            } else if (obj instanceof JSONArray) {
                int i = 0;
                while (true) {
                    JSONArray jSONArray = (JSONArray) obj;
                    if (i >= jSONArray.length()) {
                        break;
                    }
                    customComplexString.addCustomString(CustomString.parseObjectIntoCustomString(jSONArray.opt(i)));
                    i++;
                }
            }
            if (customComplexString.stringList.size() > 0) {
                return customComplexString;
            }
            Log.i("Parse Complex String", "NULL");
            return null;
        }

        @Override
        // io.github.arhor.dnd.companion.domain.CustomFeature.CustomString, io.github.arhor.dnd.companion.domain.CustomFeature
        public JSONObject getCustomFeatureAsJSON() {
            JSONObject jSONObject = new JSONObject();
            try {
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < this.stringList.size(); i++) {
                    jSONArray.put(this.stringList.get(i).getCustomFeatureAsObject());
                }
                jSONObject.put("combinestrings", jSONArray);
                return jSONObject;
            } catch (JSONException e) {
                e.printStackTrace();
                return jSONObject;
            }
        }

        @Override // io.github.arhor.dnd.companion.domain.CustomFeature.CustomString
        public String getString(CustomManager customManager) {
            String str = "";
            for (int i = 0; i < this.stringList.size(); i++) {
                str = str + this.stringList.get(i).getString(customManager);
            }
            return str;
        }

        public void addString(String str) {
            addCustomString(CustomString.parseObjectIntoCustomString(str));
        }

        public void addCustomString(CustomString customString) {
            if (customString != null) {
                this.stringList.add(customString);
            }
        }

        @Override // io.github.arhor.dnd.companion.domain.CustomFeature.CustomString
        public boolean isEmpty() {
            return this.stringList.size() == 0;
        }
    }

    public static class CustomStringValue extends CustomString {
        CustomCondition.CustomConditionValue stringValue = new CustomCondition.CustomConditionValue();

        public static CustomStringValue parseObjectIntoCustomStringValue(Object obj) {
            CustomStringValue customStringValue = new CustomStringValue();
            CustomCondition.CustomConditionValue objectIntoCustomConditionValue = CustomCondition.CustomConditionValue.parseObjectIntoCustomConditionValue(obj);
            customStringValue.stringValue = objectIntoCustomConditionValue;
            if (objectIntoCustomConditionValue != null) {
                return customStringValue;
            }
            Log.i("Parse String Value", "NULL");
            return null;
        }

        @Override // io.github.arhor.dnd.companion.domain.CustomFeature.CustomString
        public boolean isEmpty() {
            return false;
        }

        @Override
        // io.github.arhor.dnd.companion.domain.CustomFeature.CustomString, io.github.arhor.dnd.companion.domain.CustomFeature
        public JSONObject getCustomFeatureAsJSON() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(AppMeasurementSdk.ConditionalUserProperty.VALUE, this.stringValue.getCustomFeatureAsObject());
                return jSONObject;
            } catch (JSONException e) {
                e.printStackTrace();
                return jSONObject;
            }
        }

        @Override // io.github.arhor.dnd.companion.domain.CustomFeature.CustomString
        public String getString(CustomManager customManager) {
            return Integer.toString(this.stringValue.getIntValue(customManager));
        }
    }

    public static class CustomAdvancedFeature extends CustomFeature {
        CustomCondition.CustomConditionValue advancedValue = new CustomCondition.CustomConditionValue();

        public static CustomAdvancedFeature parseObjectIntoCustomAdvancedFeature(String str, Object obj) {
            CustomAdvancedFeature customAdvancedFeature = new CustomAdvancedFeature();
            customAdvancedFeature.name = str;
            CustomCondition.CustomConditionValue objectIntoCustomConditionValue = CustomCondition.CustomConditionValue.parseObjectIntoCustomConditionValue(obj);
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
                    jSONObject2.put(AppMeasurementSdk.ConditionalUserProperty.NAME, this.text);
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

    public static class CustomAdvancedBooleanFeature extends CustomFeature {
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

    public static class CustomCompoundFeature extends CustomFeature {
        CustomString complexString = new CustomString();

        public static CustomCompoundFeature parseObjectIntoCustomCompoundFeature(String str, Object obj) {
            CustomCompoundFeature customCompoundFeature = new CustomCompoundFeature();
            customCompoundFeature.name = str;
            CustomString objectIntoCustomString = CustomString.parseObjectIntoCustomString(obj);
            customCompoundFeature.complexString = objectIntoCustomString;
            if (objectIntoCustomString != null) {
                return customCompoundFeature;
            }
            Log.i("Parse Compound Feature", "NULL: " + str);
            if (obj == null) {
                return null;
            }
            Log.i("Compound", obj.toString());
            return null;
        }

        @Override // io.github.arhor.dnd.companion.domain.CustomFeature
        public JSONObject getCustomFeatureAsJSON() {
            JSONObject jSONObject = new JSONObject();
            try {
                if (!this.name.equalsIgnoreCase("storestring") && !this.name.equalsIgnoreCase("appendstoredstring")) {
                    jSONObject.put(this.name, this.complexString.getCustomFeatureAsObject());
                    return jSONObject;
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(AppMeasurementSdk.ConditionalUserProperty.NAME, this.text);
                jSONObject2.put("text", this.complexString.getCustomFeatureAsObject());
                jSONObject.put(this.name, jSONObject2);
                return jSONObject;
            } catch (JSONException e) {
                e.printStackTrace();
                return jSONObject;
            }
        }

        @Override // io.github.arhor.dnd.companion.domain.CustomFeature
        public boolean performFeatureChange(CustomManager customManager) {
            if (this.name.equalsIgnoreCase("featuretext")) {
                customManager.getCharacter().noteList.appendNote(0, this.complexString.getString(customManager) + '\n');
            } else if (this.name.equalsIgnoreCase("featuretextwithbullet")) {
                customManager.getCharacter().noteList.appendNote(0, "• " + this.complexString.getString(customManager) + '\n');
            } else if (this.name.equalsIgnoreCase("armorproficiencytext")) {
                customManager.getCharacter().noteList.appendNote(1, this.complexString.getString(customManager) + '\n');
            } else if (this.name.equalsIgnoreCase("weaponproficiencytext")) {
                customManager.getCharacter().noteList.appendNote(2, this.complexString.getString(customManager) + '\n');
            } else if (this.name.equalsIgnoreCase("toolproficiencytext")) {
                customManager.getCharacter().noteList.appendNote(3, this.complexString.getString(customManager) + '\n');
            } else if (this.name.equalsIgnoreCase("languagesknowntext")) {
                customManager.getCharacter().noteList.appendNote(4, this.complexString.getString(customManager) + '\n');
            } else if (this.name.equalsIgnoreCase("storestring")) {
                customManager.getCharacter().setOrAppendStoredString(true, this.text, this.complexString.getString(customManager));
            } else if (this.name.equalsIgnoreCase("appendstoredstring")) {
                customManager.getCharacter().setOrAppendStoredString(false, this.text, this.complexString.getString(customManager));
            }
            return true;
        }
    }

    public static class CustomDoubleCompoundFeature extends CustomCompoundFeature {
        CustomString doubleString = new CustomString();

        public static CustomDoubleCompoundFeature parseObjectsIntoCustomDoubleCompoundFeature(String str, Object obj, Object obj2) {
            CustomDoubleCompoundFeature customDoubleCompoundFeature = new CustomDoubleCompoundFeature();
            customDoubleCompoundFeature.name = str;
            customDoubleCompoundFeature.complexString = CustomString.parseObjectIntoCustomString(obj);
            customDoubleCompoundFeature.doubleString = CustomString.parseObjectIntoCustomString(obj2);
            if (customDoubleCompoundFeature.complexString != null && customDoubleCompoundFeature.doubleString != null) {
                return customDoubleCompoundFeature;
            }
            Log.i("Parse Double Compound", "NULL: " + str);
            if (obj != null) {
                Log.i("Compound Obj1", obj.toString());
            }
            if (obj2 == null) {
                return null;
            }
            Log.i("Compound Obj2", obj2.toString());
            return null;
        }

        @Override
        // io.github.arhor.dnd.companion.domain.CustomFeature.CustomCompoundFeature, io.github.arhor.dnd.companion.domain.CustomFeature
        public JSONObject getCustomFeatureAsJSON() {
            JSONObject jSONObject = new JSONObject();
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(AppMeasurementSdk.ConditionalUserProperty.NAME, this.text);
                jSONObject2.put("text", this.complexString.getCustomFeatureAsObject());
                jSONObject2.put("separator", this.doubleString.getCustomFeatureAsObject());
                jSONObject.put(this.name, jSONObject2);
                return jSONObject;
            } catch (JSONException e) {
                e.printStackTrace();
                return jSONObject;
            }
        }

        @Override
        // io.github.arhor.dnd.companion.domain.CustomFeature.CustomCompoundFeature, io.github.arhor.dnd.companion.domain.CustomFeature
        public boolean performFeatureChange(CustomManager customManager) {
            if (!this.name.equalsIgnoreCase("appendstoredstringwithseparator")) {
                return true;
            }
            customManager.getCharacter().appendStoredStringWithSeparator(this.text, this.complexString.getString(customManager), this.doubleString.getString(customManager));
            return true;
        }
    }

    public static class CustomMultiFeature extends CustomFeature {
        List<CustomFeature> featureList = new ArrayList();

        @Override // io.github.arhor.dnd.companion.domain.CustomFeature
        public boolean performFeatureChange(CustomManager customManager) {
            return true;
        }

        @Override // io.github.arhor.dnd.companion.domain.CustomFeature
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

        public void addCustomFeature(CustomFeature customFeature) {
            if (customFeature != null) {
                this.featureList.add(customFeature);
            }
        }
    }

    public static class CustomSharedFeature extends CustomMultiFeature {
        public JSONObject getCustomSharedFeatureAsJSON() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(AppMeasurementSdk.ConditionalUserProperty.NAME, this.name);
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < this.featureList.size(); i++) {
                    jSONArray.put(this.featureList.get(i).getCustomFeatureAsJSON());
                }
                jSONObject.put("effects", jSONArray);
                return jSONObject;
            } catch (JSONException e) {
                e.printStackTrace();
                return jSONObject;
            }
        }

        public boolean importCustomSharedFeatureAsJSONObject(JSONObject jSONObject) {
            this.name = jSONObject.optString(AppMeasurementSdk.ConditionalUserProperty.NAME);
            Object objOpt = jSONObject.opt("effects");
            if (objOpt instanceof JSONArray) {
                int i = 0;
                while (true) {
                    JSONArray jSONArray = (JSONArray) objOpt;
                    if (i >= jSONArray.length()) {
                        break;
                    }
                    addCustomFeature(CustomFeature.parseJSONObjectIntoCustomFeature(jSONArray.optJSONObject(i)));
                    i++;
                }
            } else if (objOpt instanceof JSONObject) {
                addCustomFeature(CustomFeature.parseJSONObjectIntoCustomFeature((JSONObject) objOpt));
            }
            return false;
        }
    }

    public static class CustomComplexOptionsFeature extends CustomFeature {
        HashMap<String, CustomFeature> complexOptions = new HashMap<>();

        @Override // io.github.arhor.dnd.companion.domain.CustomFeature
        public JSONObject getCustomFeatureAsJSON() {
            JSONObject jSONObject = new JSONObject();
            try {
                JSONObject jSONObject2 = new JSONObject();
                if (!this.text.isEmpty()) {
                    jSONObject2.put(AppMeasurementSdk.ConditionalUserProperty.NAME, this.text);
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
                        CustomData.ResourceEntry resourceByName = customManager.getCharacter().customData.getResourceByName(this.text);
                        CustomFeature customFeature11 = this.complexOptions.get("displayname");
                        if (customFeature11 != null) {
                            resourceByName.displayName = customFeature11.text;
                        }
                        CustomFeature customFeature12 = this.complexOptions.get("amount");
                        if (customFeature12 instanceof CustomAdvancedFeature) {
                            CustomAdvancedFeature customAdvancedFeature = (CustomAdvancedFeature) customFeature12;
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
                        i = Integer.parseInt(this.complexOptions.get("spelllevel").text);
                        string2 = this.complexOptions.get(AppMeasurementSdk.ConditionalUserProperty.NAME).text;
                    } catch (Exception e) {
                        Log.i("AddSpell Exception", e.toString());
                    }
                    if (i >= 0 && i < 10 && string2.length() > 0) {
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

    public static class CustomFeatureDialog extends CustomFeature {
        public String acceptText = HttpHeaders.ACCEPT;
        public String declineText = "Decline";
        public List<CustomFeature> acceptFeatures = new ArrayList<>();
        public List<CustomFeature> declineFeatures = new ArrayList<>();

        public static CustomFeatureDialog parseJSONObjectIntoCustomFeatureDialog(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            CustomFeatureDialog customFeatureDialog = new CustomFeatureDialog();
            Object objOpt = jSONObject.opt("title");
            if (objOpt instanceof String) {
                customFeatureDialog.text = (String) objOpt;
            }
            Object objOpt2 = jSONObject.opt("acceptbuttontext");
            if (objOpt2 instanceof String) {
                customFeatureDialog.acceptText = (String) objOpt2;
            }
            Object objOpt3 = jSONObject.opt("declinebuttontext");
            if (objOpt3 instanceof String) {
                customFeatureDialog.declineText = (String) objOpt3;
            }
            Object objOpt4 = jSONObject.opt("accepteffects");
            int i = 0;
            if (objOpt4 instanceof JSONObject) {
                customFeatureDialog.addAcceptFeature(CustomFeature.parseJSONObjectIntoCustomFeature((JSONObject) objOpt4));
            } else if (objOpt4 instanceof JSONArray) {
                int i2 = 0;
                while (true) {
                    JSONArray jSONArray = (JSONArray) objOpt4;
                    if (i2 >= jSONArray.length()) {
                        break;
                    }
                    customFeatureDialog.addAcceptFeature(CustomFeature.parseJSONObjectIntoCustomFeature(jSONArray.optJSONObject(i2)));
                    i2++;
                }
            }
            Object objOpt5 = jSONObject.opt("declineeffects");
            if (objOpt5 instanceof JSONObject) {
                customFeatureDialog.addDeclineFeature(CustomFeature.parseJSONObjectIntoCustomFeature((JSONObject) objOpt5));
                return customFeatureDialog;
            }
            if (objOpt5 instanceof JSONArray) {
                while (true) {
                    JSONArray jSONArray2 = (JSONArray) objOpt5;
                    if (i >= jSONArray2.length()) {
                        break;
                    }
                    customFeatureDialog.addDeclineFeature(CustomFeature.parseJSONObjectIntoCustomFeature(jSONArray2.optJSONObject(i)));
                    i++;
                }
            }
            return customFeatureDialog;
        }

        @Override // io.github.arhor.dnd.companion.domain.CustomFeature
        public JSONObject getCustomFeatureAsJSON() {
            JSONObject jSONObject = new JSONObject();
            try {
                JSONObject jSONObject2 = new JSONObject();
                if (!this.text.isEmpty()) {
                    jSONObject2.put("title", this.text);
                }
                if (!this.acceptText.equals(HttpHeaders.ACCEPT)) {
                    jSONObject2.put("acceptbuttontext", this.acceptText);
                }
                if (!this.declineText.equals("Decline")) {
                    jSONObject2.put("declinebuttontext", this.declineText);
                }
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < this.acceptFeatures.size(); i++) {
                    jSONArray.put(this.acceptFeatures.get(i).getCustomFeatureAsJSON());
                }
                if (jSONArray.length() > 0) {
                    jSONObject2.put("accepteffects", jSONArray);
                }
                JSONArray jSONArray2 = new JSONArray();
                for (int i2 = 0; i2 < this.declineFeatures.size(); i2++) {
                    jSONArray2.put(this.declineFeatures.get(i2).getCustomFeatureAsJSON());
                }
                if (jSONArray2.length() > 0) {
                    jSONObject2.put("declineeffects", jSONArray2);
                }
                jSONObject.put("showyesnodialog", jSONObject2);
                return jSONObject;
            } catch (JSONException e) {
                e.printStackTrace();
                return jSONObject;
            }
        }

        @Override // io.github.arhor.dnd.companion.domain.CustomFeature
        public boolean performFeatureChange(CustomManager customManager) {
            showDialog(customManager);
            return false;
        }

        public void showDialog(CustomManager customManager) {
            if (customManager != null) {
                customManager.showCustomAlertDialog(this);
            }
        }

        public void addAcceptFeature(CustomFeature customFeature) {
            if (customFeature != null) {
                this.acceptFeatures.add(customFeature);
            }
        }

        public void addDeclineFeature(CustomFeature customFeature) {
            if (customFeature != null) {
                this.declineFeatures.add(customFeature);
            }
        }
    }

    public static class CustomSkillMenu extends CustomFeature {
        public List<String> skills = new ArrayList<>();
        public CustomCondition.CustomConditionValue selections = new CustomCondition.CustomConditionValue();
        public boolean doubleProficiency = false;

        public static CustomSkillMenu parseJSONObjectIntoCustomSkillMenu(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            CustomSkillMenu customSkillMenu = new CustomSkillMenu();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("skills");
            if (jSONArrayOptJSONArray == null) {
                return null;
            }
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                Object objOpt = jSONArrayOptJSONArray.opt(i);
                if (objOpt instanceof String) {
                    customSkillMenu.skills.add((String) objOpt);
                }
            }
            Object objOpt2 = jSONObject.opt("title");
            if (objOpt2 instanceof String) {
                customSkillMenu.text = (String) objOpt2;
            }
            CustomCondition.CustomConditionValue objectIntoCustomConditionValue = CustomCondition.CustomConditionValue.parseObjectIntoCustomConditionValue(jSONObject.opt("selections"));
            if (objectIntoCustomConditionValue == null) {
                return null;
            }
            customSkillMenu.selections = objectIntoCustomConditionValue;
            customSkillMenu.doubleProficiency = jSONObject.optBoolean("doubleproficiency", false);
            return customSkillMenu;
        }

        @Override // io.github.arhor.dnd.companion.domain.CustomFeature
        public JSONObject getCustomFeatureAsJSON() {
            JSONObject jSONObject = new JSONObject();
            try {
                JSONObject jSONObject2 = new JSONObject();
                if (this.skills.size() > 0) {
                    JSONArray jSONArray = new JSONArray();
                    for (int i = 0; i < this.skills.size(); i++) {
                        jSONArray.put(this.skills.get(i));
                    }
                    jSONObject2.put("skills", jSONArray);
                }
                jSONObject2.put("selections", this.selections.getCustomFeatureAsObject());
                if (this.doubleProficiency) {
                    jSONObject2.put("doubleproficiency", "true");
                }
                if (!this.text.isEmpty()) {
                    jSONObject2.put("title", this.text);
                }
                jSONObject.put("skillmenu", jSONObject2);
                return jSONObject;
            } catch (JSONException e) {
                e.printStackTrace();
                return jSONObject;
            }
        }

        @Override // io.github.arhor.dnd.companion.domain.CustomFeature
        public boolean performFeatureChange(CustomManager customManager) {
            return customManager.showSkillMenu(this);
        }
    }

    public static class CustomStringListFeature extends CustomFeature {
        List<String> stringList = new ArrayList();

        @Override // io.github.arhor.dnd.companion.domain.CustomFeature
        public JSONObject getCustomFeatureAsJSON() {
            JSONObject jSONObject = new JSONObject();
            try {
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < this.stringList.size(); i++) {
                    jSONArray.put(this.stringList.get(i));
                }
                if (jSONArray.length() > 0) {
                    jSONObject.put(this.name, jSONArray);
                }
                return jSONObject;
            } catch (JSONException e) {
                e.printStackTrace();
                return jSONObject;
            }
        }

        @Override // io.github.arhor.dnd.companion.domain.CustomFeature
        public boolean performFeatureChange(CustomManager customManager) {
            if (this.name.equalsIgnoreCase("addweaponproficiencies")) {
                customManager.getCharacter().addWeaponProficiencies(this.stringList);
                return true;
            }
            if (this.name.equalsIgnoreCase("addarmorproficiencies")) {
                customManager.getCharacter().addArmorProficiencies(this.stringList);
                return true;
            }
            if (this.name.equalsIgnoreCase("addtoolproficiencies")) {
                customManager.getCharacter().addToolProficiencies(this.stringList);
                return true;
            }
            if (!this.name.equalsIgnoreCase("addlanguagesknown")) {
                return true;
            }
            customManager.getCharacter().addLanguagesKnown(this.stringList);
            return true;
        }
    }
}
