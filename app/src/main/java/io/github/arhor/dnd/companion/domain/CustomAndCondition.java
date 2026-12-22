package io.github.arhor.dnd.companion.domain;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class CustomAndCondition extends CustomCondition {
    List<CustomCondition> conditions;

    public CustomAndCondition() {
        this.conditions = new ArrayList();
    }

    public CustomAndCondition(CustomAndCondition customAndCondition) {
        this.name = customAndCondition.name;
        this.text = customAndCondition.text;
        this.value = customAndCondition.value;
        this.conditions = new ArrayList(customAndCondition.conditions);
    }

    public static CustomAndCondition parseObjectIntoCustomAndCondition(Object obj) {
        CustomCondition jSONObjectIntoCustomCondition;
        CustomAndCondition customAndCondition = new CustomAndCondition();
        if (obj instanceof JSONArray jSONArray) {
            for (int i = 0; i < jSONArray.length(); i++) {
                CustomCondition jSONObjectIntoCustomCondition2 = parseJSONObjectIntoCustomCondition(jSONArray.optJSONObject(i));
                if (jSONObjectIntoCustomCondition2 != null) {
                    customAndCondition.addCondition(jSONObjectIntoCustomCondition2);
                }
            }
        } else if ((obj instanceof JSONObject) && (jSONObjectIntoCustomCondition = parseJSONObjectIntoCustomCondition((JSONObject) obj)) != null) {
            customAndCondition.addCondition(jSONObjectIntoCustomCondition);
        }
        return customAndCondition;
    }

    @Override // io.github.arhor.dnd.companion.domain.CustomCondition
    public boolean areConditionsMet(CustomManager customManager) {
        for (int i = 0; i < this.conditions.size(); i++) {
            if (!this.conditions.get(i).areConditionsMet(customManager)) {
                return false;
            }
        }
        return true;
    }

    public JSONArray getConditionsAsJSONArray() {
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < this.conditions.size(); i++) {
            jSONArray.put(this.conditions.get(i).getCustomFeatureAsObject());
        }
        return jSONArray;
    }

    public JSONObject getNamedJSONObject(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(str, getConditionsAsJSONArray());
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    @Override
    // io.github.arhor.dnd.companion.domain.CustomCondition, io.github.arhor.dnd.companion.domain.CustomFeature
    public JSONObject getCustomFeatureAsJSON() {
        return getNamedJSONObject("and");
    }

    public void addCondition(CustomCondition customCondition) {
        if (customCondition != null) {
            this.conditions.add(customCondition);
        }
    }
}
