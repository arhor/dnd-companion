package io.github.arhor.dnd.companion.domain;

import android.util.Log;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class CustomSharedFeature extends CustomMultiFeature {
    public JSONObject getCustomSharedFeatureAsJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(NAME, this.name);
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < this.featureList.size(); i++) {
                jSONArray.put(this.featureList.get(i).getCustomFeatureAsJSON());
            }
            jSONObject.put("effects", jSONArray);
            return jSONObject;
        } catch (JSONException e) {
            Log.w(getClass().getSimpleName(), e);
            return jSONObject;
        }
    }

    public boolean importCustomSharedFeatureAsJSONObject(JSONObject jSONObject) {
        this.name = jSONObject.optString(NAME);
        Object objOpt = jSONObject.opt("effects");
        if (objOpt instanceof JSONArray jSONArray) {
            int i = 0;
            while (true) {
                if (i >= jSONArray.length()) {
                    break;
                }
                addCustomFeature(CustomFeature.parseJSONObjectIntoCustomFeature(jSONArray.optJSONObject(i)));
                i++;
            }
        } else if (objOpt instanceof JSONObject) {
            addCustomFeature(CustomFeature.parseJSONObjectIntoCustomFeature((JSONObject) objOpt));
        }
        return false;
    }
}
