package io.github.arhor.dnd.companion.ui.character.create;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.fragment.app.DialogFragment;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.ui.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public class CreationWizardLevelingChoicesDialog extends DialogFragment {
    public int MAX_SPELL_TYPES;
    public int archetype_choices;
    public String[] archetype_info;
    public TextView archetype_info_textView;
    public String archetype_name;
    public RadioGroup archetype_radioGroup;
    public TextView choose_archetype_textView;
    public int chosen_archetype;
    public int class_code;
    public int level_code;
    public RadioButton[] archetype_button = new RadioButton[8];
    public RadioGroup.OnCheckedChangeListener archetypeCheckedChangeListener = new RadioGroup.OnCheckedChangeListener() { // from class: io.github.arhor.dnd.companion.ui.creationwizard.CreationWizardLevelingChoicesDialog.2
        /* JADX WARN: Code duplicated, block: B:36:0x00e4  */
        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            String str;
            if (i == CreationWizardLevelingChoicesDialog.this.archetype_button[0].getId()) {
                str = CreationWizardLevelingChoicesDialog.this.archetype_info[0];
                CreationWizardLevelingChoicesDialog.this.chosen_archetype = 0;
            } else if (i == CreationWizardLevelingChoicesDialog.this.archetype_button[1].getId()) {
                str = CreationWizardLevelingChoicesDialog.this.archetype_info[1];
                CreationWizardLevelingChoicesDialog.this.chosen_archetype = 1;
            } else if (i == CreationWizardLevelingChoicesDialog.this.archetype_button[2].getId()) {
                if (CreationWizardLevelingChoicesDialog.this.archetype_info.length >= 3) {
                    str = CreationWizardLevelingChoicesDialog.this.archetype_info[2];
                    CreationWizardLevelingChoicesDialog.this.chosen_archetype = 2;
                } else {
                    str = "";
                }
            } else if (i == CreationWizardLevelingChoicesDialog.this.archetype_button[3].getId()) {
                if (CreationWizardLevelingChoicesDialog.this.archetype_info.length >= 4) {
                    str = CreationWizardLevelingChoicesDialog.this.archetype_info[3];
                    CreationWizardLevelingChoicesDialog.this.chosen_archetype = 3;
                } else {
                    str = "";
                }
            } else if (i == CreationWizardLevelingChoicesDialog.this.archetype_button[4].getId()) {
                if (CreationWizardLevelingChoicesDialog.this.archetype_info.length >= 5) {
                    str = CreationWizardLevelingChoicesDialog.this.archetype_info[4];
                    CreationWizardLevelingChoicesDialog.this.chosen_archetype = 4;
                } else {
                    str = "";
                }
            } else if (i == CreationWizardLevelingChoicesDialog.this.archetype_button[5].getId()) {
                if (CreationWizardLevelingChoicesDialog.this.archetype_info.length >= 6) {
                    str = CreationWizardLevelingChoicesDialog.this.archetype_info[5];
                    CreationWizardLevelingChoicesDialog.this.chosen_archetype = 5;
                } else {
                    str = "";
                }
            } else if (i == CreationWizardLevelingChoicesDialog.this.archetype_button[6].getId()) {
                if (CreationWizardLevelingChoicesDialog.this.archetype_info.length >= 7) {
                    str = CreationWizardLevelingChoicesDialog.this.archetype_info[6];
                    CreationWizardLevelingChoicesDialog.this.chosen_archetype = 6;
                } else {
                    str = "";
                }
            } else if (CreationWizardLevelingChoicesDialog.this.archetype_info.length >= 8) {
                str = CreationWizardLevelingChoicesDialog.this.archetype_info[7];
                CreationWizardLevelingChoicesDialog.this.chosen_archetype = 7;
            } else {
                str = "";
            }
            CreationWizardLevelingChoicesDialog.this.archetype_info_textView.setText(str);
        }
    };

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.creation_wizard_leveling_choices_dialog, null);
        builder.setView(viewInflate);
        MainActivity mainActivity = (MainActivity) getActivity();
        this.MAX_SPELL_TYPES = mainActivity.MAX_SPELL_TYPES;
        this.archetype_info_textView = viewInflate.findViewById(R.id.archetype_info_textView);
        RadioGroup radioGroup = viewInflate.findViewById(R.id.archetype_radioGroup);
        this.archetype_radioGroup = radioGroup;
        radioGroup.setOnCheckedChangeListener(this.archetypeCheckedChangeListener);
        int i = 0;
        while (i < 8) {
            int i2 = i + 1;
            this.archetype_button[i] = viewInflate.findViewById(getResources().getIdentifier("archetype" + i2 + "_radioButton", "id", getActivity().getPackageName()));
            mainActivity.setTextStyle(this.archetype_button[i], 0);
            i = i2;
        }
        TextView textView = viewInflate.findViewById(R.id.choose_title_textView);
        this.choose_archetype_textView = textView;
        mainActivity.setTextStyle(textView, 1);
        mainActivity.setTextStyle(this.archetype_info_textView, 0);
        setArchetypeLabels();
        this.archetype_radioGroup.check(this.archetype_button[0].getId());
        builder.setPositiveButton(R.string.alert_dialog_ok, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.creationwizard.CreationWizardLevelingChoicesDialog.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i3) {
                CreationWizardLevelingChoicesDialog.this.setArchetype();
            }
        });
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setCancelable(false);
        alertDialogCreate.setCanceledOnTouchOutside(false);
        return alertDialogCreate;
    }

    private void setArchetypeLabels() {
        String[] stringArray;
        int i;
        Resources resources = getResources();
        int i2 = 2;
        this.archetype_choices = 2;
        int i3 = this.class_code;
        int i4 = 0;
        if (i3 == 4) {
            this.archetype_name = "Totem";
            this.archetype_choices = 5;
            int i5 = this.level_code;
            if (i5 == 6) {
                i2 = 1;
            } else if (i5 != 14) {
                i2 = 0;
            }
            stringArray = resources.getStringArray(R.array.barbarian_totem_options);
            this.archetype_info = new String[this.archetype_choices];
            for (int i6 = 0; i6 < this.archetype_choices; i6++) {
                this.archetype_info[i6] = resources.getStringArray(R.array.barbarian_totem_descriptions)[(i6 * 3) + i2];
            }
        } else if (i3 == 6) {
            this.archetype_name = "Circle Spells";
            this.archetype_choices = 8;
            stringArray = resources.getStringArray(R.array.druid_circle_lands);
            this.archetype_info = new String[this.archetype_choices];
            for (int i7 = 0; i7 < this.archetype_choices; i7++) {
                int i8 = i7 * 2;
                int i9 = i8 + 1;
                this.archetype_info[i7] = "2nd: " + resources.getStringArray(R.array.druid_circle_spells_2nd)[i8] + ", " + resources.getStringArray(R.array.druid_circle_spells_2nd)[i9] + "\n3rd: " + resources.getStringArray(R.array.druid_circle_spells_3rd)[i8] + ", " + resources.getStringArray(R.array.druid_circle_spells_3rd)[i9] + "\n4th: " + resources.getStringArray(R.array.druid_circle_spells_4th)[i8] + ", " + resources.getStringArray(R.array.druid_circle_spells_4th)[i9] + "\n5th: " + resources.getStringArray(R.array.druid_circle_spells_5th)[i8] + ", " + resources.getStringArray(R.array.druid_circle_spells_5th)[i9];
            }
        } else if (i3 == 9) {
            this.archetype_name = "Hunter Ability";
            this.archetype_choices = 3;
            stringArray = resources.getStringArray(R.array.ranger_prey_options);
            this.archetype_info = resources.getStringArray(R.array.ranger_prey_descriptions);
            int i10 = this.level_code;
            if (i10 == 7) {
                stringArray = resources.getStringArray(R.array.ranger_tactics_options);
                this.archetype_info = resources.getStringArray(R.array.ranger_tactics_descriptions);
            } else if (i10 == 11) {
                this.archetype_choices = 2;
                stringArray = resources.getStringArray(R.array.ranger_multiattack_options);
                this.archetype_info = resources.getStringArray(R.array.ranger_multiattack_descriptions);
            } else if (i10 == 15) {
                stringArray = resources.getStringArray(R.array.ranger_defense_options);
                this.archetype_info = resources.getStringArray(R.array.ranger_defense_descriptions);
            }
        } else {
            this.archetype_name = "Bargain";
            this.archetype_choices = 3;
            stringArray = resources.getStringArray(R.array.warlock_pact_options);
            this.archetype_info = resources.getStringArray(R.array.warlock_pact_descriptions);
        }
        this.choose_archetype_textView.setText(this.archetype_name);
        while (true) {
            i = this.archetype_choices;
            if (i4 >= i) {
                break;
            }
            this.archetype_button[i4].setText(stringArray[i4]);
            i4++;
        }
        while (i < 8) {
            this.archetype_button[i].setVisibility(8);
            i++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setArchetype() {
        String str;
        MainActivity mainActivity = (MainActivity) getActivity();
        Resources resources = getResources();
        String str2 = "• " + this.archetype_button[this.chosen_archetype].getText() + " - ";
        int i = this.class_code;
        if (i == 4) {
            str = str2 + this.archetype_info_textView.getText() + "\n";
            mainActivity.allData.classTracker.addFeature(this.class_code, 0, (this.level_code * 100) + this.chosen_archetype);
            if (this.level_code == 6 && this.chosen_archetype == 4) {
                mainActivity.levelingChoiceSkillsDialog(4);
            }
        } else if (i == 6) {
            str = str2 + "Gain bonus known spells\n";
            mainActivity.allData.classTracker.addFeature(this.class_code, 0, this.chosen_archetype);
            mainActivity.addArchetypeSpellsToSpellbook(this.class_code, this.chosen_archetype, 2);
        } else if (i == 9) {
            str = str2 + this.archetype_info_textView.getText() + "\n";
            mainActivity.allData.classTracker.addFeature(this.class_code, 1, (this.level_code * 100) + this.chosen_archetype);
        } else {
            str = str2 + resources.getStringArray(R.array.warlock_pact_descriptions)[this.chosen_archetype] + " (see rules)\n";
            mainActivity.allData.classTracker.addFeature(this.class_code, 0, this.chosen_archetype);
            if (this.chosen_archetype == 0) {
                if (mainActivity.allData.spellList.getSlotsUsed(1) > 24) {
                    mainActivity.allData.spellList.removeSpell(1, 24);
                }
                mainActivity.allData.spellList.addSpell(2, "Find Familiar");
            }
        }
        mainActivity.allData.noteList.appendNote(0, str);
        mainActivity.updateAllFragments();
        if (this.class_code == 11) {
            mainActivity.characterWarlockReplaceInvocation(3);
        }
    }
}
