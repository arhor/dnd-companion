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
public class CreationWizardWarlockInvocationsDialog extends DialogFragment {
    public int chosen_invocations;
    public int current_level;
    public TextView invocations_info_textView;
    public TextView invocations_title_textView;
    public boolean no_extra_attack;
    public int pact_boon;
    public int total_invocations;
    public CheckBox[] invocations_checkBox = new CheckBox[32];
    public CompoundButton.OnCheckedChangeListener invocationsCheckedChangeListener = new CompoundButton.OnCheckedChangeListener() { // from class: io.github.arhor.dnd.companion.ui.creationwizard.CreationWizardWarlockInvocationsDialog.2
        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            int i = 0;
            if (z) {
                CreationWizardWarlockInvocationsDialog.this.chosen_invocations++;
                if (CreationWizardWarlockInvocationsDialog.this.chosen_invocations == CreationWizardWarlockInvocationsDialog.this.total_invocations) {
                    for (int i2 = 0; i2 < 32; i2++) {
                        if (CreationWizardWarlockInvocationsDialog.this.invocations_checkBox[i2].getVisibility() == 0 && !CreationWizardWarlockInvocationsDialog.this.invocations_checkBox[i2].isChecked() && CreationWizardWarlockInvocationsDialog.this.invocations_checkBox[i2].isEnabled()) {
                            CreationWizardWarlockInvocationsDialog.this.invocations_checkBox[i2].setEnabled(false);
                        }
                    }
                }
            } else {
                if (CreationWizardWarlockInvocationsDialog.this.chosen_invocations == CreationWizardWarlockInvocationsDialog.this.total_invocations) {
                    for (int i3 = 0; i3 < 32; i3++) {
                        if (CreationWizardWarlockInvocationsDialog.this.invocations_checkBox[i3].getVisibility() == 0 && !CreationWizardWarlockInvocationsDialog.this.invocations_checkBox[i3].isChecked() && !CreationWizardWarlockInvocationsDialog.this.invocations_checkBox[i3].isEnabled()) {
                            CreationWizardWarlockInvocationsDialog.this.invocations_checkBox[i3].setEnabled(true);
                        }
                    }
                }
                CreationWizardWarlockInvocationsDialog.this.chosen_invocations--;
            }
            String[] stringArray = CreationWizardWarlockInvocationsDialog.this.getResources().getStringArray(R.array.warlock_invocation_descriptions);
            int i4 = 0;
            while (i < 32) {
                if (compoundButton.getId() == CreationWizardWarlockInvocationsDialog.this.invocations_checkBox[i].getId()) {
                    i4 = i;
                    i = 32;
                }
                i++;
            }
            CreationWizardWarlockInvocationsDialog.this.invocations_info_textView.setText(stringArray[i4]);
        }
    };

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.creation_wizard_warlock_invocations_dialog, null);
        builder.setView(viewInflate);
        MainActivity mainActivity = (MainActivity) getActivity();
        TextView textView = viewInflate.findViewById(R.id.wizard_invocations_title_textView);
        this.invocations_title_textView = textView;
        boolean z = true;
        mainActivity.setTextStyle(textView, 1);
        TextView textView2 = viewInflate.findViewById(R.id.wizard_invocations_info_textView);
        this.invocations_info_textView = textView2;
        mainActivity.setTextStyle(textView2, 1);
        int i = 0;
        while (i < 32) {
            int i2 = i + 1;
            this.invocations_checkBox[i] = viewInflate.findViewById(getResources().getIdentifier("invocation" + i2 + "_checkBox", "id", getActivity().getPackageName()));
            this.invocations_checkBox[i].setVisibility(8);
            mainActivity.setTextStyle(this.invocations_checkBox[i], 0);
            i = i2;
        }
        this.chosen_invocations = 0;
        if (!mainActivity.allData.classTracker.getFeatureList(11, 1).contains(27) && (mainActivity.allData.classTracker.getClassLevel(1) >= 5 || mainActivity.allData.classTracker.getClassLevel(4) >= 5 || mainActivity.allData.classTracker.getClassLevel(7) >= 5 || mainActivity.allData.classTracker.getClassLevel(8) >= 5 || mainActivity.allData.classTracker.getClassLevel(9) >= 5 || (mainActivity.allData.classTracker.getClassLevel(5) >= 6 && mainActivity.allData.classTracker.getArchetype(5) == 1))) {
            z = false;
        }
        this.no_extra_attack = z;
        this.pact_boon = mainActivity.allData.classTracker.getFeature(11, 0, 0);
        setInvocationsTitle();
        for (int i3 = 0; i3 < 32; i3++) {
            this.invocations_checkBox[i3].setOnCheckedChangeListener(this.invocationsCheckedChangeListener);
        }
        checkOldInvocations();
        builder.setPositiveButton(R.string.alert_dialog_ok, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.creationwizard.CreationWizardWarlockInvocationsDialog.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i4) {
                CreationWizardWarlockInvocationsDialog.this.setInvocations();
            }
        });
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setCancelable(false);
        alertDialogCreate.setCanceledOnTouchOutside(false);
        return alertDialogCreate;
    }

    public void setLevel(int i) {
        this.current_level = i;
        this.total_invocations = 2;
        if (i >= 5) {
            this.total_invocations = 2 + 1;
        }
        if (i >= 7) {
            this.total_invocations++;
        }
        if (i >= 9) {
            this.total_invocations++;
        }
        if (i >= 12) {
            this.total_invocations++;
        }
        if (i >= 15) {
            this.total_invocations++;
        }
        if (i >= 18) {
            this.total_invocations++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0065  */
    private void setInvocationsTitle() {
        Resources resources = getResources();
        String[] stringArray = resources.getStringArray(R.array.warlock_invocation_options);
        String[] stringArray2 = resources.getStringArray(R.array.warlock_invocation_requirements);
        for (int i = 0; i < 32; i++) {
            this.invocations_checkBox[i].setText(stringArray[i]);
            int i2 = 2;
            int i3 = Integer.parseInt(stringArray2[i].substring(0, 2));
            if (stringArray2[i].length() <= 3) {
                i2 = -1;
            } else if (stringArray2[i].substring(3).equals("Chain")) {
                i2 = 0;
            } else if (stringArray2[i].substring(3).equals("Blade")) {
                i2 = 1;
            } else if (!stringArray2[i].substring(3).equals("Tome")) {
                i2 = -1;
            }
            if (this.current_level >= i3 && (i2 == -1 || i2 == this.pact_boon)) {
                this.invocations_checkBox[i].setVisibility(0);
            }
        }
        if (!this.no_extra_attack) {
            this.invocations_checkBox[27].setVisibility(8);
        }
        this.invocations_title_textView.setText("Choose " + this.total_invocations + " Invocations");
        this.invocations_info_textView.setText("Invocation Details");
    }

    private void checkOldInvocations() {
        List<Integer> featureList = ((MainActivity) getActivity()).allData.classTracker.getFeatureList(11, 1);
        for (int i = 0; i < featureList.size(); i++) {
            this.invocations_checkBox[featureList.get(i).intValue()].setChecked(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setInvocations() {
        int i;
        int iIndexInsideNote;
        MainActivity mainActivity = (MainActivity) getActivity();
        Resources resources = getResources();
        String[] stringArray = resources.getStringArray(R.array.warlock_invocation_options);
        String[] stringArray2 = resources.getStringArray(R.array.warlock_invocation_descriptions);
        String str = "";
        for (int i2 = 0; i2 < 32; i2++) {
            boolean zHasFeature = mainActivity.allData.classTracker.hasFeature(11, 1, i2);
            if (!this.invocations_checkBox[i2].isChecked() || !this.invocations_checkBox[i2].isEnabled()) {
                if (zHasFeature) {
                    mainActivity.allData.classTracker.removeFeature(11, 1, i2);
                    if (i2 == 4) {
                        i = 0;
                        mainActivity.allData.skillInfo.setSkill(14, false);
                        mainActivity.allData.skillInfo.setSkill(17, false);
                    } else {
                        i = 0;
                    }
                    int iIndexInsideNote2 = mainActivity.allData.noteList.indexInsideNote(i, "• " + stringArray[i2], i);
                    if (iIndexInsideNote2 >= 0 && (iIndexInsideNote = mainActivity.allData.noteList.indexInsideNote(i, "\n", iIndexInsideNote2)) > 0) {
                        mainActivity.allData.noteList.replacePartOfNote(i, mainActivity.allData.noteList.getNote(i).substring(iIndexInsideNote2, iIndexInsideNote), "");
                    }
                }
            } else if (!zHasFeature) {
                mainActivity.allData.classTracker.addFeature(11, 1, i2);
                str = str + "• " + stringArray[i2] + ": " + stringArray2[i2] + "\n";
                if (i2 == 4) {
                    mainActivity.allData.skillInfo.setSkill(14, true);
                    mainActivity.allData.skillInfo.setSkill(17, true);
                }
            }
        }
        mainActivity.allData.noteList.appendNote(0, str);
        if (this.current_level == 12) {
            mainActivity.characterStatIncrease();
        }
        mainActivity.updateAllFragments();
    }
}
