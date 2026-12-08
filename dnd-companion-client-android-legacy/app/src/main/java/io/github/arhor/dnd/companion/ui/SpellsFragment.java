package io.github.arhor.dnd.companion.ui;

import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.domain.Character;

public class SpellsFragment extends Fragment {
    private static final int SPELL_LEVEL_COUNT = 10;
    private static final int SPELL_BUTTONS_PER_LEVEL = 26;
    private static final int SPELL_ENTRY_BUTTON_COUNT = SPELL_BUTTONS_PER_LEVEL - 1;
    private static final int SPELL_LEVEL_RESOURCE_NAME_BEGIN_INDEX = 11;
    private static final int SPELL_LEVEL_RESOURCE_NAME_END_INDEX = 12;

    Button caster_level_button;
    TextView caster_level_textView;
    SpellsFragment selfReference;
    Button spell_attack_button;
    TextView spell_attack_textView;
    Button spell_dc_button;
    TextView spell_dc_textView;
    ScrollView spells_scrollView;
    Button[] spellLevelButtons = new Button[SPELL_LEVEL_COUNT];
    Button[][] spellButtons = new Button[SPELL_LEVEL_COUNT][SPELL_BUTTONS_PER_LEVEL];
    Button[] spellsPerDayButton = new Button[SPELL_LEVEL_COUNT];
    LinearLayout[] spellLevelLayouts = new LinearLayout[SPELL_LEVEL_COUNT];
    boolean wrap_mirror = false;
    int wrap_position = -1;

    private final View.OnClickListener spellLevelClickListener = view -> {
        if (getActivity() instanceof MainActivity activity) {
            final Resources resources = getResources();
            final String resEntryName = resources.getResourceEntryName(view.getId());

            activity.onSpellLevelButtonPress(resEntryName);
        }
    };

    private final View.OnClickListener spellLevelPerDayClickListener = view -> {
        if (getActivity() instanceof MainActivity activity) {
            final Resources resources = getResources();
            final String resEntryName = resources.getResourceEntryName(view.getId());
            final int spellLevel = spellLevelFromResourceName(resEntryName);

            if (spellLevel >= 0) {
                activity.onSpellLevelPerDayButtonPress(spellLevel, activity.allData.spellList.max_spell_slots[spellLevel]);
            }
        }
    };

    private final View.OnLongClickListener spellSettingsLongClickListener = view -> {
        if (getActivity() instanceof MainActivity activity) {
            activity.onSpellSettingsButtonPress();
        }
        return false;
    };

    private final View.OnLongClickListener spellNameLongClickListener = view -> {
        if (getActivity() instanceof MainActivity activity) {
            final Resources resources = getResources();
            final String resEntryName = resources.getResourceEntryName(view.getId());

            activity.onSpellNameButtonPress(resEntryName);
        }
        return true;
    };

    private final View.OnClickListener spellPreparedClickListener = view -> {
        view.setAlpha(
            view.getAlpha() < 1.0f
                ? 1.0f
                : 0.5f
        );

        if (getActivity() instanceof MainActivity activity) {
            final Resources resources = getResources();
            final String resEntryName = resources.getResourceEntryName(view.getId());

            activity.onSpellPreparePress(resEntryName);
        }
    };

    private final ViewTreeObserver.OnScrollChangedListener spellsScrollListener = () -> {
        if (selfReference.isVisible() && getActivity() instanceof MainActivity activity) {
            activity.updateWrapPagesScroll(3, spells_scrollView.getScrollY());
        }
    };

