package io.github.arhor.dnd.companion.domain;

import android.util.Log;

import androidx.room.FtsOptions;

import org.json.JSONException;
import org.json.JSONObject;

public class WeaponEquipment extends ArmorEquipment {
    String range = "";

    public static WeaponEquipment parseJSONObjectIntoWeaponEquipment(JSONObject obj) {
        if (obj == null) {
            return null;
        }
        WeaponEquipment equipment = new WeaponEquipment();
        equipment.showOnlyIfProficient = obj.optBoolean("checkforproficiency");
        equipment.quantity = obj.optInt("quantity", 1);

        boolean hasData = false;

        if (obj.opt("name") instanceof String name && (hasData |= !name.isEmpty())) {
            equipment.name = name;
        }
        if (obj.opt("type") instanceof String type && (hasData |= !type.isEmpty())) {
            equipment.type = type;
        }
        if (obj.opt("range") instanceof String range && (hasData |= !range.isEmpty())) {
            equipment.range = range;
        }

        return hasData ? equipment : null;
    }

    @Override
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
            Log.w(getClass().getSimpleName(), e);
            return jSONObject;
        }
    }

    @Override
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
    public boolean isEmpty() {
        return this.range.isEmpty() && super.isEmpty();
    }
}
