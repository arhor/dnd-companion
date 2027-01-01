package io.github.arhor.dnd.companion.ui.character.update;

import android.app.AlertDialog;
import android.app.Dialog;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;

import java.util.Locale;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.ui.MainActivity;

public class SetSkillsDialog extends DialogFragment {
    public int ability_mod;
    public EditText ability_mod_text;
    public TextView ability_name_textView;
    public CheckBox class_skill_checkBox;
    public boolean double_bonus;
    public CheckBox double_skill_checkBox;
    public boolean half_bonus;
    public CheckBox half_skill_checkBox;
    public int misc_bonus;
    public EditText misc_bonus_text;
    public TextView misc_textView;
    public int proficiency_bonus;
    public TextView proficiency_bonus1_textView;
    public boolean proficient_with_skill;
    public boolean round_up;
    public CheckBox round_up_checkBox;
    public String skillName;
    public int skillNumber;
    public TextView skill_name_textView;
    public EditText skill_proficiency_text;
    public TextView skill_total_textView;
    private final TextWatcher allSkillsChangeListener = new TextWatcher() {
        @Override
        public void afterTextChanged(Editable editable) {
        }

        @Override
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            int i4;
            try {
                i4 = Integer.parseInt(charSequence.toString());
            } catch (NumberFormatException unused) {
                i4 = 0;
            }
            if (charSequence.hashCode() == SetSkillsDialog.this.skill_proficiency_text.getText().hashCode()) {
                SetSkillsDialog.this.proficiency_bonus = i4;
            } else if (charSequence.hashCode() == SetSkillsDialog.this.ability_mod_text.getText().hashCode()) {
                SetSkillsDialog.this.ability_mod = i4;
            } else if (charSequence.hashCode() == SetSkillsDialog.this.misc_bonus_text.getText().hashCode()) {
                SetSkillsDialog.this.misc_bonus = i4;
            }
            SetSkillsDialog.this.updateSkillBonusTotal();
        }
    };

    private final CompoundButton.OnCheckedChangeListener skillCheckedChangeListener = (compoundButton, z) -> {
        SetSkillsDialog.this.proficient_with_skill = z;
        if (z) {
            SetSkillsDialog.this.double_skill_checkBox.setVisibility(View.VISIBLE);
            SetSkillsDialog.this.half_skill_checkBox.setVisibility(View.GONE);
            SetSkillsDialog.this.round_up_checkBox.setVisibility(View.INVISIBLE);
            SetSkillsDialog.this.half_skill_checkBox.setChecked(false);
        } else {
            SetSkillsDialog.this.double_skill_checkBox.setVisibility(View.GONE);
            SetSkillsDialog.this.half_skill_checkBox.setVisibility(View.VISIBLE);
            if (SetSkillsDialog.this.half_bonus) {
                SetSkillsDialog.this.round_up_checkBox.setVisibility(View.VISIBLE);
            } else {
                SetSkillsDialog.this.round_up_checkBox.setVisibility(View.INVISIBLE);
            }
        }
        SetSkillsDialog.this.updateSkillBonusTotal();
    };

    private final CompoundButton.OnCheckedChangeListener proficiencyCheckedChangeListener = (compoundButton, z) -> {
        if (compoundButton.getId() == SetSkillsDialog.this.double_skill_checkBox.getId()) {
            SetSkillsDialog.this.double_bonus = z;
        } else if (compoundButton.getId() == SetSkillsDialog.this.half_skill_checkBox.getId()) {
            SetSkillsDialog.this.half_bonus = z;
            if (z) {
                SetSkillsDialog.this.round_up_checkBox.setVisibility(View.VISIBLE);
                SetSkillsDialog.this.class_skill_checkBox.setChecked(false);
            } else {
                SetSkillsDialog.this.round_up_checkBox.setVisibility(View.INVISIBLE);
            }
        } else if (compoundButton.getId() == SetSkillsDialog.this.round_up_checkBox.getId()) {
            SetSkillsDialog.this.round_up = z;
        }
        SetSkillsDialog.this.updateSkillBonusTotal();
    };

    @NonNull
    @Override
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(getActivity(), R.style.CharacterDialog));
        View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.set_skills_dialog, null);
        builder.setView(viewInflate);
        MainActivity mainActivity = (MainActivity) getActivity();
        this.skill_proficiency_text = viewInflate.findViewById(R.id.skill_proficiency_bonus_editText);
        this.ability_mod_text = viewInflate.findViewById(R.id.skill_ability_mod_editText);
        this.misc_bonus_text = viewInflate.findViewById(R.id.skill_misc_bonus_editText);
        this.skill_name_textView = viewInflate.findViewById(R.id.skill_name_textView);
        this.skill_total_textView = viewInflate.findViewById(R.id.skill_total_textView);
        this.ability_name_textView = viewInflate.findViewById(R.id.skill_ability_name_textView);
        this.class_skill_checkBox = viewInflate.findViewById(R.id.class_skill_checkBox);
        this.proficiency_bonus1_textView = viewInflate.findViewById(R.id.skill_proficiency_textView);
        this.double_skill_checkBox = viewInflate.findViewById(R.id.double_skill_checkBox);
        this.half_skill_checkBox = viewInflate.findViewById(R.id.half_skill_checkBox);
        this.round_up_checkBox = viewInflate.findViewById(R.id.round_up_skill_checkBox);
        TextView textView = viewInflate.findViewById(R.id.skill_misc_textView);
        this.misc_textView = textView;
        mainActivity.setTextStyle(textView, 0);
        mainActivity.setTextStyle(this.skill_proficiency_text, 0);
        mainActivity.setTextStyle(this.ability_mod_text, 0);
        mainActivity.setTextStyle(this.misc_bonus_text, 0);
        mainActivity.setTextStyle(this.skill_name_textView, 1);
        mainActivity.setTextStyle(this.skill_total_textView, 0);
        mainActivity.setTextStyle(this.ability_name_textView, 0);
        mainActivity.setTextStyle(this.class_skill_checkBox, 0);
        mainActivity.setTextStyle(this.proficiency_bonus1_textView, 0);
        mainActivity.setTextStyle(this.double_skill_checkBox, 0);
        mainActivity.setTextStyle(this.half_skill_checkBox, 0);
        mainActivity.setTextStyle(this.round_up_checkBox, 0);
        this.proficiency_bonus = mainActivity.currentCharacter().proficiencyBonus;
        this.misc_bonus = mainActivity.currentCharacter().skillInfo.getBonus(this.skillNumber);
        this.proficient_with_skill = mainActivity.currentCharacter().skillInfo.getSkill(this.skillNumber);
        this.double_bonus = mainActivity.currentCharacter().skillInfo.getDouble(this.skillNumber);
        this.half_bonus = mainActivity.currentCharacter().skillInfo.getHalf(this.skillNumber);
        this.round_up = mainActivity.currentCharacter().skillInfo.getRoundUp(this.skillNumber);
        getAbilityModValue();
        this.skill_name_textView.setText(this.skillName);
        this.skill_proficiency_text.setText(String.format(java.util.Locale.getDefault(), "%d", this.proficiency_bonus));
        this.ability_mod_text.setText(String.format(java.util.Locale.getDefault(), "%d", this.ability_mod));
        this.misc_bonus_text.setText(String.format(java.util.Locale.getDefault(), "%d", this.misc_bonus));
        this.class_skill_checkBox.setChecked(this.proficient_with_skill);
        this.double_skill_checkBox.setChecked(this.double_bonus);
        this.half_skill_checkBox.setChecked(this.half_bonus);
        this.round_up_checkBox.setChecked(this.round_up);
        if (this.proficient_with_skill) {
            this.double_skill_checkBox.setVisibility(View.VISIBLE);
            this.half_skill_checkBox.setVisibility(View.GONE);
            this.round_up_checkBox.setVisibility(View.INVISIBLE);
        } else {
            this.double_skill_checkBox.setVisibility(View.GONE);
            this.half_skill_checkBox.setVisibility(View.VISIBLE);
            if (this.half_bonus) {
                this.round_up_checkBox.setVisibility(View.VISIBLE);
            } else {
                this.round_up_checkBox.setVisibility(View.INVISIBLE);
            }
        }
        updateSkillBonusTotal();
        this.skill_proficiency_text.addTextChangedListener(this.allSkillsChangeListener);
        this.ability_mod_text.addTextChangedListener(this.allSkillsChangeListener);
        this.misc_bonus_text.addTextChangedListener(this.allSkillsChangeListener);
        this.class_skill_checkBox.setOnCheckedChangeListener(this.skillCheckedChangeListener);
        this.double_skill_checkBox.setOnCheckedChangeListener(this.proficiencyCheckedChangeListener);
        this.half_skill_checkBox.setOnCheckedChangeListener(this.proficiencyCheckedChangeListener);
        this.round_up_checkBox.setOnCheckedChangeListener(this.proficiencyCheckedChangeListener);

        builder.setPositiveButton(R.string.alert_dialog_ok, (dialogInterface, i) -> SetSkillsDialog.this.changeSkills());
        return builder.create();
    }

    private void getAbilityModValue() {
        final FragmentActivity activity = getActivity();
        if (!(activity instanceof MainActivity mainActivity)) {
            return;
        }
        final int currSkillNum = skillNumber;

        if (currSkillNum == 0) {
            ability_mod = mainActivity.currentCharacter().abilityScores.getMod(0);
            ability_name_textView.setText(R.string.ability_str_short);
        } else if (currSkillNum < 4) {
            ability_mod = mainActivity.currentCharacter().abilityScores.getMod(1);
            ability_name_textView.setText(R.string.ability_dex_short);
        } else if (currSkillNum < 9) {
            ability_mod = mainActivity.currentCharacter().abilityScores.getMod(3);
            ability_name_textView.setText(R.string.ability_int_short);
        } else if (currSkillNum < 14) {
            ability_mod = mainActivity.currentCharacter().abilityScores.getMod(4);
            ability_name_textView.setText(R.string.ability_wis_short);
        } else {
            ability_mod = mainActivity.currentCharacter().abilityScores.getMod(5);
            ability_name_textView.setText(R.string.ability_cha_short);
        }
    }

    public void updateSkillBonusTotal() {
        int iFloor;
        int i = this.ability_mod + this.misc_bonus;
        if (this.proficient_with_skill) {
            iFloor = this.proficiency_bonus;
            i += iFloor;
            if (this.double_bonus) {
                i += iFloor;
            }
        } else if (this.half_bonus) {
            iFloor = (int) Math.floor((double) this.proficiency_bonus / 2);
            if (this.round_up) {
                iFloor = (int) Math.ceil((double) this.proficiency_bonus / 2);
            }
            i += iFloor;
        }
        this.skill_total_textView.setText(String.format(Locale.ROOT, "%d", i));
    }

    public void changeSkills() {
        MainActivity mainActivity = (MainActivity) getActivity();
        mainActivity.currentCharacter().skillInfo.setSkill(this.skillNumber, this.proficient_with_skill);
        mainActivity.currentCharacter().skillInfo.setBonus(this.skillNumber, this.misc_bonus);
        mainActivity.currentCharacter().skillInfo.setDouble(this.skillNumber, this.double_bonus);
        mainActivity.currentCharacter().skillInfo.setHalf(this.skillNumber, this.half_bonus);
        mainActivity.currentCharacter().skillInfo.setRoundUp(this.skillNumber, this.round_up);
        mainActivity.updateSkillsFragment(true);
    }
}
