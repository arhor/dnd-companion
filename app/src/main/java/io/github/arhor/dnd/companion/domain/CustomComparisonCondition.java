package io.github.arhor.dnd.companion.domain;

import android.util.Log;

import org.json.JSONException;
import org.json.JSONObject;

public class CustomComparisonCondition extends CustomCondition {
    CustomConditionValue first = new CustomConditionValue();
    CustomConditionValue second = new CustomConditionValue();

    public static CustomComparisonCondition parseJSONObjectIntoCustomComparisonCondition(String str, JSONObject jSONObject) {
        Object objOpt = jSONObject.opt("first");
        Object objOpt2 = jSONObject.opt("second");
        if (objOpt != null && objOpt2 != null) {
            CustomComparisonCondition customComparisonCondition = new CustomComparisonCondition();
            customComparisonCondition.name = str;
            customComparisonCondition.first = CustomConditionValue.parseObjectIntoCustomConditionValue(objOpt);
            CustomConditionValue objectIntoCustomConditionValue = CustomConditionValue.parseObjectIntoCustomConditionValue(objOpt2);
            customComparisonCondition.second = objectIntoCustomConditionValue;
            if (customComparisonCondition.first != null && objectIntoCustomConditionValue != null) {
                return customComparisonCondition;
            }
        }
        Log.i("Parse Compare Cond", "NULL: " + jSONObject);
        return null;
    }

    @Override // io.github.arhor.dnd.companion.domain.CustomCondition
    public boolean areConditionsMet(CustomManager customManager) {
        if (this.name.equalsIgnoreCase("equal")) {
            return this.first.getIntValue(customManager) == this.second.getIntValue(customManager);
        }
        if (this.name.equalsIgnoreCase("greaterthan")) {
            return this.first.getIntValue(customManager) > this.second.getIntValue(customManager);
        }
        if (this.name.equalsIgnoreCase("greaterthanorequal")) {
            return this.first.getIntValue(customManager) >= this.second.getIntValue(customManager);
        }
        if (this.name.equalsIgnoreCase("lessthan")) {
            return this.first.getIntValue(customManager) < this.second.getIntValue(customManager);
        }
        return this.name.equalsIgnoreCase("lessthanorequal") && this.first.getIntValue(customManager) <= this.second.getIntValue(customManager);
    }

    @Override
    // io.github.arhor.dnd.companion.domain.CustomCondition, io.github.arhor.dnd.companion.domain.CustomFeature
    public JSONObject getCustomFeatureAsJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("first", this.first.getCustomFeatureAsObject());
            jSONObject2.put("second", this.second.getCustomFeatureAsObject());
            jSONObject.put(this.name, jSONObject2);
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }
}
