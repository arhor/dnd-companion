package io.github.arhor.dnd.companion.ui;

import android.content.res.Resources;
import android.widget.EditText;
import android.widget.TextView;

import java.util.Objects;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.character.CharacterSession;
import io.github.arhor.dnd.companion.domain.Character;
import io.github.arhor.dnd.companion.domain.CharacterRules;
import io.github.arhor.dnd.companion.domain.CharacterSpells;
import io.github.arhor.dnd.companion.domain.ResourceEntry;
import io.github.arhor.dnd.companion.domain.SpellSlotProgression;
import io.github.arhor.dnd.companion.domain.Weapon;

/**
 * Binds the current character state to the legacy fragment views.
 *
 * <p>Business calculations are delegated to {@link CharacterRules}. This class keeps the
 * original visibility and mirror-page refresh behaviour intact.</p>
 */
final class SheetPresenter {
    private final MainActivity activity;
    private final SheetPages pages;
    private final CharacterSession characterSession;
    private final int[][] spellsPerLevel = SpellSlotProgression.createTable();

    SheetPresenter(final MainActivity activity, final SheetPages pages, final CharacterSession characterSession) {
        this.activity = activity;
        this.pages = pages;
        this.characterSession = characterSession;
    }

    void updateSpellFragmentSpellName(final int spellLevel) {
        final SpellsFragment spellsFragment = (SpellsFragment) pages.primary(SheetPage.SPELLS);
        if (spellsFragment == null || !spellsFragment.isVisible()) {
            return;
        }
        final CharacterSpells characterSpells = characterSession.currentCharacter().spellList;
        spellsFragment.updateSpellNames(
            spellLevel,
            characterSpells.getSlotsUsed(spellLevel),
            characterSpells.getLevelSpellNames(spellLevel),
            characterSpells.getLevelSpellsPrepared(spellLevel)
        );
        updateSpellMirror();
    }

    void updateSpellFragmentAttackTotal() {
        final SpellsFragment spellsFragment = (SpellsFragment) pages.primary(SheetPage.SPELLS);
        if (spellsFragment == null || !spellsFragment.isVisible()) {
            return;
        }
        final Character character = characterSession.currentCharacter();
        spellsFragment.updateSpellStats(character);
        spellsFragment.updateSpellsPerLevel(character, spellsPerLevel);
        updateSpellMirror();
    }

    void updateSpellFragmentSpellsRemaining() {
        final SpellsFragment spellsFragment = (SpellsFragment) pages.primary(SheetPage.SPELLS);
        if (spellsFragment == null || !spellsFragment.isVisible()) {
            return;
        }
        spellsFragment.updateSpellsPerLevel(characterSession.currentCharacter(), spellsPerLevel);
        updateSpellMirror();
    }

    void updateSpellsFragment() {
        final SpellsFragment spellsFragment = (SpellsFragment) pages.primary(SheetPage.SPELLS);
        if (spellsFragment == null || !spellsFragment.isVisible()) {
            return;
        }
        final CharacterSpells characterSpells = characterSession.currentCharacter().spellList;
        for (int i = 0; i < 10; i++) {
            spellsFragment.updateSpellNames(
                i,
                characterSpells.getSlotsUsed(i),
                characterSpells.getLevelSpellNames(i),
                characterSpells.getLevelSpellsPrepared(i)
            );
        }
        spellsFragment.setAllSpellLevelButtons(characterSpells.getAllSpellLevelsShown());
        updateSpellFragmentAttackTotal();
    }

    void updateSpellMirror() {
        final SpellsFragment primary = (SpellsFragment) pages.primary(SheetPage.SPELLS);
        final SpellsFragment first = (SpellsFragment) pages.visibleMirrorFor(3, 0);
        if (first != null) {
            first.updateEntireFragment(primary);
        }
        final SpellsFragment second = (SpellsFragment) pages.visibleMirrorFor(3, 1);
        if (second != null) {
            second.updateEntireFragment(primary);
        }
    }

