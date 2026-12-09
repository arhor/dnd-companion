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
public class CreationWizardSorcererOriginDialog extends DialogFragment {
    public TextView choose_origin_textView;
    public boolean continue_wizard;
    public String origin_info;
    public TextView origin_info_textView;
    public RadioGroup origin_radioGroup;
    public RadioButton[] origin_button = new RadioButton[3];
    public RadioGroup.OnCheckedChangeListener originCheckedChangeListener = new RadioGroup.OnCheckedChangeListener() { // from class: io.github.arhor.dnd.companion.ui.creationwizard.CreationWizardSorcererOriginDialog.2
        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            if (i == CreationWizardSorcererOriginDialog.this.origin_button[0].getId()) {
                CreationWizardSorcererOriginDialog.this.origin_info = "Know Draconic\nBonus when speaking with dragons\nIncreased HP & Natural Armor";
            } else if (i == CreationWizardSorcererOriginDialog.this.origin_button[1].getId()) {
                CreationWizardSorcererOriginDialog.this.origin_info = "Your spells can cause a wild magic surge\nGain advantage on one attack, save or check per day";
            } else {
                CreationWizardSorcererOriginDialog.this.origin_info = "Know Primordial\nGain flight when spellcasting";
            }
            CreationWizardSorcererOriginDialog.this.origin_info_textView.setText(CreationWizardSorcererOriginDialog.this.origin_info);
        }
    };

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.creation_wizard_sorcerer_origin_dialog, null);
        builder.setView(viewInflate);
        MainActivity mainActivity = (MainActivity) getActivity();
        this.origin_info_textView = viewInflate.findViewById(R.id.origin_info_textView);
        this.origin_button[0] = viewInflate.findViewById(R.id.origin1_radioButton);
        this.origin_button[1] = viewInflate.findViewById(R.id.origin2_radioButton);
        this.origin_button[2] = viewInflate.findViewById(R.id.origin3_radioButton);
        RadioGroup radioGroup = viewInflate.findViewById(R.id.sorcerous_origin_radioGroup);
        this.origin_radioGroup = radioGroup;
        radioGroup.setOnCheckedChangeListener(this.originCheckedChangeListener);
        this.origin_radioGroup.check(this.origin_button[0].getId());
        TextView textView = viewInflate.findViewById(R.id.choose_origin_textView);
        this.choose_origin_textView = textView;
        mainActivity.setTextStyle(textView, 1);
        mainActivity.setTextStyle(this.origin_button[0], 0);
        mainActivity.setTextStyle(this.origin_button[1], 0);
        mainActivity.setTextStyle(this.origin_button[2], 0);
        mainActivity.setTextStyle(this.origin_info_textView, 0);
        builder.setPositiveButton(R.string.alert_dialog_ok, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.creationwizard.CreationWizardSorcererOriginDialog.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                CreationWizardSorcererOriginDialog.this.setOrigin();
            }
        });
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setCancelable(false);
        alertDialogCreate.setCanceledOnTouchOutside(false);
        return alertDialogCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOrigin() {
        String str;
        MainActivity mainActivity = (MainActivity) getActivity();
        if (this.origin_radioGroup.getCheckedRadioButtonId() == this.origin_button[0].getId()) {
            mainActivity.allData.classTracker.setArchetype(10, 0);
            mainActivity.allData.noteList.appendNote(4, "Draconic\n");
            mainActivity.allData.maxHealth++;
            mainActivity.allData.currentHealth = mainActivity.allData.maxHealth;
            mainActivity.allData.armorBonus = 13;
            mainActivity.allData.maxDex = 10;
            mainActivity.allData.saveToDB |= 6;
            str = "Sorcerer Archetype: Draconic\n• You know Draconic and gain double your proficiency bonus on Cha checks when speaking with dragons\n• Gain 1 extra hp per level, and grow scales which have an AC of 13 when you aren't wearing armor";
        } else if (this.origin_radioGroup.getCheckedRadioButtonId() == this.origin_button[1].getId()) {
            mainActivity.allData.classTracker.setArchetype(10, 1);
            str = "Sorcerer Archetype: Wild\n• You can randomly cause a wild magic surge after casting a 1st level or higher spell\n• Gain advantage on one attack roll, saving throw or ability check per day";
        } else {
            mainActivity.allData.classTracker.setArchetype(10, 2);
            mainActivity.allData.noteList.appendNote(4, "Primordial");
            str = "• Sorcerer Archetype: Storm\n• You know Primordial\n• You can fly 10ft without provoking as a bonus action when you cast a non-cantrip spell";
        }
        mainActivity.allData.noteList.replacePartOfNote(0, "Sorcerer Archetype:", str);
        if (this.continue_wizard) {
            mainActivity.characterWizardVariantHumanCheck();
        } else {
            mainActivity.updateAllFragments();
        }
    }
}
