package io.github.arhor.dnd.companion.ui

import android.annotation.SuppressLint
import android.content.DialogInterface
import android.content.SharedPreferences
import android.content.pm.ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
import android.content.pm.PackageManager
import android.content.res.Configuration
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.InputMethodManager
import android.widget.TextView
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentStatePagerAdapter
import androidx.viewpager.widget.ViewPager
import io.github.arhor.dnd.companion.R
import io.github.arhor.dnd.companion.character.CharacterSession
import io.github.arhor.dnd.companion.data.BuiltInContentLoader
import io.github.arhor.dnd.companion.data.CharacterRepository
import io.github.arhor.dnd.companion.domain.BackupStub
import io.github.arhor.dnd.companion.domain.Character
import io.github.arhor.dnd.companion.domain.CharacterRules
import io.github.arhor.dnd.companion.domain.CustomManager
import io.github.arhor.dnd.companion.domain.SpellSlotProgression
import io.github.arhor.dnd.companion.ui.character.create.CreationWizardUseDialog
import io.github.arhor.dnd.companion.ui.character.update.CastSpellDialog
import io.github.arhor.dnd.companion.ui.character.update.ModifyHealthDialog
import io.github.arhor.dnd.companion.ui.character.update.ModifyHitDiceDialog
import io.github.arhor.dnd.companion.ui.character.update.ModifyResourceDialog
import io.github.arhor.dnd.companion.ui.character.update.RemoveWeaponDialog
import io.github.arhor.dnd.companion.ui.character.update.RestDialog
import io.github.arhor.dnd.companion.ui.character.update.SetACDialog
import io.github.arhor.dnd.companion.ui.character.update.SetDeathSaveDialog
import io.github.arhor.dnd.companion.ui.character.update.SetHealthDialog
import io.github.arhor.dnd.companion.ui.character.update.SetHitDiceDialog
import io.github.arhor.dnd.companion.ui.character.update.SetInitDialog
import io.github.arhor.dnd.companion.ui.character.update.SetLevelDialog
import io.github.arhor.dnd.companion.ui.character.update.SetNameDialog
import io.github.arhor.dnd.companion.ui.character.update.SetOffenseAbilityDialog
import io.github.arhor.dnd.companion.ui.character.update.SetProficiencyDialog
import io.github.arhor.dnd.companion.ui.character.update.SetSkillsDialog
import io.github.arhor.dnd.companion.ui.character.update.SetSpeedDialog
import io.github.arhor.dnd.companion.ui.character.update.SetSpellNameDialog
import io.github.arhor.dnd.companion.ui.character.update.SetSpellSettingsDialog
import io.github.arhor.dnd.companion.ui.character.update.SetStatsDialog
import io.github.arhor.dnd.companion.ui.character.update.SetWeaponAttackDialog
import io.github.arhor.dnd.companion.ui.character.update.SetWeaponDamageDialog
import io.github.arhor.dnd.companion.ui.character.update.SetWeaponNameDialog
import io.github.arhor.dnd.companion.ui.character.update.StabilizeDialog
import io.github.arhor.dnd.companion.ui.custom.CustomWeaponSelectDialog

@Suppress("DEPRECATION")
@SuppressLint("SetTextI18n")
class MainActivity : AppCompatActivity() {
    private val mainPageChangeListener = object : ViewPager.SimpleOnPageChangeListener() {
        override fun onPageScrollStateChanged(state: Int) {
            if (state == 0) {
                val pager = mPager ?: return
                if (pager.currentItem == 0) {
                    pager.setCurrentItem(fragmentLayout.size, false)
                } else if (pager.currentItem == fragmentLayout.size + 1) {
                    pager.setCurrentItem(1, false)
                }
                val inputMethodManager = getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
                inputMethodManager.hideSoftInputFromWindow(pager.windowToken, 0)
            }
        }
    }
    private lateinit var characterSession: CharacterSession
    private lateinit var presenter: SheetPresenter

    /**
     * Compatibility view of the session's live character used by legacy dialogs and fragments.
     */
    @JvmField
    var allData: Character? = null

    @JvmField
    var customManager: CustomManager? = null

    @JvmField
    var defense_fragment = DefenseFragment()

    @JvmField
    var skills_fragment = SkillsFragment()

    @JvmField
    var offense_fragment = OffenseFragment()

    @JvmField
    var spells_fragment = SpellsFragment()

    @JvmField
    var notes_fragment = NotesFragment()

    @JvmField
    var wrap_fragments = arrayOfNulls<Fragment>(2)

