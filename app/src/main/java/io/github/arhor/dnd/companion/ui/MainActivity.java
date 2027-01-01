package io.github.arhor.dnd.companion.ui;


import static android.content.pm.ActivityInfo.SCREEN_ORIENTATION_PORTRAIT;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.viewpager.widget.ViewPager;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.character.CharacterSession;
import io.github.arhor.dnd.companion.data.BuiltInContentLoader;
import io.github.arhor.dnd.companion.data.CharacterRepository;
import io.github.arhor.dnd.companion.domain.BackupStub;
import io.github.arhor.dnd.companion.domain.Character;
import io.github.arhor.dnd.companion.domain.CharacterRules;
import io.github.arhor.dnd.companion.domain.CustomManager;
import io.github.arhor.dnd.companion.domain.SpellSlotProgression;
import io.github.arhor.dnd.companion.ui.character.create.CreationWizardUseDialog;
import io.github.arhor.dnd.companion.ui.character.update.CastSpellDialog;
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

@SuppressWarnings("deprecation")
@SuppressLint("SetTextI18n")
public class MainActivity extends AppCompatActivity {
    private final ViewPager.OnPageChangeListener mainPageChangeListener = new ViewPager.SimpleOnPageChangeListener() {
        @Override
        public void onPageScrollStateChanged(int i) {
            if (i == 0) {
                if (mPager.getCurrentItem() == 0) {
                    mPager.setCurrentItem(fragmentLayout.size(), false);
                } else if (mPager.getCurrentItem() == fragmentLayout.size() + 1) {
                    mPager.setCurrentItem(1, false);
                }
                ((InputMethodManager) getSystemService(INPUT_METHOD_SERVICE)).hideSoftInputFromWindow(mPager.getWindowToken(), 0);
            }
        }
    };
    private CharacterSession characterSession;
    private SheetPresenter presenter;
    /**
     * Compatibility view of the session's live character used by legacy dialogs and fragments.
     */
    public Character allData;
    public CustomManager customManager;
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
    public int[][] spellsPerLevel = new int[10][20];
    public boolean waitForInput = false;
    public ViewPager mPager;
    public FragmentStatePagerAdapter mPagerAdapter;

