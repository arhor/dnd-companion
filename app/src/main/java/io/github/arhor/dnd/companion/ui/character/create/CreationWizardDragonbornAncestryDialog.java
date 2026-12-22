package io.github.arhor.dnd.companion.ui.character.create;


import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.fragment.app.DialogFragment;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.ui.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public class CreationWizardDragonbornAncestryDialog extends DialogFragment {
    public TextView ancestry_info_textView;
    public RadioGroup ancestry_radioGroup;
    public String ancestry_type;
    public String breath_area;
    public String breath_save;
    public TextView choose_ancestry_textView;
    public String color;
    public RadioButton[] ancestry_button = new RadioButton[10];
    public RadioGroup.OnCheckedChangeListener ancestryCheckedChangeListener = new RadioGroup.OnCheckedChangeListener() { // from class: io.github.arhor.dnd.companion.ui.creationwizard.CreationWizardDragonbornAncestryDialog.2
        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            CreationWizardDragonbornAncestryDialog.this.breath_area = "30 ft line";
            CreationWizardDragonbornAncestryDialog.this.breath_save = "Dex";
            CreationWizardDragonbornAncestryDialog.this.ancestry_type = "Acid";
            if (i == CreationWizardDragonbornAncestryDialog.this.ancestry_button[0].getId()) {
                CreationWizardDragonbornAncestryDialog.this.color = "Black";
            } else if (i == CreationWizardDragonbornAncestryDialog.this.ancestry_button[1].getId()) {
                CreationWizardDragonbornAncestryDialog.this.color = "Blue";
                CreationWizardDragonbornAncestryDialog.this.ancestry_type = "Lightning";
            } else if (i == CreationWizardDragonbornAncestryDialog.this.ancestry_button[2].getId()) {
                CreationWizardDragonbornAncestryDialog.this.color = "Brass";
                CreationWizardDragonbornAncestryDialog.this.ancestry_type = "Fire";
            } else if (i == CreationWizardDragonbornAncestryDialog.this.ancestry_button[3].getId()) {
                CreationWizardDragonbornAncestryDialog.this.color = "Bronze";
                CreationWizardDragonbornAncestryDialog.this.ancestry_type = "Lightning";
            } else if (i == CreationWizardDragonbornAncestryDialog.this.ancestry_button[4].getId()) {
                CreationWizardDragonbornAncestryDialog.this.color = "Copper";
            } else if (i == CreationWizardDragonbornAncestryDialog.this.ancestry_button[5].getId()) {
                CreationWizardDragonbornAncestryDialog.this.color = "Gold";
                CreationWizardDragonbornAncestryDialog.this.breath_area = "15 ft cone";
                CreationWizardDragonbornAncestryDialog.this.ancestry_type = "Fire";
            } else if (i == CreationWizardDragonbornAncestryDialog.this.ancestry_button[6].getId()) {
                CreationWizardDragonbornAncestryDialog.this.color = "Green";
                CreationWizardDragonbornAncestryDialog.this.breath_area = "15 ft cone";
                CreationWizardDragonbornAncestryDialog.this.breath_save = "Con";
                CreationWizardDragonbornAncestryDialog.this.ancestry_type = "Poison";
            } else if (i == CreationWizardDragonbornAncestryDialog.this.ancestry_button[7].getId()) {
                CreationWizardDragonbornAncestryDialog.this.color = "Red";
                CreationWizardDragonbornAncestryDialog.this.breath_area = "15 ft cone";
                CreationWizardDragonbornAncestryDialog.this.ancestry_type = "Fire";
            } else if (i == CreationWizardDragonbornAncestryDialog.this.ancestry_button[8].getId()) {
                CreationWizardDragonbornAncestryDialog.this.color = "Silver";
                CreationWizardDragonbornAncestryDialog.this.breath_area = "15 ft cone";
                CreationWizardDragonbornAncestryDialog.this.breath_save = "Con";
                CreationWizardDragonbornAncestryDialog.this.ancestry_type = "Cold";
            } else {
                CreationWizardDragonbornAncestryDialog.this.color = "White";
                CreationWizardDragonbornAncestryDialog.this.breath_area = "15 ft cone";
                CreationWizardDragonbornAncestryDialog.this.breath_save = "Con";
                CreationWizardDragonbornAncestryDialog.this.ancestry_type = "Cold";
            }
            CreationWizardDragonbornAncestryDialog.this.ancestry_info_textView.setText("Breath Weapon: " + CreationWizardDragonbornAncestryDialog.this.breath_area + " of " + CreationWizardDragonbornAncestryDialog.this.ancestry_type + "\nGain " + CreationWizardDragonbornAncestryDialog.this.ancestry_type + " Resistance");
        }
    };

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.creation_wizard_dragonborn_ancestry_dialog, null);
        builder.setView(viewInflate);
        MainActivity mainActivity = (MainActivity) getActivity();
        this.ancestry_info_textView = viewInflate.findViewById(R.id.ancestry_info_textView);
        RadioGroup radioGroup = viewInflate.findViewById(R.id.draconic_ancestry_radioGroup);
        this.ancestry_radioGroup = radioGroup;
        radioGroup.setOnCheckedChangeListener(this.ancestryCheckedChangeListener);
        int i = 0;
        while (i < 10) {
            int i2 = i + 1;
            this.ancestry_button[i] = viewInflate.findViewById(getResources().getIdentifier("ancestry" + i2 + "_radioButton", "id", getActivity().getPackageName()));
            mainActivity.setTextStyle(this.ancestry_button[i], 0);
            i = i2;
        }
        this.ancestry_radioGroup.check(this.ancestry_button[0].getId());
        TextView textView = viewInflate.findViewById(R.id.choose_ancestry_textView);
        this.choose_ancestry_textView = textView;
        mainActivity.setTextStyle(textView, 1);
        mainActivity.setTextStyle(this.ancestry_info_textView, 0);
        builder.setPositiveButton(R.string.alert_dialog_ok, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.creationwizard.CreationWizardDragonbornAncestryDialog.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i3) {
                CreationWizardDragonbornAncestryDialog.this.setAncestry();
            }
        });
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setCancelable(false);
        alertDialogCreate.setCanceledOnTouchOutside(false);
        return alertDialogCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAncestry() {
        MainActivity mainActivity = (MainActivity) getActivity();
        int mod = mainActivity.allData.abilityScores.getMod(2) + 10;
        mainActivity.allData.noteList.replacePartOfNote(0, "Dragonborn Features:\n", "Dragonborn Features:\n" + ("• " + this.color + " Dragon\n") + ("• You can breathe a " + this.breath_area + " of " + this.ancestry_type + "(once between rests), dealing 2d6 " + this.ancestry_type + " damage, " + this.breath_save + " save for half damage (DC " + mod + "). DC = 8 + Con mod + prof\n") + ("• You resist " + this.ancestry_type + " damage\n"));
        mainActivity.characterWizardSetCustomBackground();
    }
}
