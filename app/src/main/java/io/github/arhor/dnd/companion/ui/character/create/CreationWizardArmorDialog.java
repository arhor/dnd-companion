package io.github.arhor.dnd.companion.ui.character.create;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.fragment.app.DialogFragment;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.ui.MainActivity;

public class CreationWizardArmorDialog extends DialogFragment {
    public int archetypeCode = -1;
    public RadioGroup.OnCheckedChangeListener armorRadioChangeListener = (radioGroup, i) -> {
    };
    public RadioGroup armorRadioGroup;
    public RadioButton chainRadio;
    public TextView choose_textView;
    public int classCode;
    public RadioButton leatherRadio;
    public RadioButton scaleRadio;
    public TextView shield_textView;
    public CheckBox useShieldCheckBox;

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.creation_wizard_armor_dialog, null);
        builder.setView(viewInflate);
        MainActivity mainActivity = (MainActivity) getActivity();
        this.armorRadioGroup = viewInflate.findViewById(R.id.wizard_armor_radio_group);
        this.leatherRadio = viewInflate.findViewById(R.id.leather_radio);
        this.scaleRadio = viewInflate.findViewById(R.id.scale_radio);
        this.chainRadio = viewInflate.findViewById(R.id.chain_radio);
        this.useShieldCheckBox = viewInflate.findViewById(R.id.use_shield_checkBox);
        this.choose_textView = viewInflate.findViewById(R.id.choose_armor_textView);
        this.shield_textView = viewInflate.findViewById(R.id.use_shield_textView);
        mainActivity.setTextStyle(this.leatherRadio, 0);
        mainActivity.setTextStyle(this.scaleRadio, 0);
        mainActivity.setTextStyle(this.chainRadio, 0);
        mainActivity.setTextStyle(this.useShieldCheckBox, 0);
        mainActivity.setTextStyle(this.choose_textView, 1);
        mainActivity.setTextStyle(this.shield_textView, 1);
        int i = mainActivity.allData.classTracker.data.get(0).getClassCode();
        this.classCode = i;
        if (i == 0) {
            this.archetypeCode = mainActivity.allData.classTracker.getArchetype(0);
        }
        int i2 = this.classCode;
        if (i2 == 0) {
            int i3 = this.archetypeCode;
            if (i3 == 1 || i3 == 3 || i3 == 4 || i3 == 6) {
                this.chainRadio.setVisibility(0);
            } else {
                this.chainRadio.setVisibility(8);
            }
        } else if (i2 == 9) {
            this.scaleRadio.setVisibility(0);
            this.chainRadio.setVisibility(8);
        } else {
            this.scaleRadio.setVisibility(8);
        }
        this.armorRadioGroup.setOnCheckedChangeListener(this.armorRadioChangeListener);
        builder.setPositiveButton(R.string.alert_dialog_ok, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.creationwizard.CreationWizardArmorDialog.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i4) {
                CreationWizardArmorDialog.this.setArmor();
            }
        });
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setCancelable(false);
        alertDialogCreate.setCanceledOnTouchOutside(false);
        return alertDialogCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x0095  */
    public void setArmor() {
        String str;
        MainActivity mainActivity = (MainActivity) getActivity();
        if (this.armorRadioGroup.getCheckedRadioButtonId() == this.leatherRadio.getId()) {
            mainActivity.allData.armorBonus = 11;
            mainActivity.allData.maxDex = 10;
            mainActivity.allData.noteList.appendNote(5, "leather armor\n");
        } else if (this.armorRadioGroup.getCheckedRadioButtonId() == this.scaleRadio.getId()) {
            mainActivity.allData.armorBonus = 14;
            mainActivity.allData.maxDex = 2;
            mainActivity.allData.noteList.appendNote(5, "scale mail\n");
        } else {
            mainActivity.allData.armorBonus = 16;
            mainActivity.allData.maxDex = 0;
            mainActivity.allData.noteList.appendNote(5, "chain mail\n");
        }
        String str2 = "wooden shield OR simple weapon\n";
        if (this.useShieldCheckBox.isChecked()) {
            mainActivity.allData.shieldBonus = 2;
            int i = this.classCode;
            if (i == 1 || i == 8) {
                str = "martial weapon\nshield\n";
                str2 = "martial weapon + shield OR two martial weapons\n";
            } else if (i == 6) {
                str = "wooden shield\n";
            } else {
                str2 = "";
                str = "";
            }
        } else {
            mainActivity.allData.shieldBonus = 0;
            int i2 = this.classCode;
            if (i2 == 1 || i2 == 8) {
                str = "two martial weapons\n";
                str2 = "martial weapon + shield OR two martial weapons\n";
            } else if (i2 == 6) {
                str = "simple weapon\n";
            } else {
                str2 = "";
                str = "";
            }
        }
        mainActivity.allData.noteList.replacePartOfNote(5, str2, str);
        mainActivity.allData.saveToDB |= 2;
        mainActivity.characterWizardSetName();
    }
}
