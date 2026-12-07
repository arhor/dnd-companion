package io.github.arhor.dnd.companion.domain;

import com.google.android.gms.measurement.api.AppMeasurementSdk;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class CustomArmor implements Comparable<CustomArmor> {
    public String name = "";
    public String displayName = "";
    public int type = 0;
    public int cp = 0;
    public int sp = 0;
    public int ep = 0;
    public int gp = 0;
    public int pp = 0;
    public int armorClass = 10;
    public String strength = "";
    public boolean stealth = false;
    public String weight = "";
    public String properties = "";

    public static CustomArmor parseJsonObjectIntoCustomArmor(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        CustomArmor customArmor = new CustomArmor();
        String strOptString = jSONObject.optString(AppMeasurementSdk.ConditionalUserProperty.NAME);
        customArmor.name = strOptString;
        if (strOptString.isEmpty()) {
            return null;
        }
        customArmor.displayName = jSONObject.optString("displayname");
        String strOptString2 = jSONObject.optString("type");
        if (strOptString2.equalsIgnoreCase("light")) {
            customArmor.type = 0;
        } else if (strOptString2.equalsIgnoreCase("medium")) {
            customArmor.type = 1;
        } else if (strOptString2.equalsIgnoreCase("heavy")) {
            customArmor.type = 2;
        }
        Object objOpt = jSONObject.opt("cost");
        if (objOpt instanceof JSONObject) {
            JSONObject jSONObject2 = (JSONObject) objOpt;
            customArmor.cp = jSONObject2.optInt("cp");
            customArmor.sp = jSONObject2.optInt("sp");
            customArmor.ep = jSONObject2.optInt("ep");
            customArmor.gp = jSONObject2.optInt("gp");
            customArmor.pp = jSONObject2.optInt("pp");
        } else if (objOpt != null) {
            customArmor.gp = jSONObject.optInt("cost");
        }
        customArmor.armorClass = jSONObject.optInt("armorclass", 10);
        customArmor.strength = jSONObject.optString("minstrength");
        Object objOpt2 = jSONObject.opt("stealthdisadvantage");
        if (objOpt2 instanceof String) {
            customArmor.stealth = ((String) objOpt2).equalsIgnoreCase("true");
        } else if (objOpt2 instanceof Boolean) {
            customArmor.stealth = ((Boolean) objOpt2).booleanValue();
        }
        customArmor.weight = jSONObject.optString("weight");
        customArmor.properties = jSONObject.optString("properties");
        return customArmor;
    }

    @Override // java.lang.Comparable
    public int compareTo(CustomArmor customArmor) {
        int i = this.type - customArmor.type;
        return i != 0 ? i : this.name.compareTo(customArmor.name);
    }

    public String toString() {
        return getCapitalizedName();
    }

    public String getCapitalizedName() {
        if (this.name.isEmpty()) {
            return "";
        }
        return this.name.substring(0, 1).toUpperCase() + this.name.substring(1);
    }

    public String getName() {
        if (!this.displayName.isEmpty()) {
            return this.displayName;
        }
        return this.name;
    }

    public String getCostAsString() {
        String str = this.pp > 0 ? this.pp + "pp " : "";
        if (this.gp > 0) {
            str = str + this.gp + "gp ";
        }
        if (this.ep > 0) {
            str = str + this.ep + "ep ";
        }
        if (this.sp > 0) {
            str = str + this.sp + "sp ";
        }
        if (this.cp > 0) {
            str = str + this.cp + "cp ";
        }
        return !str.isEmpty() ? str : "- ";
    }

    public String getArmorInfoAsDisplayString() {
        String str;
        String str2 = "AC: " + this.armorClass;
        if (this.type != 2) {
            str2 = str2 + " + Dex";
            if (this.type == 1) {
                str2 = str2 + " (Max 2)";
            }
        }
        String str3 = str2 + "\nCost: " + getCostAsString() + "Weight: " + this.weight;
        if (this.strength.isEmpty()) {
            str = "";
        } else {
            str = "Slowed < " + this.strength + ", ";
        }
        if (this.stealth) {
            str = str + "Disadv. on Stealth";
        }
        if (!str.isEmpty()) {
            str3 = str3 + "\n" + str;
        }
        return !this.properties.isEmpty() ? str3 + "\n" + this.properties : str3;
    }

    public JSONObject getCustomArmorAsJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(AppMeasurementSdk.ConditionalUserProperty.NAME, this.name);
            if (!this.displayName.isEmpty()) {
                jSONObject.put("displayname", this.displayName);
            }
            String str = "light";
            int i = this.type;
            if (i == 1) {
                str = "medium";
            } else if (i == 2) {
                str = "heavy";
            }
            jSONObject.put("type", str);
            int i2 = this.gp;
            if (i2 > 0 && this.cp == 0 && this.sp == 0 && this.ep == 0 && this.pp == 0) {
                jSONObject.put("cost", Integer.toString(i2));
            } else {
                JSONObject jSONObject2 = new JSONObject();
                int i3 = this.cp;
                if (i3 > 0) {
                    jSONObject2.put("cp", Integer.toString(i3));
                }
                int i4 = this.sp;
                if (i4 > 0) {
                    jSONObject2.put("sp", Integer.toString(i4));
                }
                int i5 = this.ep;
                if (i5 > 0) {
                    jSONObject2.put("ep", Integer.toString(i5));
                }
                int i6 = this.gp;
                if (i6 > 0) {
                    jSONObject2.put("gp", Integer.toString(i6));
                }
                int i7 = this.pp;
                if (i7 > 0) {
                    jSONObject2.put("pp", Integer.toString(i7));
                }
                if (jSONObject2.length() > 0) {
                    jSONObject.put("cost", jSONObject2);
                }
            }
            jSONObject.put("armorClass", Integer.toString(this.armorClass));
            if (!this.strength.isEmpty()) {
                jSONObject.put("minstrength", this.strength);
            }
            if (this.stealth) {
                jSONObject.put("stealthdisadvantage", "true");
            }
            if (!this.weight.isEmpty()) {
                jSONObject.put("weight", this.weight);
            }
            if (!this.properties.isEmpty()) {
                jSONObject.put("properties", this.properties);
            }
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }
}
