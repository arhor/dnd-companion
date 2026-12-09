package io.github.arhor.dnd.companion.ui.custom;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;

import androidx.fragment.app.DialogFragment;

import java.util.ArrayList;
import java.util.List;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.domain.CustomManager;
import io.github.arhor.dnd.companion.ui.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public class CustomAbilityIncreaseDialog extends DialogFragment {
    private final CompoundButton.OnCheckedChangeListener abilityBoostCheckedChangeListener = new CompoundButton.OnCheckedChangeListener() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomAbilityIncreaseDialog.4
        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (z) {
                CustomAbilityIncreaseDialog.this.abilities_chosen++;
                if (CustomAbilityIncreaseDialog.this.abilities_chosen == 2) {
                    for (int i = 0; i < 6; i++) {
                        if (!CustomAbilityIncreaseDialog.this.ability_checkBox[i].isChecked() && CustomAbilityIncreaseDialog.this.ability_checkBox[i].isEnabled()) {
                            CustomAbilityIncreaseDialog.this.ability_checkBox[i].setEnabled(false);
                            CustomAbilityIncreaseDialog.this.ability_scores_textView[i].setEnabled(false);
                        }
                    }
                }
            } else {
                if (CustomAbilityIncreaseDialog.this.abilities_chosen == 2) {
                    for (int i2 = 0; i2 < 6; i2++) {
                        if (!CustomAbilityIncreaseDialog.this.ability_checkBox[i2].isChecked() && CustomAbilityIncreaseDialog.this.ability_scores[i2] < CustomAbilityIncreaseDialog.this.ability_max[i2]) {
                            CustomAbilityIncreaseDialog.this.ability_checkBox[i2].setEnabled(true);
                            CustomAbilityIncreaseDialog.this.ability_scores_textView[i2].setEnabled(true);
                        }
                    }
                }
                CustomAbilityIncreaseDialog.this.abilities_chosen--;
            }
            for (int i3 = 0; i3 < 6; i3++) {
                if (CustomAbilityIncreaseDialog.this.ability_checkBox[i3].isChecked()) {
                    CustomAbilityIncreaseDialog.this.ability_boost_textView[i3].setEnabled(true);
                    if (CustomAbilityIncreaseDialog.this.abilities_chosen == 2 || CustomAbilityIncreaseDialog.this.ability_scores[i3] == CustomAbilityIncreaseDialog.this.ability_max[i3] - 1) {
                        CustomAbilityIncreaseDialog.this.ability_boost_textView[i3].setText("+1");
                    } else {
                        CustomAbilityIncreaseDialog.this.ability_boost_textView[i3].setText("+2");
                    }
                    CustomAbilityIncreaseDialog.this.ability_boost_textView[i3].setVisibility(0);
                } else {
                    CustomAbilityIncreaseDialog.this.ability_boost_textView[i3].setVisibility(8);
                }
            }
        }
    };
    public int abilities_chosen;
    public CustomManager customManager;
    public TextView increase_title_textView;
    public TextView[] ability_boost_textView = new TextView[6];
    public TextView[] ability_scores_textView = new TextView[6];
    public CheckBox[] ability_checkBox = new CheckBox[6];
    public int[] ability_scores = new int[6];
    public int[] ability_max = {20, 20, 20, 20, 20, 20};

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(getActivity(), R.style.CharacterDialog));
        View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.increase_ability_scores_dialog, null);
        builder.setView(viewInflate);
        MainActivity mainActivity = (MainActivity) getActivity();
        this.ability_boost_textView[0] = viewInflate.findViewById(R.id.str_boost_textView);
        this.ability_boost_textView[1] = viewInflate.findViewById(R.id.dex_boost_textView);
        this.ability_boost_textView[2] = viewInflate.findViewById(R.id.con_boost_textView);
        this.ability_boost_textView[3] = viewInflate.findViewById(R.id.int_boost_textView);
        this.ability_boost_textView[4] = viewInflate.findViewById(R.id.wis_boost_textView);
        this.ability_boost_textView[5] = viewInflate.findViewById(R.id.cha_boost_textView);
        this.ability_scores_textView[0] = viewInflate.findViewById(R.id.str_score_textView);
        this.ability_scores_textView[1] = viewInflate.findViewById(R.id.dex_score_textView);
        this.ability_scores_textView[2] = viewInflate.findViewById(R.id.con_score_textView);
        this.ability_scores_textView[3] = viewInflate.findViewById(R.id.int_score_textView);
        this.ability_scores_textView[4] = viewInflate.findViewById(R.id.wis_score_textView);
        this.ability_scores_textView[5] = viewInflate.findViewById(R.id.cha_score_textView);
        this.ability_checkBox[0] = viewInflate.findViewById(R.id.strength_increase_checkBox);
        this.ability_checkBox[1] = viewInflate.findViewById(R.id.dexterity_increase_checkBox);
        this.ability_checkBox[2] = viewInflate.findViewById(R.id.constitution_increase_checkBox);
        this.ability_checkBox[3] = viewInflate.findViewById(R.id.intelligence_increase_checkBox);
        this.ability_checkBox[4] = viewInflate.findViewById(R.id.wisdom_increase_checkBox);
        this.ability_checkBox[5] = viewInflate.findViewById(R.id.charisma_increase_checkBox);
        TextView textView = viewInflate.findViewById(R.id.increase_title_textView);
        this.increase_title_textView = textView;
        mainActivity.setTextStyle(textView, 1);
        for (int i = 0; i < 6; i++) {
            mainActivity.setTextStyle(this.ability_checkBox[i], 0);
            mainActivity.setTextStyle(this.ability_boost_textView[i], 0);
            mainActivity.setTextStyle(this.ability_scores_textView[i], 1);
        }
        this.abilities_chosen = 0;
        CustomManager customManager = this.customManager;
        if (customManager != null) {
            this.ability_scores = customManager.getCharacter().abilityScores.getAllScores();
            this.ability_max = this.customManager.getCharacter().customData.getAbilityScoreMaximums();
        }
        for (int i2 = 0; i2 < 6; i2++) {
            if (this.ability_scores[i2] >= this.ability_max[i2]) {
                this.ability_checkBox[i2].setEnabled(false);
                this.ability_scores_textView[i2].setEnabled(false);
            }
        }
        setAbilityScoreText();
        for (int i3 = 0; i3 < 6; i3++) {
            this.ability_checkBox[i3].setOnCheckedChangeListener(this.abilityBoostCheckedChangeListener);
        }
        builder.setPositiveButton(R.string.alert_dialog_ok, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomAbilityIncreaseDialog.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i4) {
                CustomAbilityIncreaseDialog.this.updateStats();
            }
        });
        builder.setNegativeButton(R.string.alert_dialog_feat, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomAbilityIncreaseDialog.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i4) {
                CustomAbilityIncreaseDialog.this.chooseFeat();
            }
        });
        CustomManager customManager2 = this.customManager;
        if (customManager2 != null && customManager2.creationManager.creating) {
            builder.setNeutralButton(R.string.alert_dialog_back, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomAbilityIncreaseDialog.3
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i4) {
                    CustomAbilityIncreaseDialog.this.goBack();
                }
            });
        }
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setCancelable(false);
        alertDialogCreate.setCanceledOnTouchOutside(false);
        setCancelable(false);
        return alertDialogCreate;
    }

    private void setAbilityScoreText() {
        for (int i = 0; i < 6; i++) {
            this.ability_scores_textView[i].setText(this.ability_scores[i] + "  (" + ((this.ability_scores[i] / 2) - 5) + ")");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void chooseFeat() {
        CustomManager customManager = this.customManager;
        if (customManager != null) {
            customManager.showCustomFeatMenu(true);
        }
    }

    private List<String> getSelections() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 6; i++) {
            if (this.ability_checkBox[i].isChecked()) {
                arrayList.add(Integer.toString(i));
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateStats() {
        if (this.customManager != null) {
            this.customManager.applyCustomAbilityIncreaseDialogSelections(getSelections());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void goBack() {
        if (this.customManager != null) {
            this.customManager.creationManager.addAbilityIncreaseDialogChoice(getSelections(), true);
        }
    }
}