    @SuppressLint("SourceLockedOrientationActivity")
    @Override
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.MODEL.contains("G710")) {
            setTheme(R.style.ThinQTheme);
        }
        Objects.requireNonNull(getSupportActionBar()).setTitle("");
        setContentView(R.layout.activity_main);

        this.characterSession = new CharacterSession(this, new CharacterRepository(this));
        this.allData = characterSession.currentCharacter();
        this.customManager = characterSession.customManager();
        this.presenter = new SheetPresenter(this);

        SharedPreferences sharedPreferences = getSharedPreferences("FifthEditionCharacterSheetPreferences", 0);
        characterSession.setMaxBackupEntries(sharedPreferences.getInt("maxBackupEntries", 20));
        int i = sharedPreferences.getInt("launchCount", -1);
        if (sharedPreferences.getInt("versionCode", 0) < getVersion()) {
            Log.i("", "167");
        }
        initializeManagerData();
        CharacterSession.OpenResult openResult = characterSession.open();
        if (openResult.restoredExistingCharacter()) {
            Objects.requireNonNull(getSupportActionBar()).setTitle(allData.noteList.getNote(15));
            i++;
        } else {
            characterWizardAsk();
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putInt("launchCount", i);
        editorEdit.putInt("versionCode", getVersion());
        editorEdit.apply();
        this.waitForInput = false;
        setPages();
        this.spellsPerLevel = SpellSlotProgression.createTable();
        this.mPager = findViewById(R.id.fragment_container);
        ScreenSlidePagerAdapter screenSlidePagerAdapter = new ScreenSlidePagerAdapter(this, getSupportFragmentManager());
        this.mPagerAdapter = screenSlidePagerAdapter;
        this.mPager.setAdapter(screenSlidePagerAdapter);
        this.mPager.setOffscreenPageLimit(6);
        this.mPager.setCurrentItem(1);
        this.mPager.setOnPageChangeListener(this.mainPageChangeListener);
        this.mPager.getViewTreeObserver().addOnGlobalLayoutListener(MainActivity.this::m220x44f46fe5);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content), (view, windowInsetsCompat) -> {
            m220x44f46fe5();
            return windowInsetsCompat;
        });
        m220x44f46fe5();
        if (getResources().getBoolean(R.bool.portrait_only)) {
            setRequestedOrientation(SCREEN_ORIENTATION_PORTRAIT);
        }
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



    @Override
    protected void onPause() {
        super.onPause();
        characterSession.persistOnPause();
    }

    @Override
    protected void onResume() {
        super.onResume();
        this.mPager.setOffscreenPageLimit(6);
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

    public void onSpellLevelButtonPress(final String str) {
        final int spellLevel = Integer.parseInt(str.substring(11, 12));
        final SpellsFragment spellsFragment = this.spells_fragment;
        if (spellsFragment == null || !spellsFragment.isVisible()) {
            return;
        }
        final int visibility = characterSession.isSpellLevelShown(spellLevel) ? 8 : 0;
        characterSession.toggleSpellLevelShown(spellLevel);
        spellsFragment.toggleLevelButtons(spellLevel, visibility);
        updateWrapSpellButtons(spellLevel, visibility);
    }

    public void onSpellLevelPerDayButtonPress(int i, int i2) {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        CastSpellDialog castSpellDialog = new CastSpellDialog();
        castSpellDialog.setSpellLevel(i);
        castSpellDialog.setMaxSpellSlots(i2);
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

    public void onSpellPreparePress(final String str) {
        characterSession.toggleSpellPrepared(
            Integer.parseInt(str.substring(11, 12)),
            Integer.parseInt(str.substring(17, str.indexOf(98) - 1)) - 1
        );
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
        if (characterSession.canSpendOffenseResource()) {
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
        setWeaponNameDialog.setWeaponNumber(i);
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

    public void updateSpellFragmentSpellName(final int spellLevel) {
        presenter.updateSpellFragmentSpellName(spellLevel);
    }

    public void updateSpellFragmentAttackTotal() {
        presenter.updateSpellFragmentAttackTotal();
    }

    public void updateSpellFragmentSpellsRemaining() {
        presenter.updateSpellFragmentSpellsRemaining();
    }

    public void updateSpellsFragment() {
        presenter.updateSpellsFragment();
    }

    public void resetRemainingSlots(final int i) {
        characterSession.resetRemainingSpellSlots(i);
    }

    public void updateSpellMirror() {
        presenter.updateSpellMirror();
    }

    public void removeWeapon(final int i) {
        characterSession.removeWeapon(i);
        updateOffenseFragment(true);
    }

    public void updateOffenseFragment(final boolean z) {
        presenter.updateOffenseFragment(z);
    }

    public void updateNotesEntry(final int i, final String str) {
        if (i < 0 || i > 15 || this.waitForInput) {
            return;
        }
        characterSession.updateNote(i, str);
        presenter.updateNotesEntry(i, str);
    }

    public void updateNotesCurrency(final int i, final int i2) {
        if (i < 0 || i > 5 || this.waitForInput) {
            return;
        }
        characterSession.updateCurrency(i, i2);
        presenter.updateNotesCurrency(i, i2);
    }

    public void updateStats() {
        presenter.updateStats();
    }

    public void updateDefenseFragment(final boolean z) {
        presenter.updateDefenseFragment(z);
    }

    public void updateSkillsFragment(final boolean z) {
        presenter.updateSkillsFragment(z);
    }

    public void applyRest(final boolean z) {
        characterSession.applyRest(z);
        presenter.updateAllFragments();
    }


    public int calculateTotalArmor() {
        return CharacterRules.calculateTotalArmor(allData);
    }

    public void setCurrentCharacter(final int i) {
        if (this.allData.characterNumber != i) {
            this.waitForInput = true;
            characterSession.selectCharacter(i);
            updateAllFragments();
            updatePages();
        }
    }

    public void createNewCharacter(final boolean z) {
        characterSession.beginNewCharacter();
        this.waitForInput = true;
        updateAllFragments();
        characterSession.persistNewCharacter();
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

    public void characterWizardSetName() {
        updateAllFragments();
        characterSession.clearName();
        onButtonPress(10);
    }

    public List<String> getCharacterNames() {
        return characterSession.getCharacterNames();
    }

    public List<BackupStub> getBackupInfo() {
        return characterSession.getBackupInfo();
    }

    public ArrayList<String> getBackupNames(final List<BackupStub> list) {
        return characterSession.getBackupNames(list);
    }

    public void deleteCharacterEntry(final int characterNumber) {
        final boolean wizardRequired = characterSession.deleteCharacter(characterNumber);
        this.waitForInput = true;
        if (wizardRequired) {
            characterWizardAsk();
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
        presenter.updateAllFragments();
    }

    public void updateWrapPagesScroll(final int i, final int i2) {
        presenter.updateWrapPagesScroll(i, i2);
    }

    public void updateWrapSpellButtons(final int i, final int i2) {
        presenter.updateWrapSpellButtons(i, i2);
    }

    public void setPages() {
        ArrayList<FragmentTracker> arrayList = new ArrayList<>(5);
        int i = 0;
        for (int i2 = 0; i2 < 5; i2++) {
            for (int i3 = 0; i3 < 5; i3++) {
                if (this.allData.pagePosition[i3] == i2 + 1) {
                    arrayList.add(new FragmentTracker(this, i3));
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




    public long getMaxBackupEntries() {
        return characterSession.getMaxBackupEntries();
    }

    public void setMaxBackupEntries(final long maxBackupEntries) {
        characterSession.setMaxBackupEntries(maxBackupEntries);
    }

    public void createCharacterBackup() {
        characterSession.createCharacterBackup();
    }

    public void loadCharacterBackup(final int characterNumber) {
        characterSession.loadCharacterBackup(characterNumber);
        new CharacterSelectDialog().show(getSupportFragmentManager(), "fragment_edit_name");
    }



    public int safeParseInt(final String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException ignored) {
            return 0;
        }
    }

    public void setTextStyle(final TextView view, final int style) {
        presenter.setTextStyle(view, style);
    }

    public int getVersion() {
        try {
            PackageManager.PackageInfoFlags flags = PackageManager.PackageInfoFlags.of(0L);
            String packageName = getPackageName();

            long versionCode =
                getPackageManager()
                    .getPackageInfo(packageName, flags)
                    .getLongVersionCode();

            return (int) versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            return 0;
        }
    }


    public void deleteBackup(final int characterNumber) {
        characterSession.deleteBackup(characterNumber);
    }

    public void initializeManagerData() {
        BuiltInContentLoader.load(getResources(), customManager);
    }
}