    @JvmField
    var fragmentLayout: ArrayList<FragmentTracker> = ArrayList(5)

    @JvmField
    var scaling = 1.0f

    @JvmField
    var pageWidth = 0

    @JvmField
    var pageHeight = 0

    @JvmField
    var spellsPerLevel: Array<IntArray> = Array(10) { IntArray(20) }

    @JvmField
    var waitForInput = false

    @JvmField
    var mPager: ViewPager? = null

    @JvmField
    var mPagerAdapter: FragmentStatePagerAdapter? = null

    private var legacyContentView: View? = null

    @SuppressLint("SourceLockedOrientationActivity")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (Build.MODEL.contains("G710")) {
            setTheme(R.style.ThinQTheme)
        }
        supportActionBar?.title = ""

        characterSession = CharacterSession(this, CharacterRepository(this))
        allData = characterSession.currentCharacter()
        customManager = characterSession.customManager()
        presenter = SheetPresenter(this)

        val sharedPreferences = getSharedPreferences("FifthEditionCharacterSheetPreferences", 0)
        characterSession.setMaxBackupEntries(sharedPreferences.getInt("maxBackupEntries", 20).toLong())
        var launchCount = sharedPreferences.getInt("launchCount", -1)
        if (sharedPreferences.getInt("versionCode", 0) < getVersion()) {
            Log.i("", "167")
        }
        initializeManagerData()
        val openResult = characterSession.open()
        if (openResult.restoredExistingCharacter()) {
            supportActionBar?.title = allData!!.noteList.getNote(15)
            launchCount++
        } else {
            characterWizardAsk()
        }
        val editorEdit: SharedPreferences.Editor = sharedPreferences.edit()
        editorEdit.putInt("launchCount", launchCount)
        editorEdit.putInt("versionCode", getVersion())
        editorEdit.apply()
        waitForInput = false
        setPages()
        spellsPerLevel = SpellSlotProgression.createTable()
        val pagerAdapter = ScreenSlidePagerAdapter(this, supportFragmentManager)
        mPagerAdapter = pagerAdapter

        // Inflate the legacy ViewPager layout in onCreate so FragmentManager can restore
        // fragments into R.id.fragment_container before the activity starts. Compose takes
        // ownership of the same view through AndroidView once the window is attached.
        val legacyView = layoutInflater.inflate(R.layout.activity_main, null)
        bindLegacyContent(legacyView, pagerAdapter)
        legacyContentView = legacyView

