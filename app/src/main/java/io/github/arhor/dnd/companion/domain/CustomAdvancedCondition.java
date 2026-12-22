package io.github.arhor.dnd.companion.domain;

import org.json.JSONException;
import org.json.JSONObject;

public class CustomAdvancedCondition extends CustomCondition {
    String advanced;

    public CustomAdvancedCondition() {
        this.advanced = "";
    }

    public CustomAdvancedCondition(String str, String str2, String str3) {
        super(str, str2);
        this.advanced = str3;
    }

    @Override // io.github.arhor.dnd.companion.domain.CustomCondition
    public boolean areConditionsMet(CustomManager customManager) {
        if (this.name.equalsIgnoreCase("archetype")) {
            if (this.advanced.isEmpty()) {
                return customManager.getCharacter().isArchetype(this.text);
            }
            return customManager.getCharacter().isArchetype(this.text, this.advanced);
        }
        if (!this.name.equalsIgnoreCase("classfeature")) {
            return true;
        }
        if (this.advanced.isEmpty()) {
            return customManager.getCharacter().hasClassFeature(this.text);
        }
        return customManager.getCharacter().hasClassFeature(this.text);
    }

    @Override
    // io.github.arhor.dnd.companion.domain.CustomCondition, io.github.arhor.dnd.companion.domain.CustomFeature
    public JSONObject getCustomFeatureAsJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(NAME, this.text);
            jSONObject2.put("class", this.advanced);
            jSONObject.put(this.name, jSONObject2);
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }
}
