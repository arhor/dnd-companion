package io.github.arhor.dnd.companion.domain;

import android.util.Log;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CustomListContainer {
    public boolean repeat = false;
    public int version = 0;
    public List<CustomBackground> backgrounds = new ArrayList<>();
    public List<CustomRace> races = new ArrayList<>();
    public List<CustomSubRace> subraces = new ArrayList<>();
    public List<CustomClass> classes = new ArrayList<>();
    public List<CustomArchetype> archetypes = new ArrayList<>();
    public List<CustomSharedFeature> sharedFeatures = new ArrayList<>();
    public List<CustomMenu> sharedFeatureMenus = new ArrayList<>();
    public List<CustomMenuEntry> menuEntries = new ArrayList<>();
    public List<CustomFeat> feats = new ArrayList<>();
    public List<CustomWeapon> weapons = new ArrayList<>();
    public List<CustomArmor> armor = new ArrayList<>();

    public boolean importCustomDataAsJSONObject(JSONObject jSONObject) {
        CustomMenu jSONObjectIntoCustomMenu;
        CustomMenuEntry jSONObjectIntoCustomMenuEntry;
        CustomFeat jSONObjectIntoCustomFeat;
        CustomWeapon jsonObjectIntoCustomWeapon;
        CustomArmor jsonObjectIntoCustomArmor;
        this.version = jSONObject.optInt("version");
        Object objOpt = jSONObject.opt("backgrounds");
        if (objOpt instanceof JSONArray) {
            for (int i = 0; i < ((JSONArray) objOpt).length(); i++) {
                CustomBackground customBackground = new CustomBackground();
                try {
                    customBackground.importCustomBackgroundAsJSONObject(((JSONArray) objOpt).optJSONObject(i));
                    if (customBackground.name.length() > 0) {
                        this.backgrounds.add(customBackground);
                    }
                } catch (Exception unused) {
                }
            }
        } else if (objOpt instanceof JSONObject) {
            CustomBackground customBackground2 = new CustomBackground();
            try {
                customBackground2.importCustomBackgroundAsJSONObject((JSONObject) objOpt);
                if (customBackground2.name.length() > 0) {
                    this.backgrounds.add(customBackground2);
                }
            } catch (Exception unused2) {
            }
        }
        Object objOpt2 = jSONObject.opt("races");
        if (objOpt2 instanceof JSONArray) {
            for (int i2 = 0; i2 < ((JSONArray) objOpt2).length(); i2++) {
                CustomRace customRace = new CustomRace();
                try {
                    customRace.importCustomRaceAsJSONObject(((JSONArray) objOpt2).optJSONObject(i2));
                    if (customRace.name.length() > 0) {
                        this.races.add(customRace);
                    }
                } catch (Exception unused3) {
                }
            }
        } else if (objOpt2 instanceof JSONObject) {
            CustomRace customRace2 = new CustomRace();
            try {
                customRace2.importCustomRaceAsJSONObject((JSONObject) objOpt2);
                if (customRace2.name.length() > 0) {
                    this.races.add(customRace2);
                }
            } catch (Exception unused4) {
            }
        }
        Object objOpt3 = jSONObject.opt("subraces");
        if (objOpt3 instanceof JSONArray) {
            for (int i3 = 0; i3 < ((JSONArray) objOpt3).length(); i3++) {
                CustomSubRace customSubRace = new CustomSubRace();
                try {
                    customSubRace.importCustomSubRaceAsJSONObject(((JSONArray) objOpt3).optJSONObject(i3));
                    if (customSubRace.name.length() > 0) {
                        this.subraces.add(customSubRace);
                    }
                } catch (Exception unused5) {
                }
            }
        } else if (objOpt3 instanceof JSONObject) {
            CustomSubRace customSubRace2 = new CustomSubRace();
            try {
                customSubRace2.importCustomSubRaceAsJSONObject((JSONObject) objOpt3);
                if (customSubRace2.name.length() > 0) {
                    this.subraces.add(customSubRace2);
                }
            } catch (Exception unused6) {
            }
        }
        Object objOpt4 = jSONObject.opt("classes");
        if (objOpt4 instanceof JSONArray) {
            for (int i4 = 0; i4 < ((JSONArray) objOpt4).length(); i4++) {
                CustomClass customClass = new CustomClass();
                try {
                    customClass.importCustomClassAsJSONObject(((JSONArray) objOpt4).optJSONObject(i4));
                    if (customClass.name.length() > 0) {
                        this.classes.add(customClass);
                    }
                } catch (Exception unused7) {
                }
            }
        } else if (objOpt4 instanceof JSONObject) {
            CustomClass customClass2 = new CustomClass();
            try {
                customClass2.importCustomClassAsJSONObject((JSONObject) objOpt4);
                if (customClass2.name.length() > 0) {
                    this.classes.add(customClass2);
                }
            } catch (Exception unused8) {
            }
        }
        Object objOpt5 = jSONObject.opt("archetypes");
        if (objOpt5 instanceof JSONArray) {
            for (int i5 = 0; i5 < ((JSONArray) objOpt5).length(); i5++) {
                CustomArchetype customArchetype = new CustomArchetype();
                try {
                    customArchetype.importCustomArchetypeAsJSONObject(((JSONArray) objOpt5).optJSONObject(i5));
                    if (customArchetype.name.length() > 0) {
                        this.archetypes.add(customArchetype);
                    }
                } catch (Exception unused9) {
                }
            }
        } else if (objOpt5 instanceof JSONObject) {
            CustomArchetype customArchetype2 = new CustomArchetype();
            try {
                customArchetype2.importCustomArchetypeAsJSONObject((JSONObject) objOpt5);
                if (customArchetype2.name.length() > 0) {
                    this.archetypes.add(customArchetype2);
                }
            } catch (Exception unused10) {
            }
        }
        Object objOpt6 = jSONObject.opt("sharedclassfeatures");
        if (objOpt6 instanceof JSONArray) {
            for (int i6 = 0; i6 < ((JSONArray) objOpt6).length(); i6++) {
                CustomSharedFeature customSharedFeature = new CustomSharedFeature();
                try {
                    customSharedFeature.importCustomSharedFeatureAsJSONObject(((JSONArray) objOpt6).optJSONObject(i6));
                    if (customSharedFeature.name.length() > 0) {
                        this.sharedFeatures.add(customSharedFeature);
                    }
                } catch (Exception unused11) {
                }
            }
        } else if (objOpt6 instanceof JSONObject) {
            CustomSharedFeature customSharedFeature2 = new CustomSharedFeature();
            try {
                customSharedFeature2.importCustomSharedFeatureAsJSONObject((JSONObject) objOpt6);
                if (customSharedFeature2.name.length() > 0) {
                    this.sharedFeatures.add(customSharedFeature2);
                }
            } catch (Exception unused12) {
            }
        }
        Object objOpt7 = jSONObject.opt("sharedclassfeaturemenus");
        if (objOpt7 instanceof JSONArray jSONArray) {
            int i7 = 0;
            while (true) {
                if (i7 >= jSONArray.length()) {
                    break;
                }
                CustomMenu jSONObjectIntoCustomMenu2 = CustomMenu.parseJSONObjectIntoCustomMenu(jSONArray.optJSONObject(i7));
                if (jSONObjectIntoCustomMenu2 != null) {
                    jSONObjectIntoCustomMenu2.sharedClassFeatureMenu = true;
                    this.sharedFeatureMenus.add(jSONObjectIntoCustomMenu2);
                }
                i7++;
            }
        } else if ((objOpt7 instanceof JSONObject) && (jSONObjectIntoCustomMenu = CustomMenu.parseJSONObjectIntoCustomMenu((JSONObject) objOpt7)) != null) {
            jSONObjectIntoCustomMenu.sharedClassFeatureMenu = true;
            this.sharedFeatureMenus.add(jSONObjectIntoCustomMenu);
        }
        Object objOpt8 = jSONObject.opt("menuentries");
        if (objOpt8 instanceof JSONArray jSONArray2) {
            int i8 = 0;
            while (true) {
                if (i8 >= jSONArray2.length()) {
                    break;
                }
                CustomMenuEntry jSONObjectIntoCustomMenuEntry2 = CustomMenuEntry.parseJSONObjectIntoCustomMenuEntry(jSONArray2.optJSONObject(i8));
                if (jSONObjectIntoCustomMenuEntry2 != null) {
                    this.menuEntries.add(jSONObjectIntoCustomMenuEntry2);
                }
                i8++;
            }
        } else if ((objOpt8 instanceof JSONObject) && (jSONObjectIntoCustomMenuEntry = CustomMenuEntry.parseJSONObjectIntoCustomMenuEntry((JSONObject) objOpt8)) != null) {
            this.menuEntries.add(jSONObjectIntoCustomMenuEntry);
        }
        Object objOpt9 = jSONObject.opt("feats");
        if (objOpt9 instanceof JSONArray jSONArray3) {
            int i9 = 0;
            while (true) {
                if (i9 >= jSONArray3.length()) {
                    break;
                }
                CustomFeat jSONObjectIntoCustomFeat2 = CustomFeat.parseJSONObjectIntoCustomFeat(jSONArray3.optJSONObject(i9));
                if (jSONObjectIntoCustomFeat2 != null) {
                    this.feats.add(jSONObjectIntoCustomFeat2);
                }
                i9++;
            }
        } else if ((objOpt9 instanceof JSONObject) && (jSONObjectIntoCustomFeat = CustomFeat.parseJSONObjectIntoCustomFeat((JSONObject) objOpt9)) != null) {
            this.feats.add(jSONObjectIntoCustomFeat);
        }
        Object objOpt10 = jSONObject.opt("weapons");
        if (objOpt10 instanceof JSONArray jSONArray4) {
            int i10 = 0;
            while (true) {
                if (i10 >= jSONArray4.length()) {
                    break;
                }
                CustomWeapon jsonObjectIntoCustomWeapon2 = CustomWeapon.parseJsonObjectIntoCustomWeapon(jSONArray4.optJSONObject(i10));
                if (jsonObjectIntoCustomWeapon2 != null) {
                    this.weapons.add(jsonObjectIntoCustomWeapon2);
                }
                i10++;
            }
        } else if ((objOpt10 instanceof JSONObject) && (jsonObjectIntoCustomWeapon = CustomWeapon.parseJsonObjectIntoCustomWeapon((JSONObject) objOpt10)) != null) {
            this.weapons.add(jsonObjectIntoCustomWeapon);
        }
        Object objOpt11 = jSONObject.opt("armor");
        if (objOpt11 instanceof JSONArray jSONArray5) {
            int i11 = 0;
            while (true) {
                if (i11 >= jSONArray5.length()) {
                    break;
                }
                CustomArmor jsonObjectIntoCustomArmor2 = CustomArmor.parseJsonObjectIntoCustomArmor(jSONArray5.optJSONObject(i11));
                if (jsonObjectIntoCustomArmor2 != null) {
                    this.armor.add(jsonObjectIntoCustomArmor2);
                }
                i11++;
            }
        } else if ((objOpt11 instanceof JSONObject) && (jsonObjectIntoCustomArmor = CustomArmor.parseJsonObjectIntoCustomArmor((JSONObject) objOpt11)) != null) {
            this.armor.add(jsonObjectIntoCustomArmor);
        }
        return false;
    }

    public boolean isEmpty() {
        return this.backgrounds.isEmpty() &&
            this.races.isEmpty() &&
            this.subraces.isEmpty() &&
            this.classes.isEmpty() &&
            this.archetypes.isEmpty() &&
            this.sharedFeatures.isEmpty() &&
            this.sharedFeatureMenus.isEmpty() &&
            this.menuEntries.isEmpty() &&
            this.feats.isEmpty() &&
            this.weapons.isEmpty() &&
            this.armor.isEmpty();
    }

    public int getFirstCode() {
        if (!this.backgrounds.isEmpty()) {
            return 0;
        }
        if (!this.races.isEmpty()) {
            return 1;
        }
        if (!this.subraces.isEmpty()) {
            return 2;
        }
        if (!this.classes.isEmpty()) {
            return 3;
        }
        if (!this.archetypes.isEmpty()) {
            return 4;
        }
        if (!this.sharedFeatures.isEmpty()) {
            return 5;
        }
        if (!this.sharedFeatureMenus.isEmpty()) {
            return 6;
        }
        if (!this.menuEntries.isEmpty()) {
            return 7;
        }
        if (!this.feats.isEmpty()) {
            return 8;
        }
        if (!this.weapons.isEmpty()) {
            return 9;
        }
        return !this.armor.isEmpty() ? 10 : -1;
    }

    public Object getFirst() {
        if (!this.backgrounds.isEmpty()) {
            return this.backgrounds.get(0);
        }
        if (!this.races.isEmpty()) {
            return this.races.get(0);
        }
        if (!this.subraces.isEmpty()) {
            return this.subraces.get(0);
        }
        if (!this.classes.isEmpty()) {
            return this.classes.get(0);
        }
        if (!this.archetypes.isEmpty()) {
            return this.archetypes.get(0);
        }
        if (!this.sharedFeatures.isEmpty()) {
            return this.sharedFeatures.get(0);
        }
        if (!this.sharedFeatureMenus.isEmpty()) {
            return this.sharedFeatureMenus.get(0);
        }
        if (!this.menuEntries.isEmpty()) {
            return this.menuEntries.get(0);
        }
        if (!this.feats.isEmpty()) {
            return this.feats.get(0);
        }
        if (!this.weapons.isEmpty()) {
            return this.weapons.get(0);
        }
        if (!this.armor.isEmpty()) {
            return this.armor.get(0);
        }
        return null;
    }

    public Object popFirst() {
        if (!this.backgrounds.isEmpty()) {
            CustomBackground customBackground = this.backgrounds.get(0);
            this.backgrounds.remove(0);
            return customBackground;
        }
        if (!this.races.isEmpty()) {
            CustomRace customRace = this.races.get(0);
            this.races.remove(0);
            return customRace;
        }
        if (!this.subraces.isEmpty()) {
            CustomSubRace customSubRace = this.subraces.get(0);
            this.subraces.remove(0);
            return customSubRace;
        }
        if (!this.classes.isEmpty()) {
            CustomClass customClass = this.classes.get(0);
            this.classes.remove(0);
            return customClass;
        }
        if (!this.archetypes.isEmpty()) {
            CustomArchetype customArchetype = this.archetypes.get(0);
            this.archetypes.remove(0);
            return customArchetype;
        }
        if (!this.sharedFeatures.isEmpty()) {
            CustomSharedFeature customSharedFeature = this.sharedFeatures.get(0);
            this.sharedFeatures.remove(0);
            return customSharedFeature;
        }
        if (!this.sharedFeatureMenus.isEmpty()) {
            CustomMenu customMenu = this.sharedFeatureMenus.get(0);
            this.sharedFeatureMenus.remove(0);
            return customMenu;
        }
        if (!this.menuEntries.isEmpty()) {
            CustomMenuEntry customMenuEntry = this.menuEntries.get(0);
            this.menuEntries.remove(0);
            return customMenuEntry;
        }
        if (!this.feats.isEmpty()) {
            CustomFeat customFeat = this.feats.get(0);
            this.feats.remove(0);
            return customFeat;
        }
        if (!this.weapons.isEmpty()) {
            CustomWeapon customWeapon = this.weapons.get(0);
            this.weapons.remove(0);
            return customWeapon;
        }
        if (this.armor.size() <= 0) {
            return null;
        }
        CustomArmor customArmor = this.armor.get(0);
        this.armor.remove(0);
        return customArmor;
    }

    public String getNameOfTypeAndPosition(int i, int i2) {
        if (i == 0 && this.backgrounds.size() > i2) {
            return this.backgrounds.get(i2).name;
        }
        if (i == 1 && this.races.size() > i2) {
            return this.races.get(i2).name;
        }
        if (i == 2 && this.subraces.size() > i2) {
            return this.subraces.get(i2).name;
        }
        if (i == 3 && this.classes.size() > i2) {
            return this.classes.get(i2).name;
        }
        if (i == 4 && this.archetypes.size() > i2) {
            return this.archetypes.get(i2).name;
        }
        if (i == 5 && this.sharedFeatures.size() > i2) {
            return this.sharedFeatures.get(i2).name;
        }
        if (i == 6 && this.sharedFeatureMenus.size() > i2) {
            return this.sharedFeatureMenus.get(i2).name;
        }
        if (i == 7 && this.menuEntries.size() > i2) {
            return this.menuEntries.get(i2).name;
        }
        if (i == 8 && this.feats.size() > i2) {
            return this.feats.get(i2).name;
        }
        if (i == 9 && this.weapons.size() > i2) {
            return this.weapons.get(i2).name;
        }
        if (i == 10 && this.armor.size() > i2) {
            return this.armor.get(i2).name;
        }
        return "";
    }

    public void removeObjectOfTypeAndPosition(final int type, final int position) {
        if (type == 0 && this.backgrounds.size() > position) {
            this.backgrounds.remove(position);
            return;
        }
        if (type == 1 && this.races.size() > position) {
            this.races.remove(position);
            return;
        }
        if (type == 2 && this.subraces.size() > position) {
            this.subraces.remove(position);
            return;
        }
        if (type == 3 && this.classes.size() > position) {
            this.classes.remove(position);
            return;
        }
        if (type == 4 && this.archetypes.size() > position) {
            this.archetypes.remove(position);
            return;
        }
        if (type == 5 && this.sharedFeatures.size() > position) {
            this.sharedFeatures.remove(position);
            return;
        }
        if (type == 6 && this.sharedFeatureMenus.size() > position) {
            this.sharedFeatureMenus.remove(position);
            return;
        }
        if (type == 7 && this.menuEntries.size() > position) {
            this.menuEntries.remove(position);
            return;
        }
        if (type == 8 && this.feats.size() > position) {
            this.feats.remove(position);
            return;
        }
        if (type == 9 && this.weapons.size() > position) {
            this.weapons.remove(position);
        } else {
            if (type != 10 || this.armor.size() <= position) {
                return;
            }
            this.armor.remove(position);
        }
    }

    public String getFirstName() {
        Object first = getFirst();
        if (first == null) {
            return "";
        }
        if (first instanceof CustomArmor) {
            return ((CustomArmor) first).name;
        }
        if (first instanceof CustomWeapon) {
            return ((CustomWeapon) first).name;
        }
        if (first instanceof CustomFeat) {
            return ((CustomFeat) first).name;
        }
        if (first instanceof CustomMenu) {
            return ((CustomMenu) first).name;
        }
        if (first instanceof CustomSharedFeature) {
            return ((CustomSharedFeature) first).name;
        }
        if (first instanceof CustomMenuEntry) {
            return ((CustomMenuEntry) first).name;
        }
        if (first instanceof CustomArchetype) {
            return ((CustomArchetype) first).name;
        }
        if (first instanceof CustomClass) {
            return ((CustomClass) first).name;
        }
        if (first instanceof CustomSubRace) {
            return ((CustomSubRace) first).name;
        }
        if (first instanceof CustomRace) {
            return ((CustomRace) first).name;
        }
        if (!(first instanceof CustomBackground)) {
            return "";
        }
        return ((CustomBackground) first).name;
    }

    public void removeFirstCustomObject() {
        popFirst();
    }

    public void replaceCustomObject(Object obj) {
        if (obj == null) {
            return;
        }
        int i = 0;
        if (obj instanceof CustomArmor customArmor) {
            while (i < this.armor.size()) {
                if (this.armor.get(i).name.equalsIgnoreCase(customArmor.name)) {
                    this.armor.set(i, customArmor);
                    return;
                }
                i++;
            }
            return;
        }
        if (obj instanceof CustomWeapon customWeapon) {
            while (i < this.weapons.size()) {
                if (this.weapons.get(i).name.equalsIgnoreCase(customWeapon.name)) {
                    this.weapons.set(i, customWeapon);
                    return;
                }
                i++;
            }
            return;
        }
        if (obj instanceof CustomFeat customFeat) {
            while (i < this.feats.size()) {
                if (this.feats.get(i).name.equalsIgnoreCase(customFeat.name)) {
                    this.feats.set(i, customFeat);
                    return;
                }
                i++;
            }
            return;
        }
        if (obj instanceof CustomMenu customMenu) {
            while (i < this.sharedFeatureMenus.size()) {
                if (this.sharedFeatureMenus.get(i).name.equalsIgnoreCase(customMenu.name)) {
                    this.sharedFeatureMenus.set(i, customMenu);
                    return;
                }
                i++;
            }
            return;
        }
        if (obj instanceof CustomSharedFeature customSharedFeature) {
            while (i < this.sharedFeatures.size()) {
                if (this.sharedFeatures.get(i).name.equalsIgnoreCase(customSharedFeature.name)) {
                    this.sharedFeatures.set(i, customSharedFeature);
                    return;
                }
                i++;
            }
            return;
        }
        if (obj instanceof CustomMenuEntry customMenuEntry) {
            while (i < this.menuEntries.size()) {
                if (this.menuEntries.get(i).name.equalsIgnoreCase(customMenuEntry.name) && this.menuEntries.get(i).menuName.equalsIgnoreCase(customMenuEntry.menuName)) {
                    this.menuEntries.set(i, customMenuEntry);
                    return;
                }
                i++;
            }
            return;
        }
        if (obj instanceof CustomArchetype customArchetype) {
            while (i < this.archetypes.size()) {
                if (this.archetypes.get(i).name.equalsIgnoreCase(customArchetype.name)) {
                    this.archetypes.set(i, customArchetype);
                    return;
                }
                i++;
            }
            return;
        }
        if (obj instanceof CustomClass customClass) {
            while (i < this.classes.size()) {
                if (this.classes.get(i).name.equalsIgnoreCase(customClass.name)) {
                    this.classes.set(i, customClass);
                    return;
                }
                i++;
            }
            return;
        }
        if (obj instanceof CustomSubRace customSubRace) {
            while (i < this.subraces.size()) {
                if (this.subraces.get(i).name.equalsIgnoreCase(customSubRace.name)) {
                    this.subraces.set(i, customSubRace);
                    return;
                }
                i++;
            }
            return;
        }
        if (obj instanceof CustomRace customRace) {
            while (i < this.races.size()) {
                if (this.races.get(i).name.equalsIgnoreCase(customRace.name)) {
                    this.races.set(i, customRace);
                    return;
                }
                i++;
            }
            return;
        }
        if (obj instanceof CustomBackground customBackground) {
            while (i < this.backgrounds.size()) {
                if (this.backgrounds.get(i).name.equalsIgnoreCase(customBackground.name)) {
                    this.backgrounds.set(i, customBackground);
                    return;
                }
                i++;
            }
        }
    }

    public void addCustomObject(Object obj) {
        if (obj == null) {
            return;
        }
        if (obj instanceof CustomArmor) {
            this.armor.add((CustomArmor) obj);
            return;
        }
        if (obj instanceof CustomWeapon) {
            this.weapons.add((CustomWeapon) obj);
            return;
        }
        if (obj instanceof CustomFeat) {
            this.feats.add((CustomFeat) obj);
            return;
        }
        if (obj instanceof CustomMenu) {
            this.sharedFeatureMenus.add((CustomMenu) obj);
            return;
        }
        if (obj instanceof CustomSharedFeature) {
            this.sharedFeatures.add((CustomSharedFeature) obj);
            return;
        }
        if (obj instanceof CustomMenuEntry) {
            this.menuEntries.add((CustomMenuEntry) obj);
            return;
        }
        if (obj instanceof CustomArchetype) {
            this.archetypes.add((CustomArchetype) obj);
            return;
        }
        if (obj instanceof CustomClass) {
            this.classes.add((CustomClass) obj);
            return;
        }
        if (obj instanceof CustomSubRace) {
            this.subraces.add((CustomSubRace) obj);
        } else if (obj instanceof CustomRace) {
            this.races.add((CustomRace) obj);
        } else if (obj instanceof CustomBackground) {
            this.backgrounds.add((CustomBackground) obj);
        }
    }

    public JSONObject getListContainerAsJSONObject() {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONObject.put("version", this.version);
            for (int i = 0; i < this.backgrounds.size(); i++) {
                jSONArray.put(this.backgrounds.get(i).getCustomBackgroundAsJSON());
            }
            if (jSONArray.length() > 0) {
                jSONObject.put("backgrounds", jSONArray);
            }
            JSONArray jSONArray2 = new JSONArray();
            for (int i2 = 0; i2 < this.races.size(); i2++) {
                jSONArray2.put(this.races.get(i2).getCustomRaceAsJSON());
            }
            if (jSONArray2.length() > 0) {
                jSONObject.put("races", jSONArray2);
            }
            JSONArray jSONArray3 = new JSONArray();
            for (int i3 = 0; i3 < this.subraces.size(); i3++) {
                jSONArray3.put(this.subraces.get(i3).getCustomSubRaceAsJSON());
            }
            if (jSONArray3.length() > 0) {
                jSONObject.put("subraces", jSONArray3);
            }
            JSONArray jSONArray4 = new JSONArray();
            for (int i4 = 0; i4 < this.classes.size(); i4++) {
                jSONArray4.put(this.classes.get(i4).getCustomClassAsJSON());
            }
            if (jSONArray4.length() > 0) {
                jSONObject.put("classes", jSONArray4);
            }
            JSONArray jSONArray5 = new JSONArray();
            for (int i5 = 0; i5 < this.archetypes.size(); i5++) {
                jSONArray5.put(this.archetypes.get(i5).getCustomArchetypeAsJSON());
            }
            if (jSONArray5.length() > 0) {
                jSONObject.put("archetypes", jSONArray5);
            }
            JSONArray jSONArray6 = new JSONArray();
            for (int i6 = 0; i6 < this.sharedFeatures.size(); i6++) {
                jSONArray6.put(this.sharedFeatures.get(i6).getCustomSharedFeatureAsJSON());
            }
            if (jSONArray6.length() > 0) {
                jSONObject.put("sharedclassfeatures", jSONArray6);
            }
            JSONArray jSONArray7 = new JSONArray();
            for (int i7 = 0; i7 < this.sharedFeatureMenus.size(); i7++) {
                jSONArray7.put(this.sharedFeatureMenus.get(i7).getCustomFeatureAsJSON());
            }
            if (jSONArray7.length() > 0) {
                jSONObject.put("sharedclassfeaturemenus", jSONArray7);
            }
            JSONArray jSONArray8 = new JSONArray();
            for (int i8 = 0; i8 < this.menuEntries.size(); i8++) {
                jSONArray8.put(this.menuEntries.get(i8).getCustomMenuEntryAsJSON());
            }
            if (jSONArray8.length() > 0) {
                jSONObject.put("menuentries", jSONArray8);
            }
            JSONArray jSONArray9 = new JSONArray();
            for (int i9 = 0; i9 < this.feats.size(); i9++) {
                jSONArray9.put(this.feats.get(i9).getCustomFeatAsJSON());
            }
            if (jSONArray9.length() > 0) {
                jSONObject.put("feats", jSONArray9);
            }
            JSONArray jSONArray10 = new JSONArray();
            for (int i10 = 0; i10 < this.weapons.size(); i10++) {
                jSONArray10.put(this.weapons.get(i10).getCustomWeaponAsJSON());
            }
            if (jSONArray10.length() > 0) {
                jSONObject.put("weapons", jSONArray10);
            }
            JSONArray jSONArray11 = new JSONArray();
            for (int i11 = 0; i11 < this.armor.size(); i11++) {
                jSONArray11.put(this.armor.get(i11).getCustomArmorAsJSON());
            }
            if (jSONArray11.length() > 0) {
                jSONObject.put("armor", jSONArray11);
            }
            return jSONObject;
        } catch (JSONException e) {
            Log.w(getClass().getSimpleName(), e);
            return jSONObject;
        }
    }

    public List<CustomRace> getSortedListOfCustomRaces() {
        ArrayList<CustomRace> arrayList = new ArrayList<>(this.races);
        Collections.sort(arrayList);
        return arrayList;
    }

    public List<String> getListOfRaceNames() {
        List<CustomRace> sortedListOfCustomRaces = getSortedListOfCustomRaces();
        ArrayList<String> arrayList = new ArrayList<>();
        for (int i = 0; i < sortedListOfCustomRaces.size(); i++) {
            arrayList.add(sortedListOfCustomRaces.get(i).getName());
        }
        return arrayList;
    }

    public List<CustomArchetype> getListOfArchetypesForClass(String str) {
        ArrayList<CustomArchetype> arrayList = new ArrayList<>();
        for (int i = 0; i < this.archetypes.size(); i++) {
            if (this.archetypes.get(i).className.equalsIgnoreCase(str)) {
                arrayList.add(this.archetypes.get(i));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public List<CustomClass> getSortedListOfCustomClasses() {
        ArrayList<CustomClass> arrayList = new ArrayList<>(classes);
        Collections.sort(arrayList);
        return arrayList;
    }

    public List<String> getListOfClassNames() {
        List<CustomClass> sortedListOfCustomClasses = getSortedListOfCustomClasses();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < sortedListOfCustomClasses.size(); i++) {
            arrayList.add(sortedListOfCustomClasses.get(i).getName());
        }
        return arrayList;
    }

    public List<CustomSubRace> getSortedListOfCustomSubracesForRace(String str) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.subraces.size(); i++) {
            if (this.subraces.get(i).race.equalsIgnoreCase(str)) {
                arrayList.add(this.subraces.get(i));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public List<String> getListOfSubraceNamesForRace(String str) {
        List<CustomSubRace> sortedListOfCustomSubracesForRace = getSortedListOfCustomSubracesForRace(str);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < sortedListOfCustomSubracesForRace.size(); i++) {
            arrayList.add(sortedListOfCustomSubracesForRace.get(i).getName());
        }
        return arrayList;
    }

    public int getDefaultSubraceIndexForRace(String str) {
        if (str != null && !str.isEmpty()) {
            List<CustomSubRace> sortedListOfCustomSubracesForRace = getSortedListOfCustomSubracesForRace(str);
            for (int i = 0; i < sortedListOfCustomSubracesForRace.size(); i++) {
                if (sortedListOfCustomSubracesForRace.get(i).defaultRace) {
                    return i;
                }
            }
        }
        return 0;
    }

    public List<CustomBackground> getSortedListOfCustomBackgrounds() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.backgrounds.size(); i++) {
            arrayList.add(this.backgrounds.get(i));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public List<String> getListOfBackgroundNames() {
        List<CustomBackground> sortedListOfCustomBackgrounds = getSortedListOfCustomBackgrounds();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < sortedListOfCustomBackgrounds.size(); i++) {
            arrayList.add(sortedListOfCustomBackgrounds.get(i).getName());
        }
        return arrayList;
    }

    public CustomClass getCustomClassByName(String str) {
        for (int i = 0; i < this.classes.size(); i++) {
            if (this.classes.get(i).name.equalsIgnoreCase(str)) {
                return this.classes.get(i);
            }
        }
        return null;
    }

    public CustomArchetype getCustomArchetypeByName(String str, String str2) {
        for (int i = 0; i < this.archetypes.size(); i++) {
            if (this.archetypes.get(i).name.equalsIgnoreCase(str) && this.archetypes.get(i).className.equalsIgnoreCase(str2)) {
                return this.archetypes.get(i);
            }
        }
        return null;
    }

    public CustomRace getCustomRaceByName(String str) {
        for (int i = 0; i < this.races.size(); i++) {
            if (this.races.get(i).name.equalsIgnoreCase(str)) {
                return this.races.get(i);
            }
        }
        return null;
    }

    public CustomSubRace getCustomSubraceByName(String str, String str2) {
        if (str.isEmpty()) {
            return null;
        }
        for (int i = 0; i < this.subraces.size(); i++) {
            if (this.subraces.get(i).name.equalsIgnoreCase(str) && this.subraces.get(i).race.equalsIgnoreCase(str2)) {
                return this.subraces.get(i);
            }
        }
        return null;
    }

    public CustomBackground getCustomBackgroundByName(String str) {
        for (int i = 0; i < this.backgrounds.size(); i++) {
            if (this.backgrounds.get(i).name.equalsIgnoreCase(str)) {
                return this.backgrounds.get(i);
            }
        }
        return null;
    }

    public CustomFeat getCustomFeatByName(String str) {
        for (int i = 0; i < this.feats.size(); i++) {
            if (this.feats.get(i).name.equalsIgnoreCase(str)) {
                return this.feats.get(i);
            }
        }
        return null;
    }

    public CustomWeapon getCustomWeaponByName(String str) {
        for (int i = 0; i < this.weapons.size(); i++) {
            if (this.weapons.get(i).name.equalsIgnoreCase(str)) {
                return this.weapons.get(i);
            }
            if (this.weapons.get(i).name.contains(", ")) {
                int iIndexOf = this.weapons.get(i).name.indexOf(", ");
                String str2 = this.weapons.get(i).name.substring(iIndexOf + 2) + " " + this.weapons.get(i).name.substring(0, iIndexOf);
                Log.i("Find Weapons", str2);
                if (str2.equalsIgnoreCase(str)) {
                    return this.weapons.get(i);
                }
            }
        }
        return null;
    }

    public List<CustomArmor> getListOfCustomArmorByType(int i) {
        ArrayList arrayList = new ArrayList();
        if (i >= 0 && i <= 2) {
            for (int i2 = 0; i2 < this.armor.size(); i2++) {
                if (this.armor.get(i2).type == i) {
                    arrayList.add(this.armor.get(i2));
                }
            }
        }
        return arrayList;
    }

    public List<CustomMenuEntry> getMenuEntryListForMenu(String str) {
        ArrayList arrayList = new ArrayList();
        Log.i("CUSTOM JSON", "Total Entries: " + this.menuEntries.size());
        for (CustomMenuEntry customMenuEntry : this.menuEntries) {
            if (customMenuEntry.menuName.equalsIgnoreCase(str)) {
                arrayList.add(customMenuEntry);
            }
        }
        return arrayList;
    }

    public CustomMenuEntry getMenuEntry(String str, String str2) {
        for (CustomMenuEntry customMenuEntry : getMenuEntryListForMenu(str)) {
            if (customMenuEntry.name.equalsIgnoreCase(str2)) {
                return customMenuEntry;
            }
        }
        return null;
    }

    public CustomMenuEntry getEntryForCustomMenu(CustomMenu customMenu, String str) {
        if (customMenu == null || str == null) {
            return null;
        }
        CustomMenuEntry menuEntryByName = customMenu.getMenuEntryByName(str);
        return menuEntryByName == null ? getMenuEntry(customMenu.name, str) : menuEntryByName;
    }


}