    void updateOffenseFragment(final boolean updateMirrors) {
        final OffenseFragment offenseFragment = (OffenseFragment) pages.primary(SheetPage.OFFENSE);
        if (offenseFragment == null || !offenseFragment.isVisible()) {
            return;
        }
        final Character character = characterSession.currentCharacter();
        int weaponIndex = 0;
        while (true) {
            String damageTypeName = "";
            final Weapon weapon;
            if (weaponIndex >= 10 || (weapon = character.weaponList.getWeapon(weaponIndex)) == null) {
                break;
            }
            final int attackModifier = CharacterRules.calculateWeaponAttackModifier(character, weapon);
            String attack = Integer.toString(attackModifier);
            if (attackModifier > 0) {
                attack = "+" + attack;
            }
            final String damage = CharacterRules.calculateWeaponDamageExpression(character, weapon);

            final Resources resources = activity.getResources();
            final String[] damageTypes = resources.getStringArray(R.array.damage_type_array);
            int damageType = weapon.getDamageType();
            if (damageType > 12) {
                damageType = 0;
            }
            if (damageType >= 0) {
                damageTypeName = damageTypes[damageType];
                if (damageType == 0) {
                    damageTypeName = damageTypeName.substring(0, 8);
                }
            }
            offenseFragment.setWeaponButtons(
                weaponIndex,
                weapon.name,
                weapon.range,
                damageTypeName,
                attack,
                damage,
                weapon.totalDamageDice
            );
            weaponIndex++;
        }
        offenseFragment.updateOffenseButtons(
            character.proficiencyBonus,
            character.offenseAbilityDisplay,
            character.abilityScores.getMod(character.offenseAbilityDisplay)
        );
        final ResourceEntry resource = character.customData.getResourceEntryWithDisplayCode(303);
        final int resourceType;
        final int resourceValue;
        final int resourceDie;
        final String resourceName;
        if (resource == null) {
            resourceType = 0;
            resourceValue = 0;
            resourceDie = 0;
            resourceName = "";
        } else {
            resourceType = 1000;
            resourceValue = resource.typeCode == 0 ? resource.current : resource.max;
            resourceDie = resource.dieSize;
            resourceName = resource.getDisplayName();
        }
        offenseFragment.updateThirdOffenseButton(resourceType, resourceValue, resourceDie, resourceName);
        offenseFragment.updateWeaponLayouts(character.weaponList.weaponCount);

        final OffenseFragment first = (OffenseFragment) pages.visibleMirrorFor(2, 0);
        if (first != null && updateMirrors) {
            first.updateEntireFragment(offenseFragment);
        }
        final OffenseFragment second = (OffenseFragment) pages.visibleMirrorFor(2, 1);
        if (second != null && updateMirrors) {
            second.updateEntireFragment(offenseFragment);
        }
    }

    void updateNotesEntry(final int index, final String text) {
        final NotesFragment first = (NotesFragment) pages.visibleMirrorFor(4, 0);
        if (first != null) {
            first.notes_editText[index].setText(text);
        }
        final NotesFragment second = (NotesFragment) pages.visibleMirrorFor(4, 1);
        if (second != null) {
            second.notes_editText[index].setText(text);
        }
    }

    void updateNotesCurrency(final int index, final int value) {
        final NotesFragment first = (NotesFragment) pages.visibleMirrorFor(4, 0);
        if (first != null) {
            if (index < 5) {
                first.currency_editText[index].setText(Integer.toString(value));
            } else {
                first.experience_editText.setText(Integer.toString(value));
            }
        }
        final NotesFragment second = (NotesFragment) pages.visibleMirrorFor(4, 1);
        if (second != null) {
            if (index < 5) {
                second.currency_editText[index].setText(Integer.toString(value));
            } else {
                second.experience_editText.setText(Integer.toString(value));
            }
        }
    }

    void updateStats() {
        final DefenseFragment defenseFragment = (DefenseFragment) pages.primary(SheetPage.DEFENSE);
        if (defenseFragment != null && defenseFragment.isVisible()) {
            updateDefenseFragment(true);
        }
        final SkillsFragment skillsFragment = (SkillsFragment) pages.primary(SheetPage.SKILLS);
        if (skillsFragment != null && skillsFragment.isVisible()) {
            updateSkillsFragment(true);
        }
        final OffenseFragment offenseFragment = (OffenseFragment) pages.primary(SheetPage.OFFENSE);
        if (offenseFragment != null && offenseFragment.isVisible()) {
            updateOffenseFragment(true);
        }
        final SpellsFragment spellsFragment = (SpellsFragment) pages.primary(SheetPage.SPELLS);
        if (spellsFragment == null || !spellsFragment.isVisible()) {
            return;
        }
        updateSpellFragmentAttackTotal();
    }

    void updateDefenseFragment(final boolean updateMirrors) {
        final DefenseFragment defenseFragment = (DefenseFragment) pages.primary(SheetPage.DEFENSE);
        if (defenseFragment == null || !defenseFragment.isVisible()) {
            return;
        }
        final Character character = characterSession.currentCharacter();
        defenseFragment.setHealth(
            character.currentHealth,
            character.maxHealth,
            character.currentTempHP
        );
        defenseFragment.setName(character.noteList.getNote(15));
        Objects.requireNonNull(activity.getSupportActionBar()).setTitle(character.noteList.getNote(15));
        defenseFragment.setLevel(character.noteList.getNote(16));
        defenseFragment.setInit(CharacterRules.calculateInitiative(character));
        defenseFragment.setSpeed(character.baseSpeed + character.speedMiscMod, character.movementMode);
        defenseFragment.setArmor(CharacterRules.calculateTotalArmor(character));
        defenseFragment.setHitDice(
            character.hitDiceList.count(),
            character.hitDiceList.getAllRemaining(),
            character.hitDiceList.getAllSizes()
        );
        defenseFragment.setProficiency(character.proficiencyBonus);
        defenseFragment.setStatScores(
            character.abilityScores.getAllScores(),
            character.abilityScores.getAllMods(),
            character.abilityScores.getAllSaves(),
            character.proficiencyBonus,
            character.abilityScores.getAllBonus(),
            character.abilityScores.getAbilityToAllSaves()
        );
        defenseFragment.toggleDeathSavesButton(character.currentHealth, character.showDeathSaves);
        defenseFragment.updateDeathSaves(character.deathSaveSuccesses, character.deathSaveFailures);

        final DefenseFragment first = (DefenseFragment) pages.visibleMirrorFor(0, 0);
        if (first != null && updateMirrors) {
            first.updateEntireFragment(defenseFragment);
        }
        final DefenseFragment second = (DefenseFragment) pages.visibleMirrorFor(0, 1);
        if (second != null && updateMirrors) {
            second.updateEntireFragment(defenseFragment);
        }
    }

