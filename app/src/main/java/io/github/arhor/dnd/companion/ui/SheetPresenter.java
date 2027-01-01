package io.github.arhor.dnd.companion.ui;

import android.content.res.Resources;
import android.widget.EditText;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Objects;

import androidx.fragment.app.Fragment;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.domain.Character;
import io.github.arhor.dnd.companion.domain.CharacterRules;
import io.github.arhor.dnd.companion.domain.CharacterSpells;
import io.github.arhor.dnd.companion.domain.ResourceEntry;
import io.github.arhor.dnd.companion.domain.Weapon;

/**
 * Binds the current character state to the legacy fragment views.
 *
 * <p>Business calculations are delegated to {@link CharacterRules}. This class keeps the
 * original visibility and mirror-page refresh behaviour intact.</p>
 */
final class SheetPresenter {
    private final MainActivity activity;

    SheetPresenter(final MainActivity activity) {
        this.activity = activity;
    }

    void updateSpellFragmentSpellName(final int spellLevel) {
        final SpellsFragment spellsFragment = activity.spells_fragment;
        if (spellsFragment == null || !spellsFragment.isVisible()) {
            return;
        }
        final CharacterSpells characterSpells = activity.allData.spellList;
        spellsFragment.updateSpellNames(
            spellLevel,
            characterSpells.getSlotsUsed(spellLevel),
            characterSpells.getLevelSpellNames(spellLevel),
            characterSpells.getLevelSpellsPrepared(spellLevel)
        );
        updateSpellMirror();
    }

    void updateSpellFragmentAttackTotal() {
        final SpellsFragment spellsFragment = activity.spells_fragment;
        if (spellsFragment == null || !spellsFragment.isVisible()) {
            return;
        }
        final Character character = activity.allData;
        spellsFragment.updateSpellStats(character);
        spellsFragment.updateSpellsPerLevel(character, activity.spellsPerLevel);
        updateSpellMirror();
    }

    void updateSpellFragmentSpellsRemaining() {
        final SpellsFragment spellsFragment = activity.spells_fragment;
        if (spellsFragment == null || !spellsFragment.isVisible()) {
            return;
        }
        spellsFragment.updateSpellsPerLevel(activity.allData, activity.spellsPerLevel);
        updateSpellMirror();
    }

    void updateSpellsFragment() {
        final SpellsFragment spellsFragment = activity.spells_fragment;
        if (spellsFragment == null || !spellsFragment.isVisible()) {
            return;
        }
        for (int i = 0; i < 10; i++) {
            spellsFragment.updateSpellNames(
                i,
                activity.allData.spellList.getSlotsUsed(i),
                activity.allData.spellList.getLevelSpellNames(i),
                activity.allData.spellList.getLevelSpellsPrepared(i)
            );
        }
        spellsFragment.setAllSpellLevelButtons(activity.allData.spellList.getAllSpellLevelsShown());
        updateSpellFragmentAttackTotal();
    }

    void updateSpellMirror() {
        final Fragment first = activity.wrap_fragments[0];
        if (first != null && first.isVisible()) {
            final ArrayList<FragmentTracker> layout = activity.fragmentLayout;
            if (layout.get(layout.size() - 1).fragment_number == 3) {
                ((SpellsFragment) activity.wrap_fragments[0]).updateEntireFragment(activity.spells_fragment);
            }
        }
        final Fragment second = activity.wrap_fragments[1];
        if (second != null
            && second.isVisible()
            && activity.fragmentLayout.get(0).fragment_number == 3) {
            ((SpellsFragment) activity.wrap_fragments[1]).updateEntireFragment(activity.spells_fragment);
        }
    }

    void updateOffenseFragment(final boolean updateMirrors) {
        final OffenseFragment offenseFragment = activity.offense_fragment;
        if (offenseFragment == null || !offenseFragment.isVisible()) {
            return;
        }
        final Character character = activity.allData;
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

        final Fragment first = activity.wrap_fragments[0];
        if (first != null && updateMirrors && first.isVisible()) {
            final ArrayList<FragmentTracker> layout = activity.fragmentLayout;
            if (layout.get(layout.size() - 1).fragment_number == 2) {
                ((OffenseFragment) activity.wrap_fragments[0]).updateEntireFragment(activity.offense_fragment);
            }
        }
        final Fragment second = activity.wrap_fragments[1];
        if (second != null
            && updateMirrors
            && second.isVisible()
            && activity.fragmentLayout.get(0).fragment_number == 2) {
            ((OffenseFragment) activity.wrap_fragments[1]).updateEntireFragment(activity.offense_fragment);
        }
    }

