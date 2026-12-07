package io.github.arhor.dnd.companion.domain;

import android.text.TextUtils;
import android.util.Log;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class CustomData {
    public static String divider = "⊠";
    public static String separator = "⊟";
    public static String subdivider = "⊡";

    public int abilityModifierToInitiative;
    public int[] abilityScoreMaximum;
    public int armorType;
    public String background;
    public List<String> classFeatures;
    public List<ClassEntry> classList;
    public List<String> classWeaponsMeleeCanUseDex;
    public List<String> classWeaponsUseUnarmedDamage;
    public List<String> feats;
    public int[][] globalAttackBonus;
    public int[][] globalDamageBonus;
    public int hitPointsLevelUpBonus;
    public int mediumArmorMaxDex;
    public HashMap<String, List<String>> menuSelections;
    public String race;
    public List<ResourceEntry> resourceList;
    public String subRace;
    public int unarmoredStrikeDieNumber;
    public int unarmoredStrikeDieSize;

    public CustomData() {
        this.classList = new ArrayList();
        this.classFeatures = new ArrayList();
        this.resourceList = new ArrayList();
        ResourceEntry resourceEntry = new ResourceEntry();
        resourceEntry.name = "Resource";
        resourceEntry.displayName = "Resource";
        resourceEntry.displayCode = 303;
        this.resourceList.add(resourceEntry);
        this.feats = new ArrayList();
        this.menuSelections = new HashMap<>();
        this.classWeaponsUseUnarmedDamage = new ArrayList();
        this.classWeaponsMeleeCanUseDex = new ArrayList();
        this.race = "";
        this.subRace = "";
        this.background = "";
        this.globalAttackBonus = new int[][]{new int[]{0, 0, 0}, new int[]{0, 0, 0}, new int[]{0, 0, 0}};
        this.globalDamageBonus = new int[][]{new int[]{0, 0, 0}, new int[]{0, 0, 0}, new int[]{0, 0, 0}};
        this.abilityScoreMaximum = new int[]{20, 20, 20, 20, 20, 20};
        this.abilityModifierToInitiative = 0;
        this.mediumArmorMaxDex = 2;
        this.armorType = 0;
        this.hitPointsLevelUpBonus = 0;
        this.unarmoredStrikeDieNumber = 1;
        this.unarmoredStrikeDieSize = 1;
    }

    public CustomData(String str) {
        this();
        if (str != null) {
            ArrayList<String> arrayList = new ArrayList<>(Arrays.asList(str.split(separator)));
            if (arrayList.size() >= 18) {
                ArrayList<String> arrayList2 = new ArrayList<>(Arrays.asList(arrayList.get(0).split(divider)));
                for (int i = 0; i < arrayList2.size(); i++) {
                    if (!arrayList2.get(i).isEmpty()) {
                        this.classList.add(new ClassEntry(this, arrayList2.get(i)));
                    }
                }
                this.classFeatures = new ArrayList<>(Arrays.asList(arrayList.get(1).split(divider)));
                ArrayList<String> arrayList3 = new ArrayList<>(Arrays.asList(arrayList.get(2).split(divider)));
                this.resourceList.clear();
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    if (!arrayList3.get(i2).isEmpty()) {
                        this.resourceList.add(new ResourceEntry(arrayList3.get(i2)));
                    }
                }
                this.feats = new ArrayList<>(Arrays.asList(arrayList.get(3).split(divider)));
                ArrayList<String> arrayList4 = new ArrayList<>(Arrays.asList(arrayList.get(4).split(divider)));
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    ArrayList<String> arrayList5 = new ArrayList<>(Arrays.asList(arrayList4.get(i3).split(subdivider)));
                    if (arrayList5.size() > 1) {
                        String str2 = arrayList5.get(0);
                        arrayList5.remove(0);
                        this.menuSelections.put(str2, arrayList5);
                    }
                }
                this.classWeaponsUseUnarmedDamage = new ArrayList<>(Arrays.asList(arrayList.get(5).split(divider)));
                this.classWeaponsMeleeCanUseDex = new ArrayList<>(Arrays.asList(arrayList.get(6).split(divider)));
                this.race = arrayList.get(7);
                this.subRace = arrayList.get(8);
                this.background = arrayList.get(9);
                try {
                    ArrayList<String> arrayList6 = new ArrayList<>(Arrays.asList(arrayList.get(10).split(divider)));
                    ArrayList<String> arrayList7 = new ArrayList<>(Arrays.asList(arrayList.get(11).split(divider)));
                    for (int i4 = 0; i4 < 3; i4++) {
                        for (int i5 = 0; i5 < 3; i5++) {
                            int i6 = (i4 * 3) + i5;
                            this.globalAttackBonus[i4][i5] = Integer.parseInt(arrayList6.get(i6));
                            this.globalDamageBonus[i4][i5] = Integer.parseInt(arrayList7.get(i6));
                        }
                    }
                    ArrayList arrayList8 = new ArrayList(Arrays.asList(arrayList.get(12).split(divider)));
                    for (int i7 = 0; i7 < 6; i7++) {
                        this.abilityScoreMaximum[i7] = Integer.parseInt((String) arrayList8.get(i7));
                    }
                    this.abilityModifierToInitiative = Integer.parseInt(arrayList.get(13));
                    this.mediumArmorMaxDex = Integer.parseInt(arrayList.get(14));
                    this.hitPointsLevelUpBonus = Integer.parseInt(arrayList.get(15));
                    this.unarmoredStrikeDieNumber = Integer.parseInt(arrayList.get(16));
                    this.unarmoredStrikeDieSize = Integer.parseInt(arrayList.get(17));
                    if (arrayList.size() >= 19) {
                        this.armorType = Integer.parseInt(arrayList.get(18));
                    } else {
                        this.armorType = -10;
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    public String print() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(TextUtils.join(divider, this.classList));
        arrayList.add(TextUtils.join(divider, this.classFeatures));
        arrayList.add(TextUtils.join(divider, this.resourceList));
        arrayList.add(TextUtils.join(divider, this.feats));
        ArrayList arrayList2 = new ArrayList();
        for (String str : this.menuSelections.keySet()) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(str);
            arrayList3.addAll(this.menuSelections.get(str));
            arrayList2.add(TextUtils.join(subdivider, arrayList3));
        }
        arrayList.add(TextUtils.join(divider, arrayList2));
        arrayList.add(TextUtils.join(divider, this.classWeaponsUseUnarmedDamage));
        arrayList.add(TextUtils.join(divider, this.classWeaponsMeleeCanUseDex));
        arrayList.add(this.race);
        arrayList.add(this.subRace);
        arrayList.add(this.background);
        String str2 = "";
        String str3 = "";
        String str4 = str3;
        for (int i = 0; i < 3; i++) {
            for (int i2 = 0; i2 < 3; i2++) {
                str3 = str3 + this.globalAttackBonus[i][i2] + divider;
                str4 = str4 + this.globalDamageBonus[i][i2] + divider;
            }
        }
        arrayList.add(str3);
        arrayList.add(str4);
        for (int i3 = 0; i3 < 6; i3++) {
            str2 = str2 + this.abilityScoreMaximum[i3] + divider;
        }
        arrayList.add(str2);
        arrayList.add(Integer.toString(this.abilityModifierToInitiative));
        arrayList.add(Integer.toString(this.mediumArmorMaxDex));
        arrayList.add(Integer.toString(this.hitPointsLevelUpBonus));
        arrayList.add(Integer.toString(this.unarmoredStrikeDieNumber));
        arrayList.add(Integer.toString(this.unarmoredStrikeDieSize));
        arrayList.add(Integer.toString(this.armorType));
        return TextUtils.join(separator, arrayList);
    }

    public void addClass(CustomClass customClass) {
        ClassEntry classEntry = new ClassEntry();
        classEntry.className = customClass.name;
        classEntry.level = 1;
        classEntry.spellProgression = customClass.spellProgression;
        classEntry.roundUp = customClass.spellRoundUp;
        this.classList.add(classEntry);
    }

    public void setArchetypeForClass(CustomClass.CustomArchetype customArchetype) {
        for (int i = 0; i < this.classList.size(); i++) {
            if (this.classList.get(i).className.equalsIgnoreCase(customArchetype.className)) {
                this.classList.get(i).archetype = customArchetype.name;
                if (customArchetype.spellProgression >= 0) {
                    this.classList.get(i).spellProgression = customArchetype.spellProgression;
                    return;
                }
                return;
            }
        }
        Log.i("Set Archetype", "Class Not Found: " + customArchetype.className);
    }

    public void setClassLevel(String str, int i) {
        for (int i2 = 0; i2 < this.classList.size(); i2++) {
            if (this.classList.get(i2).className.equalsIgnoreCase(str)) {
                this.classList.get(i2).level = i;
                return;
            }
        }
    }

    public int incrementClassLevel(String str) {
        for (int i = 0; i < this.classList.size(); i++) {
            if (this.classList.get(i).className.equalsIgnoreCase(str)) {
                this.classList.get(i).level++;
                return this.classList.get(i).level;
            }
        }
        return 0;
    }

    public void setOrModifyGlobalAttackBonus(boolean z, int i, int i2, int i3) {
        if (i < 0 || i > 2 || i2 < 0 || i2 > 2) {
            return;
        }
        if (z) {
            this.globalAttackBonus[i][i2] = i3;
        } else {
            int[] iArr = this.globalAttackBonus[i];
            iArr[i2] = iArr[i2] + i3;
        }
    }

    public void setOrModifyGlobalDamageBonus(boolean z, int i, int i2, int i3) {
        if (i < 0 || i > 2 || i2 < 0 || i2 > 2) {
            return;
        }
        if (z) {
            this.globalDamageBonus[i][i2] = i3;
        } else {
            int[] iArr = this.globalDamageBonus[i];
            iArr[i2] = iArr[i2] + i3;
        }
    }

    public int getTotalGlobalAttackBonusForWeaponTypes(int i, int i2) {
        if (i < 0 || i > 2) {
            i = 0;
        }
        if (i2 < 0 || i2 > 2) {
            i2 = 0;
        }
        int[][] iArr = this.globalAttackBonus;
        int[] iArr2 = iArr[0];
        int i3 = iArr2[0];
        if (i != 0) {
            i3 += iArr[i][0];
        }
        if (i2 != 0) {
            i3 += iArr2[i2];
        }
        return (i == 0 || i2 == 0) ? i3 : i3 + iArr[i][i2];
    }

    public int getTotalGlobalDamageBonusForWeaponTypes(int i, int i2) {
        if (i < 0 || i > 2) {
            i = 0;
        }
        if (i2 < 0 || i2 > 2) {
            i2 = 0;
        }
        int[][] iArr = this.globalDamageBonus;
        int[] iArr2 = iArr[0];
        int i3 = iArr2[0];
        if (i != 0) {
            i3 += iArr[i][0];
        }
        if (i2 != 0) {
            i3 += iArr2[i2];
        }
        return (i == 0 || i2 == 0) ? i3 : i3 + iArr[i][i2];
    }

    public void setOrModifyMediumArmorMaxDex(boolean z, int i) {
        if (z) {
            this.mediumArmorMaxDex = i;
        } else {
            this.mediumArmorMaxDex += i;
        }
    }

    public void setOrModifyHitPointLevelUpBonus(boolean z, int i) {
        if (z) {
            this.hitPointsLevelUpBonus = i;
        } else {
            this.hitPointsLevelUpBonus += i;
        }
    }

    public void addClassFeature(String str) {
        if (this.classFeatures.contains(str)) {
            return;
        }
        this.classFeatures.add(str);
    }

    public void removeClassFeature(String str) {
        this.classFeatures.remove(str);
    }

    public void addFeat(String str) {
        if (this.feats.contains(str)) {
            return;
        }
        this.feats.add(str);
    }

    public void setOrModifyAbilityScoreMax(boolean z, int i, int i2) {
        if (i < 0 || i > 5) {
            return;
        }
        if (z) {
            this.abilityScoreMaximum[i] = i2;
        } else {
            int[] iArr = this.abilityScoreMaximum;
            iArr[i] = iArr[i] + i2;
        }
    }

    public void modifyResource(String str, int i) {
        for (int i2 = 0; i2 < this.resourceList.size(); i2++) {
            if (this.resourceList.get(i2).name.equalsIgnoreCase(str)) {
                this.resourceList.get(i2).max += i;
                this.resourceList.get(i2).current += i;
            }
        }
    }

    public void addResource(String str) {
        if (hasResource(str)) {
            return;
        }
        ResourceEntry resourceEntry = new ResourceEntry();
        resourceEntry.name = str;
        if (str.equalsIgnoreCase("Channel Divinity")) {
            resourceEntry.displayName = "Channel Div";
        } else if (str.equalsIgnoreCase("Action Surge")) {
            resourceEntry.displayName = "Act. Surge";
        } else if (str.equalsIgnoreCase("Superiority Dice")) {
            resourceEntry.displayName = "Superiority";
        } else if (str.equalsIgnoreCase("Cleansing Touch")) {
            resourceEntry.displayName = "Cleansing";
        } else if (str.equalsIgnoreCase("Lay on Hands")) {
            resourceEntry.displayName = "Lay Hands";
        } else if (str.equalsIgnoreCase("Sneak Attack")) {
            resourceEntry.displayName = "Sneak Atk";
        } else if (str.equalsIgnoreCase("Sorcery Points")) {
            resourceEntry.displayName = "Sorcery Pts";
        }
        this.resourceList.add(resourceEntry);
    }

    public void addNewCustomResource() {
        String str = "Resource";
        int i = 1;
        while (hasResource(str)) {
            i++;
            str = "Resource" + i;
        }
        addResource(str);
    }

    public void removeCustomResourceWithName(String str) {
        for (int i = 0; i < this.resourceList.size(); i++) {
            if (this.resourceList.get(i).name.equalsIgnoreCase(str)) {
                this.resourceList.remove(i);
                return;
            }
        }
    }

    public void displayResourceWithCode(String str, int i) {
        int size = 0;
        while (size < this.resourceList.size()) {
            if (this.resourceList.get(size).name.equalsIgnoreCase(str)) {
                ResourceEntry resourceEntryWithDisplayCode = getResourceEntryWithDisplayCode(i);
                if (resourceEntryWithDisplayCode != null) {
                    resourceEntryWithDisplayCode.displayCode = -1;
                }
                this.resourceList.get(size).displayCode = i;
                size = this.resourceList.size();
            }
            size++;
        }
    }

    public void addClassToUseUnarmedDamage(String str) {
        if (str.isEmpty() || this.classWeaponsUseUnarmedDamage.contains(str.toLowerCase())) {
            return;
        }
        this.classWeaponsUseUnarmedDamage.add(str.toLowerCase());
    }

    public void addClassToMeleeCanUseDex(String str) {
        if (str.isEmpty() || this.classWeaponsMeleeCanUseDex.contains(str.toLowerCase())) {
            return;
        }
        this.classWeaponsMeleeCanUseDex.add(str.toLowerCase());
    }

    public String getPrimaryClassName() {
        if (this.classList.size() > 0) {
            return this.classList.get(0).className;
        }
        return "";
    }

    public boolean primaryClassRoundsUp() {
        try {
            return this.classList.get(0).roundUp;
        } catch (Throwable unused) {
            return false;
        }
    }

    public boolean isClass(String str) {
        for (int i = 0; i < this.classList.size(); i++) {
            if (this.classList.get(i).className.equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    public boolean isArchetype(String str) {
        for (int i = 0; i < this.classList.size(); i++) {
            if (this.classList.get(i).archetype.equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    public boolean isArchetype(String str, String str2) {
        for (int i = 0; i < this.classList.size(); i++) {
            if (this.classList.get(i).className.equalsIgnoreCase(str2)) {
                return this.classList.get(i).archetype.equalsIgnoreCase(str);
            }
        }
        return false;
    }

    public String getArchetypeNameForClass(String str) {
        for (int i = 0; i < this.classList.size(); i++) {
            if (this.classList.get(i).className.equalsIgnoreCase(str)) {
                return this.classList.get(i).archetype;
            }
        }
        return "";
    }

    public boolean hasArchetypeForClass(String str) {
        for (int i = 0; i < this.classList.size(); i++) {
            if (this.classList.get(i).className.equalsIgnoreCase(str)) {
                return !this.classList.get(i).archetype.isEmpty();
            }
        }
        return false;
    }

    public boolean isRace(String str) {
        return this.race.equalsIgnoreCase(str);
    }

    public boolean hasNoRace() {
        return this.race.isEmpty();
    }

    public boolean isSubrace(String str) {
        return this.subRace.equalsIgnoreCase(str);
    }

    public boolean isBackground(String str) {
        return this.background.equalsIgnoreCase(str);
    }

    public boolean hasClassFeature(String str) {
        for (int i = 0; i < this.classFeatures.size(); i++) {
            if (this.classFeatures.get(i).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    public int getClassLevel(String str) {
        for (int i = 0; i < this.classList.size(); i++) {
            if (this.classList.get(i).className.equalsIgnoreCase(str)) {
                return this.classList.get(i).level;
            }
        }
        return 0;
    }

    public int getTotalLevel() {
        int i = 0;
        for (int i2 = 0; i2 < this.classList.size(); i2++) {
            i += this.classList.get(i2).level;
        }
        return i;
    }

    public int getStandardProgressionCasterLevel() {
        int i = 0;
        for (int i2 = 0; i2 < this.classList.size(); i2++) {
            if (this.classList.get(i2).spellProgression >= 0 && this.classList.get(i2).spellProgression < 3) {
                i += this.classList.get(i2).level / (this.classList.get(i2).spellProgression + 1);
            }
        }
        return i;
    }

    public int getExtraAbilityModifierToInitiative() {
        return this.abilityModifierToInitiative;
    }

    public void setExtraAbilityModifierToInitiative(int i) {
        this.abilityModifierToInitiative = i;
    }

    public int[] getAbilityScoreMaximums() {
        return this.abilityScoreMaximum;
    }

    public boolean hasResource(String str) {
        for (int i = 0; i < this.resourceList.size(); i++) {
            if (this.resourceList.get(i).name.equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    public ResourceEntry getResourceByName(String str) {
        for (int i = 0; i < this.resourceList.size(); i++) {
            if (this.resourceList.get(i).name.equalsIgnoreCase(str)) {
                return this.resourceList.get(i);
            }
        }
        return null;
    }

    public int getSpellProgression() {
        int i = -1;
        for (int i2 = 0; i2 < this.classList.size(); i2++) {
            if (this.classList.get(i2).spellProgression != 0) {
                int i3 = 1;
                if (this.classList.get(i2).spellProgression == 1) {
                    if ((i >= 0 && i != 1) || this.classList.get(i2).roundUp) {
                        return 5;
                    }
                } else {
                    i3 = 2;
                    if (this.classList.get(i2).spellProgression != 2) {
                        continue;
                    } else if ((i >= 0 && i != 2) || this.classList.get(i2).roundUp) {
                        return 5;
                    }
                }
                i = i3;
            } else {
                if (i >= 0 && i != 0) {
                    return 5;
                }
                i = 0;
            }
        }
        return i;
    }

    public int getCasterLevel() {
        int casterLevel = 0;
        for (int i = 0; i < this.classList.size(); i++) {
            casterLevel += this.classList.get(i).getCasterLevel();
        }
        return casterLevel;
    }

    public int getEffectiveCasterLevel() {
        int effectiveCasterLevel = 0;
        for (int i = 0; i < this.classList.size(); i++) {
            effectiveCasterLevel += this.classList.get(i).getEffectiveCasterLevel();
        }
        return effectiveCasterLevel;
    }

    public List<String> getListOfResourceNames() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.resourceList.size(); i++) {
            arrayList.add(this.resourceList.get(i).name);
        }
        return arrayList;
    }

    public List<ResourceEntry> getResourceList() {
        return this.resourceList;
    }

    public ResourceEntry getResourceEntryWithDisplayCode(int i) {
        for (int i2 = 0; i2 < this.resourceList.size(); i2++) {
            if (this.resourceList.get(i2).displayCode == i) {
                return this.resourceList.get(i2);
            }
        }
        return null;
    }

    public static class ResourceEntry {
        public int current;
        public int dieSize;
        public int displayCode;
        public String displayName;
        public int max;
        public String name;
        public int reset;
        public int restoreLong;
        public int restoreShort;
        public int typeCode;

        public ResourceEntry() {
            this.name = "";
            this.displayName = "";
            this.max = 0;
            this.current = 0;
            this.dieSize = 0;
            this.reset = 2;
            this.restoreShort = 0;
            this.restoreLong = 0;
            this.displayCode = -1;
            this.typeCode = 0;
        }

        public ResourceEntry(String str) {
            this();
            if (str != null) {
                ArrayList<String> arrayList = new ArrayList<>(Arrays.asList(str.split(CustomData.subdivider)));
                if (arrayList.size() >= 9) {
                    this.name = arrayList.get(0);
                    this.displayName = arrayList.get(1);
                    try {
                        this.max = Integer.parseInt(arrayList.get(2));
                        this.current = Integer.parseInt(arrayList.get(3));
                        this.dieSize = Integer.parseInt(arrayList.get(4));
                        this.reset = Integer.parseInt(arrayList.get(5));
                        this.restoreShort = Integer.parseInt(arrayList.get(6));
                        this.restoreLong = Integer.parseInt(arrayList.get(7));
                        this.displayCode = Integer.parseInt(arrayList.get(8));
                    } catch (Exception unused) {
                    }
                    if (arrayList.size() == 10) {
                        try {
                            this.typeCode = Integer.parseInt(arrayList.get(9));
                        } catch (Exception unused2) {
                        }
                    }
                }
            }
        }

        public String getDisplayName() {
            return this.displayName.isEmpty() ? this.name : this.displayName;
        }

        public void setCurrentToMax() {
            this.current = this.max;
        }

        public String toString() {
            return this.name + CustomData.subdivider + this.displayName + CustomData.subdivider + this.max + CustomData.subdivider + this.current + CustomData.subdivider + this.dieSize + CustomData.subdivider + this.reset + CustomData.subdivider + this.restoreShort + CustomData.subdivider + this.restoreLong + CustomData.subdivider + this.displayCode + CustomData.subdivider + this.typeCode;
        }
    }

    public class ClassEntry {
        public String archetype;
        public String className;
        public int level;
        public boolean roundUp;
        public int spellProgression;

        public ClassEntry() {
            this.className = "";
            this.archetype = "";
            this.level = 0;
            this.spellProgression = -1;
            this.roundUp = false;
        }

        public ClassEntry(CustomData customData, String str) {
            this();
            if (str != null) {
                ArrayList<String> arrayList = new ArrayList<>(Arrays.asList(str.split(CustomData.subdivider)));
                if (arrayList.size() < 4 || arrayList.size() > 5) {
                    return;
                }
                this.className = arrayList.get(0);
                this.archetype = arrayList.get(1);
                try {
                    this.level = Integer.parseInt(arrayList.get(2));
                    this.spellProgression = Integer.parseInt(arrayList.get(3));
                } catch (Exception unused) {
                }
                if (arrayList.size() == 5) {
                    this.roundUp = arrayList.get(4).equals("1");
                }
            }
        }

        public String toString() {
            return this.className + CustomData.subdivider + this.archetype + CustomData.subdivider + this.level + CustomData.subdivider + this.spellProgression + CustomData.subdivider + (this.roundUp ? "1" : "0");
        }

        public int getCasterLevel() {
            int i;
            int i2 = this.spellProgression;
            if (i2 < 0 || i2 >= 3 || (i = this.level) <= 0) {
                return 0;
            }
            return i;
        }

        public int getEffectiveCasterLevel() {
            int i;
            int i2 = this.spellProgression;
            if (i2 < 0 || i2 >= 3 || (i = this.level) <= 0) {
                return 0;
            }
            if (this.roundUp) {
                return (int) Math.ceil(((double) i) / (((double) i2) + 1.0d));
            }
            return i / (i2 + 1);
        }
    }
}
