package io.github.arhor.dnd.companion.ui.character.update;

import android.app.AlertDialog;
import android.app.Dialog;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.ui.MainActivity;

public class ModifyHealthDialog extends DialogFragment {
    int healthChange;
    int healthSelection;
    Button hpButton;
    Button hpMinus;
    Button hpPlus;
    EditText hp_change_text;
    TextView hp_text;
    RadioButton radioDamage;
    RadioGroup radioGroupHealth;
    RadioButton radioHeal;
    RadioButton radioTemp;
    private final TextWatcher healthChangeListener = new TextWatcher() {
        @Override
        public void afterTextChanged(Editable editable) {
        }

        @Override
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            try {
                ModifyHealthDialog.this.healthChange = Integer.parseInt(charSequence.toString());
            } catch (NumberFormatException unused) {
                ModifyHealthDialog.this.healthChange = 0;
            }
        }
    };
    private final View.OnClickListener healthClickListener = view -> {
            int i = view.getId() == ModifyHealthDialog.this.hpPlus.getId() ? 1 : -1;
            ModifyHealthDialog.this.healthChange += i;
            if (ModifyHealthDialog.this.healthChange <= 0) {
                ModifyHealthDialog.this.hpMinus.setEnabled(false);
            } else if (!ModifyHealthDialog.this.hpMinus.isEnabled()) {
                ModifyHealthDialog.this.hpMinus.setEnabled(true);
            }
        ModifyHealthDialog.this.hp_change_text.setText(String.format(java.util.Locale.getDefault(), "%d", ModifyHealthDialog.this.healthChange));
            ModifyHealthDialog.this.hp_change_text.setSelection(ModifyHealthDialog.this.hp_change_text.getText().length());
        };
    private final RadioGroup.OnCheckedChangeListener radioChangeListener = (radioGroup, i) -> {
            ModifyHealthDialog modifyHealthDialog = ModifyHealthDialog.this;
            modifyHealthDialog.healthSelection = modifyHealthDialog.radioGroupHealth.getCheckedRadioButtonId();
        };

    @NonNull
    @Override
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(requireActivity(), R.style.CharacterDialog));
        View viewInflate = requireActivity().getLayoutInflater().inflate(R.layout.modify_health_dialog, null);
        builder.setView(viewInflate);
        MainActivity mainActivity = (MainActivity) requireActivity();
        this.hp_change_text = viewInflate.findViewById(R.id.health_edit_box);
        this.radioGroupHealth = viewInflate.findViewById(R.id.health_radio_group);
        this.radioDamage = viewInflate.findViewById(R.id.damage_radio);
        this.radioHeal = viewInflate.findViewById(R.id.heal_radio);
        this.radioTemp = viewInflate.findViewById(R.id.temphp_radio);
        this.hpButton = viewInflate.findViewById(R.id.hp_btn);
        this.hpPlus = viewInflate.findViewById(R.id.health_plus_button);
        this.hpMinus = viewInflate.findViewById(R.id.health_minus_button);
        TextView textView = viewInflate.findViewById(R.id.hp_text);
        this.hp_text = textView;
        mainActivity.setTextStyle(textView, 0);
        mainActivity.setTextStyle(this.hpButton, 0);
        mainActivity.setTextStyle(this.radioDamage, 0);
        mainActivity.setTextStyle(this.radioHeal, 0);
        mainActivity.setTextStyle(this.radioTemp, 0);
        mainActivity.setTextStyle(this.hp_change_text, 0);
        mainActivity.setTextStyle(this.hpPlus, 1);
        mainActivity.setTextStyle(this.hpMinus, 1);
        this.healthSelection = this.radioDamage.getId();
        this.healthChange = 0;
        updateCurrentHealthButton();
        EditText editText = this.hp_change_text;
        editText.setSelection(editText.getText().length());
        this.hp_change_text.addTextChangedListener(this.healthChangeListener);
        this.radioGroupHealth.setOnCheckedChangeListener(this.radioChangeListener);
        this.hpPlus.setOnClickListener(this.healthClickListener);
        this.hpMinus.setOnClickListener(this.healthClickListener);
        builder.setPositiveButton(R.string.alert_dialog_ok, (dialogInterface, i) -> ModifyHealthDialog.this.changeHealth());
        return builder.create();
    }

    private void updateCurrentHealthButton() {
        MainActivity mainActivity = (MainActivity) requireActivity();
        if (mainActivity.currentCharacter().currentTempHP > 0) {
            this.hpButton.setText(String.format(java.util.Locale.getDefault(), "%d", mainActivity.currentCharacter().currentHealth + mainActivity.currentCharacter().currentTempHP));
            this.hpButton.setTextColor(Color.parseColor("#086BFF"));
        } else {
            this.hpButton.setText(String.format(java.util.Locale.getDefault(), "%d", mainActivity.currentCharacter().currentHealth));
            this.hpButton.setTextColor(Color.parseColor("#000000"));
        }
    }

    public void changeHealth() {
        MainActivity mainActivity = (MainActivity) requireActivity();
        if (this.healthSelection == this.radioTemp.getId()) {
            if (mainActivity.currentCharacter().currentTempHP != this.healthChange) {
                mainActivity.currentCharacter().currentTempHP = this.healthChange;
                mainActivity.currentCharacter().saveToDB |= 2;
            }
        } else if (this.healthChange != 0) {
            mainActivity.currentCharacter().saveToDB |= 2;
            if (this.healthSelection == this.radioDamage.getId()) {
                if (mainActivity.currentCharacter().currentTempHP == 0) {
                    mainActivity.currentCharacter().currentHealth -= this.healthChange;
                } else if (mainActivity.currentCharacter().currentTempHP >= this.healthChange) {
                    mainActivity.currentCharacter().currentTempHP -= this.healthChange;
                } else {
                    mainActivity.currentCharacter().currentHealth -= this.healthChange - mainActivity.currentCharacter().currentTempHP;
                    mainActivity.currentCharacter().currentTempHP = 0;
                }
            } else {
                mainActivity.currentCharacter().currentHealth += this.healthChange;
                if (mainActivity.currentCharacter().currentHealth > mainActivity.currentCharacter().maxHealth) {
                    mainActivity.currentCharacter().currentHealth = mainActivity.currentCharacter().maxHealth;
                }
            }
        }
        mainActivity.updateDefenseFragment(true);
    }
}
