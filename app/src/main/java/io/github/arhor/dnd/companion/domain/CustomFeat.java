package io.github.arhor.dnd.companion.domain;

import android.util.Log;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class CustomFeat extends CustomMenuEntry implements Comparable<CustomFeat> {
    boolean previewAsFeatureText = false;

    public static CustomFeat parseJSONObjectIntoCustomFeat(JSONObject jSONObject) {
        CustomAndCondition objectIntoCustomAndCondition;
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
        if (objOpt2 != null && (objectIntoCustomAndCondition = CustomAndCondition.parseObjectIntoCustomAndCondition(objOpt2)) != null) {
            customFeat.prerequisites = objectIntoCustomAndCondition;
        }
        customFeat.hideIfNotEligible = jSONObject.optBoolean("hideifprerequisitesnotmet");
        customFeat.previewAsFeatureText = jSONObject.optBoolean("usepreviewtextasfeaturetext");
        Object objOpt3 = jSONObject.opt("effects");
        if (objOpt3 instanceof JSONArray jSONArray) {
            int i = 0;
            while (true) {
                if (i >= jSONArray.length()) {
                    break;
                }
                customFeat.addFeature(CustomFeature.parseJSONObjectIntoCustomFeature(jSONArray.optJSONObject(i)));
                i++;
            }
        } else if (objOpt3 instanceof JSONObject) {
            customFeat.addFeature(CustomFeature.parseJSONObjectIntoCustomFeature((JSONObject) objOpt3));
        }
        return customFeat;
    }

    public JSONObject getCustomFeatAsJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(CustomFeature.NAME, this.name);
            if (!this.displayName.isEmpty()) {
                jSONObject.put("displayname", this.displayName);
            }
            if (!this.previewText.isEmpty()) {
                jSONObject.put("previewtext", this.previewText.getCustomFeatureAsObject());
            }
            if (this.prerequisites.conditions.size() > 0) {
                jSONObject.put("prerequisites", this.prerequisites.getConditionsAsJSONArray());
            }
            if (this.hideIfNotEligible) {
                jSONObject.put("hideifprerequisitesnotmet", "true");
            }
            if (this.previewAsFeatureText) {
                jSONObject.put("usepreviewtextasfeaturetext", "true");
            }
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < this.features.size(); i++) {
                jSONArray.put(this.features.get(i).getCustomFeatureAsJSON());
            }
            if (jSONArray.length() > 0) {
                jSONObject.put("effects", jSONArray);
            }
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(CustomFeat customFeat) {
        if (customFeat == null) {
            return 0;
        }
        return this.name.compareTo(customFeat.name);
    }
}
