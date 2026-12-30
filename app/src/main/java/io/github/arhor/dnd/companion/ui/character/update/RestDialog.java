package io.github.arhor.dnd.companion.ui.character.update;

import android.app.AlertDialog;
import android.app.Dialog;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.ui.MainActivity;

public class RestDialog extends DialogFragment {
    RadioButton long_radioButton;
    RadioGroup rest_radioGroup;
    TextView rest_title_textView;
    RadioButton short_radioButton;

    @Override
    @NonNull
    public Dialog onCreateDialog(Bundle bundle) {
        MainActivity mainActivity = (MainActivity) requireActivity();
        AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(mainActivity, R.style.CharacterDialog));
        View viewInflate = mainActivity.getLayoutInflater().inflate(R.layout.rest_dialog, null);
        builder.setView(viewInflate);
        this.rest_title_textView = viewInflate.findViewById(R.id.rest_title_textView);
        this.rest_radioGroup = viewInflate.findViewById(R.id.rest_radioGroup);
        this.short_radioButton = viewInflate.findViewById(R.id.short_rest_radioButton);
        this.long_radioButton = viewInflate.findViewById(R.id.long_rest_radioButton);
        mainActivity.setTextStyle(this.rest_title_textView, 1);
        mainActivity.setTextStyle(this.short_radioButton, 0);
        mainActivity.setTextStyle(this.long_radioButton, 0);
        this.rest_radioGroup.check(this.short_radioButton.getId());
        builder.setPositiveButton(R.string.alert_dialog_apply, (dialogInterface, i) -> RestDialog.this.applyRest());
        builder.setNegativeButton(R.string.alert_dialog_cancel, (dialogInterface, i) -> {});
        return builder.create();
    }

    public void applyRest() {
        ((MainActivity) requireActivity()).applyRest(this.rest_radioGroup.getCheckedRadioButtonId() == this.long_radioButton.getId());
    }
}
