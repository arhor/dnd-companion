package io.github.arhor.dnd.companion.ui;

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

/* JADX INFO: loaded from: classes.dex */
public class LoadBackupDialog extends DialogFragment {
    String characterName;
    int characterNumber;
    TextView delete_textView;
    DialogInterface.OnDismissListener dismissListener;
    boolean loading = false;

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelDialog() {
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(getActivity(), R.style.CharacterDialog));
        View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.delete_character_dialog, (ViewGroup) null);
        builder.setView(viewInflate);
        MainActivity mainActivity = (MainActivity) getActivity();
        TextView textView = (TextView) viewInflate.findViewById(R.id.delete_character_textView);
        this.delete_textView = textView;
        textView.setText("Load Archive of " + this.characterName + "?");
        mainActivity.setTextStyle(this.delete_textView, 1);
        builder.setPositiveButton(R.string.alert_dialog_apply, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.LoadBackupDialog.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                LoadBackupDialog.this.loadBackup();
            }
        });
        builder.setNegativeButton(R.string.alert_dialog_cancel, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.LoadBackupDialog.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                LoadBackupDialog.this.cancelDialog();
            }
        });
        return builder.create();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadBackup() {
        this.loading = true;
        ((MainActivity) getActivity()).loadCharacterBackup(this.characterNumber);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        DialogInterface.OnDismissListener onDismissListener;
        super.onDismiss(dialogInterface);
        if (!this.loading || (onDismissListener = this.dismissListener) == null) {
            return;
        }
        onDismissListener.onDismiss(dialogInterface);
    }
}
