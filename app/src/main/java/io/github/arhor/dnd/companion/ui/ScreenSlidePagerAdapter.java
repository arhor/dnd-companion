package io.github.arhor.dnd.companion.ui;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;

@SuppressWarnings("deprecation")
class ScreenSlidePagerAdapter extends FragmentStatePagerAdapter {
    private final MainActivity mainActivity;

    public ScreenSlidePagerAdapter(MainActivity mainActivity, FragmentManager fragmentManager) {
        super(fragmentManager);
        this.mainActivity = mainActivity;
    }

    @Override
    public int getItemPosition(Object obj) {
        return -2;
    }

    @Override
    public Fragment getItem(int i) {
        try {
            if (i == 0) {
                mainActivity.wrap_fragments[0] = mainActivity.fragmentLayout.get(mainActivity.fragmentLayout.size() - 1).getDuplicate(0);
                return mainActivity.wrap_fragments[0];
            }
            if (i == mainActivity.fragmentLayout.size() + 1) {
                mainActivity.wrap_fragments[1] = mainActivity.fragmentLayout.get(0).getDuplicate(1);
                return mainActivity.wrap_fragments[1];
            }
            return mainActivity.fragmentLayout.get(i - 1).getFragment();
        } catch (IndexOutOfBoundsException unused) {
            mainActivity.updatePages();
            return getItem(i);
        }
    }

    @Override
    public int getCount() {
        return mainActivity.fragmentLayout.size() + 2;
    }
}
