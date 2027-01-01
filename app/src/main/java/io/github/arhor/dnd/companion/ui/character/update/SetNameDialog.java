package io.github.arhor.dnd.companion.ui.character.update;

import android.app.AlertDialog;
import android.app.Dialog;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.ui.MainActivity;

public class SetNameDialog extends DialogFragment {
    TextView label_textView;
    String nameChange;
    private final TextWatcher nameChangeListener = new TextWatcher() {
        @Override
        public void afterTextChanged(Editable editable) {
        }

        @Override
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            try {
                SetNameDialog.this.nameChange = charSequence.toString();
            } catch (NumberFormatException unused) {
                SetNameDialog.this.nameChange = "Name";
            }
        }
    };
    EditText name_change_text;

    @NonNull
    @Override
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(getActivity(), R.style.CharacterDialog));
        View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.set_name_dialog, null);
        builder.setView(viewInflate);
        MainActivity mainActivity = (MainActivity) getActivity();
        this.name_change_text = viewInflate.findViewById(R.id.name_edittext);
        TextView textView = viewInflate.findViewById(R.id.name_label_textView);
        this.label_textView = textView;
        mainActivity.setTextStyle(textView, 0);
        mainActivity.setTextStyle(this.name_change_text, 0);
        String note = mainActivity.currentCharacter().noteList.getNote(15);
        this.nameChange = note;
        if (note.equals("Name")) {
            this.nameChange = "";
        }
        this.name_change_text.setText(this.nameChange);
        this.name_change_text.addTextChangedListener(this.nameChangeListener);
        this.name_change_text.requestFocus();
        builder.setPositiveButton(R.string.alert_dialog_ok, (dialogInterface, i) -> SetNameDialog.this.setName());
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.getWindow().setSoftInputMode(4);
        return alertDialogCreate;
    }

    public void setName() {
        MainActivity mainActivity = (MainActivity) getActivity();
        if (!mainActivity.currentCharacter().noteList.getNote(15).equals(this.nameChange)) {
            mainActivity.currentCharacter().noteList.setNote(15, this.nameChange);
        }
        mainActivity.updateDefenseFragment(true);
    }
}
