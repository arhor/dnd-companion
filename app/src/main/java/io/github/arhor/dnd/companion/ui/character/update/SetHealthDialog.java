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
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;

import java.util.Locale;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.ui.MainActivity;

public class SetHealthDialog extends DialogFragment {
    int healthChange;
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
                SetHealthDialog.this.healthChange = Integer.parseInt(charSequence.toString());
            } catch (NumberFormatException unused) {
                SetHealthDialog.this.healthChange = 0;
            }
        }
    };
    Button hpButton;
    EditText hp_change_text;
    TextView hp_label_textView;
    TextView hp_textView;
    CheckBox show_death_saves_checkBox;

    @Override
    @NonNull
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(getActivity(), R.style.CharacterDialog));
        View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.set_health_dialog, null);
        builder.setView(viewInflate);
        MainActivity mainActivity = (MainActivity) getActivity();
        this.hp_change_text = viewInflate.findViewById(R.id.set_health_edit_box);
        this.hpButton = viewInflate.findViewById(R.id.hp_btn);
        this.show_death_saves_checkBox = viewInflate.findViewById(R.id.show_death_saves_checkBox);
        this.hp_textView = viewInflate.findViewById(R.id.hp_text);
        this.hp_label_textView = viewInflate.findViewById(R.id.health_label_textView);
        mainActivity.setTextStyle(this.hp_textView, 0);
        mainActivity.setTextStyle(this.hp_label_textView, 0);
        mainActivity.setTextStyle(this.hpButton, 0);
        mainActivity.setTextStyle(this.hp_change_text, 0);
        mainActivity.setTextStyle(this.show_death_saves_checkBox, 0);
        this.healthChange = mainActivity.currentCharacter().maxHealth;
        updateCurrentHealthButton();
        this.show_death_saves_checkBox.setChecked(mainActivity.currentCharacter().showDeathSaves);
        this.hp_change_text.setText(String.format(Locale.ROOT, "%d", this.healthChange));
        this.hp_change_text.addTextChangedListener(this.healthChangeListener);
        builder.setPositiveButton(R.string.alert_dialog_ok, (dialogInterface, i) -> SetHealthDialog.this.setHealth());
        return builder.create();
    }

    private void updateCurrentHealthButton() {
        MainActivity mainActivity = (MainActivity) getActivity();
        if (mainActivity.currentCharacter().currentTempHP > 0) {
            this.hpButton.setText(String.format(Locale.ROOT, "%d", mainActivity.currentCharacter().currentHealth + mainActivity.currentCharacter().currentTempHP));
            this.hpButton.setTextColor(Color.parseColor("#086BFF"));
        } else {
            this.hpButton.setText(String.format(Locale.ROOT, "%d", mainActivity.currentCharacter().currentHealth));
            this.hpButton.setTextColor(Color.parseColor("#000000"));
        }
    }

    public void setHealth() {
        MainActivity mainActivity = (MainActivity) getActivity();
        if (mainActivity.currentCharacter().maxHealth != this.healthChange) {
            mainActivity.currentCharacter().maxHealth = this.healthChange;
            mainActivity.currentCharacter().currentHealth = mainActivity.currentCharacter().maxHealth;
            mainActivity.currentCharacter().saveToDB |= 2;
        }
        if (mainActivity.currentCharacter().showDeathSaves != this.show_death_saves_checkBox.isChecked()) {
            mainActivity.currentCharacter().showDeathSaves = this.show_death_saves_checkBox.isChecked();
            mainActivity.currentCharacter().saveToDB |= 16;
        }
        mainActivity.updateDefenseFragment(true);
    }
}