    @Override
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.spells_fragment, viewGroup, false);
        this.selfReference = this;
        MainActivity mainActivity = (MainActivity) getActivity();
        for (int i = 0; i < SPELL_LEVEL_COUNT; i++) {
            this.spellLevelButtons[i] = viewInflate.findViewById(getResources().getIdentifier("spell_level" + i + "_button", "id", getActivity().getPackageName()));
            this.spellLevelButtons[i].setOnClickListener(this.spellLevelClickListener);
            this.spellLevelLayouts[i] = viewInflate.findViewById(getResources().getIdentifier("spell_level" + i + "_layout", "id", getActivity().getPackageName()));
            if (i > 0) {
                this.spellsPerDayButton[i] = viewInflate.findViewById(getResources().getIdentifier("spell_level" + i + "_per_day_button", "id", getActivity().getPackageName()));
                this.spellsPerDayButton[i].setOnClickListener(this.spellLevelPerDayClickListener);
            }
            int i2 = 0;
            while (i2 < SPELL_BUTTONS_PER_LEVEL) {
                int i3 = i2 + 1;
                this.spellButtons[i][i2] = viewInflate.findViewById(getResources().getIdentifier("spell_level" + i + "_slot" + i3 + "_button", "id", getActivity().getPackageName()));
                this.spellButtons[i][i2].setOnLongClickListener(this.spellNameLongClickListener);
                if (i2 < SPELL_ENTRY_BUTTON_COUNT) {
                    this.spellButtons[i][i2].setOnClickListener(this.spellPreparedClickListener);
                }
                i2 = i3;
            }
            updateSpellNames(i, mainActivity.allData.spellList.getSlotsUsed(i), mainActivity.allData.spellList.getLevelSpellNames(i), mainActivity.allData.spellList.getLevelSpellsPrepared(i));
        }
        updateSpellsPerLevel(mainActivity.allData, mainActivity.spellsPerLevel);
        setAllSpellLevelButtons(mainActivity.allData.spellList.getAllSpellLevelsShown());
        this.spell_attack_textView = viewInflate.findViewById(R.id.spell_attack_textView);
        this.spell_dc_textView = viewInflate.findViewById(R.id.spell_dc_textView);
        this.caster_level_textView = viewInflate.findViewById(R.id.caster_level_textView);
        this.spell_attack_button = viewInflate.findViewById(R.id.spell_attack_button);
        this.spell_dc_button = viewInflate.findViewById(R.id.spell_dc_button);
        this.caster_level_button = viewInflate.findViewById(R.id.caster_level_button);
        this.spell_attack_button.setOnLongClickListener(this.spellSettingsLongClickListener);
        this.spell_dc_button.setOnLongClickListener(this.spellSettingsLongClickListener);
        this.caster_level_button.setOnLongClickListener(this.spellSettingsLongClickListener);
        mainActivity.setType(this.spell_attack_textView, 1);
        mainActivity.setType(this.spell_dc_textView, 1);
        mainActivity.setType(this.caster_level_textView, 1);
        mainActivity.setType(this.spell_attack_button, 0);
        mainActivity.setType(this.spell_dc_button, 0);
        mainActivity.setType(this.caster_level_button, 0);
        for (int i4 = 0; i4 < SPELL_LEVEL_COUNT; i4++) {
            mainActivity.setType(this.spellLevelButtons[i4], 0);
            if (i4 > 0) {
                mainActivity.setType(this.spellsPerDayButton[i4], 1);
            }
            for (int i5 = 0; i5 < SPELL_BUTTONS_PER_LEVEL; i5++) {
                mainActivity.setType(this.spellButtons[i4][i5], 0);
            }
        }
        initializeAttackButtons();
        ScrollView scrollView = viewInflate.findViewById(R.id.spells_scrollView);
        this.spells_scrollView = scrollView;
        scrollView.getViewTreeObserver().addOnScrollChangedListener(this.spellsScrollListener);
        if (bundle != null) {
            boolean z = bundle.getBoolean("wrap_mirror");
            this.wrap_mirror = z;
            if (!z) {
                mainActivity.spells_fragment = this;
            }
        }
        return viewInflate;
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("wrap_mirror", this.wrap_mirror);
        bundle.putInt("wrap_position", this.wrap_position);
    }

    public void setAllSpellLevelButtons(boolean[] zArr) {
        for (int i = 0; i < SPELL_LEVEL_COUNT; i++) {
            this.spellLevelLayouts[i].setVisibility(zArr[i] ? View.VISIBLE : View.GONE);
        }
    }

    public void toggleLevelButtons(int i, int i2) {
        this.spellLevelLayouts[i].setVisibility(i2);
    }

    public void setSpellAttackButtons(String str, String str2, String str3, String str4) {
        this.spell_attack_textView.setText(str);
        this.spell_dc_textView.setText(str2);
        this.caster_level_textView.setText(str3);
        this.caster_level_button.setText(str4);
    }

    public void initializeAttackButtons() {
        String string;
        MainActivity mainActivity = (MainActivity) getActivity();
        int mod = mainActivity.allData.abilityScores.getMod(mainActivity.allData.castingStatCode);
        int i = mainActivity.allData.proficiencyBonus + mod + mainActivity.allData.miscSpellAttackBonus;
        int i2 = mainActivity.allData.proficiencyBonus + 8 + mod + mainActivity.allData.miscSpellDCBonus;
        String string2 = Integer.toString(i);
        if (i > 0) {
            string2 = "+" + string2;
        }
        if (mainActivity.allData.spellList.getCasterLevel() < 0) {
            string = "";
        } else {
            string = Integer.toString(mainActivity.allData.spellList.getCasterLevel());
        }
        setSpellAttackButtons(string2, Integer.toString(i2), string, "C Level");
    }

    @SuppressLint("SetTextI18n")
    public void updateSpellsPerLevel(Character characterVar, int[][] iArr) {
        SpellsFragment spellsFragment;
        int[][] spellSlotTable;
        int iSpellSlotsThisLevel;
        int casterLevel = characterVar.spellList.getCasterLevel();
        int[] allSpellsRemaining = characterVar.spellList.getAllSpellsRemaining();
        int[] allCustomSlots = characterVar.spellList.getAllCustomSlots();
        int spellProgression = characterVar.spellList.getSpellProgression();
        boolean zPrimaryClassRoundsUp = characterVar.customData.primaryClassRoundsUp();
        int i = 1;
        while (i < SPELL_LEVEL_COUNT) {
            String string = Integer.toString(allSpellsRemaining[i]);
            if (spellProgression < 3) {
                spellsFragment = this;
                spellSlotTable = iArr;
                iSpellSlotsThisLevel = spellsFragment.spellSlotsThisLevel(spellSlotTable, spellProgression, casterLevel, i, zPrimaryClassRoundsUp);
            } else {
                spellsFragment = this;
                iSpellSlotsThisLevel = 0;
            }
            int i2 = i - 1;
            int i3 = allCustomSlots[i2];
            if (i3 > 0) {
                iSpellSlotsThisLevel += i3;
            }
            characterVar.spellList.max_spell_slots[i] = iSpellSlotsThisLevel;
            if (iSpellSlotsThisLevel > 0) {
                spellsFragment.spellsPerDayButton[i].setText(string + " / " + iSpellSlotsThisLevel);
                spellsFragment.spellLevelButtons[i].setVisibility(View.VISIBLE);
                spellsFragment.spellsPerDayButton[i].setVisibility(View.VISIBLE);
            } else if (allCustomSlots[i2] == -1) {
                spellsFragment.spellLevelButtons[i].setVisibility(android.view.View.VISIBLE);
                spellsFragment.spellsPerDayButton[i].setVisibility(View.GONE);
            } else {
                spellsFragment.spellLevelButtons[i].setVisibility(View.GONE);
                spellsFragment.spellsPerDayButton[i].setVisibility(android.view.View.GONE);
            }
            i++;
        }
    }

    /**
     * Extracts the spell-level digit from a resource name such as {@code spell_level3_per_day_button}.
     * Android gives each level control a distinct resource name, with the single-digit level immediately after
     * {@code spell_level}, so extracting that digit lets the click handler identify the selected level.
     *
     * @param resourceName Android resource entry name for a spell-level control
     * @return the encoded spell level
     */
    private static int spellLevelFromResourceName(final String resourceName) {
        return Integer.parseInt(
            resourceName.substring(
                SPELL_LEVEL_RESOURCE_NAME_BEGIN_INDEX,
                SPELL_LEVEL_RESOURCE_NAME_END_INDEX
            )
        );
    }

    private int spellSlotsThisLevel(
        int[][] spellSlotsTable,
        int spellProgression,
        int casterLevel,
        int spellLevel,
        boolean allowLevelOne
    ) {
        if (casterLevel <= 0) {
            return 0;
        }
        if (casterLevel > 20) {
            casterLevel = 20;
        }
        if (spellProgression == 2) {
            if (casterLevel < 3) {
                return 0;
            }
            return spellSlotsTable[spellLevel][((int) Math.floor((double) (casterLevel + 2) / 3)) - 1];
        }
        if (spellProgression != 1) {
            return spellSlotsTable[spellLevel][casterLevel - 1];
        }
        if (casterLevel < 2 && !allowLevelOne) {
            return 0;
        }
        return spellSlotsTable[spellLevel][((int) Math.floor((double) (casterLevel + 1) / 2)) - 1];
    }

    public void updateSpellNames(int i, int i2, String[] strArr, boolean[] zArr) {
        for (int i3 = 0; i3 < SPELL_ENTRY_BUTTON_COUNT; i3++) {
            if (i3 < i2) {
                this.spellButtons[i][i3].setText(strArr[i3]);
                this.spellButtons[i][i3].setVisibility(View.VISIBLE);
                if (zArr[i3]) {
                    this.spellButtons[i][i3].setAlpha(1.0f);
                } else {
                    this.spellButtons[i][i3].setAlpha(0.5f);
                }
            } else {
                this.spellButtons[i][i3].setVisibility(View.GONE);
            }
        }
        if (i2 == SPELL_ENTRY_BUTTON_COUNT) {
            this.spellButtons[i][SPELL_ENTRY_BUTTON_COUNT].setVisibility(View.GONE);
        } else {
            this.spellButtons[i][SPELL_ENTRY_BUTTON_COUNT].setVisibility(View.VISIBLE);
        }
    }

    public void updateEntireFragment(final SpellsFragment other) {
        if (other == null) {
            return;
        }
        for (int i = 0; i < SPELL_LEVEL_COUNT; i++) {
            copyVisibility(other.spellLevelLayouts[i], spellLevelLayouts[i]);
            copyVisibility(other.spellLevelButtons[i], spellLevelButtons[i]);

            if (i > 0) {
                final Button sourceSpellsPerDayBtn = other.spellsPerDayButton[i];
                final Button targetSpellsPerDayBtn = spellsPerDayButton[i];

                copyText(sourceSpellsPerDayBtn, targetSpellsPerDayBtn);
                copyVisibility(sourceSpellsPerDayBtn, targetSpellsPerDayBtn);
            }

            for (int j = 0; j < SPELL_BUTTONS_PER_LEVEL; j++) {
                final Button sourceSpellBtn = other.spellButtons[i][j];
                final Button targetSpellBtn = spellButtons[i][j];

                targetSpellBtn.setText(sourceSpellBtn.getText());
                targetSpellBtn.setVisibility(sourceSpellBtn.getVisibility());

                if (j < SPELL_ENTRY_BUTTON_COUNT) {
                    targetSpellBtn.setAlpha(sourceSpellBtn.getAlpha());
                }
            }
        }
        spells_scrollView.scrollTo(0, other.spells_scrollView.getScrollY());
        spell_attack_textView.setText(other.spell_attack_textView.getText());
        spell_dc_textView.setText(other.spell_dc_textView.getText());
        caster_level_textView.setText(other.caster_level_textView.getText());
        caster_level_button.setText(other.caster_level_button.getText());
    }

    private static void copyVisibility(final View source, final View target) {
        if (source != null && target != null) {
            target.setVisibility(source.getVisibility());
        }
    }

    private static void copyText(final TextView source, final TextView target) {
        if (source != null && target != null) {
            target.setText(source.getText());
        }
    }
}
