package io.github.arhor.dnd.companion.domain;

import java.util.ArrayList;
import java.util.Arrays;

public class CharacterStats {
    int abilityToAllSaves;
    int[] save_bonus;
    boolean[] saves;
    int[] scores;
    char separator;

    public CharacterStats(int str, int dex, int con, int intel, int wis, int cha) {
        this.separator = (char) 8864;
        this.scores = new int[]{str, dex, con, intel, wis, cha};
        this.saves = new boolean[]{false, false, false, false, false, false};
        this.save_bonus = new int[]{0, 0, 0, 0, 0, 0};
        this.abilityToAllSaves = 0;
    }

    public CharacterStats(String str) {
        this.separator = (char) 8864;
        if (str != null) {
            ArrayList<String> arrayList = new ArrayList<>(Arrays.asList(str.split(String.valueOf(this.separator))));
            if (arrayList.size() == 19) {
                this.scores = new int[6];
                this.saves = new boolean[6];
                this.save_bonus = new int[6];
                for (int i = 0; i < 6; i++) {
                    this.scores[i] = safeParseInt(arrayList.get(i));
                    this.saves[i] = fullParseBoolean(arrayList.get(i + 6));
                    this.save_bonus[i] = safeParseInt(arrayList.get(i + 12));
                }
                this.abilityToAllSaves = safeParseInt(arrayList.get(18));
                return;
            }
        }
        this.scores = new int[]{10, 11, 12, 13, 14, 15};
        this.saves = new boolean[]{false, false, false, false, false, false};
        this.save_bonus = new int[]{0, 0, 0, 0, 0, 0};
        this.abilityToAllSaves = 0;
    }

    public void setSave(int i, boolean z) {
        if (i < 0 || i > 5) {
            return;
        }
        this.saves[i] = z;
    }

    public void setBonus(int i, int i2) {
        if (i < 0 || i > 5) {
            return;
        }
        this.save_bonus[i] = i2;
    }

    public int getScore(int i) {
        if (i < 0 || i > 5) {
            return 0;
        }
        return this.scores[i];
    }

    public void setScore(int i, int i2) {
        if (i < 0 || i > 5) {
            return;
        }
        this.scores[i] = i2;
    }

    public void increaseScore(int abilityCode, int scoreIncrease, int scoreCap) {
        if (abilityCode < 0 || abilityCode > 5) {
            return;
        }
        int[] currentScores = scores;
        int currScore = currentScores[abilityCode];
        if (currScore < scoreCap) {
            int nextScore = currScore + scoreIncrease;
            currentScores[abilityCode] = Math.min(nextScore, scoreCap);
        }
    }

    public void setAllScores(int[] scores) {
        if (scores.length != 6) {
            return;
        }
        this.scores = scores;
    }

    public int getMod(final int abilityCode) {
        if (abilityCode < 0 || abilityCode > 5) {
            return 0;
        }
        return (scores[abilityCode] / 2) - 5;
    }

    public int[] getAllMods() {
        int[] iArr = new int[6];
        for (int i = 0; i < 6; i++) {
            iArr[i] = (this.scores[i] / 2) - 5;
        }
        return iArr;
    }

    public int[] getAllScores() {
        return this.scores;
    }

    public int getBonus(int i) {
        if (i < 0 || i > 5) {
            return 0;
        }
        return this.save_bonus[i];
    }

    public int[] getAllBonus() {
        return this.save_bonus;
    }

    public boolean setAllBonus(int[] iArr) {
        if (iArr.length != 6) {
            return false;
        }
        this.save_bonus = iArr;
        return true;
    }

    public boolean getSave(int i) {
        if (i < 0 || i > 5) {
            return false;
        }
        return this.saves[i];
    }

    public boolean[] getAllSaves() {
        return this.saves;
    }

    public void setAbilityToAllSaves(int i) {
        if (i < 0 || i > 6) {
            return;
        }
        this.abilityToAllSaves = i;
    }

    public void restoreAbilityToAllSaves(int i) {
        this.abilityToAllSaves = i;
    }

    public int getAbilityToAllSaves() {
        return this.abilityToAllSaves;
    }

    public String print(boolean z) {
        if (z) {
        }
        String str = "";
        for (int i = 0; i < 6; i++) {
            str = str + this.scores[i] + this.separator;
        }
        for (int i2 = 0; i2 < 6; i2++) {
            str = str + this.saves[i2] + this.separator;
        }
        for (int i3 = 0; i3 < 6; i3++) {
            str = str + this.save_bonus[i3] + this.separator;
        }
        return str + this.abilityToAllSaves;
    }

    private int safeParseInt(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    private boolean fullParseBoolean(String str) {
        return Boolean.parseBoolean(str) || safeParseInt(str) > 0;
    }
}
