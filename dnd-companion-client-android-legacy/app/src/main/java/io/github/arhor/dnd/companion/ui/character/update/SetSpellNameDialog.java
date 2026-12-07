package io.github.arhor.dnd.companion.ui.character.update;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import androidx.fragment.app.DialogFragment;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.ui.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public class SetSpellNameDialog extends DialogFragment {
    String nameChange;
    EditText name_change_text;
    CheckBox remove_spell_checkBox;
    int spellLevel;
    int spellSlot;
    int MAX_SPELLS = 25;
    boolean newSlot = false;
    private TextWatcher nameChangeListener = new TextWatcher() { // from class: io.github.arhor.dnd.companion.ui.SetSpellNameDialog.2
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            try {
                SetSpellNameDialog.this.nameChange = charSequence.toString();
            } catch (NumberFormatException unused) {
                SetSpellNameDialog.this.nameChange = "";
            }
            if (!SetSpellNameDialog.this.remove_spell_checkBox.isChecked() || SetSpellNameDialog.this.nameChange.equals("")) {
                return;
            }
            SetSpellNameDialog.this.remove_spell_checkBox.setChecked(false);
        }
    };
    private CompoundButton.OnCheckedChangeListener removeSpellCheckedChangeListener = new CompoundButton.OnCheckedChangeListener() { // from class: io.github.arhor.dnd.companion.ui.SetSpellNameDialog.3
        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (z) {
                SetSpellNameDialog.this.nameChange = "";
                SetSpellNameDialog.this.name_change_text.setText(SetSpellNameDialog.this.nameChange);
            }
        }
    };

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(getActivity(), R.style.CharacterDialog));
        View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.set_spell_name_dialog, (ViewGroup) null);
        builder.setView(viewInflate);
        MainActivity mainActivity = (MainActivity) getActivity();
        this.name_change_text = (EditText) viewInflate.findViewById(R.id.name_edittext);
        this.remove_spell_checkBox = (CheckBox) viewInflate.findViewById(R.id.remove_spell_checkBox);
        mainActivity.setType(this.name_change_text, 0);
        mainActivity.setType(this.remove_spell_checkBox, 0);
        String spellName = mainActivity.allData.spellList.getSpellName(this.spellLevel, this.spellSlot);
        this.nameChange = spellName;
        this.name_change_text.setText(spellName);
        this.name_change_text.addTextChangedListener(this.nameChangeListener);
        this.remove_spell_checkBox.setOnCheckedChangeListener(this.removeSpellCheckedChangeListener);
        builder.setPositiveButton(R.string.alert_dialog_ok, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.SetSpellNameDialog.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                SetSpellNameDialog.this.setName();
            }
        });
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.getWindow().setSoftInputMode(4);
        return alertDialogCreate;
    }

    public void setStartingVariables(int i, int i2, int i3) {
        this.spellLevel = i;
        if (i2 < this.MAX_SPELLS) {
            this.spellSlot = i2;
            this.newSlot = false;
        } else {
            this.spellSlot = i3;
            this.newSlot = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setName() {
        MainActivity mainActivity = (MainActivity) getActivity();
        if (this.newSlot) {
            if (!this.nameChange.equals("")) {
                mainActivity.allData.spellList.addSpell(this.spellLevel, this.nameChange);
            }
        } else if (!this.nameChange.equals("")) {
            mainActivity.allData.spellList.setSpellName(this.spellLevel, this.spellSlot, this.nameChange);
        } else {
            mainActivity.allData.spellList.removeSpell(this.spellLevel, this.spellSlot);
        }
        mainActivity.updateSpellFragmentSpellName(this.spellLevel, this.spellSlot);
    }
}
