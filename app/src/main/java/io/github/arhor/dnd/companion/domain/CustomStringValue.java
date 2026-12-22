package io.github.arhor.dnd.companion.domain;

import android.util.Log;

import org.json.JSONException;
import org.json.JSONObject;

public class CustomStringValue extends CustomString {
    CustomConditionValue stringValue = new CustomConditionValue();

    public static CustomStringValue parseObjectIntoCustomStringValue(Object obj) {
        CustomStringValue customStringValue = new CustomStringValue();
        CustomConditionValue objectIntoCustomConditionValue = CustomConditionValue.parseObjectIntoCustomConditionValue(obj);
        customStringValue.stringValue = objectIntoCustomConditionValue;
        if (objectIntoCustomConditionValue != null) {
            return customStringValue;
        }
        Log.i("Parse String Value", "NULL");
        return null;
    }

    @Override // io.github.arhor.dnd.companion.domain.CustomString
    public boolean isEmpty() {
        return false;
    }

    @Override
    // io.github.arhor.dnd.companion.domain.CustomString, io.github.arhor.dnd.companion.domain.CustomFeature
    public JSONObject getCustomFeatureAsJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(VALUE, this.stringValue.getCustomFeatureAsObject());
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    @Override // io.github.arhor.dnd.companion.domain.CustomString
    public String getString(CustomManager customManager) {
        return Integer.toString(this.stringValue.getIntValue(customManager));
    }
}
