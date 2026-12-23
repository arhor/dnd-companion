package io.github.arhor.dnd.companion.domain;

import org.json.JSONArray;
import org.json.JSONObject;

public class CustomSharedFeature extends CustomMultiFeature {

    public void importCustomSharedFeatureAsJSONObject(JSONObject jSONObject) {
        this.name = jSONObject.optString(NAME);
        Object objOpt = jSONObject.opt("effects");
        if (objOpt instanceof JSONArray jSONArray) {
            int i = 0;
            while (i < jSONArray.length()) {
                addCustomFeature(CustomFeature.parseJSONObjectIntoCustomFeature(jSONArray.optJSONObject(i)));
                i++;
            }
        } else if (objOpt instanceof JSONObject) {
            addCustomFeature(CustomFeature.parseJSONObjectIntoCustomFeature((JSONObject) objOpt));
        }
    }
}
