package io.github.arhor.dnd.companion.ui;

import android.annotation.SuppressLint;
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

import java.lang.reflect.Array;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.domain.Character;

public class SpellsFragment extends Fragment {
    Button caster_level_button;
    TextView caster_level_textView;
    SpellsFragment selfReference;
    Button spell_attack_button;
    TextView spell_attack_textView;
    Button spell_dc_button;
    TextView spell_dc_textView;
    ScrollView spells_scrollView;
    Button[] spellLevelButtons = new Button[10];
    Button[][] spellButtons = (Button[][]) Array.newInstance(Button.class, 10, 26);
    Button[] spellsPerDayButton = new Button[10];
    LinearLayout[] spellLevelLayouts = new LinearLayout[10];
    boolean wrap_mirror = false;
    int wrap_position = -1;

    private final View.OnClickListener spellLevelClickListener = view -> ((MainActivity) getActivity()).onSpellLevelButtonPress(getResources().getResourceEntryName(view.getId()));

    private final View.OnClickListener spellLevelPerDayClickListener = view -> {
        MainActivity mainActivity = (MainActivity) getActivity();
        int i = Integer.parseInt(getResources().getResourceEntryName(view.getId()).substring(11, 12));
        mainActivity.onSpellLevelPerDayButtonPress(i, mainActivity.allData.spellList.max_spell_slots[i]);
    };

    private final View.OnLongClickListener spellSettingsLongClickListener = view -> {
        ((MainActivity) getActivity()).onSpellSettingsButtonPress();
        return false;
    };

    private final View.OnLongClickListener spellNameLongClickListener = view -> {
        ((MainActivity) getActivity()).onSpellNameButtonPress(getResources().getResourceEntryName(view.getId()));
        return true;
    };

    private final View.OnClickListener spellPreparedClickListener = view -> {
        if (view.getAlpha() < 1.0f) {
            view.setAlpha(1.0f);
        } else {
            view.setAlpha(0.5f);
        }
        ((MainActivity) getActivity()).onSpellPreparePress(getResources().getResourceEntryName(view.getId()));
    };

    private final ViewTreeObserver.OnScrollChangedListener spellsScrollListener = () -> {
        if (selfReference.isVisible()) {
            ((MainActivity) getActivity()).updateWrapPagesScroll(3, spells_scrollView.getScrollY());
        }
    };

    @Override
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.spells_fragment, viewGroup, false);
        this.selfReference = this;
        MainActivity mainActivity = (MainActivity) getActivity();
        for (int i = 0; i < 10; i++) {
            this.spellLevelButtons[i] = viewInflate.findViewById(getResources().getIdentifier("spell_level" + i + "_button", "id", getActivity().getPackageName()));
            this.spellLevelButtons[i].setOnClickListener(this.spellLevelClickListener);
            this.spellLevelLayouts[i] = viewInflate.findViewById(getResources().getIdentifier("spell_level" + i + "_layout", "id", getActivity().getPackageName()));
            if (i > 0) {
                this.spellsPerDayButton[i] = viewInflate.findViewById(getResources().getIdentifier("spell_level" + i + "_per_day_button", "id", getActivity().getPackageName()));
                this.spellsPerDayButton[i].setOnClickListener(this.spellLevelPerDayClickListener);
            }
            int i2 = 0;
            while (i2 < 26) {
                int i3 = i2 + 1;
                this.spellButtons[i][i2] = viewInflate.findViewById(getResources().getIdentifier("spell_level" + i + "_slot" + i3 + "_button", "id", getActivity().getPackageName()));
                this.spellButtons[i][i2].setOnLongClickListener(this.spellNameLongClickListener);
                if (i2 < 25) {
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
        for (int i4 = 0; i4 < 10; i4++) {
            mainActivity.setType(this.spellLevelButtons[i4], 0);
            if (i4 > 0) {
                mainActivity.setType(this.spellsPerDayButton[i4], 1);
            }
            for (int i5 = 0; i5 < 26; i5++) {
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
        for (int i = 0; i < 10; i++) {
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
        while (i < 10) {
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
        for (int i3 = 0; i3 < 25; i3++) {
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
        if (i2 == 25) {
            this.spellButtons[i][25].setVisibility(View.GONE);
        } else {
            this.spellButtons[i][25].setVisibility(View.VISIBLE);
        }
    }

    public void updateEntireFragment(SpellsFragment spellsFragment) {
        if (spellsFragment != null) {
            for (int i = 0; i < 10; i++) {
                this.spellLevelLayouts[i].setVisibility(spellsFragment.spellLevelLayouts[i].getVisibility());
                this.spellLevelButtons[i].setVisibility(spellsFragment.spellLevelButtons[i].getVisibility());
                if (i > 0) {
                    this.spellsPerDayButton[i].setText(spellsFragment.spellsPerDayButton[i].getText());
                    this.spellsPerDayButton[i].setVisibility(spellsFragment.spellsPerDayButton[i].getVisibility());
                }
                for (int i2 = 0; i2 < 26; i2++) {
                    this.spellButtons[i][i2].setText(spellsFragment.spellButtons[i][i2].getText());
                    this.spellButtons[i][i2].setVisibility(spellsFragment.spellButtons[i][i2].getVisibility());
                    if (i2 < 25) {
                        this.spellButtons[i][i2].setAlpha(spellsFragment.spellButtons[i][i2].getAlpha());
                    }
                }
            }
            this.spells_scrollView.scrollTo(0, spellsFragment.spells_scrollView.getScrollY());
            this.spell_attack_textView.setText(spellsFragment.spell_attack_textView.getText());
            this.spell_dc_textView.setText(spellsFragment.spell_dc_textView.getText());
            this.caster_level_textView.setText(spellsFragment.caster_level_textView.getText());
            this.caster_level_button.setText(spellsFragment.caster_level_button.getText());
        }
    }
}
