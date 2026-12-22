package io.github.arhor.dnd.companion.domain;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class CustomSkillMenu extends CustomFeature {
    public List<String> skills = new ArrayList<>();
    public CustomConditionValue selections = new CustomConditionValue();
    public boolean doubleProficiency = false;

    public static CustomSkillMenu parseJSONObjectIntoCustomSkillMenu(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        CustomSkillMenu customSkillMenu = new CustomSkillMenu();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("skills");
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            Object objOpt = jSONArrayOptJSONArray.opt(i);
            if (objOpt instanceof String) {
                customSkillMenu.skills.add((String) objOpt);
            }
        }
        Object objOpt2 = jSONObject.opt("title");
        if (objOpt2 instanceof String) {
            customSkillMenu.text = (String) objOpt2;
        }
        CustomConditionValue objectIntoCustomConditionValue = CustomConditionValue.parseObjectIntoCustomConditionValue(jSONObject.opt("selections"));
        if (objectIntoCustomConditionValue == null) {
            return null;
        }
        customSkillMenu.selections = objectIntoCustomConditionValue;
        customSkillMenu.doubleProficiency = jSONObject.optBoolean("doubleproficiency", false);
        return customSkillMenu;
    }

    @Override // io.github.arhor.dnd.companion.domain.CustomFeature
    public JSONObject getCustomFeatureAsJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (this.skills.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < this.skills.size(); i++) {
                    jSONArray.put(this.skills.get(i));
                }
                jSONObject2.put("skills", jSONArray);
            }
            jSONObject2.put("selections", this.selections.getCustomFeatureAsObject());
            if (this.doubleProficiency) {
                jSONObject2.put("doubleproficiency", "true");
            }
            if (!this.text.isEmpty()) {
                jSONObject2.put("title", this.text);
            }
            jSONObject.put("skillmenu", jSONObject2);
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    @Override // io.github.arhor.dnd.companion.domain.CustomFeature
    public boolean performFeatureChange(CustomManager customManager) {
        return customManager.showSkillMenu(this);
    }
}
