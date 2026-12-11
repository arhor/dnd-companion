package io.github.arhor.dnd.companion.ui.custom;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.app.Dialog;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;

import java.util.ArrayList;
import java.util.List;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.domain.CustomManager;
import io.github.arhor.dnd.companion.ui.MainActivity;

@SuppressLint("SetTextI18n")
public class CustomAbilityIncreaseDialog extends DialogFragment {
    public int abilities_chosen;
    public CustomManager customManager;
    public TextView increase_title_textView;
    public TextView[] ability_boost_textView = new TextView[6];
    public TextView[] ability_scores_textView = new TextView[6];
    public CheckBox[] ability_checkBox = new CheckBox[6];
    public int[] ability_scores = new int[6];
    public int[] ability_max = {20, 20, 20, 20, 20, 20};

    private final CompoundButton.OnCheckedChangeListener abilityBoostCheckedChangeListener = (buttonView, isChecked) -> {
        if (isChecked) {
            if (++abilities_chosen == 2) {
                for (int i = 0; i < 6; i++) {
                    final var checkBox = ability_checkBox[i];
                    final var textView = ability_scores_textView[i];

                    if (checkBox != null && !checkBox.isChecked() && checkBox.isEnabled()) {
                        checkBox.setEnabled(false);

                        if (textView != null) {
                            textView.setEnabled(false);
                        }
                    }
                }
            }
        } else {
            if (abilities_chosen-- == 2) {
                for (int i = 0; i < 6; i++) {
                    final var checkBox = ability_checkBox[i];
                    final var textView = ability_scores_textView[i];

                    if (checkBox != null && !checkBox.isChecked() && ability_scores[i] < ability_max[i]) {
                        checkBox.setEnabled(true);

                        if (textView != null) {
                            textView.setEnabled(true);
                        }
                    }
                }
            }
        }

        for (int i = 0; i < 6; i++) {
            final var checkBox = ability_checkBox[i];
            final var textView = ability_boost_textView[i];

            if (textView != null) {
                if (checkBox != null && checkBox.isChecked()) {
                    final var text =
                        ((abilities_chosen == 2) || (ability_scores[i] == (ability_max[i] - 1)))
                            ? "+1"
                            : "+2";

                    textView.setEnabled(true);
                    textView.setText(text);
                    textView.setVisibility(View.VISIBLE);
                } else {
                    textView.setVisibility(View.GONE);
                }
            }
        }
    };

    @NonNull
    @Override
    public Dialog onCreateDialog(Bundle bundle) {
        final var activity = getActivity();
        final var builder = new AlertDialog.Builder(new ContextThemeWrapper(activity, R.style.CharacterDialog));

        if (activity instanceof MainActivity mainActivity) {
            final var view = mainActivity.getLayoutInflater().inflate(R.layout.increase_ability_scores_dialog, null);

            builder.setView(view);

            ability_boost_textView[0] = view.findViewById(R.id.str_boost_textView);
            ability_boost_textView[1] = view.findViewById(R.id.dex_boost_textView);
            ability_boost_textView[2] = view.findViewById(R.id.con_boost_textView);
            ability_boost_textView[3] = view.findViewById(R.id.int_boost_textView);
            ability_boost_textView[4] = view.findViewById(R.id.wis_boost_textView);
            ability_boost_textView[5] = view.findViewById(R.id.cha_boost_textView);

            ability_scores_textView[0] = view.findViewById(R.id.str_score_textView);
            ability_scores_textView[1] = view.findViewById(R.id.dex_score_textView);
            ability_scores_textView[2] = view.findViewById(R.id.con_score_textView);
            ability_scores_textView[3] = view.findViewById(R.id.int_score_textView);
            ability_scores_textView[4] = view.findViewById(R.id.wis_score_textView);
            ability_scores_textView[5] = view.findViewById(R.id.cha_score_textView);

            ability_checkBox[0] = view.findViewById(R.id.strength_increase_checkBox);
            ability_checkBox[1] = view.findViewById(R.id.dexterity_increase_checkBox);
            ability_checkBox[2] = view.findViewById(R.id.constitution_increase_checkBox);
            ability_checkBox[3] = view.findViewById(R.id.intelligence_increase_checkBox);
            ability_checkBox[4] = view.findViewById(R.id.wisdom_increase_checkBox);
            ability_checkBox[5] = view.findViewById(R.id.charisma_increase_checkBox);

            increase_title_textView = view.findViewById(R.id.increase_title_textView);
            mainActivity.setTextStyle(increase_title_textView, 1);

            for (int i = 0; i < 6; i++) {
                mainActivity.setTextStyle(ability_checkBox[i], 0);
                mainActivity.setTextStyle(ability_boost_textView[i], 0);
                mainActivity.setTextStyle(ability_scores_textView[i], 1);
            }

            abilities_chosen = 0;

            if (customManager != null) {
                final var character = customManager.getCharacter();

                ability_scores = character.abilityScores.getAllScores();
                ability_max = character.customData.getAbilityScoreMaximums();
            }

            for (int i = 0; i < 6; i++) {
                if (ability_scores[i] >= ability_max[i]) {
                    final var checkBox = ability_checkBox[i];
                    final var textView1 = ability_scores_textView[i];

                    if (checkBox != null) {
                        checkBox.setEnabled(false);
                    }
                    if (textView1 != null) {
                        textView1.setEnabled(false);
                    }
                }
            }

            setAbilityScoreText();

            for (int i = 0; i < 6; i++) {
                final var checkBox = ability_checkBox[i];

                if (checkBox != null) {
                    checkBox.setOnCheckedChangeListener(abilityBoostCheckedChangeListener);
                }
            }

            builder.setPositiveButton(R.string.alert_dialog_ok, (dialog, which) -> updateStats());
            builder.setNegativeButton(R.string.alert_dialog_feat, (dialog, which) -> chooseFeat());

            if (customManager != null && customManager.creationManager.creating) {
                builder.setNeutralButton(R.string.alert_dialog_back, (dialog, which) -> goBack());
            }
        }

        final var alertDialog = builder.create();

        alertDialog.setCancelable(false);
        alertDialog.setCanceledOnTouchOutside(false);

        setCancelable(false);

        return alertDialog;
    }

    private void setAbilityScoreText() {
        for (int i = 0; i < 6; i++) {
            final var textView = ability_scores_textView[i];

            if (textView != null) {
                final var abilityScore = ability_scores[i];
                final var modifier = (abilityScore / 2) - 5;

                textView.setText(abilityScore + "  (" + modifier + ")");
            }
        }
    }

    public void chooseFeat() {
        if (customManager != null) {
            customManager.showCustomFeatMenu(true);
        }
    }

    private List<String> getSelections() {
        final var result = new ArrayList<String>();

        for (int i = 0; i < 6; i++) {
            final var checkBox = ability_checkBox[i];

            if (checkBox != null && checkBox.isChecked()) {
                result.add(Integer.toString(i));
            }
        }
        return result;
    }

    public void updateStats() {
        if (customManager != null) {
            customManager.applyCustomAbilityIncreaseDialogSelections(getSelections());
        }
    }

    public void goBack() {
        if (customManager != null && customManager.creationManager != null) {
            customManager.creationManager.addAbilityIncreaseDialogChoice(getSelections(), true);
        }
    }
}
