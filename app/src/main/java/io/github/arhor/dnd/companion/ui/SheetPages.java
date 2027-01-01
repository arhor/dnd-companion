package io.github.arhor.dnd.companion.ui;

import android.util.Log;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.viewpager.widget.ViewPager;

import java.util.ArrayList;
import java.util.EnumMap;

import io.github.arhor.dnd.companion.character.CharacterSession;
import io.github.arhor.dnd.companion.domain.Character;

/**
 * Owns the legacy page fragments, their mirror copies, and the pager that displays them.
 *
 * <p>Only UI plumbing uses this class. Dialogs and sheet fragments interact with the
 * activity through actions rather than reaching into the page registry.</p>
 */
final class SheetPages {
    private final MainActivity activity;
    private final CharacterSession characterSession;

    private final DefenseFragment defenseFragment = new DefenseFragment();
    private final SkillsFragment skillsFragment = new SkillsFragment();
    private final OffenseFragment offenseFragment = new OffenseFragment();
    private final SpellsFragment spellsFragment = new SpellsFragment();
    private final NotesFragment notesFragment = new NotesFragment();

    private final Fragment[] wrapFragments = new Fragment[2];
    private ArrayList<FragmentTracker> fragmentLayout = new ArrayList<>(5);
    private FragmentStatePagerAdapter pagerAdapter;
    private ViewPager pager;
    private boolean waitForInput;

    SheetPages(final MainActivity activity, final CharacterSession characterSession) {
        this.activity = activity;
        this.characterSession = characterSession;
    }

    void initialize() {
        setPages();
        this.pagerAdapter = new ScreenSlidePagerAdapter(this);
    }

    void bindPager(final ViewPager pager) {
        this.pager = pager;
        pager.setAdapter(pagerAdapter);
        pager.setOffscreenPageLimit(6);
        pager.setCurrentItem(1);
    }

    ViewPager pager() {
        return pager;
    }

    androidx.fragment.app.FragmentManager fragmentManager() {
        return activity.getSupportFragmentManager();
    }

    int layoutSize() {
        return fragmentLayout.size();
    }

    private final EnumMap<SheetPage, Fragment> restoredFragments =
        new EnumMap<>(SheetPage.class);

    /**
     * Records the fragment instance that currently backs a primary page. Android may
     * restore a new instance after recreation, so the newest registration must win.
     */
    void register(final SheetPage page, final Fragment fragment) {
        restoredFragments.put(page, fragment);
    }

    Fragment primary(final SheetPage page) {
        final Fragment restored = restoredFragments.get(page);
        if (restored != null) {
            return restored;
        }
        if (page == SheetPage.DEFENSE) {
            return defenseFragment;
        }
        if (page == SheetPage.SKILLS) {
            return skillsFragment;
        }
        if (page == SheetPage.OFFENSE) {
            return offenseFragment;
        }
        if (page == SheetPage.SPELLS) {
            return spellsFragment;
        }
        if (page == SheetPage.NOTES) {
            return notesFragment;
        }
        return null;
    }

    Fragment primary(final int pageNumber) {
        if (pageNumber < 0 || pageNumber >= SheetPage.values().length) {
            return null;
        }
        return primary(SheetPage.values()[pageNumber]);
    }

    Fragment wrapFragment(final int index) {
        return wrapFragments[index];
    }

    void setWrapFragment(final int index, final Fragment fragment) {
        wrapFragments[index] = fragment;
    }

    ArrayList<FragmentTracker> layout() {
        return fragmentLayout;
    }

    int lastPageNumber() {
        final ArrayList<FragmentTracker> layout = fragmentLayout;
        if (layout.isEmpty()) {
            return -1;
        }
        return layout.get(layout.size() - 1).fragment_number;
    }

    int firstPageNumber() {
        final ArrayList<FragmentTracker> layout = fragmentLayout;
        if (layout.isEmpty()) {
            return -1;
        }
        return layout.get(0).fragment_number;
    }

    Fragment visibleMirrorFor(final int pageNumber, final int index) {
        final Fragment mirror = wrapFragments[index];
        if (mirror == null || !mirror.isVisible()) {
            return null;
        }
        if (index == 0 && lastPageNumber() == pageNumber) {
            return mirror;
        }
        if (index == 1 && firstPageNumber() == pageNumber) {
            return mirror;
        }
        return null;
    }

    void setPages() {
        final Character character = characterSession.currentCharacter();
        final ArrayList<FragmentTracker> pages = new ArrayList<>(5);
        for (int position = 0; position < 5; position++) {
            for (int index = 0; index < 5; index++) {
                if (character.pagePosition[index] == position + 1) {
                    pages.add(new FragmentTracker(this, index));
                }
            }
        }
        if (pages.isEmpty()) {
            for (int index = 0; index < 5; index++) {
                character.pagePosition[index] = index + 1;
            }
            setPages();
            return;
        }
        fragmentLayout = pages;
    }

    void updatePages() {
        setPages();
        try {
            if (pagerAdapter != null) {
                pagerAdapter.notifyDataSetChanged();
            }
        } catch (final Exception exception) {
            Log.w("", exception);
        }
        waitForInput = false;
        activity.updateAllFragments();
    }

    boolean isWaitingForInput() {
        return waitForInput;
    }

    void setWaitingForInput(final boolean waitingForInput) {
        this.waitForInput = waitingForInput;
    }

    FragmentTracker trackerAt(final int index) {
        return fragmentLayout.get(index);
    }
}
