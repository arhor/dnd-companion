package io.github.arhor.dnd.companion.ui.character.create;

import android.app.AlertDialog;
import android.app.Dialog;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.TextView;

import androidx.fragment.app.DialogFragment;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.ui.MainActivity;

// Looks like this is the only dialog accessible from the UI in this package 🤔
public class CreationWizardUseDialog extends DialogFragment {
    public TextView use_wizard_textView;

    @Override
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(getActivity(), R.style.CharacterDialog));
        View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.creation_wizard_use_dialog, null);
        builder.setView(viewInflate);
        MainActivity mainActivity = (MainActivity) getActivity();
        TextView textView = viewInflate.findViewById(R.id.use_wizard_textView);
        this.use_wizard_textView = textView;
        mainActivity.setTextStyle(textView, 1);
        builder.setPositiveButton(R.string.alert_dialog_yes, (dialogInterface, i) -> {
                CreationWizardUseDialog.this.useWizard();
            });
        builder.setNegativeButton(R.string.alert_dialog_cancel, (dialogInterface, i) -> {});
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setCancelable(false);
        alertDialogCreate.setCanceledOnTouchOutside(false);
        return alertDialogCreate;
    }

    public void useWizard() {
        ((MainActivity) getActivity()).characterWizardStart();
    }
}
