package io.github.arhor.dnd.companion.domain;

import org.json.JSONArray;
import org.json.JSONObject;

public class Equipment {
    public String name;
    public int quantity;

    public Equipment() {
        this.name = "";
        this.quantity = 1;
    }

    public Equipment(String str) {
        this.name = str;
        this.quantity = 1;
    }

    public static Equipment parseObjectIntoEquipment(Object obj) {
        if (obj instanceof String) {
            return new Equipment((String) obj);
        }
        if (obj instanceof JSONObject jSONObject) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("armor");
            if (jSONObjectOptJSONObject != null) {
                return ArmorEquipment.parseJSONObjectIntoArmorEquipment(jSONObjectOptJSONObject);
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("weapon");
            if (jSONObjectOptJSONObject2 != null) {
                return WeaponEquipment.parseJSONObjectIntoWeaponEquipment(jSONObjectOptJSONObject2);
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("selection");
            if (jSONArrayOptJSONArray != null) {
                return SelectEquipment.parseJSONArrayIntoSelectEquipment(jSONArrayOptJSONArray, true);
            }
            return null;
        }
        if (obj instanceof JSONArray) {
            return SelectEquipment.parseJSONArrayIntoSelectEquipment((JSONArray) obj, false);
        }
        return null;
    }

    public String getName() {
        if (this.quantity > 1) {
            return this.name + " (" + this.quantity + ")";
        }
        return this.name;
    }

    public boolean isEmpty() {
        return this.name.isEmpty();
    }

    public Object getEquipmentAsObject() {
        return this.name;
    }
}
