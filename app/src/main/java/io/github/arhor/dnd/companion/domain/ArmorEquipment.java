package io.github.arhor.dnd.companion.domain;

import org.json.JSONException;
import org.json.JSONObject;

public class ArmorEquipment extends Equipment {
    public String type = "";
    public boolean showOnlyIfProficient = false;

    public static ArmorEquipment parseJSONObjectIntoArmorEquipment(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        ArmorEquipment armorEquipment = new ArmorEquipment();
        armorEquipment.showOnlyIfProficient = jSONObject.optBoolean("checkforproficiency");
        armorEquipment.quantity = jSONObject.optInt("quantity", 1);
        Object objOpt = jSONObject.opt(CustomClass.NAME);
        if (objOpt instanceof String str) {
            if (!str.isEmpty()) {
                armorEquipment.name = str;
                return armorEquipment;
            }
        }
        Object objOpt2 = jSONObject.opt("type");
        if (objOpt2 instanceof String str2) {
            if (!str2.isEmpty()) {
                armorEquipment.type = str2;
                return armorEquipment;
            }
        }
        return null;
    }

    @Override // io.github.arhor.dnd.companion.domain.Equipment
    public boolean isEmpty() {
        return this.type.isEmpty() && super.isEmpty();
    }

    @Override // io.github.arhor.dnd.companion.domain.Equipment
    public Object getEquipmentAsObject() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (this.type.isEmpty()) {
                jSONObject2.put(CustomClass.NAME, this.name);
            } else {
                jSONObject2.put("type", this.type);
            }
            if (this.showOnlyIfProficient) {
                jSONObject2.put("checkforproficiency", "true");
            }
            if (this.quantity > 1) {
                jSONObject2.put("quantity", Integer.toString(this.quantity));
            }
            jSONObject.put("armor", jSONObject2);
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }
}
