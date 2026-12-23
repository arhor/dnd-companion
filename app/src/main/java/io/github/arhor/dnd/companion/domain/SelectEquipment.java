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

    public static SelectEquipment parseJSONArrayIntoSelectEquipment(final JSONArray array, final boolean selection) {
        if (array == null) {
            return null;
        }
        SelectEquipment selectEquipment = new SelectEquipment();
        selectEquipment.selection = selection;

        for (int i = 0; i < array.length(); i++) {
            Object opj = array.opt(i);
            Equipment equipment = Equipment.parseObjectIntoEquipment(opj);

            if (equipment != null) {
                selectEquipment.entries.add(equipment);
            }
        }
        return !selectEquipment.entries.isEmpty() ? selectEquipment : null;
    }

    @Override
    public Object getEquipmentAsObject() {
        JSONArray array = new JSONArray();
        for (int i = 0; i < entries.size(); i++) {
            Equipment equipment = entries.get(i);
            if (equipment == null) {
                continue;
            }
            array.put(equipment.getEquipmentAsObject());
        }
        if (!selection) {
            return array;
        }
        JSONObject obj = new JSONObject();
        try {
            obj.put("selection", array);
            return obj;
        } catch (JSONException e) {
            Log.w(getClass().getSimpleName(), e);
            return obj;
        }
    }

    @Override
    public String getName() {
        if (selection) {
            return "";
        }
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < entries.size(); i++) {
            Equipment equipment = entries.get(i);
            if (equipment == null) {
                continue;
            }
            String name = equipment.getName();
            if (name.isEmpty()) {
                continue;
            }
            if (!result.isEmpty()) {
                result.append(", ");
            }
            result.append(name);
        }
        return result.toString();
    }

    public int totalWeaponChoices() {
        int result = 0;
        for (int i = 0; i < entries.size(); i++) {
            Equipment equipment = entries.get(i);
            if (equipment == null) {
                continue;
            }
            if (equipment instanceof WeaponEquipment eq) {
                if (eq.weaponChoice()) {
                    result++;
                }
            } else if (selection && (equipment instanceof SelectEquipment eq)) {
                result += eq.totalWeaponChoices();
            }
        }
        return result;
    }

    @Override
    public boolean isEmpty() {
        for (int i = 0; i < entries.size(); i++) {
            Equipment equipment = entries.get(i);
            if (equipment != null && !equipment.isEmpty()) {
                return false;
            }
        }
        return true;
    }
}
