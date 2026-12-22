package io.github.arhor.dnd.companion.domain;

import android.util.Log;

import org.json.JSONException;
import org.json.JSONObject;

public class CustomSubRace extends CustomRace implements Comparable<CustomRace> {
    String race = "";
    boolean useRaceName = false;

    @Override
    public int compareTo(CustomRace customRace) {
        if (!(customRace instanceof CustomSubRace)) {
            return 0;
        }
        if (this.name.equalsIgnoreCase(this.race)) {
            return -1;
        }
        if (customRace.name.equalsIgnoreCase(((CustomSubRace) customRace).race)) {
            return 1;
        }
        return getName().compareTo(customRace.getName());
    }

    public void importCustomSubRaceAsJSONObject(JSONObject jSONObject) throws JSONException {
        this.race = jSONObject.getString("race");
        this.useRaceName = jSONObject.optBoolean("useracename", false);
        super.importCustomRaceAsJSONObject(jSONObject);
    }

    public JSONObject getCustomSubRaceAsJSON() {
        JSONObject customRaceAsJSON = getCustomRaceAsJSON();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(NAME, customRaceAsJSON.get(NAME));
            if (customRaceAsJSON.has("displayname")) {
                jSONObject.put("displayname", customRaceAsJSON.get("displayname"));
            }
            jSONObject.put("race", this.race);
            if (this.useRaceName) {
                jSONObject.put("useracename", "true");
            }
            String[] strArr = {"abilityscorebonuses", "speed", "languages", "features", "level"};
            for (int i = 0; i < 5; i++) {
                if (customRaceAsJSON.has(strArr[i])) {
                    String str = strArr[i];
                    jSONObject.put(str, customRaceAsJSON.get(str));
                }
            }
        } catch (JSONException e) {
            Log.w(getClass().getSimpleName(), e);
        }
        return jSONObject;
    }
}
