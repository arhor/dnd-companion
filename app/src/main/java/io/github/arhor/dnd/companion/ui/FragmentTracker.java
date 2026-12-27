package io.github.arhor.dnd.companion.ui;

import androidx.fragment.app.Fragment;

public class FragmentTracker {
    private final MainActivity mainActivity;
    public int fragment_number;

    FragmentTracker(MainActivity mainActivity, int i) {
        this.mainActivity = mainActivity;
        this.fragment_number = i;
    }

    public Fragment getFragment() {
        int i = this.fragment_number;
        if (i == 0) {
            return mainActivity.defense_fragment;
        }
        if (i == 1) {
            return mainActivity.skills_fragment;
        }
        if (i == 2) {
            return mainActivity.offense_fragment;
        }
        if (i == 3) {
            return mainActivity.spells_fragment;
        }
        if (i == 4) {
            return mainActivity.notes_fragment;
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
