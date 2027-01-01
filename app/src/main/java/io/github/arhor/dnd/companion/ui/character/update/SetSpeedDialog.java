package io.github.arhor.dnd.companion.ui.character.update;

import android.app.AlertDialog;
import android.app.Dialog;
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

import java.util.Locale;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.ui.MainActivity;

public class SetSpeedDialog extends DialogFragment {
    int base_speed;
    EditText base_speed_change_text;
    RadioButton burrowRadio;
    RadioButton climbRadio;
    RadioButton flyRadio;
    TextView misc_label_textView;
    String movement_mode;
    int movement_radio;
    Button speedButton;
    RadioGroup speedFirstRadioGroup;
    RadioGroup speedSecondRadioGroup;
    TextView speedText;
    TextView speed_label_textView;
    EditText speed_misc_change_text;
    int speed_misc_mod;
    RadioButton swimRadio;
    RadioButton walkRadio;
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
                SetSpeedDialog.this.base_speed = Integer.parseInt(charSequence.toString());
            } catch (NumberFormatException unused) {
                SetSpeedDialog.this.base_speed = 0;
            }
            SetSpeedDialog.this.updateSpeedButton();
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
                SetSpeedDialog.this.speed_misc_mod = Integer.parseInt(charSequence.toString());
            } catch (NumberFormatException unused) {
                SetSpeedDialog.this.speed_misc_mod = 0;
            }
            SetSpeedDialog.this.updateSpeedButton();
        }
    };
    private final RadioGroup.OnCheckedChangeListener speedFirstRadioChangeListener = (radioGroup, i) -> {
            if (i != -1) {
                SetSpeedDialog.this.speedSecondRadioGroup.check(-1);
                SetSpeedDialog.this.movement_radio = i;
                SetSpeedDialog.this.speedFirstRadioGroup.check(i);
                if (SetSpeedDialog.this.movement_radio == SetSpeedDialog.this.swimRadio.getId()) {
                    SetSpeedDialog.this.movement_mode = "Swim";
                } else if (SetSpeedDialog.this.movement_radio == SetSpeedDialog.this.flyRadio.getId()) {
                    SetSpeedDialog.this.movement_mode = "Fly";
                } else {
                    SetSpeedDialog.this.movement_mode = "Speed";
                }
                SetSpeedDialog.this.speedText.setText(SetSpeedDialog.this.getMovementModeLabel());
            }
        };
    private final RadioGroup.OnCheckedChangeListener speedSecondRadioChangeListener = (radioGroup, i) -> {
            if (i != -1) {
                SetSpeedDialog.this.speedFirstRadioGroup.check(-1);
                SetSpeedDialog.this.movement_radio = i;
                SetSpeedDialog.this.speedSecondRadioGroup.check(i);
                if (SetSpeedDialog.this.movement_radio == SetSpeedDialog.this.climbRadio.getId()) {
                    SetSpeedDialog.this.movement_mode = "Climb";
                } else {
                    SetSpeedDialog.this.movement_mode = "Burrow";
                }
                SetSpeedDialog.this.speedText.setText(SetSpeedDialog.this.getMovementModeLabel());
            }
        };

    @Override
    @NonNull
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(getActivity(), R.style.CharacterDialog));
        View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.set_speed_dialog, null);
        builder.setView(viewInflate);
        MainActivity mainActivity = (MainActivity) getActivity();
        this.base_speed_change_text = viewInflate.findViewById(R.id.basespeed_editText);
        this.speed_misc_change_text = viewInflate.findViewById(R.id.miscspeed_editText);
        this.speedButton = viewInflate.findViewById(R.id.speed_btn);
        this.speedFirstRadioGroup = viewInflate.findViewById(R.id.speed_first_radio_group);
        this.speedSecondRadioGroup = viewInflate.findViewById(R.id.speed_second_radio_group);
        this.walkRadio = viewInflate.findViewById(R.id.walkspeed_radio);
        this.flyRadio = viewInflate.findViewById(R.id.flyspeed_radio);
        this.swimRadio = viewInflate.findViewById(R.id.swimspeed_radio);
        this.burrowRadio = viewInflate.findViewById(R.id.burrowspeed_radio);
        this.climbRadio = viewInflate.findViewById(R.id.climbspeed_radio);
        this.speedText = viewInflate.findViewById(R.id.speed_text);
        this.speed_label_textView = viewInflate.findViewById(R.id.speed_label_textView);
        this.misc_label_textView = viewInflate.findViewById(R.id.misc_label_textView);
        mainActivity.setTextStyle(this.speed_label_textView, 0);
        mainActivity.setTextStyle(this.misc_label_textView, 0);
        mainActivity.setTextStyle(this.base_speed_change_text, 0);
        mainActivity.setTextStyle(this.speed_misc_change_text, 0);
        mainActivity.setTextStyle(this.speedButton, 0);
        mainActivity.setTextStyle(this.walkRadio, 0);
        mainActivity.setTextStyle(this.flyRadio, 0);
        mainActivity.setTextStyle(this.swimRadio, 0);
        mainActivity.setTextStyle(this.burrowRadio, 0);
        mainActivity.setTextStyle(this.climbRadio, 0);
        mainActivity.setTextStyle(this.speedText, 0);
        this.base_speed = mainActivity.currentCharacter().baseSpeed;
        this.speed_misc_mod = mainActivity.currentCharacter().speedMiscMod;
        this.movement_mode = mainActivity.currentCharacter().movementMode;
        this.base_speed_change_text.setText(String.format(Locale.ROOT, "%d", this.base_speed));
        this.speed_misc_change_text.setText(String.format(Locale.ROOT, "%d", this.speed_misc_mod));
        this.speedText.setText(getMovementModeLabel());
        switch (this.movement_mode) {
            case "Climb":
                this.movement_radio = this.climbRadio.getId();
                break;
            case "Burrow":
                this.movement_radio = this.burrowRadio.getId();
                break;
            case "Swim":
                this.movement_radio = this.swimRadio.getId();
                break;
            case "Fly":
                this.movement_radio = this.flyRadio.getId();
                break;
            default:
                this.movement_radio = this.walkRadio.getId();
                break;
        }
        if (this.movement_mode.equals("Climb") || this.movement_mode.equals("Burrow")) {
            this.speedFirstRadioGroup.check(-1);
            this.speedSecondRadioGroup.check(this.movement_radio);
        } else {
            this.speedSecondRadioGroup.check(-1);
            this.speedFirstRadioGroup.check(this.movement_radio);
        }
        updateSpeedButton();
        this.base_speed_change_text.addTextChangedListener(this.dexModChangeListener);
        this.speed_misc_change_text.addTextChangedListener(this.miscModChangeListener);
        this.speedFirstRadioGroup.setOnCheckedChangeListener(this.speedFirstRadioChangeListener);
        this.speedSecondRadioGroup.setOnCheckedChangeListener(this.speedSecondRadioChangeListener);
        builder.setPositiveButton(R.string.alert_dialog_ok, (dialogInterface, i) -> SetSpeedDialog.this.changeSpeed());
        return builder.create();
    }

    private String getMovementModeLabel() {
        int stringRes = switch (this.movement_mode) {
            case "Climb" -> R.string.movement_climb;
            case "Burrow" -> R.string.movement_burrow;
            case "Swim" -> R.string.movement_swim;
            case "Fly" -> R.string.movement_fly;
            default -> R.string.movement_speed;
        };
        return getString(stringRes);
    }

    public void updateSpeedButton() {
        this.speedButton.setText(String.format(Locale.ROOT, "%d", this.base_speed + this.speed_misc_mod));
    }

    public void changeSpeed() {
        MainActivity mainActivity = (MainActivity) getActivity();
        mainActivity.currentCharacter().baseSpeed = this.base_speed;
        mainActivity.currentCharacter().speedMiscMod = this.speed_misc_mod;
        mainActivity.currentCharacter().movementMode = this.movement_mode;
        mainActivity.currentCharacter().saveToDB |= 32;
        mainActivity.updateDefenseFragment(true);
    }
}