    void updateSkillsFragment(final boolean updateMirrors) {
        final SkillsFragment skillsFragment = (SkillsFragment) pages.primary(SheetPage.SKILLS);
        if (skillsFragment == null || !skillsFragment.isVisible()) {
            return;
        }
        final Character character = characterSession.currentCharacter();
        for (int i = 0; i < 18; i++) {
            skillsFragment.setSkills(
                i,
                CharacterRules.calculateSkillBonus(character, i),
                character.skillInfo.getSkill(i)
            );
        }
        skillsFragment.updateAbilityMods(character.abilityScores.getAllMods());

        final SkillsFragment first = (SkillsFragment) pages.visibleMirrorFor(1, 0);
        if (first != null && updateMirrors) {
            first.updateEntireFragment(skillsFragment);
        }
        final SkillsFragment second = (SkillsFragment) pages.visibleMirrorFor(1, 1);
        if (second != null && updateMirrors) {
            second.updateEntireFragment(skillsFragment);
        }
    }

    void updateAllFragments() {
        final DefenseFragment defenseFragment = (DefenseFragment) pages.primary(SheetPage.DEFENSE);
        if (defenseFragment != null && defenseFragment.isVisible()) {
            updateDefenseFragment(true);
        }
        final SkillsFragment skillsFragment = (SkillsFragment) pages.primary(SheetPage.SKILLS);
        if (skillsFragment != null && skillsFragment.isVisible()) {
            updateSkillsFragment(true);
        }
        final OffenseFragment offenseFragment = (OffenseFragment) pages.primary(SheetPage.OFFENSE);
        if (offenseFragment != null && offenseFragment.isVisible()) {
            updateOffenseFragment(true);
        }
        final SpellsFragment spellsFragment = (SpellsFragment) pages.primary(SheetPage.SPELLS);
        if (spellsFragment != null && spellsFragment.isVisible()) {
            updateSpellsFragment();
        }
        final NotesFragment notesFragment = (NotesFragment) pages.primary(SheetPage.NOTES);
        if (notesFragment == null || !notesFragment.isVisible()) {
            return;
        }
        notesFragment.updateNotes(characterSession.currentCharacter().noteList.getAllNotes());
        notesFragment.updateCurrency(characterSession.currentCharacter().noteList.getAllResources());
        notesFragment.updateExperience(characterSession.currentCharacter().noteList.getResource(5));
    }

    void updateWrapPagesScroll(final int page, final int scrollY) {
        if (page == 3) {
            final SpellsFragment first = (SpellsFragment) pages.visibleMirrorFor(page, 0);
            final SpellsFragment second = (SpellsFragment) pages.visibleMirrorFor(page, 1);
            if (first != null) {
                first.spells_scrollView.scrollTo(0, scrollY);
            }
            if (second != null) {
                second.spells_scrollView.scrollTo(0, scrollY);
            }
            return;
        }
        if (page == 4) {
            final NotesFragment first = (NotesFragment) pages.visibleMirrorFor(page, 0);
            final NotesFragment second = (NotesFragment) pages.visibleMirrorFor(page, 1);
            if (first != null) {
                first.notes_scrollView.scrollTo(0, scrollY);
            }
            if (second != null) {
                second.notes_scrollView.scrollTo(0, scrollY);
            }
        }
    }

    void updateWrapSpellButtons(final int spellLevel, final int visibility) {
        final SpellsFragment first = (SpellsFragment) pages.visibleMirrorFor(3, 0);
        if (first != null) {
            first.toggleLevelButtons(spellLevel, visibility);
        }
        final SpellsFragment second = (SpellsFragment) pages.visibleMirrorFor(3, 1);
        if (second != null) {
            second.toggleLevelButtons(spellLevel, visibility);
        }
    }

    void setTextStyle(final TextView view, final int style) {
        view.setTypeface(android.graphics.Typeface.create(android.graphics.Typeface.SANS_SERIF, style));
        if (view instanceof EditText) {
            return;
        }
        view.setAllCaps(false);
    }
}
