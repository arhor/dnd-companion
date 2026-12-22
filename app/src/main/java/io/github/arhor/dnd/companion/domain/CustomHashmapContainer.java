package io.github.arhor.dnd.companion.domain;

import java.util.HashMap;

public class CustomHashmapContainer {
    HashMap<String, CustomBackground> backgrounds = new HashMap<>();
    HashMap<String, CustomRace> races = new HashMap<>();
    HashMap<String, CustomSubRace> subraces = new HashMap<>();
    HashMap<String, CustomClass> classes = new HashMap<>();
    HashMap<String, CustomArchetype> archetypes = new HashMap<>();
    HashMap<String, CustomSharedFeature> sharedFeatures = new HashMap<>();
    HashMap<String, CustomMenu> sharedFeatureMenus = new HashMap<>();
    HashMap<String, CustomMenuEntry> menuEntries = new HashMap<>();
    HashMap<String, CustomFeat> feats = new HashMap<>();
    HashMap<String, CustomWeapon> weapons = new HashMap<>();
    HashMap<String, CustomArmor> armor = new HashMap<>();
}
