package io.github.arhor.dnd.companion.ui.character.update;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.ui.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public class SetDeathSaveDialog extends DialogFragment {
    TextView death_result_textView;

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelDialog() {
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(getActivity(), R.style.CharacterDialog));
        View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.set_death_save_dialog, (ViewGroup) null);
        builder.setView(viewInflate);
        MainActivity mainActivity = (MainActivity) getActivity();
        TextView textView = (TextView) viewInflate.findViewById(R.id.death_result_textView);
        this.death_result_textView = textView;
        mainActivity.setTextStyle(textView, 1);
        builder.setPositiveButton(R.string.alert_dialog_pass, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.SetDeathSaveDialog.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                SetDeathSaveDialog.this.passSave(true);
            }
        });
        builder.setNeutralButton(R.string.alert_dialog_cancel, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.SetDeathSaveDialog.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                SetDeathSaveDialog.this.cancelDialog();
            }
        });
        builder.setNegativeButton(R.string.alert_dialog_fail, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.SetDeathSaveDialog.3
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                SetDeathSaveDialog.this.passSave(false);
            }
        });
        return builder.create();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void passSave(boolean z) {
        MainActivity mainActivity = (MainActivity) getActivity();
        if (z) {
            if (mainActivity.allData.deathSaveSuccesses < 3) {
                mainActivity.allData.deathSaveSuccesses++;
            }
        } else if (mainActivity.allData.deathSaveFailures < 3) {
            mainActivity.allData.deathSaveFailures++;
        }
        mainActivity.allData.saveToDB |= 16;
        mainActivity.updateDefenseFragment(true);
    }
}
