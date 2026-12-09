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
public class SetLevelDialog extends DialogFragment {
    TextView label_textView;
    String levelChange;
    private TextWatcher levelChangeListener = new TextWatcher() { // from class: io.github.arhor.dnd.companion.ui.SetLevelDialog.2
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            try {
                SetLevelDialog.this.levelChange = charSequence.toString();
            } catch (NumberFormatException unused) {
                SetLevelDialog.this.levelChange = "Level";
            }
        }
    };
    EditText level_change_text;

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(getActivity(), R.style.CharacterDialog));
        View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.set_level_dialog, (ViewGroup) null);
        builder.setView(viewInflate);
        MainActivity mainActivity = (MainActivity) getActivity();
        this.level_change_text = (EditText) viewInflate.findViewById(R.id.level_edittext);
        TextView textView = (TextView) viewInflate.findViewById(R.id.level_label_textView);
        this.label_textView = textView;
        mainActivity.setTextStyle(textView, 0);
        mainActivity.setTextStyle(this.level_change_text, 0);
        String note = mainActivity.allData.noteList.getNote(16);
        this.levelChange = note;
        if (note.equals("Level")) {
            this.levelChange = "";
        }
        this.level_change_text.setText(this.levelChange);
        this.level_change_text.addTextChangedListener(this.levelChangeListener);
        builder.setPositiveButton(R.string.alert_dialog_ok, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.SetLevelDialog.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                SetLevelDialog.this.setLevel();
            }
        });
        return builder.create();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLevel() {
        MainActivity mainActivity = (MainActivity) getActivity();
        if (!mainActivity.allData.noteList.getNote(16).equals(this.levelChange)) {
            mainActivity.allData.noteList.setNote(16, this.levelChange);
        }
        mainActivity.updateDefenseFragment(true);
    }
}
