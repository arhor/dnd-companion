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

public class SetLevelDialog extends DialogFragment {
    TextView label_textView;
    String levelChange;
    private final TextWatcher levelChangeListener = new TextWatcher() {
        @Override
        public void afterTextChanged(Editable editable) {
        }

        @Override
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            try {
                SetLevelDialog.this.levelChange = charSequence.toString();
            } catch (NumberFormatException unused) {
                SetLevelDialog.this.levelChange = "Level";
            }
        }
    };
    EditText level_change_text;

    @NonNull
    @Override
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(getActivity(), R.style.CharacterDialog));
        View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.set_level_dialog, null);
        builder.setView(viewInflate);
        MainActivity mainActivity = (MainActivity) getActivity();
        this.level_change_text = viewInflate.findViewById(R.id.level_edittext);
        TextView textView = viewInflate.findViewById(R.id.level_label_textView);
        this.label_textView = textView;
        mainActivity.setTextStyle(textView, 0);
        mainActivity.setTextStyle(this.level_change_text, 0);
        String note = mainActivity.currentCharacter().noteList.getNote(16);
        this.levelChange = note;
        if (note.equals("Level")) {
            this.levelChange = "";
        }
        this.level_change_text.setText(this.levelChange);
        this.level_change_text.addTextChangedListener(this.levelChangeListener);
        builder.setPositiveButton(R.string.alert_dialog_ok, (dialogInterface, i) -> SetLevelDialog.this.setLevel());
        return builder.create();
    }

    public void setLevel() {
        MainActivity mainActivity = (MainActivity) getActivity();
        if (!mainActivity.currentCharacter().noteList.getNote(16).equals(this.levelChange)) {
            mainActivity.currentCharacter().noteList.setNote(16, this.levelChange);
        }
        mainActivity.updateDefenseFragment(true);
    }
}