        setContent {
            MainActivityContent(activity = this@MainActivity)
        }
        val contentParent = findViewById<ViewGroup>(android.R.id.content)
        contentParent.addView(
            legacyView,
            ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT,
            ),
        )

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content)) { _, windowInsetsCompat ->
            m220x44f46fe5()
            windowInsetsCompat
        }
        m220x44f46fe5()
        if (resources.getBoolean(R.bool.portrait_only)) {
            requestedOrientation = SCREEN_ORIENTATION_PORTRAIT
        }
    }

    private fun bindLegacyContent(root: View, pagerAdapter: FragmentStatePagerAdapter) {
        val pager = root.findViewById<ViewPager>(R.id.fragment_container)
        mPager = pager
        pager.adapter = pagerAdapter
        pager.offscreenPageLimit = 6
        pager.currentItem = 1
        pager.setOnPageChangeListener(mainPageChangeListener)
        pager.viewTreeObserver.addOnGlobalLayoutListener { m220x44f46fe5() }
        m220x44f46fe5()
    }

    override fun onPostCreate(savedInstanceState: Bundle?) {
        super.onPostCreate(savedInstanceState)
        // Hand the legacy view over to the Compose AndroidView host now that fragment
        // state and view hierarchy state have been restored.
        val legacyView = legacyContentView ?: return
        (legacyView.parent as? ViewGroup)?.removeView(legacyView)
    }

    internal fun takeLegacyContentView(): View {
        val legacyView = checkNotNull(legacyContentView) {
            "Legacy content view has not been created"
        }
        (legacyView.parent as? ViewGroup)?.removeView(legacyView)
        return legacyView
    }

    override fun onConfigurationChanged(configuration: Configuration) {
        super.onConfigurationChanged(configuration)
        m220x44f46fe5()
    }

    fun m220x44f46fe5() {
        val viewPager = mPager ?: return
        viewPager.post { m227x10c87990() }
    }

    internal fun m227x10c87990() {
        val pager = mPager ?: return
        val height = pager.height
        if (height <= 0) {
            return
        }
        scaling = (height / resources.displayMetrics.density) / 420.0f
        pageHeight = height
        pageWidth = pager.width
    }

    override fun onPause() {
        super.onPause()
        characterSession.persistOnPause()
    }

    override fun onResume() {
        super.onResume()
        mPager?.offscreenPageLimit = 6
    }

    fun onButtonPress(i: Int) {
        when (i) {
            1 -> SetStatsDialog().show(supportFragmentManager, "fragment_edit_name")
            2 -> SetInitDialog().show(supportFragmentManager, "fragment_edit_name")
            3 -> ModifyHealthDialog().show(supportFragmentManager, "fragment_edit_name")
            4 -> SetHealthDialog().show(supportFragmentManager, "fragment_edit_name")
            5 -> SetSpeedDialog().show(supportFragmentManager, "fragment_edit_name")
            6 -> SetHitDiceDialog().show(supportFragmentManager, "fragment_edit_name")
            7 -> ModifyHitDiceDialog().show(supportFragmentManager, "fragment_edit_name")
            8 -> SetACDialog().show(supportFragmentManager, "fragment_edit_name")
            9 -> SetProficiencyDialog().show(supportFragmentManager, "fragment_edit_name")
            10 -> SetNameDialog().show(supportFragmentManager, "fragment_edit_name")
            11 -> SetLevelDialog().show(supportFragmentManager, "fragment_edit_name")
            12 -> SetDeathSaveDialog().show(supportFragmentManager, "fragment_edit_name")
            13 -> StabilizeDialog().show(supportFragmentManager, "fragment_edit_name")
        }
    }

    fun onSkillsButtonPress(str: String, str2: String) {
        var skillNumber = safeParseInt(str.substring(6, str.indexOf('_'))) - 1
        if (skillNumber < 0) {
            skillNumber = 0
        }
        SetSkillsDialog().apply {
            this.skillNumber = skillNumber
            skillName = str2
        }.show(supportFragmentManager, "fragment_edit_name")
    }

    fun onSpellLevelButtonPress(str: String) {
        val spellLevel = str.substring(11, 12).toInt()
        val spellsFragment = spells_fragment
        if (!spellsFragment.isVisible) {
            return
        }
        val visibility = if (characterSession.isSpellLevelShown(spellLevel)) View.GONE else View.VISIBLE
        characterSession.toggleSpellLevelShown(spellLevel)
        spellsFragment.toggleLevelButtons(spellLevel, visibility)
        updateWrapSpellButtons(spellLevel, visibility)
    }

    fun onSpellLevelPerDayButtonPress(i: Int, i2: Int) {
        CastSpellDialog().apply {
            setSpellLevel(i)
            setMaxSpellSlots(i2)
        }.show(supportFragmentManager, "fragment_edit_name")
    }

    fun onSpellSettingsButtonPress() {
        SetSpellSettingsDialog().show(supportFragmentManager, "fragment_edit_name")
    }

    fun onSpellNameButtonPress(str: String) {
        val indexOfButton = str.indexOf('b') - 1
        val spellLevel = str.substring(11, 12).toInt()
        val spellSlot = str.substring(17, indexOfButton).toInt() - 1
        SetSpellNameDialog().apply {
            setStartingVariables(spellLevel, spellSlot, allData!!.spellList.getSlotsUsed(spellLevel))
        }.show(supportFragmentManager, "fragment_edit_name")
    }

    fun onSpellPreparePress(str: String) {
        characterSession.toggleSpellPrepared(
            str.substring(11, 12).toInt(),
            str.substring(17, str.indexOf('b') - 1).toInt() - 1,
        )
    }

    fun onOffenseAbilityButtonPress() {
        SetOffenseAbilityDialog().apply {
            allData = this@MainActivity.allData!!
        }.show(supportFragmentManager, "fragment_edit_name")
    }

    fun onOffenseProficiencyButtonPress() {
        SetProficiencyDialog().show(supportFragmentManager, "fragment_edit_name")
    }

    fun onOffenseResourceButtonPress() {
        if (characterSession.canSpendOffenseResource()) {
            ModifyResourceDialog().show(supportFragmentManager, "fragment_edit_name")
        }
    }

    fun onRemoveWeaponButtonPress(i: Int, str: String) {
        RemoveWeaponDialog().apply {
            weaponNumber = i
            weaponName = str
        }.show(supportFragmentManager, "fragment_edit_name")
    }

    fun onOffenseWeaponNameButtonPress(i: Int) {
        SetWeaponNameDialog().apply {
            weaponNumber = i
        }.show(supportFragmentManager, "fragment_edit_name")
    }

    fun onOffenseWeaponAttackButtonPress(i: Int) {
        SetWeaponAttackDialog().apply {
            weaponNumber = i
        }.show(supportFragmentManager, "fragment_edit_name")
    }

    fun onOffenseWeaponDamageButtonPress(i: Int) {
        SetWeaponDamageDialog().apply {
            weaponNumber = i
        }.show(supportFragmentManager, "fragment_edit_name")
    }

    fun onOffenseNewWeaponButtonPress() {
        CustomWeaponSelectDialog().apply {
            customManager = this@MainActivity.customManager
            creation = false
        }.show(supportFragmentManager, "fragment_edit_name")
    }

    fun updateSpellFragmentSpellName(spellLevel: Int) {
        presenter.updateSpellFragmentSpellName(spellLevel)
    }

    fun updateSpellFragmentAttackTotal() {
        presenter.updateSpellFragmentAttackTotal()
    }

    fun updateSpellFragmentSpellsRemaining() {
        presenter.updateSpellFragmentSpellsRemaining()
    }

    fun updateSpellsFragment() {
        presenter.updateSpellsFragment()
    }

    fun resetRemainingSlots(i: Int) {
        characterSession.resetRemainingSpellSlots(i)
    }

    fun updateSpellMirror() {
        presenter.updateSpellMirror()
    }

    fun removeWeapon(i: Int) {
        characterSession.removeWeapon(i)
        updateOffenseFragment(true)
    }

    fun updateOffenseFragment(z: Boolean) {
        presenter.updateOffenseFragment(z)
    }

    fun updateNotesEntry(i: Int, str: String) {
        if (i < 0 || i > 15 || waitForInput) {
            return
        }
        characterSession.updateNote(i, str)
        presenter.updateNotesEntry(i, str)
    }

    fun updateNotesCurrency(i: Int, i2: Int) {
        if (i < 0 || i > 5 || waitForInput) {
            return
        }
        characterSession.updateCurrency(i, i2)
        presenter.updateNotesCurrency(i, i2)
    }

    fun updateStats() {
        presenter.updateStats()
    }

    fun updateDefenseFragment(z: Boolean) {
        presenter.updateDefenseFragment(z)
    }

    fun updateSkillsFragment(z: Boolean) {
        presenter.updateSkillsFragment(z)
    }

    fun applyRest(z: Boolean) {
        characterSession.applyRest(z)
        presenter.updateAllFragments()
    }

    fun calculateTotalArmor(): Int {
        return CharacterRules.calculateTotalArmor(allData!!)
    }

    fun setCurrentCharacter(i: Int) {
        if (allData!!.characterNumber != i) {
            waitForInput = true
            characterSession.selectCharacter(i)
            updateAllFragments()
            updatePages()
        }
    }

    fun createNewCharacter(z: Boolean) {
        characterSession.beginNewCharacter()
        waitForInput = true
        updateAllFragments()
        characterSession.persistNewCharacter()
        updatePages()
        if (z) {
            characterWizardAsk()
        }
    }

    fun characterWizardAsk() {
        updateAllFragments()
        CreationWizardUseDialog().show(supportFragmentManager, "fragment_edit_name")
    }

    fun characterWizardStart() {
        val manager = checkNotNull(customManager)
        if (!manager.initialized) {
            initializeManagerData()
        }
        manager.startCreationProcess()
    }

    fun characterWizardSetName() {
        updateAllFragments()
        characterSession.clearName()
        onButtonPress(10)
    }

    fun getCharacterNames(): List<String> {
        return characterSession.getCharacterNames()
    }

    fun getBackupInfo(): List<BackupStub> {
        return characterSession.getBackupInfo()
    }

    fun getBackupNames(list: List<BackupStub>): ArrayList<String> {
        return characterSession.getBackupNames(list)
    }

    fun deleteCharacterEntry(characterNumber: Int) {
        val wizardRequired = characterSession.deleteCharacter(characterNumber)
        waitForInput = true
        if (wizardRequired) {
            characterWizardAsk()
        }
        updateAllFragments()
        updatePages()
    }

    fun askToDelete(i: Int, str: String, onDismissListener: DialogInterface.OnDismissListener) {
        DeleteCharacterDialog().apply {
            characterNumber = i
            characterName = str
            backup = false
            dismissListener = onDismissListener
        }.show(supportFragmentManager, "fragment_edit_name")
    }

    fun askToDeleteBackup(
        characterNumber: Int,
        characterName: String,
        onDismissListener: DialogInterface.OnDismissListener,
    ) {
        DeleteCharacterDialog().apply {
            this.characterNumber = characterNumber
            this.characterName = characterName
            backup = true
            dismissListener = onDismissListener
        }.show(supportFragmentManager, "fragment_edit_name")
    }

    fun askToLoadBackup(i: Int, str: String, onDismissListener: DialogInterface.OnDismissListener) {
        LoadBackupDialog().apply {
            characterNumber = i
            characterName = str
            dismissListener = onDismissListener
        }.show(supportFragmentManager, "fragment_edit_name")
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.main, menu)
        return true
    }

    override fun onOptionsItemSelected(menuItem: MenuItem): Boolean {
        when (menuItem.itemId) {
            R.id.action_settings -> {
                CharacterSettingsDialog().show(supportFragmentManager, "fragment_edit_name")
                return true
            }
            R.id.action_new -> {
                createNewCharacter(true)
                return true
            }
            R.id.action_character -> {
                CharacterSelectDialog().show(supportFragmentManager, "fragment_edit_name")
                return true
            }
            R.id.action_delete -> {
                DeleteCharacterDialog().apply {
                    characterNumber = allData!!.characterNumber
                    characterName = allData!!.noteList.getNote(15) + ", " + allData!!.noteList.getNote(16)
                }.show(supportFragmentManager, "fragment_edit_name")
                return true
            }
            R.id.action_level -> {
                val manager = checkNotNull(customManager)
                if (!manager.initialized) {
                    initializeManagerData()
                }
                manager.showCustomLevelUpDialog()
                return true
            }
            R.id.action_rest -> {
                RestDialog().show(supportFragmentManager, "fragment_edit_name")
                return true
            }
            R.id.action_restore -> {
                BackupSelectDialog().show(supportFragmentManager, "fragment_edit_name")
                return true
            }
            R.id.action_custom -> {
                customManager?.showCustomControlDialog()
                return true
            }
        }
        return super.onOptionsItemSelected(menuItem)
    }

    fun updateAllFragments() {
        presenter.updateAllFragments()
    }

    fun updateWrapPagesScroll(i: Int, i2: Int) {
        presenter.updateWrapPagesScroll(i, i2)
    }

    fun updateWrapSpellButtons(i: Int, i2: Int) {
        presenter.updateWrapSpellButtons(i, i2)
    }

    fun setPages() {
        val pages = ArrayList<FragmentTracker>(5)
        for (position in 0 until 5) {
            for (index in 0 until 5) {
                if (allData!!.pagePosition[index] == position + 1) {
                    pages.add(FragmentTracker(this, index))
                }
            }
        }
        if (pages.isEmpty()) {
            for (index in 0 until 5) {
                allData!!.pagePosition[index] = index + 1
            }
            setPages()
        }
        fragmentLayout = pages
    }

    fun updatePages() {
        setPages()
        try {
            mPagerAdapter?.notifyDataSetChanged()
        } catch (e: Exception) {
            Log.w("", e)
        }
        waitForInput = false
        updateAllFragments()
    }

    fun getMaxBackupEntries(): Long {
        return characterSession.getMaxBackupEntries()
    }

    fun setMaxBackupEntries(maxBackupEntries: Long) {
        characterSession.setMaxBackupEntries(maxBackupEntries)
    }

    fun createCharacterBackup() {
        characterSession.createCharacterBackup()
    }

    fun loadCharacterBackup(characterNumber: Int) {
        characterSession.loadCharacterBackup(characterNumber)
        CharacterSelectDialog().show(supportFragmentManager, "fragment_edit_name")
    }

    fun safeParseInt(str: String): Int {
        return try {
            str.toInt()
        } catch (ignored: NumberFormatException) {
            0
        }
    }

    fun setTextStyle(view: TextView, style: Int) {
        presenter.setTextStyle(view, style)
    }

    fun getVersion(): Int {
        return try {
            val flags = PackageManager.PackageInfoFlags.of(0L)
            val packageName = packageName
            packageManager.getPackageInfo(packageName, flags).longVersionCode.toInt()
        } catch (ignored: PackageManager.NameNotFoundException) {
            0
        }
    }

    fun deleteBackup(characterNumber: Int) {
        characterSession.deleteBackup(characterNumber)
    }

    fun initializeManagerData() {
        BuiltInContentLoader.load(resources, checkNotNull(customManager))
    }
}
