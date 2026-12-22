package io.github.arhor.dnd.companion.domain;

import android.util.Log;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class CustomComplexString extends CustomString {
    List<CustomString> stringList = new ArrayList();

    public static CustomComplexString parseObjectIntoCustomComplexString(Object obj) {
        CustomComplexString customComplexString = new CustomComplexString();
        if ((obj instanceof String) || (obj instanceof JSONObject)) {
            customComplexString.addCustomString(CustomString.parseObjectIntoCustomString(obj));
        } else if (obj instanceof JSONArray jSONArray) {
            int i = 0;
            while (true) {
                if (i >= jSONArray.length()) {
                    break;
                }
                customComplexString.addCustomString(CustomString.parseObjectIntoCustomString(jSONArray.opt(i)));
                i++;
            }
        }
        if (customComplexString.stringList.size() > 0) {
            return customComplexString;
        }
        Log.i("Parse Complex String", "NULL");
        return null;
    }

    @Override
    // io.github.arhor.dnd.companion.domain.CustomString, io.github.arhor.dnd.companion.domain.CustomFeature
    public JSONObject getCustomFeatureAsJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < this.stringList.size(); i++) {
                jSONArray.put(this.stringList.get(i).getCustomFeatureAsObject());
            }
            jSONObject.put("combinestrings", jSONArray);
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    @Override // io.github.arhor.dnd.companion.domain.CustomString
    public String getString(CustomManager customManager) {
        String str = "";
        for (int i = 0; i < this.stringList.size(); i++) {
            str = str + this.stringList.get(i).getString(customManager);
        }
        return str;
    }

    public void addString(String str) {
        addCustomString(CustomString.parseObjectIntoCustomString(str));
    }

    public void addCustomString(CustomString customString) {
        if (customString != null) {
            this.stringList.add(customString);
        }
    }

    @Override // io.github.arhor.dnd.companion.domain.CustomString
    public boolean isEmpty() {
        return this.stringList.size() == 0;
    }
}
