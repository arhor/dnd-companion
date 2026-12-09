package io.github.arhor.dnd.companion.ui.custom;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.fragment.app.DialogFragment;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.domain.CustomManager;

/* JADX INFO: loaded from: classes.dex */
public class CustomImportDialog extends DialogFragment {
    public boolean useDrive = false;
    public Button apply;
    public Button cancel;
    public DialogInterface.OnDismissListener dismissListener;
    public RadioButton driveButton;
    public RadioGroup fileGroup;
    public RadioButton linkButton;
    public CustomManager manager;
    public TextView text;
    public EditText url;
    public boolean applyWasPressed = false;

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(getActivity(), R.style.CharacterDialog));
        View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.custom_import_dialog, null);
        builder.setView(viewInflate);
        this.text = viewInflate.findViewById(R.id.text_textView);
        this.url = viewInflate.findViewById(R.id.url_editText);
        this.fileGroup = viewInflate.findViewById(R.id.file_source_radioGroup);
        this.linkButton = viewInflate.findViewById(R.id.url_button);
        this.driveButton = viewInflate.findViewById(R.id.drive_button);
        this.apply = viewInflate.findViewById(R.id.apply_button);
        this.cancel = viewInflate.findViewById(R.id.cancel_button);
        this.linkButton.setChecked(true);
        this.fileGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomImportDialog.1
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public void onCheckedChanged(RadioGroup radioGroup, int i) {
                CustomImportDialog.this.url.setEnabled(i == CustomImportDialog.this.linkButton.getId());
            }
        });
        this.apply.setOnClickListener(new View.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomImportDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CustomImportDialog.this.hideKeyboard();
                if (CustomImportDialog.this.manager != null) {
                    CustomImportDialog.this.manager.downloadURL = CustomImportDialog.this.url.getText().toString();
                }
                CustomImportDialog.this.applyWasPressed = true;
                CustomImportDialog.this.dismiss();
            }
        });
        this.cancel.setOnClickListener(new View.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomImportDialog.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CustomImportDialog.this.hideKeyboard();
                CustomImportDialog.this.dismiss();
            }
        });
        return builder.create();
    }

    public void setText(String str) {
        this.text.setText(str);
    }

    @Override
    // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        hideKeyboard();
        super.onDismiss(dialogInterface);
        this.useDrive = this.driveButton.isChecked();
        DialogInterface.OnDismissListener onDismissListener = this.dismissListener;
        if (onDismissListener == null || !this.applyWasPressed) {
            return;
        }
        onDismissListener.onDismiss(dialogInterface);
    }

    public void hideKeyboard() {
        View currentFocus = getActivity().getCurrentFocus();
        if (currentFocus != null) {
            ((InputMethodManager) getActivity().getSystemService("input_method")).hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
    }
}
