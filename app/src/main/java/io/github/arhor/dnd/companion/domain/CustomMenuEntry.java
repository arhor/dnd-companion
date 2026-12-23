package io.github.arhor.dnd.companion.domain;

import android.util.Log;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class CustomMenuEntry {
    public String name = "";
    public String displayName = "";
    public String menuName = "";
    public CustomAndCondition prerequisites = new CustomAndCondition();
    public boolean hideIfNotEligible = false;
    public CustomString previewText = new CustomString();
    public List<CustomFeature> features = new ArrayList<>();
    public List<CustomFeature> replacementActions = new ArrayList<>();

    public static CustomMenuEntry parseJSONObjectIntoCustomMenuEntry(JSONObject jSONObject) {
        CustomString objectIntoCustomString;
        CustomMenuEntry customMenuEntry = new CustomMenuEntry();
        customMenuEntry.name = jSONObject.optString(CustomFeature.NAME);
        customMenuEntry.displayName = jSONObject.optString("displayname");
        customMenuEntry.menuName = jSONObject.optString("menuname");
        if (customMenuEntry.name.isEmpty()) {
            Log.i("Parse Custom Feature", "NULL (No Name): " + jSONObject);
            return null;
        }
        Object objOpt = jSONObject.opt("previewtext");
        if (objOpt != null && (objectIntoCustomString = CustomString.parseObjectIntoCustomString(objOpt)) != null) {
            customMenuEntry.previewText = objectIntoCustomString;
        }
        Object objOpt2 = jSONObject.opt("prerequisites");
        if (objOpt2 != null) {
            customMenuEntry.prerequisites = CustomAndCondition.parseObjectIntoCustomAndCondition(objOpt2);
        }
        customMenuEntry.hideIfNotEligible = jSONObject.optBoolean("hideifprerequisitesnotmet");
        Object objOpt3 = jSONObject.opt("effects");
        if (objOpt3 instanceof JSONArray jSONArray) {
            for (int i = 0; i < jSONArray.length(); i++) {
                customMenuEntry.addFeature(CustomFeature.parseJSONObjectIntoCustomFeature(jSONArray.optJSONObject(i)));
            }
        } else if (objOpt3 instanceof JSONObject) {
            customMenuEntry.addFeature(CustomFeature.parseJSONObjectIntoCustomFeature((JSONObject) objOpt3));
        }
        Object objOpt4 = jSONObject.opt("replacementeffects");
        if (objOpt4 instanceof JSONArray jSONArray2) {
            for (int i = 0; i < jSONArray2.length(); i++) {
                customMenuEntry.addReplacementFeature(CustomFeature.parseJSONObjectIntoCustomFeature(jSONArray2.optJSONObject(i)));
            }
        } else if (objOpt4 instanceof JSONObject) {
            customMenuEntry.addReplacementFeature(CustomFeature.parseJSONObjectIntoCustomFeature((JSONObject) objOpt4));
        }
        return customMenuEntry;
    }

    public JSONObject getCustomMenuEntryAsJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(CustomFeature.NAME, this.name);
            if (!this.displayName.isEmpty()) {
                jSONObject.put("displayname", this.displayName);
            }
            if (!this.menuName.isEmpty()) {
                jSONObject.put("menuname", this.menuName);
            }
            if (!this.previewText.isEmpty()) {
                jSONObject.put("previewtext", this.previewText.getCustomFeatureAsObject());
            }
            if (!this.prerequisites.conditions.isEmpty()) {
                jSONObject.put("prerequisites", this.prerequisites.getConditionsAsJSONArray());
            }
            if (this.hideIfNotEligible) {
                jSONObject.put("hideifprerequisitesnotmet", "true");
            }
            if (!this.features.isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                for (CustomFeature feature : this.features) {
                    jSONArray.put(feature.getCustomFeatureAsJSON());
                }
                jSONObject.put("effects", jSONArray);
            }
            if (!this.replacementActions.isEmpty()) {
                JSONArray jSONArray2 = new JSONArray();
                for (CustomFeature feature : this.replacementActions) {
                    jSONArray2.put(feature.getCustomFeatureAsJSON());
                }
                jSONObject.put("replacementeffects", jSONArray2);
            }
            return jSONObject;
        } catch (JSONException e) {
            Log.w(getClass().getSimpleName(), e);
            return jSONObject;
        }
    }

    public String getName() {
        if (this.displayName.isEmpty()) {
            return this.name;
        }
        return this.displayName;
    }

    public void addFeature(CustomFeature customFeature) {
        if (customFeature != null) {
            this.features.add(customFeature);
        }
    }

    public void addReplacementFeature(CustomFeature customFeature) {
        if (customFeature != null) {
            this.replacementActions.add(customFeature);
        }
    }
}
