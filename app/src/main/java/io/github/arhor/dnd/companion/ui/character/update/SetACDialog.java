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
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.domain.CustomArmor;
import io.github.arhor.dnd.companion.ui.MainActivity;

public class SetACDialog extends DialogFragment {
    private final TextWatcher allDefenseChangeListener = new TextWatcher() {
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
            if (charSequence.hashCode() == SetACDialog.this.armor_change_text.getText().hashCode()) {
                SetACDialog.this.ac_from_armor = i4;
            } else if (charSequence.hashCode() == SetACDialog.this.shield_change_text.getText().hashCode()) {
                SetACDialog.this.ac_from_shield = i4;
            } else if (charSequence.hashCode() == SetACDialog.this.dex_mod_change_text.getText().hashCode()) {
                SetACDialog.this.dex_mod = i4;
            } else if (charSequence.hashCode() == SetACDialog.this.max_dex_change_text.getText().hashCode()) {
                if (SetACDialog.this.armor_type_spinner.getSelectedItemPosition() == 0 && SetACDialog.this.additional_ability_layout.getVisibility() == View.VISIBLE) {
                    SetACDialog.this.max_dex = i4;
                }
            } else if (charSequence.hashCode() == SetACDialog.this.misc_change_text.getText().hashCode()) {
                SetACDialog.this.ac_from_misc = i4;
            }
            SetACDialog.this.updateArmorButtons();
        }
    };
    private final AdapterView.OnItemSelectedListener abilitySpinnerListener = new AdapterView.OnItemSelectedListener() {
        @Override
        public void onNothingSelected(AdapterView<?> adapterView) {
        }

        @Override
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            SetACDialog.this.updateArmorButtons();
        }
    };
    private final AdapterView.OnItemSelectedListener typeSpinnerListener = new AdapterView.OnItemSelectedListener() {
        @Override
        public void onNothingSelected(AdapterView<?> adapterView) {
        }

        @Override
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            if (SetACDialog.this.additional_ability_layout.getVisibility() == View.VISIBLE) {
                SetACDialog.this.setArmorType(i - 1);
                SetACDialog.this.updateArmorButtons();
            } else {
                SetACDialog.this.setSelectArmorSpinner();
            }
        }
    };
    private final AdapterView.OnItemSelectedListener selectSpinnerListener = new AdapterView.OnItemSelectedListener() {
        @Override
        public void onNothingSelected(AdapterView<?> adapterView) {
        }

        @Override
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            String armorInfoAsDisplayString;
            if (SetACDialog.this.additional_ability_layout.getVisibility() == View.GONE) {
                int selectedItemPosition = SetACDialog.this.armor_type_spinner.getSelectedItemPosition();
                if (selectedItemPosition == 0 && i < SetACDialog.this.lightArmor.size()) {
                    armorInfoAsDisplayString = SetACDialog.this.lightArmor.get(i).getArmorInfoAsDisplayString();
                } else if (selectedItemPosition == 1 && i < SetACDialog.this.mediumArmor.size()) {
                    armorInfoAsDisplayString = SetACDialog.this.mediumArmor.get(i).getArmorInfoAsDisplayString();
                } else if (selectedItemPosition == 2 && i < SetACDialog.this.heavyArmor.size()) {
                    armorInfoAsDisplayString = SetACDialog.this.heavyArmor.get(i).getArmorInfoAsDisplayString();
                } else {
                    armorInfoAsDisplayString = "";
                }
                SetACDialog.this.info_textView.setText(armorInfoAsDisplayString);
            }
        }
    };
    private final View.OnClickListener armorButtonClickListener = view -> {
        boolean z = SetACDialog.this.additional_ability_layout.getVisibility() == View.VISIBLE;
        SetACDialog.this.additional_ability_layout.setVisibility(z ? View.GONE : View.VISIBLE);
        SetACDialog.this.select_armor_layout.setVisibility(z ? View.VISIBLE : View.GONE);
        SetACDialog.this.armor_button.setText(z ? R.string.alert_dialog_apply : R.string.select_weapon);
            int selectedItemPosition = SetACDialog.this.armor_type_spinner.getSelectedItemPosition();
            if (z) {
                int i = selectedItemPosition - 2;
                int i2 = Math.max(i, 0);
                SetACDialog.this.armor_type_spinner.setAdapter(SetACDialog.this.selectArmorAdapter);
                SetACDialog.this.armor_type_spinner.setSelection(i2);
                return;
            }
            SetACDialog.this.setArmorClassFromSelectedArmor();
            SetACDialog.this.armor_type_spinner.setAdapter(SetACDialog.this.armorTypesAdapter);
            SetACDialog.this.armor_type_spinner.setSelection(selectedItemPosition + 2);
        };
    int ac_from_armor;
    int ac_from_misc;
    int ac_from_shield;
    TextView ac_textView;
    LinearLayout additional_ability_layout;
    ArrayAdapter<CharSequence> armorTypesAdapter;
    Button armor_button;
    EditText armor_change_text;
    TextView armor_title_textView;
    int armor_type;
    Spinner armor_type_spinner;
    int dex_mod;
    EditText dex_mod_change_text;
    List<CustomArmor> heavyArmor;
    List<CharSequence> heavyNames;
    TextView info_textView;
    List<CustomArmor> lightArmor;
    List<CharSequence> lightNames;
    int max_dex;
    EditText max_dex_change_text;
    List<CustomArmor> mediumArmor;
    List<CharSequence> mediumNames;
    int medium_armor_max_dex;
    EditText misc_change_text;
    ArrayAdapter<CharSequence> selectArmorAdapter;
    LinearLayout select_armor_layout;
    Spinner select_armor_spinner;
    EditText shield_change_text;
    Spinner unarmored_defense_spinner;
    int unarmored_type;
    TextView[] label_textView = new TextView[8];
    int[] unarmored_ability_mods = new int[5];

    @NonNull
    @Override
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(getActivity(), R.style.CharacterDialog));
        View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.set_ac_dialog, null);
        builder.setView(viewInflate);
        MainActivity mainActivity = (MainActivity) getActivity();
        this.armor_change_text = viewInflate.findViewById(R.id.armor_editText);
        this.shield_change_text = viewInflate.findViewById(R.id.shield_editText);
        this.dex_mod_change_text = viewInflate.findViewById(R.id.dex_mod_editText);
        this.max_dex_change_text = viewInflate.findViewById(R.id.max_dex_editText);
        this.misc_change_text = viewInflate.findViewById(R.id.misc_editText);
        this.ac_textView = viewInflate.findViewById(R.id.armor_class_total_textView);
        this.info_textView = viewInflate.findViewById(R.id.armor_info_textView);
        this.armor_button = viewInflate.findViewById(R.id.select_armor_button);
        this.additional_ability_layout = viewInflate.findViewById(R.id.additional_ability_layout);
        this.select_armor_layout = viewInflate.findViewById(R.id.select_armor_layout);
        this.armor_title_textView = viewInflate.findViewById(R.id.armor_class_title_textView);
        this.label_textView[0] = viewInflate.findViewById(R.id.armor_bonus_textView);
        this.label_textView[1] = viewInflate.findViewById(R.id.shield_bonus_textView);
        this.label_textView[2] = viewInflate.findViewById(R.id.dex_mod_textView);
        this.label_textView[3] = viewInflate.findViewById(R.id.max_dex_textView);
        this.label_textView[4] = viewInflate.findViewById(R.id.misc_mod_textView);
        this.label_textView[5] = viewInflate.findViewById(R.id.armor_type_textView);
        this.label_textView[6] = viewInflate.findViewById(R.id.unarmored_defense_textView);
        this.label_textView[7] = viewInflate.findViewById(R.id.armor_list_textView);
        mainActivity.setTextStyle(this.armor_title_textView, 1);
        mainActivity.setTextStyle(this.label_textView[0], 0);
        mainActivity.setTextStyle(this.label_textView[1], 0);
        mainActivity.setTextStyle(this.label_textView[2], 0);
        mainActivity.setTextStyle(this.label_textView[3], 0);
        mainActivity.setTextStyle(this.label_textView[4], 0);
        mainActivity.setTextStyle(this.label_textView[5], 1);
        mainActivity.setTextStyle(this.label_textView[6], 1);
        mainActivity.setTextStyle(this.label_textView[7], 1);
        mainActivity.setTextStyle(this.ac_textView, 0);
        mainActivity.setTextStyle(this.armor_change_text, 0);
        mainActivity.setTextStyle(this.shield_change_text, 0);
        mainActivity.setTextStyle(this.dex_mod_change_text, 0);
        mainActivity.setTextStyle(this.max_dex_change_text, 0);
        mainActivity.setTextStyle(this.misc_change_text, 0);
        mainActivity.setTextStyle(this.info_textView, 0);
        mainActivity.setTextStyle(this.armor_button, 0);
        List<CharSequence> listAsList = Arrays.asList(getResources().getTextArray(R.array.armor_type_array));
        this.armorTypesAdapter = new CustomAdapter(getActivity(), R.layout.simpler_spinner_item, listAsList);
        this.selectArmorAdapter = new CustomAdapter(getActivity(), R.layout.simpler_spinner_item, listAsList.subList(2, 5));
        ArrayAdapter<CharSequence> arrayAdapterCreateFromResource = CustomAdapter.createFromResource(getActivity(), R.array.armor_type_array, R.layout.simpler_spinner_item);
        this.armorTypesAdapter = arrayAdapterCreateFromResource;
        arrayAdapterCreateFromResource.setDropDownViewResource(R.layout.simpler_spinner_dropdown_item);
        Spinner spinner = viewInflate.findViewById(R.id.armor_type_spinner);
        this.armor_type_spinner = spinner;
        spinner.setAdapter(this.armorTypesAdapter);
        this.unarmored_defense_spinner = viewInflate.findViewById(R.id.unarmored_defense_spinner);
        ArrayAdapter<CharSequence> arrayAdapterCreateFromResource2 = ArrayAdapter.createFromResource(getActivity(), R.array.unarmored_defense_ability_array, R.layout.simpler_spinner_item);
        arrayAdapterCreateFromResource2.setDropDownViewResource(R.layout.simpler_spinner_dropdown_item);
        this.unarmored_defense_spinner.setAdapter(arrayAdapterCreateFromResource2);
        this.select_armor_spinner = viewInflate.findViewById(R.id.armor_list_spinner);
        this.ac_from_armor = mainActivity.currentCharacter().armorBonus;
        this.ac_from_shield = mainActivity.currentCharacter().shieldBonus;
        this.ac_from_misc = mainActivity.currentCharacter().miscArmorBonus;
        this.dex_mod = mainActivity.currentCharacter().abilityScores.getMod(1);
        this.max_dex = mainActivity.currentCharacter().maxDex;
        this.medium_armor_max_dex = mainActivity.currentCharacter().customData.mediumArmorMaxDex;
        this.unarmored_ability_mods[0] = mainActivity.currentCharacter().abilityScores.getMod(0);
        this.unarmored_ability_mods[1] = mainActivity.currentCharacter().abilityScores.getMod(2);
        this.unarmored_ability_mods[2] = mainActivity.currentCharacter().abilityScores.getMod(3);
        this.unarmored_ability_mods[3] = mainActivity.currentCharacter().abilityScores.getMod(4);
        this.unarmored_ability_mods[4] = mainActivity.currentCharacter().abilityScores.getMod(5);
        int i = mainActivity.currentCharacter().unarmoredDefense;
        this.unarmored_type = i;
        if (i > 6) {
            this.unarmored_type = 0;
        } else if (i > 2) {
            this.unarmored_type = i - 1;
        }
        this.lightArmor = mainActivity.customManager().getListOfCustomArmorByType(0);
        this.mediumArmor = mainActivity.customManager().getListOfCustomArmorByType(1);
        this.heavyArmor = mainActivity.customManager().getListOfCustomArmorByType(2);
        setArmorNames();
        this.armor_change_text.setText(String.format(java.util.Locale.getDefault(), "%d", this.ac_from_armor));
        this.shield_change_text.setText(String.format(java.util.Locale.getDefault(), "%d", this.ac_from_shield));
        this.dex_mod_change_text.setText(String.format(java.util.Locale.getDefault(), "%d", this.dex_mod));
        this.max_dex_change_text.setText(String.format(java.util.Locale.getDefault(), "%d", this.max_dex));
        this.misc_change_text.setText(String.format(java.util.Locale.getDefault(), "%d", this.ac_from_misc));
        this.unarmored_defense_spinner.setSelection(this.unarmored_type);
        int i2 = mainActivity.currentCharacter().customData.armorType;
        this.armor_type = i2;
        if (i2 < -1 || i2 > 3) {
            this.armor_type = mainActivity.currentCharacter().getArmorTypeValueFromMaxDex();
        }
        this.armor_type_spinner.setSelection(this.armor_type + 1);
        updateArmorButtons();
        this.armor_change_text.addTextChangedListener(this.allDefenseChangeListener);
        this.shield_change_text.addTextChangedListener(this.allDefenseChangeListener);
        this.dex_mod_change_text.addTextChangedListener(this.allDefenseChangeListener);
        this.max_dex_change_text.addTextChangedListener(this.allDefenseChangeListener);
        this.misc_change_text.addTextChangedListener(this.allDefenseChangeListener);
        this.armor_type_spinner.setOnItemSelectedListener(this.typeSpinnerListener);
        this.unarmored_defense_spinner.setOnItemSelectedListener(this.abilitySpinnerListener);
        this.select_armor_spinner.setOnItemSelectedListener(this.selectSpinnerListener);
        this.armor_button.setOnClickListener(this.armorButtonClickListener);
        builder.setPositiveButton(R.string.alert_dialog_ok, (dialogInterface, i3) -> SetACDialog.this.changeArmor());
        return builder.create();
    }

    public void updateArmorButtons() {
        int maxDex = getMaxDex();
        int i = 0;
        if (maxDex != 0) {
            int i2 = this.dex_mod;
            if (i2 <= maxDex) {
                maxDex = i2;
            }
        }
        if (this.unarmored_defense_spinner.getSelectedItemPosition() > 0) {
            int selectedItemPosition = this.unarmored_defense_spinner.getSelectedItemPosition() - 1;
            if (selectedItemPosition > 5) {
                this.unarmored_defense_spinner.setSelection(0);
            } else {
                i = this.unarmored_ability_mods[selectedItemPosition];
            }
        }
        this.ac_textView.setText(String.format(java.util.Locale.getDefault(), "%d", this.ac_from_armor + this.ac_from_shield + maxDex + this.ac_from_misc + i));
    }

    private int getMaxDex() {
        int i = this.armor_type;
        if (i == -1) {
            return this.max_dex;
        }
        if (i == 0 || i == 1) {
            return 10;
        }
        if (i == 2) {
            return this.medium_armor_max_dex;
        }
        return 0;
    }

    public void setArmorType(int i) {
        if (i < -1 || i > 3) {
            i = 0;
        }
        this.armor_type = i;
        this.max_dex_change_text.setEnabled(i == -1);
        this.max_dex_change_text.setText(String.format(java.util.Locale.getDefault(), "%d", getMaxDex()));
    }

    private void setArmorNames() {
        this.lightNames = new ArrayList<>();
        this.mediumNames = new ArrayList<>();
        this.heavyNames = new ArrayList<>();
        for (int i = 0; i < this.lightArmor.size(); i++) {
            this.lightNames.add(this.lightArmor.get(i).getCapitalizedName());
        }
        for (int i2 = 0; i2 < this.mediumArmor.size(); i2++) {
            this.mediumNames.add(this.mediumArmor.get(i2).getCapitalizedName());
        }
        for (int i3 = 0; i3 < this.heavyArmor.size(); i3++) {
            this.heavyNames.add(this.heavyArmor.get(i3).getCapitalizedName());
        }
    }

    public void setSelectArmorSpinner() {
        CustomAdapter customAdapter;
        int selectedItemPosition = this.armor_type_spinner.getSelectedItemPosition();
        if (selectedItemPosition == 2) {
            customAdapter = new CustomAdapter(getActivity(), R.layout.simpler_spinner_item, this.heavyNames);
        } else if (selectedItemPosition == 1) {
            customAdapter = new CustomAdapter(getActivity(), R.layout.simpler_spinner_item, this.mediumNames);
        } else {
            customAdapter = new CustomAdapter(getActivity(), R.layout.simpler_spinner_item, this.lightNames);
        }
        customAdapter.setDropDownViewResource(R.layout.simpler_spinner_dropdown_item);
        this.select_armor_spinner.setAdapter(customAdapter);
    }

    public void setArmorClassFromSelectedArmor() {
        int i;
        int selectedItemPosition = this.armor_type_spinner.getSelectedItemPosition();
        int selectedItemPosition2 = this.select_armor_spinner.getSelectedItemPosition();
        if (selectedItemPosition == 0 && selectedItemPosition2 < this.lightArmor.size()) {
            i = this.lightArmor.get(selectedItemPosition2).armorClass;
        } else if (selectedItemPosition == 1 && selectedItemPosition2 < this.mediumArmor.size()) {
            i = this.mediumArmor.get(selectedItemPosition2).armorClass;
        } else {
            i = (selectedItemPosition != 2 || selectedItemPosition2 >= this.heavyArmor.size()) ? 10 : this.heavyArmor.get(selectedItemPosition2).armorClass;
        }
        this.armor_change_text.setText(String.format(java.util.Locale.getDefault(), "%d", i));
    }

    public void changeArmor() {
        MainActivity mainActivity = (MainActivity) getActivity();
        mainActivity.currentCharacter().armorBonus = this.ac_from_armor;
        mainActivity.currentCharacter().shieldBonus = this.ac_from_shield;
        mainActivity.currentCharacter().miscArmorBonus = this.ac_from_misc;
        mainActivity.currentCharacter().maxDex = getMaxDex();
        int selectedItemPosition = this.unarmored_defense_spinner.getSelectedItemPosition();
        this.unarmored_type = selectedItemPosition;
        if (selectedItemPosition >= 2) {
            this.unarmored_type = selectedItemPosition + 1;
        }
        mainActivity.currentCharacter().unarmoredDefense = this.unarmored_type;
        mainActivity.currentCharacter().customData.armorType = this.armor_type;
        mainActivity.currentCharacter().saveToDB |= 4;
        mainActivity.updateDefenseFragment(true);
    }

    private static class CustomAdapter extends ArrayAdapter<CharSequence> {
        public CustomAdapter(Context context, int i, List<CharSequence> list) {
            super(context, i, list);
        }

        @Override
        @NonNull
        public View getView(int i, View view, @NonNull ViewGroup viewGroup) {
            View view2 = super.getView(i, view, viewGroup);
            ((TextView) view2).setTypeface(Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL));
            return view2;
        }
    }
}
