package io.github.arhor.dnd.companion.ui.character.update;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.ui.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public class SetNameDialog extends DialogFragment {
    TextView label_textView;
    String nameChange;
    private TextWatcher nameChangeListener = new TextWatcher() { // from class: io.github.arhor.dnd.companion.ui.SetNameDialog.2
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            try {
                SetNameDialog.this.nameChange = charSequence.toString();
            } catch (NumberFormatException unused) {
                SetNameDialog.this.nameChange = "Name";
            }
        }
    };
    EditText name_change_text;

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(getActivity(), R.style.CharacterDialog));
        View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.set_name_dialog, (ViewGroup) null);
        builder.setView(viewInflate);
        MainActivity mainActivity = (MainActivity) getActivity();
        this.name_change_text = (EditText) viewInflate.findViewById(R.id.name_edittext);
        TextView textView = (TextView) viewInflate.findViewById(R.id.name_label_textView);
        this.label_textView = textView;
        mainActivity.setTextStyle(textView, 0);
        mainActivity.setTextStyle(this.name_change_text, 0);
        String note = mainActivity.allData.noteList.getNote(15);
        this.nameChange = note;
        if (note.equals("Name")) {
            this.nameChange = "";
        }
        this.name_change_text.setText(this.nameChange);
        this.name_change_text.addTextChangedListener(this.nameChangeListener);
        this.name_change_text.requestFocus();
        builder.setPositiveButton(R.string.alert_dialog_ok, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.SetNameDialog.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                SetNameDialog.this.setName();
            }
        });
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.getWindow().setSoftInputMode(4);
        return alertDialogCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setName() {
        MainActivity mainActivity = (MainActivity) getActivity();
        if (!mainActivity.allData.noteList.getNote(15).equals(this.nameChange)) {
            mainActivity.allData.noteList.setNote(15, this.nameChange);
        }
        mainActivity.updateDefenseFragment(true);
    }
}
