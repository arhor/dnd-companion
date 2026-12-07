package io.github.arhor.dnd.companion.domain;

import com.google.android.gms.measurement.api.AppMeasurementSdk;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class CustomRace implements Comparable<CustomRace> {
    public static String[] abilityStrings = {"strength", "dexterity", "constitution", "intelligence", "wisdom", "charisma"};

    public boolean basicScores = false;
    public String name = "";
    public String displayName = "";
    public List<AbilityScoreBonus> abilityscores = new ArrayList();
    public int speed = 0;
    public List<String> languages = new ArrayList();
    public List<CustomClass.ClassLevel> levels = new ArrayList();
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
            this.abilityscores.add(abilityScoreBonus);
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
        return this.abilityscores;
    }

    public boolean importCustomRaceAsJSONObject(JSONObject jSONObject) throws JSONException {
        this.abilityscores = new ArrayList();
        this.languages = new ArrayList();
        this.levels = new ArrayList();
        try {
            if (jSONObject.length() == 1 && jSONObject.has("license")) {
                return true;
            }
            this.name = jSONObject.getString(AppMeasurementSdk.ConditionalUserProperty.NAME);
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
                CustomClass.ClassLevel objectIntoClassLevel = CustomClass.ClassLevel.parseObjectIntoClassLevel(1, objOpt5);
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
            jSONObject.put(AppMeasurementSdk.ConditionalUserProperty.NAME, this.name);
            if (!this.displayName.isEmpty()) {
                jSONObject.put("displayname", this.displayName);
            }
            if (this.defaultRace) {
                jSONObject.put("default", "true");
            }
            if (this.basicScores) {
                jSONObject.put("basicscores", "true");
            } else if (this.abilityscores.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < this.abilityscores.size(); i++) {
                    jSONArray.put(this.abilityscores.get(i).getAbilityScoreBonusAsJSON());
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

    public static class AbilityScoreBonus {
        public int[] bonus = {0, 0, 0, 0, 0, 0};
        public int choices = 0;

        public static AbilityScoreBonus parseJSONObjectIntoAbilityScoreBonus(JSONObject jSONObject) {
            int i;
            AbilityScoreBonus abilityScoreBonus = new AbilityScoreBonus();
            int i2 = 0;
            boolean z = false;
            while (true) {
                if (i2 >= CustomRace.abilityStrings.length) {
                    break;
                }
                if (jSONObject.has(CustomRace.abilityStrings[i2])) {
                    abilityScoreBonus.bonus[i2] = jSONObject.optInt(CustomRace.abilityStrings[i2]);
                    z = true;
                }
                i2++;
            }
            if (!z) {
                for (i = 1; i < 6; i++) {
                    if (jSONObject.has("select" + i)) {
                        abilityScoreBonus.choices = i;
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("select" + i);
                        if (jSONArrayOptJSONArray == null) {
                            return null;
                        }
                        for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i3);
                            if (jSONObjectOptJSONObject != null) {
                                for (int i4 = 0; i4 < CustomRace.abilityStrings.length; i4++) {
                                    if (jSONObjectOptJSONObject.has(CustomRace.abilityStrings[i4])) {
                                        abilityScoreBonus.bonus[i4] = jSONObjectOptJSONObject.optInt(CustomRace.abilityStrings[i4]);
                                    }
                                }
                            }
                        }
                    }
                }
                return null;
            }
            return abilityScoreBonus;
        }

        public static List<AbilityScoreBonus> getBasicScores() {
            ArrayList arrayList = new ArrayList();
            AbilityScoreBonus abilityScoreBonus = new AbilityScoreBonus();
            abilityScoreBonus.bonus = new int[]{1, 1, 1, 1, 1, 1};
            abilityScoreBonus.choices = 2;
            AbilityScoreBonus abilityScoreBonus2 = new AbilityScoreBonus();
            abilityScoreBonus2.bonus = new int[]{1, 1, 1, 1, 1, 1};
            abilityScoreBonus2.choices = 1;
            arrayList.add(abilityScoreBonus);
            arrayList.add(abilityScoreBonus2);
            return arrayList;
        }

        public JSONObject getAbilityScoreBonusAsJSON() {
            JSONObject result = new JSONObject();
            if (this.choices > 0) {
                JSONArray choicesArray = new JSONArray();
                for (int i = 0; i < 6; i++) {
                    if (this.bonus[i] != 0) {
                        JSONObject score = new JSONObject();
                        try {
                            score.put(CustomRace.abilityStrings[i], Integer.toString(this.bonus[i]));
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                        choicesArray.put(score);
                    }
                }
                try {
                    result.put("select" + this.choices, choicesArray);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            } else {
                for (int i = 0; i < 6; i++) {
                    if (this.bonus[i] != 0) {
                        try {
                            result.put(CustomRace.abilityStrings[i], Integer.toString(this.bonus[i]));
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
            return result;
        }

        public void combine(AbilityScoreBonus abilityScoreBonus) {
            if (this.choices == 0 && abilityScoreBonus.choices == 0) {
                for (int i = 0; i < 6; i++) {
                    int[] iArr = this.bonus;
                    iArr[i] = iArr[i] + abilityScoreBonus.bonus[i];
                }
            }
        }

        public boolean isEmpty() {
            for (int i = 0; i < 6; i++) {
                if (this.bonus[i] != 0) {
                    return false;
                }
            }
            return true;
        }

        public int getCount() {
            int i = 0;
            for (int i2 = 0; i2 < 6; i2++) {
                if (this.bonus[i2] != 0) {
                    i++;
                }
            }
            return i;
        }

        public int getSingleBonus() {
            int i = 0;
            for (int i2 = 0; i2 < 6; i2++) {
                if (i == 0) {
                    int i3 = this.bonus[i2];
                    if (i3 != 0) {
                        i = i3;
                    }
                } else {
                    int i4 = this.bonus[i2];
                    if (i4 != 0 && i4 != i) {
                        return -9994;
                    }
                }
            }
            return i;
        }

        public int[] getResult(List<Integer> list) {
            if (this.choices == 0) {
                return this.bonus;
            }
            int[] iArr = new int[6];
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            iArr[3] = 0;
            iArr[4] = 0;
            iArr[5] = 0;
            for (int i = 0; i < 6; i++) {
                if (list.contains(Integer.valueOf(i))) {
                    iArr[i] = iArr[i] + this.bonus[i];
                }
            }
            return iArr;
        }
    }

    public static class CustomSubRace extends CustomRace implements Comparable<CustomRace> {
        String race = "";
        boolean useRaceName = false;

        /* JADX WARN: Can't rename method to resolve collision */
        @Override
        // io.github.arhor.dnd.companion.domain.CustomRace, java.lang.Comparable
        public int compareTo(CustomRace customRace) {
            if (customRace == null || !(customRace instanceof CustomSubRace)) {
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

        public boolean importCustomSubRaceAsJSONObject(JSONObject jSONObject) throws JSONException {
            this.race = jSONObject.getString("race");
            this.useRaceName = jSONObject.optBoolean("useracename", false);
            return super.importCustomRaceAsJSONObject(jSONObject);
        }

        public JSONObject getCustomSubRaceAsJSON() {
            JSONObject customRaceAsJSON = getCustomRaceAsJSON();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(AppMeasurementSdk.ConditionalUserProperty.NAME, customRaceAsJSON.get(AppMeasurementSdk.ConditionalUserProperty.NAME));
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
            } catch (JSONException unused) {
            }
            return jSONObject;
        }
    }
}
