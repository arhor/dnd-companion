package io.github.arhor.dnd.companion.domain;

import android.util.Log;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class CustomMenu extends CustomFeature {
    public List<CustomMenuEntry> entries = new ArrayList<>();
    public int selections = 0;
    public int maxSelections = 0;
    public int replacements = 0;
    public boolean singleSelection = false;
    public boolean hidePreviewText = false;
    public boolean advancedFeatures = false;
    public boolean useEntryPreviewText = false;
    public boolean useBullet = false;
    public boolean prefixWithEntryName = false;
    public String prefixSeperator = "";
    public boolean removeFeatureTextIfReplaced = false;
    public boolean sharedClassFeatureMenu = false;
    public List<CustomCompoundFeature> storeString = new ArrayList<>();
    public List<CustomFeature> effects = new ArrayList<>();

    public static CustomMenu parseJSONObjectIntoCustomMenu(JSONObject jSONObject) {
        Object objOpt;
        CustomCompoundFeature objectIntoCustomCompoundFeature;
        Object objOpt2;
        CustomCompoundFeature objectIntoCustomCompoundFeature2;
        CustomMenu customMenu = new CustomMenu();
        customMenu.name = jSONObject.optString(NAME, "");
        String strOptString = jSONObject.optString("title");
        if (!strOptString.isEmpty()) {
            customMenu.text = strOptString;
        }
        customMenu.selections = jSONObject.optInt("selections");
        customMenu.replacements = jSONObject.optInt("replace", 0);
        customMenu.singleSelection = jSONObject.optBoolean("singleselectionmenu");
        customMenu.hidePreviewText = jSONObject.optBoolean("hidepreviewtext");
        Object objOpt3 = jSONObject.opt("storestring");
        if (objOpt3 instanceof JSONObject jSONObject2) {
            String strOptString2 = jSONObject2.optString(NAME);
            if (!strOptString2.isEmpty() && (objOpt2 = jSONObject2.opt("text")) != null && (objectIntoCustomCompoundFeature2 = CustomCompoundFeature.parseObjectIntoCustomCompoundFeature("storestring", objOpt2)) != null) {
                objectIntoCustomCompoundFeature2.text = strOptString2;
                customMenu.storeString.add(objectIntoCustomCompoundFeature2);
            }
        } else if (objOpt3 instanceof JSONArray jSONArray) {
            int i = 0;
            while (true) {
                if (i >= jSONArray.length()) {
                    break;
                }
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString3 = jSONObjectOptJSONObject.optString(NAME);
                    if (!strOptString3.isEmpty() && (objOpt = jSONObjectOptJSONObject.opt("text")) != null && (objectIntoCustomCompoundFeature = CustomCompoundFeature.parseObjectIntoCustomCompoundFeature("storestring", objOpt)) != null) {
                        objectIntoCustomCompoundFeature.text = strOptString3;
                        customMenu.storeString.add(objectIntoCustomCompoundFeature);
                    }
                }
                i++;
            }
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("advancedfeaturetext");
        if (jSONObjectOptJSONObject2 != null) {
            customMenu.advancedFeatures = true;
            customMenu.useEntryPreviewText = jSONObjectOptJSONObject2.optBoolean("useentrypreviewtext", false);
            customMenu.useBullet = jSONObjectOptJSONObject2.optBoolean("usebullet", false);
            customMenu.prefixWithEntryName = jSONObjectOptJSONObject2.optBoolean("prefixwithentryname", false);
            String strOptString4 = jSONObjectOptJSONObject2.optString("prefixseperator");
            if (strOptString4.equals("")) {
                strOptString4 = jSONObjectOptJSONObject2.optString("prefixseparator");
            }
            customMenu.prefixSeperator = strOptString4;
            customMenu.removeFeatureTextIfReplaced = jSONObjectOptJSONObject2.optBoolean("removefeaturetextifreplaced", false);
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("entries");
        if (jSONArrayOptJSONArray != null) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                customMenu.addEntry(CustomMenuEntry.parseJSONObjectIntoCustomMenuEntry(jSONArrayOptJSONArray.optJSONObject(i2)));
            }
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("effects");
        if (jSONArrayOptJSONArray2 != null) {
            for (int i3 = 0; i3 < jSONArrayOptJSONArray2.length(); i3++) {
                customMenu.addEffect(CustomFeature.parseJSONObjectIntoCustomFeature(jSONArrayOptJSONArray2.optJSONObject(i3)));
            }
        }
        if (customMenu.entries.size() > 0) {
            return customMenu;
        }
        Log.i("Parse Custom Menu", "NULL: " + jSONObject);
        return null;
    }

    public JSONObject getMenuAsJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!this.name.isEmpty()) {
                jSONObject.put(NAME, this.name);
            }
            if (!this.text.isEmpty()) {
                jSONObject.put("title", this.text);
            }
            int i = this.selections;
            if (i > 0) {
                jSONObject.put("selections", Integer.toString(i));
            }
            int i2 = this.replacements;
            if (i2 > 0) {
                jSONObject.put("replace", Integer.toString(i2));
            }
            if (this.singleSelection) {
                jSONObject.put("singleselectionmenu", "true");
            }
            if (this.hidePreviewText) {
                jSONObject.put("hidepreviewtext", "true");
            }
            if (this.storeString.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                for (int i3 = 0; i3 < this.storeString.size(); i3++) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(NAME, this.storeString.get(i3).text);
                    jSONObject2.put("text", this.storeString.get(i3).complexString.getCustomFeatureAsObject());
                    jSONArray.put(jSONObject2);
                }
                jSONObject.put("storestring", jSONArray);
            }
            if (this.advancedFeatures) {
                JSONObject jSONObject3 = new JSONObject();
                if (this.useEntryPreviewText) {
                    jSONObject3.put("useentrypreviewtext", "true");
                }
                if (this.useBullet) {
                    jSONObject3.put("usebullet", "true");
                }
                if (this.prefixWithEntryName) {
                    jSONObject3.put("prefixwithentryname", "true");
                }
                if (!this.prefixSeperator.isEmpty()) {
                    jSONObject3.put("prefixseparator", this.prefixSeperator);
                }
                if (this.removeFeatureTextIfReplaced) {
                    jSONObject3.put("removefeaturetextifreplaced", "true");
                }
                jSONObject.put("advancedfeaturetext", jSONObject3);
            }
            if (this.entries.size() > 0) {
                JSONArray jSONArray2 = new JSONArray();
                for (int i4 = 0; i4 < this.entries.size(); i4++) {
                    jSONArray2.put(this.entries.get(i4).getCustomMenuEntryAsJSON());
                }
                jSONObject.put("entries", jSONArray2);
            }
            if (this.effects.size() > 0) {
                JSONArray jSONArray3 = new JSONArray();
                for (int i5 = 0; i5 < this.effects.size(); i5++) {
                    jSONArray3.put(this.effects.get(i5).getCustomFeatureAsJSON());
                }
                jSONObject.put("effects", jSONArray3);
            }
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    @Override // io.github.arhor.dnd.companion.domain.CustomFeature
    public JSONObject getCustomFeatureAsJSON() {
        JSONObject menuAsJSON = getMenuAsJSON();
        if (this.sharedClassFeatureMenu) {
            return menuAsJSON;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("menu", menuAsJSON);
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    public void addEntry(CustomMenuEntry customMenuEntry) {
        if (customMenuEntry != null) {
            this.entries.add(customMenuEntry);
        }
    }

    public void addEffect(CustomFeature customFeature) {
        if (customFeature != null) {
            this.effects.add(customFeature);
        }
    }

    @Override // io.github.arhor.dnd.companion.domain.CustomFeature
    public boolean performFeatureChange(CustomManager customManager) {
        return customManager.showCustomMenu(this);
    }

    public CustomMenuEntry getMenuEntryByName(String str) {
        for (int i = 0; i < this.entries.size(); i++) {
            if (this.entries.get(i).name.equalsIgnoreCase(str)) {
                return this.entries.get(i);
            }
        }
        return null;
    }
}