    void updateNotesEntry(final int index, final String text) {
        final Fragment first = activity.wrap_fragments[0];
        if (first != null && first.isVisible()) {
            final ArrayList<FragmentTracker> layout = activity.fragmentLayout;
            if (layout.get(layout.size() - 1).fragment_number == 4) {
                ((NotesFragment) activity.wrap_fragments[0]).notes_editText[index].setText(text);
            }
        }
        final Fragment second = activity.wrap_fragments[1];
        if (second != null
            && second.isVisible()
            && activity.fragmentLayout.get(0).fragment_number == 4) {
            ((NotesFragment) activity.wrap_fragments[1]).notes_editText[index].setText(text);
        }
    }

    void updateNotesCurrency(final int index, final int value) {
        final Fragment first = activity.wrap_fragments[0];
        if (first != null && first.isVisible()) {
            final ArrayList<FragmentTracker> layout = activity.fragmentLayout;
            if (layout.get(layout.size() - 1).fragment_number == 4) {
                if (index < 5) {
                    ((NotesFragment) activity.wrap_fragments[0]).currency_editText[index]
                        .setText(Integer.toString(value));
                } else {
                    ((NotesFragment) activity.wrap_fragments[0]).experience_editText
                        .setText(Integer.toString(value));
                }
            }
        }
        final Fragment second = activity.wrap_fragments[1];
        if (second != null
            && second.isVisible()
            && activity.fragmentLayout.get(0).fragment_number == 4) {
            if (index < 5) {
                ((NotesFragment) activity.wrap_fragments[1]).currency_editText[index]
                    .setText(Integer.toString(value));
            } else {
                ((NotesFragment) activity.wrap_fragments[1]).experience_editText
                    .setText(Integer.toString(value));
            }
        }
    }

    void updateStats() {
        final DefenseFragment defenseFragment = activity.defense_fragment;
        if (defenseFragment != null && defenseFragment.isVisible()) {
            updateDefenseFragment(true);
        }
        final SkillsFragment skillsFragment = activity.skills_fragment;
        if (skillsFragment != null && skillsFragment.isVisible()) {
            updateSkillsFragment(true);
        }
        final OffenseFragment offenseFragment = activity.offense_fragment;
        if (offenseFragment != null && offenseFragment.isVisible()) {
            updateOffenseFragment(true);
        }
        final SpellsFragment spellsFragment = activity.spells_fragment;
        if (spellsFragment == null || !spellsFragment.isVisible()) {
            return;
        }
        updateSpellFragmentAttackTotal();
    }

    void updateDefenseFragment(final boolean updateMirrors) {
        final DefenseFragment defenseFragment = activity.defense_fragment;
        if (defenseFragment == null || !defenseFragment.isVisible()) {
            return;
        }
        final Character character = activity.allData;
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

        final Fragment first = activity.wrap_fragments[0];
        if (first != null && updateMirrors && first.isVisible()) {
            final ArrayList<FragmentTracker> layout = activity.fragmentLayout;
            if (layout.get(layout.size() - 1).fragment_number == 0) {
                ((DefenseFragment) activity.wrap_fragments[0]).updateEntireFragment(activity.defense_fragment);
            }
        }
        final Fragment second = activity.wrap_fragments[1];
        if (second != null
            && updateMirrors
            && second.isVisible()
            && activity.fragmentLayout.get(0).fragment_number == 0) {
            ((DefenseFragment) activity.wrap_fragments[1]).updateEntireFragment(activity.defense_fragment);
        }
    }

