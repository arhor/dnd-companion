package io.github.arhor.dnd.companion.ui;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;

@SuppressWarnings("deprecation")
class ScreenSlidePagerAdapter extends FragmentStatePagerAdapter {
    private final SheetPages pages;

    ScreenSlidePagerAdapter(SheetPages pages) {
        super(pages.fragmentManager());
        this.pages = pages;
    }

    @Override
    public int getItemPosition(Object obj) {
        return -2;
    }

    @Override
    public Fragment getItem(int i) {
        try {
            if (i == 0) {
                final Fragment mirror = pages.layout().get(pages.layoutSize() - 1).getDuplicate(0);
                pages.setWrapFragment(0, mirror);
                return mirror;
            }
            if (i == pages.layoutSize() + 1) {
                final Fragment mirror = pages.layout().get(0).getDuplicate(1);
                pages.setWrapFragment(1, mirror);
                return mirror;
            }
            return pages.layout().get(i - 1).getFragment();
        } catch (IndexOutOfBoundsException unused) {
            pages.updatePages();
            return getItem(i);
        }
    }

    @Override
    public int getCount() {
        return pages.layoutSize() + 2;
    }
}
