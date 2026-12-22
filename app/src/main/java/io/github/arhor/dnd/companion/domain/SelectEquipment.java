package io.github.arhor.dnd.companion.domain;

import android.util.Log;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class SelectEquipment extends Equipment {
    public List<Equipment> entries = new ArrayList<>();
    public boolean selection = false;

    public static SelectEquipment parseJSONArrayIntoSelectEquipment(JSONArray jSONArray, boolean selection) {
        if (jSONArray == null) {
            return null;
        }
        SelectEquipment selectEquipment = new SelectEquipment();
        selectEquipment.selection = selection;
        for (int i = 0; i < jSONArray.length(); i++) {
            Equipment objectIntoEquipment = Equipment.parseObjectIntoEquipment(jSONArray.opt(i));
            if (objectIntoEquipment != null) {
                selectEquipment.entries.add(objectIntoEquipment);
            }
        }
        if (!selectEquipment.entries.isEmpty()) {
            return selectEquipment;
        }
        return null;
    }

    @Override
    public Object getEquipmentAsObject() {
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < this.entries.size(); i++) {
            jSONArray.put(this.entries.get(i).getEquipmentAsObject());
        }
        if (!this.selection) {
            return jSONArray;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("selection", jSONArray);
            return jSONObject;
        } catch (JSONException e) {
            Log.w(getClass().getSimpleName(), e);
            return jSONObject;
        }
    }

    @Override
    public String getName() {
        StringBuilder str = new StringBuilder();
        if (!this.selection) {
            for (int i = 0; i < this.entries.size(); i++) {
                if (this.entries.get(i) != null) {
                    String name = this.entries.get(i).getName();
                    if (!name.isEmpty()) {
                        if (str.length() > 0) {
                            str.append(", ");
                        }
                        str.append(name);
                    }
                }
            }
        }
        return str.toString();
    }

    public int totalWeaponChoices() {
        int i = 0;
        for (int i2 = 0; i2 < this.entries.size(); i2++) {
            if (this.entries.get(i2) instanceof WeaponEquipment) {
                if (((WeaponEquipment) this.entries.get(i2)).weaponChoice()) {
                    i++;
                }
            } else if (this.selection && (this.entries.get(i2) instanceof SelectEquipment)) {
                i += ((SelectEquipment) this.entries.get(i2)).totalWeaponChoices();
            }
        }
        return i;
    }

    @Override
    public boolean isEmpty() {
        for (int i = 0; i < this.entries.size(); i++) {
            if (!this.entries.get(i).isEmpty()) {
                return false;
            }
        }
        return true;
    }
}
