package io.github.arhor.dnd.companion.domain;

import androidx.room.FtsOptions;

import com.google.android.gms.measurement.api.AppMeasurementSdk;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class CustomWeapon implements Comparable<CustomWeapon> {
    public String name = "";
    public String displayName = "";
    public String type = "";
    public String range = "";
    public int dieNumber = 0;
    public int dieSize = 0;
    public String damageType = "";
    public int cp = 0;
    public int sp = 0;
    public int ep = 0;
    public int gp = 0;
    public int pp = 0;
    public String weight = "";
    public String properties = "";
    public String distance = "";
    public boolean finesse = false;
    public boolean thrown = false;
    public boolean reach = false;
    public boolean twoHanded = false;
    public boolean light = false;
    public boolean heavy = false;
    public boolean versatile = false;
    public int versatileDieNumber = 0;
    public int versatileDieSize = 0;

    public static CustomWeapon parseJsonObjectIntoCustomWeapon(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        CustomWeapon customWeapon = new CustomWeapon();
        String strOptString = jSONObject.optString(AppMeasurementSdk.ConditionalUserProperty.NAME);
        customWeapon.name = strOptString;
        if (strOptString.isEmpty()) {
            return null;
        }
        customWeapon.displayName = jSONObject.optString("displayname");
        customWeapon.type = jSONObject.optString("type");
        customWeapon.range = jSONObject.optString("rangetype");
        Object objOpt = jSONObject.opt("cost");
        if (objOpt instanceof JSONObject) {
            JSONObject jSONObject2 = (JSONObject) objOpt;
            customWeapon.cp = jSONObject2.optInt("cp");
            customWeapon.sp = jSONObject2.optInt("sp");
            customWeapon.ep = jSONObject2.optInt("ep");
            customWeapon.gp = jSONObject2.optInt("gp");
            customWeapon.pp = jSONObject2.optInt("pp");
        } else if (objOpt != null) {
            customWeapon.gp = jSONObject.optInt("cost");
        }
        customWeapon.dieNumber = jSONObject.optInt("damagedienumber", 0);
        customWeapon.dieSize = jSONObject.optInt("damagediesize");
        customWeapon.damageType = jSONObject.optString("damagetype");
        customWeapon.weight = jSONObject.optString("weight");
        customWeapon.properties = jSONObject.optString("properties");
        customWeapon.distance = jSONObject.optString("rangedistance");
        customWeapon.finesse = jSONObject.optBoolean("finesse");
        customWeapon.thrown = jSONObject.optBoolean("thrown");
        customWeapon.reach = jSONObject.optBoolean("reach");
        customWeapon.versatile = jSONObject.optBoolean("versatile");
        customWeapon.twoHanded = jSONObject.optBoolean("twohanded");
        customWeapon.light = jSONObject.optBoolean("light");
        customWeapon.heavy = jSONObject.optBoolean("heavy");
        customWeapon.versatileDieNumber = jSONObject.optInt("versatiledamagedienumber");
        customWeapon.versatileDieSize = jSONObject.optInt("versatiledamagediesize");
        return customWeapon;
    }

    @Override
    public int compareTo(CustomWeapon customWeapon) {
        int type = getType() - customWeapon.getType();
        if (type != 0) {
            return type;
        }
        int range = getRange() - customWeapon.getRange();
        return range != 0 ? range : this.name.compareTo(customWeapon.name);
    }

    public String toString() {
        return getCapitalizedName();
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

    public int getHanded() {
        return this.twoHanded ? 2 : 1;
    }

    public int getDamageTypeCode() {
        String[] strArr = {"bludgeoning", "piercing", "slashing", "acid", "cold", "fire", "force", "lightning", "necrotic", "poison", "psychic", "radiant", "thunder"};
        for (int i = 0; i < 13; i++) {
            if (this.damageType.equalsIgnoreCase(strArr[i])) {
                return i;
            }
        }
        return -1;
    }

    public String getCapitalizedName() {
        if (this.name.isEmpty()) {
            return "";
        }
        return this.name.substring(0, 1).toUpperCase() + this.name.substring(1);
    }

    public String getDistanceAsString() {
        if (getRange() == 2 || this.thrown) {
            return this.distance;
        }
        if (this.reach) {
            return "10 feet";
        }
        return "5 feet";
    }

    public JSONObject getCustomWeaponAsJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(AppMeasurementSdk.ConditionalUserProperty.NAME, this.name);
            if (!this.displayName.isEmpty()) {
                jSONObject.put("displayname", this.displayName);
            }
            if (!this.type.isEmpty()) {
                jSONObject.put("type", this.type);
            }
            if (!this.range.isEmpty()) {
                jSONObject.put("rangetype", this.range);
            }
            int i = this.gp;
            if (i > 0 && this.cp == 0 && this.sp == 0 && this.ep == 0 && this.pp == 0) {
                jSONObject.put("cost", Integer.toString(i));
            } else {
                JSONObject jSONObject2 = new JSONObject();
                int i2 = this.cp;
                if (i2 > 0) {
                    jSONObject2.put("cp", Integer.toString(i2));
                }
                int i3 = this.sp;
                if (i3 > 0) {
                    jSONObject2.put("sp", Integer.toString(i3));
                }
                int i4 = this.ep;
                if (i4 > 0) {
                    jSONObject2.put("ep", Integer.toString(i4));
                }
                int i5 = this.gp;
                if (i5 > 0) {
                    jSONObject2.put("gp", Integer.toString(i5));
                }
                int i6 = this.pp;
                if (i6 > 0) {
                    jSONObject2.put("pp", Integer.toString(i6));
                }
                if (jSONObject2.length() > 0) {
                    jSONObject.put("cost", jSONObject2);
                }
            }
            int i7 = this.dieNumber;
            if (i7 != 1) {
                jSONObject.put("damagedienumber", Integer.toString(i7));
            }
            jSONObject.put("damagediesize", Integer.toString(this.dieSize));
            if (!this.damageType.isEmpty()) {
                jSONObject.put("damagetype", this.damageType);
            }
            if (!this.weight.isEmpty()) {
                jSONObject.put("weight", this.weight);
            }
            if (!this.properties.isEmpty()) {
                jSONObject.put("properties", this.properties);
            }
            if (!this.distance.isEmpty()) {
                jSONObject.put("rangedistance", this.distance);
            }
            if (this.finesse) {
                jSONObject.put("finesse", "true");
            }
            if (this.thrown) {
                jSONObject.put("thrown", "true");
            }
            if (this.twoHanded) {
                jSONObject.put("twohanded", "true");
            }
            if (this.light) {
                jSONObject.put("light", "true");
            }
            if (this.heavy) {
                jSONObject.put("heavy", "true");
            }
            if (this.reach) {
                jSONObject.put("reach", "true");
            }
            if (this.versatile) {
                jSONObject.put("versatile", "true");
                int i8 = this.versatileDieNumber;
                if (i8 > 0) {
                    jSONObject.put("versatiledamagedienumber", Integer.toString(i8));
                }
                int i9 = this.versatileDieSize;
                if (i9 > 0) {
                    jSONObject.put("versatiledamagediesize", Integer.toString(i9));
                }
            }
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }
}
