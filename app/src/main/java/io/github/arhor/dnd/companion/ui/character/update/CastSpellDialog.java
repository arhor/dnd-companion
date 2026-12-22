package io.github.arhor.dnd.companion.ui.character.update;


import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.app.Dialog;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.RadioGroup;

import androidx.annotation.NonNull;
import androidx.core.internal.view.SupportMenu;
import androidx.fragment.app.DialogFragment;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.ui.MainActivity;

@SuppressLint({"RestrictedApi", "SetTextI18n"})
public class CastSpellDialog extends DialogFragment {
    private int maxSpellSlots;
    private int spellLevel;
    private int selectedActionId;
    private RadioButton castSpellRadioButton;
    private RadioButton regainSpellRadioButton;
    private CheckBox resetAllSpellLevelsCheckBox;
    private RadioButton resetSpellsRadioButton;

    private final RadioGroup.OnCheckedChangeListener spellCastCheckedChangeListener = (group, checkedId) -> {
        selectedActionId = checkedId;
        boolean resetSelected = getSelectedActionId() == getResetSpellsRadioButton().getId();
        if (!resetSelected) {
            getResetAllSpellLevelsCheckBox().setChecked(false);
        }
        getResetAllSpellLevelsCheckBox().setVisibility(resetSelected ? View.VISIBLE : View.INVISIBLE);
    };

    @NonNull
    @Override
    public Dialog onCreateDialog(final Bundle bundle) {
        final var activity = getActivity();
        final var builder = new AlertDialog.Builder(new ContextThemeWrapper(activity, R.style.CharacterDialog));

        if (activity instanceof MainActivity mainActivity) {
            final var dialogView = mainActivity.getLayoutInflater().inflate(R.layout.cast_spell_dialog, null);
            builder.setView(dialogView);

            castSpellRadioButton = dialogView.findViewById(R.id.cast_spell_radioButton);
            resetSpellsRadioButton = dialogView.findViewById(R.id.reset_spells_per_day_radioButton);
            regainSpellRadioButton = dialogView.findViewById(R.id.regain_spell_radioButton);
            resetAllSpellLevelsCheckBox = dialogView.findViewById(R.id.reset_all_spell_levels_checkBox);
            castSpellRadioButton.setText("Cast Level " + spellLevel + " Spell");

            final var radioGroup = dialogView.<RadioGroup>findViewById(R.id.cast_spell_radioGroup);
            radioGroup.setOnCheckedChangeListener(spellCastCheckedChangeListener);

            final var characterSpells = mainActivity.allData.spellList;
            final var slotsRemaining = characterSpells.getSpellSlotsRemaining(spellLevel);

            if (slotsRemaining == maxSpellSlots) {
                radioGroup.check(castSpellRadioButton.getId());
                regainSpellRadioButton.setTextColor(SupportMenu.CATEGORY_MASK);
                regainSpellRadioButton.setClickable(false);
            } else if (slotsRemaining == 0) {
                radioGroup.check(resetSpellsRadioButton.getId());
                castSpellRadioButton.setTextColor(SupportMenu.CATEGORY_MASK);
                castSpellRadioButton.setClickable(false);
            } else {
                radioGroup.check(castSpellRadioButton.getId());
            }

            mainActivity.setTextStyle(castSpellRadioButton, 0);
            mainActivity.setTextStyle(resetSpellsRadioButton, 0);
            mainActivity.setTextStyle(regainSpellRadioButton, 0);
            mainActivity.setTextStyle(resetAllSpellLevelsCheckBox, 0);
        }

        builder.setPositiveButton(R.string.alert_dialog_apply, (dialog, which) -> setSpellsRemaining());
        builder.setNegativeButton(R.string.alert_dialog_cancel, (dialog, which) -> {});

        return builder.create();
    }

    public void setSpellsRemaining() {
        if (getActivity() instanceof MainActivity activity) {
            final var characterSpells = activity.allData.spellList;

            if (selectedActionId == castSpellRadioButton.getId()) {
                if (characterSpells.getSpellSlotsRemaining(spellLevel) > 0) {
                    characterSpells.castSpell(spellLevel);
                }
            } else if (selectedActionId == regainSpellRadioButton.getId()) {
                if (characterSpells.getSpellSlotsRemaining(spellLevel) < maxSpellSlots) {
                    characterSpells.restoreSpell(spellLevel);
                }
            } else if (resetAllSpellLevelsCheckBox.isChecked()) {
                for (int level = 1; level < 10; level++) {
                    activity.resetRemainingSlots(level);
                }
            } else {
                activity.resetRemainingSlots(spellLevel);
            }
            activity.updateSpellFragmentSpellsRemaining();
        }
    }

    public RadioGroup.OnCheckedChangeListener getSpellCastCheckedChangeListener() {
        return spellCastCheckedChangeListener;
    }

    public int getMaxSpellSlots() {
        return maxSpellSlots;
    }

    public void setMaxSpellSlots(int maxSpellSlots) {
        this.maxSpellSlots = maxSpellSlots;
    }

    public int getSpellLevel() {
        return spellLevel;
    }

    public void setSpellLevel(int spellLevel) {
        this.spellLevel = spellLevel;
    }

    public int getSelectedActionId() {
        return selectedActionId;
    }

    public void setSelectedActionId(int selectedActionId) {
        this.selectedActionId = selectedActionId;
    }

    public RadioButton getCastSpellRadioButton() {
        return castSpellRadioButton;
    }

    public void setCastSpellRadioButton(RadioButton castSpellRadioButton) {
        this.castSpellRadioButton = castSpellRadioButton;
    }

    public RadioButton getRegainSpellRadioButton() {
        return regainSpellRadioButton;
    }

    public void setRegainSpellRadioButton(RadioButton regainSpellRadioButton) {
        this.regainSpellRadioButton = regainSpellRadioButton;
    }

    public CheckBox getResetAllSpellLevelsCheckBox() {
        return resetAllSpellLevelsCheckBox;
    }

    public void setResetAllSpellLevelsCheckBox(CheckBox resetAllSpellLevelsCheckBox) {
        this.resetAllSpellLevelsCheckBox = resetAllSpellLevelsCheckBox;
    }

    public RadioButton getResetSpellsRadioButton() {
        return resetSpellsRadioButton;
    }

    public void setResetSpellsRadioButton(RadioButton resetSpellsRadioButton) {
        this.resetSpellsRadioButton = resetSpellsRadioButton;
    }
}
