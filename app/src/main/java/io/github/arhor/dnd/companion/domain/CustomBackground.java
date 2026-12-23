package io.github.arhor.dnd.companion.domain;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class CustomBackground implements Comparable<CustomBackground> {
    public static final String NAME = "name";
    public static String[] coins = {"cp", "sp", "ep", "gp", "pp"};

    public int[] currency;
    public boolean defaultBackground;
    public String displayName;
    public List<String> equipment;
    public List<CustomFeature> features;
    public List<String> languages;
    public String name;
    public List<Integer> skills;
    public List<String> tools;

    public CustomBackground() {
        this.name = "";
        this.displayName = "";
        this.skills = new ArrayList<>();
        this.tools = new ArrayList<>();
        this.languages = new ArrayList<>();
        this.equipment = new ArrayList<>();
        this.currency = new int[]{0, 0, 0, 0, 0};
        this.features = new ArrayList<>();
        this.defaultBackground = false;
    }

    @Override
    public int compareTo(CustomBackground customBackground) {
        if (customBackground == null) {
            return 0;
        }
        return getName().compareTo(customBackground.getName());
    }

    public String getName() {
        if (!this.displayName.isEmpty()) {
            return this.displayName;
        }
        return this.name;
    }

    public void importCustomBackgroundAsJSONObject(JSONObject jSONObject) throws JSONException {
        this.skills = new ArrayList<>();
        this.tools = new ArrayList<>();
        this.languages = new ArrayList<>();
        this.equipment = new ArrayList<>();
        this.features = new ArrayList<>();
        try {
            if (jSONObject.length() == 1 && jSONObject.has("license")) {
                return;
            }
            if (jSONObject.has(NAME)) {
                this.name = jSONObject.getString(NAME);
            }
            this.displayName = jSONObject.optString("displayname");
            this.defaultBackground = jSONObject.optBoolean("default", false);
            if (jSONObject.has("skills")) {
                Object obj = jSONObject.get("skills");
                if (obj instanceof String) {
                    int skillCodeFromName = CharacterSkills.getSkillCodeFromName((String) obj);
                    if (skillCodeFromName >= 0) {
                        this.skills.add(skillCodeFromName);
                    }
                } else if (obj instanceof JSONArray) {
                    JSONArray jSONArray = jSONObject.getJSONArray("skills");
                    for (int i = 0; i < jSONArray.length(); i++) {
                        int skillCodeFromName2 = CharacterSkills.getSkillCodeFromName(jSONArray.getString(i));
                        if (skillCodeFromName2 >= 0) {
                            this.skills.add(skillCodeFromName2);
                        }
                    }
                }
            }
            if (jSONObject.has("toolproficiencies")) {
                Object obj2 = jSONObject.get("toolproficiencies");
                if (obj2 instanceof String) {
                    this.tools.add((String) obj2);
                } else if (obj2 instanceof JSONArray) {
                    JSONArray jSONArray2 = jSONObject.getJSONArray("toolproficiencies");
                    for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                        this.tools.add(jSONArray2.getString(i2));
                    }
                }
            }
            if (jSONObject.has("languages")) {
                Object obj3 = jSONObject.get("languages");
                if (obj3 instanceof String) {
                    this.languages.add((String) obj3);
                } else if (obj3 instanceof JSONArray) {
                    JSONArray jSONArray3 = jSONObject.getJSONArray("languages");
                    for (int i3 = 0; i3 < jSONArray3.length(); i3++) {
                        this.languages.add(jSONArray3.getString(i3));
                    }
                }
            }
            if (jSONObject.has("equipment")) {
                Object obj4 = jSONObject.get("equipment");
                if (obj4 instanceof String) {
                    this.equipment.add((String) obj4);
                } else if (obj4 instanceof JSONArray) {
                    JSONArray jSONArray4 = jSONObject.getJSONArray("equipment");
                    for (int i4 = 0; i4 < jSONArray4.length(); i4++) {
                        this.equipment.add(jSONArray4.getString(i4));
                    }
                }
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("currency");
            if (jSONObjectOptJSONObject != null) {
                for (int i5 = 0; i5 < 5; i5++) {
                    this.currency[i5] = jSONObjectOptJSONObject.optInt(coins[i5], 0);
                }
            }
            if (jSONObject.has("features")) {
                Object obj5 = jSONObject.get("features");
                if (obj5 instanceof JSONObject) {
                    this.features.add(CustomFeature.parseJSONObjectIntoCustomFeature((JSONObject) obj5));
                } else if (obj5 instanceof JSONArray) {
                    JSONArray jSONArray5 = jSONObject.getJSONArray("features");
                    for (int i6 = 0; i6 < jSONArray5.length(); i6++) {
                        this.features.add(CustomFeature.parseJSONObjectIntoCustomFeature(((JSONArray) obj5).optJSONObject(i6)));
                    }
                }
            }
        } catch (JSONException e) {
            throw e;
        } catch (Exception ignored) {
        }
    }
}
