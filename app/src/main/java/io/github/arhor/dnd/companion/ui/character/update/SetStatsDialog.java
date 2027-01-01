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
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.ui.MainActivity;

public class SetStatsDialog extends DialogFragment {
    CheckBox cha_save_checkBox;
    int cha_score;
    EditText cha_score_editText;
    CheckBox con_save_checkBox;
    int con_score;
    EditText con_score_editText;
    CheckBox dex_save_checkBox;
    int dex_score;
    EditText dex_score_editText;
    CheckBox int_save_checkBox;
    int int_score;
    EditText int_score_editText;
    int protection_ability;
    Spinner protection_aura_spinner;
    TextView save_bonus_label_textView;
    TextView save_label_textView;
    CheckBox str_save_checkBox;
    int str_score;
    EditText str_score_editText;
    CheckBox wis_save_checkBox;
    int wis_score;
    EditText wis_score_editText;
    EditText[] save_bonus_editText = new EditText[6];
    TextView[] score_textView = new TextView[6];
    TextView[] bonus_textView = new TextView[6];
    int[] save_bonus = new int[6];
    private final TextWatcher allStatsChangeListener = new TextWatcher() {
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
            if (charSequence.hashCode() == SetStatsDialog.this.str_score_editText.getText().hashCode()) {
                SetStatsDialog.this.str_score = i4;
                return;
            }
            if (charSequence.hashCode() == SetStatsDialog.this.dex_score_editText.getText().hashCode()) {
                SetStatsDialog.this.dex_score = i4;
                return;
            }
            if (charSequence.hashCode() == SetStatsDialog.this.con_score_editText.getText().hashCode()) {
                SetStatsDialog.this.con_score = i4;
                return;
            }
            if (charSequence.hashCode() == SetStatsDialog.this.int_score_editText.getText().hashCode()) {
                SetStatsDialog.this.int_score = i4;
                return;
            }
            if (charSequence.hashCode() == SetStatsDialog.this.wis_score_editText.getText().hashCode()) {
                SetStatsDialog.this.wis_score = i4;
                return;
            }
            if (charSequence.hashCode() == SetStatsDialog.this.cha_score_editText.getText().hashCode()) {
                SetStatsDialog.this.cha_score = i4;
                return;
            }
            for (int i5 = 0; i5 < 6; i5++) {
                if (charSequence.hashCode() == SetStatsDialog.this.save_bonus_editText[i5].getText().hashCode()) {
                    SetStatsDialog.this.save_bonus[i5] = i4;
                }
            }
        }
    };

    @NonNull
    @Override
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(getActivity(), R.style.CharacterDialog));
        View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.set_stats_dialog, null);
        builder.setView(viewInflate);
        MainActivity mainActivity = (MainActivity) getActivity();
        this.str_score_editText = viewInflate.findViewById(R.id.str_score_editText);
        this.dex_score_editText = viewInflate.findViewById(R.id.dex_score_editText);
        this.con_score_editText = viewInflate.findViewById(R.id.con_score_editText);
        this.int_score_editText = viewInflate.findViewById(R.id.int_score_editText);
        this.wis_score_editText = viewInflate.findViewById(R.id.wis_score_editText);
        this.cha_score_editText = viewInflate.findViewById(R.id.cha_score_editText);
        this.str_save_checkBox = viewInflate.findViewById(R.id.str_save_checkBox);
        this.dex_save_checkBox = viewInflate.findViewById(R.id.dex_save_checkBox);
        this.con_save_checkBox = viewInflate.findViewById(R.id.con_save_checkBox);
        this.int_save_checkBox = viewInflate.findViewById(R.id.int_save_checkBox);
        this.wis_save_checkBox = viewInflate.findViewById(R.id.wis_save_checkBox);
        this.cha_save_checkBox = viewInflate.findViewById(R.id.cha_save_checkBox);
        ArrayAdapter<CharSequence> arrayAdapterCreateFromResource = CustomAdapter.createFromResource(getActivity(), R.array.extra_ability_array, R.layout.simpler_spinner_item);
        arrayAdapterCreateFromResource.setDropDownViewResource(R.layout.simpler_spinner_dropdown_item);
        Spinner spinner = viewInflate.findViewById(R.id.protection_aura_spinner);
        this.protection_aura_spinner = spinner;
        spinner.setAdapter(arrayAdapterCreateFromResource);
        this.save_label_textView = viewInflate.findViewById(R.id.save_label_textView);
        this.save_bonus_label_textView = viewInflate.findViewById(R.id.save_bonus_label_textView);
        int i = 0;
        while (i < 6) {
            int i2 = i + 1;
            this.score_textView[i] = viewInflate.findViewById(getResources().getIdentifier("score" + i2 + "_textView", "id", getActivity().getPackageName()));
            mainActivity.setTextStyle(this.score_textView[i], 0);
            this.bonus_textView[i] = viewInflate.findViewById(getResources().getIdentifier("bonus" + i2 + "_textView", "id", getActivity().getPackageName()));
            mainActivity.setTextStyle(this.bonus_textView[i], 0);
            this.save_bonus_editText[i] = viewInflate.findViewById(getResources().getIdentifier("save_bonus" + i2 + "_editText", "id", getActivity().getPackageName()));
            mainActivity.setTextStyle(this.save_bonus_editText[i], 0);
            i = i2;
        }
        mainActivity.setTextStyle(this.save_label_textView, 1);
        mainActivity.setTextStyle(this.save_bonus_label_textView, 1);
        mainActivity.setTextStyle(this.str_score_editText, 0);
        mainActivity.setTextStyle(this.dex_score_editText, 0);
        mainActivity.setTextStyle(this.con_score_editText, 0);
        mainActivity.setTextStyle(this.int_score_editText, 0);
        mainActivity.setTextStyle(this.wis_score_editText, 0);
        mainActivity.setTextStyle(this.cha_score_editText, 0);
        mainActivity.setTextStyle(this.str_save_checkBox, 0);
        mainActivity.setTextStyle(this.dex_save_checkBox, 0);
        mainActivity.setTextStyle(this.con_save_checkBox, 0);
        mainActivity.setTextStyle(this.int_save_checkBox, 0);
        mainActivity.setTextStyle(this.wis_save_checkBox, 0);
        mainActivity.setTextStyle(this.cha_save_checkBox, 0);
        this.str_score = mainActivity.currentCharacter().abilityScores.getScore(0);
        this.dex_score = mainActivity.currentCharacter().abilityScores.getScore(1);
        this.con_score = mainActivity.currentCharacter().abilityScores.getScore(2);
        this.int_score = mainActivity.currentCharacter().abilityScores.getScore(3);
        this.wis_score = mainActivity.currentCharacter().abilityScores.getScore(4);
        this.cha_score = mainActivity.currentCharacter().abilityScores.getScore(5);
        this.save_bonus = mainActivity.currentCharacter().abilityScores.getAllBonus();
        for (int i3 = 0; i3 < 6; i3++) {
            this.save_bonus_editText[i3].setText(String.format(java.util.Locale.ROOT, "%d", this.save_bonus[i3]));
        }
        int abilityToAllSaves = mainActivity.currentCharacter().abilityScores.getAbilityToAllSaves();
        this.protection_ability = abilityToAllSaves;
        this.protection_aura_spinner.setSelection(abilityToAllSaves);
        this.str_score_editText.setText(String.format(java.util.Locale.ROOT, "%d", this.str_score));
        this.dex_score_editText.setText(String.format(java.util.Locale.ROOT, "%d", this.dex_score));
        this.con_score_editText.setText(String.format(java.util.Locale.ROOT, "%d", this.con_score));
        this.int_score_editText.setText(String.format(java.util.Locale.ROOT, "%d", this.int_score));
        this.wis_score_editText.setText(String.format(java.util.Locale.ROOT, "%d", this.wis_score));
        this.cha_score_editText.setText(String.format(java.util.Locale.ROOT, "%d", this.cha_score));
        this.str_score_editText.addTextChangedListener(this.allStatsChangeListener);
        this.dex_score_editText.addTextChangedListener(this.allStatsChangeListener);
        this.con_score_editText.addTextChangedListener(this.allStatsChangeListener);
        this.int_score_editText.addTextChangedListener(this.allStatsChangeListener);
        this.wis_score_editText.addTextChangedListener(this.allStatsChangeListener);
        this.cha_score_editText.addTextChangedListener(this.allStatsChangeListener);
        for (int i4 = 0; i4 < 6; i4++) {
            this.save_bonus_editText[i4].addTextChangedListener(this.allStatsChangeListener);
        }
        this.str_save_checkBox.setChecked(mainActivity.currentCharacter().abilityScores.getSave(0));
        this.dex_save_checkBox.setChecked(mainActivity.currentCharacter().abilityScores.getSave(1));
        this.con_save_checkBox.setChecked(mainActivity.currentCharacter().abilityScores.getSave(2));
        this.int_save_checkBox.setChecked(mainActivity.currentCharacter().abilityScores.getSave(3));
        this.wis_save_checkBox.setChecked(mainActivity.currentCharacter().abilityScores.getSave(4));
        this.cha_save_checkBox.setChecked(mainActivity.currentCharacter().abilityScores.getSave(5));
        builder.setPositiveButton(R.string.alert_dialog_ok, (dialogInterface, i5) -> SetStatsDialog.this.changeStats());
        return builder.create();
    }

    private static class CustomAdapter extends ArrayAdapter<CharSequence> {
        public CustomAdapter(Context context, int i, int i2) {
            super(context, i, i2);
        }

        @NonNull
        @Override
        public View getView(int i, @Nullable View view, @NonNull ViewGroup viewGroup) {
            View view2 = super.getView(i, view, viewGroup);
            ((TextView) view2).setTypeface(Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL));
            return view2;
        }
    }

    public void changeStats() {
        MainActivity mainActivity = (MainActivity) getActivity();
        mainActivity.currentCharacter().abilityScores.setAllScores(new int[]{this.str_score, this.dex_score, this.con_score, this.int_score, this.wis_score, this.cha_score});
        mainActivity.currentCharacter().abilityScores.setSave(0, this.str_save_checkBox.isChecked());
        mainActivity.currentCharacter().abilityScores.setSave(1, this.dex_save_checkBox.isChecked());
        mainActivity.currentCharacter().abilityScores.setSave(2, this.con_save_checkBox.isChecked());
        mainActivity.currentCharacter().abilityScores.setSave(3, this.int_save_checkBox.isChecked());
        mainActivity.currentCharacter().abilityScores.setSave(4, this.wis_save_checkBox.isChecked());
        mainActivity.currentCharacter().abilityScores.setSave(5, this.cha_save_checkBox.isChecked());
        mainActivity.currentCharacter().abilityScores.setAllBonus(this.save_bonus);
        mainActivity.currentCharacter().abilityScores.setAbilityToAllSaves(this.protection_aura_spinner.getSelectedItemPosition());
        mainActivity.updateStats();
    }
}
