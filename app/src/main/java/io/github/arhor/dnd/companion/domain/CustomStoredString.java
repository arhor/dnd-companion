package io.github.arhor.dnd.companion.domain;

import android.util.Log;

import org.json.JSONException;
import org.json.JSONObject;

public class CustomStoredString extends CustomString {
    String stored = "";

    @Override
    // io.github.arhor.dnd.companion.domain.CustomString, io.github.arhor.dnd.companion.domain.CustomFeature
    public JSONObject getCustomFeatureAsJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(this.name, this.stored);
            return jSONObject;
        } catch (JSONException e) {
            Log.w(getClass().getSimpleName(), e);
            return jSONObject;
        }
    }

    @Override
    public String getString(CustomManager customManager) {
        String str = customManager.getCharacter().storedStrings.get(this.stored);
        return str == null ? "" : str;
    }
}
