package io.github.arhor.dnd.companion.ui;

import androidx.fragment.app.Fragment;

public class FragmentTracker {
    private final SheetPages pages;
    public int fragment_number;

    FragmentTracker(SheetPages pages, int i) {
        this.pages = pages;
        this.fragment_number = i;
    }

    public Fragment getFragment() {
        int i = this.fragment_number;
        if (i == 0) {
            return pages.primary(SheetPage.DEFENSE);
        }
        if (i == 1) {
            return pages.primary(SheetPage.SKILLS);
        }
        if (i == 2) {
            return pages.primary(SheetPage.OFFENSE);
        }
        if (i == 3) {
            return pages.primary(SheetPage.SPELLS);
        }
        if (i == 4) {
            return pages.primary(SheetPage.NOTES);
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
