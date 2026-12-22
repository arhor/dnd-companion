package io.github.arhor.dnd.companion.domain;

import android.util.Log;

import org.json.JSONException;
import org.json.JSONObject;

public class CustomCompoundFeature extends CustomFeature {
    CustomString complexString = new CustomString();

    public static CustomCompoundFeature parseObjectIntoCustomCompoundFeature(String str, Object obj) {
        CustomCompoundFeature customCompoundFeature = new CustomCompoundFeature();
        customCompoundFeature.name = str;
        CustomString objectIntoCustomString = CustomString.parseObjectIntoCustomString(obj);
        customCompoundFeature.complexString = objectIntoCustomString;
        if (objectIntoCustomString != null) {
            return customCompoundFeature;
        }
        Log.i("Parse Compound Feature", "NULL: " + str);
        if (obj == null) {
            return null;
        }
        Log.i("Compound", obj.toString());
        return null;
    }

    @Override // io.github.arhor.dnd.companion.domain.CustomFeature
    public JSONObject getCustomFeatureAsJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!this.name.equalsIgnoreCase("storestring") && !this.name.equalsIgnoreCase("appendstoredstring")) {
                jSONObject.put(this.name, this.complexString.getCustomFeatureAsObject());
                return jSONObject;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(NAME, this.text);
            jSONObject2.put("text", this.complexString.getCustomFeatureAsObject());
            jSONObject.put(this.name, jSONObject2);
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    @Override // io.github.arhor.dnd.companion.domain.CustomFeature
    public boolean performFeatureChange(CustomManager customManager) {
        if (this.name.equalsIgnoreCase("featuretext")) {
            customManager.getCharacter().noteList.appendNote(0, this.complexString.getString(customManager) + '\n');
        } else if (this.name.equalsIgnoreCase("featuretextwithbullet")) {
            customManager.getCharacter().noteList.appendNote(0, "• " + this.complexString.getString(customManager) + '\n');
        } else if (this.name.equalsIgnoreCase("armorproficiencytext")) {
            customManager.getCharacter().noteList.appendNote(1, this.complexString.getString(customManager) + '\n');
        } else if (this.name.equalsIgnoreCase("weaponproficiencytext")) {
            customManager.getCharacter().noteList.appendNote(2, this.complexString.getString(customManager) + '\n');
        } else if (this.name.equalsIgnoreCase("toolproficiencytext")) {
            customManager.getCharacter().noteList.appendNote(3, this.complexString.getString(customManager) + '\n');
        } else if (this.name.equalsIgnoreCase("languagesknowntext")) {
            customManager.getCharacter().noteList.appendNote(4, this.complexString.getString(customManager) + '\n');
        } else if (this.name.equalsIgnoreCase("storestring")) {
            customManager.getCharacter().setOrAppendStoredString(true, this.text, this.complexString.getString(customManager));
        } else if (this.name.equalsIgnoreCase("appendstoredstring")) {
            customManager.getCharacter().setOrAppendStoredString(false, this.text, this.complexString.getString(customManager));
        }
        return true;
    }
}
