package io.github.arhor.dnd.companion.ui.character.create;


import android.app.AlertDialog;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.fragment.app.DialogFragment;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.ui.MainActivity;

public class CreationWizardClericDomainDialog extends DialogFragment {
    public TextView choose_domain_textView;
    public boolean continue_wizard;
    public TextView domain_info_textView;
    public RadioGroup domain_radioGroup;
    public LinearLayout knowledge_layout;
    public int knowledge_skills;
    public LinearLayout nature_layout;
    public int nature_skills;
    public RadioButton[] domain_button = new RadioButton[9];
    public CheckBox[] knowledge_skills_checkBox = new CheckBox[4];
    public CheckBox[] nature_skills_checkBox = new CheckBox[3];

    public RadioGroup.OnCheckedChangeListener domainCheckedChangeListener = (radioGroup, i) -> {
        String str;
        if (i == domain_button[0].getId()) {
            knowledge_layout.setVisibility(View.VISIBLE);
            nature_layout.setVisibility(View.GONE);
            str = "Bonus Spells: Command, Identify\nTwo Extra Languages\nTwo Knowledge Skills with double proficiency bonus";
        } else if (i == domain_button[1].getId()) {
            knowledge_layout.setVisibility(View.GONE);
            nature_layout.setVisibility(View.GONE);
            str = "Bonus Spells: Bless, Cure Wounds\nHeavy Armor Proficiency\nMore Potent Healing Spells";
        } else if (i == domain_button[2].getId()) {
            knowledge_layout.setVisibility(View.GONE);
            nature_layout.setVisibility(View.GONE);
            str = "Bonus Spells: Burning Hands, Faerie Fire\nBonus Cantrip: Light\nImpose Disadvantage When Attacked";
        } else if (i == domain_button[3].getId()) {
            knowledge_layout.setVisibility(View.GONE);
            nature_layout.setVisibility(View.VISIBLE);
            str = "Bonus Spells: Animal Friendship, Speak with Animals\nHeavy Armor Proficiency\nGain a Druid Cantrip and Skill";
        } else if (i == domain_button[4].getId()) {
            knowledge_layout.setVisibility(View.GONE);
            nature_layout.setVisibility(View.GONE);
            str = "Bonus Spells: Fog Cloud, Thunderwave\nHeavy Armor and Martial Weapon Proficiencies\nShock Attacker with Lightning";
        } else if (i == domain_button[5].getId()) {
            knowledge_layout.setVisibility(View.GONE);
            nature_layout.setVisibility(View.GONE);
            str = "Bonus Spells: Charm Person, Disguise Self\nGrant an Ally Advantage on Stealth";
        } else if (i == domain_button[6].getId()) {
            knowledge_layout.setVisibility(View.GONE);
            nature_layout.setVisibility(View.GONE);
            str = "Bonus Spells: Divine Favor, Shield of Faith\nHeavy Armor and Martial Weapon Proficiencies\nAttack as a Bonus Action";
        } else if (i == domain_button[7].getId()) {
            knowledge_layout.setVisibility(View.GONE);
            nature_layout.setVisibility(View.GONE);
            str = "Bonus Spells: False Life, Ray of Sickness\nMartial Weapon Proficiency\nGain a Necromancy Cantrip";
        } else {
            knowledge_layout.setVisibility(View.GONE);
            nature_layout.setVisibility(View.GONE);
            str = "Bonus Spells: Detect Magic, Magic Missile\nArcana Skill\nGain Two Wizard Cantrip";
        }
        domain_info_textView.setText(str);
    };

    public CompoundButton.OnCheckedChangeListener knowledgeCheckedChangeListener = (compoundButton, z) -> {
        if (z) {
            knowledge_skills++;
            if (knowledge_skills == 2) {
                for (int i = 0; i < 4; i++) {
                    if (!knowledge_skills_checkBox[i].isChecked() && knowledge_skills_checkBox[i].isEnabled()) {
                        knowledge_skills_checkBox[i].setEnabled(false);
                    }
                }
                return;
            }
            return;
        }
        if (knowledge_skills == 2) {
            for (int i2 = 0; i2 < 4; i2++) {
                if (!knowledge_skills_checkBox[i2].isChecked() && !knowledge_skills_checkBox[i2].isEnabled()) {
                    knowledge_skills_checkBox[i2].setEnabled(true);
                }
            }
        }
        knowledge_skills--;
    };

