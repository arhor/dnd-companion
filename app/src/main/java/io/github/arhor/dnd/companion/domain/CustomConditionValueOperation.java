package io.github.arhor.dnd.companion.domain;

import android.util.Log;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class CustomConditionValueOperation extends CustomConditionValue {
    List<CustomConditionValue> values = new ArrayList<>();

    @Override
    public int getIntValue(CustomManager customManager) {
        int i = 1;
        int intValue = !this.values.isEmpty() ? this.values.get(0).getIntValue(customManager) : 0;
        if (this.name.equalsIgnoreCase("add")) {
            while (i < this.values.size()) {
                intValue += this.values.get(i).getIntValue(customManager);
                i++;
            }
            return intValue;
        }
        if (this.name.equalsIgnoreCase("subtract")) {
            while (i < this.values.size()) {
                intValue -= this.values.get(i).getIntValue(customManager);
                i++;
            }
            return intValue;
        }
        if (this.name.equalsIgnoreCase("multiply")) {
            while (i < this.values.size()) {
                intValue *= this.values.get(i).getIntValue(customManager);
                i++;
            }
            return intValue;
        }
        if (this.name.equalsIgnoreCase("divide")) {
            while (i < this.values.size()) {
                intValue /= this.values.get(i).getIntValue(customManager);
                i++;
            }
            return intValue;
        }
        if (this.name.equalsIgnoreCase("power")) {
            while (i < this.values.size()) {
                intValue = (int) Math.pow(intValue, this.values.get(i).getIntValue(customManager));
                i++;
            }
            return intValue;
        }
        if (!this.name.equalsIgnoreCase("modulo")) {
            return 0;
        }
        while (i < this.values.size()) {
            intValue %= this.values.get(i).getIntValue(customManager);
            i++;
        }
        return intValue;
    }

    @Override
    public JSONObject getCustomFeatureAsJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < this.values.size(); i++) {
                jSONArray.put(this.values.get(i).getCustomFeatureAsObject());
            }
            jSONObject.put(this.name, jSONArray);
            return jSONObject;
        } catch (JSONException e) {
            Log.w(getClass().getSimpleName(), e);
            return jSONObject;
        }
    }

    @Override
    public Object getCustomFeatureAsObject() {
        return getCustomFeatureAsJSON();
    }

    public void addConditionValue(CustomConditionValue customConditionValue) {
        if (customConditionValue != null) {
            this.values.add(customConditionValue);
        }
    }
}
