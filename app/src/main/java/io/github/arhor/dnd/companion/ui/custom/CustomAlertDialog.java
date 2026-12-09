package io.github.arhor.dnd.companion.ui.custom;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.TextView;

import androidx.fragment.app.DialogFragment;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.domain.CustomFeature;
import io.github.arhor.dnd.companion.domain.CustomManager;
import io.github.arhor.dnd.companion.ui.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public class CustomAlertDialog extends DialogFragment {
    public boolean creation = false;
    public CustomFeature.CustomFeatureDialog customFeatureDialog;
    public CustomManager customManager;
    public TextView replace_invocation_textView;

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        String str;
        String str2;
        String str3;
        AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(getActivity(), R.style.CharacterDialog));
        View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.creation_wizard_warlock_replace_invocation_dialog, null);
        builder.setView(viewInflate);
        MainActivity mainActivity = (MainActivity) getActivity();
        CustomFeature.CustomFeatureDialog customFeatureDialog = this.customFeatureDialog;
        if (customFeatureDialog == null) {
            str = "";
            str2 = "";
            str3 = str2;
        } else {
            str = customFeatureDialog.text;
            str2 = this.customFeatureDialog.acceptText;
            str3 = this.customFeatureDialog.declineText;
        }
        TextView textView = viewInflate.findViewById(R.id.replace_invocation_textView);
        this.replace_invocation_textView = textView;
        mainActivity.setTextStyle(textView, 1);
        this.replace_invocation_textView.setText(str);
        builder.setPositiveButton(str2, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomAlertDialog.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                CustomAlertDialog.this.acceptDialog();
            }
        });
        builder.setNegativeButton(str3, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomAlertDialog.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                CustomAlertDialog.this.cancelDialog();
            }
        });
        if (this.creation) {
            builder.setNeutralButton(R.string.alert_dialog_back, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomAlertDialog.3
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    CustomAlertDialog.this.cancelDialog();
                }
            });
        }
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setCancelable(false);
        alertDialogCreate.setCanceledOnTouchOutside(false);
        setCancelable(false);
        return alertDialogCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void acceptDialog() {
        CustomFeature.CustomFeatureDialog customFeatureDialog;
        CustomManager customManager = this.customManager;
        if (customManager == null || (customFeatureDialog = this.customFeatureDialog) == null) {
            return;
        }
        customManager.applyCustomAlertDialogChoice(customFeatureDialog, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelDialog() {
        CustomFeature.CustomFeatureDialog customFeatureDialog;
        CustomManager customManager = this.customManager;
        if (customManager == null || (customFeatureDialog = this.customFeatureDialog) == null) {
            return;
        }
        customManager.applyCustomAlertDialogChoice(customFeatureDialog, false);
    }

    private void backDialog() {
        CustomManager customManager = this.customManager;
        if (customManager != null) {
            customManager.goBackToLastCreationStep();
        }
    }
}