    void updateSkillsFragment(final boolean updateMirrors) {
        final SkillsFragment skillsFragment = activity.skills_fragment;
        if (skillsFragment == null || !skillsFragment.isVisible()) {
            return;
        }
        final Character character = activity.allData;
        for (int i = 0; i < 18; i++) {
            skillsFragment.setSkills(
                i,
                CharacterRules.calculateSkillBonus(character, i),
                character.skillInfo.getSkill(i)
            );
        }
        skillsFragment.updateAbilityMods(character.abilityScores.getAllMods());

        final Fragment first = activity.wrap_fragments[0];
        if (first != null && updateMirrors && first.isVisible()) {
            final ArrayList<FragmentTracker> layout = activity.fragmentLayout;
            if (layout.get(layout.size() - 1).fragment_number == 1) {
                ((SkillsFragment) activity.wrap_fragments[0]).updateEntireFragment(activity.skills_fragment);
            }
        }
        final Fragment second = activity.wrap_fragments[1];
        if (second != null
            && updateMirrors
            && second.isVisible()
            && activity.fragmentLayout.get(0).fragment_number == 1) {
            ((SkillsFragment) activity.wrap_fragments[1]).updateEntireFragment(activity.skills_fragment);
        }
    }

    void updateAllFragments() {
        final DefenseFragment defenseFragment = activity.defense_fragment;
        if (defenseFragment != null && defenseFragment.isVisible()) {
            updateDefenseFragment(true);
        }
        final SkillsFragment skillsFragment = activity.skills_fragment;
        if (skillsFragment != null && skillsFragment.isVisible()) {
            updateSkillsFragment(true);
        }
        final OffenseFragment offenseFragment = activity.offense_fragment;
        if (offenseFragment != null && offenseFragment.isVisible()) {
            updateOffenseFragment(true);
        }
        final SpellsFragment spellsFragment = activity.spells_fragment;
        if (spellsFragment != null && spellsFragment.isVisible()) {
            updateSpellsFragment();
        }
        final NotesFragment notesFragment = activity.notes_fragment;
        if (notesFragment == null || !notesFragment.isVisible()) {
            return;
        }
        notesFragment.updateNotes(activity.allData.noteList.getAllNotes());
        notesFragment.updateCurrency(activity.allData.noteList.getAllResources());
        notesFragment.updateExperience(activity.allData.noteList.getResource(5));
    }

    void updateWrapPagesScroll(final int page, final int scrollY) {
        if (page == 3) {
            final Fragment first = activity.wrap_fragments[0];
            if (first != null && first.isVisible()) {
                final ArrayList<FragmentTracker> layout = activity.fragmentLayout;
                if (layout.get(layout.size() - 1).fragment_number == page) {
                    ((SpellsFragment) activity.wrap_fragments[0]).spells_scrollView.scrollTo(0, scrollY);
                }
            }
            final Fragment second = activity.wrap_fragments[1];
            if (second != null
                && second.isVisible()
                && activity.fragmentLayout.get(0).fragment_number == page) {
                ((SpellsFragment) activity.wrap_fragments[1]).spells_scrollView.scrollTo(0, scrollY);
            }
            return;
        }
        if (page == 4) {
            final Fragment first = activity.wrap_fragments[0];
            if (first != null && first.isVisible()) {
                final ArrayList<FragmentTracker> layout = activity.fragmentLayout;
                if (layout.get(layout.size() - 1).fragment_number == page) {
                    ((NotesFragment) activity.wrap_fragments[0]).notes_scrollView.scrollTo(0, scrollY);
                }
            }
            final Fragment second = activity.wrap_fragments[1];
            if (second != null
                && second.isVisible()
                && activity.fragmentLayout.get(0).fragment_number == page) {
                ((NotesFragment) activity.wrap_fragments[1]).notes_scrollView.scrollTo(0, scrollY);
            }
        }
    }

    void updateWrapSpellButtons(final int spellLevel, final int visibility) {
        final Fragment first = activity.wrap_fragments[0];
        if (first != null && first.isVisible()) {
            final ArrayList<FragmentTracker> layout = activity.fragmentLayout;
            if (layout.get(layout.size() - 1).fragment_number == 3) {
                ((SpellsFragment) activity.wrap_fragments[0]).toggleLevelButtons(spellLevel, visibility);
            }
        }
        final Fragment second = activity.wrap_fragments[1];
        if (second != null
            && second.isVisible()
            && activity.fragmentLayout.get(0).fragment_number == 3) {
            ((SpellsFragment) activity.wrap_fragments[1]).toggleLevelButtons(spellLevel, visibility);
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
