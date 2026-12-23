package io.github.arhor.dnd.companion.domain;

import org.json.JSONObject;

public class CustomOrCondition extends CustomAndCondition {

    public CustomOrCondition(CustomAndCondition customAndCondition) {
        super(customAndCondition);
    }

    @Override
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
    public JSONObject getCustomFeatureAsJSON() {
        return getNamedJSONObject("or");
    }
}
