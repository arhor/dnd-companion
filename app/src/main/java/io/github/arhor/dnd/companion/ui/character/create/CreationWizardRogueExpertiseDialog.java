package io.github.arhor.dnd.companion.ui.character.create;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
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
public class CreationWizardRogueExpertiseDialog extends DialogFragment {
    public int chosen_skills;
    public int classNum;
    public boolean continue_wizard;
    public int num_skill_boxes;
    public TextView skills_title_textView;
    public int total_skills;
    public CheckBox[] skills_checkBox = new CheckBox[19];
    public int[] skillCodes = new int[19];
    public boolean[] old_expertise = new boolean[19];
    public CompoundButton.OnCheckedChangeListener skillsCheckedChangeListener = new CompoundButton.OnCheckedChangeListener() { // from class: io.github.arhor.dnd.companion.ui.creationwizard.CreationWizardRogueExpertiseDialog.2
        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (z) {
                CreationWizardRogueExpertiseDialog.this.chosen_skills++;
                if (CreationWizardRogueExpertiseDialog.this.chosen_skills == CreationWizardRogueExpertiseDialog.this.total_skills) {
                    for (int i = 0; i <= CreationWizardRogueExpertiseDialog.this.num_skill_boxes; i++) {
                        if (!CreationWizardRogueExpertiseDialog.this.skills_checkBox[i].isChecked() && CreationWizardRogueExpertiseDialog.this.skills_checkBox[i].isEnabled()) {
                            CreationWizardRogueExpertiseDialog.this.skills_checkBox[i].setEnabled(false);
                        }
                    }
                    return;
                }
                return;
            }
            if (CreationWizardRogueExpertiseDialog.this.chosen_skills == CreationWizardRogueExpertiseDialog.this.total_skills) {
                for (int i2 = 0; i2 <= CreationWizardRogueExpertiseDialog.this.num_skill_boxes; i2++) {
                    if (!CreationWizardRogueExpertiseDialog.this.skills_checkBox[i2].isChecked() && !CreationWizardRogueExpertiseDialog.this.skills_checkBox[i2].isEnabled()) {
                        CreationWizardRogueExpertiseDialog.this.skills_checkBox[i2].setEnabled(true);
                    }
                }
            }
            CreationWizardRogueExpertiseDialog.this.chosen_skills--;
        }
    };

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.creation_wizard_rogue_expertise_dialog, null);
        builder.setView(viewInflate);
        MainActivity mainActivity = (MainActivity) getActivity();
        TextView textView = viewInflate.findViewById(R.id.wizard_skills_title_textView);
        this.skills_title_textView = textView;
        mainActivity.setTextStyle(textView, 1);
        int i = 0;
        while (i < 19) {
            int i2 = i + 1;
            this.skills_checkBox[i] = viewInflate.findViewById(getResources().getIdentifier("skill" + i2 + "_checkBox", "id", getActivity().getPackageName()));
            mainActivity.setTextStyle(this.skills_checkBox[i], 0);
            i = i2;
        }
        this.total_skills = 2;
        this.chosen_skills = 0;
        setSkillsTitle();
        for (int i3 = 0; i3 < 19; i3++) {
            this.skills_checkBox[i3].setOnCheckedChangeListener(this.skillsCheckedChangeListener);
        }
        builder.setPositiveButton(R.string.alert_dialog_ok, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.creationwizard.CreationWizardRogueExpertiseDialog.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i4) {
                CreationWizardRogueExpertiseDialog.this.setExpertise();
            }
        });
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setCancelable(false);
        alertDialogCreate.setCanceledOnTouchOutside(false);
        return alertDialogCreate;
    }

    private void setSkillsTitle() {
        MainActivity mainActivity = (MainActivity) getActivity();
        List<Integer> featureList = mainActivity.allData.classTracker.getFeatureList(2, 0);
        featureList.addAll(mainActivity.allData.classTracker.getFeatureList(5, 0));
        this.num_skill_boxes = 0;
        for (int i = 0; i < 18; i++) {
            if (mainActivity.allData.skillInfo.getSkill(i)) {
                int[] iArr = this.skillCodes;
                int i2 = this.num_skill_boxes;
                iArr[i2] = i;
                this.skills_checkBox[i2].setVisibility(0);
                this.skills_checkBox[this.num_skill_boxes].setText(skillCodeToString(i));
                if (featureList.contains(Integer.valueOf(i))) {
                    this.skills_checkBox[this.num_skill_boxes].setChecked(true);
                    this.skills_checkBox[this.num_skill_boxes].setEnabled(false);
                }
                this.num_skill_boxes++;
            }
        }
        if (this.classNum == 2) {
            this.skills_checkBox[this.num_skill_boxes].setVisibility(0);
            this.skills_checkBox[this.num_skill_boxes].setText("Thieves' Tools");
            this.skillCodes[this.num_skill_boxes] = 50;
            if (featureList.contains(18)) {
                this.skills_checkBox[this.num_skill_boxes].setChecked(true);
                this.skills_checkBox[this.num_skill_boxes].setEnabled(false);
            }
        } else {
            this.skills_checkBox[this.num_skill_boxes].setVisibility(8);
        }
        for (int i3 = this.num_skill_boxes + 1; i3 < 19; i3++) {
            this.skills_checkBox[i3].setVisibility(8);
            this.skillCodes[i3] = -1;
        }
    }

    private String skillCodeToString(int i) {
        if (i >= 0 && i <= 17) {
            return getResources().getStringArray(R.array.skill_array)[i];
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setExpertise() {
        int i;
        MainActivity mainActivity = (MainActivity) getActivity();
        String strSkillCodeToString = "";
        int i2 = 0;
        while (true) {
            i = this.num_skill_boxes;
            if (i2 >= i) {
                break;
            }
            if (this.skills_checkBox[i2].isChecked()) {
                mainActivity.allData.skillInfo.setDouble(this.skillCodes[i2], true);
                mainActivity.allData.classTracker.addFeature(this.classNum, 0, this.skillCodes[i2]);
                if (strSkillCodeToString.length() > 1) {
                    strSkillCodeToString = strSkillCodeToString + ", " + skillCodeToString(this.skillCodes[i2]);
                } else {
                    strSkillCodeToString = skillCodeToString(this.skillCodes[i2]);
                }
            }
            i2++;
        }
        if (this.skills_checkBox[i].isChecked()) {
            strSkillCodeToString = strSkillCodeToString + ", Thieves' Tools";
            mainActivity.allData.classTracker.addFeature(this.classNum, 0, 18);
        }
        String str = this.classNum == 2 ? "Double proficiency with chosen skills/tools" : "Double proficiency with chosen skills";
        int iIndexInsideNote = mainActivity.allData.noteList.indexInsideNote(0, "Double proficiency with chosen skills", 0);
        if (iIndexInsideNote < 0) {
            mainActivity.allData.noteList.appendNote(0, str + " (" + strSkillCodeToString + ")\n");
        } else {
            int iIndexInsideNote2 = mainActivity.allData.noteList.indexInsideNote(0, "\n", iIndexInsideNote);
            if (iIndexInsideNote2 > 0) {
                mainActivity.allData.noteList.replacePartOfNote(0, mainActivity.allData.noteList.getNote(0).substring(iIndexInsideNote, iIndexInsideNote2), str + " (" + strSkillCodeToString + ")");
            }
        }
        mainActivity.allData.saveToDB |= 512;
        if (this.continue_wizard) {
            mainActivity.characterWizardVariantHumanCheck();
        } else {
            mainActivity.updateAllFragments();
        }
    }
}
