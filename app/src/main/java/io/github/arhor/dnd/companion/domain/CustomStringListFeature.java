package io.github.arhor.dnd.companion.domain;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class CustomStringListFeature extends CustomFeature {
    List<String> stringList = new ArrayList();

    @Override // io.github.arhor.dnd.companion.domain.CustomFeature
    public JSONObject getCustomFeatureAsJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < this.stringList.size(); i++) {
                jSONArray.put(this.stringList.get(i));
            }
            if (jSONArray.length() > 0) {
                jSONObject.put(this.name, jSONArray);
            }
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    @Override // io.github.arhor.dnd.companion.domain.CustomFeature
    public boolean performFeatureChange(CustomManager customManager) {
        if (this.name.equalsIgnoreCase("addweaponproficiencies")) {
            customManager.getCharacter().addWeaponProficiencies(this.stringList);
            return true;
        }
        if (this.name.equalsIgnoreCase("addarmorproficiencies")) {
            customManager.getCharacter().addArmorProficiencies(this.stringList);
            return true;
        }
        if (this.name.equalsIgnoreCase("addtoolproficiencies")) {
            customManager.getCharacter().addToolProficiencies(this.stringList);
            return true;
        }
        if (!this.name.equalsIgnoreCase("addlanguagesknown")) {
            return true;
        }
        customManager.getCharacter().addLanguagesKnown(this.stringList);
        return true;
    }
}
