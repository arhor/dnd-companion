package io.github.arhor.dnd.companion.domain;

import android.util.Log;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class CharacterCreationManager {
    public int backgroundSelection;
    public int classSelection;
    public int raceSelection;
    public int subraceSelection;
    public Stack<Character> characterList = new Stack<>();
    public List<MenuTracker> raceMenuSelections = new ArrayList<>();
    public List<MenuTracker> subraceMenuSelections = new ArrayList<>();
    public List<MenuTracker> backgroundMenuSelections = new ArrayList<>();
    public List<MenuTracker> classMenuSelections = new ArrayList<>();
    public List<MenuTracker> archetypeMenuSelections = new ArrayList<>();
    public List<MenuTracker> featMenuSelections = new ArrayList<>();
    public List<List<Integer>> racialAbilityBonusSelections = new ArrayList<>();
    public List<String> classSkillSelections = new ArrayList<>();
    public List<Integer> gearMenuSelections = new ArrayList<>();
    public List<String> gearWeaponSelections = new ArrayList<>();
    public int abilityScoreMethod = -1;
    public int[] abilityScores = {8, 8, 8, 8, 8, 8};
    public int hitPointsHitDieValue = -11;
    public int hitPointsMiscBonusValue = -11;
    public String raceName = "";
    public String subraceName = "";
    public String className = "";
    public String backgroundName = "";
    public String gearClassName = "";
    public int progress = 0;
    public int menuCount = 0;
    public int targetMenu = 0;
    public boolean creating = false;

    public CharacterCreationManager(CustomManager customManager) {
        setSelectionsToDefault(customManager);
    }

    private void setSelectionsToDefault(CustomManager customManager) {
        String str;
        int i = 0;
        this.raceSelection = 0;
        this.subraceSelection = 0;
        this.classSelection = 0;
        this.backgroundSelection = 0;
        if (customManager != null) {
            List<CustomBackground> sortedListOfCustomBackgrounds = customManager.getSortedListOfCustomBackgrounds();
            List<CustomClass> sortedListOfCustomClasses = customManager.getSortedListOfCustomClasses();
            List<CustomRace> sortedListOfCustomRaces = customManager.getSortedListOfCustomRaces();
            for (int i2 = 0; i2 < sortedListOfCustomBackgrounds.size(); i2++) {
                if (sortedListOfCustomBackgrounds.get(i2).defaultBackground) {
                    this.backgroundSelection = i2;
                    break;
                }
            }
            for (int i3 = 0; i3 < sortedListOfCustomClasses.size(); i3++) {
                if (sortedListOfCustomClasses.get(i3).defaultClass) {
                    this.classSelection = i3;
                    break;
                }
            }
            while (true) {
                if (i >= sortedListOfCustomRaces.size()) {
                    str = "";
                    break;
                } else {
                    if (sortedListOfCustomRaces.get(i).defaultRace) {
                        this.raceSelection = i;
                        str = sortedListOfCustomRaces.get(i).name;
                        break;
                    }
                    i++;
                }
            }
            if (str.isEmpty()) {
                return;
            }
            this.subraceSelection = customManager.getDefaultSubraceIndexForRace(str);
        }
    }

    public Character getCharacter() {
        if (this.characterList.size() > 0) {
            return this.characterList.peek();
        }
        return null;
    }

    public void addCharacter() {
        this.characterList.push(new Character(getCharacter()));
    }

    public int[] getStandardArrayPositions() {
        int[] iArr = new int[6];
        iArr[0] = 0;
        iArr[1] = 1;
        iArr[2] = 2;
        iArr[3] = 3;
        iArr[4] = 4;
        iArr[5] = 5;
        int[] iArr2 = {15, 14, 13, 12, 10, 8};
        boolean[] zArr = new boolean[6];
        zArr[0] = true;
        zArr[1] = true;
        zArr[2] = true;
        zArr[3] = true;
        zArr[4] = true;
        zArr[5] = true;
        for (int i = 0; i < 6; i++) {
            boolean z = false;
            for (int i2 = 0; i2 < 6 && !z; i2++) {
                if (this.abilityScores[i] == iArr2[i2] && zArr[i2]) {
                    zArr[i2] = false;
                    iArr[i] = i2;
                    z = true;
                }
            }
            if (!z) {
                return new int[]{0, 1, 2, 3, 4, 5};
            }
        }
        return iArr;
    }

    public void addMenuSelections(String str, List<String> list, List<String> list2, boolean z) {
        List<MenuTracker> currentMenuList = getCurrentMenuList();
        if (currentMenuList == null) {
            return;
        }
        if (this.menuCount < currentMenuList.size()) {
            if (!currentMenuList.get(this.menuCount).menuName.equalsIgnoreCase(str) || !currentMenuList.get(this.menuCount).selections.equals(list)) {
                currentMenuList = currentMenuList.subList(0, this.menuCount + 1);
            }
            currentMenuList.set(this.menuCount, new MenuTracker(str, list, list2));
            if (z) {
                return;
            }
            this.menuCount++;
            return;
        }
        if (this.menuCount == currentMenuList.size()) {
            currentMenuList.add(new MenuTracker(str, list, list2));
            if (z) {
                return;
            }
            this.menuCount++;
        }
    }

    public void addSkillMenuSelections(List<String> list, boolean z) {
        if (this.progress == 5) {
            this.classSkillSelections = list;
            return;
        }
        List<MenuTracker> currentMenuList = getCurrentMenuList();
        if (currentMenuList == null) {
            return;
        }
        if (this.menuCount < currentMenuList.size()) {
            if (!currentMenuList.get(this.menuCount).menuName.equalsIgnoreCase("skillmenu")) {
                currentMenuList = currentMenuList.subList(0, this.menuCount + 1);
            }
            currentMenuList.set(this.menuCount, new MenuTracker(this, "skillmenu", list));
            if (z) {
                return;
            }
            this.menuCount++;
            return;
        }
        if (this.menuCount == currentMenuList.size()) {
            currentMenuList.add(new MenuTracker(this, "skillmenu", list));
            if (z) {
                return;
            }
            this.menuCount++;
        }
    }

    public void addArchetypeSelection(String str, String str2, boolean z) {
        if (this.progress == 6) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            String str3 = "archetype_" + str2;
            if (this.menuCount < this.classMenuSelections.size()) {
                if (!this.classMenuSelections.get(this.menuCount).menuName.equalsIgnoreCase(str3) || this.classMenuSelections.get(this.menuCount).selections.size() != 1 || !this.classMenuSelections.get(this.menuCount).selections.get(0).equalsIgnoreCase(str)) {
                    this.classMenuSelections = this.classMenuSelections.subList(0, this.menuCount + 1);
                }
                this.classMenuSelections.set(this.menuCount, new MenuTracker(this, str3, arrayList));
                if (z) {
                    return;
                }
                this.menuCount++;
                return;
            }
            if (this.menuCount == this.classMenuSelections.size()) {
                this.classMenuSelections.add(new MenuTracker(this, str3, arrayList));
                if (z) {
                    return;
                }
                this.menuCount++;
            }
        }
    }

    public void addFeatureDialogChoice(String str, boolean z) {
        List<MenuTracker> currentMenuList = getCurrentMenuList();
        if (currentMenuList == null) {
            return;
        }
        String string = Boolean.toString(z);
        ArrayList arrayList = new ArrayList();
        arrayList.add(string);
        if (this.menuCount < currentMenuList.size()) {
            if (!currentMenuList.get(this.menuCount).menuName.equalsIgnoreCase(str) || currentMenuList.get(this.menuCount).selections.size() != 1 || !currentMenuList.get(this.menuCount).selections.get(0).equalsIgnoreCase(string)) {
                currentMenuList = currentMenuList.subList(0, this.menuCount + 1);
            }
            currentMenuList.set(this.menuCount, new MenuTracker(this, str, arrayList));
            this.menuCount++;
            return;
        }
        if (this.menuCount == currentMenuList.size()) {
            currentMenuList.add(new MenuTracker(this, str, arrayList));
            this.menuCount++;
        }
    }

    public void addAbilityIncreaseDialogChoice(List<String> list, boolean z) {
        List<MenuTracker> currentMenuList = getCurrentMenuList();
        if (currentMenuList == null) {
            return;
        }
        if (this.menuCount < currentMenuList.size()) {
            if (!this.backgroundMenuSelections.get(this.menuCount).menuName.equalsIgnoreCase("abilityincreasemenu")) {
                currentMenuList = currentMenuList.subList(0, this.menuCount + 1);
            }
            currentMenuList.set(this.menuCount, new MenuTracker(this, "abilityincreasemenu", list));
            if (z) {
                return;
            }
            this.menuCount++;
            return;
        }
        if (this.menuCount == currentMenuList.size()) {
            currentMenuList.add(new MenuTracker(this, "abilityincreasemenu", list));
            if (z) {
                return;
            }
            this.menuCount++;
        }
    }

    public void addFeatMenuSelection(String str, boolean z) {
        if (this.progress == 8) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            if (this.menuCount < this.featMenuSelections.size()) {
                if (!this.featMenuSelections.get(this.menuCount).menuName.equalsIgnoreCase("featmenu") || this.featMenuSelections.get(this.menuCount).selections.size() != 1 || !this.featMenuSelections.get(this.menuCount).selections.get(0).equalsIgnoreCase(str)) {
                    this.featMenuSelections = this.featMenuSelections.subList(0, this.menuCount + 1);
                }
                this.featMenuSelections.set(this.menuCount, new MenuTracker(this, "featmenu", arrayList));
                if (z) {
                    return;
                }
                this.menuCount++;
                return;
            }
            if (this.menuCount == this.featMenuSelections.size()) {
                this.featMenuSelections.add(new MenuTracker(this, "featmenu", arrayList));
                if (z) {
                    return;
                }
                this.menuCount++;
            }
        }
    }

    public void addGearMenuSelections(String str, List<Integer> list, List<String> list2) {
        if (this.progress == 10) {
            this.gearClassName = str;
            this.gearMenuSelections = list;
            this.gearWeaponSelections = list2;
        }
    }

    public void addGainHitPointsSelections(int i, int i2) {
        this.hitPointsHitDieValue = i;
        this.hitPointsMiscBonusValue = i2;
    }

    public List<MenuTracker> getMenuListByProgress(int i) {
        if (i == 1) {
            return this.raceMenuSelections;
        }
        if (i == 2) {
            return this.subraceMenuSelections;
        }
        if (i == 3) {
            return this.backgroundMenuSelections;
        }
        if (i == 6) {
            return this.classMenuSelections;
        }
        if (i == 7) {
            return this.archetypeMenuSelections;
        }
        if (i == 8) {
            return this.featMenuSelections;
        }
        Log.i("Creation Manager", "Creation menu called during wrong progress phase");
        return null;
    }

    public List<MenuTracker> getCurrentMenuList() {
        return getMenuListByProgress(this.progress);
    }

    public List<String> getCurrentSkillList() {
        if (this.progress == 5) {
            return this.classSkillSelections;
        }
        List<MenuTracker> currentMenuList = getCurrentMenuList();
        if (currentMenuList == null) {
            return null;
        }
        if (this.menuCount < currentMenuList.size() && currentMenuList.get(this.menuCount).menuName.equalsIgnoreCase("skillmenu")) {
            return currentMenuList.get(this.menuCount).selections;
        }
        return new ArrayList();
    }

    public void goBackToLastStep() {
        Log.i("Back", "" + this.characterList.size());
        int i = this.menuCount;
        if (i > 0) {
            this.menuCount = i - 1;
            return;
        }
        this.characterList.pop();
        int i2 = this.progress - 1;
        this.progress = i2;
        if (i2 == 0 || i2 == 4 || i2 == 5 || i2 == 9 || i2 == 10 || i2 == 11) {
            this.menuCount = 0;
            return;
        }
        int size = getCurrentMenuList().size() - 1;
        this.menuCount = size;
        if (size < 0) {
            this.menuCount = 0;
            goBackToLastStep();
        }
    }


}