    public CompoundButton.OnCheckedChangeListener natureCheckedChangeListener = (compoundButton, z) -> {
        if (z) {
            nature_skills++;
            if (nature_skills == 1) {
                for (int i = 0; i < 3; i++) {
                    if (!nature_skills_checkBox[i].isChecked() && nature_skills_checkBox[i].isEnabled()) {
                        nature_skills_checkBox[i].setEnabled(false);
                    }
                }
                return;
            }
            return;
        }
        if (nature_skills == 1) {
            for (int i2 = 0; i2 < 3; i2++) {
                if (!nature_skills_checkBox[i2].isChecked() && !nature_skills_checkBox[i2].isEnabled()) {
                    nature_skills_checkBox[i2].setEnabled(true);
                }
            }
        }
        nature_skills--;
    };

    @Override
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.creation_wizard_cleric_domain_dialog, null);
        builder.setView(viewInflate);
        MainActivity mainActivity = (MainActivity) getActivity();
        this.domain_info_textView = viewInflate.findViewById(R.id.domain_info_textView);
        RadioGroup radioGroup = viewInflate.findViewById(R.id.domain_radioGroup);
        this.domain_radioGroup = radioGroup;
        radioGroup.setOnCheckedChangeListener(this.domainCheckedChangeListener);
        int i = 0;
        while (i < 9) {
            int i2 = i + 1;
            this.domain_button[i] = viewInflate.findViewById(getResources().getIdentifier("domain" + i2 + "_radioButton", "id", getActivity().getPackageName()));
            mainActivity.setTextStyle(this.domain_button[i], 0);
            i = i2;
        }
        this.knowledge_layout = viewInflate.findViewById(R.id.knowledge_skills_layout);
        this.nature_layout = viewInflate.findViewById(R.id.nature_skills_layout);
        int i3 = 0;
        while (i3 < 4) {
            int i4 = i3 + 1;
            this.knowledge_skills_checkBox[i3] = viewInflate.findViewById(getResources().getIdentifier("knowledge" + i4 + "_checkBox", "id", getActivity().getPackageName()));
            mainActivity.setTextStyle(this.knowledge_skills_checkBox[i3], 0);
            this.knowledge_skills_checkBox[i3].setOnCheckedChangeListener(this.knowledgeCheckedChangeListener);
            if (i3 < 3) {
                this.nature_skills_checkBox[i3] = viewInflate.findViewById(getResources().getIdentifier("nature" + i4 + "_checkBox", "id", getActivity().getPackageName()));
                mainActivity.setTextStyle(this.nature_skills_checkBox[i3], 0);
                this.nature_skills_checkBox[i3].setOnCheckedChangeListener(this.natureCheckedChangeListener);
            }
            i3 = i4;
        }
        this.domain_radioGroup.check(this.domain_button[0].getId());
        TextView textView = viewInflate.findViewById(R.id.choose_domain_textView);
        this.choose_domain_textView = textView;
        mainActivity.setTextStyle(textView, 1);
        mainActivity.setTextStyle(this.domain_info_textView, 0);
        this.knowledge_skills = 0;
        this.nature_skills = 0;
        builder.setPositiveButton(R.string.alert_dialog_ok, (dialogInterface, i5) -> CreationWizardClericDomainDialog.this.setDomain());
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setCancelable(false);
        alertDialogCreate.setCanceledOnTouchOutside(false);
        return alertDialogCreate;
    }

    public void setDomain() {
        String str;
        String str2;
        String str3;
        MainActivity mainActivity = (MainActivity) getActivity();
        if (this.domain_radioGroup.getCheckedRadioButtonId() == this.domain_button[0].getId()) {
            mainActivity.allData.classTracker.setArchetype(0, 0);
            mainActivity.allData.noteList.appendNote(4, "Two Extra Languages\n");
            if (this.knowledge_skills_checkBox[0].isChecked()) {
                mainActivity.allData.skillInfo.setSkill(4, true);
                mainActivity.allData.skillInfo.setDouble(4, true);
            }
            if (this.knowledge_skills_checkBox[1].isChecked()) {
                mainActivity.allData.skillInfo.setSkill(5, true);
                mainActivity.allData.skillInfo.setDouble(5, true);
            }
            if (this.knowledge_skills_checkBox[2].isChecked()) {
                mainActivity.allData.skillInfo.setSkill(7, true);
                mainActivity.allData.skillInfo.setDouble(7, true);
            }
            if (this.knowledge_skills_checkBox[3].isChecked()) {
                mainActivity.allData.skillInfo.setSkill(8, true);
                mainActivity.allData.skillInfo.setDouble(8, true);
            }
            str = "Command";
            str2 = "Identify";
            str3 = "Cleric Archetype: Knowledge\n• Two extra languages, two knowledge skills with double proficiency bonus";
        } else if (this.domain_radioGroup.getCheckedRadioButtonId() == this.domain_button[1].getId()) {
            mainActivity.allData.classTracker.setArchetype(0, 1);
            mainActivity.allData.noteList.replacePartOfNote(1, "Shields", "Heavy Armor, Shields");
            str = "Bless";
            str2 = "Cure Wounds";
            str3 = "Cleric Archetype: Life\n• Healing spells of at least 1st level heal an additional 2 + spell level";
        } else if (this.domain_radioGroup.getCheckedRadioButtonId() == this.domain_button[2].getId()) {
            mainActivity.allData.classTracker.setArchetype(0, 2);
            mainActivity.allData.spellList.addSpell(0, "Light");
            str = "Burning Hands";
            str2 = "Faerie Fire";
            str3 = "Cleric Archetype: Light\n• Bonus cantrip - Light\n• As a reaction, use a flash of light to impose disadvantage on an attack against you from a creature within 30 feet (Wis mod times per day)";
        } else if (this.domain_radioGroup.getCheckedRadioButtonId() == this.domain_button[3].getId()) {
            mainActivity.allData.classTracker.setArchetype(0, 3);
            if (this.nature_skills_checkBox[0].isChecked()) {
                mainActivity.allData.skillInfo.setSkill(9, true);
            } else if (this.nature_skills_checkBox[1].isChecked()) {
                mainActivity.allData.skillInfo.setSkill(7, true);
            } else if (this.nature_skills_checkBox[2].isChecked()) {
                mainActivity.allData.skillInfo.setSkill(13, true);
            }
            str = "Animal Friendship";
            str2 = "Speak with Animals";
            str3 = "Cleric Archetype: Nature\n• Learn one Druid Cantrip";
        } else if (this.domain_radioGroup.getCheckedRadioButtonId() == this.domain_button[4].getId()) {
            mainActivity.allData.classTracker.setArchetype(0, 4);
            mainActivity.allData.noteList.replacePartOfNote(1, "Shields", "Heavy Armor, Shields");
            mainActivity.allData.noteList.replacePartOfNote(2, "Simple Weapons", "Simple Weapons, Martial Weapons");
            str = "Fog Cloud";
            str2 = "Thunderwave";
            str3 = "Cleric Archetype: Tempest\n• When an adjacent creature hits you with an attack, you can shock it by using your reaction dealing 2d8 lightning or thunder damage with a Dex save for half damage (Wis mod times per day)";
        } else if (this.domain_radioGroup.getCheckedRadioButtonId() == this.domain_button[5].getId()) {
            mainActivity.allData.classTracker.setArchetype(0, 5);
            str = "Charm Person";
            str2 = "Disguise Self";
            str3 = "Cleric Archetype: Trickery\n• You can touch an ally as an action to grant it advantage on stealth checks for one hour or until you use this ability again";
        } else if (this.domain_radioGroup.getCheckedRadioButtonId() == this.domain_button[6].getId()) {
            mainActivity.allData.classTracker.setArchetype(0, 6);
            mainActivity.allData.noteList.replacePartOfNote(1, "Shields", "Heavy Armor, Shields");
            mainActivity.allData.noteList.replacePartOfNote(2, "Simple Weapons", "Simple Weapons, Martial Weapons");
            str = "Divine Favor";
            str2 = "Shield of Faith";
            str3 = "Cleric Archetype: War\n• You can make an attack as a bonus action after using an attack action (Wis mod times per day)";
        } else if (this.domain_radioGroup.getCheckedRadioButtonId() == this.domain_button[7].getId()) {
            mainActivity.allData.classTracker.setArchetype(0, 7);
            mainActivity.allData.noteList.replacePartOfNote(2, "Simple Weapons", "Simple Weapons, Martial Weapons");
            str = "False Life";
            str2 = "Ray of Sickness";
            str3 = "Cleric Archetype: Death\n• Gain a cantrip of the necromancy school, and your single target necromancy cantrips can target two adjacent enemies";
        } else {
            mainActivity.allData.classTracker.setArchetype(0, 8);
            mainActivity.allData.skillInfo.setSkill(4, true);
            str = "Detect Magic";
            str2 = "Magic Missile";
            str3 = "Cleric Archetype: Arcana\n• Learn two wizard cantrips";
        }
        mainActivity.allData.noteList.replacePartOfNote(0, "Cleric Archetype:", str3);
        mainActivity.allData.saveToDB |= 512;
        mainActivity.allData.spellList.addSpell(1, str);
        mainActivity.allData.spellList.addSpell(1, str2);
        mainActivity.allData.spellList.showSpellLevel(1, true);
        if (this.continue_wizard) {
            mainActivity.characterWizardVariantHumanCheck();
        } else {
            mainActivity.updateAllFragments();
        }
    }
}
