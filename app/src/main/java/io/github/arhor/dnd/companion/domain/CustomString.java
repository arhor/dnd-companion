package io.github.arhor.dnd.companion.domain;

import android.util.Log;

import org.json.JSONException;
import org.json.JSONObject;

public class CustomString extends CustomFeature {
    public CustomString() {
    }

    public CustomString(String str, String str2) {
        super(str, str2);
    }

    public static CustomString parseObjectIntoCustomString(Object obj) {
        if (obj instanceof String) {
            return new CustomString("string", (String) obj);
        }
        if (obj instanceof JSONObject jSONObject) {
            String strOptString = jSONObject.optString("string");
            if (!strOptString.isEmpty()) {
                return parseObjectIntoCustomString(strOptString);
            }
            Object objOpt = jSONObject.opt(VALUE);
            if (objOpt != null) {
                return CustomStringValue.parseObjectIntoCustomStringValue(objOpt);
            }
            String strOptString2 = jSONObject.optString("getstoredstring");
            if (!strOptString2.isEmpty()) {
                CustomStoredString customStoredString = new CustomStoredString();
                customStoredString.name = "getstoredstring";
                customStoredString.stored = strOptString2;
                return customStoredString;
            }
            String strOptString3 = jSONObject.optString("characterstring");
            if (!strOptString3.isEmpty()) {
                return new CustomString("characterstring", strOptString3);
            }
            Object objOpt2 = jSONObject.opt("combinestrings");
            if (objOpt2 != null) {
                return CustomComplexString.parseObjectIntoCustomComplexString(objOpt2);
            }
        }
        Log.i("Parse Custom String", "NULL");
        return null;
    }

    public Object getCustomFeatureAsObject() {
        if (this.name.equals("string")) {
            return this.text;
        }
        return getCustomFeatureAsJSON();
    }

    @Override // io.github.arhor.dnd.companion.domain.CustomFeature
    public JSONObject getCustomFeatureAsJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(this.name, this.text);
            return jSONObject;
        } catch (JSONException e) {
            Log.w(getClass().getSimpleName(), e);
            return jSONObject;
        }
    }

    public String getString(CustomManager customManager) {
        if (this.name.equalsIgnoreCase("string")) {
            return this.text;
        }
        this.name.equalsIgnoreCase("characterstring");
        return "";
    }

    public boolean isEmpty() {
        return this.name.isEmpty() && this.text.isEmpty();
    }
}
