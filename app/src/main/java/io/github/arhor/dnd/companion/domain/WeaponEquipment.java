package io.github.arhor.dnd.companion.domain;

import androidx.room.FtsOptions;

import org.json.JSONException;
import org.json.JSONObject;

public class WeaponEquipment extends ArmorEquipment {
    String range = "";

    /* JADX WARN: Code duplicated, block: B:16:0x0045  */
    /* JADX WARN: Code duplicated, block: B:22:0x005b  */
    public static WeaponEquipment parseJSONObjectIntoWeaponEquipment(JSONObject jSONObject) {
        boolean z;
        if (jSONObject == null) {
            return null;
        }
        WeaponEquipment weaponEquipment = new WeaponEquipment();
        weaponEquipment.showOnlyIfProficient = jSONObject.optBoolean("checkforproficiency");
        boolean z2 = true;
        weaponEquipment.quantity = jSONObject.optInt("quantity", 1);
        Object objOpt = jSONObject.opt(CustomClass.NAME);
        if (objOpt instanceof String str) {
            if (!str.isEmpty()) {
                weaponEquipment.name = str;
                return weaponEquipment;
            }
        }
        Object objOpt2 = jSONObject.opt("type");
        if (objOpt2 instanceof String str2) {
            if (str2.isEmpty()) {
                z = false;
            } else {
                weaponEquipment.type = str2;
                z = true;
            }
        } else {
            z = false;
        }
        Object objOpt3 = jSONObject.opt("range");
        if (objOpt3 instanceof String str3) {
            if (str3.isEmpty()) {
                z2 = z;
            } else {
                weaponEquipment.range = str3;
            }
        } else {
            z2 = z;
        }
        if (z2) {
            return weaponEquipment;
        }
        return null;
    }

    @Override
    // io.github.arhor.dnd.companion.domain.ArmorEquipment, io.github.arhor.dnd.companion.domain.Equipment
    public Object getEquipmentAsObject() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (this.type.isEmpty() && this.range.isEmpty()) {
                jSONObject2.put(CustomClass.NAME, this.name);
            } else {
                if (!this.type.isEmpty()) {
                    jSONObject2.put("type", this.type);
                }
                if (!this.range.isEmpty()) {
                    jSONObject2.put("range", this.range);
                }
            }
            if (this.showOnlyIfProficient) {
                jSONObject2.put("checkforproficiency", "true");
            }
            if (this.quantity > 1) {
                jSONObject2.put("quantity", Integer.toString(this.quantity));
            }
            jSONObject.put("weapon", jSONObject2);
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    @Override // io.github.arhor.dnd.companion.domain.Equipment
    public String getName() {
        if (!this.name.isEmpty()) {
            return super.getName();
        }
        String str = this.type;
        String strConcat = FtsOptions.TOKENIZER_SIMPLE;
        if (!str.equalsIgnoreCase(FtsOptions.TOKENIZER_SIMPLE)) {
            strConcat = "martial";
            if (!this.type.equalsIgnoreCase("martial")) {
                strConcat = "";
            }
        }
        if (this.range.equalsIgnoreCase("melee")) {
            if (!strConcat.isEmpty()) {
                strConcat = strConcat.concat(" ");
            }
            strConcat = strConcat + "melee";
        } else if (this.range.equalsIgnoreCase("ranged")) {
            if (!strConcat.isEmpty()) {
                strConcat = strConcat.concat(" ");
            }
            strConcat = strConcat + "ranged";
        }
        return !strConcat.isEmpty() ? strConcat + " weapon" : "";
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

    public boolean weaponChoice() {
        if (this.name.isEmpty()) {
            return getType() > 0 || getRange() > 0;
        }
        return false;
    }

    @Override
    // io.github.arhor.dnd.companion.domain.ArmorEquipment, io.github.arhor.dnd.companion.domain.Equipment
    public boolean isEmpty() {
        return this.range.isEmpty() && super.isEmpty();
    }
}
