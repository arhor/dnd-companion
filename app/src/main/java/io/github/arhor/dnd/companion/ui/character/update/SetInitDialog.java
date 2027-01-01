package io.github.arhor.dnd.companion.ui.character.update;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.domain.CharacterSkills;
import io.github.arhor.dnd.companion.ui.MainActivity;

public class SetInitDialog extends DialogFragment {
    CheckBox add_proficiency_checkBox;
    int dex_mod;
    EditText dex_mod_change_text;
    TextView dex_mod_textView;
    CheckBox double_proficiency_checkBox;
    Spinner extra_ability_spinner;
    TextView extra_ability_textView;
    CheckBox half_proficiency_checkBox;
    int improvedInitiative;
    Button initButton;
    EditText init_misc_change_text;
    int init_misc_mod;
    TextView init_title_textView;
    TextView misc_mod_textView;
    int proficiencyBonus;
    CheckBox round_up_checkBox;
    final int FEAT_BONUS = 5;
    private final TextWatcher dexModChangeListener = new TextWatcher() {
        @Override
        public void afterTextChanged(Editable editable) {
        }

        @Override
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            try {
                SetInitDialog.this.dex_mod = Integer.parseInt(charSequence.toString());
            } catch (NumberFormatException unused) {
                SetInitDialog.this.dex_mod = 0;
            }
            SetInitDialog.this.updateInitButton();
        }
    };
    private final TextWatcher miscModChangeListener = new TextWatcher() {
        @Override
        public void afterTextChanged(Editable editable) {
        }

        @Override
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            try {
                SetInitDialog.this.init_misc_mod = Integer.parseInt(charSequence.toString());
            } catch (NumberFormatException unused) {
                SetInitDialog.this.init_misc_mod = 0;
            }
            SetInitDialog.this.updateInitButton();
        }
    };
    private final CompoundButton.OnCheckedChangeListener improvedCheckedChangeListener = (compoundButton, z) -> {
            if (compoundButton.getId() == SetInitDialog.this.add_proficiency_checkBox.getId()) {
                if (z) {
                    SetInitDialog.this.double_proficiency_checkBox.setVisibility(View.VISIBLE);
                    SetInitDialog.this.half_proficiency_checkBox.setVisibility(View.GONE);
                } else {
                    SetInitDialog.this.double_proficiency_checkBox.setVisibility(View.GONE);
                    SetInitDialog.this.half_proficiency_checkBox.setVisibility(View.VISIBLE);
                }
            } else if (compoundButton.getId() != SetInitDialog.this.double_proficiency_checkBox.getId()) {
                if (compoundButton.getId() != SetInitDialog.this.half_proficiency_checkBox.getId()) {
                    compoundButton.getId();
                    SetInitDialog.this.round_up_checkBox.getId();
                } else if (z) {
                    SetInitDialog.this.round_up_checkBox.setVisibility(View.VISIBLE);
                } else {
                    SetInitDialog.this.round_up_checkBox.setVisibility(View.GONE);
                }
            }
            SetInitDialog.this.updateInitButton();
        };

    @Override
    @NonNull
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(getActivity(), R.style.CharacterDialog));
        View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.set_init_dialog, null);
        builder.setView(viewInflate);
        MainActivity mainActivity = (MainActivity) getActivity();
        this.dex_mod_change_text = viewInflate.findViewById(R.id.init_dex_mod_editText);
        this.init_misc_change_text = viewInflate.findViewById(R.id.init_misc_mod_editText);
        this.initButton = viewInflate.findViewById(R.id.init_btn);
        this.add_proficiency_checkBox = viewInflate.findViewById(R.id.add_proficiency_checkBox);
        this.double_proficiency_checkBox = viewInflate.findViewById(R.id.double_proficiency_checkBox);
        this.half_proficiency_checkBox = viewInflate.findViewById(R.id.half_proficiency_checkBox);
        this.round_up_checkBox = viewInflate.findViewById(R.id.round_up_proficiency_checkBox);
        this.extra_ability_spinner = viewInflate.findViewById(R.id.ability_to_init_spinner);
        ArrayAdapter<CharSequence> arrayAdapterCreateFromResource = CustomAdapter.createFromResource(getActivity(), R.array.extra_ability_array, R.layout.simpler_spinner_item);
        arrayAdapterCreateFromResource.setDropDownViewResource(R.layout.simpler_spinner_dropdown_item);
        this.extra_ability_spinner.setAdapter(arrayAdapterCreateFromResource);
        this.init_title_textView = viewInflate.findViewById(R.id.init_text);
        this.dex_mod_textView = viewInflate.findViewById(R.id.dex_mod_textView);
        this.misc_mod_textView = viewInflate.findViewById(R.id.misc_mod_textView);
        this.extra_ability_textView = viewInflate.findViewById(R.id.ability_to_init_textView);
        mainActivity.setTextStyle(this.init_title_textView, 0);
        mainActivity.setTextStyle(this.dex_mod_textView, 0);
        mainActivity.setTextStyle(this.misc_mod_textView, 0);
        mainActivity.setTextStyle(this.extra_ability_textView, 0);
        mainActivity.setTextStyle(this.dex_mod_change_text, 0);
        mainActivity.setTextStyle(this.init_misc_change_text, 0);
        mainActivity.setTextStyle(this.initButton, 0);
        mainActivity.setTextStyle(this.dex_mod_textView, 0);
        mainActivity.setTextStyle(this.add_proficiency_checkBox, 0);
        mainActivity.setTextStyle(this.double_proficiency_checkBox, 0);
        mainActivity.setTextStyle(this.half_proficiency_checkBox, 0);
        mainActivity.setTextStyle(this.round_up_checkBox, 0);
        this.dex_mod = mainActivity.currentCharacter().abilityScores.getMod(1);
        this.init_misc_mod = mainActivity.currentCharacter().initMiscMod + mainActivity.currentCharacter().improvedInitiative;
        this.dex_mod_change_text.setText(String.format(java.util.Locale.ROOT, "%d", this.dex_mod));
        this.init_misc_change_text.setText(String.format(java.util.Locale.ROOT, "%d", this.init_misc_mod));
        this.add_proficiency_checkBox.setChecked(mainActivity.currentCharacter().skillInfo.getSkill(18));
        this.double_proficiency_checkBox.setChecked(mainActivity.currentCharacter().skillInfo.getDouble(18) && mainActivity.currentCharacter().skillInfo.getSkill(18));
        this.half_proficiency_checkBox.setChecked(mainActivity.currentCharacter().skillInfo.getHalf(18) && !mainActivity.currentCharacter().skillInfo.getSkill(18));
        this.round_up_checkBox.setChecked(mainActivity.currentCharacter().skillInfo.getHalf(18) && mainActivity.currentCharacter().skillInfo.getRoundUp(18) && !mainActivity.currentCharacter().skillInfo.getSkill(18));
        if (this.add_proficiency_checkBox.isChecked()) {
            this.double_proficiency_checkBox.setVisibility(View.VISIBLE);
            this.half_proficiency_checkBox.setVisibility(View.GONE);
        }
        if (this.half_proficiency_checkBox.isChecked()) {
            this.round_up_checkBox.setVisibility(View.VISIBLE);
        }
        this.proficiencyBonus = mainActivity.currentCharacter().proficiencyBonus;
        this.extra_ability_spinner.setSelection(mainActivity.currentCharacter().customData.getExtraAbilityModifierToInitiative());
        this.extra_ability_spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {
            }

            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
                SetInitDialog.this.updateInitButton();
            }
        });
        updateInitButton();
        this.dex_mod_change_text.addTextChangedListener(this.dexModChangeListener);
        this.init_misc_change_text.addTextChangedListener(this.miscModChangeListener);
        this.add_proficiency_checkBox.setOnCheckedChangeListener(this.improvedCheckedChangeListener);
        this.double_proficiency_checkBox.setOnCheckedChangeListener(this.improvedCheckedChangeListener);
        this.half_proficiency_checkBox.setOnCheckedChangeListener(this.improvedCheckedChangeListener);
        this.round_up_checkBox.setOnCheckedChangeListener(this.improvedCheckedChangeListener);
        builder.setPositiveButton(R.string.alert_dialog_ok, (dialogInterface, i) -> SetInitDialog.this.changeInit());
        return builder.create();
    }

    private static class CustomAdapter extends ArrayAdapter<CharSequence> {
        public CustomAdapter(Context context, int i, int i2) {
            super(context, i, i2);
        }

        @Override
        @NonNull
        public View getView(int i, @Nullable View view, @NonNull ViewGroup viewGroup) {
            View view2 = super.getView(i, view, viewGroup);
            ((TextView) view2).setTypeface(Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL));
            return view2;
        }
    }

    public void updateInitButton() {
        double d;
        double dFloor;
        int mod = this.dex_mod + this.init_misc_mod;
        if (this.add_proficiency_checkBox.isChecked()) {
            mod += this.proficiencyBonus;
            if (this.double_proficiency_checkBox.isChecked()) {
                mod += this.proficiencyBonus;
            }
        } else if (this.half_proficiency_checkBox.isChecked()) {
            if (this.round_up_checkBox.isChecked()) {
                d = mod;
                dFloor = Math.ceil(((double) this.proficiencyBonus) / 2.0d);
            } else {
                d = mod;
                dFloor = Math.floor(((double) this.proficiencyBonus) / 2.0d);
            }
            mod = (int) (d + dFloor);
        }
        int selectedItemPosition = this.extra_ability_spinner.getSelectedItemPosition() - 1;
        if (selectedItemPosition >= 0 && selectedItemPosition < 6) {
            mod += ((MainActivity) getActivity()).currentCharacter().abilityScores.getMod(selectedItemPosition);
        }
        this.initButton.setText(String.format(java.util.Locale.ROOT, "%d", mod));
    }

    public void changeInit() {
        MainActivity mainActivity = (MainActivity) getActivity();
        mainActivity.currentCharacter().initMiscMod = this.init_misc_mod;
        boolean z = false;
        mainActivity.currentCharacter().improvedInitiative = 0;
        mainActivity.currentCharacter().saveToDB |= 1;
        mainActivity.currentCharacter().skillInfo.setSkill(18, this.add_proficiency_checkBox.isChecked());
        mainActivity.currentCharacter().skillInfo.setDouble(18, this.double_proficiency_checkBox.isChecked() && this.add_proficiency_checkBox.isChecked());
        mainActivity.currentCharacter().skillInfo.setHalf(18, this.half_proficiency_checkBox.isChecked() && !this.add_proficiency_checkBox.isChecked());
        CharacterSkills characterskills = mainActivity.currentCharacter().skillInfo;
        if (this.half_proficiency_checkBox.isChecked() && this.round_up_checkBox.isChecked() && !this.add_proficiency_checkBox.isChecked()) {
            z = true;
        }
        characterskills.setRoundUp(18, z);
        mainActivity.currentCharacter().customData.setExtraAbilityModifierToInitiative(this.extra_ability_spinner.getSelectedItemPosition());
        mainActivity.updateDefenseFragment(true);
    }
}
