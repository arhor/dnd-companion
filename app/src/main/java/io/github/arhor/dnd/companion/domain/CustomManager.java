package io.github.arhor.dnd.companion.domain;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.os.AsyncTask;
import android.util.Log;
import android.view.ContextThemeWrapper;

import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Stack;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.data.HTTPDataHandler;
import io.github.arhor.dnd.companion.ui.MainActivity;
import io.github.arhor.dnd.companion.ui.custom.CustomAbilityIncreaseDialog;
import io.github.arhor.dnd.companion.ui.custom.CustomAbilityScoreDialog;
import io.github.arhor.dnd.companion.ui.custom.CustomAlertDialog;
import io.github.arhor.dnd.companion.ui.custom.CustomArchetypeMenuDialog;
import io.github.arhor.dnd.companion.ui.custom.CustomControlDialog;
import io.github.arhor.dnd.companion.ui.custom.CustomCreationStartDialog;
import io.github.arhor.dnd.companion.ui.custom.CustomEquipmentMenuDialog;
import io.github.arhor.dnd.companion.ui.custom.CustomFeatMenuDialog;
import io.github.arhor.dnd.companion.ui.custom.CustomGainHitPointsDialog;
import io.github.arhor.dnd.companion.ui.custom.CustomImportDialog;
import io.github.arhor.dnd.companion.ui.custom.CustomLevelUpDialog;
import io.github.arhor.dnd.companion.ui.custom.CustomMenuDialog;
import io.github.arhor.dnd.companion.ui.custom.CustomSkillMenuDialog;


/* JADX INFO: loaded from: classes.dex */
public class CustomManager extends CustomListContainer {
    public String activeClass;
    public Character characterData;
    public CustomListContainer contentUpdateLists;
    public CharacterCreationManager creationManager;
    public String downloadURL;
    public CustomListContainer duplicateLists;
    public Stack<FeatureTracker> featureStack;
    public FragmentActivity fragmentActivity;
    public CustomListContainer hardcodedLists;
    public CustomListContainer importedLists;
    public JSONObject importedObject;
    public boolean initialized;
    public int prelevelConMod;
    public int prelevelMiscHPMod;
    public int processcount;
    public boolean processing;
    public Stack<HashMap<String, String>> sharedVariableStack;

    public CustomManager() {
        this.initialized = false;
        this.processcount = 0;
        this.hardcodedLists = new CustomListContainer();
        this.contentUpdateLists = new CustomListContainer();
        this.importedLists = new CustomListContainer();
        this.duplicateLists = new CustomListContainer();
        this.backgrounds = new ArrayList();
        this.races = new ArrayList();
        this.subraces = new ArrayList();
        this.classes = new ArrayList();
        this.archetypes = new ArrayList();
        this.sharedFeatures = new ArrayList();
        this.sharedFeatureMenus = new ArrayList();
        this.feats = new ArrayList();
        this.weapons = new ArrayList();
        this.prelevelConMod = 0;
        this.prelevelMiscHPMod = 0;
        this.activeClass = "";
        this.processing = false;
        this.characterData = null;
        this.fragmentActivity = null;
        this.featureStack = new Stack<>();
        this.sharedVariableStack = new Stack<>();
        this.downloadURL = "";
        this.creationManager = new CharacterCreationManager(this);
    }

    public CustomManager(FragmentActivity fragmentActivity, Character characterVar) {
        this();
        this.fragmentActivity = fragmentActivity;
        this.characterData = characterVar;
    }

    public static String difference(String str, String str2) {
        if (str == null) {
            return str2;
        }
        if (str2 == null) {
            return str;
        }
        int iIndexOfDifference = indexOfDifference(str, str2);
        if (iIndexOfDifference == 0) {
            return "SAME";
        }
        return str2.substring(iIndexOfDifference);
    }

