package io.github.arhor.dnd.companion.ui.character.update;

import android.annotation.SuppressLint;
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

@SuppressLint({"SetTextI18n"})
public class StabilizeDialog extends DialogFragment {

    @NonNull
    @Override
    public Dialog onCreateDialog(final Bundle bundle) {
        final var activity = getActivity();
        final var builder = new AlertDialog.Builder(new ContextThemeWrapper(activity, R.style.CharacterDialog));

        if (activity instanceof MainActivity mainActivity) {
            final View viewInflate = activity.getLayoutInflater().inflate(R.layout.stabilize_dialog, null);

            builder.setView(viewInflate);

            TextView stabilizeTextView = viewInflate.findViewById(R.id.stabilize_textView);
            mainActivity.setTextStyle(stabilizeTextView, 1);

            TextView healthTextView = viewInflate.findViewById(R.id.dying_hp_textView);
            mainActivity.setTextStyle(healthTextView, 1);
            healthTextView.setText("0 / " + mainActivity.allData.maxHealth + " HP");
        }

        builder.setPositiveButton(R.string.alert_dialog_apply, (dialogInterface, i) -> stabilize());
        builder.setNegativeButton(R.string.alert_dialog_cancel, (dialogInterface, i) -> {});

        return builder.create();
    }

    public void stabilize() {
        if (getActivity() instanceof MainActivity activity) {
            final var character = activity.allData;

            character.deathSaveSuccesses = 0;
            character.deathSaveFailures = 0;
            character.currentHealth = 1;
            character.saveToDB |= 18;

            activity.updateDefenseFragment(true);
        }
    }
}
