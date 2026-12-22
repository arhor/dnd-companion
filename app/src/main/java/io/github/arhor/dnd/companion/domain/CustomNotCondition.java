package io.github.arhor.dnd.companion.domain;

import android.util.Log;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class CustomNotCondition extends CustomCondition {
    CustomCondition condition;

    public CustomNotCondition() {
        this.condition = new CustomCondition();
    }

    public CustomNotCondition(CustomCondition customCondition) {
        this.condition = customCondition;
    }

    @Override // io.github.arhor.dnd.companion.domain.CustomCondition
    public boolean areConditionsMet(CustomManager customManager) {
        return !this.condition.areConditionsMet(customManager);
    }

    @Override
    // io.github.arhor.dnd.companion.domain.CustomCondition, io.github.arhor.dnd.companion.domain.CustomFeature
    public JSONObject getCustomFeatureAsJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            CustomCondition customCondition = this.condition;
            if (customCondition instanceof CustomAndCondition) {
                jSONArray = ((CustomAndCondition) customCondition).getConditionsAsJSONArray();
            } else {
                jSONArray.put(customCondition.getCustomFeatureAsObject());
            }
            jSONObject.put("not", jSONArray);
            return jSONObject;
        } catch (JSONException e) {
            Log.w(getClass().getSimpleName(), e);
            return jSONObject;
        }
    }
}
