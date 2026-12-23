package io.github.arhor.dnd.companion.domain;

import android.util.Log;

import org.json.JSONArray;
import org.json.JSONObject;

public class CustomFeat extends CustomMenuEntry implements Comparable<CustomFeat> {
    boolean previewAsFeatureText = false;

    public static CustomFeat parseJSONObjectIntoCustomFeat(JSONObject jSONObject) {
        CustomString objectIntoCustomString;
        CustomFeat customFeat = new CustomFeat();
        customFeat.name = jSONObject.optString(CustomFeature.NAME);
        customFeat.displayName = jSONObject.optString("displayname");
        if (customFeat.name.isEmpty()) {
            Log.i("Parse Custom Feature", "NULL (No Name): " + jSONObject);
            return null;
        }
        Object objOpt = jSONObject.opt("previewtext");
        if (objOpt != null && (objectIntoCustomString = CustomString.parseObjectIntoCustomString(objOpt)) != null) {
            customFeat.previewText = objectIntoCustomString;
        }
        Object objOpt2 = jSONObject.opt("prerequisites");
        if (objOpt2 != null) {
            customFeat.prerequisites = CustomAndCondition.parseObjectIntoCustomAndCondition(objOpt2);
        }
        customFeat.hideIfNotEligible = jSONObject.optBoolean("hideifprerequisitesnotmet");
        customFeat.previewAsFeatureText = jSONObject.optBoolean("usepreviewtextasfeaturetext");
        Object objOpt3 = jSONObject.opt("effects");
        if (objOpt3 instanceof JSONArray jSONArray) {
            int i = 0;
            while (i < jSONArray.length()) {
                customFeat.addFeature(CustomFeature.parseJSONObjectIntoCustomFeature(jSONArray.optJSONObject(i)));
                i++;
            }
        } else if (objOpt3 instanceof JSONObject) {
            customFeat.addFeature(CustomFeature.parseJSONObjectIntoCustomFeature((JSONObject) objOpt3));
        }
        return customFeat;
    }

    @Override
    public int compareTo(CustomFeat other) {
        return (other != null) ? name.compareTo(other.name) : 0;
    }
}
