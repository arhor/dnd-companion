package io.github.arhor.dnd.companion.ui.custom;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.fragment.app.DialogFragment;

import java.util.Random;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.domain.CustomManager;
import io.github.arhor.dnd.companion.ui.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public class CustomGainHitPointsDialog extends DialogFragment {
    private final TextWatcher hitPointsChangeListener = new TextWatcher() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomGainHitPointsDialog.7
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            CustomGainHitPointsDialog.this.calculateHitPoints();
        }
    };
    public Button average_button;
    public EditText con_mod_editText;
    public TextView con_mod_textView;
    public LinearLayout current_hp_layout;
    public TextView current_hp_textView;
    public TextView current_title_textView;
    public CustomManager customManager;
    public EditText hit_die_editText;
    public TextView hit_die_size_textView;
    public TextView hp_title_textView;
    public Button max_button;
    public EditText misc_bonus_editText;
    public TextView misc_bonus_textView;
    public TextView new_hp_textView;
    public TextView next_level_title_textView;
    public Button roll_button;
    public int oldHitPoints = 0;
    public int level = 1;
    public int miscStartingValue = 0;
    public Random roller = new Random();
    public boolean levelUp = false;
    public int hitDieSize = 0;
    public int lastConMod = 0;
    public int lastMiscBonus = 0;
    public int preselectedHitDie = -11;
    public int preselectedMiscBonus = -11;

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(getActivity(), R.style.CharacterDialog));
        View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.level_up_hp_dialog, null);
        builder.setView(viewInflate);
        MainActivity mainActivity = (MainActivity) getActivity();
        this.hp_title_textView = viewInflate.findViewById(R.id.hit_points_title_textView);
        this.current_hp_layout = viewInflate.findViewById(R.id.current_hp_layout);
        this.next_level_title_textView = viewInflate.findViewById(R.id.next_level_title_textView);
        this.current_hp_textView = viewInflate.findViewById(R.id.current_hp_textView);
        this.new_hp_textView = viewInflate.findViewById(R.id.next_level_hp_textView);
        this.hit_die_size_textView = viewInflate.findViewById(R.id.hit_die_textView);
        this.current_title_textView = viewInflate.findViewById(R.id.current_title_textView);
        this.con_mod_textView = viewInflate.findViewById(R.id.con_mod_textView);
        this.misc_bonus_textView = viewInflate.findViewById(R.id.misc_bonus_textView);
        this.max_button = viewInflate.findViewById(R.id.max_hd_button);
        this.average_button = viewInflate.findViewById(R.id.average_hd_button);
        this.roll_button = viewInflate.findViewById(R.id.roll_hd_button);
        this.hit_die_editText = viewInflate.findViewById(R.id.hit_die_editText);
        this.con_mod_editText = viewInflate.findViewById(R.id.con_mod_editText);
        this.misc_bonus_editText = viewInflate.findViewById(R.id.misc_bonus_editText);
        mainActivity.setTextStyle(this.hp_title_textView, 1);
        mainActivity.setTextStyle(this.current_title_textView, 1);
        mainActivity.setTextStyle(this.next_level_title_textView, 1);
        mainActivity.setTextStyle(this.current_hp_textView, 0);
        mainActivity.setTextStyle(this.new_hp_textView, 0);
        mainActivity.setTextStyle(this.hit_die_size_textView, 0);
        mainActivity.setTextStyle(this.con_mod_textView, 0);
        mainActivity.setTextStyle(this.misc_bonus_textView, 0);
        mainActivity.setTextStyle(this.max_button, 0);
        mainActivity.setTextStyle(this.average_button, 0);
        mainActivity.setTextStyle(this.roll_button, 0);
        mainActivity.setTextStyle(this.hit_die_editText, 0);
        mainActivity.setTextStyle(this.con_mod_editText, 0);
        mainActivity.setTextStyle(this.misc_bonus_editText, 0);
        this.current_hp_layout.setVisibility(this.levelUp ? 0 : 8);
        this.next_level_title_textView.setText(this.levelUp ? "Next Level" : "First Level");
        this.hit_die_size_textView.setText("d" + this.hitDieSize + " Hit Die");
        CustomManager customManager = this.customManager;
        if (customManager != null) {
            this.oldHitPoints = customManager.getCharacter().maxHealth;
            this.level = this.customManager.getCharacter().customData.getTotalLevel();
            this.miscStartingValue = this.customManager.getCharacter().customData.hitPointsLevelUpBonus;
            this.con_mod_editText.setText(Integer.toString(this.customManager.getCharacter().abilityScores.getMod(2)));
        }
        this.current_hp_textView.setText(Integer.toString(this.oldHitPoints));
        int i = this.preselectedHitDie;
        if (i >= -10) {
            this.hit_die_editText.setText(Integer.toString(i));
        } else if (this.levelUp) {
            setHitDieToAverage();
        } else {
            setHitDieToMax();
        }
        int i2 = this.preselectedMiscBonus;
        if (i2 >= -10) {
            this.misc_bonus_editText.setText(Integer.toString(i2));
        } else {
            this.misc_bonus_editText.setText(Integer.toString(this.miscStartingValue));
        }
        calculateHitPoints();
        this.max_button.setOnClickListener(new View.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomGainHitPointsDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CustomGainHitPointsDialog.this.setHitDieToMax();
            }
        });
        this.average_button.setOnClickListener(new View.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomGainHitPointsDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CustomGainHitPointsDialog.this.setHitDieToAverage();
            }
        });
        this.roll_button.setOnClickListener(new View.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomGainHitPointsDialog.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CustomGainHitPointsDialog.this.setHitDieToRandom();
            }
        });
        this.hit_die_editText.addTextChangedListener(this.hitPointsChangeListener);
        this.con_mod_editText.addTextChangedListener(this.hitPointsChangeListener);
        this.misc_bonus_editText.addTextChangedListener(this.hitPointsChangeListener);
        if (this.levelUp) {
            builder.setPositiveButton(R.string.alert_dialog_ok, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomGainHitPointsDialog.4
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i3) {
                    CustomGainHitPointsDialog.this.updateHitPoints();
                }
            });
        } else {
            builder.setPositiveButton(R.string.alert_dialog_next, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomGainHitPointsDialog.5
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i3) {
                    CustomGainHitPointsDialog.this.updateHitPoints();
                }
            });
            builder.setNegativeButton(R.string.alert_dialog_back, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomGainHitPointsDialog.6
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i3) {
                    CustomGainHitPointsDialog.this.goBack();
                }
            });
        }
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setCancelable(false);
        alertDialogCreate.setCanceledOnTouchOutside(false);
        setCancelable(false);
        return alertDialogCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHitDieToMax() {
        this.hit_die_editText.setText(Integer.toString(this.hitDieSize));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHitDieToAverage() {
        this.hit_die_editText.setText(Integer.toString((this.hitDieSize + 2) / 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHitDieToRandom() {
        this.hit_die_editText.setText(Integer.toString(this.roller.nextInt(this.hitDieSize) + 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void calculateHitPoints() {
        int hitDieValue = this.oldHitPoints + getHitDieValue();
        try {
            int i = Integer.parseInt(this.con_mod_editText.getText().toString());
            int i2 = this.lastConMod;
            if (i != i2) {
                hitDieValue += (i - i2) * (this.level - 1);
            }
            hitDieValue += i;
        } catch (Exception unused) {
        }
        try {
            int i3 = Integer.parseInt(this.misc_bonus_editText.getText().toString());
            Log.i("Misc", "" + i3);
            Log.i("Misc Last", "" + this.lastMiscBonus);
            Log.i("Misc Level", "" + this.level);
            int i4 = this.lastMiscBonus;
            if (i3 != i4) {
                hitDieValue += (i3 - i4) * (this.level - 1);
            }
            hitDieValue += i3;
        } catch (Exception unused2) {
        }
        this.new_hp_textView.setText(Integer.toString(hitDieValue));
    }

    private int getNewHitPoints() {
        calculateHitPoints();
        try {
            return Integer.parseInt(this.new_hp_textView.getText().toString());
        } catch (Exception unused) {
            return this.oldHitPoints;
        }
    }

    private int getHitDieValue() {
        try {
            return Integer.parseInt(this.hit_die_editText.getText().toString());
        } catch (Exception unused) {
            return 0;
        }
    }

    private int getMiscBonusValue() {
        try {
            return Integer.parseInt(this.misc_bonus_editText.getText().toString());
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateHitPoints() {
        CustomManager customManager = this.customManager;
        if (customManager != null) {
            customManager.applyCustomGainHitPointsSelections(getNewHitPoints(), getHitDieValue(), getMiscBonusValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void goBack() {
        CustomManager customManager = this.customManager;
        if (customManager != null) {
            customManager.creationManager.addGainHitPointsSelections(getHitDieValue(), getMiscBonusValue());
            this.customManager.goBackToLastCreationStep();
        }
    }
}
