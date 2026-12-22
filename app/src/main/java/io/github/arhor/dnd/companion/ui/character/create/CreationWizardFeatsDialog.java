package io.github.arhor.dnd.companion.ui.character.create;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.fragment.app.DialogFragment;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.ui.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public class CreationWizardFeatsDialog extends DialogFragment {
    public TextView choose_feat_textView;
    public int endCode;
    public int feat_count;
    public String[] feat_descriptions;
    public TextView feat_info_textView;
    public String[] feat_names;
    public RadioGroup feat_radioGroup;
    public String[] feat_requirements;
    public RadioGroup stats_radioGroup;
    public RadioButton[] stats_button = new RadioButton[6];
    public int baseID = 3923;
    public int maxArmor = 0;
    public boolean isCaster = false;
    public boolean conBoostFlag = false;
    public boolean chaBoostFlag = false;
    public RadioGroup.OnCheckedChangeListener featCheckedChangeListener = new RadioGroup.OnCheckedChangeListener() { // from class: io.github.arhor.dnd.companion.ui.creationwizard.CreationWizardFeatsDialog.3
        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            int i2 = i - CreationWizardFeatsDialog.this.baseID;
            CreationWizardFeatsDialog.this.feat_info_textView.setText(CreationWizardFeatsDialog.this.feat_descriptions[i2]);
            if (i2 == 1 || i2 == 17 || i2 == 25 || i2 == 41) {
                CreationWizardFeatsDialog.this.stats_radioGroup.setVisibility(0);
                CreationWizardFeatsDialog.this.stats_button[0].setVisibility(0);
                CreationWizardFeatsDialog.this.stats_button[1].setVisibility(0);
                CreationWizardFeatsDialog.this.stats_button[2].setVisibility(8);
                CreationWizardFeatsDialog.this.stats_button[3].setVisibility(8);
                CreationWizardFeatsDialog.this.stats_button[4].setVisibility(8);
                CreationWizardFeatsDialog.this.stats_button[5].setVisibility(8);
                CreationWizardFeatsDialog.this.stats_radioGroup.check(CreationWizardFeatsDialog.this.stats_button[0].getId());
                return;
            }
            if (i2 == 27) {
                CreationWizardFeatsDialog.this.stats_radioGroup.setVisibility(0);
                CreationWizardFeatsDialog.this.stats_button[0].setVisibility(8);
                CreationWizardFeatsDialog.this.stats_button[1].setVisibility(8);
                CreationWizardFeatsDialog.this.stats_button[2].setVisibility(8);
                CreationWizardFeatsDialog.this.stats_button[3].setVisibility(0);
                CreationWizardFeatsDialog.this.stats_button[4].setVisibility(0);
                CreationWizardFeatsDialog.this.stats_button[5].setVisibility(8);
                CreationWizardFeatsDialog.this.stats_radioGroup.check(CreationWizardFeatsDialog.this.stats_button[3].getId());
                return;
            }
            if (i2 == 29) {
                CreationWizardFeatsDialog.this.stats_radioGroup.setVisibility(0);
                CreationWizardFeatsDialog.this.stats_button[0].setVisibility(0);
                CreationWizardFeatsDialog.this.stats_button[1].setVisibility(0);
                CreationWizardFeatsDialog.this.stats_button[2].setVisibility(0);
                CreationWizardFeatsDialog.this.stats_button[3].setVisibility(0);
                CreationWizardFeatsDialog.this.stats_button[4].setVisibility(0);
                CreationWizardFeatsDialog.this.stats_button[5].setVisibility(0);
                CreationWizardFeatsDialog.this.stats_radioGroup.check(CreationWizardFeatsDialog.this.stats_button[0].getId());
                return;
            }
            if (i2 == 38) {
                CreationWizardFeatsDialog.this.stats_radioGroup.setVisibility(0);
                CreationWizardFeatsDialog.this.stats_button[0].setVisibility(0);
                CreationWizardFeatsDialog.this.stats_button[1].setVisibility(8);
                CreationWizardFeatsDialog.this.stats_button[2].setVisibility(0);
                CreationWizardFeatsDialog.this.stats_button[3].setVisibility(8);
                CreationWizardFeatsDialog.this.stats_button[4].setVisibility(8);
                CreationWizardFeatsDialog.this.stats_button[5].setVisibility(8);
                CreationWizardFeatsDialog.this.stats_radioGroup.check(CreationWizardFeatsDialog.this.stats_button[0].getId());
                return;
            }
            CreationWizardFeatsDialog.this.stats_radioGroup.setVisibility(8);
        }
    };

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.creation_wizard_feats_dialog, null);
        builder.setView(viewInflate);
        MainActivity mainActivity = (MainActivity) getActivity();
        Resources resources = mainActivity.getResources();
        this.feat_names = resources.getStringArray(R.array.feat_options);
        this.feat_descriptions = resources.getStringArray(R.array.feat_descriptions);
        this.feat_requirements = resources.getStringArray(R.array.feat_requirements);
        this.feat_count = this.feat_names.length;
        this.feat_info_textView = viewInflate.findViewById(R.id.feat_info_textView);
        this.feat_radioGroup = viewInflate.findViewById(R.id.feat_radioGroup);
        this.stats_radioGroup = viewInflate.findViewById(R.id.feat_stats_radioGroup);
        this.stats_button[0] = viewInflate.findViewById(R.id.feat_str_radio);
        this.stats_button[1] = viewInflate.findViewById(R.id.feat_dex_radio);
        this.stats_button[2] = viewInflate.findViewById(R.id.feat_con_radio);
        this.stats_button[3] = viewInflate.findViewById(R.id.feat_int_radio);
        this.stats_button[4] = viewInflate.findViewById(R.id.feat_wis_radio);
        this.stats_button[5] = viewInflate.findViewById(R.id.feat_cha_radio);
        this.isCaster = true;
        this.maxArmor = mainActivity.allData.getMaxArmor();
        int iApplyDimension = (int) TypedValue.applyDimension(1, 26.0f, getResources().getDisplayMetrics());
        for (int i = 0; i < this.feat_count; i++) {
            RadioButton radioButton = new RadioButton(viewInflate.getContext());
            radioButton.setId(this.baseID + i);
            radioButton.setText(this.feat_names[i]);
            radioButton.setHeight(iApplyDimension);
            mainActivity.setTextStyle(radioButton, 0);
            if (checkRequirements(i)) {
                this.feat_radioGroup.addView(radioButton);
            }
        }
        this.feat_radioGroup.setOnCheckedChangeListener(this.featCheckedChangeListener);
        int i2 = 0;
        while (i2 < 8) {
            if (!mainActivity.allData.featCode.contains(i2)) {
                this.feat_radioGroup.check(this.baseID + i2);
                i2 = 8;
            }
            i2++;
        }
        TextView textView = viewInflate.findViewById(R.id.choose_feat_textView);
        this.choose_feat_textView = textView;
        mainActivity.setTextStyle(textView, 1);
        mainActivity.setTextStyle(this.feat_info_textView, 0);
        builder.setPositiveButton(R.string.alert_dialog_ok, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.creationwizard.CreationWizardFeatsDialog.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i3) {
                CreationWizardFeatsDialog.this.setFeat();
            }
        });
        if (this.endCode != 1) {
            builder.setNegativeButton(R.string.alert_dialog_stats, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.creationwizard.CreationWizardFeatsDialog.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i3) {
                    CreationWizardFeatsDialog.this.increaseStats();
                }
            });
        }
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setCancelable(false);
        alertDialogCreate.setCanceledOnTouchOutside(false);
        return alertDialogCreate;
    }

    private boolean checkRequirements(int i) {
        MainActivity mainActivity = (MainActivity) getActivity();
        if (i != 9 && mainActivity.allData.featCode.contains(i)) {
            return false;
        }
        if (this.feat_requirements[i].length() > 3) {
            String strSubstring = this.feat_requirements[i].substring(0, 3);
            String strSubstring2 = this.feat_requirements[i].substring(3);
            mainActivity.allData.classTracker.getArchetype(mainActivity.allData.classTracker.data.get(0).getClassCode());
            if (strSubstring.equals("Str")) {
                return mainActivity.allData.abilityScores.getScore(0) >= Integer.parseInt(strSubstring2);
            } else if (strSubstring.equals("Dex")) {
                return mainActivity.allData.abilityScores.getScore(1) >= Integer.parseInt(strSubstring2);
            } else if (strSubstring.equals("Cha")) {
                return mainActivity.allData.abilityScores.getScore(5) >= Integer.parseInt(strSubstring2);
            } else if (strSubstring.equals("I_W")) {
                return mainActivity.allData.abilityScores.getScore(3) >= Integer.parseInt(strSubstring2) && mainActivity.allData.abilityScores.getScore(4) >= Integer.parseInt(strSubstring2);
            } else {
                if (strSubstring.equals("Arm")) {
                    if (strSubstring2.equals("Lig")) {
                        return this.maxArmor >= 1;
                    }
                    if (strSubstring2.equals("Med")) {
                        return this.maxArmor >= 2;
                    }
                    return !strSubstring2.equals("Hea") || this.maxArmor >= 3;
                }
                if (strSubstring.equals("Cas")) {
                    return this.isCaster;
                }
                if (strSubstring.equals("Gnm")) {
                    if (mainActivity.allData.raceCode != 5) {
                        return false;
                    }
                    return !strSubstring2.equals("Dep") || mainActivity.allData.subraceCode == 2;
                }
            }
        }
        return true;
    }

    private void featMechanic(int i) {
        MainActivity mainActivity = (MainActivity) getActivity();
        if (i == 0) {
            mainActivity.allData.improvedInitiative = 5;
            mainActivity.allData.saveToDB |= 1;
            return;
        }
        if (i == 1) {
            if (this.stats_radioGroup.getCheckedRadioButtonId() == this.stats_button[0].getId()) {
                mainActivity.allData.abilityScores.increaseScore(0, 1, 20);
                return;
            } else {
                mainActivity.allData.abilityScores.increaseScore(1, 1, 20);
                return;
            }
        }
        if (i == 2) {
            mainActivity.allData.abilityScores.increaseScore(5, 1, 20);
            this.chaBoostFlag = true;
            return;
        }
        if (i == 6) {
            mainActivity.allData.miscArmorBonus = 1;
            mainActivity.allData.saveToDB |= 4;
            return;
        }
        if (i == 8) {
            mainActivity.allData.abilityScores.increaseScore(2, 1, 20);
            this.conBoostFlag = true;
            return;
        }
        if (i == 13) {
            mainActivity.allData.abilityScores.increaseScore(0, 1, 20);
            mainActivity.allData.noteList.appendNote(1, "Heavy Armor\n");
            return;
        }
        if (i == 14) {
            mainActivity.allData.abilityScores.increaseScore(0, 1, 20);
            return;
        }
        if (i == 16) {
            mainActivity.allData.abilityScores.increaseScore(3, 1, 20);
            return;
        }
        if (i == 17) {
            if (this.stats_radioGroup.getCheckedRadioButtonId() == this.stats_button[0].getId()) {
                mainActivity.allData.abilityScores.increaseScore(0, 1, 20);
            } else {
                mainActivity.allData.abilityScores.increaseScore(1, 1, 20);
            }
            mainActivity.allData.noteList.appendNote(1, "Light Armor\n");
            return;
        }
        if (i == 18) {
            mainActivity.allData.abilityScores.increaseScore(3, 1, 20);
            return;
        }
        if (i == 22) {
            mainActivity.characterFeatManeuver();
            return;
        }
        if (i == 23) {
            if (mainActivity.allData.maxDex == 2) {
                mainActivity.allData.maxDex++;
                mainActivity.allData.saveToDB |= 4;
                return;
            }
            return;
        }
        if (i == 24) {
            mainActivity.allData.speedMiscMod += 10;
            mainActivity.allData.saveToDB |= 32;
            return;
        }
        if (i == 25) {
            if (this.stats_radioGroup.getCheckedRadioButtonId() == this.stats_button[0].getId()) {
                mainActivity.allData.abilityScores.increaseScore(0, 1, 20);
            } else {
                mainActivity.allData.abilityScores.increaseScore(1, 1, 20);
            }
            mainActivity.allData.noteList.appendNote(1, "Medium Armor, Shields\n");
            return;
        }
        if (i == 27) {
            if (this.stats_radioGroup.getCheckedRadioButtonId() == this.stats_button[3].getId()) {
                mainActivity.allData.abilityScores.increaseScore(3, 1, 20);
                return;
            } else {
                mainActivity.allData.abilityScores.increaseScore(4, 1, 20);
                return;
            }
        }
        if (i != 29) {
            if (i == 35) {
                mainActivity.characterFeatSkills();
                return;
            }
            if (i == 38) {
                if (this.stats_radioGroup.getCheckedRadioButtonId() == this.stats_button[0].getId()) {
                    mainActivity.allData.abilityScores.increaseScore(0, 1, 20);
                } else {
                    mainActivity.allData.abilityScores.increaseScore(2, 1, 20);
                    this.conBoostFlag = true;
                }
                mainActivity.allData.noteList.appendNote(2, "Improvised Weapons, Unarmed Strikes\n");
                return;
            }
            if (i == 39) {
                mainActivity.allData.maxHealth += mainActivity.allData.classTracker.totalLevel * 2;
                mainActivity.allData.currentHealth = mainActivity.allData.maxHealth;
                mainActivity.allData.saveToDB |= 2;
                return;
            }
            if (i == 41) {
                if (this.stats_radioGroup.getCheckedRadioButtonId() == this.stats_button[0].getId()) {
                    mainActivity.allData.abilityScores.increaseScore(0, 1, 20);
                } else {
                    mainActivity.allData.abilityScores.increaseScore(1, 1, 20);
                }
                mainActivity.allData.noteList.appendNote(2, "Any four weapons\n");
                return;
            }
            return;
        }
        if (this.stats_radioGroup.getCheckedRadioButtonId() == this.stats_button[0].getId()) {
            mainActivity.allData.abilityScores.increaseScore(0, 1, 20);
            mainActivity.allData.abilityScores.setSave(0, true);
            return;
        }
        if (this.stats_radioGroup.getCheckedRadioButtonId() == this.stats_button[1].getId()) {
            mainActivity.allData.abilityScores.increaseScore(1, 1, 20);
            mainActivity.allData.abilityScores.setSave(1, true);
            return;
        }
        if (this.stats_radioGroup.getCheckedRadioButtonId() == this.stats_button[2].getId()) {
            mainActivity.allData.abilityScores.increaseScore(2, 1, 20);
            mainActivity.allData.abilityScores.setSave(2, true);
            this.conBoostFlag = true;
        } else if (this.stats_radioGroup.getCheckedRadioButtonId() == this.stats_button[3].getId()) {
            mainActivity.allData.abilityScores.increaseScore(3, 1, 20);
            mainActivity.allData.abilityScores.setSave(3, true);
        } else if (this.stats_radioGroup.getCheckedRadioButtonId() == this.stats_button[4].getId()) {
            mainActivity.allData.abilityScores.increaseScore(4, 1, 20);
            mainActivity.allData.abilityScores.setSave(4, true);
        } else if (this.stats_radioGroup.getCheckedRadioButtonId() == this.stats_button[5].getId()) {
            mainActivity.allData.abilityScores.increaseScore(5, 1, 20);
            mainActivity.allData.abilityScores.setSave(5, true);
            this.chaBoostFlag = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFeat() {
        MainActivity mainActivity = (MainActivity) getActivity();
        int checkedRadioButtonId = this.feat_radioGroup.getCheckedRadioButtonId() - this.baseID;
        mainActivity.allData.featCode.add(checkedRadioButtonId);
        String str = "• " + this.feat_names[checkedRadioButtonId] + ": " + this.feat_descriptions[checkedRadioButtonId] + "\n";
        featMechanic(checkedRadioButtonId);
        mainActivity.allData.noteList.appendNote(0, str);
        boolean[] zArr = {this.conBoostFlag, this.chaBoostFlag};
        if (this.endCode == 1) {
            mainActivity.updateStatBoostHealth(zArr);
            mainActivity.characterWizardSetArmor();
        } else {
            mainActivity.updateStatBoostHealth(zArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void increaseStats() {
        ((MainActivity) getActivity()).characterStatIncrease();
    }
}
