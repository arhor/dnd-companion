package io.github.arhor.dnd.companion.domain;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class CustomRace implements Comparable<CustomRace> {
    public static final String NAME = "name";
    public static String[] abilityStrings = {"strength", "dexterity", "constitution", "intelligence", "wisdom", "charisma"};

    public boolean basicScores = false;
    public String name = "";
    public String displayName = "";
    public List<AbilityScoreBonus> abilityScores = new ArrayList<>();
    public int speed = 0;
    public List<String> languages = new ArrayList<>();
    public List<ClassLevel> levels = new ArrayList<>();
    public boolean noArmor = false;
    public boolean defaultRace = false;

    @Override // java.lang.Comparable
    public int compareTo(CustomRace customRace) {
        if (customRace == null) {
            return 0;
        }
        return getName().compareTo(customRace.getName());
    }

    public void addAbilityScoreBonus(AbilityScoreBonus abilityScoreBonus) {
        if (abilityScoreBonus != null) {
            this.abilityScores.add(abilityScoreBonus);
        }
    }

    public String getName() {
        if (!this.displayName.isEmpty()) {
            return this.displayName;
        }
        return this.name;
    }

    public List<AbilityScoreBonus> getAbilityScores() {
        if (this.basicScores) {
            return AbilityScoreBonus.getBasicScores();
        }
        return this.abilityScores;
    }

    public boolean importCustomRaceAsJSONObject(JSONObject jSONObject) throws JSONException {
        this.abilityScores = new ArrayList();
        this.languages = new ArrayList();
        this.levels = new ArrayList();
        try {
            if (jSONObject.length() == 1 && jSONObject.has("license")) {
                return true;
            }
            this.name = jSONObject.getString(NAME);
            this.displayName = jSONObject.optString("displayname");
            this.defaultRace = jSONObject.optBoolean("default", false);
            this.speed = jSONObject.optInt("speed");
            boolean zOptBoolean = jSONObject.optBoolean("basicscores", false);
            this.basicScores = zOptBoolean;
            if (!zOptBoolean) {
                Object objOpt = jSONObject.opt("abilityscorebonuses");
                if (objOpt instanceof JSONObject) {
                    addAbilityScoreBonus(AbilityScoreBonus.parseJSONObjectIntoAbilityScoreBonus((JSONObject) objOpt));
                } else if (objOpt instanceof JSONArray) {
                    for (int i = 0; i < ((JSONArray) objOpt).length(); i++) {
                        addAbilityScoreBonus(AbilityScoreBonus.parseJSONObjectIntoAbilityScoreBonus(((JSONArray) objOpt).getJSONObject(i)));
                    }
                }
            }
            this.noArmor = jSONObject.optBoolean("noarmor", false);
            Object objOpt2 = jSONObject.opt("languages");
            if (objOpt2 instanceof String) {
                this.languages.add((String) objOpt2);
            } else if (objOpt2 instanceof JSONArray) {
                for (int i2 = 0; i2 < ((JSONArray) objOpt2).length(); i2++) {
                    Object objOpt3 = ((JSONArray) objOpt2).opt(i2);
                    if (objOpt3 instanceof String) {
                        this.languages.add((String) objOpt3);
                    }
                }
            }
            Object objOpt4 = jSONObject.opt("languagechoices");
            if (!(objOpt4 instanceof JSONObject)) {
                boolean z = objOpt4 instanceof JSONArray;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("level");
            if (jSONObjectOptJSONObject != null) {
                CustomClass.parseJSONObjectAndFillLevelsList(jSONObjectOptJSONObject, this.levels);
            }
            Object objOpt5 = jSONObject.opt("features");
            if (objOpt5 != null) {
                ClassLevel objectIntoClassLevel = ClassLevel.parseObjectIntoClassLevel(1, objOpt5);
                if (!objectIntoClassLevel.isEmpty()) {
                    this.levels.add(objectIntoClassLevel);
                }
            }
            return false;
        } catch (JSONException e) {
            throw e;
        } catch (Exception unused) {
            return false;
        }
    }

    public JSONObject getCustomRaceAsJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(NAME, this.name);
            if (!this.displayName.isEmpty()) {
                jSONObject.put("displayname", this.displayName);
            }
            if (this.defaultRace) {
                jSONObject.put("default", "true");
            }
            if (this.basicScores) {
                jSONObject.put("basicscores", "true");
            } else if (this.abilityScores.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < this.abilityScores.size(); i++) {
                    jSONArray.put(this.abilityScores.get(i).getAbilityScoreBonusAsJSON());
                }
                jSONObject.put("abilityscorebonuses", jSONArray);
            }
            int i2 = this.speed;
            if (i2 > 0) {
                jSONObject.put("speed", Integer.toString(i2));
            }
            if (this.noArmor) {
                jSONObject.put("noarmor", "true");
            }
            if (this.languages.size() > 0) {
                jSONObject.put("languages", new JSONArray((Collection) this.languages));
            }
            if (this.levels.size() > 0) {
                if (this.levels.size() == 1 && this.levels.get(0).level == 1) {
                    JSONArray jSONArray2 = new JSONArray();
                    for (int i3 = 0; i3 < this.levels.get(0).features.size(); i3++) {
                        jSONArray2.put(this.levels.get(0).features.get(i3).getCustomFeatureAsJSON());
                    }
                    if (jSONArray2.length() > 0) {
                        jSONObject.put("features", jSONArray2);
                        return jSONObject;
                    }
                } else {
                    JSONObject jSONObject2 = new JSONObject();
                    JSONArray jSONArray3 = null;
                    for (int i4 = 0; i4 < this.levels.size(); i4++) {
                        if (this.levels.get(i4).level == -1) {
                            jSONArray3 = new JSONArray();
                            for (int i5 = 0; i5 < this.levels.get(i4).features.size(); i5++) {
                                jSONArray3.put(this.levels.get(i4).features.get(i5).getCustomFeatureAsJSON());
                            }
                        } else {
                            JSONArray jSONArray4 = new JSONArray();
                            for (int i6 = 0; i6 < this.levels.get(i4).features.size(); i6++) {
                                jSONArray4.put(this.levels.get(i4).features.get(i6).getCustomFeatureAsJSON());
                            }
                            jSONObject2.put(Integer.toString(this.levels.get(i4).level), jSONArray4);
                        }
                    }
                    if (jSONArray3 != null) {
                        jSONObject2.put("all", jSONArray3);
                    }
                    if (jSONObject2.length() > 0) {
                        jSONObject.put("level", jSONObject2);
                    }
                }
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }


}
