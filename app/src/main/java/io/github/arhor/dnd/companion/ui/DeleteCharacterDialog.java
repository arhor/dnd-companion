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

public class DeleteCharacterDialog extends DialogFragment {
    String characterName;
    int characterNumber;
    TextView delete_textView;
    DialogInterface.OnDismissListener dismissListener;
    boolean backup = false;
    boolean deleting = false;

    public void cancelDialog() {
    }

    @Override
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(getActivity(), R.style.CharacterDialog));
        View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.delete_character_dialog, (ViewGroup) null);
        builder.setView(viewInflate);
        MainActivity mainActivity = (MainActivity) getActivity();
        TextView textView = (TextView) viewInflate.findViewById(R.id.delete_character_textView);
        this.delete_textView = textView;
        textView.setText("Delete " + this.characterName + "?");
        mainActivity.setTextStyle(this.delete_textView, 1);
        builder.setPositiveButton(R.string.alert_dialog_delete, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                DeleteCharacterDialog.this.deleteCharacter();
            }
        });
        builder.setNegativeButton(R.string.alert_dialog_cancel, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                DeleteCharacterDialog.this.cancelDialog();
            }
        });
        return builder.create();
    }

    public void deleteCharacter() {
        this.deleting = true;
        MainActivity mainActivity = (MainActivity) getActivity();
        if (!this.backup) {
            mainActivity.deleteCharacterEntry(this.characterNumber);
        } else {
            mainActivity.deleteBackup(this.characterNumber);
        }
    }

    @Override
    public void onDismiss(DialogInterface dialogInterface) {
        DialogInterface.OnDismissListener onDismissListener;
        super.onDismiss(dialogInterface);
        if (!this.deleting || (onDismissListener = this.dismissListener) == null) {
            return;
        }
        onDismissListener.onDismiss(dialogInterface);
    }
}
