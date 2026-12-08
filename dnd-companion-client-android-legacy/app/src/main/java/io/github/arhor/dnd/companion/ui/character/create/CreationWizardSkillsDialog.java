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

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.ui.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public class CreationWizardSkillsDialog extends DialogFragment {
    public int bonus;
    public int chosen_skills;
    public int exitCode;
    public int[] skillCodes;
    public TextView skills_title_textView;
    public int total_skills;
    public CheckBox[] skills_checkBox = new CheckBox[18];
    public int[] barbarianSkills = {1, 3, 7, 10, 11, 17};
    public int[] bardSkills = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17};
    public int[] druidSkills = {1, 2, 6, 9, 10, 11, 14, 17};
    public int[] monkSkills = {0, 3, 5, 6, 14, 16};
    public int[] paladinSkills = {3, 6, 7, 9, 13, 14};
    public int[] rangerSkills = {1, 3, 6, 8, 10, 11, 16, 17};
    public int[] sorcererSkills = {2, 4, 6, 7, 13, 14};
    public int[] warlockSkills = {2, 4, 5, 7, 8, 10, 14};
    public int[] clericSkills = {5, 6, 9, 13, 14};
    public int[] fighterSkills = {0, 1, 3, 5, 6, 7, 11, 17};
    public int[] rogueSkills = {0, 3, 4, 6, 7, 8, 11, 12, 13, 15, 16};
    public int[] wizardSkills = {2, 5, 6, 8, 9, 14};
    public int[] beastTigerTotem = {0, 3, 16, 17};
    public int[] knightFighterSkills = {1, 6, 7, 12};
    public int[] displayCode = {1, 9, 4, 0, 14, 5, 10, 15, 6, 11, 7, 12, 16, 17, 8, 2, 3, 13};
    public CompoundButton.OnCheckedChangeListener skillsCheckedChangeListener = new CompoundButton.OnCheckedChangeListener() { // from class: io.github.arhor.dnd.companion.ui.creationwizard.CreationWizardSkillsDialog.2
        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (z) {
                CreationWizardSkillsDialog.this.chosen_skills++;
                if (CreationWizardSkillsDialog.this.chosen_skills == CreationWizardSkillsDialog.this.total_skills) {
                    for (int i = 0; i < 18; i++) {
                        if (CreationWizardSkillsDialog.this.skills_checkBox[i].getVisibility() == 0 && !CreationWizardSkillsDialog.this.skills_checkBox[i].isChecked() && CreationWizardSkillsDialog.this.skills_checkBox[i].isEnabled()) {
                            CreationWizardSkillsDialog.this.skills_checkBox[i].setEnabled(false);
                        }
                    }
                    return;
                }
                return;
            }
            if (CreationWizardSkillsDialog.this.chosen_skills == CreationWizardSkillsDialog.this.total_skills) {
                for (int i2 = 0; i2 < 18; i2++) {
                    if (CreationWizardSkillsDialog.this.skills_checkBox[i2].getVisibility() == 0 && !CreationWizardSkillsDialog.this.skills_checkBox[i2].isChecked() && !CreationWizardSkillsDialog.this.skills_checkBox[i2].isEnabled()) {
                        CreationWizardSkillsDialog.this.skills_checkBox[i2].setEnabled(true);
                    }
                }
            }
            CreationWizardSkillsDialog.this.chosen_skills--;
        }
    };

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.creation_wizard_skills_dialog, null);
        builder.setView(viewInflate);
        MainActivity mainActivity = (MainActivity) getActivity();
        TextView textView = viewInflate.findViewById(R.id.wizard_skills_title_textView);
        this.skills_title_textView = textView;
        mainActivity.setTextStyle(textView, 1);
        int i = 0;
        while (i < 18) {
            int i2 = i + 1;
            this.skills_checkBox[i] = viewInflate.findViewById(getResources().getIdentifier("skill" + i2 + "_checkBox", "id", getActivity().getPackageName()));
            this.skills_checkBox[i].setVisibility(8);
            mainActivity.setTextStyle(this.skills_checkBox[i], 0);
            i = i2;
        }
        this.total_skills = 2;
        this.chosen_skills = 0;
        setSkillsTitle();
        for (int i3 = 0; i3 < 18; i3++) {
            this.skills_checkBox[i3].setOnCheckedChangeListener(this.skillsCheckedChangeListener);
        }
        builder.setPositiveButton(R.string.alert_dialog_ok, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.creationwizard.CreationWizardSkillsDialog.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i4) {
                CreationWizardSkillsDialog.this.setSkills();
            }
        });
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setCancelable(false);
        alertDialogCreate.setCanceledOnTouchOutside(false);
        return alertDialogCreate;
    }

    private void setSkillsTitle() {
        MainActivity mainActivity = (MainActivity) getActivity();
        int i = mainActivity.allData.classTracker.getClass(0);
        int i2 = this.bonus;
        if (i2 != 0) {
            int i3 = this.exitCode;
            if (i3 == 5) {
                this.skillCodes = this.rogueSkills;
                this.total_skills = i2;
            } else if (i3 == 6) {
                this.skillCodes = this.rangerSkills;
                this.total_skills = i2;
            } else if (i3 == 7) {
                this.skillCodes = this.knightFighterSkills;
                this.total_skills = i2;
            } else if (i3 == 8) {
                this.skillCodes = this.beastTigerTotem;
                this.total_skills = i2;
            } else {
                this.skillCodes = this.bardSkills;
                this.total_skills = i2;
            }
        } else if (i == 0) {
            this.skillCodes = this.clericSkills;
        } else if (i == 1) {
            this.skillCodes = this.fighterSkills;
        } else if (i == 2) {
            this.total_skills = 4;
            this.skillCodes = this.rogueSkills;
        } else if (i == 3) {
            this.skillCodes = this.wizardSkills;
        } else if (i == 4) {
            this.skillCodes = this.barbarianSkills;
        } else if (i == 5) {
            this.total_skills = 3;
            this.skillCodes = this.bardSkills;
        } else if (i == 6) {
            this.skillCodes = this.druidSkills;
        } else if (i == 7) {
            this.skillCodes = this.monkSkills;
        } else if (i == 8) {
            this.skillCodes = this.paladinSkills;
        } else if (i == 9) {
            this.total_skills = 3;
            this.skillCodes = this.rangerSkills;
        } else if (i == 10) {
            this.skillCodes = this.sorcererSkills;
        } else {
            this.skillCodes = this.warlockSkills;
        }
        this.skills_title_textView.setText("Choose " + this.total_skills + " Skill Proficiencies");
        int i4 = 0;
        while (true) {
            int[] iArr = this.skillCodes;
            if (i4 >= iArr.length) {
                return;
            }
            this.skills_checkBox[iArr[i4]].setVisibility(0);
            if (mainActivity.allData.skillInfo.getSkill(this.displayCode[this.skillCodes[i4]])) {
                this.skills_checkBox[this.skillCodes[i4]].setChecked(true);
                this.skills_checkBox[this.skillCodes[i4]].setEnabled(false);
            } else {
                this.skills_checkBox[this.skillCodes[i4]].setChecked(false);
                this.skills_checkBox[this.skillCodes[i4]].setEnabled(true);
            }
            i4++;
        }
    }

    private String skillCodeToString(int i) {
        if (i == 0) {
            return "Athletics";
        }
        if (i == 1) {
            return "Acrobatics";
        }
        if (i == 2) {
            return "Sleight of Hand";
        }
        if (i == 3) {
            return "Stealth";
        }
        if (i == 4) {
            return "Arcana";
        }
        if (i == 5) {
            return "History";
        }
        if (i == 6) {
            return "Investigation";
        }
        if (i == 7) {
            return "Nature";
        }
        if (i == 8) {
            return "Religion";
        }
        if (i == 9) {
            return "Animal Handling";
        }
        if (i == 10) {
            return "Insight";
        }
        if (i == 11) {
            return "Medicine";
        }
        if (i == 12) {
            return "Perception";
        }
        if (i == 13) {
            return "Survival";
        }
        if (i == 14) {
            return "Deception";
        }
        if (i == 15) {
            return "Intimidation";
        }
        if (i == 16) {
            return "Performance";
        }
        return "Persuasion";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSkills() {
        MainActivity mainActivity = (MainActivity) getActivity();
        for (int i = 0; i < 18; i++) {
            if (this.skills_checkBox[i].isChecked() && this.skills_checkBox[i].isEnabled()) {
                mainActivity.allData.skillInfo.setSkill(this.displayCode[i], true);
            }
        }
        if (this.bonus == 0) {
            mainActivity.characterWizardHalfElfCheck();
            return;
        }
        int i2 = this.exitCode;
        if (i2 == 1) {
            mainActivity.characterWizardStartingFeatureSelections(mainActivity.allData.classTracker.getClass(0));
            return;
        }
        if (i2 == 2) {
            mainActivity.characterBardExpertise();
            return;
        }
        if (i2 == 3) {
            mainActivity.characterWizardSetSkills();
            return;
        }
        if (i2 == 4) {
            mainActivity.updateAllFragments();
            return;
        }
        if (i2 == 5) {
            mainActivity.characterWizardStartingFeatureSelections(2);
            return;
        }
        if (i2 == 7) {
            mainActivity.updateAllFragments();
        } else if (i2 == 8) {
            mainActivity.updateAllFragments();
        } else {
            mainActivity.characterWizardStartingFeatureSelections(9);
        }
    }
}
