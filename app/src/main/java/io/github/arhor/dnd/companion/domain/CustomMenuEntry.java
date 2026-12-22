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
    public List<CustomFeature> features = new ArrayList();
    public List<CustomFeature> replacementActions = new ArrayList();

    public static CustomMenuEntry parseJSONObjectIntoCustomMenuEntry(JSONObject jSONObject) {
        CustomAndCondition objectIntoCustomAndCondition;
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
        if (objOpt2 != null && (objectIntoCustomAndCondition = CustomAndCondition.parseObjectIntoCustomAndCondition(objOpt2)) != null) {
            customMenuEntry.prerequisites = objectIntoCustomAndCondition;
        }
        customMenuEntry.hideIfNotEligible = jSONObject.optBoolean("hideifprerequisitesnotmet");
        Object objOpt3 = jSONObject.opt("effects");
        int i = 0;
        if (objOpt3 instanceof JSONArray jSONArray) {
            int i2 = 0;
            while (true) {
                if (i2 >= jSONArray.length()) {
                    break;
                }
                customMenuEntry.addFeature(CustomFeature.parseJSONObjectIntoCustomFeature(jSONArray.optJSONObject(i2)));
                i2++;
            }
        } else if (objOpt3 instanceof JSONObject) {
            customMenuEntry.addFeature(CustomFeature.parseJSONObjectIntoCustomFeature((JSONObject) objOpt3));
        }
        Object objOpt4 = jSONObject.opt("replacementeffects");
        if (objOpt4 instanceof JSONArray jSONArray2) {
            while (true) {
                if (i >= jSONArray2.length()) {
                    break;
                }
                customMenuEntry.addReplacementFeature(CustomFeature.parseJSONObjectIntoCustomFeature(jSONArray2.optJSONObject(i)));
                i++;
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
            if (this.prerequisites.conditions.size() > 0) {
                jSONObject.put("prerequisites", this.prerequisites.getConditionsAsJSONArray());
            }
            if (this.hideIfNotEligible) {
                jSONObject.put("hideifprerequisitesnotmet", "true");
            }
            if (this.features.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < this.features.size(); i++) {
                    jSONArray.put(this.features.get(i).getCustomFeatureAsJSON());
                }
                jSONObject.put("effects", jSONArray);
            }
            if (this.replacementActions.size() > 0) {
                JSONArray jSONArray2 = new JSONArray();
                for (int i2 = 0; i2 < this.replacementActions.size(); i2++) {
                    jSONArray2.put(this.replacementActions.get(i2).getCustomFeatureAsJSON());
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