    public static int indexOfDifference(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence == charSequence2 || charSequence == null || charSequence2 == null) {
            return 0;
        }
        int i = 0;
        while (i < charSequence.length() && i < charSequence2.length() && charSequence.charAt(i) == charSequence2.charAt(i)) {
            i++;
        }
        if (i < charSequence2.length() || i < charSequence.length()) {
            return i;
        }
        return 0;
    }

    public void logBackgrounds() {
    }

    public void loadImportedJSONObject(JSONObject jSONObject) {
        CustomListContainer customListContainer = new CustomListContainer();
        customListContainer.importCustomDataAsJSONObject(jSONObject);
        CustomListContainer.CustomHashmapContainer customHashmapContainer = new CustomListContainer.CustomHashmapContainer();
        if (customListContainer.backgrounds.size() > 0) {
            if (this.importedLists.backgrounds.size() == 0) {
                this.importedLists.backgrounds = customListContainer.backgrounds;
            } else {
                for (int i = 0; i < this.importedLists.backgrounds.size(); i++) {
                    customHashmapContainer.backgrounds.put(this.importedLists.backgrounds.get(i).name.toLowerCase(), this.importedLists.backgrounds.get(i));
                }
                for (int i2 = 0; i2 < customListContainer.backgrounds.size(); i2++) {
                    if (customHashmapContainer.backgrounds.containsKey(customListContainer.backgrounds.get(i2).name.toLowerCase())) {
                        this.duplicateLists.backgrounds.add(customListContainer.backgrounds.get(i2));
                    } else {
                        customHashmapContainer.backgrounds.put(customListContainer.backgrounds.get(i2).name.toLowerCase(), customListContainer.backgrounds.get(i2));
                        this.importedLists.backgrounds.add(customListContainer.backgrounds.get(i2));
                    }
                }
            }
        }
        if (customListContainer.races.size() > 0) {
            if (this.importedLists.races.size() == 0) {
                this.importedLists.races = customListContainer.races;
            } else {
                for (int i3 = 0; i3 < this.importedLists.races.size(); i3++) {
                    customHashmapContainer.races.put(this.importedLists.races.get(i3).name.toLowerCase(), this.importedLists.races.get(i3));
                }
                for (int i4 = 0; i4 < customListContainer.races.size(); i4++) {
                    if (customHashmapContainer.races.containsKey(customListContainer.races.get(i4).name.toLowerCase())) {
                        this.duplicateLists.races.add(customListContainer.races.get(i4));
                    } else {
                        customHashmapContainer.races.put(customListContainer.races.get(i4).name.toLowerCase(), customListContainer.races.get(i4));
                        this.importedLists.races.add(customListContainer.races.get(i4));
                    }
                }
            }
        }
        if (customListContainer.subraces.size() > 0) {
            if (this.importedLists.subraces.size() == 0) {
                this.importedLists.subraces = customListContainer.subraces;
            } else {
                for (int i5 = 0; i5 < this.importedLists.subraces.size(); i5++) {
                    customHashmapContainer.subraces.put(this.importedLists.subraces.get(i5).name.toLowerCase(), this.importedLists.subraces.get(i5));
                }
                for (int i6 = 0; i6 < customListContainer.subraces.size(); i6++) {
                    if (customHashmapContainer.subraces.containsKey(customListContainer.subraces.get(i6).name.toLowerCase())) {
                        this.duplicateLists.subraces.add(customListContainer.subraces.get(i6));
                    } else {
                        customHashmapContainer.subraces.put(customListContainer.subraces.get(i6).name.toLowerCase(), customListContainer.subraces.get(i6));
                        this.importedLists.subraces.add(customListContainer.subraces.get(i6));
                    }
                }
            }
        }
        if (customListContainer.classes.size() > 0) {
            if (this.importedLists.classes.size() == 0) {
                this.importedLists.classes = customListContainer.classes;
            } else {
                for (int i7 = 0; i7 < this.importedLists.classes.size(); i7++) {
                    customHashmapContainer.classes.put(this.importedLists.classes.get(i7).name.toLowerCase(), this.importedLists.classes.get(i7));
                }
                for (int i8 = 0; i8 < customListContainer.classes.size(); i8++) {
                    if (customHashmapContainer.classes.containsKey(customListContainer.classes.get(i8).name.toLowerCase())) {
                        this.duplicateLists.classes.add(customListContainer.classes.get(i8));
                    } else {
                        customHashmapContainer.classes.put(customListContainer.classes.get(i8).name.toLowerCase(), customListContainer.classes.get(i8));
                        this.importedLists.classes.add(customListContainer.classes.get(i8));
                    }
                }
            }
        }
        if (customListContainer.archetypes.size() > 0) {
            if (this.importedLists.archetypes.size() == 0) {
                this.importedLists.archetypes = customListContainer.archetypes;
            } else {
                for (int i9 = 0; i9 < this.importedLists.archetypes.size(); i9++) {
                    customHashmapContainer.archetypes.put(this.importedLists.archetypes.get(i9).name.toLowerCase(), this.importedLists.archetypes.get(i9));
                }
                for (int i10 = 0; i10 < customListContainer.archetypes.size(); i10++) {
                    if (customHashmapContainer.archetypes.containsKey(customListContainer.archetypes.get(i10).name.toLowerCase())) {
                        this.duplicateLists.archetypes.add(customListContainer.archetypes.get(i10));
                    } else {
                        customHashmapContainer.archetypes.put(customListContainer.archetypes.get(i10).name.toLowerCase(), customListContainer.archetypes.get(i10));
                        this.importedLists.archetypes.add(customListContainer.archetypes.get(i10));
                    }
                }
            }
        }
        if (customListContainer.sharedFeatures.size() > 0) {
            if (this.importedLists.sharedFeatures.size() == 0) {
                this.importedLists.sharedFeatures = customListContainer.sharedFeatures;
            } else {
                for (int i11 = 0; i11 < this.importedLists.sharedFeatures.size(); i11++) {
                    customHashmapContainer.sharedFeatures.put(this.importedLists.sharedFeatures.get(i11).name.toLowerCase(), this.importedLists.sharedFeatures.get(i11));
                }
                for (int i12 = 0; i12 < customListContainer.sharedFeatures.size(); i12++) {
                    if (customHashmapContainer.sharedFeatures.containsKey(customListContainer.sharedFeatures.get(i12).name.toLowerCase())) {
                        this.duplicateLists.sharedFeatures.add(customListContainer.sharedFeatures.get(i12));
                    } else {
                        customHashmapContainer.sharedFeatures.put(customListContainer.sharedFeatures.get(i12).name.toLowerCase(), customListContainer.sharedFeatures.get(i12));
                        this.importedLists.sharedFeatures.add(customListContainer.sharedFeatures.get(i12));
                    }
                }
            }
        }
        if (customListContainer.sharedFeatureMenus.size() > 0) {
            if (this.importedLists.sharedFeatureMenus.size() == 0) {
                this.importedLists.sharedFeatureMenus = customListContainer.sharedFeatureMenus;
            } else {
                for (int i13 = 0; i13 < this.importedLists.sharedFeatureMenus.size(); i13++) {
                    customHashmapContainer.sharedFeatureMenus.put(this.importedLists.sharedFeatureMenus.get(i13).name.toLowerCase(), this.importedLists.sharedFeatureMenus.get(i13));
                }
                for (int i14 = 0; i14 < customListContainer.sharedFeatureMenus.size(); i14++) {
                    if (customHashmapContainer.sharedFeatureMenus.containsKey(customListContainer.sharedFeatureMenus.get(i14).name.toLowerCase())) {
                        this.duplicateLists.sharedFeatureMenus.add(customListContainer.sharedFeatureMenus.get(i14));
                    } else {
                        customHashmapContainer.sharedFeatureMenus.put(customListContainer.sharedFeatureMenus.get(i14).name.toLowerCase(), customListContainer.sharedFeatureMenus.get(i14));
                        this.importedLists.sharedFeatureMenus.add(customListContainer.sharedFeatureMenus.get(i14));
                    }
                }
            }
        }
        if (customListContainer.menuEntries.size() > 0) {
            if (this.importedLists.menuEntries.size() == 0) {
                this.importedLists.menuEntries = customListContainer.menuEntries;
            } else {
                for (int i15 = 0; i15 < this.importedLists.menuEntries.size(); i15++) {
                    customHashmapContainer.menuEntries.put(this.importedLists.menuEntries.get(i15).menuName.toLowerCase() + this.importedLists.menuEntries.get(i15).name.toLowerCase(), this.importedLists.menuEntries.get(i15));
                }
                for (int i16 = 0; i16 < customListContainer.menuEntries.size(); i16++) {
                    if (customHashmapContainer.sharedFeatureMenus.containsKey(customListContainer.menuEntries.get(i16).menuName.toLowerCase() + customListContainer.menuEntries.get(i16).name.toLowerCase())) {
                        this.duplicateLists.menuEntries.add(customListContainer.menuEntries.get(i16));
                    } else {
                        customHashmapContainer.menuEntries.put(customListContainer.menuEntries.get(i16).menuName.toLowerCase() + customListContainer.menuEntries.get(i16).name.toLowerCase(), customListContainer.menuEntries.get(i16));
                        this.importedLists.menuEntries.add(customListContainer.menuEntries.get(i16));
                    }
                }
            }
        }
        if (customListContainer.feats.size() > 0) {
            if (this.importedLists.feats.size() == 0) {
                this.importedLists.feats = customListContainer.feats;
            } else {
                for (int i17 = 0; i17 < this.importedLists.feats.size(); i17++) {
                    customHashmapContainer.feats.put(this.importedLists.feats.get(i17).name.toLowerCase(), this.importedLists.feats.get(i17));
                }
                for (int i18 = 0; i18 < customListContainer.feats.size(); i18++) {
                    if (customHashmapContainer.feats.containsKey(customListContainer.feats.get(i18).name.toLowerCase())) {
                        this.duplicateLists.feats.add(customListContainer.feats.get(i18));
                    } else {
                        customHashmapContainer.feats.put(customListContainer.feats.get(i18).name.toLowerCase(), customListContainer.feats.get(i18));
                        this.importedLists.feats.add(customListContainer.feats.get(i18));
                    }
                }
            }
        }
        if (customListContainer.weapons.size() > 0) {
            if (this.importedLists.weapons.size() == 0) {
                this.importedLists.weapons = customListContainer.weapons;
            } else {
                for (int i19 = 0; i19 < this.importedLists.weapons.size(); i19++) {
                    customHashmapContainer.weapons.put(this.importedLists.weapons.get(i19).name.toLowerCase(), this.importedLists.weapons.get(i19));
                }
                for (int i20 = 0; i20 < customListContainer.weapons.size(); i20++) {
                    if (customHashmapContainer.weapons.containsKey(customListContainer.weapons.get(i20).name.toLowerCase())) {
                        this.duplicateLists.weapons.add(customListContainer.weapons.get(i20));
                    } else {
                        customHashmapContainer.weapons.put(customListContainer.weapons.get(i20).name.toLowerCase(), customListContainer.weapons.get(i20));
                        this.importedLists.weapons.add(customListContainer.weapons.get(i20));
                    }
                }
            }
        }
        if (customListContainer.armor.size() > 0) {
            if (this.importedLists.armor.size() == 0) {
                this.importedLists.armor = customListContainer.armor;
                return;
            }
            for (int i21 = 0; i21 < this.importedLists.armor.size(); i21++) {
                customHashmapContainer.armor.put(this.importedLists.armor.get(i21).name.toLowerCase(), this.importedLists.armor.get(i21));
            }
            for (int i22 = 0; i22 < customListContainer.armor.size(); i22++) {
                if (customHashmapContainer.armor.containsKey(customListContainer.armor.get(i22).name.toLowerCase())) {
                    this.duplicateLists.armor.add(customListContainer.armor.get(i22));
                } else {
                    customHashmapContainer.armor.put(customListContainer.armor.get(i22).name.toLowerCase(), customListContainer.armor.get(i22));
                    this.importedLists.armor.add(customListContainer.armor.get(i22));
                }
            }
        }
    }

    public void processDuplicateLists() {
        if (!this.duplicateLists.isEmpty()) {
            showCustomDuplicateDialog();
            return;
        }
        FragmentActivity fragmentActivity = this.fragmentActivity;
        if (fragmentActivity != null) {
            ((MainActivity) fragmentActivity).dbTools.updateCustomJSONString(this.importedLists.getListContainerAsJSONObject().toString());
        }
        combineCustomLists();
    }

    public void replaceDuplicate(boolean z, boolean z2) {
        if (this.duplicateLists.repeat) {
            this.duplicateLists.repeat = false;
            while (!this.duplicateLists.isEmpty()) {
                replaceDuplicate(z, true);
            }
        } else {
            if (z) {
                this.importedLists.replaceCustomObject(this.duplicateLists.getFirst());
            }
            this.duplicateLists.removeFirstCustomObject();
            if (z2) {
                return;
            }
            processDuplicateLists();
        }
    }

    public void showCustomDuplicateDialog() {
        String[] strArr = {"Background", "Race", "Subrace", "Class", "Archetype", "SharedClassFeature", "SharedClassFeatureMenu", "MenuEntry", "Feat", "Weapon", "Armor"};
        CharSequence[] charSequenceArr = {"Do this for remaining duplicates"};
        new ArrayList();
        int firstCode = this.duplicateLists.getFirstCode();
        if (firstCode < 0 || firstCode >= 11) {
            return;
        }
        new AlertDialog.Builder(new ContextThemeWrapper(this.fragmentActivity, R.style.CharacterDialog)).setTitle("Duplicate Custom " + strArr[firstCode]).setMessage(this.duplicateLists.getFirstName() + " already exists").setMultiChoiceItems(charSequenceArr, null, new DialogInterface.OnMultiChoiceClickListener() { // from class: io.github.arhor.dnd.companion.domain.CustomManager.3
            @Override // android.content.DialogInterface.OnMultiChoiceClickListener
            public void onClick(DialogInterface dialogInterface, int i, boolean z) {
                CustomManager.this.duplicateLists.repeat = z;
            }
        }).setPositiveButton("Replace", new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.domain.CustomManager.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                CustomManager.this.replaceDuplicate(true, false);
            }
        }).setNegativeButton("Skip", new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.domain.CustomManager.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                CustomManager.this.replaceDuplicate(false, false);
            }
        }).create().show();
    }

    public void showCustomControlDialog() {
        FragmentManager supportFragmentManager = this.fragmentActivity.getSupportFragmentManager();
        CustomControlDialog customControlDialog = new CustomControlDialog();
        customControlDialog.container = this.importedLists;
        customControlDialog.customManager = this;
        customControlDialog.show(supportFragmentManager, "custom_control_dialog");
    }

    public void showCustomImportDialog() {
        FragmentManager supportFragmentManager = this.fragmentActivity.getSupportFragmentManager();
        final CustomImportDialog customImportDialog = new CustomImportDialog();
        customImportDialog.manager = this;
        customImportDialog.dismissListener = new DialogInterface.OnDismissListener() { // from class: io.github.arhor.dnd.companion.domain.CustomManager.4
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                if (!customImportDialog.useDrive) {
                    new ProcessJSON().execute(CustomManager.this.downloadURL);
                } else if (CustomManager.this.fragmentActivity instanceof MainActivity) {
                    ((MainActivity) CustomManager.this.fragmentActivity).importCustomDataFromDrive();
                }
            }
        };
        customImportDialog.show(supportFragmentManager, "custom_import_dialog");
    }

    public void combineCustomLists() {
        FragmentActivity fragmentActivity;
        CustomListContainer customListContainer = new CustomListContainer();
        customListContainer.mergeLists(this.hardcodedLists);
        if (this.contentUpdateLists.version > this.hardcodedLists.version) {
            customListContainer.mergeLists(this.contentUpdateLists);
        } else if (this.contentUpdateLists.version > 0 && (fragmentActivity = this.fragmentActivity) != null) {
            ((MainActivity) fragmentActivity).dbTools.updateContentUpdateJSONString("");
        }
        customListContainer.mergeLists(this.importedLists);
        this.backgrounds = customListContainer.backgrounds;
        this.races = customListContainer.races;
        this.subraces = customListContainer.subraces;
        this.classes = customListContainer.classes;
        this.archetypes = customListContainer.archetypes;
        this.sharedFeatures = customListContainer.sharedFeatures;
        this.sharedFeatureMenus = customListContainer.sharedFeatureMenus;
        this.menuEntries = customListContainer.menuEntries;
        this.feats = customListContainer.feats;
        this.weapons = customListContainer.weapons;
        this.armor = customListContainer.armor;
    }

    public int importJSONObjectFromString(String str) {
        if (str.length() < 2) {
            return -2;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.importedObject = jSONObject;
            loadImportedJSONObject(jSONObject);
            return 0;
        } catch (Exception unused) {
            return -1;
        }
    }

    public String removeTrailingCommas(String str) {
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt != '}') {
                if (cCharAt == ',') {
                    i = i2;
                    z = true;
                } else if (cCharAt == ' ' || cCharAt == '\t' || cCharAt == '\n' || cCharAt == '\r') {
                }
            } else if (z) {
                arrayList.add(Integer.valueOf(i));
            }
            z = false;
        }
        StringBuilder sb = new StringBuilder(str);
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            sb.deleteCharAt(((Integer) arrayList.get(size)).intValue());
        }
        return sb.toString();
    }

    public void startCreationProcess() {
        Log.i("Creating", "Start");
        CharacterCreationManager characterCreationManager = new CharacterCreationManager(this);
        this.creationManager = characterCreationManager;
        characterCreationManager.characterList.push(new Character());
        this.creationManager.characterList.peek().characterNumber = this.characterData.characterNumber;
        this.creationManager.creating = true;
        createCharacterProgressFunction();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void createCharacterProgressFunction() {
        this.creationManager.addCharacter();
        Log.i("Data", "" + getCharacter().customData.classList.size());
        Log.i("Feats", "" + getCharacter().creationFeatSelections);
        Log.i("Progress", Integer.toString(this.creationManager.progress));
        if (this.creationManager.progress == 0) {
            FragmentActivity fragmentActivity = this.fragmentActivity;
            if (fragmentActivity != null) {
                FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                CustomCreationStartDialog customCreationStartDialog = new CustomCreationStartDialog();
                customCreationStartDialog.customManager = this;
                customCreationStartDialog.creationManager = this.creationManager;
                customCreationStartDialog.show(supportFragmentManager, "custom_creation_start_dialog");
                return;
            }
            return;
        }
        boolean z = false;
        if (this.creationManager.progress == 1) {
            CustomRace customRaceByName = getCustomRaceByName(this.creationManager.raceName);
            if (customRaceByName != null) {
                this.creationManager.getCharacter().noteList.setNote(8, customRaceByName.getName());
                this.creationManager.getCharacter().baseSpeed = customRaceByName.speed;
                if (customRaceByName.noArmor) {
                    this.creationManager.getCharacter().creationArmor = false;
                }
                this.creationManager.getCharacter().addLanguagesKnown(customRaceByName.languages);
                List<CustomFeature> featuresForLevel = getFeaturesForLevel(customRaceByName.levels, 1);
                if (featuresForLevel != null && featuresForLevel.size() > 0) {
                    pushFeatureListToStack(featuresForLevel);
                }
                processFeatureStack();
                return;
            }
            Log.i("Race", "NULL");
            return;
        }
        if (this.creationManager.progress == 2) {
            if (this.creationManager.subraceName.isEmpty()) {
                Log.i("Subrace", "No Subrace Selected");
                finishedCreationStep();
                return;
            }
            CustomRace.CustomSubRace customSubraceByName = getCustomSubraceByName(this.creationManager.subraceName, this.creationManager.raceName);
            if (customSubraceByName != null) {
                if (!customSubraceByName.useRaceName) {
                    this.creationManager.getCharacter().noteList.setNote(8, customSubraceByName.getName());
                }
                if (customSubraceByName.speed > 0 && customSubraceByName.speed != this.creationManager.getCharacter().baseSpeed) {
                    this.creationManager.getCharacter().baseSpeed = customSubraceByName.speed;
                }
                if (customSubraceByName.noArmor) {
                    this.creationManager.getCharacter().creationArmor = false;
                }
                this.creationManager.getCharacter().addLanguagesKnown(customSubraceByName.languages);
                List<CustomFeature> featuresForLevel2 = getFeaturesForLevel(customSubraceByName.levels, 1);
                if (featuresForLevel2 != null && featuresForLevel2.size() > 0) {
                    pushFeatureListToStack(featuresForLevel2);
                }
                processFeatureStack();
                return;
            }
            Log.i("Subrace", "NULL");
            return;
        }
        if (this.creationManager.progress == 3) {
            CustomBackground customBackgroundByName = getCustomBackgroundByName(this.creationManager.backgroundName);
            if (customBackgroundByName != null) {
                Log.i("Background", customBackgroundByName.getName());
                this.creationManager.getCharacter().noteList.setNote(9, customBackgroundByName.getName());
                this.creationManager.getCharacter().addToolProficiencies(customBackgroundByName.tools);
                this.creationManager.getCharacter().addLanguagesKnown(customBackgroundByName.languages);
                this.creationManager.getCharacter().addCurrency(customBackgroundByName.currency);
                for (int i = 0; i < customBackgroundByName.skills.size(); i++) {
                    this.creationManager.getCharacter().skillInfo.setSkill(customBackgroundByName.skills.get(i).intValue(), true);
                }
                pushFeatureListToStack(customBackgroundByName.features);
                processFeatureStack();
                return;
            }
            Log.i("Background", "NULL");
            return;
        }
        if (this.creationManager.progress == 4) {
            FragmentActivity fragmentActivity2 = this.fragmentActivity;
            if (fragmentActivity2 != null) {
                FragmentManager supportFragmentManager2 = fragmentActivity2.getSupportFragmentManager();
                CustomAbilityScoreDialog customAbilityScoreDialog = new CustomAbilityScoreDialog();
                customAbilityScoreDialog.customManager = this;
                customAbilityScoreDialog.creationManager = this.creationManager;
                customAbilityScoreDialog.show(supportFragmentManager2, "custom_creation_start_dialog");
                return;
            }
            return;
        }
        if (this.creationManager.progress == 5) {
            CustomClass customClassByName = getCustomClassByName(this.creationManager.className);
            if (customClassByName != null) {
                this.creationManager.getCharacter().customData.addClass(customClassByName);
                this.creationManager.getCharacter().noteList.setNote(7, customClassByName.getName() + " 1");
                this.creationManager.getCharacter().noteList.setNote(16, customClassByName.getName() + " 1");
                this.creationManager.getCharacter().maxHealth = 0;
                this.creationManager.getCharacter().hitDiceList = new CharacterHitDice(customClassByName.hitDie);
                this.creationManager.getCharacter().addArmorProficiencies(customClassByName.armor);
                this.creationManager.getCharacter().addWeaponProficiencies(customClassByName.weapons);
                this.creationManager.getCharacter().addToolProficiencies(customClassByName.tools);
                this.creationManager.getCharacter().addLanguagesKnown(customClassByName.languages);
                for (int i2 = 0; i2 < 6; i2++) {
                    if (customClassByName.saves[i2]) {
                        this.creationManager.getCharacter().abilityScores.setSave(i2, true);
                    }
                }
                this.creationManager.getCharacter().spellList.setSpellProgression(customClassByName.spellProgression);
                this.creationManager.getCharacter().updateCasterLevel();
                if (customClassByName.spellcastingAbility >= 0) {
                    this.creationManager.getCharacter().castingStatCode = customClassByName.spellcastingAbility;
                }
                if (customClassByName.skillCount > 0) {
                    CustomFeature.CustomSkillMenu customSkillMenu = new CustomFeature.CustomSkillMenu();
                    customSkillMenu.skills = customClassByName.classSkills;
                    customSkillMenu.selections = new CustomCondition.CustomConditionValue(Integer.toString(customClassByName.skillCount));
                    showSkillMenu(customSkillMenu);
                    return;
                }
                finishedCreationStep();
                return;
            }
            Log.i("Class", "NULL");
            return;
        }
        if (this.creationManager.progress == 6) {
            CustomClass customClassByName2 = getCustomClassByName(this.creationManager.className);
            if (customClassByName2 != null) {
                List<CustomFeature> featuresForLevel3 = getFeaturesForLevel(customClassByName2.levels, 1);
                if (featuresForLevel3 != null && featuresForLevel3.size() > 0) {
                    pushFeatureListToStack(featuresForLevel3);
                    processFeatureStack();
                    return;
                } else {
                    finishedCreationStep();
                    return;
                }
            }
            Log.i("Class 2", "NULL");
            return;
        }
        if (this.creationManager.progress == 7) {
            if (this.creationManager.getCharacter().creationArchetype == null) {
                Log.i("Archetype", "NULL");
                finishedCreationStep();
                return;
            }
            this.creationManager.getCharacter().setArchetypeForClass(this.creationManager.getCharacter().creationArchetype);
            this.creationManager.getCharacter().updateCasterLevel();
            List<CustomFeature> featuresForLevel4 = getFeaturesForLevel(this.creationManager.getCharacter().creationArchetype.levels, 1);
            if (featuresForLevel4 != null && featuresForLevel4.size() > 0) {
                pushFeatureListToStack(featuresForLevel4);
                processFeatureStack();
                return;
            } else {
                finishedCreationStep();
                return;
            }
        }
        if (this.creationManager.progress == 8) {
            for (int i3 = 0; i3 < this.creationManager.getCharacter().creationFeatSelections; i3++) {
                CustomFeature customFeature = new CustomFeature("selectfeat", "");
                ArrayList arrayList = new ArrayList();
                arrayList.add(customFeature);
                pushFeatureListToStack(arrayList);
            }
            processFeatureStack();
            return;
        }
        if (this.creationManager.progress == 9) {
            showCustomGainHitPointsDialog();
            return;
        }
        if (this.creationManager.progress == 10) {
            FragmentManager supportFragmentManager3 = this.fragmentActivity.getSupportFragmentManager();
            CustomEquipmentMenuDialog customEquipmentMenuDialog = new CustomEquipmentMenuDialog();
            customEquipmentMenuDialog.customManager = this;
            customEquipmentMenuDialog.customClass = getCustomClassByName(this.creationManager.className);
            customEquipmentMenuDialog.show(supportFragmentManager3, "custom_equipment_menu_dialog");
            return;
        }
        if (this.fragmentActivity != null) {
            String note = getCharacter().noteList.getNote(8);
            String note2 = getCharacter().noteList.getNote(7);
            String note3 = getCharacter().noteList.getNote(9);
            if (getCharacter().creationArchetype != null) {
                String name = getCharacter().creationArchetype.getName();
                if (!name.isEmpty()) {
                    note2 = name + " " + note2;
                }
            }
            String str = note + " " + note2 + " " + note3;
            try {
                z = getCharacter().customData.classList.get(0).roundUp;
            } catch (Throwable unused) {
            }
            getCharacter().spellList.updateSpellsPerLevelAndChangeRemaining(z);
            new AlertDialog.Builder(new ContextThemeWrapper(this.fragmentActivity, R.style.CharacterDialog)).setTitle("Finish Creation?").setMessage(str).setPositiveButton(R.string.alert_dialog_ok, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.domain.CustomManager.6
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i4) {
                    CustomManager.this.characterData.updateCharacter(CustomManager.this.creationManager.getCharacter());
                    CustomManager.this.creationManager.creating = false;
                    if (CustomManager.this.fragmentActivity != null) {
                        ((MainActivity) CustomManager.this.fragmentActivity).characterWizardSetName();
                    }
                }
            }).setNegativeButton(R.string.alert_dialog_back, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.domain.CustomManager.5
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i4) {
                    CustomManager.this.goBackToLastCreationStep();
                }
            }).show();
        }
    }

    public void setStartingChoices(int i, int i2, int i3, int i4) {
        this.creationManager.raceSelection = i;
        this.creationManager.subraceSelection = i2;
        this.creationManager.classSelection = i3;
        this.creationManager.backgroundSelection = i4;
        String str = this.creationManager.raceName;
        String str2 = this.creationManager.subraceName;
        List<CustomRace> sortedListOfCustomRaces = getSortedListOfCustomRaces();
        if (sortedListOfCustomRaces != null && sortedListOfCustomRaces.size() > i) {
            this.creationManager.raceName = sortedListOfCustomRaces.get(i).name;
            this.creationManager.getCharacter().customData.race = sortedListOfCustomRaces.get(i).name;
        }
        List<CustomRace.CustomSubRace> sortedListOfCustomSubracesForRace = getSortedListOfCustomSubracesForRace(this.creationManager.raceName);
        if (sortedListOfCustomSubracesForRace != null && i2 >= 0 && sortedListOfCustomSubracesForRace.size() > i2) {
            this.creationManager.subraceName = sortedListOfCustomSubracesForRace.get(i2).name;
            this.creationManager.getCharacter().customData.subRace = sortedListOfCustomSubracesForRace.get(i2).name;
        } else {
            this.creationManager.subraceName = "";
            this.creationManager.getCharacter().customData.subRace = "";
        }
        List<CustomClass> sortedListOfCustomClasses = getSortedListOfCustomClasses();
        if (sortedListOfCustomClasses != null && sortedListOfCustomClasses.size() > i3) {
            this.creationManager.className = sortedListOfCustomClasses.get(i3).name;
            this.activeClass = sortedListOfCustomClasses.get(i3).name;
        }
        List<CustomBackground> sortedListOfCustomBackgrounds = getSortedListOfCustomBackgrounds();
        if (sortedListOfCustomBackgrounds != null && sortedListOfCustomBackgrounds.size() > i4) {
            this.creationManager.backgroundName = sortedListOfCustomBackgrounds.get(i4).name;
            this.creationManager.getCharacter().customData.background = sortedListOfCustomBackgrounds.get(i4).name;
        }
        if (!str.equalsIgnoreCase(this.creationManager.raceName) || !str2.equalsIgnoreCase(this.creationManager.subraceName)) {
            this.creationManager.racialAbilityBonusSelections.clear();
        }
        finishedCreationStep();
    }

    public void setCreationAbilityScoreChoices(int i, int[] iArr, List<List<Integer>> list, List<CustomRace.AbilityScoreBonus> list2) {
        for (int i2 : iArr) {
            Log.i("Ability", "" + i2);
        }
        this.creationManager.abilityScoreMethod = i;
        this.creationManager.racialAbilityBonusSelections = list;
        if (iArr.length == 6) {
            System.arraycopy(iArr, 0, this.creationManager.abilityScores, 0, 6);
            if (list.size() == list2.size()) {
                for (int i4 = 0; i4 < list.size(); i4++) {
                    int[] result = list2.get(i4).getResult(list.get(i4));
                    if (result.length == 6) {
                        for (int i5 = 0; i5 < 6; i5++) {
                            iArr[i5] = iArr[i5] + result[i5];
                        }
                    }
                }
            }
            this.creationManager.getCharacter().abilityScores.setAllScores(iArr);
        }
        finishedCreationStep();
    }

    public List<Integer> getCreationAbilityScoreChoicesList(int i) {
        return new ArrayList();
    }

    public CustomRace getCreationRace() {
        return getCustomRaceByName(this.creationManager.getCharacter().customData.race);
    }

    public CustomRace.CustomSubRace getCreationSubrace() {
        return getCustomSubraceByName(this.creationManager.getCharacter().customData.subRace, this.creationManager.getCharacter().customData.race);
    }

    public CustomClass getCreationClass() {
        return getCustomClassByName(this.creationManager.className);
    }

    public void setStartingArmor(String str) {
        List<String> listAsList = new ArrayList<>(Arrays.asList("padded", "leather", "studded leather"));
        List<String> listAsList2 = new ArrayList<>(Arrays.asList("hide", "chain shirt", "scale mail", "spiked armor", "breastplate", "half plate"));
        List<String> listAsList3 = new ArrayList<>(Arrays.asList("ring mail", "chain mail", "splint", "plate"));
        Log.i("Armor", "Selected: " + str);
        String lowerCase = str.toLowerCase();
        if (lowerCase.length() > 6 && !lowerCase.equals("spiked armor") && lowerCase.contains(" armor")) {
            lowerCase = lowerCase.substring(0, lowerCase.length() - 6);
        }
        int iIndexOf = listAsList.indexOf(lowerCase);
        if (iIndexOf >= 0) {
            getCharacter().maxDex = 10;
            getCharacter().customData.armorType = 1;
            if (iIndexOf < 2) {
                getCharacter().armorBonus = 11;
                return;
            } else {
                getCharacter().armorBonus = 12;
                return;
            }
        }
        int iIndexOf2 = listAsList2.indexOf(str.toLowerCase());
        if (iIndexOf2 >= 0) {
            getCharacter().maxDex = getCharacter().customData.mediumArmorMaxDex;
            getCharacter().customData.armorType = 2;
            if (iIndexOf2 == 0) {
                getCharacter().armorBonus = 12;
                return;
            }
            if (iIndexOf2 == 1) {
                getCharacter().armorBonus = 13;
                return;
            } else if (iIndexOf2 < 5) {
                getCharacter().armorBonus = 14;
                return;
            } else {
                getCharacter().armorBonus = 15;
                return;
            }
        }
        int iIndexOf3 = listAsList3.indexOf(str.toLowerCase());
        if (iIndexOf3 >= 0) {
            getCharacter().maxDex = 0;
            getCharacter().customData.armorType = 3;
            if (iIndexOf3 == 0) {
                getCharacter().armorBonus = 14;
                return;
            }
            if (iIndexOf3 == 1) {
                getCharacter().armorBonus = 16;
            } else if (iIndexOf3 == 2) {
                getCharacter().armorBonus = 17;
            } else {
                getCharacter().armorBonus = 18;
            }
        }
    }

    public void setStartingWeapons(List<String> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < getCharacter().customData.classWeaponsUseUnarmedDamage.size(); i++) {
            List<CustomWeapon> listOfClassWeapons = getListOfClassWeapons(getCustomClassByName(getCharacter().customData.classWeaponsUseUnarmedDamage.get(i)));
            for (int i2 = 0; i2 < listOfClassWeapons.size(); i2++) {
                if (!arrayList.contains(listOfClassWeapons.get(i2))) {
                    arrayList.add(listOfClassWeapons.get(i2));
                }
            }
        }
        for (int i3 = 0; i3 < getCharacter().customData.classWeaponsMeleeCanUseDex.size(); i3++) {
            List<CustomWeapon> listOfClassWeapons2 = getListOfClassWeapons(getCustomClassByName(getCharacter().customData.classWeaponsMeleeCanUseDex.get(i3)));
            for (int i4 = 0; i4 < listOfClassWeapons2.size(); i4++) {
                if (!arrayList2.contains(listOfClassWeapons2.get(i4))) {
                    arrayList2.add(listOfClassWeapons2.get(i4));
                }
            }
        }
        for (int i5 = 0; i5 < list.size(); i5++) {
            Log.i("Add Weapon", list.get(i5));
            getCharacter().addWeapon(getCustomWeaponByName(list.get(i5)), arrayList, arrayList2);
        }
    }

    public void goBackToLastCreationStep() {
        this.creationManager.goBackToLastStep();
        this.creationManager.characterList.pop();
        this.featureStack.clear();
        createCharacterProgressFunction();
    }

    public void finishedCreationStep() {
        Log.i("Progress Done", Integer.toString(this.creationManager.progress));
        this.creationManager.progress++;
        this.creationManager.menuCount = 0;
        createCharacterProgressFunction();
    }

    public void showCustomLevelUpDialog() {
        FragmentManager supportFragmentManager = this.fragmentActivity.getSupportFragmentManager();
        CustomLevelUpDialog customLevelUpDialog = new CustomLevelUpDialog();
        customLevelUpDialog.customManager = this;
        customLevelUpDialog.show(supportFragmentManager, "custom_level_up_dialog");
    }

    public void levelUpClass(String str) {
        boolean zApplyMulticlass;
        List<CustomFeature> featuresForLevel;
        List<CustomFeature> featuresForLevel2;
        CustomClass customClassByName = getCustomClassByName(str);
        if (customClassByName == null) {
            return;
        }
        this.activeClass = str;
        this.prelevelConMod = getCharacter().abilityScores.getMod(2);
        this.prelevelMiscHPMod = getCharacter().customData.hitPointsLevelUpBonus;
        int iIncrementClassLevel = this.characterData.customData.incrementClassLevel(str);
        if (iIncrementClassLevel == 0) {
            this.characterData.customData.addClass(customClassByName);
            zApplyMulticlass = applyMulticlass(customClassByName);
            iIncrementClassLevel = 1;
        } else {
            zApplyMulticlass = false;
        }
        String characterClassListAsString = getCharacterClassListAsString();
        getCharacter().noteList.setNote(7, characterClassListAsString);
        getCharacter().noteList.setNote(16, characterClassListAsString);
        this.characterData.hitDiceList.addNumberByValue(customClassByName.hitDie);
        FeatureTracker featureTracker = new FeatureTracker(new ArrayList());
        featureTracker.position = -4936;
        this.featureStack.push(featureTracker);
        FeatureTracker featureTracker2 = new FeatureTracker(new ArrayList());
        featureTracker2.position = -3702;
        this.featureStack.push(featureTracker2);
        int totalLevel = this.characterData.customData.getTotalLevel();
        if (totalLevel > 1 && (totalLevel - 1) % 4 == 0) {
            this.characterData.proficiencyBonus++;
        }
        CustomRace.CustomSubRace customSubraceByName = getCustomSubraceByName(this.characterData.customData.subRace, this.characterData.customData.race);
        if (customSubraceByName != null && (featuresForLevel2 = getFeaturesForLevel(customSubraceByName.levels, totalLevel)) != null && featuresForLevel2.size() > 0) {
            pushFeatureListToStack(featuresForLevel2);
        }
        CustomRace customRaceByName = getCustomRaceByName(this.characterData.customData.race);
        if (customRaceByName != null && (featuresForLevel = getFeaturesForLevel(customRaceByName.levels, totalLevel)) != null && featuresForLevel.size() > 0) {
            pushFeatureListToStack(featuresForLevel);
        }
        if (this.characterData.getArchetypeNameForClass(str).isEmpty()) {
            FeatureTracker featureTracker3 = new FeatureTracker(new ArrayList());
            featureTracker3.position = -2468;
            this.featureStack.push(featureTracker3);
        } else {
            addArchetypeFeaturesForActiveClassToStack();
        }
        List<CustomFeature> featuresForLevel3 = getFeaturesForLevel(customClassByName.levels, iIncrementClassLevel);
        if (featuresForLevel3 != null && featuresForLevel3.size() > 0) {
            pushFeatureListToStack(featuresForLevel3);
        }
        if (zApplyMulticlass) {
            CustomFeature.CustomSkillMenu customSkillMenu = new CustomFeature.CustomSkillMenu();
            if (customClassByName.multiclassSkills != null && customClassByName.multiclassSkills.size() > 0) {
                customSkillMenu.skills = customClassByName.multiclassSkills;
            } else {
                customSkillMenu.skills = customClassByName.classSkills;
            }
            customSkillMenu.selections = new CustomCondition.CustomConditionValue(Integer.toString(customClassByName.multiclassSkillCount));
            List<CustomFeature> arrayList = new ArrayList<>();
            arrayList.add(customSkillMenu);
            pushFeatureListToStack(arrayList);
        }
        processFeatureStack();
    }

    public boolean addArchetypeFeaturesForActiveClassToStack() {
        List<CustomFeature> featuresForLevel;
        CustomClass.CustomArchetype customArchetypeByName = getCustomArchetypeByName(this.characterData.getArchetypeNameForClass(this.activeClass), this.activeClass);
        int classLevel = getCharacter().customData.getClassLevel(this.activeClass);
        getCharacter().updateCasterLevel();
        if (customArchetypeByName == null || classLevel <= 0 || (featuresForLevel = getFeaturesForLevel(customArchetypeByName.levels, classLevel)) == null || featuresForLevel.size() <= 0) {
            return false;
        }
        pushFeatureListToStack(featuresForLevel);
        return true;
    }

    public void finishLevelUpProcess() {
        if (this.fragmentActivity != null) {
            getCharacter().spellList.updateSpellsPerLevelAndChangeRemaining(false);
            ((MainActivity) this.fragmentActivity).updateAllFragments();
        }
    }

    public boolean applyMulticlass(CustomClass customClass) {
        if (customClass == null) {
            return false;
        }
        this.characterData.addArmorProficiencies(customClass.multiclassArmor);
        this.characterData.addWeaponProficiencies(customClass.multiclassWeapons);
        this.characterData.addToolProficiencies(customClass.multiclassTools);
        this.characterData.addLanguagesKnown(customClass.multiclassLanguages);
        if (customClass.multiclassSaves != null) {
            for (int i = 0; i < customClass.multiclassSaves.length; i++) {
                if (customClass.multiclassSaves[i]) {
                    this.characterData.abilityScores.setSave(i, true);
                }
            }
        }
        return customClass.multiclassSkillCount > 0;
    }

    public void featureStackLog() {
        if (this.featureStack != null) {
            for (int i = 0; i < this.featureStack.size(); i++) {
                FeatureTracker featureTracker = this.featureStack.get(i);
                if (featureTracker != null) {
                    if (featureTracker.featureList != null && featureTracker.featureList.size() > 0) {
                        for (int i2 = 0; i2 < featureTracker.featureList.size(); i2++) {
                            Log.i("Stack" + i, featureTracker.featureList.get(i2).name + " : " + featureTracker.position);
                        }
                    } else {
                        Log.i("Stack" + i, "Empty:" + featureTracker.position);
                    }
                }
            }
        }
        Log.i("StackEnd", "_");
    }

    public boolean performNextFeatureOnStack() {
        Stack<FeatureTracker> stack = this.featureStack;
        if (stack == null || stack.size() <= 0) {
            return false;
        }
        FeatureTracker featureTrackerPeek = this.featureStack.peek();
        if (featureTrackerPeek != null && featureTrackerPeek.featureList != null && featureTrackerPeek.position < featureTrackerPeek.featureList.size()) {
            if (featureTrackerPeek.position >= 0) {
                boolean zPerformFeatureChange = featureTrackerPeek.featureList.get(featureTrackerPeek.position).performFeatureChange(this);
                featureTrackerPeek.position++;
                return zPerformFeatureChange;
            }
            this.featureStack.pop();
            if (featureTrackerPeek.position < 0) {
                if (featureTrackerPeek.position == -1234) {
                    Stack<HashMap<String, String>> stack2 = this.sharedVariableStack;
                    if (stack2 != null && stack2.size() > 0) {
                        this.sharedVariableStack.pop();
                        return performNextFeatureOnStack();
                    }
                } else if (featureTrackerPeek.position == -2468) {
                    addArchetypeFeaturesForActiveClassToStack();
                } else {
                    if (featureTrackerPeek.position == -3702) {
                        showCustomGainHitPointsDialog();
                        return false;
                    }
                    if (featureTrackerPeek.position == -4936) {
                        finishLevelUpProcess();
                    }
                }
            }
            return true;
        }
        this.featureStack.pop();
        return performNextFeatureOnStack();
    }

    public void processFeatureStack() {
        if (this.processing) {
            return;
        }
        this.processing = true;
        while (performNextFeatureOnStack()) {
        }
        this.processing = false;
        if (this.featureStack.isEmpty() && this.creationManager.creating) {
            finishedCreationStep();
        }
    }

    public void performStartingFeatures(String str, String str2, String str3, String str4) {
        while (performNextFeatureOnStack()) {
        }
    }

    public void pushSharedClassFeatureToStack(String str, HashMap<String, String> map) {
        for (int i = 0; i < this.sharedFeatures.size(); i++) {
            if (this.sharedFeatures.get(i).name.equalsIgnoreCase(str)) {
                if (map != null) {
                    this.sharedVariableStack.push(map);
                    FeatureTracker featureTracker = new FeatureTracker(new ArrayList());
                    featureTracker.position = -1234;
                    this.featureStack.push(featureTracker);
                }
                pushFeatureListToStack(this.sharedFeatures.get(i).featureList);
                return;
            }
        }
    }

    public void pushSharedClassFeatureMenuToStack(String str, HashMap<String, String> map) {
        int size = 0;
        while (size < this.sharedFeatureMenus.size()) {
            if (this.sharedFeatureMenus.get(size).name.equalsIgnoreCase(str)) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.sharedFeatureMenus.get(size));
                if (map != null) {
                    this.sharedVariableStack.push(map);
                    FeatureTracker featureTracker = new FeatureTracker(new ArrayList());
                    featureTracker.position = -1234;
                    this.featureStack.push(featureTracker);
                }
                this.featureStack.push(new FeatureTracker(arrayList));
                size = this.sharedFeatureMenus.size();
            }
            size++;
        }
    }

    public void pushFeatureListToStack(List<CustomFeature> list) {
        this.featureStack.push(new FeatureTracker(list));
    }

    public void applyCustomMenuSelections(CustomFeature.CustomMenu customMenu, List<String> list, List<String> list2) {
        Character character = this.characterData;
        if (this.creationManager.creating) {
            character = this.creationManager.getCharacter();
            this.creationManager.addMenuSelections(customMenu.name, list, list2, false);
        }
        pushFeatureListToStack(customMenu.effects);
        List<String> arrayList = new ArrayList<>();
        if (character.customData.menuSelections.containsKey(customMenu.name.toLowerCase())) {
            arrayList = character.customData.menuSelections.get(customMenu.name.toLowerCase());
        }
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(list.get(i));
            CustomFeature.CustomMenuEntry entryForCustomMenu = getEntryForCustomMenu(customMenu, list.get(i));
            if (entryForCustomMenu != null && entryForCustomMenu.features.size() > 0) {
                pushFeatureListToStack(entryForCustomMenu.features);
            }
        }
        for (int i2 = 0; i2 < list2.size(); i2++) {
            arrayList.remove(list2.get(i2));
            CustomFeature.CustomMenuEntry entryForCustomMenu2 = getEntryForCustomMenu(customMenu, list2.get(i2));
            if (entryForCustomMenu2 != null && entryForCustomMenu2.replacementActions.size() > 0) {
                pushFeatureListToStack(entryForCustomMenu2.replacementActions);
            }
        }
        if (!customMenu.name.isEmpty()) {
            character.customData.menuSelections.put(customMenu.name.toLowerCase(), arrayList);
        }
        if (customMenu.advancedFeatures && customMenu.useEntryPreviewText) {
            int i3 = 0;
            while (true) {
                if (i3 >= list.size()) {
                    break;
                }
                CustomFeature.CustomMenuEntry entryForCustomMenu3 = getEntryForCustomMenu(customMenu, list.get(i3));
                if (entryForCustomMenu3 != null) {
                    String str = customMenu.useBullet ? "• " : "";
                    if (customMenu.prefixWithEntryName) {
                        str = str + entryForCustomMenu3.getName() + customMenu.prefixSeperator;
                    }
                    character.noteList.appendNote(0, str + entryForCustomMenu3.previewText.getString(this) + "\n");
                }
                i3++;
            }
            if (customMenu.removeFeatureTextIfReplaced) {
                for (int i4 = 0; i4 < list2.size(); i4++) {
                    CustomFeature.CustomMenuEntry entryForCustomMenu4 = getEntryForCustomMenu(customMenu, list2.get(i4));
                    if (entryForCustomMenu4 != null) {
                        String str2 = customMenu.useBullet ? "• " : "";
                        if (customMenu.prefixWithEntryName) {
                            str2 = str2 + entryForCustomMenu4.getName() + customMenu.prefixSeperator;
                        }
                        character.noteList.replacePartOfNote(0, str2 + entryForCustomMenu4.previewText.getString(this) + "\n", "");
                    }
                }
            }
        }
        processFeatureStack();
    }

    public void applyCustomSkillMenuSelections(CustomFeature.CustomSkillMenu customSkillMenu, List<String> list) {
        String[] strArr = {"athletics", "acrobatics", "sleight of hand", "stealth", "arcana", "history", "investigation", "nature", "religion", "animal handling", "insight", "medicine", "perception", "survival", "deception", "intimidation", "performance", "persuasion"};
        Character character = this.characterData;
        if (this.creationManager.creating) {
            character = this.creationManager.getCharacter();
            this.creationManager.addSkillMenuSelections(list, false);
        }
        for (int i = 0; i < 18; i++) {
            if (list.contains(strArr[i])) {
                character.skillInfo.setSkill(i, true);
                if (customSkillMenu.doubleProficiency) {
                    character.skillInfo.setDouble(i, true);
                }
            }
        }
        processFeatureStack();
    }

    public void addArchetype(CustomClass.CustomArchetype customArchetype) {
        if (customArchetype != null) {
            if (this.creationManager.creating) {
                this.creationManager.addArchetypeSelection(customArchetype.name, customArchetype.className, false);
                this.creationManager.getCharacter().creationArchetype = customArchetype;
                return;
            } else {
                this.characterData.setArchetypeForClass(customArchetype);
                return;
            }
        }
        Log.i("Add Archetype", "Archetype is NULL");
    }

    public void applyCustomAlertDialogChoice(CustomFeature.CustomFeatureDialog customFeatureDialog, boolean z) {
        if (this.creationManager.creating) {
            this.creationManager.addFeatureDialogChoice(customFeatureDialog.text, z);
        }
        if (z) {
            pushFeatureListToStack(customFeatureDialog.acceptFeatures);
        } else {
            pushFeatureListToStack(customFeatureDialog.declineFeatures);
        }
        processFeatureStack();
    }

    public void applyCustomAbilityIncreaseDialogSelections(List<String> list) {
        Character character = this.characterData;
        if (this.creationManager.creating) {
            character = this.creationManager.getCharacter();
            this.creationManager.addAbilityIncreaseDialogChoice(list, false);
        }
        int i = list.size() == 2 ? 1 : 2;
        for (int i2 = 0; i2 < 6; i2++) {
            if (list.contains(Integer.toString(i2))) {
                character.abilityScores.increaseScore(i2, i, character.customData.abilityScoreMaximum[i2]);
            }
        }
        processFeatureStack();
    }

    public void applyCustomFeatMenuSelections(List<String> list) {
        Character character = this.characterData;
        if (this.creationManager.creating) {
            character = this.creationManager.getCharacter();
            if (list.size() > 0) {
                this.creationManager.addFeatMenuSelection(list.get(0), false);
            }
        }
        if (list.size() == 1) {
            character.customData.feats.add(list.get(0));
            CustomFeature.CustomFeat customFeatByName = getCustomFeatByName(list.get(0));
            if (customFeatByName != null) {
                if (customFeatByName.features.size() > 0) {
                    pushFeatureListToStack(customFeatByName.features);
                }
                if (customFeatByName.previewAsFeatureText) {
                    character.noteList.appendNote(0, "• " + customFeatByName.getName() + ": " + customFeatByName.previewText.getString(this) + "\n");
                }
            }
        }
        processFeatureStack();
    }

    public void applyCustomEquipmentSelections(CustomClass customClass, List<Integer> list, List<String> list2) {
        this.creationManager.addGearMenuSelections(customClass.name, list, list2);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        int i = 0;
        for (int i2 = 0; i2 < customClass.equipment.size(); i2++) {
            if (customClass.equipment.get(i2) instanceof CustomClass.WeaponEquipment) {
                arrayList.add(customClass.equipment.get(i2));
                if (((CustomClass.WeaponEquipment) customClass.equipment.get(i2)).weaponChoice()) {
                    arrayList4.add(Integer.valueOf(i));
                    i++;
                }
            } else if (customClass.equipment.get(i2) instanceof CustomClass.ArmorEquipment) {
                arrayList2.add(customClass.equipment.get(i2));
            } else if (customClass.equipment.get(i2) instanceof CustomClass.SelectEquipment) {
                CustomClass.SelectEquipment selectEquipment = (CustomClass.SelectEquipment) customClass.equipment.get(i2);
                for (int i3 = 0; i3 < selectEquipment.entries.size(); i3++) {
                    if (selectEquipment.entries.get(i3) instanceof CustomClass.WeaponEquipment) {
                        if (list.size() > i2 && list.get(i2).intValue() == i3) {
                            arrayList.add(selectEquipment.entries.get(i3));
                            if (((CustomClass.WeaponEquipment) selectEquipment.entries.get(i3)).weaponChoice()) {
                                arrayList4.add(Integer.valueOf(i));
                                i++;
                            }
                        }
                    } else if (selectEquipment.entries.get(i3) instanceof CustomClass.SelectEquipment) {
                        CustomClass.SelectEquipment selectEquipment2 = (CustomClass.SelectEquipment) selectEquipment.entries.get(i3);
                        for (int i4 = 0; i4 < selectEquipment2.entries.size(); i4++) {
                            if (selectEquipment2.entries.get(i4) instanceof CustomClass.WeaponEquipment) {
                                if (list.size() > i2 && list.get(i2).intValue() == i3) {
                                    arrayList.add(selectEquipment2.entries.get(i4));
                                    if (((CustomClass.WeaponEquipment) selectEquipment2.entries.get(i4)).weaponChoice()) {
                                        arrayList4.add(Integer.valueOf(i));
                                        i++;
                                    }
                                }
                            } else if (list.size() > i2 && list.get(i2).intValue() == i3) {
                                if (selectEquipment2.entries.get(i4) instanceof CustomClass.ArmorEquipment) {
                                    arrayList2.add(selectEquipment2.entries.get(i4));
                                } else if (!(selectEquipment2.entries.get(i4) instanceof CustomClass.SelectEquipment) && selectEquipment2.entries.get(i4) != null) {
                                    arrayList3.add(selectEquipment2.entries.get(i4));
                                }
                            }
                        }
                    } else if (list.size() > i2 && list.get(i2).intValue() == i3) {
                        if (selectEquipment.entries.get(i3) instanceof CustomClass.ArmorEquipment) {
                            arrayList2.add(selectEquipment.entries.get(i3));
                        } else if (selectEquipment.entries.get(i3) != null) {
                            arrayList3.add(selectEquipment.entries.get(i3));
                        }
                    }
                }
            } else if (customClass.equipment.get(i2) != null) {
                arrayList3.add(customClass.equipment.get(i2));
            }
        }
        CustomClass.ArmorEquipment armorEquipment = null;
        int size = 0;
        while (size < arrayList2.size()) {
            if (((CustomClass.ArmorEquipment) arrayList2.get(size)).name.toLowerCase().contains("shield")) {
                armorEquipment = (CustomClass.ArmorEquipment) arrayList2.get(size);
                arrayList2.remove(size);
                size = arrayList2.size();
            }
            size++;
        }
        if (arrayList2.size() >= 1 && getCharacter().creationArmor) {
            setStartingArmor(((CustomClass.ArmorEquipment) arrayList2.get(0)).name);
        }
        if (armorEquipment != null) {
            getCharacter().shieldBonus = 2;
        }
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        int i5 = 0;
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            if (((CustomClass.WeaponEquipment) arrayList.get(i6)).weaponChoice()) {
                if (i5 < arrayList4.size() && ((Integer) arrayList4.get(i5)).intValue() < list2.size()) {
                    arrayList5.add(list2.get(((Integer) arrayList4.get(i5)).intValue()));
                    arrayList6.add(list2.get(((Integer) arrayList4.get(i5)).intValue()));
                } else {
                    Log.i("Weapon Error", "Button data not found");
                }
                i5++;
            } else {
                arrayList5.add(((CustomClass.WeaponEquipment) arrayList.get(i6)).name);
                arrayList6.add(((CustomClass.WeaponEquipment) arrayList.get(i6)).getName());
            }
        }
        setStartingWeapons(arrayList5);
        for (int i7 = 0; i7 < arrayList2.size(); i7++) {
            this.creationManager.getCharacter().noteList.appendNote(5, ((CustomClass.ArmorEquipment) arrayList2.get(i7)).getName() + "\n");
        }
        if (armorEquipment != null) {
            this.creationManager.getCharacter().noteList.appendNote(5, armorEquipment.getName() + "\n");
        }
        for (int i8 = 0; i8 < arrayList6.size(); i8++) {
            this.creationManager.getCharacter().noteList.appendNote(5, arrayList6.get(i8) + "\n");
        }
        for (int i9 = 0; i9 < arrayList3.size(); i9++) {
            this.creationManager.getCharacter().noteList.appendNote(5, ((CustomClass.Equipment) arrayList3.get(i9)).getName() + "\n");
        }
        CustomBackground customBackgroundByName = getCustomBackgroundByName(this.creationManager.backgroundName);
        if (customBackgroundByName != null) {
            for (int i10 = 0; i10 < customBackgroundByName.equipment.size(); i10++) {
                this.creationManager.getCharacter().noteList.appendNote(5, customBackgroundByName.equipment.get(i10) + "\n");
            }
        }
        finishedCreationStep();
    }

    public void applyCustomGainHitPointsSelections(int i, int i2, int i3) {
        Character character = this.characterData;
        if (this.creationManager.creating) {
            character = this.creationManager.getCharacter();
            this.creationManager.addGainHitPointsSelections(i2, i3);
        }
        character.maxHealth = i;
        character.currentHealth = i;
        processFeatureStack();
    }

    public boolean showCustomMenu(CustomFeature.CustomMenu customMenu) {
        FragmentManager supportFragmentManager = this.fragmentActivity.getSupportFragmentManager();
        CustomMenuDialog customMenuDialog = new CustomMenuDialog();
        customMenuDialog.customManager = this;
        customMenuDialog.menuData = customMenu;
        Log.i("Menu", "Start");
        if (this.creationManager.creating) {
            List<CharacterCreationManager.MenuTracker> currentMenuList = this.creationManager.getCurrentMenuList();
            if (currentMenuList == null) {
                return false;
            }
            Log.i("Menu", "2nd");
            if (this.creationManager.menuCount < currentMenuList.size() && currentMenuList.get(this.creationManager.menuCount).menuName.equalsIgnoreCase(customMenu.name)) {
                if (this.creationManager.menuCount < this.creationManager.targetMenu) {
                    Log.i("Menu", "Auto Select");
                    applyCustomMenuSelections(customMenu, currentMenuList.get(this.creationManager.menuCount).selections, currentMenuList.get(this.creationManager.menuCount).replacements);
                    return true;
                }
                Log.i("Menu", "Preselections");
                customMenuDialog.preselected = currentMenuList.get(this.creationManager.menuCount).selections;
                customMenuDialog.prereplaced = currentMenuList.get(this.creationManager.menuCount).replacements;
            } else {
                customMenuDialog.preselected = new ArrayList();
                customMenuDialog.prereplaced = new ArrayList();
            }
        } else {
            Log.i("I have no idea", "why");
        }
        customMenuDialog.show(supportFragmentManager, "custom_menu_dialog");
        return false;
    }

    public boolean showSkillMenu(CustomFeature.CustomSkillMenu customSkillMenu) {
        FragmentManager supportFragmentManager = this.fragmentActivity.getSupportFragmentManager();
        CustomSkillMenuDialog customSkillMenuDialog = new CustomSkillMenuDialog();
        customSkillMenuDialog.customManager = this;
        customSkillMenuDialog.menuData = customSkillMenu;
        if (this.creationManager.creating) {
            List<String> currentSkillList = this.creationManager.getCurrentSkillList();
            if (currentSkillList == null) {
                return false;
            }
            if (this.creationManager.menuCount < this.creationManager.targetMenu) {
                applyCustomSkillMenuSelections(customSkillMenu, currentSkillList);
                return true;
            }
            customSkillMenuDialog.preselected = currentSkillList;
        }
        customSkillMenuDialog.show(supportFragmentManager, "custom_skill_menu_dialog");
        return false;
    }

    public boolean showArchetypeMenu() {
        FragmentManager supportFragmentManager = this.fragmentActivity.getSupportFragmentManager();
        CustomArchetypeMenuDialog customArchetypeMenuDialog = new CustomArchetypeMenuDialog();
        customArchetypeMenuDialog.customManager = this;
        customArchetypeMenuDialog.className = this.activeClass;
        if (this.creationManager.creating) {
            List<CharacterCreationManager.MenuTracker> currentMenuList = this.creationManager.getCurrentMenuList();
            if (currentMenuList == null) {
                return false;
            }
            if (this.creationManager.menuCount < currentMenuList.size() && currentMenuList.get(this.creationManager.menuCount).menuName.equalsIgnoreCase("archetype_" + this.activeClass) && currentMenuList.get(this.creationManager.menuCount).selections.size() == 1) {
                if (this.creationManager.menuCount < this.creationManager.targetMenu) {
                    addArchetype(getCustomArchetypeByName(currentMenuList.get(this.creationManager.menuCount).selections.get(0), this.activeClass));
                    return true;
                }
                customArchetypeMenuDialog.preselected = getCustomArchetypeByName(currentMenuList.get(this.creationManager.menuCount).selections.get(0), this.activeClass);
            }
        }
        customArchetypeMenuDialog.show(supportFragmentManager, "custom_archetype_menu_dialog");
        return false;
    }

    public boolean showCustomAlertDialog(CustomFeature.CustomFeatureDialog customFeatureDialog) {
        FragmentManager supportFragmentManager = this.fragmentActivity.getSupportFragmentManager();
        CustomAlertDialog customAlertDialog = new CustomAlertDialog();
        customAlertDialog.customManager = this;
        customAlertDialog.customFeatureDialog = customFeatureDialog;
        if (this.creationManager.creating) {
            List<CharacterCreationManager.MenuTracker> currentMenuList = this.creationManager.getCurrentMenuList();
            if (currentMenuList == null) {
                return false;
            }
            if (this.creationManager.menuCount < currentMenuList.size() && currentMenuList.get(this.creationManager.menuCount).menuName.equalsIgnoreCase(customFeatureDialog.text) && currentMenuList.get(this.creationManager.menuCount).selections.size() == 1 && this.creationManager.menuCount < this.creationManager.targetMenu) {
                applyCustomAlertDialogChoice(customFeatureDialog, Boolean.parseBoolean(currentMenuList.get(this.creationManager.menuCount).selections.get(0)));
                return true;
            }
            customAlertDialog.creation = true;
        }
        customAlertDialog.show(supportFragmentManager, "custom_alert_dialog");
        return false;
    }

    public void showCustomAbilityScoreImprovementDialog() {
        FragmentManager supportFragmentManager = this.fragmentActivity.getSupportFragmentManager();
        CustomAbilityIncreaseDialog customAbilityIncreaseDialog = new CustomAbilityIncreaseDialog();
        customAbilityIncreaseDialog.customManager = this;
        customAbilityIncreaseDialog.show(supportFragmentManager, "increase_ability_score_dialog");
    }

    public boolean showCustomFeatMenu(boolean z) {
        FragmentManager supportFragmentManager = this.fragmentActivity.getSupportFragmentManager();
        CustomFeatMenuDialog customFeatMenuDialog = new CustomFeatMenuDialog();
        customFeatMenuDialog.customManager = this;
        customFeatMenuDialog.increaseAbility = z;
        if (this.creationManager.creating) {
            Log.i("Feat Menu", "" + this.creationManager.progress);
            if (this.creationManager.progress != 8) {
                this.creationManager.getCharacter().creationFeatSelections++;
                return true;
            }
            List<CharacterCreationManager.MenuTracker> currentMenuList = this.creationManager.getCurrentMenuList();
            if (currentMenuList == null) {
                return false;
            }
            if (this.creationManager.menuCount < currentMenuList.size() && currentMenuList.get(this.creationManager.menuCount).menuName.equalsIgnoreCase("featmenu")) {
                if (this.creationManager.menuCount < this.creationManager.targetMenu) {
                    applyCustomFeatMenuSelections(currentMenuList.get(this.creationManager.menuCount).selections);
                    return true;
                }
                customFeatMenuDialog.preselected = currentMenuList.get(this.creationManager.menuCount).selections;
            }
        }
        customFeatMenuDialog.show(supportFragmentManager, "custom_feat_menu_dialog");
        return false;
    }

    public void showCustomGainHitPointsDialog() {
        FragmentManager supportFragmentManager = this.fragmentActivity.getSupportFragmentManager();
        CustomClass customClassByName = getCustomClassByName(this.activeClass);
        if (customClassByName == null) {
            Log.i("Hit Points", "Class Not Found");
            return;
        }
        CustomGainHitPointsDialog customGainHitPointsDialog = new CustomGainHitPointsDialog();
        customGainHitPointsDialog.customManager = this;
        customGainHitPointsDialog.hitDieSize = customClassByName.hitDie;
        if (this.creationManager.creating) {
            if (this.creationManager.hitPointsHitDieValue >= -10) {
                customGainHitPointsDialog.preselectedHitDie = this.creationManager.hitPointsHitDieValue;
            }
            if (this.creationManager.hitPointsMiscBonusValue >= -10) {
                customGainHitPointsDialog.preselectedMiscBonus = this.creationManager.hitPointsMiscBonusValue;
            }
            customGainHitPointsDialog.lastConMod = 0;
            customGainHitPointsDialog.lastMiscBonus = 0;
        } else {
            customGainHitPointsDialog.levelUp = true;
            customGainHitPointsDialog.lastConMod = this.prelevelConMod;
            customGainHitPointsDialog.lastMiscBonus = this.prelevelMiscHPMod;
        }
        customGainHitPointsDialog.show(supportFragmentManager, "custom_gain_hit_points_dialog");
    }

    public Character getCharacter() {
        CharacterCreationManager characterCreationManager = this.creationManager;
        if (characterCreationManager != null && characterCreationManager.creating) {
            return this.creationManager.getCharacter();
        }
        return this.characterData;
    }

    public List<CustomRace.AbilityScoreBonus> getAbilityScoreBonusesforRaceAndSubrace(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        int size = 0;
        int size2 = 0;
        while (size2 < this.races.size()) {
            if (this.races.get(size2).name.equalsIgnoreCase(str)) {
                arrayList.addAll(this.races.get(size2).getAbilityScores());
                size2 = this.races.size();
            }
            size2++;
        }
        while (size < this.subraces.size()) {
            if (this.subraces.get(size).name.equalsIgnoreCase(str2) && this.subraces.get(size).race.equalsIgnoreCase(str)) {
                arrayList.addAll(this.subraces.get(size).getAbilityScores());
                size = this.subraces.size();
            }
            size++;
        }
        return arrayList;
    }

    public String getSharedVariable(String str) {
        if (this.sharedVariableStack.size() > 0 && this.sharedVariableStack.peek().containsKey(str)) {
            return this.sharedVariableStack.peek().get(str);
        }
        return "";
    }

    public int getMenuReplacementCount(int i) {
        String sharedVariable = getSharedVariable("replace");
        if (!sharedVariable.isEmpty()) {
            try {
                int i2 = Integer.parseInt(sharedVariable);
                if (i2 > 0) {
                    return i2;
                }
            } catch (Exception unused) {
            }
        }
        return i;
    }

    public int getMenuSelectionCount(int i) {
        String sharedVariable = getSharedVariable("selections");
        if (!sharedVariable.isEmpty()) {
            try {
                int i2 = Integer.parseInt(sharedVariable);
                if (i2 >= 0) {
                    return i2;
                }
            } catch (Exception unused) {
            }
        }
        return i;
    }

    public List<CustomFeature> getFeaturesForLevel(List<CustomClass.ClassLevel> list, int i) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Collections.sort(list);
            Log.i("LevelList", "Size " + list.size());
            int size = 0;
            while (size < list.size()) {
                Log.i("LevelList", size + " Level " + list.get(size).level);
                if (list.get(size).level == i) {
                    arrayList.addAll(list.get(size).features);
                } else if (list.get(size).level > i) {
                    size = list.size();
                }
                size++;
            }
            if (list.size() > 0 && list.get(0).level == -1) {
                arrayList.addAll(list.get(0).features);
            }
            return arrayList;
        }
        Log.i("Features", "LevelList is NULL");
        return arrayList;
    }

    public List<CustomWeapon> getListOfClassWeapons(CustomClass customClass) {
        ArrayList arrayList = new ArrayList();
        if (customClass != null) {
            ArrayList<String> arrayList2 = new ArrayList<>();
            for (int i = 0; i < customClass.weapons.size(); i++) {
                String str = customClass.weapons.get(i);
                if (str.contains(",")) {
                    arrayList2.addAll(new ArrayList<>(Arrays.asList(str.split(","))));
                } else {
                    arrayList2.add(str);
                }
            }
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                String strTrim = arrayList2.get(i2).trim();
                if (strTrim.equalsIgnoreCase("simple weapons")) {
                    for (int i3 = 0; i3 < this.weapons.size(); i3++) {
                        CustomWeapon customWeapon = this.weapons.get(i3);
                        if (customWeapon.getType() == 1 && !arrayList.contains(customWeapon)) {
                            arrayList.add(customWeapon);
                        }
                    }
                } else if (strTrim.equalsIgnoreCase("martial weapons")) {
                    for (int i4 = 0; i4 < this.weapons.size(); i4++) {
                        CustomWeapon customWeapon2 = this.weapons.get(i4);
                        if (customWeapon2.getType() == 2 && !arrayList.contains(customWeapon2)) {
                            arrayList.add(customWeapon2);
                        }
                    }
                } else {
                    CustomWeapon customWeaponByName = getCustomWeaponByName(strTrim);
                    if (customWeaponByName == null && strTrim.substring(strTrim.length() - 1).equalsIgnoreCase("s") && (customWeaponByName = getCustomWeaponByName(strTrim.substring(0, strTrim.length() - 1))) == null && strTrim.substring(strTrim.length() - 2).equalsIgnoreCase("es")) {
                        customWeaponByName = getCustomWeaponByName(strTrim.substring(0, strTrim.length() - 2));
                    }
                    if (customWeaponByName != null && !arrayList.contains(customWeaponByName)) {
                        arrayList.add(customWeaponByName);
                    }
                }
            }
        }
        return arrayList;
    }

    public String getCharacterClassListAsString() {
        CustomClass customClassByName;
        String str = "";
        for (int i = 0; i < getCharacter().customData.classList.size(); i++) {
            int i2 = getCharacter().customData.classList.get(i).level;
            if (i2 > 0 && (customClassByName = getCustomClassByName(getCharacter().customData.classList.get(i).className)) != null) {
                if (str.length() > 0) {
                    str = str + ", ";
                }
                str = str + customClassByName.getName() + " " + i2;
            }
        }
        return str;
    }

    public void unarmedStrikeDamageHasChanged() {
        Character character = getCharacter();
        ArrayList arrayList = new ArrayList();
        arrayList.add("unarmed strike");
        for (int i = 0; i < character.customData.classWeaponsUseUnarmedDamage.size(); i++) {
            Log.i("Weap Class", i + ": " + character.customData.classWeaponsUseUnarmedDamage.get(i));
            List<CustomWeapon> listOfClassWeapons = getListOfClassWeapons(getCustomClassByName(character.customData.classWeaponsUseUnarmedDamage.get(i)));
            for (int i2 = 0; i2 < listOfClassWeapons.size(); i2++) {
                if (!arrayList.contains(listOfClassWeapons.get(i2).name.toLowerCase())) {
                    arrayList.add(listOfClassWeapons.get(i2).name.toLowerCase());
                }
            }
        }
        for (int i3 = 0; i3 < character.weaponList.getWeaponCount(); i3++) {
            if (arrayList.contains(character.weaponList.getWeaponName(i3).toLowerCase()) && character.weaponList.getWeaponDieSize(i3) * character.weaponList.getWeaponDieNumber(i3) < character.customData.unarmoredStrikeDieNumber * character.customData.unarmoredStrikeDieSize) {
                character.weaponList.setWeaponDieNumber(i3, character.customData.unarmoredStrikeDieNumber);
                character.weaponList.setWeaponDieSize(i3, character.customData.unarmoredStrikeDieSize);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:168:0x0452 A[PHI: r5 r7 r9 r10 r11 r12
      0x0452: PHI (r5v45 int) = (r5v32 int), (r5v33 int), (r5v47 int) binds: [B:215:0x05a8, B:208:0x0589, B:167:0x044a] A[DONT_GENERATE, DONT_INLINE]
      0x0452: PHI (r7v78 int) = (r7v59 int), (r7v60 int), (r7v80 int) binds: [B:215:0x05a8, B:208:0x0589, B:167:0x044a] A[DONT_GENERATE, DONT_INLINE]
      0x0452: PHI (r9v28 int) = (r9v8 int), (r9v23 int), (r9v30 int) binds: [B:215:0x05a8, B:208:0x0589, B:167:0x044a] A[DONT_GENERATE, DONT_INLINE]
      0x0452: PHI (r10v27 int) = (r10v22 int), (r10v23 int), (r10v29 int) binds: [B:215:0x05a8, B:208:0x0589, B:167:0x044a] A[DONT_GENERATE, DONT_INLINE]
      0x0452: PHI (r11v11 int) = (r11v8 int), (r11v9 int), (r11v12 int) binds: [B:215:0x05a8, B:208:0x0589, B:167:0x044a] A[DONT_GENERATE, DONT_INLINE]
      0x0452: PHI (r12v9 int) = (r12v19 int), (r12v20 int), (r12v11 int) binds: [B:215:0x05a8, B:208:0x0589, B:167:0x044a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:246:0x070b  */
    /* JADX WARN: Code duplicated, block: B:247:0x070d  */
    /* JADX WARN: Code duplicated, block: B:250:0x0712  */
    /* JADX WARN: Code duplicated, block: B:253:0x0718  */
    /* JADX WARN: Code duplicated, block: B:256:0x071e  */
    /* JADX WARN: Code duplicated, block: B:260:0x0728  */
    /* JADX WARN: Code duplicated, block: B:262:0x072c  */
    /* JADX WARN: Code duplicated, block: B:263:0x0733 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:264:0x0735  */
    /* JADX WARN: Code duplicated, block: B:265:0x073c  */
    /* JADX WARN: Code duplicated, block: B:267:0x073f  */
    /* JADX WARN: Code duplicated, block: B:268:0x0746  */
    public void updateCharacterToUseCustomData() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = 2;
        int i8;
        int i9;
        boolean z;
        boolean z2 = false;
        int i10;
        boolean z3;
        boolean z4 = false;
        boolean z5;
        boolean z6 = false;
        String[] stringArray = this.fragmentActivity.getResources().getStringArray(R.array.background_array);
        String[] stringArray2 = this.fragmentActivity.getResources().getStringArray(R.array.race_array);
        String[] stringArray3 = this.fragmentActivity.getResources().getStringArray(R.array.class_names_array);
        Character character = getCharacter();
        char c = '\r';
        if (character.backgroundCode >= 0 && character.backgroundCode < 13 && stringArray.length > character.backgroundCode) {
            character.customData.background = stringArray[character.backgroundCode];
        }
        int i11 = 11;
        int i12 = 8;
        int i13 = 3;
        int i14 = 5;
        int i15 = 2;
        int i16 = 1;
        if (character.raceCode >= 0 && character.raceCode < 13 && stringArray2.length > character.raceCode) {
            character.customData.race = stringArray2[character.raceCode];
            if (character.raceCode == 0) {
                String[] stringArray4 = this.fragmentActivity.getResources().getStringArray(R.array.dwarf_subraces_array);
                if (character.subraceCode == 2) {
                    character.customData.subRace = "Gray Dwarf";
                } else if (character.subraceCode >= 0 && character.subraceCode < stringArray4.length) {
                    character.customData.subRace = stringArray4[character.subraceCode];
                    if (character.subraceCode == 0) {
                        character.customData.hitPointsLevelUpBonus++;
                    }
                }
            } else if (character.raceCode == 1) {
                String[] stringArray5 = this.fragmentActivity.getResources().getStringArray(R.array.elf_subraces_array);
                if (character.subraceCode >= 0 && character.subraceCode < stringArray5.length) {
                    character.customData.subRace = stringArray5[character.subraceCode];
                }
            } else if (character.raceCode == 2) {
                String[] stringArray6 = this.fragmentActivity.getResources().getStringArray(R.array.halfling_subraces_array);
                if (character.subraceCode == 2) {
                    character.customData.subRace = "Ghostwise Halfling";
                } else if (character.subraceCode >= 0 && character.subraceCode < stringArray6.length) {
                    character.customData.subRace = stringArray6[character.subraceCode] + " Halfling";
                }
            } else if (character.raceCode == 3) {
                if (character.subraceCode == 0) {
                    character.customData.subRace = "Human";
                } else if (character.subraceCode == 1) {
                    character.customData.subRace = "Human Variant";
                }
            } else if (character.raceCode == 5) {
                String[] stringArray7 = this.fragmentActivity.getResources().getStringArray(R.array.gnome_subraces_array);
                if (character.subraceCode >= 0 && character.subraceCode < stringArray7.length) {
                    character.customData.subRace = stringArray7[character.subraceCode];
                }
            } else if (character.raceCode == 6) {
                if (character.subraceCode == 0) {
                    character.customData.subRace = "Half-Elf";
                } else if (character.subraceCode == 1) {
                    character.customData.subRace = "Half-Elf Variant";
                }
            } else if (character.raceCode == 8) {
                if (character.subraceCode == 0) {
                    character.customData.subRace = "Tiefling";
                } else if (character.subraceCode == 1) {
                    character.customData.subRace = "Tiefling Variant";
                }
            } else if (character.raceCode == 11) {
                String[] stringArray8 = this.fragmentActivity.getResources().getStringArray(R.array.genasi_subraces_array);
                if (character.subraceCode >= 0 && character.subraceCode < stringArray8.length) {
                    character.customData.subRace = stringArray8[character.subraceCode];
                }
            }
        }
        List<Integer> classList = character.classTracker.getClassList();
        int i17 = 0;
        int i18 = 0;
        boolean z7 = false;
        while (true) {
            char c2 = c;
            if (i18 >= classList.size()) {
                break;
            }
            if (classList.get(i18).intValue() >= 0) {
                i3 = i11;
                if (classList.get(i18).intValue() < stringArray3.length) {
                    CustomClass customClassByName = getCustomClassByName(stringArray3[classList.get(i18).intValue()]);
                    if (customClassByName != null) {
                        List<CustomClass.CustomArchetype> unsortedListOfBaseArchetypesForClass = getUnsortedListOfBaseArchetypesForClass(customClassByName.name);
                        character.customData.addClass(customClassByName);
                        i2 = i12;
                        int classLevel = character.classTracker.getClassLevel(classList.get(i18).intValue());
                        character.customData.setClassLevel(customClassByName.name, classLevel);
                        int archetype = character.classTracker.getArchetype(classList.get(i18).intValue());
                        if (archetype >= 0 && archetype < unsortedListOfBaseArchetypesForClass.size()) {
                            character.customData.setArchetypeForClass(unsortedListOfBaseArchetypesForClass.get(archetype));
                        }
                        if (classList.get(i18).intValue() == i16) {
                            convertFightingStyleData(i16);
                            boolean z8 = z7;
                            if (classLevel >= i14) {
                                z8 = i16 != 0;
                            }
                            if (classLevel >= i13 && archetype == i16) {
                                convertCombatSuperiorityData();
                            }
                            i = i14;
                            z7 = z8;
                        } else {
                            int iIntValue = classList.get(i18).intValue();
                            boolean z9 = i16 != 0;
                            int i19 = i14;
                            if (iIntValue == i15) {
                                String[] strArr = new String[19];
                                strArr[i17] = "Athletics";
                                strArr[z9 ? 1 : 0] = "Acrobatics";
                                strArr[i15] = "Sleight of Hand";
                                strArr[i13] = "Stealth";
                                strArr[4] = "Arcana";
                                strArr[i19] = "History";
                                strArr[6] = "Investigation";
                                strArr[7] = "Nature";
                                strArr[i2] = "Religion";
                                strArr[9] = "Animal Handling";
                                strArr[10] = "Insight";
                                strArr[i3] = "Medicine";
                                strArr[12] = "Perception";
                                strArr[c2] = "Survival";
                                strArr[14] = "Deception";
                                strArr[15] = "Intimidation";
                                strArr[16] = "Performance";
                                strArr[17] = "Persuasion";
                                strArr[18] = "Thieves' Tools";
                                List<String> arrayList = new ArrayList<>();
                                if (character.customData.menuSelections.containsKey("expertise")) {
                                    arrayList = character.customData.menuSelections.get("expertise");
                                }
                                List<Integer> featureList = character.classTracker.getFeatureList(i15, i17);
                                for (int i20 = i17; i20 < featureList.size(); i20++) {
                                    if (featureList.get(i20).intValue() >= 0 && featureList.get(i20).intValue() < 19) {
                                        arrayList.add(strArr[featureList.get(i20).intValue()]);
                                    }
                                }
                                if (arrayList.size() > 0) {
                                    character.customData.menuSelections.put("expertise", arrayList);
                                }
                            } else {
                                if (classList.get(i18).intValue() != i13) {
                                    if (classList.get(i18).intValue() == 4) {
                                        character.customData.addClassFeature("Unarmored Defense");
                                        boolean z10 = z7;
                                        if (classLevel >= i19) {
                                            z10 = z9;
                                        }
                                        if (classLevel >= 20) {
                                            character.setOrModifyAbilityScoreMax(z9, i17, 24);
                                            character.setOrModifyAbilityScoreMax(z9, 2, 24);
                                        }
                                        i17 = i17;
                                        i13 = i13;
                                        z6 = z10;
                                    } else if (classList.get(i18).intValue() == 5) {
                                        if (classLevel >= i13) {
                                            String[] strArr2 = new String[19];
                                            strArr2[i17] = "athletics";
                                            strArr2[1] = "acrobatics";
                                            strArr2[2] = "sleight of hand";
                                            strArr2[i13] = "stealth";
                                            strArr2[4] = "arcana";
                                            strArr2[5] = "history";
                                            strArr2[6] = "investigation";
                                            strArr2[7] = "nature";
                                            strArr2[8] = "religion";
                                            strArr2[9] = "animal handling";
                                            strArr2[10] = "insight";
                                            strArr2[i3] = "medicine";
                                            strArr2[12] = "perception";
                                            strArr2[c2] = "survival";
                                            strArr2[14] = "deception";
                                            strArr2[15] = "intimidation";
                                            strArr2[16] = "performance";
                                            strArr2[17] = "persuasion";
                                            strArr2[18] = "thieves' tools";
                                            List<String> arrayList2 = new ArrayList<>();
                                            if (character.customData.menuSelections.containsKey("expertise")) {
                                                arrayList2 = character.customData.menuSelections.get("expertise");
                                            }
                                            i4 = i13;
                                            List<Integer> featureList2 = character.classTracker.getFeatureList(5, i17);
                                            for (int i21 = i17; i21 < featureList2.size(); i21++) {
                                                if (featureList2.get(i21).intValue() >= 0 && featureList2.get(i21).intValue() < 19) {
                                                    arrayList2.add(strArr2[featureList2.get(i21).intValue()]);
                                                }
                                            }
                                            if (arrayList2.size() > 0) {
                                                character.customData.menuSelections.put("expertise", arrayList2);
                                            }
                                        } else {
                                            i4 = i13;
                                        }
                                        if (archetype == 1) {
                                            if (classLevel >= 6) {
                                                i3 = i3;
                                                i13 = i4;
                                                i17 = 0;
                                                i = 5;
                                                i15 = 2;
                                                i16 = 1;
                                                z7 = true;
                                                i2 = 8;
                                            }
                                            i13 = i4;
                                            i17 = 0;
                                            z6 = z7;
                                        } else {
                                            i16 = 1;
                                            i3 = i3;
                                            i13 = i4;
                                            i17 = 0;
                                            i = 5;
                                        }
                                    } else {
                                        i4 = i13;
                                        if (classList.get(i18).intValue() == 6) {
                                            if (classLevel < 2 || archetype != 0) {
                                                i15 = 2;
                                                i3 = i3;
                                                i13 = i4;
                                                i17 = 0;
                                                i = 5;
                                                z4 = z7;
                                            } else {
                                                int feature = character.classTracker.getFeature(6, 0, 0);
                                                String[] strArr3 = new String[8];
                                                strArr3[0] = "Arctic";
                                                strArr3[1] = "Coast";
                                                strArr3[2] = "Desert";
                                                strArr3[i4] = "Forest";
                                                strArr3[4] = "Grassland";
                                                strArr3[5] = "Mountain";
                                                strArr3[6] = "Swamp";
                                                strArr3[7] = "Underdark";
                                                if (feature >= 0 && feature < 8) {
                                                    character.customData.addClassFeature("Circle Spells - " + strArr3[feature]);
                                                }
                                                i13 = i4;
                                                i17 = 0;
                                                z6 = z7;
                                            }
                                            i16 = 1;
                                            z7 = z4;
                                            i2 = 8;
                                        } else {
                                            if (classList.get(i18).intValue() == 7) {
                                                character.customData.addClassFeature("Unarmored Defense");
                                                character.customData.addClassToUseUnarmedDamage("monk");
                                                character.customData.addClassToMeleeCanUseDex("monk");
                                                if (classLevel >= 5) {
                                                    i10 = 6;
                                                    z3 = true;
                                                } else {
                                                    i10 = 4;
                                                    z3 = z7;
                                                }
                                                if (classLevel >= i3) {
                                                    i10 = 8;
                                                }
                                                if (classLevel >= 17) {
                                                    i10 = 10;
                                                }
                                                character.customData.unarmoredStrikeDieNumber = i10;
                                                z2 = z3;
                                                if (classLevel >= i4) {
                                                    z2 = z3;
                                                    if (archetype == 2) {
                                                        String[] strArr4 = new String[16];
                                                        strArr4[0] = "Breath of Winter";
                                                        strArr4[1] = "Clench of the North Wind";
                                                        strArr4[2] = "Eternal Mountain Defense";
                                                        strArr4[i4] = "Fangs of the Fire Snake";
                                                        strArr4[4] = "Fist of Four Thunders";
                                                        strArr4[5] = "Fist of Unbroken Air";
                                                        strArr4[6] = "Flames of the Phoenix";
                                                        strArr4[7] = "Gong of the Summit";
                                                        strArr4[8] = "Mist Stance";
                                                        strArr4[9] = "Ride the Wind";
                                                        strArr4[10] = "River of Hungry Flame";
                                                        strArr4[11] = "Rush of the Gale Spirits";
                                                        strArr4[12] = "Shape the Flowing River";
                                                        strArr4[c2] = "Sweeping Cinder Strike";
                                                        strArr4[14] = "Water Whip";
                                                        strArr4[15] = "Wave of Rolling Earth";
                                                        convertClassFeatureToCustomDataUsingList(7, 1, strArr4, "elemental disciplines");
                                                        z2 = z3;
                                                    }
                                                }
                                            } else if (classList.get(i18).intValue() == 8) {
                                                if (classLevel >= 2) {
                                                    convertFightingStyleData(8);
                                                }
                                                i = 5;
                                                i15 = 2;
                                                i17 = 0;
                                                i3 = 11;
                                                i13 = 3;
                                                i16 = 1;
                                                i16 = 1;
                                                z7 = z7;
                                                if (classLevel >= 5) {
                                                    z7 = true;
                                                }
                                                i2 = 8;
                                            } else {
                                                i = 5;
                                                if (classList.get(i18).intValue() == 9) {
                                                    if (classLevel >= 2) {
                                                        convertFightingStyleData(9);
                                                    }
                                                    i17 = 0;
                                                    i3 = 11;
                                                    i13 = 3;
                                                    i15 = 2;
                                                    i16 = 1;
                                                    i16 = 1;
                                                    z7 = z7;
                                                    if (classLevel >= 5) {
                                                        z7 = true;
                                                    }
                                                    i2 = 8;
                                                } else if (classList.get(i18).intValue() == 10) {
                                                    if (classLevel >= 3) {
                                                        i9 = 1;
                                                        convertClassFeatureToCustomDataUsingList(10, 1, new String[]{"Careful Spell", "Distant Spell", "Empowered Spell", "Extended Spell", "Heightened Spell", "Quickened Spell", "Subtle Spell", "Twinned Spell"}, "metamagic");
                                                    } else {
                                                        i9 = 1;
                                                    }
                                                    if (archetype == 0) {
                                                        character.customData.hitPointsLevelUpBonus += i9;
                                                        z2 = z7;
                                                    } else {
                                                        i16 = i9;
                                                        i17 = 0;
                                                        i3 = 11;
                                                        i = 5;
                                                        i13 = 3;
                                                    }
                                                } else {
                                                    i3 = 11;
                                                    if (classList.get(i18).intValue() == 11) {
                                                        if (classLevel >= 2) {
                                                            String[] strArr5 = new String[32];
                                                            strArr5[0] = "Agonizing Blast";
                                                            strArr5[1] = "Armor of Shadows";
                                                            strArr5[2] = "Ascendant Step";
                                                            strArr5[3] = "Beast Speech";
                                                            strArr5[4] = "Beguiling Influence";
                                                            strArr5[5] = "Bewitching Whispers";
                                                            strArr5[6] = "Book of Ancient Secrets";
                                                            strArr5[7] = "Chains of Carceri";
                                                            i2 = 8;
                                                            strArr5[8] = "Devil's Sight";
                                                            strArr5[9] = "Dreadful Word";
                                                            strArr5[10] = "Eldritch Sight";
                                                            strArr5[11] = "Eldritch Spear";
                                                            strArr5[12] = "Eyes of the Rune Keeper";
                                                            strArr5[c2] = "Fiendish Vigor";
                                                            strArr5[14] = "Gaze of Two Minds";
                                                            strArr5[15] = "Lifedrinker";
                                                            strArr5[16] = "Mask of Many Faces";
                                                            strArr5[17] = "Master of Myriad Forms";
                                                            strArr5[18] = "Minions of Chaos";
                                                            strArr5[19] = "Mire the Mind";
                                                            strArr5[20] = "Misty Visions";
                                                            strArr5[21] = "One with Shadows";
                                                            strArr5[22] = "Otherworldly Leap";
                                                            strArr5[23] = "Repelling Blast";
                                                            strArr5[24] = "Sculptor of Flesh";
                                                            strArr5[25] = "Sign of Ill Omen";
                                                            strArr5[26] = "Thief of Five Fates";
                                                            strArr5[27] = "Thirsting Blade";
                                                            strArr5[28] = "Visions of Distant Realms";
                                                            strArr5[29] = "Voice of the Chain Master";
                                                            strArr5[30] = "Whispers of the Grave";
                                                            strArr5[31] = "Witch Sight";
                                                            i5 = 11;
                                                            i6 = 1;
                                                            convertClassFeatureToCustomDataUsingList(11, 1, strArr5, "eldritch invocations");
                                                        } else {
                                                            i5 = 11;
                                                            i6 = 1;
                                                            i2 = 8;
                                                        }
                                                        if (classLevel >= 3) {
                                                            i17 = 0;
                                                            int feature2 = character.classTracker.getFeature(i5, 0, 0);
                                                            if (feature2 == 0) {
                                                                character.customData.addClassFeature("Pact of the Chain");
                                                            } else {
                                                                if (feature2 == i6) {
                                                                    character.customData.addClassFeature("Pact of the Blade");
                                                                } else {
                                                                    i7 = 2;
                                                                    if (feature2 == 2) {
                                                                        character.customData.addClassFeature("Pact of the Tome");
                                                                    }
                                                                }
                                                                if (classLevel >= i7) {
                                                                    i8 = 2;
                                                                } else {
                                                                    i8 = 1;
                                                                }
                                                                i3 = 11;
                                                                if (classLevel >= 11) {
                                                                    i8++;
                                                                }
                                                                if (classLevel >= 17) {
                                                                    i8++;
                                                                }
                                                                if (classLevel >= 9) {
                                                                    i = 5;
                                                                    character.spellList.setCustomRestoreOnRestAtLevel(5, i8);
                                                                } else {
                                                                    i = 5;
                                                                    if (classLevel >= 7) {
                                                                        character.spellList.setCustomRestoreOnRestAtLevel(4, i8);
                                                                    } else if (classLevel >= 5) {
                                                                        i13 = 3;
                                                                        character.spellList.setCustomRestoreOnRestAtLevel(3, i8);
                                                                        i15 = 2;
                                                                        i16 = 1;
                                                                    } else {
                                                                        i13 = 3;
                                                                        if (classLevel >= 3) {
                                                                            i15 = 2;
                                                                            character.spellList.setCustomRestoreOnRestAtLevel(2, i8);
                                                                            i16 = 1;
                                                                        } else {
                                                                            i15 = 2;
                                                                            i16 = 1;
                                                                            character.spellList.setCustomRestoreOnRestAtLevel(1, i8);
                                                                        }
                                                                    }
                                                                }
                                                                i13 = 3;
                                                                i15 = 2;
                                                                i16 = 1;
                                                            }
                                                        } else {
                                                            i17 = 0;
                                                        }
                                                        i7 = 2;
                                                        if (classLevel >= i7) {
                                                            i8 = 2;
                                                        } else {
                                                            i8 = 1;
                                                        }
                                                        i3 = 11;
                                                        if (classLevel >= 11) {
                                                            i8++;
                                                        }
                                                        if (classLevel >= 17) {
                                                            i8++;
                                                        }
                                                        if (classLevel >= 9) {
                                                            i = 5;
                                                            character.spellList.setCustomRestoreOnRestAtLevel(5, i8);
                                                        } else {
                                                            i = 5;
                                                            if (classLevel >= 7) {
                                                                character.spellList.setCustomRestoreOnRestAtLevel(4, i8);
                                                            } else if (classLevel >= 5) {
                                                                i13 = 3;
                                                                character.spellList.setCustomRestoreOnRestAtLevel(3, i8);
                                                                i15 = 2;
                                                                i16 = 1;
                                                            } else {
                                                                i13 = 3;
                                                                if (classLevel >= 3) {
                                                                    i15 = 2;
                                                                    character.spellList.setCustomRestoreOnRestAtLevel(2, i8);
                                                                    i16 = 1;
                                                                } else {
                                                                    i15 = 2;
                                                                    i16 = 1;
                                                                    character.spellList.setCustomRestoreOnRestAtLevel(1, i8);
                                                                }
                                                            }
                                                        }
                                                        i13 = 3;
                                                        i15 = 2;
                                                        i16 = 1;
                                                    } else {
                                                        i17 = 0;
                                                        z = z7;
                                                        i = 5;
                                                        i13 = 3;
                                                        z5 = z;
                                                        i15 = 2;
                                                        z4 = z5;
                                                        i16 = 1;
                                                        z7 = z4;
                                                        i2 = 8;
                                                    }
                                                }
                                            }
                                            i17 = 0;
                                            i3 = 11;
                                            z = z2;
                                            i = 5;
                                            i13 = 3;
                                            z5 = z;
                                            i15 = 2;
                                            z4 = z5;
                                            i16 = 1;
                                            z7 = z4;
                                            i2 = 8;
                                        }
                                    }
                                    i = 5;
                                    z5 = z6;
                                    i15 = 2;
                                    z4 = z5;
                                    i16 = 1;
                                    z7 = z4;
                                    i2 = 8;
                                } else if (classLevel >= 6) {
                                    if (archetype == i2) {
                                        i17 = i17;
                                        i2 = i2;
                                        i16 = z9 ? 1 : 0;
                                        z7 = i16 != 0;
                                    } else {
                                        i2 = i2;
                                    }
                                    i = i19;
                                    i15 = 2;
                                } else {
                                    i17 = i17;
                                    i13 = i13;
                                    i3 = i3;
                                    i16 = z9 ? 1 : 0;
                                    i = i19;
                                }
                                i15 = 2;
                                z7 = z7;
                                i2 = 8;
                            }
                            i16 = z9 ? 1 : 0;
                            z7 = z7;
                            i = i19;
                            i15 = 2;
                        }
                    } else {
                        int i22 = i14;
                        i13 = i13;
                        i = i22;
                        i17 = i17;
                        i2 = i12;
                        i3 = i3;
                        Log.i("Class Update", "Class Not Found");
                    }
                } else {
                    i = i14;
                    i2 = i12;
                    z7 = z7;
                }
                i3 = i3;
            } else {
                int i23 = i14;
                i13 = i13;
                i = i23;
                i2 = i12;
                i3 = i11;
                i17 = i17;
            }
            i18++;
            int i24 = i13;
            i14 = i;
            i13 = i24;
            i17 = i17;
            i11 = i3;
            c = c2;
            i12 = i2;
            z7 = z7;
        }
        int i25 = i17;
        if (z7) {
            character.customData.addClassFeature("Extra Attack");
        }
        for (int i26 = i25; i26 < character.featCode.size(); i26++) {
            int i27 = character.featCode.get(i26);
            if (i27 >= 0 && i27 < this.feats.size()) {
                character.customData.addFeat(this.feats.get(i27).name);
            }
        }
        if (character.featCode.contains(22)) {
            convertCombatSuperiorityData();
        }
        if (character.featCode.contains(38) && character.customData.unarmoredStrikeDieNumber < 4) {
            character.customData.unarmoredStrikeDieSize = 4;
        }
        character.raceCode = -543;
    }

    private void convertClassFeatureToCustomDataUsingList(int i, int i2, String[] strArr, String str) {
        Character character = getCharacter();
        List<String> arrayList = new ArrayList<>();
        if (character.customData.menuSelections.containsKey(str)) {
            arrayList = character.customData.menuSelections.get(str);
        }
        List<Integer> featureList = character.classTracker.getFeatureList(i, i2);
        for (int i3 = 0; i3 < featureList.size(); i3++) {
            if (featureList.get(i3).intValue() >= 0 && strArr != null && featureList.get(i3).intValue() < strArr.length) {
                arrayList.add(strArr[featureList.get(i3).intValue()]);
            }
        }
        if (arrayList.size() > 0) {
            character.customData.menuSelections.put(str, arrayList);
        }
    }

    private void convertFightingStyleData(int i) {
        convertClassFeatureToCustomDataUsingList(i, 0, new String[]{"Archery", "Defense", "Dueling", "Great Weapon Fighting", "Protection", "Two-Weapon Fighting"}, "fighting style");
    }

    private void convertCombatSuperiorityData() {
        convertClassFeatureToCustomDataUsingList(1, 1, new String[]{"Commander's Strike", "Disarming Attack", "Distracting Strike", "Evasive Footwork", "Feinting Attack", "Goading Attack", "Lunging Attack", "Maneuvering Attack", "Menacing Attack", "Parry", "Precision Attack", "Pushing Attack", "Rally", "Riposte", "Sweeping Attack", "Trip Attack"}, "combat superiority maneuvers");
    }

    public List<CustomClass.CustomArchetype> getUnsortedListOfBaseArchetypesForClass(String str) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.archetypes.size(); i++) {
            if (this.archetypes.get(i).className.equalsIgnoreCase(str)) {
                arrayList.add(this.archetypes.get(i));
            }
        }
        return arrayList;
    }

    public String getPolicy() {
        FragmentActivity fragmentActivity = this.fragmentActivity;
        if (fragmentActivity != null) {
            return fragmentActivity.getResources().getString(R.string.privacypolicy);
        }
        return "";
    }

    public String simpleEncode() {
        return simpleEncode(19);
    }

    public String simpleEncode(int i) {
        StringWriter stringWriter = new StringWriter();
        try (InputStream input = this.fragmentActivity.getResources().openRawResource(R.raw.simple);
             BufferedReader reader = new BufferedReader(new InputStreamReader(input, java.nio.charset.StandardCharsets.UTF_8))) {
            char[] buffer = new char[1024];
            int count;
            while ((count = reader.read(buffer)) != -1) {
                stringWriter.write(buffer, 0, count);
            }
        } catch (Exception e) {
            Log.e("SIMPLECONTENT", "Unable to read simple content", e);
        }
        String result = orderContentUpdateString(i, codeContentUpdateString(i, stringWriter.toString(), true), true);
        Log.i("SIMPLECONTENT", result);
        return result;
    }

    public void stuff() {
        InputStream inputStreamOpenRawResource = this.fragmentActivity.getResources().openRawResource(R.raw.custom_master_list);
        StringWriter stringWriter = new StringWriter();
        char[] cArr = new char[1024];
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenRawResource, "CP1252"));
            while (true) {
                int i = bufferedReader.read(cArr);
                if (i == -1) {
                    break;
                } else {
                    stringWriter.write(cArr, 0, i);
                }
            }
        } catch (Exception unused) {
        }
        String str = stringWriter + getPolicy();
        ArrayList arrayList = new ArrayList();
        char c = '\uFFFF';
        char c2 = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt > c2) {
                c2 = cCharAt;
            }
            if (cCharAt < c) {
                c = cCharAt;
            }
            if (!arrayList.contains(java.lang.Character.valueOf(cCharAt))) {
                arrayList.add(java.lang.Character.valueOf(cCharAt));
            }
        }
        Log.i("CHARTEST", "-> " + c + " : " + c2 + " (" + ((int) c) + ") : (" + ((int) c2) + ")");
        Log.i("CHARTEST", "-? " + arrayList.size());
        Collections.sort(arrayList);
        Log.i("CHARTEST", "-! " + arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            arrayList2.add(Integer.valueOf(((java.lang.Character) arrayList.get(i3)).charValue()));
        }
        Log.i("CHARTEST", "-= " + arrayList2);
        Log.i("CHARTEST", "-{ ~, ");
    }

    public void buildContentUpdateString(int i, int i2, String str) {
        if (i <= getContentVersion()) {
            return;
        }
        String strCodeContentUpdateString = codeContentUpdateString(i2, orderContentUpdateString(i2, str, false), false);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject = new JSONObject(strCodeContentUpdateString);
        } catch (Exception unused) {
            Log.i("", "");
        }
        addJSONObjectToContentUpdate(jSONObject);
    }

    public String codeContentUpdateString(int i, String str, boolean z) {
        PolicyContent policyContent = new PolicyContent(i, getPolicy());
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < str.length(); i2++) {
            sb.append(policyContent.getNextChar(str.charAt(i2), z));
        }
        return sb.toString();
    }

    public String orderContentUpdateString(int i, String str, boolean z) {
        int length = ((i * 2) + 2) % str.length();
        if (!z) {
            length = str.length() - length;
        }
        return str.substring(length) + str.substring(0, length);
    }

    public void addJSONObjectToContentUpdate(JSONObject jSONObject) {
        CustomListContainer customListContainer = new CustomListContainer();
        customListContainer.importCustomDataAsJSONObject(jSONObject);
        this.contentUpdateLists.mergeLists(customListContainer);
        this.contentUpdateLists.version = customListContainer.version;
        FragmentActivity fragmentActivity = this.fragmentActivity;
        if (fragmentActivity != null) {
            ((MainActivity) fragmentActivity).dbTools.updateContentUpdateJSONString(this.contentUpdateLists.getListContainerAsJSONObject().toString());
        }
        combineCustomLists();
    }

    public int getContentVersion() {
        return Math.max(this.hardcodedLists.version, this.contentUpdateLists.version);
    }

    public void showDownloadContentUpdateDialog(final JSONArray jSONArray) {
        new AlertDialog.Builder(new ContextThemeWrapper(this.fragmentActivity, R.style.CharacterDialog)).setTitle("Content Update Available").setMessage("Download content update?").setPositiveButton("Download", new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.domain.CustomManager.8
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                new CustomContentStatus(CustomManager.this).update(jSONArray);
            }
        }).setNegativeButton("Cancel", new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.domain.CustomManager.7
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
            }
        }).create().show();
    }

    public void logSplit(String str, String str2) {
        if (str2.length() > 4000) {
            Log.i(str, str2.substring(0, 4000));
            logSplit(str, str2.substring(4000));
        } else {
            Log.i(str, str2);
        }
    }

    public static class FeatureTracker {
        List<CustomFeature> featureList;
        int position;

        public FeatureTracker() {
            this.featureList = null;
            this.position = 0;
        }

        public FeatureTracker(List<CustomFeature> list) {
            this.featureList = list;
            this.position = 0;
        }
    }

    public static class CharacterCreationManager {
        public int backgroundSelection;
        public int classSelection;
        public int raceSelection;
        public int subraceSelection;
        public Stack<Character> characterList = new Stack<>();
        public List<MenuTracker> raceMenuSelections = new ArrayList();
        public List<MenuTracker> subraceMenuSelections = new ArrayList();
        public List<MenuTracker> backgroundMenuSelections = new ArrayList();
        public List<MenuTracker> classMenuSelections = new ArrayList();
        public List<MenuTracker> archetypeMenuSelections = new ArrayList();
        public List<MenuTracker> featMenuSelections = new ArrayList();
        public List<List<Integer>> racialAbilityBonusSelections = new ArrayList();
        public List<String> classSkillSelections = new ArrayList();
        public List<Integer> gearMenuSelections = new ArrayList();
        public List<String> gearWeaponSelections = new ArrayList();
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

        public boolean progressHasSteps(int i) {
            if (i == 0 || i == 4 || i == 5 || i == 9) {
                return true;
            }
            List<MenuTracker> menuListByProgress = getMenuListByProgress(i);
            return menuListByProgress != null && menuListByProgress.size() > 0;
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

        public class MenuTracker {
            String menuName;
            List<String> replacements;
            List<String> selections;

            public MenuTracker() {
                this.menuName = "";
                this.selections = new ArrayList();
                this.replacements = new ArrayList();
            }

            public MenuTracker(String str, List<String> list, List<String> list2) {
                this.menuName = str;
                this.selections = list;
                this.replacements = list2;
            }

            public MenuTracker(CharacterCreationManager characterCreationManager, String str, List<String> list) {
                this(str, list, new ArrayList());
            }
        }
    }

    private class ProcessJSON extends AsyncTask<String, Void, String> {
        private ProgressDialog dialog;

        private ProcessJSON() {
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            super.onPreExecute();
            this.dialog = ProgressDialog.show(CustomManager.this.fragmentActivity, "", "Loading. Please wait...", true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public String doInBackground(String... strArr) {
            String str = strArr[0];
            HTTPDataHandler hTTPDataHandler = new HTTPDataHandler();
            String strGetHTTPData = hTTPDataHandler.getHttpData(str);
            if (strGetHTTPData != null) {
                Log.i("JSON", strGetHTTPData);
                String strRemoveTrailingCommas = CustomManager.this.removeTrailingCommas(strGetHTTPData);
                if (CustomManager.this.importJSONObjectFromString(strRemoveTrailingCommas) == 0) {
                    this.dialog.dismiss();
                    return strRemoveTrailingCommas;
                }
                String str2 = "";
                if (str.toLowerCase().contains("google.com")) {
                    if (str.toLowerCase().contains("google.com/open?id")) {
                        str2 = str.substring(str.toLowerCase().indexOf("open?id=") + 8);
                    } else {
                        int iIndexOf = str.toLowerCase().indexOf("/file/d/") + 8;
                        int iIndexOf2 = str.toLowerCase().indexOf("/view");
                        if (iIndexOf >= 0 && iIndexOf2 >= 0) {
                            str2 = str.substring(iIndexOf, iIndexOf2);
                        }
                    }
                    str2 = "https://drive.google.com/uc?export=download&id=" + str2;
                } else if (str.toLowerCase().contains("dropbox.com") && str.length() > 5 && str.endsWith("?dl=0")) {
                    str2 = str.substring(0, str.length() - 1) + "1";
                }
                if (str2.length() <= 1) {
                    return strRemoveTrailingCommas;
                }
                String strGetHTTPData2 = hTTPDataHandler.getHttpData(str2);
                if (strGetHTTPData2 != null) {
                    strGetHTTPData2 = CustomManager.this.removeTrailingCommas(strGetHTTPData2);
                }
                if (CustomManager.this.importJSONObjectFromString(strGetHTTPData2) == 0) {
                    this.dialog.dismiss();
                    return strGetHTTPData2;
                }
                return "PARSE_FILE_ERROR";
            }
            return "DOWNLOAD_FILE_ERROR";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(String str) {
            this.dialog.dismiss();
            if (str.equals("PARSE_FILE_ERROR")) {
                AlertDialog.Builder builder = new AlertDialog.Builder(CustomManager.this.fragmentActivity);
                builder.setMessage("Couldn't Parse File");
                builder.setPositiveButton("Okay", null);
                builder.show();
                return;
            }
            if (str.equals("DOWNLOAD_FILE_ERROR")) {
                AlertDialog.Builder builder2 = new AlertDialog.Builder(CustomManager.this.fragmentActivity);
                builder2.setMessage("Couldn't Download File");
                builder2.setPositiveButton("Okay", null);
                builder2.show();
                return;
            }
            CustomManager.this.processDuplicateLists();
        }
    }

    private class PolicyContent {
        private final int base;
        private final String policy;
        private int current = 0;

        public PolicyContent(int i, String str) {
            this.base = i;
            this.policy = str;
        }

        private char charDecode(char c) {
            int i;
            if (c <= 127) {
                return c;
            }
            if (c <= 129) {
                i = c + '=';
            } else {
                if (c > 139) {
                    return (char) 0;
                }
                i = c + 8087;
            }
            return (char) i;
        }

        private char charEncode(char c) {
            int i;
            if (c <= 127) {
                return c;
            }
            if (c >= 189 && c <= 190) {
                i = c - '=';
            } else {
                if (c < 8217 || c > 8226) {
                    return (char) 0;
                }
                i = c - 8087;
            }
            return (char) i;
        }

        private char getCurrentPolicy() {
            int length = (this.base + this.current) % this.policy.length();
            this.current++;
            return this.policy.charAt(length);
        }

        public char getNextChar(char c) {
            return getNextChar(c, false);
        }

        public char getNextChar(char c, boolean z) {
            Bound bound = new Bound(this, getCurrentPolicy());
            Bound bound2 = new Bound(this, c);
            if (z) {
                bound2.addOffset(bound.getOffsetValue());
            } else {
                bound2.subtractOffset(bound.getOffsetValue());
            }
            return bound2.getChar();
        }

        private class Bound {
            int offset;
            int value;

            public Bound(int i) {
                setValue(i);
                this.offset = 0;
            }

            public Bound(PolicyContent policyContent, char c) {
                this(c);
            }

            public void setValue(int i) {
                if (i < 32) {
                    this.value = 0;
                    return;
                }
                if (i < 128) {
                    this.value = i - 31;
                    return;
                }
                if (i >= 189 && i <= 190) {
                    this.value = i - 92;
                } else {
                    if (i < 8217 || i > 8226) {
                        return;
                    }
                    this.value = i - 8118;
                }
            }

            public int getOffsetValue() {
                return ((this.value + this.offset) + 109) % 109;
            }

            public char getChar() {
                int i;
                int offsetValue = getOffsetValue();
                if (offsetValue == 0) {
                    return '\n';
                }
                if (offsetValue <= 96) {
                    i = offsetValue + 31;
                } else if (offsetValue <= 98) {
                    i = offsetValue + 92;
                } else {
                    if (offsetValue > 108) {
                        return '\n';
                    }
                    i = offsetValue + 8118;
                }
                return (char) i;
            }

            public void addOffset(int i) {
                this.offset = i;
            }

            public void subtractOffset(int i) {
                addOffset(i * (-1));
            }
        }
    }
}
