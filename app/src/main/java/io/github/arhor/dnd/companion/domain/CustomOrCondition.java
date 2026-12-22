package io.github.arhor.dnd.companion.domain;

import org.json.JSONObject;

public class CustomOrCondition extends CustomAndCondition {
    public CustomOrCondition() {
    }

    public CustomOrCondition(CustomAndCondition customAndCondition) {
        super(customAndCondition);
    }

    public CustomOrCondition(CustomOrCondition customOrCondition) {
        super(customOrCondition);
    }

    @Override
    // io.github.arhor.dnd.companion.domain.CustomAndCondition, io.github.arhor.dnd.companion.domain.CustomCondition
    public boolean areConditionsMet(CustomManager customManager) {
        boolean z = true;
        int i = 0;
        while (i < this.conditions.size()) {
            if (this.conditions.get(i).areConditionsMet(customManager)) {
                return true;
            }
            i++;
            z = false;
        }
        return z;
    }

    @Override
    // io.github.arhor.dnd.companion.domain.CustomAndCondition, io.github.arhor.dnd.companion.domain.CustomCondition, io.github.arhor.dnd.companion.domain.CustomFeature
    public JSONObject getCustomFeatureAsJSON() {
        return getNamedJSONObject("or");
    }
}
