package io.github.arhor.dnd.companion.ui.character.create;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;

import androidx.fragment.app.DialogFragment;

import java.util.List;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.ui.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public class CreationWizardSorcererMetamagicDialog extends DialogFragment {
    public int chosen_metamagic;
    public int current_level;
    public TextView metamagic_info_textView;
    public TextView metamagic_title_textView;
    public int total_metamagic;
    public CheckBox[] metamagic_checkBox = new CheckBox[8];
    public CompoundButton.OnCheckedChangeListener metamagicCheckedChangeListener = new CompoundButton.OnCheckedChangeListener() { // from class: io.github.arhor.dnd.companion.ui.creationwizard.CreationWizardSorcererMetamagicDialog.2
        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            int i = 0;
            if (z) {
                CreationWizardSorcererMetamagicDialog.this.chosen_metamagic++;
                if (CreationWizardSorcererMetamagicDialog.this.chosen_metamagic == CreationWizardSorcererMetamagicDialog.this.total_metamagic) {
                    for (int i2 = 0; i2 < 8; i2++) {
                        if (CreationWizardSorcererMetamagicDialog.this.metamagic_checkBox[i2].getVisibility() == 0 && !CreationWizardSorcererMetamagicDialog.this.metamagic_checkBox[i2].isChecked() && CreationWizardSorcererMetamagicDialog.this.metamagic_checkBox[i2].isEnabled()) {
                            CreationWizardSorcererMetamagicDialog.this.metamagic_checkBox[i2].setEnabled(false);
                        }
                    }
                }
            } else {
                if (CreationWizardSorcererMetamagicDialog.this.chosen_metamagic == CreationWizardSorcererMetamagicDialog.this.total_metamagic) {
                    for (int i3 = 0; i3 < 8; i3++) {
                        if (CreationWizardSorcererMetamagicDialog.this.metamagic_checkBox[i3].getVisibility() == 0 && !CreationWizardSorcererMetamagicDialog.this.metamagic_checkBox[i3].isChecked() && !CreationWizardSorcererMetamagicDialog.this.metamagic_checkBox[i3].isEnabled()) {
                            CreationWizardSorcererMetamagicDialog.this.metamagic_checkBox[i3].setEnabled(true);
                        }
                    }
                }
                CreationWizardSorcererMetamagicDialog.this.chosen_metamagic--;
            }
            String[] stringArray = CreationWizardSorcererMetamagicDialog.this.getResources().getStringArray(R.array.sorcerer_metamagic_descriptions);
            int i4 = 0;
            while (i < 8) {
                if (compoundButton.getId() == CreationWizardSorcererMetamagicDialog.this.metamagic_checkBox[i].getId()) {
                    i4 = i;
                    i = 8;
                }
                i++;
            }
            CreationWizardSorcererMetamagicDialog.this.metamagic_info_textView.setText(stringArray[i4]);
        }
    };

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.creation_wizard_sorcerer_metamagic_dialog, null);
        builder.setView(viewInflate);
        MainActivity mainActivity = (MainActivity) getActivity();
        TextView textView = viewInflate.findViewById(R.id.wizard_metamagic_title_textView);
        this.metamagic_title_textView = textView;
        mainActivity.setTextStyle(textView, 1);
        TextView textView2 = viewInflate.findViewById(R.id.wizard_metamagic_info_textView);
        this.metamagic_info_textView = textView2;
        mainActivity.setTextStyle(textView2, 1);
        int i = 0;
        while (i < 8) {
            int i2 = i + 1;
            this.metamagic_checkBox[i] = viewInflate.findViewById(getResources().getIdentifier("metamagic" + i2 + "_checkBox", "id", getActivity().getPackageName()));
            this.metamagic_checkBox[i].setVisibility(8);
            mainActivity.setTextStyle(this.metamagic_checkBox[i], 0);
            i = i2;
        }
        this.chosen_metamagic = 0;
        setDisciplinesTitle();
        for (int i3 = 0; i3 < 8; i3++) {
            this.metamagic_checkBox[i3].setOnCheckedChangeListener(this.metamagicCheckedChangeListener);
        }
        checkOldDisciplines();
        builder.setPositiveButton(R.string.alert_dialog_ok, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.creationwizard.CreationWizardSorcererMetamagicDialog.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i4) {
                CreationWizardSorcererMetamagicDialog.this.setMetamagic();
            }
        });
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setCancelable(false);
        alertDialogCreate.setCanceledOnTouchOutside(false);
        return alertDialogCreate;
    }

    public void setLevel(int i) {
        this.current_level = i;
        this.total_metamagic = 2;
        if (i >= 10) {
            this.total_metamagic = 2 + 1;
        }
        if (i >= 17) {
            this.total_metamagic++;
        }
    }

    private void setDisciplinesTitle() {
        String[] stringArray = getResources().getStringArray(R.array.sorcerer_metamagic_options);
        for (int i = 0; i < 8; i++) {
            this.metamagic_checkBox[i].setText(stringArray[i]);
            this.metamagic_checkBox[i].setVisibility(0);
        }
        this.metamagic_title_textView.setText("Choose " + this.total_metamagic + " Metamagic Options");
        this.metamagic_info_textView.setText("Metamagic Details");
    }

    private void checkOldDisciplines() {
        List<Integer> featureList = ((MainActivity) getActivity()).allData.classTracker.getFeatureList(10, 1);
        for (int i = 0; i < featureList.size(); i++) {
            this.metamagic_checkBox[featureList.get(i).intValue()].setChecked(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMetamagic() {
        MainActivity mainActivity = (MainActivity) getActivity();
        Resources resources = getResources();
        String[] stringArray = resources.getStringArray(R.array.sorcerer_metamagic_options);
        String[] stringArray2 = resources.getStringArray(R.array.sorcerer_metamagic_descriptions);
        String str = "";
        for (int i = 0; i < 8; i++) {
            boolean zHasFeature = mainActivity.allData.classTracker.hasFeature(10, 1, i);
            if (this.metamagic_checkBox[i].isChecked() && this.metamagic_checkBox[i].isEnabled() && !zHasFeature) {
                mainActivity.allData.classTracker.addFeature(10, 1, i);
                str = str + "• " + stringArray[i] + ": " + stringArray2[i] + "\n";
            }
        }
        mainActivity.allData.noteList.appendNote(0, str);
        mainActivity.updateAllFragments();
    }
}
