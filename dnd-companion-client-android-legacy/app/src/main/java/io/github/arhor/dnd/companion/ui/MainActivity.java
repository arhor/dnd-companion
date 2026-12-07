package io.github.arhor.dnd.companion.ui;

import static android.content.pm.ActivityInfo.SCREEN_ORIENTATION_PORTRAIT;
import static android.widget.Toast.LENGTH_LONG;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.viewpager.widget.ViewPager;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.lang.reflect.Array;
import java.nio.charset.StandardCharsets;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.TimeZone;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.data.DBTools;
import io.github.arhor.dnd.companion.domain.AttackPane;
import io.github.arhor.dnd.companion.domain.BackupStub;
import io.github.arhor.dnd.companion.domain.Character;
import io.github.arhor.dnd.companion.domain.CharacterFeats;
import io.github.arhor.dnd.companion.domain.CharacterHitDice;
import io.github.arhor.dnd.companion.domain.CharacterNotes;
import io.github.arhor.dnd.companion.domain.CharacterResources;
import io.github.arhor.dnd.companion.domain.CharacterSkills;
import io.github.arhor.dnd.companion.domain.CharacterSpells;
import io.github.arhor.dnd.companion.domain.CharacterStats;
import io.github.arhor.dnd.companion.domain.CustomContentStatus;
import io.github.arhor.dnd.companion.domain.CustomData;
import io.github.arhor.dnd.companion.domain.CustomManager;
import io.github.arhor.dnd.companion.domain.MulticlassData;
import io.github.arhor.dnd.companion.ui.character.create.CreationWizardArchetypeDialog;
import io.github.arhor.dnd.companion.ui.character.create.CreationWizardArmorDialog;
import io.github.arhor.dnd.companion.ui.character.create.CreationWizardClericDomainDialog;
import io.github.arhor.dnd.companion.ui.character.create.CreationWizardDragonbornAncestryDialog;
import io.github.arhor.dnd.companion.ui.character.create.CreationWizardFeatsDialog;
import io.github.arhor.dnd.companion.ui.character.create.CreationWizardFighterManeuversDialog;
import io.github.arhor.dnd.companion.ui.character.create.CreationWizardFighterStyleDialog;
import io.github.arhor.dnd.companion.ui.character.create.CreationWizardLevelingChoicesDialog;
import io.github.arhor.dnd.companion.ui.character.create.CreationWizardMonkDisciplinesDialog;
import io.github.arhor.dnd.companion.ui.character.create.CreationWizardRogueExpertiseDialog;
import io.github.arhor.dnd.companion.ui.character.create.CreationWizardSkillsDialog;
import io.github.arhor.dnd.companion.ui.character.create.CreationWizardSorcererMetamagicDialog;
import io.github.arhor.dnd.companion.ui.character.create.CreationWizardSorcererOriginDialog;
import io.github.arhor.dnd.companion.ui.character.create.CreationWizardStatsDialog;
import io.github.arhor.dnd.companion.ui.character.create.CreationWizardUseDialog;
import io.github.arhor.dnd.companion.ui.character.create.CreationWizardVariantRaceDialog;
import io.github.arhor.dnd.companion.ui.character.create.CreationWizardWarlockInvocationsDialog;
import io.github.arhor.dnd.companion.ui.character.create.CreationWizardWarlockPatronDialog;
import io.github.arhor.dnd.companion.ui.character.create.CreationWizardWarlockReplaceInvocationDialog;
import io.github.arhor.dnd.companion.ui.character.update.CastSpellDialog;
import io.github.arhor.dnd.companion.ui.character.update.IncreaseAbilityScoresDialog;
import io.github.arhor.dnd.companion.ui.character.update.ModifyHealthDialog;
import io.github.arhor.dnd.companion.ui.character.update.ModifyHitDiceDialog;
import io.github.arhor.dnd.companion.ui.character.update.ModifyResourceDialog;
import io.github.arhor.dnd.companion.ui.character.update.RemoveWeaponDialog;
import io.github.arhor.dnd.companion.ui.character.update.RestDialog;
import io.github.arhor.dnd.companion.ui.character.update.SetACDialog;
import io.github.arhor.dnd.companion.ui.character.update.SetDeathSaveDialog;
import io.github.arhor.dnd.companion.ui.character.update.SetHealthDialog;
import io.github.arhor.dnd.companion.ui.character.update.SetHitDiceDialog;
import io.github.arhor.dnd.companion.ui.character.update.SetInitDialog;
import io.github.arhor.dnd.companion.ui.character.update.SetLevelDialog;
import io.github.arhor.dnd.companion.ui.character.update.SetNameDialog;
import io.github.arhor.dnd.companion.ui.character.update.SetOffenseAbilityDialog;
import io.github.arhor.dnd.companion.ui.character.update.SetProficiencyDialog;
import io.github.arhor.dnd.companion.ui.character.update.SetSkillsDialog;
import io.github.arhor.dnd.companion.ui.character.update.SetSpeedDialog;
import io.github.arhor.dnd.companion.ui.character.update.SetSpellNameDialog;
import io.github.arhor.dnd.companion.ui.character.update.SetSpellSettingsDialog;
import io.github.arhor.dnd.companion.ui.character.update.SetStatsDialog;
import io.github.arhor.dnd.companion.ui.character.update.SetWeaponAttackDialog;
import io.github.arhor.dnd.companion.ui.character.update.SetWeaponDamageDialog;
import io.github.arhor.dnd.companion.ui.character.update.SetWeaponNameDialog;
import io.github.arhor.dnd.companion.ui.character.update.StabilizeDialog;
import io.github.arhor.dnd.companion.ui.custom.CustomWeaponSelectDialog;
import io.github.arhor.dnd.companion.util.XMLTool;

@SuppressLint("SetTextI18n")
public class MainActivity extends AppCompatActivity {
    private final ViewPager.OnPageChangeListener mainPageChangeListener = new ViewPager.OnPageChangeListener() {
        @Override
        public void onPageScrolled(int i, float f, int i2) {
        }

        @Override
        public void onPageSelected(int i) {
        }

        @Override
        public void onPageScrollStateChanged(int i) {
            if (i == 0) {
                if (MainActivity.this.mPager.getCurrentItem() == 0) {
                    MainActivity.this.mPager.setCurrentItem(MainActivity.this.fragmentLayout.size(), false);
                } else if (MainActivity.this.mPager.getCurrentItem() == MainActivity.this.fragmentLayout.size() + 1) {
                    MainActivity.this.mPager.setCurrentItem(1, false);
                }
                ((InputMethodManager) MainActivity.this.getSystemService(INPUT_METHOD_SERVICE)).hideSoftInputFromWindow(MainActivity.this.mPager.getWindowToken(), 0);
            }
        }
    };
    public DBTools dbTools = new DBTools(this);
    public Character allData = new Character();
    public CustomManager customManager = new CustomManager(this, this.allData);
    public String characterImportXMLString = "";
    public boolean characterWaitingForImport = false;
    public DefenseFragment defense_fragment = new DefenseFragment();
    public SkillsFragment skills_fragment = new SkillsFragment();
    public OffenseFragment offense_fragment = new OffenseFragment();
    public SpellsFragment spells_fragment = new SpellsFragment();
    public NotesFragment notes_fragment = new NotesFragment();
    public Fragment[] wrap_fragments = new Fragment[2];
    public ArrayList<FragmentTracker> fragmentLayout = new ArrayList<>(5);
    public float scaling = 1.0f;
    public int pageWidth = 0;
    public int pageHeight = 0;
    public int MAX_SPELL_TYPES = 25;
    public int[][] spellsPerLevel = (int[][]) Array.newInstance(Integer.TYPE, 10, 20);
    public boolean hideActionBar = false;
    public boolean waitForInput = false;
    public long MAX_BACKUP_ENTRIES = 20;
    public ActivityResultLauncher<Intent> exportDBLauncher = registerForActivityResult(
        new ActivityResultContracts.StartActivityForResult(),
        activityResult -> {
            if (activityResult.getResultCode() != -1 || activityResult.getData() == null || activityResult.getData().getData() == null)
                return;
            Uri uri = activityResult.getData().getData();
            try (InputStream in = new FileInputStream(getDatabasePath("charactersheetdata.db"));
                 OutputStream out = getContentResolver().openOutputStream(uri)) {
                if (out == null) throw new IOException("Unable to open export destination");
                byte[] buffer = new byte[8192];
                int count;
                while ((count = in.read(buffer)) > 0) out.write(buffer, 0, count);
            } catch (Exception error) {
                Toast.makeText(this, error.toString(), Toast.LENGTH_SHORT).show();
            }
        }
    );
    public ActivityResultLauncher<Intent> openCustomDataFileActivityResultLauncher = registerForActivityResult(
        new ActivityResultContracts.StartActivityForResult(),
        result -> {
            if (result.getResultCode() != -1 || result.getData() == null || result.getData().getData() == null)
                return;
            StringBuilder contents = new StringBuilder();
            try (InputStream in = MainActivity.this.getContentResolver().openInputStream(result.getData().getData());
                 BufferedReader reader = new BufferedReader(new InputStreamReader(Objects.requireNonNull(in)))) {
                String line;
                while ((line = reader.readLine()) != null) contents.append(line);
            } catch (Exception ignored) {
                return;
            }
            MainActivity.this.customManager.importJSONObjectFromString(contents.toString());
            MainActivity.this.customManager.processDuplicateLists();
        }
    );
    public ActivityResultLauncher<Intent> openCharacterFileActivityResultLauncher = registerForActivityResult(
        new ActivityResultContracts.StartActivityForResult(),
        result -> {
            if (result.getResultCode() != -1 || result.getData() == null || result.getData().getData() == null)
                return;
            StringBuilder contents = new StringBuilder();
            try (InputStream in = MainActivity.this.getContentResolver().openInputStream(result.getData().getData());
                 BufferedReader reader = new BufferedReader(new InputStreamReader(Objects.requireNonNull(in)))) {
                String line;
                while ((line = reader.readLine()) != null) contents.append(line);
            } catch (Exception ignored) {
                return;
            }
            MainActivity.this.importCharacterToDBFromXML(contents.toString());
        }
    );
    public ActivityResultLauncher<Intent> createFileActivityResultLauncher = registerForActivityResult(
        new ActivityResultContracts.StartActivityForResult(),
        activityResult -> {
            if (activityResult.getResultCode() == -1) {

                Optional.ofNullable(activityResult.getData())
                    .map(Intent::getData)
                    .map(it -> {
                        try {
                            return getContentResolver().openFileDescriptor(it, "w");
                        } catch (IOException e) {
                            Log.w("", e);
                            return null;
                        }
                    })
                    .ifPresent(it -> {
                        try {
                            FileDescriptor descriptor = it.getFileDescriptor();
                            FileOutputStream out = new FileOutputStream(descriptor);
                            out.write(getCurrentCharacterAsXML().getBytes());
                            out.close();
                            it.close();
                        } catch (IOException e) {
                            Log.w("", e);
                        }
                    });
            }
        }
    );
    public ActivityResultLauncher<Intent> importDBLauncher = registerForActivityResult(
        new ActivityResultContracts.StartActivityForResult(),
        this::m222x9c22a835
    );
    public ViewPager mPager;
    public FragmentStatePagerAdapter mPagerAdapter;

