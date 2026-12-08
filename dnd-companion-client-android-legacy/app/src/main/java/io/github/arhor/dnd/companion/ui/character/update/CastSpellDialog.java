package io.github.arhor.dnd.companion.ui.character.update;

import android.app.AlertDialog;
import android.app.Dialog;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.RadioGroup;

import androidx.annotation.NonNull;
import androidx.core.internal.view.SupportMenu;
import androidx.fragment.app.DialogFragment;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.ui.MainActivity;

public class CastSpellDialog extends DialogFragment {
    int cast_radio;
    RadioButton cast_radioButton;
    public int max_spell_slots;
    RadioButton regain_radioButton;
    CheckBox reset_all_checkBox;
    RadioButton reset_radioButton;
    private final RadioGroup.OnCheckedChangeListener spellCastCheckedChangeListener = (radioGroup, i) -> {
        CastSpellDialog.this.cast_radio = i;
        if (CastSpellDialog.this.cast_radio != CastSpellDialog.this.reset_radioButton.getId()) {
            CastSpellDialog.this.reset_all_checkBox.setChecked(false);
        }
        CastSpellDialog.this.reset_all_checkBox.setVisibility(CastSpellDialog.this.cast_radio != CastSpellDialog.this.reset_radioButton.getId() ? 4 : 0);
    };
    public int spellLevel;
    RadioGroup spell_cast_radioGroup;

    public void cancelDialog() {
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(getActivity(), R.style.CharacterDialog));
        View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.cast_spell_dialog, (ViewGroup) null);
        builder.setView(viewInflate);
        MainActivity mainActivity = (MainActivity) getActivity();
        this.spell_cast_radioGroup = (RadioGroup) viewInflate.findViewById(R.id.cast_spell_radioGroup);
        this.cast_radioButton = (RadioButton) viewInflate.findViewById(R.id.cast_spell_radioButton);
        this.reset_radioButton = (RadioButton) viewInflate.findViewById(R.id.reset_spells_per_day_radioButton);
        this.regain_radioButton = (RadioButton) viewInflate.findViewById(R.id.regain_spell_radioButton);
        this.reset_all_checkBox = (CheckBox) viewInflate.findViewById(R.id.reset_all_spell_levels_checkBox);
        this.cast_radioButton.setText("Cast Level " + Integer.toString(this.spellLevel) + " Spell");
        this.spell_cast_radioGroup.setOnCheckedChangeListener(this.spellCastCheckedChangeListener);
        if (mainActivity.allData.spellList.getSpellsRemaining(this.spellLevel) == this.max_spell_slots) {
            this.spell_cast_radioGroup.check(this.cast_radioButton.getId());
            this.regain_radioButton.setTextColor(SupportMenu.CATEGORY_MASK);
            this.regain_radioButton.setClickable(false);
        } else if (mainActivity.allData.spellList.getSpellsRemaining(this.spellLevel) == 0) {
            this.spell_cast_radioGroup.check(this.reset_radioButton.getId());
            this.cast_radioButton.setTextColor(SupportMenu.CATEGORY_MASK);
            this.cast_radioButton.setClickable(false);
        } else {
            this.spell_cast_radioGroup.check(this.cast_radioButton.getId());
        }
        mainActivity.setTextStyle(this.cast_radioButton, 0);
        mainActivity.setTextStyle(this.reset_radioButton, 0);
        mainActivity.setTextStyle(this.regain_radioButton, 0);
        mainActivity.setTextStyle(this.reset_all_checkBox, 0);
        builder.setPositiveButton(R.string.alert_dialog_apply, (dialogInterface, i) -> CastSpellDialog.this.setSpellsRemaining());
        builder.setNegativeButton(R.string.alert_dialog_cancel, (dialogInterface, i) -> CastSpellDialog.this.cancelDialog());
        return builder.create();
    }

    public void setSpellsRemaining() {
        MainActivity mainActivity = (MainActivity) getActivity();
        if (this.cast_radio == this.cast_radioButton.getId()) {
            if (mainActivity.allData.spellList.getSpellsRemaining(this.spellLevel) > 0) {
                mainActivity.allData.spellList.castSpell(this.spellLevel);
            }
        } else if (this.cast_radio == this.regain_radioButton.getId()) {
            if (mainActivity.allData.spellList.getSpellsRemaining(this.spellLevel) < this.max_spell_slots) {
                mainActivity.allData.spellList.restoreSpell(this.spellLevel);
            }
        } else if (this.reset_all_checkBox.isChecked()) {
            for (int i = 1; i < 10; i++) {
                mainActivity.resetRemainingSlots(i);
            }
        } else {
            mainActivity.resetRemainingSlots(this.spellLevel);
        }
        mainActivity.updateSpellFragmentSpellsRemaining();
    }
}
