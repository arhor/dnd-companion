package io.github.arhor.dnd.companion.domain;

import android.util.Log;

import org.json.JSONException;
import org.json.JSONObject;

public class CustomArchetype extends CustomClass {
    public String className = "";
    public String previewText = "";

    @Override
    public /* bridge */ /* synthetic */ int compareTo(CustomClass customClass) {
        return super.compareTo(customClass);
    }

    public boolean importCustomArchetypeAsJSONObject(JSONObject jSONObject) throws JSONException {
        try {
            this.className = jSONObject.optString("class");
            this.previewText = jSONObject.optString("previewtext");
            return super.importCustomClassAsJSONObject(jSONObject);
        } catch (JSONException e) {
            Log.i("JSON", "Class Exception");
            throw e;
        }
    }

}
