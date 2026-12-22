package io.github.arhor.dnd.companion.domain;

import android.util.Log;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CustomListContainer {
    private static final String TAG = "CustomListContainer";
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

    public void importCustomDataAsJSONObject(JSONObject jsonObject) {
        version = jsonObject.optInt("version");

        importItems(jsonObject, "backgrounds", item -> {
            CustomBackground background = new CustomBackground();
            background.importCustomBackgroundAsJSONObject(item);
            return background.name.isEmpty() ? null : background;
        }, backgrounds);
        importItems(jsonObject, "races", item -> {
            CustomRace race = new CustomRace();
            race.importCustomRaceAsJSONObject(item);
            return race.name.isEmpty() ? null : race;
        }, races);
        importItems(jsonObject, "subraces", item -> {
            CustomSubRace subrace = new CustomSubRace();
            subrace.importCustomSubRaceAsJSONObject(item);
            return subrace.name.isEmpty() ? null : subrace;
        }, subraces);
        importItems(jsonObject, "classes", item -> {
            CustomClass customClass = new CustomClass();
            customClass.importCustomClassAsJSONObject(item);
            return customClass.name.isEmpty() ? null : customClass;
        }, classes);
        importItems(jsonObject, "archetypes", item -> {
            CustomArchetype archetype = new CustomArchetype();
            archetype.importCustomArchetypeAsJSONObject(item);
            return archetype.name.isEmpty() ? null : archetype;
        }, archetypes);
        importItems(jsonObject, "sharedclassfeatures", item -> {
            CustomSharedFeature sharedFeature = new CustomSharedFeature();
            sharedFeature.importCustomSharedFeatureAsJSONObject(item);
            return sharedFeature.name.isEmpty() ? null : sharedFeature;
        }, sharedFeatures);
        importItems(jsonObject, "sharedclassfeaturemenus", item -> {
            CustomMenu menu = CustomMenu.parseJSONObjectIntoCustomMenu(item);
            if (menu != null) {
                menu.sharedClassFeatureMenu = true;
            }
            return menu;
        }, sharedFeatureMenus);
        importItems(jsonObject, "menuentries", CustomMenuEntry::parseJSONObjectIntoCustomMenuEntry, menuEntries);
        importItems(jsonObject, "feats", CustomFeat::parseJSONObjectIntoCustomFeat, feats);
        importItems(jsonObject, "weapons", CustomWeapon::parseJsonObjectIntoCustomWeapon, weapons);
        importItems(jsonObject, "armor", CustomArmor::parseJsonObjectIntoCustomArmor, armor);
    }

    private <T> void importItems(JSONObject source, String key, JSONItemParser<T> parser, List<T> target) {
        forEachJSONObject(key, source.opt(key), item -> {
            try {
                T parsed = parser.parse(item);
                if (parsed != null) {
                    target.add(parsed);
                }
            } catch (Exception e) {
                Log.w(TAG, e);
            }
        });
    }

    private void forEachJSONObject(String key, Object value, JSONObjectConsumer consumer) {
        if (value instanceof JSONArray jsonArray) {
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject item = jsonArray.optJSONObject(i);
                if (item == null) {
                    Log.w(TAG, "Skipping non-object entry in '" + key + "' at index " + i);
                } else {
                    consumer.accept(item);
                }
            }
        } else if (value instanceof JSONObject jsonObject) {
            consumer.accept(jsonObject);
        }
    }

    @FunctionalInterface
    private interface JSONObjectConsumer {
        void accept(JSONObject jsonObject);
    }

    @FunctionalInterface
    private interface JSONItemParser<T> {
        T parse(JSONObject item) throws Exception;
    }

    public boolean isEmpty() {
        return backgrounds.isEmpty() &&
            races.isEmpty() &&
            subraces.isEmpty() &&
            classes.isEmpty() &&
            archetypes.isEmpty() &&
            sharedFeatures.isEmpty() &&
            sharedFeatureMenus.isEmpty() &&
            menuEntries.isEmpty() &&
            feats.isEmpty() &&
            weapons.isEmpty() &&
            armor.isEmpty();
    }

    public int getFirstCode() {
        if (!backgrounds.isEmpty()) {
            return 0;
        }
        if (!races.isEmpty()) {
            return 1;
        }
        if (!subraces.isEmpty()) {
            return 2;
        }
        if (!classes.isEmpty()) {
            return 3;
        }
        if (!archetypes.isEmpty()) {
            return 4;
        }
        if (!sharedFeatures.isEmpty()) {
            return 5;
        }
        if (!sharedFeatureMenus.isEmpty()) {
            return 6;
        }
        if (!menuEntries.isEmpty()) {
            return 7;
        }
        if (!feats.isEmpty()) {
            return 8;
        }
        if (!weapons.isEmpty()) {
            return 9;
        }
        return !armor.isEmpty() ? 10 : -1;
    }

    public Object getFirst() {
        if (!backgrounds.isEmpty()) {
            return backgrounds.get(0);
        }
        if (!races.isEmpty()) {
            return races.get(0);
        }
        if (!subraces.isEmpty()) {
            return subraces.get(0);
        }
        if (!classes.isEmpty()) {
            return classes.get(0);
        }
        if (!archetypes.isEmpty()) {
            return archetypes.get(0);
        }
        if (!sharedFeatures.isEmpty()) {
            return sharedFeatures.get(0);
        }
        if (!sharedFeatureMenus.isEmpty()) {
            return sharedFeatureMenus.get(0);
        }
        if (!menuEntries.isEmpty()) {
            return menuEntries.get(0);
        }
        if (!feats.isEmpty()) {
            return feats.get(0);
        }
        if (!weapons.isEmpty()) {
            return weapons.get(0);
        }
        if (!armor.isEmpty()) {
            return armor.get(0);
        }
        return null;
    }

    public void popFirst() {
        if (!backgrounds.isEmpty()) {
            backgrounds.remove(0);
            return;
        }
        if (!races.isEmpty()) {
            races.remove(0);
            return;
        }
        if (!subraces.isEmpty()) {
            subraces.remove(0);
            return;
        }
        if (!classes.isEmpty()) {
            classes.remove(0);
            return;
        }
        if (!archetypes.isEmpty()) {
            archetypes.remove(0);
            return;
        }
        if (!sharedFeatures.isEmpty()) {
            sharedFeatures.remove(0);
            return;
        }
        if (!sharedFeatureMenus.isEmpty()) {
            sharedFeatureMenus.remove(0);
            return;
        }
        if (!menuEntries.isEmpty()) {
            menuEntries.remove(0);
            return;
        }
        if (!feats.isEmpty()) {
            feats.remove(0);
            return;
        }
        if (!weapons.isEmpty()) {
            weapons.remove(0);
            return;
        }
        if (!armor.isEmpty()) {
            armor.remove(0);
        }
    }

    public String getNameOfTypeAndPosition(int i, int i2) {
        if (i == 0 && backgrounds.size() > i2) {
            return backgrounds.get(i2).name;
        }
        if (i == 1 && races.size() > i2) {
            return races.get(i2).name;
        }
        if (i == 2 && subraces.size() > i2) {
            return subraces.get(i2).name;
        }
        if (i == 3 && classes.size() > i2) {
            return classes.get(i2).name;
        }
        if (i == 4 && archetypes.size() > i2) {
            return archetypes.get(i2).name;
        }
        if (i == 5 && sharedFeatures.size() > i2) {
            return sharedFeatures.get(i2).name;
        }
        if (i == 6 && sharedFeatureMenus.size() > i2) {
            return sharedFeatureMenus.get(i2).name;
        }
        if (i == 7 && menuEntries.size() > i2) {
            return menuEntries.get(i2).name;
        }
        if (i == 8 && feats.size() > i2) {
            return feats.get(i2).name;
        }
        if (i == 9 && weapons.size() > i2) {
            return weapons.get(i2).name;
        }
        if (i == 10 && armor.size() > i2) {
            return armor.get(i2).name;
        }
        return "";
    }

    public void removeObjectOfTypeAndPosition(final int type, final int position) {
        if (type == 0 && backgrounds.size() > position) {
            backgrounds.remove(position);
            return;
        }
        if (type == 1 && races.size() > position) {
            races.remove(position);
            return;
        }
        if (type == 2 && subraces.size() > position) {
            subraces.remove(position);
            return;
        }
        if (type == 3 && classes.size() > position) {
            classes.remove(position);
            return;
        }
        if (type == 4 && archetypes.size() > position) {
            archetypes.remove(position);
            return;
        }
        if (type == 5 && sharedFeatures.size() > position) {
            sharedFeatures.remove(position);
            return;
        }
        if (type == 6 && sharedFeatureMenus.size() > position) {
            sharedFeatureMenus.remove(position);
            return;
        }
        if (type == 7 && menuEntries.size() > position) {
            menuEntries.remove(position);
            return;
        }
        if (type == 8 && feats.size() > position) {
            feats.remove(position);
            return;
        }
        if (type == 9 && weapons.size() > position) {
            weapons.remove(position);
        } else {
            if (type != 10 || armor.size() <= position) {
                return;
            }
            armor.remove(position);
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

    public List<CustomRace> getSortedListOfCustomRaces() {
        ArrayList<CustomRace> arrayList = new ArrayList<>(races);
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
        for (int i = 0; i < archetypes.size(); i++) {
            if (archetypes.get(i).className.equalsIgnoreCase(str)) {
                arrayList.add(archetypes.get(i));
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
        ArrayList<String> arrayList = new ArrayList<>();
        for (int i = 0; i < sortedListOfCustomClasses.size(); i++) {
            arrayList.add(sortedListOfCustomClasses.get(i).getName());
        }
        return arrayList;
    }

    public List<CustomSubRace> getSortedListOfCustomSubracesForRace(String str) {
        ArrayList<CustomSubRace> arrayList = new ArrayList<>();
        for (int i = 0; i < subraces.size(); i++) {
            if (subraces.get(i).race.equalsIgnoreCase(str)) {
                arrayList.add(subraces.get(i));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public List<String> getListOfSubraceNamesForRace(String str) {
        List<CustomSubRace> sortedListOfCustomSubracesForRace = getSortedListOfCustomSubracesForRace(str);
        ArrayList<String> arrayList = new ArrayList<>();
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
        ArrayList<CustomBackground> result = new ArrayList<>(backgrounds);
        Collections.sort(result);
        return result;
    }

    public List<String> getListOfBackgroundNames() {
        List<CustomBackground> sortedListOfCustomBackgrounds = getSortedListOfCustomBackgrounds();
        ArrayList<String> arrayList = new ArrayList<>();
        for (int i = 0; i < sortedListOfCustomBackgrounds.size(); i++) {
            arrayList.add(sortedListOfCustomBackgrounds.get(i).getName());
        }
        return arrayList;
    }

    public CustomClass getCustomClassByName(String str) {
        for (int i = 0; i < classes.size(); i++) {
            if (classes.get(i).name.equalsIgnoreCase(str)) {
                return classes.get(i);
            }
        }
        return null;
    }

    public CustomArchetype getCustomArchetypeByName(String str, String str2) {
        for (int i = 0; i < archetypes.size(); i++) {
            if (archetypes.get(i).name.equalsIgnoreCase(str) && archetypes.get(i).className.equalsIgnoreCase(str2)) {
                return archetypes.get(i);
            }
        }
        return null;
    }

    public CustomRace getCustomRaceByName(String str) {
        for (int i = 0; i < races.size(); i++) {
            if (races.get(i).name.equalsIgnoreCase(str)) {
                return races.get(i);
            }
        }
        return null;
    }

    public CustomSubRace getCustomSubraceByName(String str, String str2) {
        if (str.isEmpty()) {
            return null;
        }
        for (int i = 0; i < subraces.size(); i++) {
            if (subraces.get(i).name.equalsIgnoreCase(str) && subraces.get(i).race.equalsIgnoreCase(str2)) {
                return subraces.get(i);
            }
        }
        return null;
    }

    public CustomBackground getCustomBackgroundByName(String str) {
        for (int i = 0; i < backgrounds.size(); i++) {
            if (backgrounds.get(i).name.equalsIgnoreCase(str)) {
                return backgrounds.get(i);
            }
        }
        return null;
    }

    public CustomFeat getCustomFeatByName(String str) {
        for (int i = 0; i < feats.size(); i++) {
            if (feats.get(i).name.equalsIgnoreCase(str)) {
                return feats.get(i);
            }
        }
        return null;
    }

    public CustomWeapon getCustomWeaponByName(String str) {
        for (int i = 0; i < weapons.size(); i++) {
            if (weapons.get(i).name.equalsIgnoreCase(str)) {
                return weapons.get(i);
            }
            if (weapons.get(i).name.contains(", ")) {
                int iIndexOf = weapons.get(i).name.indexOf(", ");
                String str2 = weapons.get(i).name.substring(iIndexOf + 2) + " " + weapons.get(i).name.substring(0, iIndexOf);
                Log.i("Find Weapons", str2);
                if (str2.equalsIgnoreCase(str)) {
                    return weapons.get(i);
                }
            }
        }
        return null;
    }

    public List<CustomArmor> getListOfCustomArmorByType(int i) {
        ArrayList<CustomArmor> arrayList = new ArrayList<>();
        if (i >= 0 && i <= 2) {
            for (int i2 = 0; i2 < armor.size(); i2++) {
                if (armor.get(i2).type == i) {
                    arrayList.add(armor.get(i2));
                }
            }
        }
        return arrayList;
    }

    public List<CustomMenuEntry> getMenuEntryListForMenu(String str) {
        ArrayList<CustomMenuEntry> arrayList = new ArrayList<>();
        Log.i("CUSTOM JSON", "Total Entries: " + menuEntries.size());
        for (CustomMenuEntry customMenuEntry : menuEntries) {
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
