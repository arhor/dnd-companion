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
import androidx.fragment.app.FragmentActivity;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.ui.MainActivity;

public class StabilizeDialog extends DialogFragment {
    TextView health_textView;
    TextView stabilize_textView;

    public void cancelDialog() {
    }

    @NonNull
    @SuppressLint("SetTextI18n")
    @Override
    public Dialog onCreateDialog(final Bundle bundle) {
        final FragmentActivity activity = getActivity();
        final AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(activity, R.style.CharacterDialog));

        if (activity instanceof MainActivity) {
            final MainActivity mainActivity = (MainActivity) activity;
            final View viewInflate = activity.getLayoutInflater().inflate(R.layout.stabilize_dialog, null);

            builder.setView(viewInflate);

            final TextView textView = viewInflate.findViewById(R.id.stabilize_textView);
            stabilize_textView = textView;
            mainActivity.setTextStyle(textView, 1);

            health_textView = viewInflate.findViewById(R.id.dying_hp_textView);
            mainActivity.setTextStyle(health_textView, 1);
            health_textView.setText("0 / " + mainActivity.allData.maxHealth + " HP");
        }


        builder.setPositiveButton(R.string.alert_dialog_apply, (dialogInterface, i) -> stabilize());
        builder.setNegativeButton(R.string.alert_dialog_cancel, (dialogInterface, i) -> cancelDialog());
        return builder.create();
    }

    public void stabilize() {
        final FragmentActivity activity = getActivity();
        if (activity instanceof MainActivity) {
            final MainActivity mainActivity = (MainActivity) activity;
            mainActivity.allData.deathSaveSuccesses = 0;
            mainActivity.allData.deathSaveFailures = 0;
            mainActivity.allData.currentHealth = 1;
            mainActivity.allData.saveToDB |= 18;
            mainActivity.updateDefenseFragment(true);
        }
    }
}
