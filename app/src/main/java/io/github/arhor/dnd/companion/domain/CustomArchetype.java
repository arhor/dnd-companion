package io.github.arhor.dnd.companion.domain;

import android.util.Log;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class CustomArchetype extends CustomClass {
    public String className = "";
    public String previewText = "";

    @Override
    // io.github.arhor.dnd.companion.domain.CustomClass, java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(CustomClass customClass) {
        return super.compareTo(customClass);
    }

    public boolean importCustomArchetypeAsJSONObject(JSONObject jSONObject) throws JSONException {
        try {
            this.className = jSONObject.optString("class");
            this.previewText = jSONObject.optString("previewtext");
            return super.importCustomClassAsJSONObject(jSONObject);
        } catch (JSONException e) {
            Log.i("JSON", "Class Exception");
            throw e;
        }
    }

    public JSONObject getCustomArchetypeAsJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(CustomClass.NAME, this.name);
            if (!this.displayName.isEmpty()) {
                jSONObject.put("displayname", this.displayName);
            }
            jSONObject.put("class", this.className);
            if (!this.previewText.isEmpty()) {
                jSONObject.put("previewtext", this.previewText);
            }
            jSONObject.put("hitdie", Integer.toString(this.hitDie));
            if (this.spellProgression >= 0 && this.spellProgression < 4) {
                jSONObject.put("spellprogression", castStrings[this.spellProgression]);
            }
            if (this.spellcastingAbility >= 0 && this.spellcastingAbility < 6) {
                jSONObject.put("spellcastingability", abilityStrings[this.spellcastingAbility]);
            }
            if (this.levels.size() > 0) {
                JSONObject jSONObject2 = new JSONObject();
                JSONArray jSONArray = null;
                for (int i = 0; i < this.levels.size(); i++) {
                    if (this.levels.get(i).level == -1) {
                        jSONArray = new JSONArray();
                        for (int i2 = 0; i2 < this.levels.get(i).features.size(); i2++) {
                            jSONArray.put(this.levels.get(i).features.get(i2).getCustomFeatureAsJSON());
                        }
                    } else {
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i3 = 0; i3 < this.levels.get(i).features.size(); i3++) {
                            jSONArray2.put(this.levels.get(i).features.get(i3).getCustomFeatureAsJSON());
                        }
                        jSONObject2.put(Integer.toString(this.levels.get(i).level), jSONArray2);
                    }
                }
                if (jSONArray != null) {
                    jSONObject2.put("all", jSONArray);
                }
                if (jSONObject2.length() > 0) {
                    jSONObject.put("level", jSONObject2);
                }
            }
            return jSONObject;
        } catch (JSONException e) {
            Log.w(getClass().getSimpleName(), e);
            return jSONObject;
        }
    }
}
