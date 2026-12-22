package io.github.arhor.dnd.companion.domain;

import android.util.Log;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class AbilityScoreBonus {
    public int[] bonus = {0, 0, 0, 0, 0, 0};
    public int choices = 0;

    public static AbilityScoreBonus parseJSONObjectIntoAbilityScoreBonus(JSONObject jSONObject) {
        int i;
        AbilityScoreBonus abilityScoreBonus = new AbilityScoreBonus();
        int i2 = 0;
        boolean z = false;
        while (i2 < CustomRace.abilityStrings.length) {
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
        ArrayList<AbilityScoreBonus> arrayList = new ArrayList<>();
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
                        Log.w(getClass().getSimpleName(), e);
                    }
                    choicesArray.put(score);
                }
            }
            try {
                result.put("select" + this.choices, choicesArray);
            } catch (JSONException e) {
                Log.w(getClass().getSimpleName(), e);
            }
        } else {
            for (int i = 0; i < 6; i++) {
                if (this.bonus[i] != 0) {
                    try {
                        result.put(CustomRace.abilityStrings[i], Integer.toString(this.bonus[i]));
                    } catch (JSONException e) {
                        Log.w(getClass().getSimpleName(), e);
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
            if (list.contains(i)) {
                iArr[i] = iArr[i] + this.bonus[i];
            }
        }
        return iArr;
    }
}