    @Override
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.MODEL.contains("G710")) {
            setTheme(R.style.ThinQTheme);
        }
        getSupportActionBar().setTitle("");
        setContentView(R.layout.activity_main);
        SharedPreferences sharedPreferences = getSharedPreferences("FifthEditionCharacterSheetPreferences", 0);
        this.MAX_BACKUP_ENTRIES = sharedPreferences.getInt("maxBackupEntries", 20);
        int i = sharedPreferences.getInt("launchCount", -1);
        if (sharedPreferences.getInt("versionCode", 0) < getVersion()) {
            Log.i("", "167");
        }
        initializeManagerData();
        int[] listInfo = this.dbTools.getListInfo();
        new CustomContentStatus(this.customManager).check();
        int i5 = listInfo[0];
        if (i5 >= 0) {
            this.allData.characterNumber = i5;
            this.allData.totalCharacters = listInfo[1];
            updateCharacterData(this.allData.characterNumber + 1);
            getSupportActionBar().setTitle(this.allData.noteList.getNote(15));
            i++;
        } else {
            this.allData.characterNumber = 0;
            this.allData.totalCharacters = 1;
            this.dbTools.setListInfo(this.allData.characterNumber, this.allData.totalCharacters);
            this.dbTools.setBackground(0);
            initializeCharacter();
            setUpNewDB();
            characterWizardAsk();
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putInt("launchCount", i);
        editorEdit.putInt("versionCode", getVersion());
        editorEdit.apply();
        this.waitForInput = false;
        setPages();
        setSpellsPerLevel();
        this.mPager = findViewById(R.id.fragment_container);
        ScreenSlidePagerAdapter screenSlidePagerAdapter = new ScreenSlidePagerAdapter(getSupportFragmentManager());
        this.mPagerAdapter = screenSlidePagerAdapter;
        this.mPager.setAdapter(screenSlidePagerAdapter);
        this.mPager.setOffscreenPageLimit(6);
        this.mPager.setCurrentItem(1);
        this.mPager.setOnPageChangeListener(this.mainPageChangeListener);
        this.mPager.getViewTreeObserver().addOnGlobalLayoutListener(MainActivity.this::m220x44f46fe5);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content), MainActivity.this::m226xfa59f7a5);
        m220x44f46fe5();
        if (getResources().getBoolean(R.bool.portrait_only)) {
            setRequestedOrientation(SCREEN_ORIENTATION_PORTRAIT);
        }
    }

    WindowInsetsCompat m226xfa59f7a5(View view, WindowInsetsCompat windowInsetsCompat) {
        float f = getResources().getDisplayMetrics().density;
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        Insets insets2 = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.displayCutout());
        m220x44f46fe5();
        return windowInsetsCompat;
    }

    @Override
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m220x44f46fe5();
    }

    public void m220x44f46fe5() {
        ViewPager viewPager = this.mPager;
        if (viewPager == null) {
            return;
        }
        viewPager.post(this::m227x10c87990);
    }

    void m227x10c87990() {
        int height = this.mPager.getHeight();
        if (height <= 0) {
            return;
        }
        this.scaling = (height / getResources().getDisplayMetrics().density) / 420.0f;
        this.pageHeight = height;
        this.pageWidth = this.mPager.getWidth();
    }

    private void initializeCharacter() {
        this.allData.proficiencyBonus = 2;
        this.allData.miscSpellAttackBonus = 0;
        this.allData.miscSpellDCBonus = 0;
        this.allData.castingStatCode = 3;
        this.allData.offenseAbilityDisplay = 0;
        this.allData.weaponList = new AttackPane();
        this.allData.initMiscMod = 0;
        this.allData.improvedInitiative = 0;
        this.allData.currentHealth = 10;
        this.allData.maxHealth = 10;
        this.allData.currentTempHP = 0;
        this.allData.armorBonus = 10;
        this.allData.shieldBonus = 0;
        this.allData.miscArmorBonus = 0;
        this.allData.maxDex = 10;
        this.allData.baseSpeed = 30;
        this.allData.speedMiscMod = 0;
        this.allData.movementMode = "Speed";
        this.allData.showDeathSaves = true;
        this.allData.deathSaveSuccesses = 0;
        this.allData.deathSaveFailures = 0;
        this.allData.raceCode = -1;
        this.allData.subraceCode = -1;
        this.allData.backgroundCode = -1;
        int i = 0;
        while (i < 5) {
            int i2 = i + 1;
            this.allData.pagePosition[i] = i2;
            i = i2;
        }
        this.allData.unarmoredDefense = 0;
        this.allData.classTracker = new MulticlassData();
        this.allData.abilityScores = new CharacterStats(11, 12, 13, 14, 15, 16);
        this.allData.skillInfo = new CharacterSkills();
        this.allData.spellList = new CharacterSpells();
        this.allData.featCode = new CharacterFeats();
        this.allData.noteList = new CharacterNotes();
        this.allData.hitDiceList = new CharacterHitDice();
        this.allData.classResource = new CharacterResources();
        this.allData.saveToDB = 4095;
    }

    private void setSpellsPerLevel() {
        for (int i = 0; i < 20; i++) {
            if (i < 3) {
                this.spellsPerLevel[0][i] = 3;
            } else if (i < 9) {
                this.spellsPerLevel[0][i] = 4;
            } else {
                this.spellsPerLevel[0][i] = 5;
            }
            if (i == 0) {
                this.spellsPerLevel[1][i] = 2;
            } else if (i == 1) {
                this.spellsPerLevel[1][i] = 3;
            } else {
                this.spellsPerLevel[1][i] = 4;
            }
            if (i < 2) {
                this.spellsPerLevel[2][i] = 0;
            } else if (i == 2) {
                this.spellsPerLevel[2][i] = 2;
            } else {
                this.spellsPerLevel[2][i] = 3;
            }
            if (i < 4) {
                this.spellsPerLevel[3][i] = 0;
            } else if (i == 4) {
                this.spellsPerLevel[3][i] = 2;
            } else {
                this.spellsPerLevel[3][i] = 3;
            }
            if (i < 6) {
                this.spellsPerLevel[4][i] = 0;
            } else if (i == 6) {
                this.spellsPerLevel[4][i] = 1;
            } else if (i == 7) {
                this.spellsPerLevel[4][i] = 2;
            } else {
                this.spellsPerLevel[4][i] = 3;
            }
            if (i < 8) {
                this.spellsPerLevel[5][i] = 0;
            } else if (i == 8) {
                this.spellsPerLevel[5][i] = 1;
            } else if (i < 17) {
                this.spellsPerLevel[5][i] = 2;
            } else {
                this.spellsPerLevel[5][i] = 3;
            }
            if (i < 10) {
                this.spellsPerLevel[6][i] = 0;
            } else if (i < 18) {
                this.spellsPerLevel[6][i] = 1;
            } else {
                this.spellsPerLevel[6][i] = 2;
            }
            if (i < 12) {
                this.spellsPerLevel[7][i] = 0;
            } else if (i < 19) {
                this.spellsPerLevel[7][i] = 1;
            } else {
                this.spellsPerLevel[7][i] = 2;
            }
            if (i < 14) {
                this.spellsPerLevel[8][i] = 0;
            } else {
                this.spellsPerLevel[8][i] = 1;
            }
            if (i < 16) {
                this.spellsPerLevel[9][i] = 0;
            } else {
                this.spellsPerLevel[9][i] = 1;
            }
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        this.dbTools.updateListInfo(this.allData.characterNumber, this.allData.totalCharacters);
        saveCharacterDataToDB();
    }

    @Override
    protected void onResume() {
        super.onResume();
        this.mPager.setOffscreenPageLimit(6);
    }

    @Override
    protected void onPostResume() {
        super.onPostResume();
        if (!this.characterWaitingForImport || this.characterImportXMLString.isEmpty()) {
            return;
        }
        importCharacterToDBFromXML(this.characterImportXMLString);
        this.characterWaitingForImport = false;
        this.characterImportXMLString = "";
    }

    public void onButtonPress(int i) {
        if (i == 1) {
            new SetStatsDialog().show(getSupportFragmentManager(), "fragment_edit_name");
            return;
        }
        if (i == 2) {
            new SetInitDialog().show(getSupportFragmentManager(), "fragment_edit_name");
            return;
        }
        if (i == 3) {
            new ModifyHealthDialog().show(getSupportFragmentManager(), "fragment_edit_name");
            return;
        }
        if (i == 4) {
            new SetHealthDialog().show(getSupportFragmentManager(), "fragment_edit_name");
            return;
        }
        if (i == 5) {
            new SetSpeedDialog().show(getSupportFragmentManager(), "fragment_edit_name");
            return;
        }
        if (i == 6) {
            new SetHitDiceDialog().show(getSupportFragmentManager(), "fragment_edit_name");
            return;
        }
        if (i == 7) {
            new ModifyHitDiceDialog().show(getSupportFragmentManager(), "fragment_edit_name");
            return;
        }
        if (i == 8) {
            new SetACDialog().show(getSupportFragmentManager(), "fragment_edit_name");
            return;
        }
        if (i == 9) {
            new SetProficiencyDialog().show(getSupportFragmentManager(), "fragment_edit_name");
            return;
        }
        if (i == 10) {
            new SetNameDialog().show(getSupportFragmentManager(), "fragment_edit_name");
            return;
        }
        if (i == 11) {
            new SetLevelDialog().show(getSupportFragmentManager(), "fragment_edit_name");
        } else if (i == 12) {
            new SetDeathSaveDialog().show(getSupportFragmentManager(), "fragment_edit_name");
        } else if (i == 13) {
            new StabilizeDialog().show(getSupportFragmentManager(), "fragment_edit_name");
        }
    }

    public void onSkillsButtonPress(String str, String str2) {
        int iSafeParseInt = safeParseInt(str.substring(6, str.indexOf(95))) - 1;
        if (iSafeParseInt < 0) {
            iSafeParseInt = 0;
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        SetSkillsDialog setSkillsDialog = new SetSkillsDialog();
        setSkillsDialog.skillNumber = iSafeParseInt;
        setSkillsDialog.skillName = str2;
        setSkillsDialog.show(supportFragmentManager, "fragment_edit_name");
    }

    public void onSpellLevelButtonPress(String str) {
        int i = Integer.parseInt(str.substring(11, 12));
        SpellsFragment spellsFragment = this.spells_fragment;
        if (spellsFragment == null || !spellsFragment.isVisible()) {
            return;
        }
        int i2 = this.allData.spellList.spellLevelIsShown(i) ? 8 : 0;
        this.allData.spellList.toggleShowSpellLevel(i);
        this.spells_fragment.toggleLevelButtons(i, i2);
        updateWrapSpellButtons(i, i2);
    }

    public void onSpellLevelPerDayButtonPress(int i, int i2) {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        CastSpellDialog castSpellDialog = new CastSpellDialog();
        castSpellDialog.spellLevel = i;
        castSpellDialog.max_spell_slots = i2;
        castSpellDialog.show(supportFragmentManager, "fragment_edit_name");
    }

    public void onSpellSettingsButtonPress() {
        new SetSpellSettingsDialog().show(getSupportFragmentManager(), "fragment_edit_name");
    }

    public void onSpellNameButtonPress(String str) {
        int iIndexOf = str.indexOf(98) - 1;
        int i = Integer.parseInt(str.substring(11, 12));
        int i2 = Integer.parseInt(str.substring(17, iIndexOf)) - 1;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        SetSpellNameDialog setSpellNameDialog = new SetSpellNameDialog();
        setSpellNameDialog.setStartingVariables(i, i2, this.allData.spellList.getSlotsUsed(i));
        setSpellNameDialog.show(supportFragmentManager, "fragment_edit_name");
    }

    public void onSpellPreparePress(String str) {
        this.allData.spellList.toggleSpellisPrepared(Integer.parseInt(str.substring(11, 12)), Integer.parseInt(str.substring(17, str.indexOf(98) - 1)) - 1);
    }

    public void onOffenseAbilityButtonPress() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        SetOffenseAbilityDialog setOffenseAbilityDialog = new SetOffenseAbilityDialog();
        setOffenseAbilityDialog.allData = this.allData;
        setOffenseAbilityDialog.show(supportFragmentManager, "fragment_edit_name");
    }

    public void onOffenseProficiencyButtonPress() {
        new SetProficiencyDialog().show(getSupportFragmentManager(), "fragment_edit_name");
    }

    public void onOffenseResourceButtonPress() {
        if (this.allData.getResourceWithDisplayCodeIsSpendable(303)) {
            new ModifyResourceDialog().show(getSupportFragmentManager(), "fragment_edit_name");
        }
    }

    public void onRemoveWeaponButtonPress(int i, String str) {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        RemoveWeaponDialog removeWeaponDialog = new RemoveWeaponDialog();
        removeWeaponDialog.weaponNumber = i;
        removeWeaponDialog.weaponName = str;
        removeWeaponDialog.show(supportFragmentManager, "fragment_edit_name");
    }

    public void onOffenseWeaponNameButtonPress(int i) {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        SetWeaponNameDialog setWeaponNameDialog = new SetWeaponNameDialog();
        setWeaponNameDialog.weaponNumber = i;
        setWeaponNameDialog.show(supportFragmentManager, "fragment_edit_name");
    }

    public void onOffenseWeaponAttackButtonPress(int i) {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        SetWeaponAttackDialog setWeaponAttackDialog = new SetWeaponAttackDialog();
        setWeaponAttackDialog.weaponNumber = i;
        setWeaponAttackDialog.show(supportFragmentManager, "fragment_edit_name");
    }

    public void onOffenseWeaponDamageButtonPress(int i) {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        SetWeaponDamageDialog setWeaponDamageDialog = new SetWeaponDamageDialog();
        setWeaponDamageDialog.weaponNumber = i;
        setWeaponDamageDialog.show(supportFragmentManager, "fragment_edit_name");
    }

    public void onOffenseNewWeaponButtonPress() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        CustomWeaponSelectDialog customWeaponSelectDialog = new CustomWeaponSelectDialog();
        customWeaponSelectDialog.customManager = this.customManager;
        customWeaponSelectDialog.creation = false;
        customWeaponSelectDialog.show(supportFragmentManager, "fragment_edit_name");
    }

    public void updateSpellFragmentSpellName(int i, int i2) {
        SpellsFragment spellsFragment = this.spells_fragment;
        if (spellsFragment == null || !spellsFragment.isVisible()) {
            return;
        }
        this.spells_fragment.updateSpellNames(
            i,
            this.allData.spellList.getSlotsUsed(i),
            this.allData.spellList.getLevelSpellNames(i),
            this.allData.spellList.getLevelSpellsPrepared(i)
        );
        updateSpellMirror();
    }

    public void updateSpellFragmentAttackTotal() {
        String string;
        int mod = this.allData.abilityScores.getMod(this.allData.castingStatCode);
        int i = this.allData.proficiencyBonus + mod + this.allData.miscSpellAttackBonus;
        int i2 = this.allData.proficiencyBonus + 8 + mod + this.allData.miscSpellDCBonus;
        String string2 = Integer.toString(i);
        if (i > 0) {
            string2 = "+" + string2;
        }
        if (this.allData.spellList.getCasterLevel() < 0) {
            string = "";
        } else {
            string = Integer.toString(this.allData.spellList.getCasterLevel());
        }
        SpellsFragment spellsFragment = this.spells_fragment;
        if (spellsFragment == null || !spellsFragment.isVisible()) {
            return;
        }
        this.spells_fragment.setSpellAttackButtons(string2, Integer.toString(i2), string, "C Level");
        this.spells_fragment.updateSpellsPerLevel(this.allData, this.spellsPerLevel);
        updateSpellMirror();
    }

    public void updateSpellFragmentSpellsRemaining() {
        SpellsFragment spellsFragment = this.spells_fragment;
        if (spellsFragment == null || !spellsFragment.isVisible()) {
            return;
        }
        this.spells_fragment.updateSpellsPerLevel(this.allData, this.spellsPerLevel);
        updateSpellMirror();
    }

    public void updateSpellsFragment() {
        SpellsFragment spellsFragment = this.spells_fragment;
        if (spellsFragment == null || !spellsFragment.isVisible()) {
            return;
        }
        for (int i = 0; i < 10; i++) {
            this.spells_fragment.updateSpellNames(
                i,
                this.allData.spellList.getSlotsUsed(i),
                this.allData.spellList.getLevelSpellNames(i),
                this.allData.spellList.getLevelSpellsPrepared(i)
            );
        }
        this.spells_fragment.setAllSpellLevelButtons(this.allData.spellList.getAllSpellLevelsShown());
        updateSpellFragmentAttackTotal();
    }

    public void resetRemainingSlots(int i) {
        this.allData.spellList.resetRemainingSlots(i);
    }

    public void updateSpellMirror() {
        Fragment fragment = this.wrap_fragments[0];
        if (fragment != null && fragment.isVisible()) {
            ArrayList<FragmentTracker> arrayList = this.fragmentLayout;
            if (arrayList.get(arrayList.size() - 1).fragment_number == 3) {
                ((SpellsFragment) this.wrap_fragments[0]).updateEntireFragment(this.spells_fragment);
            }
        }
        Fragment fragment2 = this.wrap_fragments[1];
        if (fragment2 != null && fragment2.isVisible() && this.fragmentLayout.get(0).fragment_number == 3) {
            ((SpellsFragment) this.wrap_fragments[1]).updateEntireFragment(this.spells_fragment);
        }
    }

    public void removeWeapon(int i) {
        this.allData.weaponList.removeWeapon(i);
        updateOffenseFragment(true);
    }

    public void updateOffenseFragment(boolean z) {
        int i;
        int i2;
        String displayName;
        int i3;
        AttackPane.Weapon weapon;
        StringBuilder strSubstring;
        OffenseFragment offenseFragment = this.offense_fragment;
        if (offenseFragment == null || !offenseFragment.isVisible()) {
            return;
        }
        int i4 = 0;
        while (true) {
            String strSubstring2 = "";
            if (i4 >= 10 || (weapon = this.allData.weaponList.getWeapon(i4)) == null) {
                break;
            }
            int mod = this.allData.abilityScores.getMod(weapon.abilityCode) + weapon.attackMagicBonus + weapon.attackMiscBonus + this.allData.customData.getTotalGlobalAttackBonusForWeaponTypes(weapon.getHandedType(), weapon.getRangeType());
            if (weapon.proficient) {
                mod += this.allData.proficiencyBonus;
            }
            String string = Integer.toString(mod);
            if (mod > 0) {
                string = "+" + string;
            }
            int totalGlobalDamageBonusForWeaponTypes = weapon.damageMagicBonus + weapon.damageMiscBonus + this.allData.customData.getTotalGlobalDamageBonusForWeaponTypes(weapon.getHandedType(), weapon.getRangeType());
            if (weapon.damageAddAbility) {
                totalGlobalDamageBonusForWeaponTypes += this.allData.abilityScores.getMod(weapon.abilityCode);
            }
            if (weapon.totalDamageDice >= 1 && weapon.getDieNumber(0) != 0) {
                strSubstring = new StringBuilder();
                for (int i5 = 0; i5 < weapon.totalDamageDice; i5++) {
                    if (weapon.getDieSize(i5) != 1) {
                        strSubstring.append(weapon.getDieNumber(i5)).append("d").append(weapon.getDieSize(i5)).append("+");
                    } else {
                        totalGlobalDamageBonusForWeaponTypes += weapon.getDieNumber(i5);
                    }
                }
                if (totalGlobalDamageBonusForWeaponTypes <= 0 && (strSubstring.length() > 0)) {
                    strSubstring = new StringBuilder(strSubstring.substring(0, strSubstring.length() - 1));
                }
                if (totalGlobalDamageBonusForWeaponTypes != 0) {
                    strSubstring.append(totalGlobalDamageBonusForWeaponTypes);
                }
            } else {
                strSubstring = new StringBuilder("0");
            }
            String str = strSubstring.toString();
            String[] stringArray = getResources().getStringArray(R.array.damage_type_array);
            int damageType = weapon.getDamageType();
            if (damageType > 12) {
                damageType = 0;
            }
            if (damageType >= 0) {
                strSubstring2 = stringArray[damageType];
                if (damageType == 0) {
                    strSubstring2 = strSubstring2.substring(0, 8);
                }
            }
            this.offense_fragment.setWeaponButtons(i4, weapon.name, weapon.range, strSubstring2, string, str, weapon.totalDamageDice);
            i4++;
        }
        this.offense_fragment.updateOffenseButtons(
            this.allData.proficiencyBonus,
            this.allData.offenseAbilityDisplay,
            this.allData.abilityScores.getMod(this.allData.offenseAbilityDisplay)
        );
        CustomData.ResourceEntry resourceEntryWithDisplayCode = this.allData.customData.getResourceEntryWithDisplayCode(303);
        if (resourceEntryWithDisplayCode == null) {
            i = 0;
            i2 = 0;
            displayName = "";
            i3 = 0;
        } else {
            if (resourceEntryWithDisplayCode.typeCode == 0) {
                i = resourceEntryWithDisplayCode.current;
            } else {
                i = resourceEntryWithDisplayCode.max;
            }
            i3 = resourceEntryWithDisplayCode.dieSize;
            displayName = resourceEntryWithDisplayCode.getDisplayName();
            i2 = 1000;
        }
        this.offense_fragment.updateThirdOffenseButton(i2, i, i3, displayName);
        this.offense_fragment.updateWeaponLayouts(this.allData.weaponList.weaponCount);
        Fragment fragment = this.wrap_fragments[0];
        if (fragment != null && z && fragment.isVisible()) {
            ArrayList<FragmentTracker> arrayList = this.fragmentLayout;
            if (arrayList.get(arrayList.size() - 1).fragment_number == 2) {
                ((OffenseFragment) this.wrap_fragments[0]).updateEntireFragment(this.offense_fragment);
            }
        }
        Fragment fragment2 = this.wrap_fragments[1];
        if (fragment2 != null && z && fragment2.isVisible() && this.fragmentLayout.get(0).fragment_number == 2) {
            ((OffenseFragment) this.wrap_fragments[1]).updateEntireFragment(this.offense_fragment);
        }
    }

    public void updateNotesEntry(int i, String str) {
        if (i < 0 || i > 15 || this.waitForInput) {
            return;
        }
        this.allData.noteList.setNote(i, str);
        Fragment fragment = this.wrap_fragments[0];
        if (fragment != null && fragment.isVisible()) {
            ArrayList<FragmentTracker> arrayList = this.fragmentLayout;
            if (arrayList.get(arrayList.size() - 1).fragment_number == 4) {
                ((NotesFragment) this.wrap_fragments[0]).notes_editText[i].setText(str);
            }
        }
        Fragment fragment2 = this.wrap_fragments[1];
        if (fragment2 != null && fragment2.isVisible() && this.fragmentLayout.get(0).fragment_number == 4) {
            ((NotesFragment) this.wrap_fragments[1]).notes_editText[i].setText(str);
        }
    }

    public void updateNotesCurrency(int i, int i2) {
        if (i < 0 || i > 5 || this.waitForInput) {
            return;
        }
        this.allData.noteList.setResource(i, i2);
        Fragment fragment = this.wrap_fragments[0];
        if (fragment != null && fragment.isVisible()) {
            ArrayList<FragmentTracker> arrayList = this.fragmentLayout;
            if (arrayList.get(arrayList.size() - 1).fragment_number == 4) {
                if (i < 5) {
                    ((NotesFragment) this.wrap_fragments[0]).currency_editText[i].setText(Integer.toString(i2));
                } else {
                    ((NotesFragment) this.wrap_fragments[0]).experience_editText.setText(Integer.toString(i2));
                }
            }
        }
        Fragment fragment2 = this.wrap_fragments[1];
        if (fragment2 != null && fragment2.isVisible() && this.fragmentLayout.get(0).fragment_number == 4) {
            if (i < 5) {
                ((NotesFragment) this.wrap_fragments[1]).currency_editText[i].setText(Integer.toString(i2));
            } else {
                ((NotesFragment) this.wrap_fragments[1]).experience_editText.setText(Integer.toString(i2));
            }
        }
    }

    public void updateStats() {
        DefenseFragment defenseFragment = this.defense_fragment;
        if (defenseFragment != null && defenseFragment.isVisible()) {
            updateDefenseFragment(true);
        }
        SkillsFragment skillsFragment = this.skills_fragment;
        if (skillsFragment != null && skillsFragment.isVisible()) {
            updateSkillsFragment(true);
        }
        OffenseFragment offenseFragment = this.offense_fragment;
        if (offenseFragment != null && offenseFragment.isVisible()) {
            updateOffenseFragment(true);
        }
        SpellsFragment spellsFragment = this.spells_fragment;
        if (spellsFragment == null || !spellsFragment.isVisible()) {
            return;
        }
        updateSpellFragmentAttackTotal();
    }

    public void updateDefenseFragment(boolean z) {
        int i;
        DefenseFragment defenseFragment = this.defense_fragment;
        if (defenseFragment == null || !defenseFragment.isVisible()) {
            return;
        }
        this.defense_fragment.setHealth(this.allData.currentHealth, this.allData.maxHealth, this.allData.currentTempHP);
        this.defense_fragment.setName(this.allData.noteList.getNote(15));
        getSupportActionBar().setTitle(this.allData.noteList.getNote(15));
        this.defense_fragment.setLevel(this.allData.noteList.getNote(16));
        int mod = this.allData.abilityScores.getMod(1) + this.allData.initMiscMod;
        if (this.allData.skillInfo.getSkill(18)) {
            mod += this.allData.proficiencyBonus;
            if (this.allData.skillInfo.getDouble(18)) {
                i = this.allData.proficiencyBonus;
                mod += i;
            }
        } else if (this.allData.skillInfo.getHalf(18)) {
            if (this.allData.skillInfo.getRoundUp(18)) {
                mod = (int) (((double) mod) + Math.ceil(((double) this.allData.proficiencyBonus) / 2.0d));
            } else {
                i = this.allData.proficiencyBonus / 2;
                mod += i;
            }
        }
        int extraAbilityModifierToInitiative = this.allData.customData.getExtraAbilityModifierToInitiative() - 1;
        if (extraAbilityModifierToInitiative >= 0 && extraAbilityModifierToInitiative < 6) {
            mod += this.allData.abilityScores.getMod(extraAbilityModifierToInitiative);
        }
        this.defense_fragment.setInit(mod);
        this.defense_fragment.setSpeed(this.allData.baseSpeed + this.allData.speedMiscMod, this.allData.movementMode);
        this.defense_fragment.setArmor(calculateTotalArmor());
        this.defense_fragment.setHitDice(this.allData.hitDiceList.count(), this.allData.hitDiceList.getAllRemaining(), this.allData.hitDiceList.getAllSizes());
        this.defense_fragment.setProficiency(this.allData.proficiencyBonus);
        this.defense_fragment.setStatScores(this.allData.abilityScores.getAllScores(), this.allData.abilityScores.getAllMods(), this.allData.abilityScores.getAllSaves(), this.allData.proficiencyBonus, this.allData.abilityScores.getAllBonus(), this.allData.abilityScores.getAbilityToAllSaves());
        this.defense_fragment.toggleDeathSavesButton(this.allData.currentHealth, this.allData.showDeathSaves);
        this.defense_fragment.updateDeathSaves(this.allData.deathSaveSuccesses, this.allData.deathSaveFailures);
        Fragment fragment = this.wrap_fragments[0];
        if (fragment != null && z && fragment.isVisible()) {
            ArrayList<FragmentTracker> arrayList = this.fragmentLayout;
            if (arrayList.get(arrayList.size() - 1).fragment_number == 0) {
                ((DefenseFragment) this.wrap_fragments[0]).updateEntireFragment(this.defense_fragment);
            }
        }
        Fragment fragment2 = this.wrap_fragments[1];
        if ((z && (fragment2 != null)) && fragment2.isVisible() && this.fragmentLayout.get(0).fragment_number == 0) {
            ((DefenseFragment) this.wrap_fragments[1]).updateEntireFragment(this.defense_fragment);
        }
    }

    public void updateSkillsFragment(boolean z) {
        int iFloor;
        SkillsFragment skillsFragment = this.skills_fragment;
        if (skillsFragment == null || !skillsFragment.isVisible()) {
            return;
        }
        for (int i = 0; i < 18; i++) {
            int bonus = this.allData.skillInfo.getBonus(i) + getAbilityModBySkill(i);
            if (this.allData.skillInfo.getSkill(i)) {
                bonus += this.allData.proficiencyBonus;
                if (this.allData.skillInfo.getDouble(i)) {
                    iFloor = this.allData.proficiencyBonus;
                    bonus += iFloor;
                }
            } else if (this.allData.skillInfo.getHalf(i)) {
                iFloor = (int) Math.floor((double) this.allData.proficiencyBonus / 2);
                if (this.allData.skillInfo.getRoundUp(i)) {
                    iFloor = (int) Math.ceil((double) this.allData.proficiencyBonus / 2);
                }
                bonus += iFloor;
            }
            this.skills_fragment.setSkills(i, bonus, this.allData.skillInfo.getSkill(i));
        }
        this.skills_fragment.updateAbilityMods(this.allData.abilityScores.getAllMods());
        Fragment fragment = this.wrap_fragments[0];
        if (fragment != null && z && fragment.isVisible()) {
            ArrayList<FragmentTracker> arrayList = this.fragmentLayout;
            if (arrayList.get(arrayList.size() - 1).fragment_number == 1) {
                ((SkillsFragment) this.wrap_fragments[0]).updateEntireFragment(this.skills_fragment);
            }
        }
        Fragment fragment2 = this.wrap_fragments[1];
        if (fragment2 != null && z && fragment2.isVisible() && this.fragmentLayout.get(0).fragment_number == 1) {
            ((SkillsFragment) this.wrap_fragments[1]).updateEntireFragment(this.skills_fragment);
        }
    }

    public void applyRest(boolean z) {
        int i;
        int i2;
        int i3 = 0;
        while (i3 < this.allData.customData.resourceList.size()) {
            CustomData.ResourceEntry resourceEntry = this.allData.customData.resourceList.get(i3);
            if (resourceEntry.reset == 0) {
                i2 = z ? resourceEntry.restoreLong : resourceEntry.restoreShort;
            } else if (resourceEntry.reset == 1) {
                i2 = resourceEntry.max;
            } else if (resourceEntry.reset == 2) {
                i2 = z ? resourceEntry.max : resourceEntry.restoreShort;
            } else {
                i2 = 0;
            }
            int i4 = i2 + resourceEntry.current;
            if (i4 > resourceEntry.max) {
                i4 = resourceEntry.max;
            }
            resourceEntry.current = i4;
            i3++;
        }
        if (!z) {
            this.allData.spellList.restoreCustomSlotsFromRest();
        }
        if (z) {
            Character characterVar = this.allData;
            characterVar.currentHealth = characterVar.maxHealth;
            int totalLevel = this.allData.customData.getTotalLevel() / 2;
            if (totalLevel < 1) {
                totalLevel = 1;
            }
            this.allData.hitDiceList.restoreHitDice(totalLevel);
            for (i = 1; i < 10; i++) {
                resetRemainingSlots(i);
            }
        }
        updateAllFragments();
    }

    private int getAbilityModBySkill(int i) {
        if (i == 0) {
            return this.allData.abilityScores.getMod(0);
        }
        if (i < 4) {
            return this.allData.abilityScores.getMod(1);
        }
        if (i < 9) {
            return this.allData.abilityScores.getMod(3);
        }
        if (i < 14) {
            return this.allData.abilityScores.getMod(4);
        }
        return this.allData.abilityScores.getMod(5);
    }

    public int calculateTotalArmor() {
        int mod1 = (this.allData.maxDex != 0)
            ? Math.min(this.allData.abilityScores.getMod(1), this.allData.maxDex)
            : 0;

        int mod2 = (this.allData.unarmoredDefense > 0 && this.allData.unarmoredDefense < 7)
            ? this.allData.abilityScores.getMod(this.allData.unarmoredDefense - 1)
            : 0;

        return allData.armorBonus + allData.shieldBonus + mod1 + allData.miscArmorBonus + mod2;
    }

    public void setCurrentCharacter(int i) {
        if (this.allData.characterNumber != i) {
            saveCharacterDataToDB();
            this.allData.characterNumber = i;
            this.waitForInput = true;
            updateCharacterData(this.allData.characterNumber + 1);
            updateAllFragments();
            updatePages();
        }
    }

    public void createNewCharacter(boolean z) {
        saveCharacterDataToDB();
        Character characterVar = this.allData;
        characterVar.characterNumber = characterVar.totalCharacters;
        this.allData.totalCharacters++;
        this.waitForInput = true;
        initializeCharacter();
        updateAllFragments();
        setUpNewDB();
        updatePages();
        if (z) {
            characterWizardAsk();
        }
    }

    public void characterWizardAsk() {
        updateAllFragments();
        new CreationWizardUseDialog().show(getSupportFragmentManager(), "fragment_edit_name");
    }

    public void characterWizardStart() {
        if (!this.customManager.initialized) {
            initializeManagerData();
        }
        this.customManager.startCreationProcess();
    }

    public void characterWizardRacialVariant() {
        new CreationWizardVariantRaceDialog().show(getSupportFragmentManager(), "variant_racial_dialog");
    }

    public void characterWizardSetStats() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        CreationWizardStatsDialog creationWizardStatsDialog = new CreationWizardStatsDialog();
        creationWizardStatsDialog.raceCode = this.allData.raceCode;
        creationWizardStatsDialog.subraceCode = this.allData.subraceCode;
        creationWizardStatsDialog.show(supportFragmentManager, "fragment_edit_name");
    }

    public void characterWizardSetRacialFeatures() {
        if (this.allData.raceCode == 4) {
            new CreationWizardDragonbornAncestryDialog().show(getSupportFragmentManager(), "fragment_edit_name");
        } else {
            characterWizardSetCustomBackground();
        }
    }

    public void characterWizardSetCustomBackground() {
        if (this.allData.backgroundCode == 1001) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            CreationWizardSkillsDialog creationWizardSkillsDialog = new CreationWizardSkillsDialog();
            creationWizardSkillsDialog.bonus = 2;
            creationWizardSkillsDialog.exitCode = 3;
            creationWizardSkillsDialog.show(supportFragmentManager, "fragment_edit_name");
            return;
        }
        characterWizardSetSkills();
    }

    public void characterWizardSetSkills() {
        int size = this.allData.hitDiceList.getSize(0);
        if (this.allData.raceCode == 0 && this.allData.subraceCode == 0) {
            size++;
        }
        int mod = size + this.allData.abilityScores.getMod(2);
        this.allData.maxHealth = mod;
        this.allData.currentHealth = mod;
        this.allData.saveToDB |= 2;
        int i = this.allData.classTracker.getClass(0);
        if (i == 2 && this.allData.abilityScores.getMod(0) > this.allData.abilityScores.getMod(1)) {
            this.allData.weaponList.setWeaponAbility(0, 0);
            this.allData.weaponList.setWeaponAbility(1, 0);
            this.allData.weaponList.setWeaponAbility(3, 0);
            this.allData.offenseAbilityDisplay = 0;
        } else if (i == 3 && this.allData.abilityScores.getMod(1) > this.allData.abilityScores.getMod(0)) {
            this.allData.weaponList.setWeaponAbility(1, 1);
            this.allData.offenseAbilityDisplay = 1;
        } else if (i == 5 && this.allData.abilityScores.getMod(1) > this.allData.abilityScores.getMod(0)) {
            this.allData.weaponList.setWeaponAbility(0, 1);
            this.allData.weaponList.setWeaponAbility(1, 1);
            this.allData.offenseAbilityDisplay = 1;
        } else if (i == 6 && this.allData.abilityScores.getMod(1) > this.allData.abilityScores.getMod(0)) {
            this.allData.weaponList.setWeaponAbility(0, 1);
            this.allData.weaponList.setWeaponAbility(1, 1);
            this.allData.offenseAbilityDisplay = 1;
        } else if (i == 7 && this.allData.abilityScores.getMod(0) > this.allData.abilityScores.getMod(1)) {
            this.allData.weaponList.setWeaponAbility(0, 0);
            this.allData.weaponList.setWeaponAbility(1, 0);
            this.allData.weaponList.setWeaponAbility(2, 0);
            this.allData.offenseAbilityDisplay = 0;
        } else if (i == 9 && this.allData.abilityScores.getMod(1) > this.allData.abilityScores.getMod(0)) {
            this.allData.weaponList.setWeaponAbility(0, 1);
            this.allData.offenseAbilityDisplay = 1;
        } else if (i == 10 && this.allData.abilityScores.getMod(1) > this.allData.abilityScores.getMod(0)) {
            this.allData.weaponList.setWeaponAbility(0, 1);
            this.allData.offenseAbilityDisplay = 1;
        } else if (i == 11 && this.allData.abilityScores.getMod(1) > this.allData.abilityScores.getMod(0)) {
            this.allData.weaponList.setWeaponAbility(1, 1);
            this.allData.offenseAbilityDisplay = 1;
        }
        if (i == 2) {
            this.allData.setOffenseResourceWithRemaining(2, 11, 1);
            this.allData.setResourceExtra(11, 6);
        } else if (i == 4) {
            this.allData.setOffenseResourceWithRemaining(2, 1, 2);
        } else if (i == 5) {
            Character characterVar = this.allData;
            characterVar.setOffenseResourceWithRemaining(2, 2, characterVar.abilityScores.getMod(5));
            this.allData.setResourceExtra(2, 6);
        } else if (i == 8) {
            this.allData.setOffenseResourceWithRemaining(2, 10, 5);
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        CreationWizardSkillsDialog creationWizardSkillsDialog = new CreationWizardSkillsDialog();
        creationWizardSkillsDialog.bonus = 0;
        creationWizardSkillsDialog.exitCode = 0;
        creationWizardSkillsDialog.show(supportFragmentManager, "fragment_edit_name");
    }

    public void characterWizardHalfElfCheck() {
        if (this.allData.raceCode == 3 && this.allData.subraceCode == 1) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            CreationWizardSkillsDialog creationWizardSkillsDialog = new CreationWizardSkillsDialog();
            creationWizardSkillsDialog.bonus = 1;
            creationWizardSkillsDialog.exitCode = 1;
            creationWizardSkillsDialog.show(supportFragmentManager, "fragment_edit_name");
            return;
        }
        if (this.allData.raceCode == 6) {
            FragmentManager supportFragmentManager2 = getSupportFragmentManager();
            CreationWizardSkillsDialog creationWizardSkillsDialog2 = new CreationWizardSkillsDialog();
            creationWizardSkillsDialog2.bonus = 2;
            creationWizardSkillsDialog2.exitCode = 1;
            creationWizardSkillsDialog2.show(supportFragmentManager2, "fragment_edit_name");
            return;
        }
        characterWizardStartingFeatureSelections(this.allData.classTracker.getClass(0));
    }

    public void characterWizardStartingFeatureSelections(int i) {
        boolean z = i == this.allData.classTracker.getClass(0);
        if (i == 0) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            CreationWizardClericDomainDialog creationWizardClericDomainDialog = new CreationWizardClericDomainDialog();
            creationWizardClericDomainDialog.continue_wizard = z;
            creationWizardClericDomainDialog.show(supportFragmentManager, "fragment_edit_name");
            return;
        }
        if (i == 1) {
            FragmentManager supportFragmentManager2 = getSupportFragmentManager();
            CreationWizardFighterStyleDialog creationWizardFighterStyleDialog = new CreationWizardFighterStyleDialog();
            creationWizardFighterStyleDialog.class_code = 1;
            creationWizardFighterStyleDialog.continue_wizard = z;
            creationWizardFighterStyleDialog.show(supportFragmentManager2, "fragment_edit_name");
            return;
        }
        if (i == 2) {
            FragmentManager supportFragmentManager3 = getSupportFragmentManager();
            CreationWizardRogueExpertiseDialog creationWizardRogueExpertiseDialog = new CreationWizardRogueExpertiseDialog();
            creationWizardRogueExpertiseDialog.classNum = 2;
            creationWizardRogueExpertiseDialog.continue_wizard = z;
            creationWizardRogueExpertiseDialog.show(supportFragmentManager3, "fragment_edit_name");
            return;
        }
        if (i == 10) {
            FragmentManager supportFragmentManager4 = getSupportFragmentManager();
            CreationWizardSorcererOriginDialog creationWizardSorcererOriginDialog = new CreationWizardSorcererOriginDialog();
            creationWizardSorcererOriginDialog.continue_wizard = z;
            creationWizardSorcererOriginDialog.show(supportFragmentManager4, "fragment_edit_name");
            return;
        }
        if (i != 11) {
            if (z) {
                characterWizardVariantHumanCheck();
            }
        } else {
            FragmentManager supportFragmentManager5 = getSupportFragmentManager();
            CreationWizardWarlockPatronDialog creationWizardWarlockPatronDialog = new CreationWizardWarlockPatronDialog();
            creationWizardWarlockPatronDialog.continue_wizard = z;
            creationWizardWarlockPatronDialog.show(supportFragmentManager5, "fragment_edit_name");
        }
    }

    public void characterWizardVariantHumanCheck() {
        if (this.allData.raceCode == 3 && this.allData.subraceCode == 1) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            CreationWizardFeatsDialog creationWizardFeatsDialog = new CreationWizardFeatsDialog();
            creationWizardFeatsDialog.endCode = 1;
            creationWizardFeatsDialog.show(supportFragmentManager, "fragment_edit_name");
            return;
        }
        characterWizardSetArmor();
    }

    public void characterWizardSetArmor() {
        int i = this.allData.classTracker.getClass(0);
        if (i == 0 || i == 1 || i == 9) {
            new CreationWizardArmorDialog().show(getSupportFragmentManager(), "fragment_edit_name");
        } else {
            characterWizardSetName();
        }
    }

    public void characterWizardSetName() {
        updateAllFragments();
        this.allData.noteList.setNote(15, "");
        onButtonPress(10);
    }

    public void characterLevelUp(int i, int i2) {
        if (this.allData.classTracker.totalLevel <= 0 || this.allData.classTracker.totalLevel > 19 || i2 <= 0 || i2 > 20) {
            return;
        }
        createCharacterBackup();
        if (i2 > 1) {
            this.allData.classTracker.levelUpClass(i);
        } else {
            this.allData.classTracker.newClass(i);
        }
        this.allData.hitDiceList.addNumberByValue(getResources().getIntArray(R.array.class_hit_die)[i]);
        Character characterVar = this.allData;
        characterVar.proficiencyBonus = ((characterVar.classTracker.totalLevel - 1) / 4) + 2;
        this.allData.saveToDB |= 320;
        levelishness(i, this.allData.classTracker.getArchetype(i), i2);
    }

    public void levelishness(int i, int i2, int i3) {
        boolean z;
        int i4;
        String str;
        int i5;
        int i6;
        int feature;
        int feature2;
        int i7;
        int i8;
        int feature3;
        int i9;
        int i10;
        String str2;
        String note;
        int iIndexOf;
        int iIndexOf2;
        String str3;
        String note2;
        int iIndexOf3;
        int iIndexOf4;
        int i11;
        int i12;
        String str4;
        String note3;
        int iIndexOf5;
        int iIndexOf6;
        String str5;
        String note4;
        int iIndexOf7;
        int iIndexOf8;
        int i13;
        String[] stringArray = new String[20];
        String[] stringArray2 = new String[20];
        Resources resources = getResources();
        try {
            if (i == 0) {
                stringArray = resources.getStringArray(R.array.cleric_features_array);
                if (i2 == 0) {
                    stringArray2 = resources.getStringArray(R.array.cleric_knowledge_features);
                } else if (i2 == 1) {
                    stringArray2 = resources.getStringArray(R.array.cleric_life_features);
                } else if (i2 == 2) {
                    stringArray2 = resources.getStringArray(R.array.cleric_light_features);
                } else if (i2 == 3) {
                    stringArray2 = resources.getStringArray(R.array.cleric_nature_features);
                } else if (i2 == 4) {
                    stringArray2 = resources.getStringArray(R.array.cleric_tempest_features);
                } else if (i2 == 5) {
                    stringArray2 = resources.getStringArray(R.array.cleric_trickery_features);
                } else if (i2 == 6) {
                    stringArray2 = resources.getStringArray(R.array.cleric_war_features);
                } else if (i2 == 7) {
                    stringArray2 = resources.getStringArray(R.array.cleric_death_features);
                } else if (i2 == 8) {
                    stringArray2 = resources.getStringArray(R.array.cleric_arcana_features);
                }
            } else if (i == 1) {
                stringArray = resources.getStringArray(R.array.fighter_features_array);
                if (i2 == 0) {
                    stringArray2 = resources.getStringArray(R.array.fighter_champion_features);
                } else if (i2 == 1) {
                    stringArray2 = resources.getStringArray(R.array.fighter_master_features);
                } else if (i2 == 2) {
                    stringArray2 = resources.getStringArray(R.array.fighter_eldritch_features);
                } else if (i2 == 3) {
                    stringArray2 = resources.getStringArray(R.array.fighter_knight_features);
                }
            } else if (i == 2) {
                stringArray = resources.getStringArray(R.array.rogue_features_array);
                if (i2 == 0) {
                    stringArray2 = resources.getStringArray(R.array.rogue_thief_features);
                } else if (i2 == 1) {
                    stringArray2 = resources.getStringArray(R.array.rogue_assassin_features);
                } else if (i2 == 2) {
                    stringArray2 = resources.getStringArray(R.array.rogue_trickster_features);
                } else if (i2 == 3) {
                    stringArray2 = resources.getStringArray(R.array.rogue_mastermind_features);
                } else if (i2 == 4) {
                    stringArray2 = resources.getStringArray(R.array.rogue_swashbuckler_features);
                }
            } else if (i == 3) {
                stringArray = resources.getStringArray(R.array.wizard_features_array);
                if (i2 == 0) {
                    stringArray2 = resources.getStringArray(R.array.wizard_abjuration_features);
                } else if (i2 == 1) {
                    stringArray2 = resources.getStringArray(R.array.wizard_conjuration_features);
                } else if (i2 == 2) {
                    stringArray2 = resources.getStringArray(R.array.wizard_divination_features);
                } else if (i2 == 3) {
                    stringArray2 = resources.getStringArray(R.array.wizard_enchantment_features);
                } else if (i2 == 4) {
                    stringArray2 = resources.getStringArray(R.array.wizard_evocation_features);
                } else if (i2 == 5) {
                    stringArray2 = resources.getStringArray(R.array.wizard_illusion_features);
                } else if (i2 == 6) {
                    stringArray2 = resources.getStringArray(R.array.wizard_necromancy_features);
                } else if (i2 == 7) {
                    stringArray2 = resources.getStringArray(R.array.wizard_transmutation_features);
                } else if (i2 == 8) {
                    stringArray2 = resources.getStringArray(R.array.wizard_blade_features);
                }
            } else if (i == 4) {
                stringArray = resources.getStringArray(R.array.barbarian_features_array);
                if (i2 == 0) {
                    stringArray2 = resources.getStringArray(R.array.barbarian_berserker_features);
                } else if (i2 == 1) {
                    stringArray2 = resources.getStringArray(R.array.barbarian_totem_features);
                } else if (i2 == 2) {
                    stringArray2 = resources.getStringArray(R.array.barbarian_battlerager_features);
                }
            } else if (i == 5) {
                stringArray = resources.getStringArray(R.array.bard_features_array);
                if (i2 == 0) {
                    stringArray2 = resources.getStringArray(R.array.bard_lore_features);
                } else if (i2 == 1) {
                    stringArray2 = resources.getStringArray(R.array.bard_valor_features);
                }
            } else if (i == 6) {
                stringArray = resources.getStringArray(R.array.druid_features_array);
                if (i2 == 0) {
                    stringArray2 = resources.getStringArray(R.array.druid_land_features);
                } else if (i2 == 1) {
                    stringArray2 = resources.getStringArray(R.array.druid_moon_features);
                }
            } else if (i == 7) {
                stringArray = resources.getStringArray(R.array.monk_features_array);
                if (i2 == 0) {
                    stringArray2 = resources.getStringArray(R.array.monk_hand_features);
                } else if (i2 == 1) {
                    stringArray2 = resources.getStringArray(R.array.monk_shadow_features);
                } else if (i2 == 2) {
                    stringArray2 = resources.getStringArray(R.array.monk_elements_features);
                } else if (i2 == 3) {
                    stringArray2 = resources.getStringArray(R.array.monk_death_features);
                } else if (i2 == 4) {
                    stringArray2 = resources.getStringArray(R.array.monk_light_features);
                }
            } else if (i == 8) {
                stringArray = resources.getStringArray(R.array.paladin_features_array);
                if (i2 == 0) {
                    stringArray2 = resources.getStringArray(R.array.paladin_devotion_features);
                } else if (i2 == 1) {
                    stringArray2 = resources.getStringArray(R.array.paladin_ancients_features);
                } else if (i2 == 2) {
                    stringArray2 = resources.getStringArray(R.array.paladin_vengeance_features);
                } else if (i2 == 3) {
                    stringArray2 = resources.getStringArray(R.array.paladin_oathbreaker_features);
                } else if (i2 == 4) {
                    stringArray2 = resources.getStringArray(R.array.paladin_crown_features);
                }
            } else if (i == 9) {
                stringArray = resources.getStringArray(R.array.ranger_features_array);
                if (i2 == 0) {
                    stringArray2 = resources.getStringArray(R.array.ranger_hunter_features);
                } else if (i2 == 1) {
                    stringArray2 = resources.getStringArray(R.array.ranger_beastmaster_features);
                }
            } else if (i == 10) {
                stringArray = resources.getStringArray(R.array.sorcerer_features_array);
                if (i2 == 0) {
                    stringArray2 = resources.getStringArray(R.array.sorcerer_draconic_features);
                } else if (i2 == 1) {
                    stringArray2 = resources.getStringArray(R.array.sorcerer_wild_features);
                } else if (i2 == 2) {
                    stringArray2 = resources.getStringArray(R.array.sorcerer_storm_features);
                }
            } else {
                if (i == 11) {
                    stringArray = resources.getStringArray(R.array.warlock_features_array);
                    if (i2 == 0) {
                        stringArray2 = resources.getStringArray(R.array.warlock_archfey_features);
                    } else if (i2 == 1) {
                        stringArray2 = resources.getStringArray(R.array.warlock_fiend_features);
                    } else if (i2 == 2) {
                        stringArray2 = resources.getStringArray(R.array.warlock_oldone_features);
                    } else if (i2 == 3) {
                        stringArray2 = resources.getStringArray(R.array.warlock_undead_features);
                    }
                }
                if (i2 < 0) {
                    stringArray2 = null;
                }
                z = true;
                if (z) {
                    String levelString = this.allData.classTracker.getLevelString(resources.getStringArray(R.array.class_names_array));
                    if (i != 3 || i == 10) {
                        i4 = 4;
                    } else if (i == 1 || i == 8 || i == 9) {
                        i4 = 6;
                    } else {
                        i4 = i == 4 ? 7 : 5;
                    }
                    if (i == 10 && i2 == 0) {
                        i4++;
                    }
                    if (this.allData.raceCode == 0 && this.allData.subraceCode == 0) {
                        i4++;
                    }
                    if (this.allData.featCode.contains(39)) {
                        i4 += 2;
                    }
                    if (stringArray != null || stringArray.length < i3) {
                        str = "";
                    } else {
                        int i14 = i3 - 1;
                        if (!stringArray[i14].isEmpty()) {
                            str = stringArray[i14];
                        } else {
                            str = "";
                        }
                    }
                    if (stringArray2 != null && stringArray2.length >= i3) {
                        i13 = i3 - 1;
                        if (!stringArray2[i13].isEmpty()) {
                            str = str + stringArray2[i13];
                        }
                    }
                    setCasterLevel();
                    if (i3 == 1) {
                        if (i == 0 || i == 1) {
                            characterMulticlassProficiencies(i);
                            characterWizardStartingFeatureSelections(i);
                        }
                        if (i == 2) {
                            characterMulticlassProficiencies(i);
                            FragmentManager supportFragmentManager = getSupportFragmentManager();
                            CreationWizardSkillsDialog creationWizardSkillsDialog = new CreationWizardSkillsDialog();
                            creationWizardSkillsDialog.bonus = 1;
                            creationWizardSkillsDialog.exitCode = 5;
                            creationWizardSkillsDialog.show(supportFragmentManager, "fragment_edit_name");
                        } else if (i == 4) {
                            characterMulticlassProficiencies(i);
                            if (this.allData.classTracker.getClassLevel(7) > 0) {
                                str = str + resources.getString(R.string.feature_unarmored_defense_barbarian);
                            }
                        } else if (i == 5) {
                            Character characterVar = this.allData;
                            characterVar.setOffenseResourceWithRemaining(2, 2, characterVar.abilityScores.getMod(5));
                            this.allData.setResourceExtra(2, 6);
                            characterMulticlassProficiencies(i);
                            FragmentManager supportFragmentManager2 = getSupportFragmentManager();
                            CreationWizardSkillsDialog creationWizardSkillsDialog2 = new CreationWizardSkillsDialog();
                            creationWizardSkillsDialog2.bonus = 1;
                            creationWizardSkillsDialog2.exitCode = 4;
                            creationWizardSkillsDialog2.show(supportFragmentManager2, "fragment_edit_name");
                        } else if (i == 6) {
                            characterMulticlassProficiencies(i);
                        } else if (i == 7) {
                            characterMulticlassProficiencies(i);
                            if (this.allData.classTracker.getClassLevel(4) > 0) {
                                str = str + resources.getString(R.string.feature_unarmored_defense_monk);
                            }
                        } else if (i == 8) {
                            this.allData.setOffenseResourceWithRemaining(2, 9, 5);
                            characterMulticlassProficiencies(i);
                        } else if (i == 9) {
                            characterMulticlassProficiencies(i);
                            FragmentManager supportFragmentManager3 = getSupportFragmentManager();
                            CreationWizardSkillsDialog creationWizardSkillsDialog3 = new CreationWizardSkillsDialog();
                            creationWizardSkillsDialog3.bonus = 1;
                            creationWizardSkillsDialog3.exitCode = 6;
                            creationWizardSkillsDialog3.show(supportFragmentManager3, "fragment_edit_name");
                        } else if (i == 10) {
                            characterWizardStartingFeatureSelections(i);
                        } else if (i == 11) {
                            characterMulticlassProficiencies(i);
                            characterWizardStartingFeatureSelections(i);
                        }
                    } else if (i3 == 2) {
                        if (i == 0) {
                            this.allData.setOffenseResourceWithRemaining(2, 3, 1);
                        } else if (i == 1) {
                            this.allData.setOffenseResourceWithRemaining(2, 5, 1);
                        } else if (i != 3 || i == 6) {
                            if (i == 6) {
                                this.allData.setOffenseResourceWithRemaining(2, 4, 2);
                            }
                            FragmentManager supportFragmentManager4 = getSupportFragmentManager();
                            CreationWizardArchetypeDialog creationWizardArchetypeDialog = new CreationWizardArchetypeDialog();
                            creationWizardArchetypeDialog.class_code = i;
                            creationWizardArchetypeDialog.show(supportFragmentManager4, "fragment_edit_name");
                        } else if (i == 5) {
                            for (int i15 = 0; i15 < 18; i15++) {
                                this.allData.skillInfo.setHalf(i15, true);
                            }
                        } else if (i == 7) {
                            this.allData.speedMiscMod += 10;
                            this.allData.saveToDB |= 32;
                        } else if (i == 8 || i == 9) {
                            FragmentManager supportFragmentManager5 = getSupportFragmentManager();
                            CreationWizardFighterStyleDialog creationWizardFighterStyleDialog = new CreationWizardFighterStyleDialog();
                            creationWizardFighterStyleDialog.class_code = i;
                            creationWizardFighterStyleDialog.continue_wizard = false;
                            creationWizardFighterStyleDialog.show(supportFragmentManager5, "fragment_edit_name");
                        } else if (i == 11) {
                            characterWarlockInvocation(i3);
                        }
                    } else if (i3 == 3) {
                        if (i == 0 || i2 < 0 || i2 > 7) {
                            if (i >= 1 || i > 9 || i == 3) {
                                i9 = 6;
                            } else {
                                i9 = 6;
                                if (i != 6) {
                                    FragmentManager supportFragmentManager6 = getSupportFragmentManager();
                                    CreationWizardArchetypeDialog creationWizardArchetypeDialog2 = new CreationWizardArchetypeDialog();
                                    creationWizardArchetypeDialog2.class_code = i;
                                    creationWizardArchetypeDialog2.show(supportFragmentManager6, "fragment_edit_name");
                                }
                            }
                            if ((i != i9 && i2 == 0) || i == 11) {
                                FragmentManager supportFragmentManager7 = getSupportFragmentManager();
                                CreationWizardLevelingChoicesDialog creationWizardLevelingChoicesDialog = new CreationWizardLevelingChoicesDialog();
                                creationWizardLevelingChoicesDialog.class_code = i;
                                creationWizardLevelingChoicesDialog.level_code = i3;
                                creationWizardLevelingChoicesDialog.show(supportFragmentManager7, "fragment_edit_name");
                            } else if (i == 10) {
                                FragmentManager supportFragmentManager8 = getSupportFragmentManager();
                                CreationWizardSorcererMetamagicDialog creationWizardSorcererMetamagicDialog = new CreationWizardSorcererMetamagicDialog();
                                creationWizardSorcererMetamagicDialog.setLevel(i3);
                                creationWizardSorcererMetamagicDialog.show(supportFragmentManager8, "fragment_edit_name");
                            }
                        } else {
                            addArchetypeSpellsToSpellbook(i, i2, 2);
                        }
                    } else if (i3 == 5) {
                        if (i != 0 && i2 >= 0 && i2 <= 7) {
                            addArchetypeSpellsToSpellbook(i, i2, 3);
                        } else if (i == 1) {
                            if (this.allData.classTracker.getClassLevel(4) < 5 && this.allData.classTracker.getClassLevel(7) < 5 && this.allData.classTracker.getClassLevel(8) < 5 && this.allData.classTracker.getClassLevel(9) < 5 && ((this.allData.classTracker.getClassLevel(5) < 6 || this.allData.classTracker.getArchetype(5) != 1) && (this.allData.classTracker.getClassLevel(3) < 6 || this.allData.classTracker.getArchetype(3) != 8))) {
                                str = str + resources.getString(R.string.feature_extra_attack);
                            }
                        } else if (i == 4) {
                            this.allData.speedMiscMod += 10;
                            this.allData.saveToDB |= 32;
                            if (this.allData.classTracker.getClassLevel(1) < 5 && this.allData.classTracker.getClassLevel(7) < 5 && this.allData.classTracker.getClassLevel(8) < 5 && this.allData.classTracker.getClassLevel(9) < 5 && ((this.allData.classTracker.getClassLevel(5) < 6 || this.allData.classTracker.getArchetype(5) != 1) && (this.allData.classTracker.getClassLevel(3) < 6 || this.allData.classTracker.getArchetype(3) != 8))) {
                                str = str + resources.getString(R.string.feature_extra_attack);
                            }
                        } else if (i == 5) {
                            this.allData.setResourceExtra(2, 8);
                        } else if (i == 6) {
                            feature3 = this.allData.classTracker.getFeature(i, 0, 0);
                            if (feature3 >= 0 && feature3 < 8) {
                                addArchetypeSpellsToSpellbook(i, feature3, 3);
                            }
                        } else if (i == 7) {
                            if (this.allData.classTracker.getClassLevel(1) < 5 && this.allData.classTracker.getClassLevel(4) < 5 && this.allData.classTracker.getClassLevel(8) < 5 && this.allData.classTracker.getClassLevel(9) < 5 && ((this.allData.classTracker.getClassLevel(5) < 6 || this.allData.classTracker.getArchetype(5) != 1) && (this.allData.classTracker.getClassLevel(3) < 6 || this.allData.classTracker.getArchetype(3) != 8))) {
                                str = str + resources.getString(R.string.feature_extra_attack);
                            }
                        } else if (i == 8) {
                            if (this.allData.classTracker.getClassLevel(1) < 5 && this.allData.classTracker.getClassLevel(4) < 5 && this.allData.classTracker.getClassLevel(7) < 5 && this.allData.classTracker.getClassLevel(9) < 5 && ((this.allData.classTracker.getClassLevel(5) < 6 || this.allData.classTracker.getArchetype(5) != 1) && (this.allData.classTracker.getClassLevel(3) < 6 || this.allData.classTracker.getArchetype(3) != 8))) {
                                str = str + resources.getString(R.string.feature_extra_attack);
                            }
                            if (i2 >= 0 && i2 <= 3) {
                                addArchetypeSpellsToSpellbook(i, i2, 2);
                            }
                        } else if (i == 9) {
                            if (this.allData.classTracker.getClassLevel(1) < 5 && this.allData.classTracker.getClassLevel(4) < 5 && this.allData.classTracker.getClassLevel(7) < 5 && this.allData.classTracker.getClassLevel(8) < 5 && ((this.allData.classTracker.getClassLevel(5) < 6 || this.allData.classTracker.getArchetype(5) != 1) && (this.allData.classTracker.getClassLevel(3) < 6 || this.allData.classTracker.getArchetype(3) != 8))) {
                                str = str + resources.getString(R.string.feature_extra_attack);
                            }
                        } else if (i == 11) {
                            characterWarlockInvocation(i3);
                        }
                    } else if (i3 == 6) {
                        if (i == 0) {
                            this.allData.setResourceValue(3, 2);
                        } else if (i == 1) {
                            characterStatIncrease();
                        } else if (i == 2) {
                            FragmentManager supportFragmentManager9 = getSupportFragmentManager();
                            CreationWizardRogueExpertiseDialog creationWizardRogueExpertiseDialog = new CreationWizardRogueExpertiseDialog();
                            creationWizardRogueExpertiseDialog.classNum = 2;
                            creationWizardRogueExpertiseDialog.continue_wizard = false;
                            creationWizardRogueExpertiseDialog.show(supportFragmentManager9, "fragment_edit_name");
                        } else if (i == 3) {
                            if (i2 == 6) {
                                if (!this.allData.spellList.containsSpell(3, "Animate Dead")) {
                                    if (this.allData.spellList.getSlotsUsed(3) > 24) {
                                        this.allData.spellList.removeSpell(3, this.allData.spellList.getSlotsUsed(3) - 1);
                                    }
                                    this.allData.spellList.addSpell(3, "Animate Dead");
                                }
                            } else if (i2 == 8 && this.allData.classTracker.getClassLevel(1) < 5 && this.allData.classTracker.getClassLevel(4) < 5 && this.allData.classTracker.getClassLevel(7) < 5 && this.allData.classTracker.getClassLevel(8) < 5 && this.allData.classTracker.getClassLevel(9) < 5 && ((this.allData.classTracker.getClassLevel(5) < 6 || this.allData.classTracker.getArchetype(3) != 1) && (this.allData.classTracker.getClassLevel(11) < 5 || !this.allData.classTracker.getFeatureList(11, 1).contains(27)))) {
                                str = str + resources.getString(R.string.feature_extra_attack);
                            }
                        } else if (i == 4) {
                            if (i2 == 1) {
                                FragmentManager supportFragmentManager10 = getSupportFragmentManager();
                                CreationWizardLevelingChoicesDialog creationWizardLevelingChoicesDialog2 = new CreationWizardLevelingChoicesDialog();
                                creationWizardLevelingChoicesDialog2.class_code = i;
                                creationWizardLevelingChoicesDialog2.level_code = i3;
                                creationWizardLevelingChoicesDialog2.show(supportFragmentManager10, "fragment_edit_name");
                            }
                        } else if (i == 5) {
                            if (i2 == 1 && this.allData.classTracker.getClassLevel(1) < 5 && this.allData.classTracker.getClassLevel(4) < 5 && this.allData.classTracker.getClassLevel(7) < 5 && this.allData.classTracker.getClassLevel(8) < 5 && this.allData.classTracker.getClassLevel(9) < 5 && ((this.allData.classTracker.getClassLevel(3) < 6 || this.allData.classTracker.getArchetype(3) != 8) && (this.allData.classTracker.getClassLevel(11) < 5 || !this.allData.classTracker.getFeatureList(11, 1).contains(27)))) {
                                str = str + resources.getString(R.string.feature_extra_attack);
                            }
                        } else if (i == 7) {
                            this.allData.speedMiscMod += 5;
                            this.allData.saveToDB |= 32;
                            if (i2 == 2) {
                                FragmentManager supportFragmentManager11 = getSupportFragmentManager();
                                CreationWizardMonkDisciplinesDialog creationWizardMonkDisciplinesDialog = new CreationWizardMonkDisciplinesDialog();
                                creationWizardMonkDisciplinesDialog.setLevel(i3);
                                creationWizardMonkDisciplinesDialog.show(supportFragmentManager11, "fragment_edit_name");
                            }
                        } else if (i == 8) {
                            this.allData.abilityScores.setAbilityToAllSaves(6);
                        }
                    } else if (i3 == 7) {
                        if (i != 0 && i2 >= 0 && i2 <= 7) {
                            addArchetypeSpellsToSpellbook(i, i2, 4);
                        } else if (i == 1) {
                            if (i2 == 0) {
                                for (i8 = 0; i8 < 4; i8++) {
                                    this.allData.skillInfo.setHalf(i8, true);
                                    this.allData.skillInfo.setRoundUp(i8, true);
                                }
                            } else if (i2 == 1) {
                                if (this.allData.featCode.contains(22)) {
                                    i7 = 6;
                                } else {
                                    i7 = 5;
                                }
                                this.allData.setResourceValue(7, i7);
                                FragmentManager supportFragmentManager12 = getSupportFragmentManager();
                                CreationWizardFighterManeuversDialog creationWizardFighterManeuversDialog = new CreationWizardFighterManeuversDialog();
                                creationWizardFighterManeuversDialog.setStartingVariables(i3, 0);
                                creationWizardFighterManeuversDialog.show(supportFragmentManager12, "fragment_edit_name");
                            } else if (i2 == 3) {
                                if (!this.allData.skillInfo.getSkill(17)) {
                                    this.allData.skillInfo.setSkill(17, true);
                                } else {
                                    levelingChoiceSkillsDialog(1);
                                }
                                this.allData.skillInfo.setDouble(17, true);
                            }
                        } else if (i == 6) {
                            feature2 = this.allData.classTracker.getFeature(i, 0, 0);
                            if (feature2 >= 0 && feature2 < 8) {
                                addArchetypeSpellsToSpellbook(i, feature2, 4);
                            }
                        } else if (i == 9) {
                            if (i2 == 0) {
                                FragmentManager supportFragmentManager13 = getSupportFragmentManager();
                                CreationWizardLevelingChoicesDialog creationWizardLevelingChoicesDialog3 = new CreationWizardLevelingChoicesDialog();
                                creationWizardLevelingChoicesDialog3.class_code = i;
                                creationWizardLevelingChoicesDialog3.level_code = i3;
                                creationWizardLevelingChoicesDialog3.show(supportFragmentManager13, "fragment_edit_name");
                            }
                        } else if (i == 11) {
                            characterWarlockInvocation(i3);
                        }
                    } else if (i3 == 9) {
                        if (i != 0 && i2 >= 0 && i2 <= 7) {
                            addArchetypeSpellsToSpellbook(i, i2, 5);
                        } else if (i == 1) {
                            this.allData.setOffenseResourceWithRemaining(2, 6, 1);
                        } else if (i == 6) {
                            feature = this.allData.classTracker.getFeature(i, 0, 0);
                            if (feature >= 0 && feature < 8) {
                                addArchetypeSpellsToSpellbook(i, feature, 5);
                            }
                        } else if (i == 8) {
                            if (i2 >= 0 && i2 <= 3) {
                                addArchetypeSpellsToSpellbook(i, i2, 3);
                            }
                        } else if (i == 11) {
                            characterWarlockInvocation(i3);
                        }
                    } else if (i3 == 10) {
                        if (i == 1) {
                            if (i2 == 0) {
                                FragmentManager supportFragmentManager14 = getSupportFragmentManager();
                                CreationWizardFighterStyleDialog creationWizardFighterStyleDialog2 = new CreationWizardFighterStyleDialog();
                                creationWizardFighterStyleDialog2.class_code = 1;
                                creationWizardFighterStyleDialog2.continue_wizard = false;
                                creationWizardFighterStyleDialog2.show(supportFragmentManager14, "fragment_edit_name");
                            } else if (i2 == 1) {
                                this.allData.setResourceExtra(7, 10);
                                FragmentManager supportFragmentManager15 = getSupportFragmentManager();
                                CreationWizardFighterManeuversDialog creationWizardFighterManeuversDialog2 = new CreationWizardFighterManeuversDialog();
                                creationWizardFighterManeuversDialog2.setStartingVariables(i3, 0);
                                creationWizardFighterManeuversDialog2.show(supportFragmentManager15, "fragment_edit_name");
                            }
                        } else if (i == 2) {
                            characterStatIncrease();
                        } else if (i == 3) {
                            if (i2 == 7) {
                                if (this.allData.spellList.getSlotsUsed(4) > 24) {
                                    this.allData.spellList.removeSpell(4, this.allData.spellList.getSlotsUsed(4) - 1);
                                }
                                this.allData.spellList.addSpell(4, "Polymorph");
                            }
                        } else if (i == 5) {
                            this.allData.setResourceExtra(2, 10);
                            FragmentManager supportFragmentManager16 = getSupportFragmentManager();
                            CreationWizardRogueExpertiseDialog creationWizardRogueExpertiseDialog2 = new CreationWizardRogueExpertiseDialog();
                            creationWizardRogueExpertiseDialog2.classNum = 5;
                            creationWizardRogueExpertiseDialog2.continue_wizard = false;
                            creationWizardRogueExpertiseDialog2.show(supportFragmentManager16, "fragment_edit_name");
                        } else if (i == 7) {
                            this.allData.speedMiscMod += 5;
                            this.allData.saveToDB |= 32;
                        } else if (i == 10) {
                            FragmentManager supportFragmentManager17 = getSupportFragmentManager();
                            CreationWizardSorcererMetamagicDialog creationWizardSorcererMetamagicDialog2 = new CreationWizardSorcererMetamagicDialog();
                            creationWizardSorcererMetamagicDialog2.setLevel(i3);
                            creationWizardSorcererMetamagicDialog2.show(supportFragmentManager17, "fragment_edit_name");
                        }
                    } else if (i3 == 11) {
                        if (i == 7) {
                            if (i2 == 2) {
                                FragmentManager supportFragmentManager18 = getSupportFragmentManager();
                                CreationWizardMonkDisciplinesDialog creationWizardMonkDisciplinesDialog2 = new CreationWizardMonkDisciplinesDialog();
                                creationWizardMonkDisciplinesDialog2.setLevel(i3);
                                creationWizardMonkDisciplinesDialog2.show(supportFragmentManager18, "fragment_edit_name");
                            }
                        } else if (i == 9 && i2 == 0) {
                            FragmentManager supportFragmentManager19 = getSupportFragmentManager();
                            CreationWizardLevelingChoicesDialog creationWizardLevelingChoicesDialog4 = new CreationWizardLevelingChoicesDialog();
                            creationWizardLevelingChoicesDialog4.class_code = i;
                            creationWizardLevelingChoicesDialog4.level_code = i3;
                            creationWizardLevelingChoicesDialog4.show(supportFragmentManager19, "fragment_edit_name");
                        }
                    } else if (i3 == 12) {
                        if (i == 11) {
                            characterWarlockInvocation(i3);
                        } else {
                            characterStatIncrease();
                        }
                    } else if (i3 == 13) {
                        if (i == 1) {
                            this.allData.setResourceValue(6, 2);
                        } else if (i == 8 && i2 >= 0 && i2 <= 3) {
                            addArchetypeSpellsToSpellbook(i, i2, 4);
                        }
                    } else if (i3 == 14) {
                        if (i == 1) {
                            characterStatIncrease();
                        } else if (i == 4) {
                            if (i2 == 1) {
                                FragmentManager supportFragmentManager20 = getSupportFragmentManager();
                                CreationWizardLevelingChoicesDialog creationWizardLevelingChoicesDialog5 = new CreationWizardLevelingChoicesDialog();
                                creationWizardLevelingChoicesDialog5.class_code = i;
                                creationWizardLevelingChoicesDialog5.level_code = i3;
                                creationWizardLevelingChoicesDialog5.show(supportFragmentManager20, "fragment_edit_name");
                            }
                        } else if (i == 7) {
                            this.allData.speedMiscMod += 5;
                            this.allData.saveToDB |= 32;
                            for (i6 = 0; i6 < 6; i6++) {
                                this.allData.abilityScores.setSave(i6, true);
                            }
                        } else if (i == 8) {
                            Character characterVar2 = this.allData;
                            characterVar2.setOffenseResourceWithRemaining(2, 9, characterVar2.abilityScores.getMod(5));
                        }
                    } else if (i3 == 15) {
                        if (i == 1) {
                            if (i2 == 1) {
                                if (this.allData.featCode.contains(22)) {
                                    i5 = 7;
                                } else {
                                    i5 = 6;
                                }
                                this.allData.setResourceValue(7, i5);
                                FragmentManager supportFragmentManager21 = getSupportFragmentManager();
                                CreationWizardFighterManeuversDialog creationWizardFighterManeuversDialog3 = new CreationWizardFighterManeuversDialog();
                                creationWizardFighterManeuversDialog3.setStartingVariables(i3, 0);
                                creationWizardFighterManeuversDialog3.show(supportFragmentManager21, "fragment_edit_name");
                            }
                        } else if (i == 2) {
                            this.allData.abilityScores.setSave(4, true);
                        } else if (i == 5) {
                            this.allData.setResourceExtra(2, 12);
                        } else if (i == 9) {
                            if (i2 == 0) {
                                FragmentManager supportFragmentManager22 = getSupportFragmentManager();
                                CreationWizardLevelingChoicesDialog creationWizardLevelingChoicesDialog6 = new CreationWizardLevelingChoicesDialog();
                                creationWizardLevelingChoicesDialog6.class_code = i;
                                creationWizardLevelingChoicesDialog6.level_code = i3;
                                creationWizardLevelingChoicesDialog6.show(supportFragmentManager22, "fragment_edit_name");
                            }
                        } else if (i == 11) {
                            characterWarlockInvocation(i3);
                        }
                    } else if (i3 == 17) {
                        if (i == 1) {
                            this.allData.setResourceValue(5, 2);
                            this.allData.setResourceValue(6, 3);
                        }
                        if (i == 7) {
                            if (i2 == 2) {
                                FragmentManager supportFragmentManager23 = getSupportFragmentManager();
                                CreationWizardMonkDisciplinesDialog creationWizardMonkDisciplinesDialog3 = new CreationWizardMonkDisciplinesDialog();
                                creationWizardMonkDisciplinesDialog3.setLevel(i3);
                                creationWizardMonkDisciplinesDialog3.show(supportFragmentManager23, "fragment_edit_name");
                            }
                        } else if (i == 8) {
                            if (i2 >= 0 && i2 <= 3) {
                                addArchetypeSpellsToSpellbook(i, i2, 5);
                            }
                        } else if (i == 10) {
                            FragmentManager supportFragmentManager24 = getSupportFragmentManager();
                            CreationWizardSorcererMetamagicDialog creationWizardSorcererMetamagicDialog3 = new CreationWizardSorcererMetamagicDialog();
                            creationWizardSorcererMetamagicDialog3.setLevel(i3);
                            creationWizardSorcererMetamagicDialog3.show(supportFragmentManager24, "fragment_edit_name");
                        }
                    } else if (i3 == 18) {
                        if (i == 0) {
                            this.allData.setResourceValue(3, 3);
                        } else if (i != 1 && i2 == 1) {
                            this.allData.setResourceExtra(7, 12);
                        } else if (i == 7) {
                            this.allData.speedMiscMod += 5;
                            this.allData.saveToDB |= 32;
                        } else if (i == 11) {
                            characterWarlockInvocation(i3);
                        }
                    } else if (i3 == 20) {
                        if (i == 4) {
                            this.allData.abilityScores.setScore(0, this.allData.abilityScores.getScore(0) + 4);
                            this.allData.abilityScores.setScore(2, this.allData.abilityScores.getScore(2) + 4);
                        }
                    } else if (i3 != 4 || i3 == 8 || i3 == 16 || i3 == 19) {
                        characterStatIncrease();
                    }
                    if (i == 2) {
                        int i16 = (i3 + 1) / 2;
                        this.allData.setOffenseResourceWithRemaining(2, 11, i16);
                        this.allData.setResourceExtra(11, 6);
                        str5 = "Sneak Attack (" + i16 + "d6)\n";
                        note4 = this.allData.noteList.getNote(0);
                        iIndexOf7 = note4.indexOf("Sneak Attack");
                        if (iIndexOf7 > 0 && (iIndexOf8 = note4.indexOf("\n", iIndexOf7)) > 0) {
                            this.allData.noteList.setNote(0, note4.substring(0, iIndexOf7) + str5 + note4.substring(iIndexOf8 + 1));
                        }
                    } else if (i == 4) {
                        if (i3 >= 17) {
                            i12 = 6;
                        } else if (i3 >= 12) {
                            i12 = 5;
                        } else if (i3 >= 6) {
                            i12 = 4;
                        } else if (i3 >= 3) {
                            i12 = 3;
                        } else {
                            i12 = 2;
                        }
                        this.allData.setOffenseResourceWithRemaining(2, 1, i12);
                        str4 = "Rage: " + i12;
                        note3 = this.allData.noteList.getNote(0);
                        iIndexOf5 = note3.indexOf("Rages: ");
                        if (iIndexOf5 > 0 && (iIndexOf6 = note3.indexOf("/day", iIndexOf5)) > 0) {
                            this.allData.noteList.setNote(0, note3.substring(0, iIndexOf5) + str4 + note3.substring(iIndexOf6));
                        }
                    } else {
                        i10 = 6;
                        if (i == 7) {
                            if (i3 > 1) {
                                this.allData.setOffenseResourceWithRemaining(2, 8, i3);
                            }
                            if (i3 >= 17) {
                                i10 = 10;
                            } else if (i3 >= 11) {
                                i10 = 8;
                            } else if (i3 < 5) {
                                i10 = 4;
                            }
                            for (i11 = 0; i11 < this.allData.weaponList.weaponCount; i11++) {
                                if (this.allData.weaponList.getWeaponName(i11).toLowerCase().contains("unarmed")) {
                                    this.allData.weaponList.setWeaponDieSize(i11, i10);
                                } else if ((!this.allData.weaponList.getWeaponName(i11).toLowerCase().contains("shortsword") || this.allData.weaponList.getWeaponName(i11).toLowerCase().contains("handaxe") || this.allData.weaponList.getWeaponName(i11).toLowerCase().contains("javelin") || this.allData.weaponList.getWeaponName(i11).toLowerCase().contains("light hammer") || this.allData.weaponList.getWeaponName(i11).toLowerCase().contains("mace") || this.allData.weaponList.getWeaponName(i11).toLowerCase().contains("quarterstaff") || this.allData.weaponList.getWeaponName(i11).toLowerCase().contains("sickle") || this.allData.weaponList.getWeaponName(i11).toLowerCase().contains("spear")) && this.allData.weaponList.getWeaponDieSize(i11) < i10) {
                                    this.allData.weaponList.setWeaponDieSize(i11, i10);
                                }
                            }
                        } else if (i == 8) {
                            int i17 = i3 * 5;
                            this.allData.setOffenseResourceWithRemaining(2, 10, i17);
                            str3 = "healing power (" + i17 + ")";
                            note2 = this.allData.noteList.getNote(0);
                            iIndexOf3 = note2.indexOf("healing power (");
                            if (iIndexOf3 > 0 && (iIndexOf4 = note2.indexOf(")", iIndexOf3)) > 0) {
                                this.allData.noteList.setNote(0, note2.substring(0, iIndexOf3) + str3 + note2.substring(iIndexOf4 + 1));
                            }
                        } else if (i == 10) {
                            if (i3 > 1) {
                                this.allData.setOffenseResourceWithRemaining(2, 12, i3);
                            }
                            if (i3 > 2) {
                                str2 = "You have a max of " + i3;
                                note = this.allData.noteList.getNote(0);
                                iIndexOf = note.indexOf("You have a max of ");
                                if (iIndexOf > 0 && (iIndexOf2 = note.indexOf("sorcery", iIndexOf)) > 0) {
                                    this.allData.noteList.setNote(0, note.substring(0, iIndexOf) + str2 + note.substring(iIndexOf2));
                                }
                            }
                        }
                    }
                    if (this.allData.raceCode == 4) {
                        characterDragonbornUpdate();
                    }
                    this.allData.maxHealth += i4 + this.allData.abilityScores.getMod(2);
                    Character characterVar3 = this.allData;
                    characterVar3.currentHealth = characterVar3.maxHealth;
                    this.allData.noteList.appendNote(0, str);
                    this.allData.noteList.setNote(7, levelString);
                    this.allData.noteList.setNote(16, levelString);
                    this.allData.saveToDB |= 66;
                    if (i == 11 && i3 != 1 && i3 != 2 && i3 != 3 && i3 != 5 && i3 != 7 && i3 != 9 && i3 != 12 && i3 != 15 && i3 != 18) {
                        characterWarlockReplaceInvocation(i3);
                    }
                }
                updateAllFragments();
            }
            if (i2 < 0) {
                stringArray2 = null;
            }
            z = true;
        } catch (Resources.NotFoundException unused) {
            z = false;
        }
        if (z) {
            String levelString2 = this.allData.classTracker.getLevelString(resources.getStringArray(R.array.class_names_array));
            if (i != 3) {
                i4 = 4;
            } else {
                i4 = 4;
            }
            if (i == 10) {
                i4++;
            }
            if (this.allData.raceCode == 0) {
                i4++;
            }
            if (this.allData.featCode.contains(39)) {
                i4 += 2;
            }
            if (stringArray != null) {
                str = "";
            } else {
                str = "";
            }
            if (stringArray2 != null) {
                i13 = i3 - 1;
                if (!stringArray2[i13].isEmpty()) {
                    str = str + stringArray2[i13];
                }
            }
            setCasterLevel();
            if (i3 == 1) {
                if (i == 0) {
                    characterMulticlassProficiencies(i);
                    characterWizardStartingFeatureSelections(i);
                } else {
                    characterMulticlassProficiencies(i);
                    characterWizardStartingFeatureSelections(i);
                }
                if (i == 2) {
                    characterMulticlassProficiencies(i);
                    FragmentManager supportFragmentManager25 = getSupportFragmentManager();
                    CreationWizardSkillsDialog creationWizardSkillsDialog4 = new CreationWizardSkillsDialog();
                    creationWizardSkillsDialog4.bonus = 1;
                    creationWizardSkillsDialog4.exitCode = 5;
                    creationWizardSkillsDialog4.show(supportFragmentManager25, "fragment_edit_name");
                } else if (i == 4) {
                    characterMulticlassProficiencies(i);
                    if (this.allData.classTracker.getClassLevel(7) > 0) {
                        str = str + resources.getString(R.string.feature_unarmored_defense_barbarian);
                    }
                } else if (i == 5) {
                    Character characterVar4 = this.allData;
                    characterVar4.setOffenseResourceWithRemaining(2, 2, characterVar4.abilityScores.getMod(5));
                    this.allData.setResourceExtra(2, 6);
                    characterMulticlassProficiencies(i);
                    FragmentManager supportFragmentManager26 = getSupportFragmentManager();
                    CreationWizardSkillsDialog creationWizardSkillsDialog5 = new CreationWizardSkillsDialog();
                    creationWizardSkillsDialog5.bonus = 1;
                    creationWizardSkillsDialog5.exitCode = 4;
                    creationWizardSkillsDialog5.show(supportFragmentManager26, "fragment_edit_name");
                } else if (i == 6) {
                    characterMulticlassProficiencies(i);
                } else if (i == 7) {
                    characterMulticlassProficiencies(i);
                    if (this.allData.classTracker.getClassLevel(4) > 0) {
                        str = str + resources.getString(R.string.feature_unarmored_defense_monk);
                    }
                } else if (i == 8) {
                    this.allData.setOffenseResourceWithRemaining(2, 9, 5);
                    characterMulticlassProficiencies(i);
                } else if (i == 9) {
                    characterMulticlassProficiencies(i);
                    FragmentManager supportFragmentManager27 = getSupportFragmentManager();
                    CreationWizardSkillsDialog creationWizardSkillsDialog6 = new CreationWizardSkillsDialog();
                    creationWizardSkillsDialog6.bonus = 1;
                    creationWizardSkillsDialog6.exitCode = 6;
                    creationWizardSkillsDialog6.show(supportFragmentManager27, "fragment_edit_name");
                } else if (i == 10) {
                    characterWizardStartingFeatureSelections(i);
                } else if (i == 11) {
                    characterMulticlassProficiencies(i);
                    characterWizardStartingFeatureSelections(i);
                }
            } else if (i3 == 2) {
                if (i == 0) {
                    this.allData.setOffenseResourceWithRemaining(2, 3, 1);
                } else if (i == 1) {
                    this.allData.setOffenseResourceWithRemaining(2, 5, 1);
                } else if (i != 3) {
                    if (i == 6) {
                        this.allData.setOffenseResourceWithRemaining(2, 4, 2);
                    }
                    FragmentManager supportFragmentManager28 = getSupportFragmentManager();
                    CreationWizardArchetypeDialog creationWizardArchetypeDialog3 = new CreationWizardArchetypeDialog();
                    creationWizardArchetypeDialog3.class_code = i;
                    creationWizardArchetypeDialog3.show(supportFragmentManager28, "fragment_edit_name");
                } else {
                    if (i == 6) {
                        this.allData.setOffenseResourceWithRemaining(2, 4, 2);
                    }
                    FragmentManager supportFragmentManager29 = getSupportFragmentManager();
                    CreationWizardArchetypeDialog creationWizardArchetypeDialog4 = new CreationWizardArchetypeDialog();
                    creationWizardArchetypeDialog4.class_code = i;
                    creationWizardArchetypeDialog4.show(supportFragmentManager29, "fragment_edit_name");
                }
            } else if (i3 == 3) {
                if (i == 0) {
                    if (i >= 1) {
                        i9 = 6;
                        if (i != i9) {
                            if (i == 10) {
                                FragmentManager supportFragmentManager30 = getSupportFragmentManager();
                                CreationWizardSorcererMetamagicDialog creationWizardSorcererMetamagicDialog4 = new CreationWizardSorcererMetamagicDialog();
                                creationWizardSorcererMetamagicDialog4.setLevel(i3);
                                creationWizardSorcererMetamagicDialog4.show(supportFragmentManager30, "fragment_edit_name");
                            }
                        } else if (i == 10) {
                            FragmentManager supportFragmentManager31 = getSupportFragmentManager();
                            CreationWizardSorcererMetamagicDialog creationWizardSorcererMetamagicDialog5 = new CreationWizardSorcererMetamagicDialog();
                            creationWizardSorcererMetamagicDialog5.setLevel(i3);
                            creationWizardSorcererMetamagicDialog5.show(supportFragmentManager31, "fragment_edit_name");
                        }
                    } else {
                        i9 = 6;
                        if (i != i9) {
                            if (i == 10) {
                                FragmentManager supportFragmentManager32 = getSupportFragmentManager();
                                CreationWizardSorcererMetamagicDialog creationWizardSorcererMetamagicDialog6 = new CreationWizardSorcererMetamagicDialog();
                                creationWizardSorcererMetamagicDialog6.setLevel(i3);
                                creationWizardSorcererMetamagicDialog6.show(supportFragmentManager32, "fragment_edit_name");
                            }
                        } else if (i == 10) {
                            FragmentManager supportFragmentManager33 = getSupportFragmentManager();
                            CreationWizardSorcererMetamagicDialog creationWizardSorcererMetamagicDialog7 = new CreationWizardSorcererMetamagicDialog();
                            creationWizardSorcererMetamagicDialog7.setLevel(i3);
                            creationWizardSorcererMetamagicDialog7.show(supportFragmentManager33, "fragment_edit_name");
                        }
                    }
                } else if (i >= 1) {
                    i9 = 6;
                    if (i != i9) {
                        if (i == 10) {
                            FragmentManager supportFragmentManager34 = getSupportFragmentManager();
                            CreationWizardSorcererMetamagicDialog creationWizardSorcererMetamagicDialog8 = new CreationWizardSorcererMetamagicDialog();
                            creationWizardSorcererMetamagicDialog8.setLevel(i3);
                            creationWizardSorcererMetamagicDialog8.show(supportFragmentManager34, "fragment_edit_name");
                        }
                    } else if (i == 10) {
                        FragmentManager supportFragmentManager35 = getSupportFragmentManager();
                        CreationWizardSorcererMetamagicDialog creationWizardSorcererMetamagicDialog9 = new CreationWizardSorcererMetamagicDialog();
                        creationWizardSorcererMetamagicDialog9.setLevel(i3);
                        creationWizardSorcererMetamagicDialog9.show(supportFragmentManager35, "fragment_edit_name");
                    }
                } else {
                    i9 = 6;
                    if (i != i9) {
                        if (i == 10) {
                            FragmentManager supportFragmentManager36 = getSupportFragmentManager();
                            CreationWizardSorcererMetamagicDialog creationWizardSorcererMetamagicDialog10 = new CreationWizardSorcererMetamagicDialog();
                            creationWizardSorcererMetamagicDialog10.setLevel(i3);
                            creationWizardSorcererMetamagicDialog10.show(supportFragmentManager36, "fragment_edit_name");
                        }
                    } else if (i == 10) {
                        FragmentManager supportFragmentManager37 = getSupportFragmentManager();
                        CreationWizardSorcererMetamagicDialog creationWizardSorcererMetamagicDialog11 = new CreationWizardSorcererMetamagicDialog();
                        creationWizardSorcererMetamagicDialog11.setLevel(i3);
                        creationWizardSorcererMetamagicDialog11.show(supportFragmentManager37, "fragment_edit_name");
                    }
                }
            } else if (i3 == 5) {
                if (i != 0) {
                    if (i == 1) {
                        if (this.allData.classTracker.getClassLevel(4) < 5) {
                            str = str + resources.getString(R.string.feature_extra_attack);
                        }
                    } else if (i == 4) {
                        this.allData.speedMiscMod += 10;
                        this.allData.saveToDB |= 32;
                        if (this.allData.classTracker.getClassLevel(1) < 5) {
                            str = str + resources.getString(R.string.feature_extra_attack);
                        }
                    } else if (i == 5) {
                        this.allData.setResourceExtra(2, 8);
                    } else if (i == 6) {
                        feature3 = this.allData.classTracker.getFeature(i, 0, 0);
                        if (feature3 >= 0) {
                            addArchetypeSpellsToSpellbook(i, feature3, 3);
                        }
                    } else if (i == 7) {
                        if (this.allData.classTracker.getClassLevel(1) < 5) {
                            str = str + resources.getString(R.string.feature_extra_attack);
                        }
                    } else if (i == 8) {
                        if (this.allData.classTracker.getClassLevel(1) < 5) {
                            str = str + resources.getString(R.string.feature_extra_attack);
                        }
                        if (i2 >= 0) {
                            addArchetypeSpellsToSpellbook(i, i2, 2);
                        }
                    } else if (i == 9) {
                        if (this.allData.classTracker.getClassLevel(1) < 5) {
                            str = str + resources.getString(R.string.feature_extra_attack);
                        }
                    } else if (i == 11) {
                        characterWarlockInvocation(i3);
                    }
                } else if (i == 1) {
                    if (this.allData.classTracker.getClassLevel(4) < 5) {
                        str = str + resources.getString(R.string.feature_extra_attack);
                    }
                } else if (i == 4) {
                    this.allData.speedMiscMod += 10;
                    this.allData.saveToDB |= 32;
                    if (this.allData.classTracker.getClassLevel(1) < 5) {
                        str = str + resources.getString(R.string.feature_extra_attack);
                    }
                } else if (i == 5) {
                    this.allData.setResourceExtra(2, 8);
                } else if (i == 6) {
                    feature3 = this.allData.classTracker.getFeature(i, 0, 0);
                    if (feature3 >= 0) {
                        addArchetypeSpellsToSpellbook(i, feature3, 3);
                    }
                } else if (i == 7) {
                    if (this.allData.classTracker.getClassLevel(1) < 5) {
                        str = str + resources.getString(R.string.feature_extra_attack);
                    }
                } else if (i == 8) {
                    if (this.allData.classTracker.getClassLevel(1) < 5) {
                        str = str + resources.getString(R.string.feature_extra_attack);
                    }
                    if (i2 >= 0) {
                        addArchetypeSpellsToSpellbook(i, i2, 2);
                    }
                } else if (i == 9) {
                    if (this.allData.classTracker.getClassLevel(1) < 5) {
                        str = str + resources.getString(R.string.feature_extra_attack);
                    }
                } else if (i == 11) {
                    characterWarlockInvocation(i3);
                }
            } else if (i3 == 6) {
                if (i == 0) {
                    this.allData.setResourceValue(3, 2);
                } else if (i == 1) {
                    characterStatIncrease();
                } else if (i == 2) {
                    FragmentManager supportFragmentManager38 = getSupportFragmentManager();
                    CreationWizardRogueExpertiseDialog creationWizardRogueExpertiseDialog3 = new CreationWizardRogueExpertiseDialog();
                    creationWizardRogueExpertiseDialog3.classNum = 2;
                    creationWizardRogueExpertiseDialog3.continue_wizard = false;
                    creationWizardRogueExpertiseDialog3.show(supportFragmentManager38, "fragment_edit_name");
                } else if (i == 3) {
                    if (i2 == 6) {
                        if (!this.allData.spellList.containsSpell(3, "Animate Dead")) {
                            if (this.allData.spellList.getSlotsUsed(3) > 24) {
                                this.allData.spellList.removeSpell(3, this.allData.spellList.getSlotsUsed(3) - 1);
                            }
                            this.allData.spellList.addSpell(3, "Animate Dead");
                        }
                    } else if (i2 == 8) {
                        str = str + resources.getString(R.string.feature_extra_attack);
                    }
                } else if (i == 4) {
                    if (i2 == 1) {
                        FragmentManager supportFragmentManager110 = getSupportFragmentManager();
                        CreationWizardLevelingChoicesDialog creationWizardLevelingChoicesDialog7 = new CreationWizardLevelingChoicesDialog();
                        creationWizardLevelingChoicesDialog7.class_code = i;
                        creationWizardLevelingChoicesDialog7.level_code = i3;
                        creationWizardLevelingChoicesDialog7.show(supportFragmentManager110, "fragment_edit_name");
                    }
                } else if (i == 5) {
                    if (i2 == 1) {
                        str = str + resources.getString(R.string.feature_extra_attack);
                    }
                } else if (i == 7) {
                    this.allData.speedMiscMod += 5;
                    this.allData.saveToDB |= 32;
                    if (i2 == 2) {
                        FragmentManager supportFragmentManager111 = getSupportFragmentManager();
                        CreationWizardMonkDisciplinesDialog creationWizardMonkDisciplinesDialog4 = new CreationWizardMonkDisciplinesDialog();
                        creationWizardMonkDisciplinesDialog4.setLevel(i3);
                        creationWizardMonkDisciplinesDialog4.show(supportFragmentManager111, "fragment_edit_name");
                    }
                } else if (i == 8) {
                    this.allData.abilityScores.setAbilityToAllSaves(6);
                }
            } else if (i3 == 7) {
                if (i != 0) {
                    if (i == 1) {
                        if (i2 == 0) {
                            for (int skill = 0; skill < 4; skill++) {
                                this.allData.skillInfo.setHalf(skill, true);
                                this.allData.skillInfo.setRoundUp(skill, true);
                            }
                        } else if (i2 == 1) {
                            if (this.allData.featCode.contains(22)) {
                                i7 = 6;
                            } else {
                                i7 = 5;
                            }
                            this.allData.setResourceValue(7, i7);
                            FragmentManager supportFragmentManager112 = getSupportFragmentManager();
                            CreationWizardFighterManeuversDialog creationWizardFighterManeuversDialog4 = new CreationWizardFighterManeuversDialog();
                            creationWizardFighterManeuversDialog4.setStartingVariables(i3, 0);
                            creationWizardFighterManeuversDialog4.show(supportFragmentManager112, "fragment_edit_name");
                        } else if (i2 == 3) {
                            if (!this.allData.skillInfo.getSkill(17)) {
                                this.allData.skillInfo.setSkill(17, true);
                            } else {
                                levelingChoiceSkillsDialog(1);
                            }
                            this.allData.skillInfo.setDouble(17, true);
                        }
                    } else if (i == 6) {
                        feature2 = this.allData.classTracker.getFeature(i, 0, 0);
                        if (feature2 >= 0) {
                            addArchetypeSpellsToSpellbook(i, feature2, 4);
                        }
                    } else if (i == 9) {
                        if (i2 == 0) {
                            FragmentManager supportFragmentManager113 = getSupportFragmentManager();
                            CreationWizardLevelingChoicesDialog creationWizardLevelingChoicesDialog8 = new CreationWizardLevelingChoicesDialog();
                            creationWizardLevelingChoicesDialog8.class_code = i;
                            creationWizardLevelingChoicesDialog8.level_code = i3;
                            creationWizardLevelingChoicesDialog8.show(supportFragmentManager113, "fragment_edit_name");
                        }
                    } else if (i == 11) {
                        characterWarlockInvocation(i3);
                    }
                } else if (i == 1) {
                    if (i2 == 0) {
                        for (int skill = 0; skill < 4; skill++) {
                            this.allData.skillInfo.setHalf(skill, true);
                            this.allData.skillInfo.setRoundUp(skill, true);
                        }
                    } else if (i2 == 1) {
                        if (this.allData.featCode.contains(22)) {
                            i7 = 6;
                        } else {
                            i7 = 5;
                        }
                        this.allData.setResourceValue(7, i7);
                        FragmentManager supportFragmentManager114 = getSupportFragmentManager();
                        CreationWizardFighterManeuversDialog creationWizardFighterManeuversDialog5 = new CreationWizardFighterManeuversDialog();
                        creationWizardFighterManeuversDialog5.setStartingVariables(i3, 0);
                        creationWizardFighterManeuversDialog5.show(supportFragmentManager114, "fragment_edit_name");
                    } else if (i2 == 3) {
                        if (!this.allData.skillInfo.getSkill(17)) {
                            this.allData.skillInfo.setSkill(17, true);
                        } else {
                            levelingChoiceSkillsDialog(1);
                        }
                        this.allData.skillInfo.setDouble(17, true);
                    }
                } else if (i == 6) {
                    feature2 = this.allData.classTracker.getFeature(i, 0, 0);
                    if (feature2 >= 0) {
                        addArchetypeSpellsToSpellbook(i, feature2, 4);
                    }
                } else if (i == 9) {
                    if (i2 == 0) {
                        FragmentManager supportFragmentManager115 = getSupportFragmentManager();
                        CreationWizardLevelingChoicesDialog creationWizardLevelingChoicesDialog9 = new CreationWizardLevelingChoicesDialog();
                        creationWizardLevelingChoicesDialog9.class_code = i;
                        creationWizardLevelingChoicesDialog9.level_code = i3;
                        creationWizardLevelingChoicesDialog9.show(supportFragmentManager115, "fragment_edit_name");
                    }
                } else if (i == 11) {
                    characterWarlockInvocation(i3);
                }
            } else if (i3 == 9) {
                if (i != 0) {
                    if (i == 1) {
                        this.allData.setOffenseResourceWithRemaining(2, 6, 1);
                    } else if (i == 6) {
                        feature = this.allData.classTracker.getFeature(i, 0, 0);
                        if (feature >= 0) {
                            addArchetypeSpellsToSpellbook(i, feature, 5);
                        }
                    } else if (i == 8) {
                        if (i2 >= 0) {
                            addArchetypeSpellsToSpellbook(i, i2, 3);
                        }
                    } else if (i == 11) {
                        characterWarlockInvocation(i3);
                    }
                } else if (i == 1) {
                    this.allData.setOffenseResourceWithRemaining(2, 6, 1);
                } else if (i == 6) {
                    feature = this.allData.classTracker.getFeature(i, 0, 0);
                    if (feature >= 0) {
                        addArchetypeSpellsToSpellbook(i, feature, 5);
                    }
                } else if (i == 8) {
                    if (i2 >= 0) {
                        addArchetypeSpellsToSpellbook(i, i2, 3);
                    }
                } else if (i == 11) {
                    characterWarlockInvocation(i3);
                }
            } else if (i3 == 10) {
                if (i == 1) {
                    if (i2 == 0) {
                        FragmentManager supportFragmentManager116 = getSupportFragmentManager();
                        CreationWizardFighterStyleDialog creationWizardFighterStyleDialog3 = new CreationWizardFighterStyleDialog();
                        creationWizardFighterStyleDialog3.class_code = 1;
                        creationWizardFighterStyleDialog3.continue_wizard = false;
                        creationWizardFighterStyleDialog3.show(supportFragmentManager116, "fragment_edit_name");
                    } else if (i2 == 1) {
                        this.allData.setResourceExtra(7, 10);
                        FragmentManager supportFragmentManager117 = getSupportFragmentManager();
                        CreationWizardFighterManeuversDialog creationWizardFighterManeuversDialog6 = new CreationWizardFighterManeuversDialog();
                        creationWizardFighterManeuversDialog6.setStartingVariables(i3, 0);
                        creationWizardFighterManeuversDialog6.show(supportFragmentManager117, "fragment_edit_name");
                    }
                } else if (i == 2) {
                    characterStatIncrease();
                } else if (i == 3) {
                    if (i2 == 7) {
                        if (this.allData.spellList.getSlotsUsed(4) > 24) {
                            this.allData.spellList.removeSpell(4, this.allData.spellList.getSlotsUsed(4) - 1);
                        }
                        this.allData.spellList.addSpell(4, "Polymorph");
                    }
                } else if (i == 5) {
                    this.allData.setResourceExtra(2, 10);
                    FragmentManager supportFragmentManager118 = getSupportFragmentManager();
                    CreationWizardRogueExpertiseDialog creationWizardRogueExpertiseDialog4 = new CreationWizardRogueExpertiseDialog();
                    creationWizardRogueExpertiseDialog4.classNum = 5;
                    creationWizardRogueExpertiseDialog4.continue_wizard = false;
                    creationWizardRogueExpertiseDialog4.show(supportFragmentManager118, "fragment_edit_name");
                } else if (i == 7) {
                    this.allData.speedMiscMod += 5;
                    this.allData.saveToDB |= 32;
                } else if (i == 10) {
                    FragmentManager supportFragmentManager119 = getSupportFragmentManager();
                    CreationWizardSorcererMetamagicDialog creationWizardSorcererMetamagicDialog12 = new CreationWizardSorcererMetamagicDialog();
                    creationWizardSorcererMetamagicDialog12.setLevel(i3);
                    creationWizardSorcererMetamagicDialog12.show(supportFragmentManager119, "fragment_edit_name");
                }
            } else if (i3 == 11) {
                if (i == 7) {
                    if (i2 == 2) {
                        FragmentManager supportFragmentManager120 = getSupportFragmentManager();
                        CreationWizardMonkDisciplinesDialog creationWizardMonkDisciplinesDialog5 = new CreationWizardMonkDisciplinesDialog();
                        creationWizardMonkDisciplinesDialog5.setLevel(i3);
                        creationWizardMonkDisciplinesDialog5.show(supportFragmentManager120, "fragment_edit_name");
                    }
                } else if (i == 9) {
                    FragmentManager supportFragmentManager121 = getSupportFragmentManager();
                    CreationWizardLevelingChoicesDialog creationWizardLevelingChoicesDialog10 = new CreationWizardLevelingChoicesDialog();
                    creationWizardLevelingChoicesDialog10.class_code = i;
                    creationWizardLevelingChoicesDialog10.level_code = i3;
                    creationWizardLevelingChoicesDialog10.show(supportFragmentManager121, "fragment_edit_name");
                }
            } else if (i3 == 12) {
                if (i == 11) {
                    characterWarlockInvocation(i3);
                } else {
                    characterStatIncrease();
                }
            } else if (i3 == 13) {
                if (i == 1) {
                    this.allData.setResourceValue(6, 2);
                } else if (i == 8) {
                    addArchetypeSpellsToSpellbook(i, i2, 4);
                }
            } else if (i3 == 14) {
                if (i == 1) {
                    characterStatIncrease();
                } else if (i == 4) {
                    if (i2 == 1) {
                        FragmentManager supportFragmentManager210 = getSupportFragmentManager();
                        CreationWizardLevelingChoicesDialog creationWizardLevelingChoicesDialog11 = new CreationWizardLevelingChoicesDialog();
                        creationWizardLevelingChoicesDialog11.class_code = i;
                        creationWizardLevelingChoicesDialog11.level_code = i3;
                        creationWizardLevelingChoicesDialog11.show(supportFragmentManager210, "fragment_edit_name");
                    }
                } else if (i == 7) {
                    this.allData.speedMiscMod += 5;
                    this.allData.saveToDB |= 32;
                    for (int save = 0; save < 6; save++)
                        this.allData.abilityScores.setSave(save, true);
                } else if (i == 8) {
                    Character characterVar5 = this.allData;
                    characterVar5.setOffenseResourceWithRemaining(2, 9, characterVar5.abilityScores.getMod(5));
                }
            } else if (i3 == 15) {
                if (i == 1) {
                    if (i2 == 1) {
                        if (this.allData.featCode.contains(22)) {
                            i5 = 7;
                        } else {
                            i5 = 6;
                        }
                        this.allData.setResourceValue(7, i5);
                        FragmentManager supportFragmentManager211 = getSupportFragmentManager();
                        CreationWizardFighterManeuversDialog creationWizardFighterManeuversDialog7 = new CreationWizardFighterManeuversDialog();
                        creationWizardFighterManeuversDialog7.setStartingVariables(i3, 0);
                        creationWizardFighterManeuversDialog7.show(supportFragmentManager211, "fragment_edit_name");
                    }
                } else if (i == 2) {
                    this.allData.abilityScores.setSave(4, true);
                } else if (i == 5) {
                    this.allData.setResourceExtra(2, 12);
                } else if (i == 9) {
                    if (i2 == 0) {
                        FragmentManager supportFragmentManager212 = getSupportFragmentManager();
                        CreationWizardLevelingChoicesDialog creationWizardLevelingChoicesDialog12 = new CreationWizardLevelingChoicesDialog();
                        creationWizardLevelingChoicesDialog12.class_code = i;
                        creationWizardLevelingChoicesDialog12.level_code = i3;
                        creationWizardLevelingChoicesDialog12.show(supportFragmentManager212, "fragment_edit_name");
                    }
                } else if (i == 11) {
                    characterWarlockInvocation(i3);
                }
            } else if (i3 == 17) {
                if (i == 1) {
                    this.allData.setResourceValue(5, 2);
                    this.allData.setResourceValue(6, 3);
                }
                if (i == 7) {
                    if (i2 == 2) {
                        FragmentManager supportFragmentManager213 = getSupportFragmentManager();
                        CreationWizardMonkDisciplinesDialog creationWizardMonkDisciplinesDialog6 = new CreationWizardMonkDisciplinesDialog();
                        creationWizardMonkDisciplinesDialog6.setLevel(i3);
                        creationWizardMonkDisciplinesDialog6.show(supportFragmentManager213, "fragment_edit_name");
                    }
                } else if (i == 8) {
                    if (i2 >= 0) {
                        addArchetypeSpellsToSpellbook(i, i2, 5);
                    }
                } else if (i == 10) {
                    FragmentManager supportFragmentManager214 = getSupportFragmentManager();
                    CreationWizardSorcererMetamagicDialog creationWizardSorcererMetamagicDialog13 = new CreationWizardSorcererMetamagicDialog();
                    creationWizardSorcererMetamagicDialog13.setLevel(i3);
                    creationWizardSorcererMetamagicDialog13.show(supportFragmentManager214, "fragment_edit_name");
                }
            } else if (i3 == 18) {
                if (i == 0) {
                    this.allData.setResourceValue(3, 3);
                } else if (i != 1) {
                    if (i == 7) {
                        this.allData.speedMiscMod += 5;
                        this.allData.saveToDB |= 32;
                    } else if (i == 11) {
                        characterWarlockInvocation(i3);
                    }
                } else if (i == 7) {
                    this.allData.speedMiscMod += 5;
                    this.allData.saveToDB |= 32;
                } else if (i == 11) {
                    characterWarlockInvocation(i3);
                }
            } else if (i3 == 20) {
                if (i == 4) {
                    this.allData.abilityScores.setScore(0, this.allData.abilityScores.getScore(0) + 4);
                    this.allData.abilityScores.setScore(2, this.allData.abilityScores.getScore(2) + 4);
                }
            } else if (i3 != 4) {
                characterStatIncrease();
            } else {
                characterStatIncrease();
            }
            if (i == 2) {
                int i18 = (i3 + 1) / 2;
                this.allData.setOffenseResourceWithRemaining(2, 11, i18);
                this.allData.setResourceExtra(11, 6);
                str5 = "Sneak Attack (" + i18 + "d6)\n";
                note4 = this.allData.noteList.getNote(0);
                iIndexOf7 = note4.indexOf("Sneak Attack");
                if (iIndexOf7 > 0) {
                    iIndexOf8 = note4.indexOf('\n', iIndexOf7);
                    if (iIndexOf8 < 0) iIndexOf8 = note4.length() - 1;
                    this.allData.noteList.setNote(0, note4.substring(0, iIndexOf7) + str5 + note4.substring(iIndexOf8 + 1));
                }
            } else if (i == 4) {
                if (i3 >= 17) {
                    i12 = 6;
                } else if (i3 >= 12) {
                    i12 = 5;
                } else if (i3 >= 6) {
                    i12 = 4;
                } else if (i3 >= 3) {
                    i12 = 3;
                } else {
                    i12 = 2;
                }
                this.allData.setOffenseResourceWithRemaining(2, 1, i12);
                str4 = "Rage: " + i12;
                note3 = this.allData.noteList.getNote(0);
                iIndexOf5 = note3.indexOf("Rages: ");
                if (iIndexOf5 > 0) {
                    iIndexOf6 = note3.indexOf('\n', iIndexOf5);
                    if (iIndexOf6 < 0) iIndexOf6 = note3.length() - 1;
                    this.allData.noteList.setNote(0, note3.substring(0, iIndexOf5) + str4 + note3.substring(iIndexOf6));
                }
            } else {
                i10 = 6;
                if (i == 7) {
                    if (i3 > 1) {
                        this.allData.setOffenseResourceWithRemaining(2, 8, i3);
                    }
                    if (i3 >= 17) {
                        i10 = 10;
                    } else if (i3 >= 11) {
                        i10 = 8;
                    } else if (i3 < 5) {
                        i10 = 4;
                    }
                    for (int weaponIndex = 0; weaponIndex < this.allData.weaponList.weaponCount; weaponIndex++) {
                        if (this.allData.weaponList.getWeaponName(weaponIndex).toLowerCase().contains("unarmed")) {
                            this.allData.weaponList.setWeaponDieSize(weaponIndex, i10);
                        } else if (!this.allData.weaponList.getWeaponName(weaponIndex).toLowerCase().contains("shortsword")) {
                            this.allData.weaponList.setWeaponDieSize(weaponIndex, i10);
                        } else {
                            this.allData.weaponList.setWeaponDieSize(weaponIndex, i10);
                        }
                    }
                } else if (i == 8) {
                    int i19 = i3 * 5;
                    this.allData.setOffenseResourceWithRemaining(2, 10, i19);
                    str3 = "healing power (" + i19 + ")";
                    note2 = this.allData.noteList.getNote(0);
                    iIndexOf3 = note2.indexOf("healing power (");
                    if (iIndexOf3 > 0) {
                        iIndexOf4 = note2.indexOf('\n', iIndexOf3);
                        if (iIndexOf4 < 0) iIndexOf4 = note2.length() - 1;
                        this.allData.noteList.setNote(0, note2.substring(0, iIndexOf3) + str3 + note2.substring(iIndexOf4 + 1));
                    }
                } else if (i == 10) {
                    if (i3 > 1) {
                        this.allData.setOffenseResourceWithRemaining(2, 12, i3);
                    }
                    if (i3 > 2) {
                        str2 = "You have a max of " + i3;
                        note = this.allData.noteList.getNote(0);
                        iIndexOf = note.indexOf("You have a max of ");
                        if (iIndexOf > 0) {
                            iIndexOf2 = note.indexOf('\n', iIndexOf);
                            if (iIndexOf2 < 0) iIndexOf2 = note.length();
                            this.allData.noteList.setNote(0, note.substring(0, iIndexOf) + str2 + note.substring(iIndexOf2));
                        }
                    }
                }
            }
            if (this.allData.raceCode == 4) {
                characterDragonbornUpdate();
            }
            this.allData.maxHealth += i4 + this.allData.abilityScores.getMod(2);
            Character characterVar6 = this.allData;
            characterVar6.currentHealth = characterVar6.maxHealth;
            this.allData.noteList.appendNote(0, str);
            this.allData.noteList.setNote(7, levelString2);
            this.allData.noteList.setNote(16, levelString2);
            this.allData.saveToDB |= 66;
            if (i == 11) {
                characterWarlockReplaceInvocation(i3);
            }
        }
        updateAllFragments();
    }

    public void characterArchetypeCheck(int i) {
        updateAllFragments();
        int archetype = this.allData.classTracker.getArchetype(i);
        if (i == 1 && archetype == 1) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            CreationWizardFighterManeuversDialog creationWizardFighterManeuversDialog = new CreationWizardFighterManeuversDialog();
            creationWizardFighterManeuversDialog.setStartingVariables(3, 0);
            creationWizardFighterManeuversDialog.show(supportFragmentManager, "fragment_edit_name");
            return;
        }
        if (i == 4 && archetype == 1) {
            FragmentManager supportFragmentManager2 = getSupportFragmentManager();
            CreationWizardLevelingChoicesDialog creationWizardLevelingChoicesDialog = new CreationWizardLevelingChoicesDialog();
            creationWizardLevelingChoicesDialog.class_code = i;
            creationWizardLevelingChoicesDialog.level_code = 3;
            creationWizardLevelingChoicesDialog.show(supportFragmentManager2, "fragment_edit_name");
            return;
        }
        if (i == 5) {
            if (archetype == 0) {
                FragmentManager supportFragmentManager3 = getSupportFragmentManager();
                CreationWizardSkillsDialog creationWizardSkillsDialog = new CreationWizardSkillsDialog();
                creationWizardSkillsDialog.bonus = 3;
                creationWizardSkillsDialog.exitCode = 2;
                creationWizardSkillsDialog.show(supportFragmentManager3, "fragment_edit_name");
                return;
            }
            characterBardExpertise();
            return;
        }
        if (i == 7 && archetype == 2) {
            FragmentManager supportFragmentManager4 = getSupportFragmentManager();
            CreationWizardMonkDisciplinesDialog creationWizardMonkDisciplinesDialog = new CreationWizardMonkDisciplinesDialog();
            creationWizardMonkDisciplinesDialog.setLevel(3);
            creationWizardMonkDisciplinesDialog.show(supportFragmentManager4, "fragment_edit_name");
            return;
        }
        if (i == 9 && archetype == 0) {
            FragmentManager supportFragmentManager5 = getSupportFragmentManager();
            CreationWizardLevelingChoicesDialog creationWizardLevelingChoicesDialog2 = new CreationWizardLevelingChoicesDialog();
            creationWizardLevelingChoicesDialog2.class_code = i;
            creationWizardLevelingChoicesDialog2.level_code = 3;
            creationWizardLevelingChoicesDialog2.show(supportFragmentManager5, "fragment_edit_name");
        }
    }

    public void levelingChoiceSkillsDialog(int i) {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        CreationWizardSkillsDialog creationWizardSkillsDialog = new CreationWizardSkillsDialog();
        if (i == 1) {
            creationWizardSkillsDialog.bonus = 1;
            creationWizardSkillsDialog.exitCode = 7;
        } else if (i == 4) {
            creationWizardSkillsDialog.bonus = 2;
            creationWizardSkillsDialog.exitCode = 8;
        }
        creationWizardSkillsDialog.show(supportFragmentManager, "fragment_edit_name");
    }

    public void characterBardExpertise() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        CreationWizardRogueExpertiseDialog creationWizardRogueExpertiseDialog = new CreationWizardRogueExpertiseDialog();
        creationWizardRogueExpertiseDialog.classNum = 5;
        creationWizardRogueExpertiseDialog.continue_wizard = false;
        creationWizardRogueExpertiseDialog.show(supportFragmentManager, "fragment_edit_name");
    }

    public void characterWarlockReplaceInvocation(int i) {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        CreationWizardWarlockReplaceInvocationDialog creationWizardWarlockReplaceInvocationDialog = new CreationWizardWarlockReplaceInvocationDialog();
        creationWizardWarlockReplaceInvocationDialog.warlockLevel = i;
        creationWizardWarlockReplaceInvocationDialog.show(supportFragmentManager, "fragment_edit_name");
    }

    public void characterWarlockInvocation(int i) {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        CreationWizardWarlockInvocationsDialog creationWizardWarlockInvocationsDialog = new CreationWizardWarlockInvocationsDialog();
        creationWizardWarlockInvocationsDialog.setLevel(i);
        creationWizardWarlockInvocationsDialog.show(supportFragmentManager, "fragment_edit_name");
    }

    public void characterFeatManeuver() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        CreationWizardFighterManeuversDialog creationWizardFighterManeuversDialog = new CreationWizardFighterManeuversDialog();
        creationWizardFighterManeuversDialog.setStartingVariables(this.allData.classTracker.getClassLevel(1), 1);
        creationWizardFighterManeuversDialog.show(supportFragmentManager, "fragment_edit_name");
    }

    public void characterFeatSkills() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        CreationWizardSkillsDialog creationWizardSkillsDialog = new CreationWizardSkillsDialog();
        creationWizardSkillsDialog.bonus = 3;
        creationWizardSkillsDialog.exitCode = 4;
        creationWizardSkillsDialog.show(supportFragmentManager, "fragment_edit_name");
    }

    public void characterChooseFeat() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        CreationWizardFeatsDialog creationWizardFeatsDialog = new CreationWizardFeatsDialog();
        creationWizardFeatsDialog.endCode = 0;
        creationWizardFeatsDialog.show(supportFragmentManager, "fragment_edit_name");
    }

    public void characterMulticlassProficiencies(int i) {
        boolean z = i != 3 && i != 4 && i != 7 && i != 10;
        boolean z2 = i == 0 || i == 1 || i == 6 || i == 8 || i == 9;
        boolean z3 = i == 1 || i == 4 || i == 6 || i == 8 || i == 9;
        boolean z4 = i == 1 || i == 4 || i == 7 || i == 8 || i == 9 || i == 11;
        boolean z5 = i == 1 || i == 4 || i == 8 || i == 9;
        boolean z6 = i == 7;
        if (z && this.allData.noteList.noteDoesNotContain(1, "Light Armor")) {
            this.allData.noteList.appendNote(1, "Light Armor\n");
        }
        if (z2 && this.allData.noteList.noteDoesNotContain(1, "Medium Armor")) {
            this.allData.noteList.appendNote(1, "Medium Armor\n");
        }
        if (z3 && this.allData.noteList.noteDoesNotContain(1, "Shields")) {
            this.allData.noteList.appendNote(1, "Shields\n");
        }
        if (z4 && this.allData.noteList.noteDoesNotContain(2, "Simple Weapons")) {
            this.allData.noteList.appendNote(2, "Simple Weapons\n");
        }
        if (z5 && this.allData.noteList.noteDoesNotContain(2, "Martial Weapons")) {
            this.allData.noteList.appendNote(2, "Martial Weapons\n");
        }
        if (z6 && this.allData.noteList.noteDoesNotContain(2, "Martial Weapons") && this.allData.noteList.noteDoesNotContain(2, "Shortswords")) {
            this.allData.noteList.appendNote(2, "Shortswords\n");
        }
        if (i == 2 && this.allData.noteList.noteDoesNotContain(3, "Thieves'")) {
            this.allData.noteList.appendNote(3, "Thieves' Tools\n");
        } else if (i == 5) {
            this.allData.noteList.appendNote(3, "Any musical instrument\n");
        }
    }

    public void addArchetypeSpellsToSpellbook(int i, int i2, int i3) {
        int i4;
        Resources resources = getResources();
        if (i == 0) {
            if (i3 == 1) {
                i4 = R.array.cleric_domain_spells_1st;
            } else if (i3 == 2) {
                i4 = R.array.cleric_domain_spells_2nd;
            } else if (i3 == 3) {
                i4 = R.array.cleric_domain_spells_3rd;
            } else if (i3 == 4) {
                i4 = R.array.cleric_domain_spells_4th;
            } else if (i3 == 5) {
                i4 = R.array.cleric_domain_spells_5th;
            } else {
                i4 = 0;
            }
        } else if (i == 6) {
            if (i3 == 2) {
                i4 = R.array.druid_circle_spells_2nd;
            } else if (i3 == 3) {
                i4 = R.array.druid_circle_spells_3rd;
            } else if (i3 == 4) {
                i4 = R.array.druid_circle_spells_4th;
            } else if (i3 == 5) {
                i4 = R.array.druid_circle_spells_5th;
            } else {
                i4 = 0;
            }
        } else if (i != 8) {
            i4 = 0;
        } else if (i3 == 1) {
            i4 = R.array.paladin_oath_spells_1st;
        } else if (i3 == 2) {
            i4 = R.array.paladin_oath_spells_2nd;
        } else if (i3 == 3) {
            i4 = R.array.paladin_oath_spells_3rd;
        } else if (i3 == 4) {
            i4 = R.array.paladin_oath_spells_4th;
        } else if (i3 == 5) {
            i4 = R.array.paladin_oath_spells_5th;
        } else {
            i4 = 0;
        }
        if (i4 != 0) {
            if (this.allData.spellList.getSlotsUsed(i3) > 24) {
                this.allData.spellList.removeSpell(i3, 24);
            }
            if (this.allData.spellList.getSlotsUsed(i3) > 23) {
                this.allData.spellList.removeSpell(i3, 23);
            }
            int i5 = i2 * 2;
            this.allData.spellList.addSpell(i3, resources.getStringArray(i4)[i5]);
            this.allData.spellList.addSpell(i3, resources.getStringArray(i4)[i5 + 1]);
        }
    }

    public void setCasterLevel() {
        int i;
        char c;
        int i2;
        int[] iArr = new int[9];
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        iArr[3] = 0;
        iArr[4] = 0;
        iArr[5] = 0;
        int i3 = 6;
        iArr[6] = 0;
        iArr[7] = 0;
        int i4 = 8;
        iArr[8] = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        boolean z = false;
        int i8 = 0;
        int i9 = 0;
        while (i6 < this.allData.classTracker.totalClasses) {
            int i10 = this.allData.classTracker.getClass(i6);
            int classLevel = this.allData.classTracker.getClassLevel(i10);
            if (classLevel > 0) {
                int archetype = this.allData.classTracker.getArchetype(i10);
                if (i10 == 0 || i10 == 3 || i10 == 5 || i10 == i3 || i10 == 10) {
                    i6 = i6;
                    c = 2;
                    i7++;
                    i5 += classLevel;
                    i8 += classLevel;
                    i9 = 0;
                } else if (i10 == i4 || i10 == 9) {
                    i6 = i6;
                    c = 2;
                    i7++;
                    i5 += classLevel;
                    i8 += classLevel / 2;
                    i9 = 1;
                } else {
                    if (i10 == 1) {
                        i2 = 2;
                        if (archetype != 2) {
                        }
                        i7++;
                        i5 += classLevel;
                        i8 += classLevel / 3;
                        i9 = 2;
                        c = 2;
                    } else {
                        i2 = 2;
                    }
                    if (i10 == i2 && archetype == i2) {
                        i7++;
                        i5 += classLevel;
                        i8 += classLevel / 3;
                        i9 = 2;
                        c = 2;
                    } else if (i10 == 11) {
                        i7++;
                        i5 += classLevel;
                        c = 2;
                        i6 = i6;
                        int iFloor = (int) Math.floor((classLevel + 1) / 2);
                        if (iFloor > 5) {
                            for (int i11 = 6; i11 < 10; i11++) {
                                if (iFloor >= i11) {
                                    iArr[i11 - 1] = -1;
                                }
                            }
                            iFloor = 5;
                        }
                        int i12 = 1;
                        if (classLevel != 1) {
                            i12 = (classLevel <= 1 || classLevel >= 11) ? (classLevel < 11 || classLevel >= 17) ? 4 : 3 : 2;
                        }
                        for (int i13 = 1; i13 < 5; i13++) {
                            if (iFloor > i13) {
                                iArr[i13 - 1] = -1;
                            }
                        }
                        iArr[iFloor - 1] = i12;
                        i9 = 3;
                        z = true;
                    } else {
                        c = 2;
                    }
                }
            } else {
                c = 2;
            }
            i6++;
            i3 = 6;
            i4 = 8;
        }
        if (i7 == 0) {
            i = 1;
        } else {
            i = 1;
            if (i7 == 1) {
                if (this.allData.spellList.getCasterLevel() <= 0) {
                    this.allData.spellList.setSpellProgression(i9);
                }
                this.allData.spellList.setCasterLevel(i5);
                if (z) {
                    this.allData.spellList.setAllCustomSlots(iArr);
                }
            } else if (!z) {
                this.allData.spellList.setCasterLevel(i8);
                this.allData.spellList.setSpellProgression(0);
            } else {
                this.allData.spellList.setSpellProgression(3);
                for (int i14 = 0; i14 < 9; i14++) {
                    int i15 = i8 > 0 ? this.spellsPerLevel[i14 + 1][i8 - 1] : 0;
                    int i16 = iArr[i14];
                    if (i16 < 0 && i15 == 0) {
                        i15 = i16;
                    } else if (i16 > 0) {
                        i15 += i16;
                    }
                    this.allData.spellList.setCustomSlots(i14, i15);
                }
            }
        }
        for (int i17 = i; i17 < 10; i17++) {
            resetRemainingSlots(i17);
        }
    }

    public void characterStatIncrease() {
        new IncreaseAbilityScoresDialog().show(getSupportFragmentManager(), "fragment_edit_name");
    }

    public void characterAddWeapon(int i, String str, int i2) {
        String str2;
        String str3;
        int i3;
        int i4 = 1;
        if (str == "Dagger" || str == "Dart") {
            i3 = 4;
            str3 = "20/60";
            i4 = 1;
            i4 = 1;
        } else {
            i4 = 2;
            if (str == "Greataxe") {
                i3 = 12;
                str3 = "5 feet";
                i4 = 2;
            } else {
                if (str == "Greatsword") {
                    i4 = 2;
                } else {
                    if (str == "Handaxe") {
                        str3 = "20/60";
                    } else {
                        if (str == "Javelin") {
                            str2 = "30/120";
                        } else {
                            str2 = "80/320";
                            if (str == "Light Crossbow") {
                                str3 = str2;
                                i4 = 1;
                                i4 = 1;
                                i3 = 8;
                            } else if (str == "Longbow") {
                                str2 = "150/600";
                                str3 = str2;
                                i4 = 1;
                                i4 = 1;
                                i3 = 8;
                            } else if (str == "Longsword") {
                                i4 = 2;
                                str3 = "5 feet";
                                i3 = 8;
                            } else if (str == "Mace") {
                                str3 = "5 feet";
                                i3 = 6;
                                i4 = 0;
                            } else if (str == "Monk Unarmed Strike") {
                                i3 = 4;
                                str3 = "5 feet";
                                i4 = 0;
                            } else if (str == "Quarterstaff") {
                                str3 = "5 feet";
                                i3 = 6;
                                i4 = 0;
                            } else if (str == "Rapier") {
                                i4 = 1;
                                i4 = 1;
                                str3 = "5 feet";
                                i3 = 8;
                            } else if (str == "Scimitar") {
                                str3 = "5 feet";
                            } else if (str != "Shortbow") {
                                if (str == "Shortsword") {
                                    i4 = 1;
                                    i4 = 1;
                                } else {
                                    i4 = 1;
                                    str3 = "5 feet";
                                    i3 = 6;
                                    i4 = 0;
                                    i4 = 0;
                                }
                            }
                        }
                        str3 = str2;
                        i4 = 1;
                        i4 = 1;
                        i3 = 6;
                    }
                    i3 = 6;
                }
                str3 = "5 feet";
                i3 = 6;
            }
            i4 = 1;
        }
        if (i4 != 0) {
            this.allData.weaponList.addWeapon(str, str3, i4, i2, i4, i3);
        }
    }

    public void updateStatBoostHealth(boolean[] zArr) {
        if (zArr[0]) {
            this.allData.maxHealth += this.allData.classTracker.totalLevel;
            Character characterVar = this.allData;
            characterVar.currentHealth = characterVar.maxHealth;
            this.allData.saveToDB |= 2;
            if (this.allData.raceCode == 4) {
                characterDragonbornUpdate();
            }
        }
        if (zArr[1]) {
            if (this.allData.getResourceValue(2) >= 0) {
                Character characterVar2 = this.allData;
                characterVar2.setResourceValue(2, characterVar2.abilityScores.getMod(5));
            }
            if (this.allData.getResourceValue(9) >= 0) {
                Character characterVar3 = this.allData;
                characterVar3.setResourceValue(9, characterVar3.abilityScores.getMod(5));
            }
        }
        updateAllFragments();
    }

    public void characterDragonbornUpdate() {
        boolean z;
        int iIndexOf;
        int iIndexOf2;
        boolean z2 = true;
        String str = "(once between rests), dealing " + (((this.allData.classTracker.totalLevel - 1) / 5) + 2);
        String str2 = "save for half damage (DC " + (this.allData.proficiencyBonus + 8 + this.allData.abilityScores.getMod(2));
        String note = this.allData.noteList.getNote(0);
        int iIndexOf3 = note.indexOf("You can breathe a ");
        if (iIndexOf3 > 0) {
            int iIndexOf4 = note.indexOf("(once between rests), dealing ", iIndexOf3);
            if (iIndexOf4 <= 0 || (iIndexOf2 = note.indexOf("d6 ", iIndexOf4)) <= 0) {
                z = false;
            } else {
                note = note.substring(0, iIndexOf4) + str + note.substring(iIndexOf2);
                z = true;
            }
            int iIndexOf5 = note.indexOf("save for half damage (DC ", iIndexOf4);
            if (iIndexOf5 <= 0 || (iIndexOf = note.indexOf("). DC = 8 + Con mod + prof", iIndexOf5)) <= 0) {
                z2 = z;
            } else {
                note = note.substring(0, iIndexOf5) + str2 + note.substring(iIndexOf);
            }
            if (z2) {
                this.allData.noteList.setNote(0, note);
            }
        }
    }

    public List<String> getCharacterNames() {
        String str;
        List<String> characterNames = this.dbTools.getCharacterNames();
        for (int i = 0; i < characterNames.size(); i++) {
            try {
                str = characterNames.get(i).split("⊠")[15] + ", " + characterNames.get(i).split("⊠")[16];
            } catch (Exception unused) {
                str = " , ";
            }
            characterNames.set(i, str);
        }
        if (characterNames.size() > this.allData.characterNumber) {
            characterNames.set(this.allData.characterNumber, this.allData.noteList.getNote(15) + ", " + this.allData.noteList.getNote(16));
        }
        return characterNames;
    }

    public List<BackupStub> getBackupInfo() {
        List<BackupStub> backup = dbTools.getBackupListInfo();
        Collections.reverse(backup);
        return backup;
    }

    public ArrayList<String> getBackupNames(List<BackupStub> list) {
        String date;
        String str;
        ArrayList<String> arrayList = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            String str2 = list.get(i).getName();
            try {
                str = str2.split("⊠")[15] + ", " + str2.split("⊠")[16];
                date = getDate(Timestamp.valueOf(list.get(i).getTime()));
            } catch (Exception unused) {
                date = "";
                str = " , ";
            }
            arrayList.add(date + " " + str);
        }
        return arrayList;
    }

    public void deleteCharacterEntry(int characterNumber) {
        if (this.allData.characterNumber != characterNumber) {
            saveCharacterDataToDB();
        }
        int newCharNum = characterNumber + 1;
        this.dbTools.deleteCharacter(newCharNum);
        this.dbTools.changeCharacterNumber(newCharNum);
        this.allData.totalCharacters--;
        this.waitForInput = true;
        if (this.allData.totalCharacters == 0) {
            this.allData.characterNumber = 0;
            this.allData.totalCharacters = 1;
            initializeCharacter();
            setUpNewDB();
            characterWizardAsk();
        } else if (this.allData.characterNumber == characterNumber) {
            this.allData.characterNumber = 0;
            updateCharacterData(this.allData.characterNumber + 1);
        } else if (this.allData.characterNumber > characterNumber) {
            this.allData.characterNumber--;
        }
        updateAllFragments();
        updatePages();
    }

    public void askToDelete(int i, String str, DialogInterface.OnDismissListener onDismissListener) {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        DeleteCharacterDialog deleteCharacterDialog = new DeleteCharacterDialog();
        deleteCharacterDialog.characterNumber = i;
        deleteCharacterDialog.characterName = str;
        deleteCharacterDialog.backup = false;
        deleteCharacterDialog.dismissListener = onDismissListener;
        deleteCharacterDialog.show(supportFragmentManager, "fragment_edit_name");
    }

    public void askToDeleteBackup(
        final int characterNumber,
        final String characterName,
        final DialogInterface.OnDismissListener onDismissListener
    ) {
        DeleteCharacterDialog dialog = new DeleteCharacterDialog();
        dialog.characterNumber = characterNumber;
        dialog.characterName = characterName;
        dialog.backup = true;
        dialog.dismissListener = onDismissListener;
        dialog.show(getSupportFragmentManager(), "fragment_edit_name");
    }

    public void openPlayStoreReview() {
        try {
            Uri uri = Uri.parse("market://details?id=" + getPackageName());
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setData(uri);
            startActivity(intent);
        } catch (Exception e) {
            Log.w("", e);
        }
    }

    public void openPlayStoreSecondEdition() {
        try {
            Uri uri = Uri.parse("market://details?id=com.wgkammerer.second_character_sheet");
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setData(uri);
            startActivity(intent);
        } catch (Exception e) {
            Log.w("", e);
        }
    }

    public void askToLoadBackup(int i, String str, DialogInterface.OnDismissListener onDismissListener) {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        LoadBackupDialog loadBackupDialog = new LoadBackupDialog();
        loadBackupDialog.characterNumber = i;
        loadBackupDialog.characterName = str;
        loadBackupDialog.dismissListener = onDismissListener;
        loadBackupDialog.show(supportFragmentManager, "fragment_edit_name");
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main, menu);
        menu.getItem(1).setVisible(this.hideActionBar);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == R.id.action_settings) {
            new CharacterSettingsDialog().show(getSupportFragmentManager(), "fragment_edit_name");
            return true;
        }
        if (itemId == R.id.action_new) {
            createNewCharacter(true);
            return true;
        }
        if (itemId == R.id.action_character) {
            new CharacterSelectDialog().show(getSupportFragmentManager(), "fragment_edit_name");
            return true;
        }
        if (itemId == R.id.action_delete) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            DeleteCharacterDialog deleteCharacterDialog = new DeleteCharacterDialog();
            deleteCharacterDialog.characterNumber = this.allData.characterNumber;
            deleteCharacterDialog.characterName = this.allData.noteList.getNote(15) + ", " + this.allData.noteList.getNote(16);
            deleteCharacterDialog.show(supportFragmentManager, "fragment_edit_name");
            return true;
        }
        if (itemId == R.id.action_level) {
            if (!this.customManager.initialized) {
                initializeManagerData();
            }
            this.customManager.showCustomLevelUpDialog();
            return true;
        }
        if (itemId == R.id.action_rest) {
            new RestDialog().show(getSupportFragmentManager(), "fragment_edit_name");
            return true;
        }
        if (itemId == R.id.action_export) {
            new Import_Export_Dialog().show(getSupportFragmentManager(), "fragment_edit_name");
            return true;
        }
        if (itemId == R.id.action_restore) {
            new BackupSelectDialog().show(getSupportFragmentManager(), "fragment_edit_name");
            return true;
        }
        if (itemId == R.id.action_custom) {
            CustomManager customManager = this.customManager;
            if (customManager != null) {
                customManager.showCustomControlDialog();
            }
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    public void updateAllFragments() {
        DefenseFragment defenseFragment = this.defense_fragment;
        if (defenseFragment != null && defenseFragment.isVisible()) {
            updateDefenseFragment(true);
        }
        SkillsFragment skillsFragment = this.skills_fragment;
        if (skillsFragment != null && skillsFragment.isVisible()) {
            updateSkillsFragment(true);
        }
        OffenseFragment offenseFragment = this.offense_fragment;
        if (offenseFragment != null && offenseFragment.isVisible()) {
            updateOffenseFragment(true);
        }
        SpellsFragment spellsFragment = this.spells_fragment;
        if (spellsFragment != null && spellsFragment.isVisible()) {
            updateSpellsFragment();
        }
        NotesFragment notesFragment = this.notes_fragment;
        if (notesFragment == null || !notesFragment.isVisible()) {
            return;
        }
        this.notes_fragment.updateNotes(this.allData.noteList.getAllNotes());
        this.notes_fragment.updateCurrency(this.allData.noteList.getAllResources());
        this.notes_fragment.updateExperience(this.allData.noteList.getResource(5));
    }

    public void updateWrapPagesScroll(int i, int i2) {
        if (i == 3) {
            Fragment fragment = this.wrap_fragments[0];
            if (fragment != null && fragment.isVisible()) {
                ArrayList<FragmentTracker> arrayList = this.fragmentLayout;
                if (arrayList.get(arrayList.size() - 1).fragment_number == i) {
                    ((SpellsFragment) this.wrap_fragments[0]).spells_scrollView.scrollTo(0, i2);
                }
            }
            Fragment fragment2 = this.wrap_fragments[1];
            if (fragment2 != null && fragment2.isVisible() && this.fragmentLayout.get(0).fragment_number == i) {
                ((SpellsFragment) this.wrap_fragments[1]).spells_scrollView.scrollTo(0, i2);
                return;
            }
            return;
        }
        if (i == 4) {
            Fragment fragment3 = this.wrap_fragments[0];
            if (fragment3 != null && fragment3.isVisible()) {
                ArrayList<FragmentTracker> arrayList2 = this.fragmentLayout;
                if (arrayList2.get(arrayList2.size() - 1).fragment_number == i) {
                    ((NotesFragment) this.wrap_fragments[0]).notes_scrollView.scrollTo(0, i2);
                }
            }
            Fragment fragment4 = this.wrap_fragments[1];
            if (fragment4 != null && fragment4.isVisible() && this.fragmentLayout.get(0).fragment_number == i) {
                ((NotesFragment) this.wrap_fragments[1]).notes_scrollView.scrollTo(0, i2);
            }
        }
    }

    public void updateWrapSpellButtons(int i, int i2) {
        Fragment fragment = this.wrap_fragments[0];
        if (fragment != null && fragment.isVisible()) {
            ArrayList<FragmentTracker> arrayList = this.fragmentLayout;
            if (arrayList.get(arrayList.size() - 1).fragment_number == 3) {
                ((SpellsFragment) this.wrap_fragments[0]).toggleLevelButtons(i, i2);
            }
        }
        Fragment fragment2 = this.wrap_fragments[1];
        if (fragment2 != null && fragment2.isVisible() && this.fragmentLayout.get(0).fragment_number == 3) {
            ((SpellsFragment) this.wrap_fragments[1]).toggleLevelButtons(i, i2);
        }
    }

    public void setPages() {
        ArrayList<FragmentTracker> arrayList = new ArrayList<>(5);
        int i = 0;
        for (int i2 = 0; i2 < 5; i2++) {
            for (int i3 = 0; i3 < 5; i3++) {
                if (this.allData.pagePosition[i3] == i2 + 1) {
                    arrayList.add(new FragmentTracker(i3));
                }
            }
        }
        if (arrayList.isEmpty()) {
            while (i < 5) {
                int i4 = i + 1;
                this.allData.pagePosition[i] = i4;
                i = i4;
            }
            setPages();
        }
        this.fragmentLayout = arrayList;
    }

    public void updatePages() {
        setPages();
        try {
            this.mPagerAdapter.notifyDataSetChanged();
        } catch (Exception e) {
            Log.w("", e);
        }
        this.waitForInput = false;
        updateAllFragments();
    }

    private void updateCharacterData(int i) {
        HashMap<String, String> dataInfo = this.dbTools.getDataInfo(Integer.toString(i));
        this.allData.initMiscMod = safeParseInt(dataInfo.get("initMiscMod"));
        this.allData.improvedInitiative = safeParseInt(dataInfo.get("improvedInitiative"));
        this.allData.currentHealth = safeParseInt(dataInfo.get("currentHealth"));
        this.allData.maxHealth = safeParseInt(dataInfo.get("maxHealth"));
        this.allData.currentTempHP = safeParseInt(dataInfo.get("currentTempHP"));
        this.allData.armorBonus = safeParseInt(dataInfo.get("armorBonus"));
        this.allData.shieldBonus = safeParseInt(dataInfo.get("shieldBonus"));
        this.allData.miscArmorBonus = safeParseInt(dataInfo.get("miscArmorBonus"));
        this.allData.maxDex = safeParseInt(dataInfo.get("maxDex"));
        this.allData.proficiencyBonus = safeParseInt(dataInfo.get("proficiencyBonus"));
        this.allData.miscSpellAttackBonus = safeParseInt(dataInfo.get("miscSpellAttackBonus"));
        this.allData.miscSpellDCBonus = safeParseInt(dataInfo.get("miscSpellDCBonus"));
        this.allData.castingStatCode = safeParseInt(dataInfo.get("castingStatCode"));
        this.allData.offenseAbilityDisplay = safeParseInt(dataInfo.get("offenseAbilityDisplay"));
        this.allData.deathSaveSuccesses = safeParseInt(dataInfo.get("deathSaveSuccesses"));
        this.allData.deathSaveFailures = safeParseInt(dataInfo.get("deathSaveFailures"));
        this.allData.showDeathSaves = fullParseBoolean(dataInfo.get("showDeathSaves"));
        this.allData.baseSpeed = safeParseInt(dataInfo.get("baseSpeed"));
        this.allData.speedMiscMod = safeParseInt(dataInfo.get("speedMiscMod"));
        this.allData.movementMode = dataInfo.get("movementMode");
        this.allData.raceCode = safeParseInt(dataInfo.get("raceCode"));
        this.allData.subraceCode = safeParseInt(dataInfo.get("subraceCode"));
        this.allData.backgroundCode = safeParseInt(dataInfo.get("backgroundCode"));
        for (int i2 = 0; i2 < 5; i2++) {
            this.allData.pagePosition[i2] = safeParseInt(dataInfo.get("pagePosition" + i2));
        }
        this.allData.unarmoredDefense = safeParseInt(dataInfo.get("unarmoredDefense"));
        this.allData.updateFeatCodesAndCustomData(dataInfo.get("featCode"));
        this.allData.classTracker = new MulticlassData(dataInfo.get("multiclassFeatures"));
        this.allData.weaponList = new AttackPane(dataInfo.get("weaponList"));
        this.allData.abilityScores = new CharacterStats(dataInfo.get("abilityScores"));
        this.allData.skillInfo = new CharacterSkills(dataInfo.get("skillInfo"));
        this.allData.spellList = new CharacterSpells(dataInfo.get("spellList"));
        this.allData.noteList = new CharacterNotes(dataInfo.get("noteList"));
        this.allData.hitDiceList = new CharacterHitDice(dataInfo.get("hitDiceList"));
        this.allData.classResource = new CharacterResources(dataInfo.get("classResource"));
        this.allData.transferResourcesToCustomData();
        if (this.customManager != null && this.allData.customData.hasNoRace() && this.allData.raceCode >= 0) {
            this.customManager.updateCharacterToUseCustomData();
        }
        this.allData.saveToDB = 0;
    }

    private void setUpNewDB() {
        HashMap<String, String> map = new HashMap<>();
        map.put("dataId", Integer.toString(this.allData.characterNumber + 1));
        map.put("initMiscMod", Integer.toString(this.allData.initMiscMod));
        map.put("improvedInitiative", Integer.toString(this.allData.improvedInitiative));
        map.put("currentHealth", Integer.toString(this.allData.currentHealth));
        map.put("maxHealth", Integer.toString(this.allData.maxHealth));
        map.put("currentTempHP", Integer.toString(this.allData.currentTempHP));
        map.put("armorBonus", Integer.toString(this.allData.armorBonus));
        map.put("shieldBonus", Integer.toString(this.allData.shieldBonus));
        map.put("miscArmorBonus", Integer.toString(this.allData.miscArmorBonus));
        map.put("maxDex", Integer.toString(this.allData.maxDex));
        map.put("proficiencyBonus", Integer.toString(this.allData.proficiencyBonus));
        map.put("miscSpellAttackBonus", Integer.toString(this.allData.miscSpellAttackBonus));
        map.put("miscSpellDCBonus", Integer.toString(this.allData.miscSpellDCBonus));
        map.put("castingStatCode", Integer.toString(this.allData.castingStatCode));
        map.put("offenseAbilityDisplay", Integer.toString(this.allData.offenseAbilityDisplay));
        map.put("deathSaveSuccesses", Integer.toString(this.allData.deathSaveSuccesses));
        map.put("deathSaveFailures", Integer.toString(this.allData.deathSaveFailures));
        map.put("showDeathSaves", Boolean.toString(this.allData.showDeathSaves));
        map.put("baseSpeed", Integer.toString(this.allData.baseSpeed));
        map.put("speedMiscMod", Integer.toString(this.allData.speedMiscMod));
        map.put("movementMode", this.allData.movementMode);
        map.put("raceCode", Integer.toString(this.allData.raceCode));
        map.put("subraceCode", Integer.toString(this.allData.subraceCode));
        map.put("backgroundCode", Integer.toString(this.allData.backgroundCode));
        for (int i = 0; i < 5; i++) {
            map.put("pagePosition" + i, Integer.toString(this.allData.pagePosition[i]));
        }
        map.put("unarmoredDefense", Integer.toString(this.allData.unarmoredDefense));
        map.put("featCode", this.allData.printFeatCodeAndCustomData(true));
        map.put("multiclassFeatures", this.allData.classTracker.print(true));
        map.put("weaponList", this.allData.weaponList.print(true));
        map.put("abilityScores", this.allData.abilityScores.print(true));
        map.put("skillInfo", this.allData.skillInfo.print(true));
        map.put("spellList", this.allData.spellList.print(true));
        map.put("noteList", this.allData.noteList.print(true));
        map.put("hitDiceList", this.allData.hitDiceList.print(true));
        map.put("classResource", this.allData.classResource.print(true));
        this.dbTools.insertData(map);
        this.allData.saveToDB = 0;
    }

    private void saveCharacterDataToDB() {
        HashMap<String, String> map = new HashMap<>();
        map.put("dataId", Integer.toString(this.allData.characterNumber + 1));
        map.put("initMiscMod", Integer.toString(this.allData.initMiscMod));
        map.put("improvedInitiative", Integer.toString(this.allData.improvedInitiative));
        map.put("currentHealth", Integer.toString(this.allData.currentHealth));
        map.put("maxHealth", Integer.toString(this.allData.maxHealth));
        map.put("currentTempHP", Integer.toString(this.allData.currentTempHP));
        map.put("armorBonus", Integer.toString(this.allData.armorBonus));
        map.put("shieldBonus", Integer.toString(this.allData.shieldBonus));
        map.put("miscArmorBonus", Integer.toString(this.allData.miscArmorBonus));
        map.put("maxDex", Integer.toString(this.allData.maxDex));
        map.put("unarmoredDefense", Integer.toString(this.allData.unarmoredDefense));
        map.put("miscSpellAttackBonus", Integer.toString(this.allData.miscSpellAttackBonus));
        map.put("miscSpellDCBonus", Integer.toString(this.allData.miscSpellDCBonus));
        map.put("castingStatCode", Integer.toString(this.allData.castingStatCode));
        map.put("offenseAbilityDisplay", Integer.toString(this.allData.offenseAbilityDisplay));
        map.put("deathSaveSuccesses", Integer.toString(this.allData.deathSaveSuccesses));
        map.put("deathSaveFailures", Integer.toString(this.allData.deathSaveFailures));
        map.put("showDeathSaves", Boolean.toString(this.allData.showDeathSaves));
        map.put("baseSpeed", Integer.toString(this.allData.baseSpeed));
        map.put("speedMiscMod", Integer.toString(this.allData.speedMiscMod));
        map.put("movementMode", this.allData.movementMode);
        map.put("proficiencyBonus", Integer.toString(this.allData.proficiencyBonus));
        map.put("raceCode", Integer.toString(this.allData.raceCode));
        map.put("subraceCode", Integer.toString(this.allData.subraceCode));
        map.put("backgroundCode", Integer.toString(this.allData.backgroundCode));
        for (int i = 0; i < 5; i++) {
            map.put("pagePosition" + i, Integer.toString(this.allData.pagePosition[i]));
        }
        map.put("featCode", this.allData.printFeatCodeAndCustomData(true));
        map.put("multiclassFeatures", this.allData.classTracker.print(true));
        map.put("weaponList", this.allData.weaponList.print(true));
        map.put("abilityScores", this.allData.abilityScores.print(true));
        map.put("skillInfo", this.allData.skillInfo.print(true));
        map.put("spellList", this.allData.spellList.print(true));
        map.put("noteList", this.allData.noteList.print(true));
        map.put("hitDiceList", this.allData.hitDiceList.print(true));
        map.put("classResource", this.allData.classResource.print(true));
        this.dbTools.updateData(map);
    }

    public void createCharacterBackup() {
        HashMap<String, String> map = new HashMap<>();
        map.put("initMiscMod", Integer.toString(this.allData.initMiscMod));
        map.put("improvedInitiative", Integer.toString(this.allData.improvedInitiative));
        map.put("currentHealth", Integer.toString(this.allData.currentHealth));
        map.put("maxHealth", Integer.toString(this.allData.maxHealth));
        map.put("currentTempHP", Integer.toString(this.allData.currentTempHP));
        map.put("armorBonus", Integer.toString(this.allData.armorBonus));
        map.put("shieldBonus", Integer.toString(this.allData.shieldBonus));
        map.put("miscArmorBonus", Integer.toString(this.allData.miscArmorBonus));
        map.put("maxDex", Integer.toString(this.allData.maxDex));
        map.put("proficiencyBonus", Integer.toString(this.allData.proficiencyBonus));
        map.put("miscSpellAttackBonus", Integer.toString(this.allData.miscSpellAttackBonus));
        map.put("miscSpellDCBonus", Integer.toString(this.allData.miscSpellDCBonus));
        map.put("castingStatCode", Integer.toString(this.allData.castingStatCode));
        map.put("offenseAbilityDisplay", Integer.toString(this.allData.offenseAbilityDisplay));
        map.put("deathSaveSuccesses", Integer.toString(this.allData.deathSaveSuccesses));
        map.put("deathSaveFailures", Integer.toString(this.allData.deathSaveFailures));
        map.put("showDeathSaves", Boolean.toString(this.allData.showDeathSaves));
        map.put("baseSpeed", Integer.toString(this.allData.baseSpeed));
        map.put("speedMiscMod", Integer.toString(this.allData.speedMiscMod));
        map.put("movementMode", this.allData.movementMode);
        map.put("raceCode", Integer.toString(this.allData.raceCode));
        map.put("subraceCode", Integer.toString(this.allData.subraceCode));
        map.put("backgroundCode", Integer.toString(this.allData.backgroundCode));
        for (int i = 0; i < 5; i++) {
            map.put("pagePosition" + i, Integer.toString(this.allData.pagePosition[i]));
        }
        map.put("unarmoredDefense", Integer.toString(this.allData.unarmoredDefense));
        map.put("featCode", this.allData.printFeatCodeAndCustomData(false));
        map.put("multiclassFeatures", this.allData.classTracker.print(false));
        map.put("weaponList", this.allData.weaponList.print(false));
        map.put("abilityScores", this.allData.abilityScores.print(false));
        map.put("skillInfo", this.allData.skillInfo.print(false));
        map.put("spellList", this.allData.spellList.print(false));
        map.put("noteList", this.allData.noteList.print(false));
        map.put("hitDiceList", this.allData.hitDiceList.print(false));
        map.put("classResource", this.allData.classResource.print(false));
        this.dbTools.insertBackup(map, this.MAX_BACKUP_ENTRIES);
    }

    public void loadCharacterBackup(int characterNumber) {
        HashMap<String, String> backupInfo = this.dbTools.getBackupInfo(Integer.toString(characterNumber));
        backupInfo.put("dataId", Integer.toString(this.allData.totalCharacters + 1));
        this.allData.totalCharacters++;
        this.dbTools.insertData(backupInfo);
        new CharacterSelectDialog().show(getSupportFragmentManager(), "fragment_edit_name");
    }

    public void importCharacterToDBFromXML(String str) {
        HashMap<String, String> mapXmlStringToHashMap = new XMLTool(getApplicationContext()).xmlStringToHashMap(str, this.allData.totalCharacters);
        if (mapXmlStringToHashMap.size() > 0) {
            this.allData.totalCharacters++;
            this.dbTools.insertData(mapXmlStringToHashMap);
            new CharacterSelectDialog().show(getSupportFragmentManager(), "fragment_edit_name");
            return;
        }
        Toast.makeText(this, "Failed to load: Invalid character format", LENGTH_LONG).show();
    }

    public int safeParseInt(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    private boolean fullParseBoolean(String str) {
        return Boolean.parseBoolean(str) || safeParseInt(str) > 0;
    }

    public void setType(TextView textView, int i) {
        textView.setTypeface(Typeface.create(Typeface.SANS_SERIF, i));
        if (textView instanceof EditText) {
            return;
        }
        textView.setAllCaps(false);
    }

    public void exportDatabase() {
        Intent intent = new Intent("android.intent.action.CREATE_DOCUMENT");
        intent.setType("application/octet-stream");
        intent.putExtra("android.intent.extra.TITLE", "charactersheetdata.db");
        this.exportDBLauncher.launch(intent);
    }

    public void importConfirm() {
        new ImportConfirmDialog().show(getSupportFragmentManager(), "fragment_edit_name");
    }

    public void createFile(String str) {
        Intent intent = new Intent("android.intent.action.CREATE_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("application/xml");
        intent.putExtra("android.intent.extra.TITLE", str);
        this.createFileActivityResultLauncher.launch(intent);
    }

    public void openFile() {
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("*/*");
        this.openCharacterFileActivityResultLauncher.launch(intent);
    }

    void m222x9c22a835(ActivityResult activityResult) {
        if (activityResult.getResultCode() != -1 || activityResult.getData() == null) {
            return;
        }
        try {
            InputStream inputStreamOpenInputStream = getContentResolver().openInputStream(activityResult.getData().getData());
            try {
                this.dbTools.importDatabase(inputStreamOpenInputStream);
                if (inputStreamOpenInputStream != null) {
                    inputStreamOpenInputStream.close();
                }
                refreshAfterDBImport();
            } catch (Throwable th) {
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Exception e) {
            Toast.makeText(this, e.toString(), LENGTH_LONG).show();
        }
    }

    public void importDatabase() {
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("application/octet-stream");
        this.importDBLauncher.launch(intent);
    }

    public void refreshAfterDBImport() {
        this.dbTools.updateBackground(0);
        int[] listInfo = this.dbTools.getListInfo();
        int i = listInfo[0];
        if (i >= 0) {
            this.allData.characterNumber = i;
            this.allData.totalCharacters = listInfo[1];
            updateCharacterData(this.allData.characterNumber + 1);
            getSupportActionBar().setTitle(this.allData.noteList.getNote(15));
        } else {
            this.allData.characterNumber = 0;
            this.allData.totalCharacters = 1;
            this.dbTools.setListInfo(this.allData.characterNumber, this.allData.totalCharacters);
            this.dbTools.setBackground(0);
            initializeCharacter();
            setUpNewDB();
            characterWizardAsk();
        }
        updateAllFragments();
        updatePages();
    }

    public String getCurrentCharacterAsXML() {
        return new XMLTool(getApplicationContext()).exportCharacterToXML(this.allData, 1);
    }

    public void importCustomDataFromDrive() {
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("*/*");
        this.openCustomDataFileActivityResultLauncher.launch(intent);
    }

    @Override
    protected void onActivityResult(int i, int i2, Intent intent) {
        if (i == 44) {
            if (i2 == -1) {
                new XMLTool(getApplicationContext());
                this.characterImportXMLString = intent.getStringExtra("result");
                this.characterWaitingForImport = true;
                return;
            }
            return;
        }
        if (i == 55) {
            if (i2 == -1 && intent.hasExtra("result")) {
                this.customManager.importJSONObjectFromString(Objects.requireNonNull(intent.getStringExtra("result")));
                this.customManager.processDuplicateLists();
                return;
            }
            return;
        }
        super.onActivityResult(i, i2, intent);
    }

    public int getVersion() {
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                return (int) getPackageManager().getPackageInfo(getPackageName(), PackageManager.PackageInfoFlags.of(0L)).getLongVersionCode();
            }
            return getPackageManager().getPackageInfo(getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            return 0;
        }
    }

    private String getDate(Timestamp timestamp) {
        Calendar calendar = Calendar.getInstance();
        TimeZone timeZone = TimeZone.getDefault();
        calendar.setTimeInMillis(timestamp.getTime());
        calendar.add(14, timeZone.getOffset(calendar.getTimeInMillis()));
        calendar.getTime();
        new SimpleDateFormat("EEE MMM dd HH:mm:ss 'GMT' yyyy").setTimeZone(TimeZone.getDefault());
        return new SimpleDateFormat("MMM dd, yyyy h:mm a").format(calendar.getTime());
    }

    public void deleteBackup(int characterNumber) {
        this.dbTools.deleteBackup(characterNumber);
    }

    public void initializeManagerData() {
        StringBuilder rawJson = new StringBuilder();
        try (InputStream input = getResources().openRawResource(R.raw.custom_master_list);
             BufferedReader reader = new BufferedReader(new InputStreamReader(input, StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) rawJson.append(line);
        } catch (IOException error) {
            Log.e("CustomData", "Unable to read built-in content", error);
            return;
        }
        try {
            this.customManager.hardcodedLists.importCustomDataAsJSONObject(new JSONObject(rawJson.toString()));
            String customJson = this.dbTools.getCustomJSONString();
            if ("TABLE_IS_EMPTY".equals(customJson)) {
                this.dbTools.setCustomJSONString("");
            } else if (customJson != null && !customJson.isEmpty()) {
                try {
                    this.customManager.importedLists.importCustomDataAsJSONObject(new JSONObject(customJson));
                } catch (JSONException error) {
                    Log.i("JSON Table", "Custom data is invalid");
                }
            }
            String updateJson = this.dbTools.getContentUpdateJSONString();
            if ("TABLE_IS_EMPTY".equals(updateJson)) {
                this.dbTools.setContentUpdateJSONString("");
            } else if (updateJson != null && !updateJson.isEmpty()) {
                try {
                    this.customManager.contentUpdateLists.importCustomDataAsJSONObject(new JSONObject(updateJson));
                } catch (JSONException error) {
                    Log.i("JSON Table", "Content update data is invalid");
                }
            }
            this.customManager.combineCustomLists();
            this.customManager.initialized = true;
        } catch (JSONException error) {
            Log.e("External Error", "Invalid built-in custom data", error);
        }
    }

    public class FragmentTracker {
        public int fragment_number;

        FragmentTracker(int i) {
            this.fragment_number = i;
        }

        public Fragment getFragment() {
            int i = this.fragment_number;
            if (i == 0) {
                return MainActivity.this.defense_fragment;
            }
            if (i == 1) {
                return MainActivity.this.skills_fragment;
            }
            if (i == 2) {
                return MainActivity.this.offense_fragment;
            }
            if (i == 3) {
                return MainActivity.this.spells_fragment;
            }
            if (i == 4) {
                return MainActivity.this.notes_fragment;
            }
            return null;
        }

        public Fragment getDuplicate(int i) {
            int i2 = this.fragment_number;
            if (i2 == 0) {
                DefenseFragment defenseFragment = new DefenseFragment();
                defenseFragment.wrap_mirror = true;
                defenseFragment.wrap_position = i;
                return defenseFragment;
            }
            if (i2 == 1) {
                SkillsFragment skillsFragment = new SkillsFragment();
                skillsFragment.wrap_mirror = true;
                skillsFragment.wrap_position = i;
                return skillsFragment;
            }
            if (i2 == 2) {
                OffenseFragment offenseFragment = new OffenseFragment();
                offenseFragment.wrap_mirror = true;
                offenseFragment.wrap_position = i;
                return offenseFragment;
            }
            if (i2 == 3) {
                SpellsFragment spellsFragment = new SpellsFragment();
                spellsFragment.wrap_mirror = true;
                spellsFragment.wrap_position = i;
                return spellsFragment;
            }
            if (i2 != 4) {
                return null;
            }
            NotesFragment notesFragment = new NotesFragment();
            notesFragment.wrap_mirror = true;
            notesFragment.wrap_position = i;
            return notesFragment;
        }
    }

    private class ScreenSlidePagerAdapter extends FragmentStatePagerAdapter {
        public ScreenSlidePagerAdapter(FragmentManager fragmentManager) {
            super(fragmentManager);
        }

        @Override
        public int getItemPosition(Object obj) {
            return -2;
        }

        @Override
        public Fragment getItem(int i) {
            try {
                if (i == 0) {
                    MainActivity.this.wrap_fragments[0] = MainActivity.this.fragmentLayout.get(MainActivity.this.fragmentLayout.size() - 1).getDuplicate(0);
                    return MainActivity.this.wrap_fragments[0];
                }
                if (i == MainActivity.this.fragmentLayout.size() + 1) {
                    MainActivity.this.wrap_fragments[1] = MainActivity.this.fragmentLayout.get(0).getDuplicate(1);
                    return MainActivity.this.wrap_fragments[1];
                }
                return MainActivity.this.fragmentLayout.get(i - 1).getFragment();
            } catch (IndexOutOfBoundsException unused) {
                MainActivity.this.updatePages();
                return getItem(i);
            }
        }

        @Override
        public int getCount() {
            return MainActivity.this.fragmentLayout.size() + 2;
        }
    }
}
