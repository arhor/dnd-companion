package io.github.arhor.dnd.companion.domain;

import android.util.Log;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class Character {
    public CharacterStats abilityScores;
    public int armorBonus;
    public int backgroundCode;
    public int baseSpeed;
    public int castingStatCode;
    public int characterNumber;
    public CharacterResources classResource;
    public MulticlassData classTracker;
    public CustomClass.CustomArchetype creationArchetype;
    public boolean creationArmor;
    public int creationFeatSelections;
    public int currentHealth;
    public int currentTempHP;
    public CustomData customData;
    public int deathSaveFailures;
    public int deathSaveSuccesses;
    public CharacterFeats featCode;
    public CharacterHitDice hitDiceList;
    public int improvedInitiative;
    public int initMiscMod;
    public int maxDex;
    public int maxHealth;
    public int miscArmorBonus;
    public int miscSpellAttackBonus;
    public int miscSpellDCBonus;
    public String movementMode;
    public CharacterNotes noteList;
    public int offenseAbilityDisplay;
    public int[] pagePosition;
    public int proficiencyBonus;
    public int raceCode;
    public int saveToDB;
    public int shieldBonus;
    public boolean showDeathSaves;
    public CharacterSkills skillInfo;
    public int speedMiscMod;
    public CharacterSpells spellList;
    public HashMap<String, String> storedStrings;
    public int subraceCode;
    public int totalCharacters;
    public int unarmoredDefense;
    public AttackPane weaponList;

    public Character(Character characterVar) {
        int[] iArr = {1, 2, 3, 4, 5};
        this.pagePosition = iArr;
        this.creationArmor = true;
        this.characterNumber = characterVar.characterNumber;
        this.proficiencyBonus = characterVar.proficiencyBonus;
        this.miscSpellAttackBonus = characterVar.miscSpellAttackBonus;
        this.miscSpellDCBonus = characterVar.miscSpellDCBonus;
        this.castingStatCode = characterVar.castingStatCode;
        this.offenseAbilityDisplay = characterVar.offenseAbilityDisplay;
        this.initMiscMod = characterVar.initMiscMod;
        this.improvedInitiative = characterVar.improvedInitiative;
        this.currentHealth = characterVar.currentHealth;
        this.maxHealth = characterVar.maxHealth;
        this.currentTempHP = characterVar.currentTempHP;
        this.armorBonus = characterVar.armorBonus;
        this.shieldBonus = characterVar.shieldBonus;
        this.miscArmorBonus = characterVar.miscArmorBonus;
        this.maxDex = characterVar.maxDex;
        this.baseSpeed = characterVar.baseSpeed;
        this.speedMiscMod = characterVar.speedMiscMod;
        this.movementMode = characterVar.movementMode;
        this.showDeathSaves = characterVar.showDeathSaves;
        this.deathSaveSuccesses = characterVar.deathSaveSuccesses;
        this.deathSaveFailures = characterVar.deathSaveFailures;
        this.raceCode = characterVar.raceCode;
        this.subraceCode = characterVar.subraceCode;
        this.backgroundCode = characterVar.backgroundCode;
        this.unarmoredDefense = characterVar.unarmoredDefense;
        int[] iArr2 = characterVar.pagePosition;
        iArr[0] = iArr2[0];
        iArr[1] = iArr2[1];
        iArr[2] = iArr2[2];
        iArr[3] = iArr2[3];
        iArr[4] = iArr2[4];
        this.featCode = new CharacterFeats(characterVar.featCode.print(false));
        this.classTracker = new MulticlassData(characterVar.classTracker.print(false));
        this.weaponList = new AttackPane(characterVar.weaponList.print(false));
        this.abilityScores = new CharacterStats(characterVar.abilityScores.print(false));
        this.skillInfo = new CharacterSkills(characterVar.skillInfo.print(false));
        this.spellList = new CharacterSpells(characterVar.spellList.print(false));
        this.noteList = new CharacterNotes(characterVar.noteList.print(false));
        this.hitDiceList = new CharacterHitDice(characterVar.hitDiceList.print(false));
        this.classResource = new CharacterResources(characterVar.classResource.print(false));
        this.customData = new CustomData(characterVar.customData.print());
        this.storedStrings = new HashMap<>();
        this.creationFeatSelections = characterVar.creationFeatSelections;
        this.creationArchetype = characterVar.creationArchetype;
        this.creationArmor = characterVar.creationArmor;
        this.saveToDB = 4095;
    }

    public Character() {
        int[] iArr = {1, 2, 3, 4, 5};
        this.pagePosition = iArr;
        this.creationArmor = true;
        this.characterNumber = 1;
        this.proficiencyBonus = 2;
        this.miscSpellAttackBonus = 0;
        this.miscSpellDCBonus = 0;
        this.castingStatCode = 3;
        this.offenseAbilityDisplay = 0;
        this.initMiscMod = 0;
        this.improvedInitiative = 0;
        this.currentHealth = 10;
        this.maxHealth = 10;
        this.currentTempHP = 0;
        this.armorBonus = 10;
        this.shieldBonus = 0;
        this.miscArmorBonus = 0;
        this.maxDex = 10;
        this.baseSpeed = 30;
        this.speedMiscMod = 0;
        this.movementMode = "Speed";
        this.showDeathSaves = true;
        this.deathSaveSuccesses = 0;
        this.deathSaveFailures = 0;
        this.raceCode = -1;
        this.subraceCode = -1;
        this.backgroundCode = -1;
        this.unarmoredDefense = 0;
        iArr[0] = 1;
        iArr[1] = 2;
        iArr[2] = 3;
        iArr[3] = 4;
        iArr[4] = 5;
        this.featCode = new CharacterFeats();
        this.classTracker = new MulticlassData();
        this.weaponList = new AttackPane();
        this.abilityScores = new CharacterStats(10, 11, 12, 13, 14, 15);
        this.skillInfo = new CharacterSkills();
        this.spellList = new CharacterSpells();
        this.noteList = new CharacterNotes();
        this.hitDiceList = new CharacterHitDice();
        this.classResource = new CharacterResources();
        this.customData = new CustomData();
        this.storedStrings = new HashMap<>();
        this.creationFeatSelections = 0;
        this.creationArchetype = null;
        this.saveToDB = 4095;
    }

    public boolean hasClassFeature(String str, String str2) {
        return true;
    }

    public boolean setOffenseResource(int i, int i2) {
        return true;
    }

    public void updateCharacter(Character characterVar) {
        this.characterNumber = characterVar.characterNumber;
        this.proficiencyBonus = characterVar.proficiencyBonus;
        this.miscSpellAttackBonus = characterVar.miscSpellAttackBonus;
        this.miscSpellDCBonus = characterVar.miscSpellDCBonus;
        this.castingStatCode = characterVar.castingStatCode;
        this.offenseAbilityDisplay = characterVar.offenseAbilityDisplay;
        this.initMiscMod = characterVar.initMiscMod;
        this.improvedInitiative = characterVar.improvedInitiative;
        this.currentHealth = characterVar.currentHealth;
        this.maxHealth = characterVar.maxHealth;
        this.currentTempHP = characterVar.currentTempHP;
        this.armorBonus = characterVar.armorBonus;
        this.shieldBonus = characterVar.shieldBonus;
        this.miscArmorBonus = characterVar.miscArmorBonus;
        this.maxDex = characterVar.maxDex;
        this.baseSpeed = characterVar.baseSpeed;
        this.speedMiscMod = characterVar.speedMiscMod;
        this.movementMode = characterVar.movementMode;
        this.showDeathSaves = characterVar.showDeathSaves;
        this.deathSaveSuccesses = characterVar.deathSaveSuccesses;
        this.deathSaveFailures = characterVar.deathSaveFailures;
        this.raceCode = characterVar.raceCode;
        this.subraceCode = characterVar.subraceCode;
        this.backgroundCode = characterVar.backgroundCode;
        this.unarmoredDefense = characterVar.unarmoredDefense;
        int[] iArr = this.pagePosition;
        int[] iArr2 = characterVar.pagePosition;
        iArr[0] = iArr2[0];
        iArr[1] = iArr2[1];
        iArr[2] = iArr2[2];
        iArr[3] = iArr2[3];
        iArr[4] = iArr2[4];
        this.featCode = new CharacterFeats(characterVar.featCode.print(false));
        this.classTracker = new MulticlassData(characterVar.classTracker.print(false));
        this.weaponList = new AttackPane(characterVar.weaponList.print(false));
        this.abilityScores = new CharacterStats(characterVar.abilityScores.print(false));
        this.skillInfo = new CharacterSkills(characterVar.skillInfo.print(false));
        this.spellList = new CharacterSpells(characterVar.spellList.print(false));
        this.noteList = new CharacterNotes(characterVar.noteList.print(false));
        this.hitDiceList = new CharacterHitDice(characterVar.hitDiceList.print(false));
        this.classResource = new CharacterResources(characterVar.classResource.print(false));
        this.customData = new CustomData(characterVar.customData.print());
        this.storedStrings = new HashMap<>();
        this.creationFeatSelections = characterVar.creationFeatSelections;
    }

    public boolean isCaster() {
        int i;
        if (this.featCode.contains(21) || this.featCode.contains(30)) {
            return true;
        }
        for (int i2 = 0; i2 < this.classTracker.totalClasses; i2++) {
            int i3 = this.classTracker.getClass(i2);
            int classLevel = this.classTracker.getClassLevel(i3);
            int archetype = this.classTracker.getArchetype(i3);
            int i4 = this.raceCode;
            if ((i4 == 1 && ((i = this.subraceCode) == 0 || i == 2 || i == 3)) || ((i4 == 5 && this.subraceCode == 0) || i4 == 10 || i4 == 11 || i3 == 0 || i3 == 3 || i3 == 5 || i3 == 6 || i3 == 10 || i3 == 11)) {
                return true;
            }
            if (classLevel >= 2 && (i3 == 8 || i3 == 9)) {
                return true;
            }
            if (classLevel >= 3 && archetype == 2 && (i3 == 1 || i3 == 2 || i3 == 7)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0029  */
    /* JADX WARN: Code duplicated, block: B:42:0x005e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0065  */
    /* JADX WARN: Code duplicated, block: B:47:0x0073  */
    /* JADX WARN: Code duplicated, block: B:55:0x0080  */
    /* JADX WARN: Code duplicated, block: B:67:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x0099  */
    /* JADX WARN: Code duplicated, block: B:93:0x009a A[SYNTHETIC] */
    public int getMaxArmor() {
        int i;
        int i2;
        int i3;
        int archetype;
        int i4 = this.classTracker.getClass(0);
        int archetype2 = this.classTracker.getArchetype(i4);
        if (i4 != 0) {
            if (i4 == 1) {
                return 3;
            }
            if (i4 != 2) {
                if (i4 != 3) {
                    if (i4 != 4) {
                        if (i4 == 5) {
                            if (archetype2 != 1) {
                                i = 1;
                            }
                        } else if (i4 != 6) {
                            if (i4 != 7) {
                                if (i4 == 8) {
                                    return 3;
                                }
                                if (i4 != 9) {
                                    if (i4 != 10 && i4 == 11) {
                                        i = 1;
                                    }
                                }
                            }
                        }
                    }
                }
                i = 0;
            } else {
                i = 1;
            }
            if (i < 2 && this.raceCode == 0 && this.subraceCode == 1) {
                i = 2;
            }
            if (this.classTracker.totalClasses > 1) {
                for (i2 = 1; i2 < this.classTracker.totalClasses; i2++) {
                    i3 = this.classTracker.getClass(i2);
                    archetype = this.classTracker.getArchetype(i3);
                    if (i3 == 0) {
                        if (archetype != 1 || archetype == 3 || archetype == 4 || archetype == 6) {
                            return 3;
                        }
                        if (i < 2) {
                            i = 2;
                        }
                    } else if (i3 != 1 || i3 == 6 || i3 == 8 || i3 == 9 || (i3 == 5 && archetype == 1)) {
                        if (i < 2) {
                            i = 2;
                        }
                    } else if ((i3 == 2 || i3 == 5 || i3 == 10) && i < 1) {
                        i = 1;
                    }
                }
            }
            if (i >= 3 && this.featCode.contains(13)) {
                return 3;
            }
            if (i >= 2 && this.featCode.contains(25)) {
                return 2;
            }
            if (i < 1 || !this.featCode.contains(17)) {
                return i;
            }
            return 1;
        }
        if (archetype2 == 1 || archetype2 == 3 || archetype2 == 4 || archetype2 == 6) {
            return 3;
        }
        i = 2;
        if (i < 2) {
            i = 2;
        }
        if (this.classTracker.totalClasses > 1) {
            i2 = 1;
            while (i2 < this.classTracker.totalClasses) {
                i3 = this.classTracker.getClass(i2);
                archetype = this.classTracker.getArchetype(i3);
                if (i3 == 0) {
                    if (archetype != 1) {
                    }
                    return 3;
                }
                if (i3 != 1) {
                    if (i < 2) {
                        i = 2;
                    }
                } else if (i < 2) {
                    i = 2;
                }
                i2++;
            }
        }
        if (i >= 3) {
        }
        if (i >= 2) {
        }
        if (i < 1) {
        }
        return i;
    }

    public void forceFullSave() {
        this.featCode.saveData = true;
        this.classTracker.saveData = true;
        this.weaponList.saveData = true;
        this.abilityScores.saveData = true;
        this.skillInfo.saveData = true;
        this.spellList.saveData = true;
        this.noteList.saveData = true;
        this.hitDiceList.saveData = true;
        this.classResource.saveData = true;
        this.saveToDB = 4095;
    }

    public boolean isClass(String str) {
        return this.customData.isClass(str);
    }

    public boolean isRace(String str) {
        return this.customData.isRace(str);
    }

    public boolean isSubrace(String str) {
        return this.customData.isSubrace(str);
    }

    public boolean isBackground(String str) {
        return this.customData.isBackground(str);
    }

    public boolean isArchetype(String str) {
        return this.customData.isArchetype(str);
    }

    public boolean isArchetype(String str, String str2) {
        return this.customData.isArchetype(str, str2);
    }

    public String getArchetypeNameForClass(String str) {
        return this.customData.getArchetypeNameForClass(str);
    }

    public boolean hasArchetypeForClass(String str) {
        return this.customData.hasArchetypeForClass(str);
    }

    public boolean hasClassFeature(String str) {
        return this.customData.hasClassFeature(str);
    }

    public int getClassLevel(String str) {
        return this.customData.getClassLevel(str);
    }

    public int getHighestSpellSlot() {
        int[] allCustomSlots = this.spellList.getAllCustomSlots();
        int i = 0;
        for (int i2 = 0; i2 < 9; i2++) {
            if (allCustomSlots[i2] > 0) {
                i = i2 + 1;
            }
        }
        return Math.max(i, (this.customData.getStandardProgressionCasterLevel() + 1) / 2);
    }

    public int getCustomSpellSlotsAtLevel(int i) {
        if (i < 1 || i > 9) {
            return 0;
        }
        return this.spellList.custom_slots[i - 1];
    }

    public String printFeatCodeAndCustomData(boolean z) {
        return this.featCode.print(z) + CustomData.separator + this.customData.print();
    }

    public boolean hasArmorProficiency(String str) {
        if (this.noteList.getNote(1).toLowerCase().contains(str.toLowerCase())) {
            return true;
        }
        String lowerCase = str.toLowerCase();
        if (!lowerCase.equals("spiked armor") && lowerCase.contains(" armor")) {
            lowerCase = lowerCase.replace(" armor", "");
        }
        List<String> listAsList = new ArrayList<>(Arrays.asList("padded", "leather", "studded leather"));
        List<String> listAsList2 = new ArrayList<>(Arrays.asList("hide", "chain shirt", "scale mail", "spiked armor", "breastplate", "half plate"));
        List<String> listAsList3 = new ArrayList<>(Arrays.asList("ring mail", "chain mail", "splint", "plate"));
        if (listAsList.contains(lowerCase)) {
            return this.noteList.getNote(1).toLowerCase().contains("light armor");
        }
        if (listAsList2.contains(lowerCase)) {
            return this.noteList.getNote(1).toLowerCase().contains("medium armor");
        }
        if (listAsList3.contains(lowerCase)) {
            return this.noteList.getNote(1).toLowerCase().contains("heavy armor");
        }
        return false;
    }

    public boolean hasWeaponProficiency(String str, CustomManager customManager) {
        if (this.noteList.getNote(2).toLowerCase().contains(str.toLowerCase())) {
            return true;
        }
        if (customManager == null) {
            Log.i("Weapon Check", "Manager is NULL");
            return false;
        }
        CustomWeapon customWeaponByName = customManager.getCustomWeaponByName(str);
        if (customWeaponByName != null) {
            if (customWeaponByName.getType() == 1) {
                return this.noteList.getNote(2).toLowerCase().contains("simple weapons");
            }
            if (customWeaponByName.getType() == 2) {
                return this.noteList.getNote(2).toLowerCase().contains("martial weapons");
            }
        }
        return false;
    }

    public void setArchetypeForClass(CustomClass.CustomArchetype customArchetype) {
        this.customData.setArchetypeForClass(customArchetype);
    }

    public void showResourceByName(String str) {
        this.customData.displayResourceWithCode(str, 303);
    }

    public void setOrModifyGlobalAttackBonus(boolean z, int i, int i2, boolean z2, int i3) {
        if (z2) {
            this.customData.setOrModifyGlobalAttackBonus(z, i, i2, i3);
        } else {
            this.customData.setOrModifyGlobalDamageBonus(z, i, i2, i3);
        }
    }

    public void setOrModifyHitPointLevelUpBonus(boolean z, int i) {
        this.customData.setOrModifyHitPointLevelUpBonus(z, i);
    }

    public void setExtraAbilityModifierToInitiative(int i) {
        this.customData.setExtraAbilityModifierToInitiative(i);
    }

    public void setOrAppendStoredString(boolean z, String str, String str2) {
        String str3;
        if (!z && this.storedStrings.containsKey(str)) {
            str3 = this.storedStrings.get(str);
        } else {
            str3 = "";
        }
        this.storedStrings.put(str, str3 + str2);
    }

    public void appendStoredStringWithSeparator(String str, String str2, String str3) {
        String str4;
        if (!this.storedStrings.containsKey(str)) {
            str4 = "";
        } else {
            str4 = this.storedStrings.get(str);
        }
        if (str4.length() > 0) {
            str4 = str4 + str3;
        }
        this.storedStrings.put(str, str4 + str2);
    }

    public void addClassFeature(String str) {
        this.customData.addClassFeature(str);
    }

    public void removeClassFeature(String str) {
        this.customData.removeClassFeature(str);
    }

    public void setOrModifyAbilityScoreMax(boolean z, int i, int i2) {
        this.customData.setOrModifyAbilityScoreMax(z, i, i2);
    }

    public void addArmorProficiencies(List<String> list) {
        for (int i = 0; i < list.size(); i++) {
            if (!this.noteList.getNote(1).toLowerCase().contains(list.get(i))) {
                this.noteList.appendNote(1, list.get(i) + '\n');
            }
        }
    }

    public void addWeaponProficiencies(List<String> list) {
        for (int i = 0; i < list.size(); i++) {
            if (!this.noteList.getNote(2).toLowerCase().contains(list.get(i))) {
                this.noteList.appendNote(2, list.get(i) + '\n');
            }
        }
    }

    public void addToolProficiencies(List<String> list) {
        for (int i = 0; i < list.size(); i++) {
            if (!this.noteList.getNote(3).toLowerCase().contains(list.get(i))) {
                this.noteList.appendNote(3, list.get(i) + '\n');
            }
        }
    }

    public void addLanguagesKnown(List<String> list) {
        for (int i = 0; i < list.size(); i++) {
            if (!this.noteList.getNote(4).toLowerCase().contains(list.get(i))) {
                this.noteList.appendNote(4, list.get(i) + '\n');
            }
        }
    }

    public void addCurrency(int[] iArr) {
        if (iArr.length == 5) {
            for (int i = 0; i < 5; i++) {
                CharacterNotes characternotes = this.noteList;
                characternotes.setResource(i, characternotes.getResource(i) + iArr[i]);
            }
        }
    }

    public void addWeapon(CustomWeapon customWeapon, List<CustomWeapon> list, List<CustomWeapon> list2) {
        if (customWeapon == null) {
            return;
        }
        int i = customWeapon.dieNumber;
        int i2 = customWeapon.dieSize;
        if ((customWeapon.name.equalsIgnoreCase("unarmed strike") || (list != null && list.contains(customWeapon))) && i * i2 < this.customData.unarmoredStrikeDieNumber * this.customData.unarmoredStrikeDieSize) {
            i = this.customData.unarmoredStrikeDieNumber;
            i2 = this.customData.unarmoredStrikeDieSize;
        }
        this.weaponList.addWeapon(customWeapon.getCapitalizedName(), customWeapon.getDistanceAsString(), customWeapon.getDamageTypeCode(), (customWeapon.getRange() == 2 || ((customWeapon.finesse || (list2 != null && list2.contains(customWeapon))) && this.abilityScores.getScore(1) > this.abilityScores.getScore(0))) ? 1 : 0, i, i2, customWeapon.getHanded(), customWeapon.getRange());
    }

    public void updateCasterLevel() {
        int spellProgression = this.customData.getSpellProgression();
        if (spellProgression == 5) {
            this.spellList.progression = 0;
            this.spellList.caster_level = this.customData.getEffectiveCasterLevel();
        } else {
            this.spellList.progression = spellProgression;
            this.spellList.caster_level = this.customData.getCasterLevel();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0044  */
    public void updateFeatCodesAndCustomData(String str) {
        String str2;
        String strSubstring = "";
        if (str == null) {
            str2 = "";
        } else {
            ArrayList<String> arrayList = new ArrayList<>(Arrays.asList(str.split(CustomData.separator)));
            if (arrayList.isEmpty()) {
                str2 = "";
            } else {
                String str3 = arrayList.get(0);
                if (str.length() > arrayList.get(0).length() + 1) {
                    strSubstring = str.substring(arrayList.get(0).length() + 1);
                }
                str2 = strSubstring;
                strSubstring = str3;
            }
        }
        this.featCode = new CharacterFeats(strSubstring);
        this.customData = new CustomData(str2);
    }

    public int getArmorTypeValueFromMaxDex() {
        int i = this.maxDex;
        if (i == 0) {
            return 3;
        }
        if (i <= 0 || i >= 10) {
            return this.armorBonus > 10 ? 1 : 0;
        }
        return 2;
    }

    public int getResourceValue(int i) {
        CustomData.ResourceEntry resourceByName = this.customData.getResourceByName(getResourceNameByCode(i));
        if (resourceByName == null) {
            return 0;
        }
        return resourceByName.max;
    }

    public boolean setResourceValue(int i, int i2) {
        boolean z;
        String resourceNameByCode = getResourceNameByCode(i);
        if (this.customData.hasResource(resourceNameByCode)) {
            z = true;
        } else {
            this.customData.addResource(resourceNameByCode);
            z = false;
        }
        this.customData.getResourceByName(resourceNameByCode).max = i2;
        return z;
    }

    public int getResourceRemaining(int i) {
        CustomData.ResourceEntry resourceByName = this.customData.getResourceByName(getResourceNameByCode(i));
        if (resourceByName == null) {
            return 0;
        }
        return resourceByName.current;
    }

    public boolean setResourceRemaining(int i, int i2) {
        boolean z;
        String resourceNameByCode = getResourceNameByCode(i);
        if (this.customData.hasResource(resourceNameByCode)) {
            z = true;
        } else {
            this.customData.addResource(resourceNameByCode);
            z = false;
        }
        this.customData.getResourceByName(resourceNameByCode).current = i2;
        return z;
    }

    public boolean setResourceRemainingToMax(int i) {
        boolean z;
        String resourceNameByCode = getResourceNameByCode(i);
        if (this.customData.hasResource(resourceNameByCode)) {
            z = true;
        } else {
            this.customData.addResource(resourceNameByCode);
            z = false;
        }
        this.customData.getResourceByName(resourceNameByCode).setCurrentToMax();
        return z;
    }

    public int getResourceExtra(int i) {
        CustomData.ResourceEntry resourceByName = this.customData.getResourceByName(getResourceNameByCode(i));
        if (resourceByName == null) {
            return 0;
        }
        return resourceByName.dieSize;
    }

    public boolean setResourceExtra(int i, int i2) {
        boolean z;
        String resourceNameByCode = getResourceNameByCode(i);
        if (this.customData.hasResource(resourceNameByCode)) {
            z = true;
        } else {
            this.customData.addResource(resourceNameByCode);
            z = false;
        }
        this.customData.getResourceByName(resourceNameByCode).dieSize = i2;
        return z;
    }

    public String getResourceName(int i) {
        CustomData.ResourceEntry resourceByName = this.customData.getResourceByName(getResourceNameByCode(i));
        if (resourceByName == null) {
            return "";
        }
        return resourceByName.getDisplayName();
    }

    public boolean setResourceName(int i, String str) {
        return this.classResource.setName(i, str);
    }

    public boolean getResourceWithDisplayCodeIsSpendable(int i) {
        CustomData.ResourceEntry resourceEntryWithDisplayCode = this.customData.getResourceEntryWithDisplayCode(i);
        return resourceEntryWithDisplayCode != null && resourceEntryWithDisplayCode.typeCode == 0;
    }

    public int getOffenseResource(int i) {
        CustomData.ResourceEntry resourceEntryWithDisplayCode = this.customData.getResourceEntryWithDisplayCode(i + 301);
        if (resourceEntryWithDisplayCode == null) {
            return 0;
        }
        for (int i2 = 1; i2 < 13; i2++) {
            if (getResourceNameByCode(i2).equalsIgnoreCase(resourceEntryWithDisplayCode.name)) {
                return i2;
            }
        }
        return 0;
    }

    public boolean setOffenseResourceWithRemaining(int i, int i2, int i3) {
        if (i < 0 || i > 2) {
            return false;
        }
        String resourceNameByCode = getResourceNameByCode(i2);
        if (resourceNameByCode.isEmpty()) {
            return false;
        }
        if (!this.customData.hasResource(resourceNameByCode)) {
            this.customData.addResource(resourceNameByCode);
        }
        CustomData.ResourceEntry resourceByName = this.customData.getResourceByName(getResourceNameByCode(i2));
        if (resourceByName == null) {
            return false;
        }
        resourceByName.max = i3;
        resourceByName.current = i3;
        this.customData.displayResourceWithCode(resourceNameByCode, i + 301);
        return true;
    }

    public String getResourceNameByCode(int i) {
        if (i == 1) {
            return "Rage";
        }
        if (i == 2) {
            return "Inspiration";
        }
        if (i == 3) {
            return "Channel Divinity";
        }
        if (i == 4) {
            return "Wild Shape";
        }
        if (i == 5) {
            return "Action Surge";
        }
        if (i == 6) {
            return "Indomitable";
        }
        if (i == 7) {
            return "Superiority Dice";
        }
        if (i == 8) {
            return "Ki Points";
        }
        if (i == 9) {
            return "Cleansing Touch";
        }
        if (i == 10) {
            return "Lay on Hands";
        }
        if (i == 11) {
            return "Sneak Attack";
        }
        if (i == 12) {
            return "Sorcery Points";
        }
        return "";
    }

    public List<String> getListOfResourcesToDisplay() {
        return this.customData.getListOfResourceNames();
    }

    public void transferResourcesToCustomData() {
        if (this.classResource.data.size() <= 0) {
            return;
        }
        String resourceNameByCode = "";
        for (int i = 0; i < this.classResource.data.size(); i++) {
            CharacterResources.Resource resourceVar = this.classResource.data.get(i);
            CustomData.ResourceEntry resourceEntry = new CustomData.ResourceEntry();
            if (resourceVar.id > 0 && resourceVar.id < 13) {
                resourceEntry.name = getResourceNameByCode(resourceVar.id);
                if (resourceVar.id == 11) {
                    resourceEntry.typeCode = 1;
                }
            } else {
                resourceEntry.name = resourceVar.name;
                resourceNameByCode = resourceVar.name;
            }
            resourceEntry.max = resourceVar.value;
            resourceEntry.dieSize = resourceVar.extra;
            resourceEntry.current = resourceVar.remaining;
            this.customData.getResourceList().add(resourceEntry);
        }
        if (this.classResource.offense[2] > 0) {
            if (this.classResource.offense[2] < 13) {
                resourceNameByCode = getResourceNameByCode(this.classResource.offense[2]);
            }
            this.customData.displayResourceWithCode(resourceNameByCode, 303);
        } else {
            this.customData.getResourceEntryWithDisplayCode(303).displayCode = -1;
        }
        this.classResource.data.clear();
    }
}
