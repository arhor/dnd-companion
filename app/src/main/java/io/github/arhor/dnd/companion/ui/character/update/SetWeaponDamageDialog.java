package io.github.arhor.dnd.companion.ui.character.update;

import android.app.AlertDialog;
import android.app.Dialog;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.ui.MainActivity;

public class SetWeaponDamageDialog extends DialogFragment {
    int abilityMod;
    int abilityModCode;
    TextView abilityTextView;
    boolean addAbilityToDamage;
    int categoryDamageBonus;
    Button categoryButton;
    TextView categoryTextView;
    TextView damageLabelTextView;
    int magicDamageBonus;
    TextView magicTextView;
    int miscDamageBonus;
    TextView miscTextView;
    int totalDamageDice;
    public int weaponNumber;
    CheckBox weaponAbilityCheckBox;
    EditText weaponAbilityModEditText;
    EditText weaponCategoryBonusEditText;
    TextView weaponDamageTextView;
    TextView weaponDamageTotalTextView;
    EditText weaponMagicBonusEditText;
    EditText weaponMiscBonusEditText;
    EditText[] damageDieNumberEditTexts = new EditText[4];
    EditText[] damageDieSizeEditTexts = new EditText[4];
    TextView[] damageDieDTextViews = new TextView[4];
    CheckBox[] damageDieCheckBoxes = new CheckBox[3];
    LinearLayout[] extraDiceLayouts = new LinearLayout[2];
    int[] damageDieNumber = new int[4];
    int[] damageDieSize = new int[4];
    boolean[] dieChecked = new boolean[3];
    private final TextWatcher weaponDamageChangeListener = new TextWatcher() {
        @Override
        public void afterTextChanged(Editable editable) {
        }

        @Override
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            int value = parseDamageValue(charSequence);
            if (charSequence.hashCode() == SetWeaponDamageDialog.this.weaponAbilityModEditText.getText().hashCode()) {
                SetWeaponDamageDialog.this.abilityMod = value;
            } else if (charSequence.hashCode() == SetWeaponDamageDialog.this.weaponMagicBonusEditText.getText().hashCode()) {
                SetWeaponDamageDialog.this.magicDamageBonus = value;
            } else if (charSequence.hashCode() == SetWeaponDamageDialog.this.weaponMiscBonusEditText.getText().hashCode()) {
                SetWeaponDamageDialog.this.miscDamageBonus = value;
            } else {
                for (int dieIndex = 0; dieIndex < 4; dieIndex++) {
                    if (charSequence.hashCode() == SetWeaponDamageDialog.this.damageDieNumberEditTexts[dieIndex].getText().hashCode()) {
                        SetWeaponDamageDialog.this.damageDieNumber[dieIndex] = value;
                    } else if (charSequence.hashCode() == SetWeaponDamageDialog.this.damageDieSizeEditTexts[dieIndex].getText().hashCode()) {
                        SetWeaponDamageDialog.this.damageDieSize[dieIndex] = value;
                    }
                }
            }
            SetWeaponDamageDialog.this.updateDamageTextViews();
        }
    };
    private final CompoundButton.OnCheckedChangeListener weaponProficiencyChangeListener = (compoundButton, z) -> {
        addAbilityToDamage = z;
        enableAbilityBox(z);
        updateDamageTextViews();
    };
    private final CompoundButton.OnCheckedChangeListener extraDamageDieChangeListener = (compoundButton, z) -> {
        if (compoundButton.getId() == damageDieCheckBoxes[0].getId()) {
            dieChecked[0] = z;
        } else if (compoundButton.getId() == damageDieCheckBoxes[1].getId()) {
            dieChecked[1] = z;
        } else if (compoundButton.getId() == damageDieCheckBoxes[2].getId()) {
            dieChecked[2] = z;
        }
        updateExtraDiceLayouts();
    };

    private static int parseDamageValue(CharSequence value) {
        try {
            return Integer.parseInt(value.toString());
        } catch (NumberFormatException ignored) {
            return 0;
        }
    }

    @Override
    @NonNull
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        MainActivity activity = (MainActivity) requireActivity();
        AlertDialog.Builder dialogBuilder = new AlertDialog.Builder(new ContextThemeWrapper(activity, R.style.CharacterDialog));
        View dialogView = activity.getLayoutInflater().inflate(R.layout.set_weapon_damage_dialog, null);
        dialogBuilder.setView(dialogView);
        weaponDamageTotalTextView = dialogView.findViewById(R.id.offense_damage_total_textView);
        weaponAbilityModEditText = dialogView.findViewById(R.id.offense_ability_mod_editText);
        weaponMagicBonusEditText = dialogView.findViewById(R.id.offense_damage_magic_bonus_editText);
        weaponMiscBonusEditText = dialogView.findViewById(R.id.offense_damage_misc_bonus_editText);
        weaponCategoryBonusEditText = dialogView.findViewById(R.id.offense_damage_category_bonus_editText);
        categoryButton = dialogView.findViewById(R.id.edit_category_button);
        weaponAbilityCheckBox = dialogView.findViewById(R.id.ability_mod_to_damage_checkBox);
        abilityTextView = dialogView.findViewById(R.id.damage_ability_name_textView);
        extraDiceLayouts[0] = dialogView.findViewById(R.id.extra_die2_layout);
        extraDiceLayouts[1] = dialogView.findViewById(R.id.extra_die3_layout);
        for (int dieIndex = 0; dieIndex < 4; dieIndex++) {
            damageDieNumberEditTexts[dieIndex] = dialogView.findViewById(new int[]{R.id.weapon_die1_amount_editText, R.id.weapon_die2_amount_editText, R.id.weapon_die3_amount_editText, R.id.weapon_die4_amount_editText}[dieIndex]);
            damageDieNumberEditTexts[dieIndex].addTextChangedListener(weaponDamageChangeListener);
            activity.setTextStyle(damageDieNumberEditTexts[dieIndex], 0);
            damageDieSizeEditTexts[dieIndex] = dialogView.findViewById(new int[]{R.id.weapon_die1_size_editText, R.id.weapon_die2_size_editText, R.id.weapon_die3_size_editText, R.id.weapon_die4_size_editText}[dieIndex]);
            damageDieSizeEditTexts[dieIndex].addTextChangedListener(weaponDamageChangeListener);
            activity.setTextStyle(damageDieSizeEditTexts[dieIndex], 0);
            damageDieDTextViews[dieIndex] = dialogView.findViewById(new int[]{R.id.weapon_die1_d_textView, R.id.weapon_die2_d_textView, R.id.weapon_die3_d_textView, R.id.weapon_die4_d_textView}[dieIndex]);
            activity.setTextStyle(damageDieDTextViews[dieIndex], 0);
            if (dieIndex < 3) {
                damageDieCheckBoxes[dieIndex] = dialogView.findViewById(new int[]{R.id.weapon_die2_checkBox, R.id.weapon_die3_checkBox, R.id.weapon_die4_checkBox}[dieIndex]);
                damageDieCheckBoxes[dieIndex].setOnCheckedChangeListener(extraDamageDieChangeListener);
                activity.setTextStyle(damageDieCheckBoxes[dieIndex], 0);
            }
        }
        damageLabelTextView = dialogView.findViewById(R.id.damage_label_textView);
        magicTextView = dialogView.findViewById(R.id.magic_textView);
        miscTextView = dialogView.findViewById(R.id.misc_textView);
        categoryTextView = dialogView.findViewById(R.id.category_textView);
        weaponDamageTextView = dialogView.findViewById(R.id.weapon_damage_textView);
        activity.setTextStyle(damageLabelTextView, 1);
        activity.setTextStyle(magicTextView, 0);
        activity.setTextStyle(miscTextView, 0);
        activity.setTextStyle(categoryTextView, 0);
        activity.setTextStyle(weaponDamageTextView, 0);
        activity.setTextStyle(weaponDamageTotalTextView, 0);
        activity.setTextStyle(weaponAbilityModEditText, 0);
        activity.setTextStyle(weaponMagicBonusEditText, 0);
        activity.setTextStyle(weaponMiscBonusEditText, 0);
        activity.setTextStyle(weaponCategoryBonusEditText, 0);
        activity.setTextStyle(categoryButton, 0);
        activity.setTextStyle(weaponAbilityCheckBox, 0);
        activity.setTextStyle(abilityTextView, 0);
        final int rangeType = activity.currentCharacter().weaponList.getWeapon(weaponNumber).getRangeType();
        final int handedType = activity.currentCharacter().weaponList.getWeapon(weaponNumber).getHandedType();
        magicDamageBonus = activity.currentCharacter().weaponList.getWeapon(weaponNumber).damageMagicBonus;
        miscDamageBonus = activity.currentCharacter().weaponList.getWeapon(weaponNumber).damageMiscBonus;
        categoryDamageBonus = activity.currentCharacter().customData.getTotalGlobalDamageBonusForWeaponTypes(handedType, rangeType);
        abilityModCode = activity.currentCharacter().weaponList.getWeapon(weaponNumber).abilityCode;
        abilityMod = getAbilityMod();
        addAbilityToDamage = activity.currentCharacter().weaponList.getWeapon(weaponNumber).damageAddAbility;
        int savedDamageDieCount = activity.currentCharacter().weaponList.getWeapon(weaponNumber).totalDamageDice;
        totalDamageDice = savedDamageDieCount;
        if (savedDamageDieCount == 4) {
            dieChecked[0] = true;
            dieChecked[1] = true;
            dieChecked[2] = true;
        } else if (savedDamageDieCount == 3) {
            dieChecked[0] = true;
            dieChecked[1] = true;
            dieChecked[2] = false;
        } else if (savedDamageDieCount == 2) {
            dieChecked[0] = true;
            dieChecked[1] = false;
            dieChecked[2] = false;
        } else {
            dieChecked[0] = false;
            dieChecked[1] = false;
            dieChecked[2] = false;
        }
        for (int dieIndex = 0; dieIndex < 4; dieIndex++) {
            if (dieIndex < totalDamageDice) {
                damageDieNumber[dieIndex] = activity.currentCharacter().weaponList.getWeapon(weaponNumber).getDieNumber(dieIndex);
                damageDieSize[dieIndex] = activity.currentCharacter().weaponList.getWeapon(weaponNumber).getDieSize(dieIndex);
            } else {
                damageDieNumber[dieIndex] = 1;
                damageDieSize[dieIndex] = 6;
            }
        }
        weaponAbilityModEditText.setText(String.valueOf(abilityMod));
        weaponMagicBonusEditText.setText(String.valueOf(magicDamageBonus));
        weaponMiscBonusEditText.setText(String.valueOf(miscDamageBonus));
        if (abilityModCode >= 0) {
            weaponAbilityCheckBox.setChecked(addAbilityToDamage);
        } else {
            weaponAbilityCheckBox.setEnabled(false);
        }
        for (int dieIndex = 0; dieIndex < 4; dieIndex++) {
            damageDieNumberEditTexts[dieIndex].setText(String.valueOf(damageDieNumber[dieIndex]));
            damageDieSizeEditTexts[dieIndex].setText(String.valueOf(damageDieSize[dieIndex]));
        }
        enableAbilityBox(addAbilityToDamage);
        updateExtraDiceLayouts();
        weaponAbilityModEditText.addTextChangedListener(weaponDamageChangeListener);
        weaponMagicBonusEditText.addTextChangedListener(weaponDamageChangeListener);
        weaponMiscBonusEditText.addTextChangedListener(weaponDamageChangeListener);
        weaponAbilityCheckBox.setOnCheckedChangeListener(weaponProficiencyChangeListener);
        categoryButton.setOnClickListener(view -> {
            SetWeaponCategoryBonusesDialog setWeaponCategoryBonusesDialog = new SetWeaponCategoryBonusesDialog();
            setWeaponCategoryBonusesDialog.attackDamageCode = 1;
            setWeaponCategoryBonusesDialog.rangeCode = rangeType;
            setWeaponCategoryBonusesDialog.handedCode = handedType;
            setWeaponCategoryBonusesDialog.dismissListener = dialogInterface -> {
                MainActivity mainActivity2 = (MainActivity) requireActivity();
                categoryDamageBonus = mainActivity2.currentCharacter().customData.getTotalGlobalDamageBonusForWeaponTypes(handedType, rangeType);
                updateDamageTextViews();
            };
            setWeaponCategoryBonusesDialog.show(getParentFragmentManager(), "category_dialog");
        });
        dialogBuilder.setPositiveButton(R.string.alert_dialog_ok, (dialog, buttonIndex) -> setName());
        return dialogBuilder.create();
    }

    public void enableAbilityBox(boolean z) {
        weaponAbilityModEditText.setEnabled(z);
        abilityTextView.setEnabled(z);
    }

    private void enableExtraDieBox(boolean z, int i) {
        int i2 = i + 1;
        damageDieNumberEditTexts[i2].setEnabled(z);
        damageDieDTextViews[i2].setEnabled(z);
        damageDieSizeEditTexts[i2].setEnabled(z);
    }

    private int getAbilityMod() {
        int mod = ((MainActivity) requireActivity()).currentCharacter().abilityScores.getMod(abilityModCode);
        int i = abilityModCode;
        String str = "Str";
        if (i != 0) {
            if (i == 1) {
                str = "Dex";
            } else if (i == 2) {
                str = "Con";
            } else if (i == 3) {
                str = "Int";
            } else if (i == 4) {
                str = "Wis";
            } else if (i == 5) {
                str = "Cha";
            }
        }
        abilityTextView.setText(getString(R.string.ability_modifier, str));
        return mod;
    }

    public void updateDamageTextViews() {
        int i = magicDamageBonus + miscDamageBonus;
        int i2 = categoryDamageBonus;
        int i3 = i + i2;
        weaponCategoryBonusEditText.setText(String.valueOf(i2));
        if (addAbilityToDamage) {
            i3 += abilityMod;
        }
        StringBuilder damageText = new StringBuilder();
        for (int dieIndex = 0; dieIndex < totalDamageDice; dieIndex++) {
            damageText.append(damageDieNumber[dieIndex]).append('d').append(damageDieSize[dieIndex]).append('+');
        }
        if (i3 < 0 && !damageText.isEmpty()) {
            damageText.setLength(damageText.length() - 1);
        }
        damageText.append(i3);
        weaponDamageTotalTextView.setText(damageText.toString());
    }

    public void updateExtraDiceLayouts() {
        boolean[] zArr = dieChecked;
        if (!zArr[0]) {
            zArr[1] = false;
            zArr[2] = false;
            totalDamageDice = 1;
            extraDiceLayouts[0].setVisibility(View.GONE);
            extraDiceLayouts[1].setVisibility(View.GONE);
        } else if (!zArr[1]) {
            zArr[2] = false;
            totalDamageDice = 2;
            extraDiceLayouts[0].setVisibility(View.VISIBLE);
            extraDiceLayouts[1].setVisibility(View.GONE);
        } else if (!zArr[2]) {
            totalDamageDice = 3;
            extraDiceLayouts[0].setVisibility(View.VISIBLE);
            extraDiceLayouts[1].setVisibility(View.VISIBLE);
        } else {
            totalDamageDice = 4;
            extraDiceLayouts[0].setVisibility(View.VISIBLE);
            extraDiceLayouts[1].setVisibility(View.VISIBLE);
        }
        for (int i = 0; i < 3; i++) {
            enableExtraDieBox(dieChecked[i], i);
            boolean zIsChecked = damageDieCheckBoxes[i].isChecked();
            boolean z = dieChecked[i];
            if (zIsChecked != z) {
                damageDieCheckBoxes[i].setChecked(z);
            }
        }
        updateDamageTextViews();
    }

    public void setName() {
        MainActivity mainActivity = (MainActivity) requireActivity();
        mainActivity.currentCharacter().weaponList.setWeaponDamageBonus(weaponNumber, 0, magicDamageBonus);
        mainActivity.currentCharacter().weaponList.setWeaponDamageBonus(weaponNumber, 1, miscDamageBonus);
        mainActivity.currentCharacter().weaponList.setWeaponAbilityToDamage(weaponNumber, addAbilityToDamage);
        mainActivity.currentCharacter().weaponList.resetWeaponDice(weaponNumber);
        for (int i = 0; i < totalDamageDice; i++) {
            mainActivity.currentCharacter().weaponList.getWeapon(weaponNumber).addDie(damageDieNumber[i], damageDieSize[i]);
        }
        mainActivity.updateOffenseFragment(true);
    }
}
