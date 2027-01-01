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
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;

import java.util.Locale;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.domain.CharacterHitDice;
import io.github.arhor.dnd.companion.ui.MainActivity;

public class SetHitDiceDialog extends DialogFragment {
    boolean additionalHitDieSizes;
    CheckBox additional_hit_dice_checkBox;
    TextView hit_dice_title_textView;
    int totalHitDiceTypes;
    EditText[] hit_die_number_editText = new EditText[4];
    EditText[] hit_die_size_editText = new EditText[4];
    TextView[] hit_die_d_textView = new TextView[4];
    CheckBox[] hit_die_checkBox = new CheckBox[3];
    LinearLayout[] extra_dice_layout = new LinearLayout[3];
    int[] hitDieNumber = new int[4];
    int[] hitDieSize = new int[4];
    boolean[] dieChecked = new boolean[3];
    private final TextWatcher hitDiceChangeListener = new TextWatcher() {
        @Override
        public void afterTextChanged(Editable editable) {
        }

        @Override
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            int i4;
            int i5 = 0;
            try {
                i4 = Integer.parseInt(charSequence.toString());
            } catch (NumberFormatException unused) {
                i4 = 0;
            }
            while (i5 < 4) {
                if (charSequence.hashCode() == SetHitDiceDialog.this.hit_die_number_editText[i5].getText().hashCode()) {
                    SetHitDiceDialog.this.hitDieNumber[i5] = i4;
                } else {
                    if (charSequence.hashCode() == SetHitDiceDialog.this.hit_die_size_editText[i5].getText().hashCode()) {
                        SetHitDiceDialog.this.hitDieSize[i5] = i4;
                    }
                }
                i5 = 4;
                i5++;
            }
        }
    };
    private final CompoundButton.OnCheckedChangeListener additionalHitDiceChangeListener = (compoundButton, z) -> {
            SetHitDiceDialog.this.additionalHitDieSizes = z;
            SetHitDiceDialog.this.updateExtraDiceLayouts();
        };
    private final CompoundButton.OnCheckedChangeListener extraHitDieChangeListener = (compoundButton, z) -> {
            if (compoundButton.getId() == SetHitDiceDialog.this.hit_die_checkBox[0].getId()) {
                SetHitDiceDialog.this.dieChecked[0] = z;
            } else if (compoundButton.getId() == SetHitDiceDialog.this.hit_die_checkBox[1].getId()) {
                SetHitDiceDialog.this.dieChecked[1] = z;
            } else if (compoundButton.getId() == SetHitDiceDialog.this.hit_die_checkBox[2].getId()) {
                SetHitDiceDialog.this.dieChecked[2] = z;
            }
            SetHitDiceDialog.this.updateExtraDiceLayouts();
        };

    @Override
    @NonNull
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(getActivity(), R.style.CharacterDialog));
        View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.set_hit_dice_dialog, null);
        builder.setView(viewInflate);
        MainActivity mainActivity = (MainActivity) getActivity();
        this.additional_hit_dice_checkBox = viewInflate.findViewById(R.id.additional_hit_dice_checkBox);
        this.extra_dice_layout[0] = viewInflate.findViewById(R.id.extra_die1_layout);
        this.extra_dice_layout[1] = viewInflate.findViewById(R.id.extra_die2_layout);
        this.extra_dice_layout[2] = viewInflate.findViewById(R.id.extra_die3_layout);
        int i = 0;
        while (i < 4) {
            int i2 = i + 1;
            this.hit_die_number_editText[i] = viewInflate.findViewById(getResources().getIdentifier("hit_die" + i2 + "_amount_editText", "id", getActivity().getPackageName()));
            this.hit_die_number_editText[i].addTextChangedListener(this.hitDiceChangeListener);
            mainActivity.setTextStyle(this.hit_die_number_editText[i], 0);
            this.hit_die_size_editText[i] = viewInflate.findViewById(getResources().getIdentifier("hit_die" + i2 + "_size_editText", "id", getActivity().getPackageName()));
            this.hit_die_size_editText[i].addTextChangedListener(this.hitDiceChangeListener);
            mainActivity.setTextStyle(this.hit_die_size_editText[i], 0);
            this.hit_die_d_textView[i] = viewInflate.findViewById(getResources().getIdentifier("hit_die" + i2 + "_d_textView", "id", getActivity().getPackageName()));
            mainActivity.setTextStyle(this.hit_die_d_textView[i], 0);
            if (i < 3) {
                this.hit_die_checkBox[i] = viewInflate.findViewById(getResources().getIdentifier("hit_die" + (i + 2) + "_checkBox", "id", getActivity().getPackageName()));
                this.hit_die_checkBox[i].setOnCheckedChangeListener(this.extraHitDieChangeListener);
                mainActivity.setTextStyle(this.hit_die_checkBox[i], 0);
            }
            i = i2;
        }
        TextView textView = viewInflate.findViewById(R.id.hit_dice_title_textView);
        this.hit_dice_title_textView = textView;
        mainActivity.setTextStyle(textView, 1);
        mainActivity.setTextStyle(this.additional_hit_dice_checkBox, 0);
        int iCount = mainActivity.currentCharacter().hitDiceList.count();
        this.totalHitDiceTypes = iCount;
        this.additionalHitDieSizes = iCount > 1;
        boolean[] zArr = this.dieChecked;
        zArr[0] = iCount > 1;
        zArr[1] = iCount > 2;
        zArr[2] = iCount > 3;
        this.hitDieNumber = mainActivity.currentCharacter().hitDiceList.getAllNumbers();
        this.hitDieSize = mainActivity.currentCharacter().hitDiceList.getAllSizes();
        for (int i3 = this.totalHitDiceTypes; i3 < 4; i3++) {
            this.hitDieNumber[i3] = 1;
            this.hitDieSize[i3] = 6;
        }
        this.additional_hit_dice_checkBox.setChecked(this.totalHitDiceTypes > 1);
        for (int i4 = 0; i4 < 4; i4++) {
            this.hit_die_number_editText[i4].setText(String.format(Locale.ROOT, "%d", this.hitDieNumber[i4]));
            this.hit_die_size_editText[i4].setText(String.format(Locale.ROOT, "%d", this.hitDieSize[i4]));
        }
        updateExtraDiceLayouts();
        this.additional_hit_dice_checkBox.setOnCheckedChangeListener(this.additionalHitDiceChangeListener);
        builder.setPositiveButton(R.string.alert_dialog_ok, (dialogInterface, i5) -> SetHitDiceDialog.this.setName());
        return builder.create();
    }

    private void enableExtraDieBox(boolean z, int i) {
        int i2 = i + 1;
        this.hit_die_number_editText[i2].setEnabled(z);
        this.hit_die_d_textView[i2].setEnabled(z);
        this.hit_die_size_editText[i2].setEnabled(z);
    }

    public void updateExtraDiceLayouts() {
        if (this.additionalHitDieSizes) {
            this.extra_dice_layout[0].setVisibility(View.VISIBLE);
            boolean[] zArr = this.dieChecked;
            if (!zArr[0]) {
                zArr[1] = false;
                zArr[2] = false;
                this.totalHitDiceTypes = 1;
                this.extra_dice_layout[1].setVisibility(View.GONE);
                this.extra_dice_layout[2].setVisibility(View.GONE);
            } else if (!zArr[1]) {
                zArr[2] = false;
                this.totalHitDiceTypes = 2;
                this.extra_dice_layout[1].setVisibility(View.VISIBLE);
                this.extra_dice_layout[2].setVisibility(View.GONE);
            } else if (!zArr[2]) {
                this.totalHitDiceTypes = 3;
                this.extra_dice_layout[1].setVisibility(View.VISIBLE);
                this.extra_dice_layout[2].setVisibility(View.VISIBLE);
            } else {
                this.totalHitDiceTypes = 4;
                this.extra_dice_layout[1].setVisibility(View.VISIBLE);
                this.extra_dice_layout[2].setVisibility(View.VISIBLE);
            }
        } else {
            this.extra_dice_layout[0].setVisibility(View.GONE);
            this.extra_dice_layout[1].setVisibility(View.GONE);
            this.extra_dice_layout[2].setVisibility(View.GONE);
            boolean[] zArr2 = this.dieChecked;
            zArr2[0] = false;
            zArr2[1] = false;
            zArr2[2] = false;
            this.totalHitDiceTypes = 1;
        }
        for (int i = 0; i < 3; i++) {
            enableExtraDieBox(this.dieChecked[i], i);
            boolean zIsChecked = this.hit_die_checkBox[i].isChecked();
            boolean z = this.dieChecked[i];
            if (zIsChecked != z) {
                this.hit_die_checkBox[i].setChecked(z);
            }
        }
    }

    public void setName() {
        MainActivity mainActivity = (MainActivity) getActivity();
        int iCount = mainActivity.currentCharacter().hitDiceList.count();
        for (int i = 0; i < 4; i++) {
            if (i < this.totalHitDiceTypes) {
                if (i >= mainActivity.currentCharacter().hitDiceList.count()) {
                    mainActivity.currentCharacter().hitDiceList.addDie(this.hitDieNumber[i], this.hitDieSize[i]);
                } else if (mainActivity.currentCharacter().hitDiceList.getNumber(i) != this.hitDieNumber[i] || mainActivity.currentCharacter().hitDiceList.getSize(i) != this.hitDieSize[i]) {
                    CharacterHitDice characterhitdice = mainActivity.currentCharacter().hitDiceList;
                    int i2 = this.hitDieNumber[i];
                    characterhitdice.setDie(i, i2, this.hitDieSize[i], i2);
                }
            } else if (i < iCount) {
                mainActivity.currentCharacter().hitDiceList.removeDie(mainActivity.currentCharacter().hitDiceList.count() - 1);
            }
        }
        mainActivity.updateDefenseFragment(true);
    }
}
