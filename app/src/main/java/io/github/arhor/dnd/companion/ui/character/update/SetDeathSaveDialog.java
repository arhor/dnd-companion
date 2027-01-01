package io.github.arhor.dnd.companion.ui.character.update;

import android.app.AlertDialog;
import android.app.Dialog;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.ui.MainActivity;

public class SetDeathSaveDialog extends DialogFragment {
    TextView death_result_textView;

    @Override
    @NonNull
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(getActivity(), R.style.CharacterDialog));
        View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.set_death_save_dialog, null);
        builder.setView(viewInflate);
        MainActivity mainActivity = (MainActivity) getActivity();
        TextView textView = viewInflate.findViewById(R.id.death_result_textView);
        this.death_result_textView = textView;
        mainActivity.setTextStyle(textView, 1);
        builder.setPositiveButton(R.string.alert_dialog_pass, (dialogInterface, i) -> SetDeathSaveDialog.this.passSave(true));
        builder.setNeutralButton(R.string.alert_dialog_cancel, (dialogInterface, i) -> {});
        builder.setNegativeButton(R.string.alert_dialog_fail, (dialogInterface, i) -> SetDeathSaveDialog.this.passSave(false));
        return builder.create();
    }

    public void passSave(boolean z) {
        MainActivity mainActivity = (MainActivity) getActivity();
        if (z) {
            if (mainActivity.currentCharacter().deathSaveSuccesses < 3) {
                mainActivity.currentCharacter().deathSaveSuccesses++;
            }
        } else if (mainActivity.currentCharacter().deathSaveFailures < 3) {
            mainActivity.currentCharacter().deathSaveFailures++;
        }
        mainActivity.currentCharacter().saveToDB |= 16;
        mainActivity.updateDefenseFragment(true);
    }
}
