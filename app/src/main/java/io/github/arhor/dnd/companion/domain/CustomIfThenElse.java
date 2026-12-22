package io.github.arhor.dnd.companion.domain;

import android.util.Log;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class CustomIfThenElse extends CustomAndCondition {
    List<CustomFeature> thenFeatures = new ArrayList();
    List<CustomFeature> elseFeatures = new ArrayList();

    public static CustomIfThenElse parseJSONObjectIntoCustomIfThenElse(JSONObject jSONObject) {
        CustomIfThenElse customIfThenElse = new CustomIfThenElse();
        Object objOpt = jSONObject.opt("if");
        int i = 0;
        if (objOpt instanceof JSONObject) {
            CustomCondition jSONObjectIntoCustomCondition = CustomCondition.parseJSONObjectIntoCustomCondition((JSONObject) objOpt);
            if (jSONObjectIntoCustomCondition != null) {
                customIfThenElse.addIfCondition(jSONObjectIntoCustomCondition);
            }
        } else if (objOpt instanceof JSONArray jSONArray) {
            int i2 = 0;
            while (true) {
                if (i2 >= jSONArray.length()) {
                    break;
                }
                CustomCondition jSONObjectIntoCustomCondition2 = CustomCondition.parseJSONObjectIntoCustomCondition(jSONArray.optJSONObject(i2));
                if (jSONObjectIntoCustomCondition2 != null) {
                    customIfThenElse.addIfCondition(jSONObjectIntoCustomCondition2);
                }
                i2++;
            }
        }
        Object objOpt2 = jSONObject.opt("then");
        if (objOpt2 instanceof JSONObject) {
            CustomFeature jSONObjectIntoCustomFeature = CustomFeature.parseJSONObjectIntoCustomFeature((JSONObject) objOpt2);
            if (jSONObjectIntoCustomFeature != null) {
                customIfThenElse.addThenFeature(jSONObjectIntoCustomFeature);
            }
        } else if (objOpt2 instanceof JSONArray jSONArray2) {
            int i3 = 0;
            while (true) {
                if (i3 >= jSONArray2.length()) {
                    break;
                }
                CustomFeature jSONObjectIntoCustomFeature2 = CustomFeature.parseJSONObjectIntoCustomFeature(jSONArray2.optJSONObject(i3));
                if (jSONObjectIntoCustomFeature2 != null) {
                    customIfThenElse.addThenFeature(jSONObjectIntoCustomFeature2);
                }
                i3++;
            }
        }
        Object objOpt3 = jSONObject.opt("else");
        if (objOpt3 instanceof JSONObject) {
            CustomFeature jSONObjectIntoCustomFeature3 = CustomFeature.parseJSONObjectIntoCustomFeature((JSONObject) objOpt3);
            if (jSONObjectIntoCustomFeature3 != null) {
                customIfThenElse.addElseFeature(jSONObjectIntoCustomFeature3);
            }
        } else if (objOpt3 instanceof JSONArray jSONArray3) {
            while (true) {
                if (i >= jSONArray3.length()) {
                    break;
                }
                CustomFeature jSONObjectIntoCustomFeature4 = CustomFeature.parseJSONObjectIntoCustomFeature(jSONArray3.optJSONObject(i));
                if (jSONObjectIntoCustomFeature4 != null) {
                    customIfThenElse.addElseFeature(jSONObjectIntoCustomFeature4);
                }
                i++;
            }
        }
        if (customIfThenElse.conditions.size() > 0 && (customIfThenElse.thenFeatures.size() > 0 || customIfThenElse.elseFeatures.size() > 0)) {
            return customIfThenElse;
        }
        Log.i("IFTHENELSE", "FAIL");
        return null;
    }

    @Override
    // io.github.arhor.dnd.companion.domain.CustomAndCondition, io.github.arhor.dnd.companion.domain.CustomCondition, io.github.arhor.dnd.companion.domain.CustomFeature
    public JSONObject getCustomFeatureAsJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < this.conditions.size(); i++) {
                jSONArray.put(this.conditions.get(i).getCustomFeatureAsObject());
            }
            if (jSONArray.length() > 0) {
                jSONObject2.put("if", jSONArray);
            }
            JSONArray jSONArray2 = new JSONArray();
            for (int i2 = 0; i2 < this.thenFeatures.size(); i2++) {
                jSONArray2.put(this.thenFeatures.get(i2).getCustomFeatureAsJSON());
            }
            if (jSONArray2.length() > 0) {
                jSONObject2.put("then", jSONArray2);
            }
            JSONArray jSONArray3 = new JSONArray();
            for (int i3 = 0; i3 < this.elseFeatures.size(); i3++) {
                jSONArray3.put(this.elseFeatures.get(i3).getCustomFeatureAsJSON());
            }
            if (jSONArray3.length() > 0) {
                jSONObject2.put("else", jSONArray3);
            }
            jSONObject.put("ifthenelse", jSONObject2);
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    @Override // io.github.arhor.dnd.companion.domain.CustomFeature
    public boolean performFeatureChange(CustomManager customManager) {
        if (areConditionsMet(customManager)) {
            customManager.pushFeatureListToStack(this.thenFeatures);
            return true;
        }
        customManager.pushFeatureListToStack(this.elseFeatures);
        return true;
    }

    public void addIfCondition(CustomCondition customCondition) {
        addCondition(customCondition);
    }

    public void addThenFeature(CustomFeature customFeature) {
        if (customFeature != null) {
            this.thenFeatures.add(customFeature);
        }
    }

    public void addElseFeature(CustomFeature customFeature) {
        if (customFeature != null) {
            this.elseFeatures.add(customFeature);
        }
    }
}
