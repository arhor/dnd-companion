package io.github.arhor.dnd.companion.domain;

import android.util.Log;

import org.json.JSONException;
import org.json.JSONObject;

public class CustomDoubleCompoundFeature extends CustomCompoundFeature {
    CustomString doubleString = new CustomString();

    public static CustomDoubleCompoundFeature parseObjectsIntoCustomDoubleCompoundFeature(String str, Object obj, Object obj2) {
        CustomDoubleCompoundFeature customDoubleCompoundFeature = new CustomDoubleCompoundFeature();
        customDoubleCompoundFeature.name = str;
        customDoubleCompoundFeature.complexString = CustomString.parseObjectIntoCustomString(obj);
        customDoubleCompoundFeature.doubleString = CustomString.parseObjectIntoCustomString(obj2);
        if (customDoubleCompoundFeature.complexString != null && customDoubleCompoundFeature.doubleString != null) {
            return customDoubleCompoundFeature;
        }
        Log.i("Parse Double Compound", "NULL: " + str);
        if (obj != null) {
            Log.i("Compound Obj1", obj.toString());
        }
        if (obj2 == null) {
            return null;
        }
        Log.i("Compound Obj2", obj2.toString());
        return null;
    }

    @Override
    // io.github.arhor.dnd.companion.domain.CustomCompoundFeature, io.github.arhor.dnd.companion.domain.CustomFeature
    public JSONObject getCustomFeatureAsJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(NAME, this.text);
            jSONObject2.put("text", this.complexString.getCustomFeatureAsObject());
            jSONObject2.put("separator", this.doubleString.getCustomFeatureAsObject());
            jSONObject.put(this.name, jSONObject2);
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    @Override
    // io.github.arhor.dnd.companion.domain.CustomCompoundFeature, io.github.arhor.dnd.companion.domain.CustomFeature
    public boolean performFeatureChange(CustomManager customManager) {
        if (!this.name.equalsIgnoreCase("appendstoredstringwithseparator")) {
            return true;
        }
        customManager.getCharacter().appendStoredStringWithSeparator(this.text, this.complexString.getString(customManager), this.doubleString.getString(customManager));
        return true;
    }
}
