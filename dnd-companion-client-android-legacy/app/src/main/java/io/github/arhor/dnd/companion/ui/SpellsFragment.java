package io.github.arhor.dnd.companion.ui;

import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Bundle;
import android.util.Log;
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

import java.util.Objects;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.domain.Character;
import io.github.arhor.dnd.companion.domain.CharacterSpells;

@SuppressLint({"DiscouragedApi", "SetTextI18n"})
public class SpellsFragment extends Fragment {
    private static final String TAG = "SpellsFragment";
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
    public View onCreateView(
        final LayoutInflater inflater,
        final ViewGroup container,
        final Bundle savedInstanceState
    ) {
        final View viewInflate = inflater.inflate(R.layout.spells_fragment, container, false);

        this.selfReference = this;

        if (getActivity() instanceof MainActivity activity) {
            final Resources resources = getResources();
            final String pkgName = activity.getPackageName();
            final CharacterSpells charSpells = activity.allData.spellList;

            for (int spellLvl = 0; spellLvl < SPELL_LEVEL_COUNT; spellLvl++) {
                spellLevelButtons[spellLvl] = viewInflate.findViewById(resources.getIdentifier("spell_level" + spellLvl + "_button", "id", pkgName));
                spellLevelButtons[spellLvl].setOnClickListener(spellLevelClickListener);
                spellLevelLayouts[spellLvl] = viewInflate.findViewById(resources.getIdentifier("spell_level" + spellLvl + "_layout", "id", pkgName));

                if (spellLvl > 0) {
                    spellsPerDayButton[spellLvl] = viewInflate.findViewById(resources.getIdentifier("spell_level" + spellLvl + "_per_day_button", "id", pkgName));
                    spellsPerDayButton[spellLvl].setOnClickListener(this.spellLevelPerDayClickListener);
                }

                int spellBtnIdx = 0;
                while (spellBtnIdx < SPELL_BUTTONS_PER_LEVEL) {
                    int spellSlotIdx = spellBtnIdx + 1;

                    spellButtons[spellLvl][spellBtnIdx] = viewInflate.findViewById(resources.getIdentifier("spell_level" + spellLvl + "_slot" + spellSlotIdx + "_button", "id", pkgName));
                    spellButtons[spellLvl][spellBtnIdx].setOnLongClickListener(spellNameLongClickListener);

                    if (spellBtnIdx < SPELL_ENTRY_BUTTON_COUNT) {
                        spellButtons[spellLvl][spellBtnIdx].setOnClickListener(spellPreparedClickListener);
                    }
                    spellBtnIdx = spellSlotIdx;
                }
                updateSpellNames(
                    spellLvl,
                    charSpells.getSlotsUsed(spellLvl),
                    charSpells.getLevelSpellNames(spellLvl),
                    charSpells.getLevelSpellsPrepared(spellLvl)
                );
            }

            updateSpellsPerLevel(activity.allData, activity.spellsPerLevel);
            setAllSpellLevelButtons(charSpells.getAllSpellLevelsShown());

            spell_attack_textView = viewInflate.findViewById(R.id.spell_attack_textView);
            activity.setTextStyle(spell_attack_textView, Typeface.BOLD);

            spell_dc_textView = viewInflate.findViewById(R.id.spell_dc_textView);
            activity.setTextStyle(spell_dc_textView, Typeface.BOLD);

            caster_level_textView = viewInflate.findViewById(R.id.caster_level_textView);
            activity.setTextStyle(caster_level_textView, Typeface.BOLD);

            spell_attack_button = viewInflate.findViewById(R.id.spell_attack_button);
            spell_attack_button.setOnLongClickListener(spellSettingsLongClickListener);
            activity.setTextStyle(spell_attack_button, Typeface.NORMAL);

            spell_dc_button = viewInflate.findViewById(R.id.spell_dc_button);
            spell_dc_button.setOnLongClickListener(spellSettingsLongClickListener);
            activity.setTextStyle(spell_dc_button, Typeface.NORMAL);

            caster_level_button = viewInflate.findViewById(R.id.caster_level_button);
            caster_level_button.setOnLongClickListener(spellSettingsLongClickListener);
            activity.setTextStyle(caster_level_button, Typeface.NORMAL);

            for (int spellLvl = 0; spellLvl < SPELL_LEVEL_COUNT; spellLvl++) {
                final Button spellLvlBtn = spellLevelButtons[spellLvl];
                if (spellLvlBtn != null) {
                    activity.setTextStyle(spellLvlBtn, Typeface.NORMAL);
                }

                if (spellLvl > 0) {
                    activity.setTextStyle(spellsPerDayButton[spellLvl], Typeface.BOLD);
                }
                for (int i5 = 0; i5 < SPELL_BUTTONS_PER_LEVEL; i5++) {
                    activity.setTextStyle(spellButtons[spellLvl][i5], Typeface.NORMAL);
                }
            }
            updateSpellStats(activity.allData);
            ScrollView scrollView = viewInflate.findViewById(R.id.spells_scrollView);
            this.spells_scrollView = scrollView;
            scrollView.getViewTreeObserver().addOnScrollChangedListener(this.spellsScrollListener);
            if (savedInstanceState != null) {
                boolean z = savedInstanceState.getBoolean("wrap_mirror");
                this.wrap_mirror = z;
                if (!z) {
                    activity.spells_fragment = this;
                }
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

    public void setAllSpellLevelButtons(final boolean[] visibilityFlags) {
        final var levelCount = spellLevelLayouts.length;
        final var flagsCount = visibilityFlags.length;

        if (levelCount != flagsCount) {
            Log.e(TAG, "Expected " + levelCount + " visibility flags, but got " + flagsCount + ".");
        }

        for (int i = 0; i < levelCount; i++) {
            final var layout = spellLevelLayouts[i];
            if (layout != null) {
                final var isVisible = visibilityFlags[i];

                layout.setVisibility(isVisible ? View.VISIBLE : View.GONE);
            }
        }
    }

    public void toggleLevelButtons(final int spellLvl, final int visibility) {
        final var index = Objects.checkIndex(spellLvl, spellLevelLayouts.length);
        final var layout = spellLevelLayouts[index];

        if (layout != null) {
            layout.setVisibility(visibility);
        }
    }

    public void updateSpellStats(final Character character) {
        final int spellAbilityMod = character.abilityScores.getMod(character.castingStatCode);
        final int spellAttackBonus = character.proficiencyBonus + spellAbilityMod + character.miscSpellAttackBonus;
        final int spellDc = character.proficiencyBonus + 8 + spellAbilityMod + character.miscSpellDCBonus;

        final String attackBonusText;
        if (spellAttackBonus > 0) {
            attackBonusText = "+" + spellAttackBonus;
        } else if (spellAttackBonus < 0) {
            attackBonusText = "-" + spellAttackBonus;
        } else {
            attackBonusText = Integer.toString(spellAttackBonus);
        }

        final String spellDcText = Integer.toString(spellDc);

        final String casterLvlText =
            character.spellList.getCasterLevel() >= 0
                ? Integer.toString(character.spellList.getCasterLevel())
                : "";

        spell_attack_textView.setText(attackBonusText);
        spell_dc_textView.setText(spellDcText);
        caster_level_textView.setText(casterLvlText);
        caster_level_button.setText("C Level");
    }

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
