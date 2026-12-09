package io.github.arhor.dnd.companion.ui.character.update;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.ui.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public class RestDialog extends DialogFragment {
    RadioButton long_radioButton;
    RadioGroup rest_radioGroup;
    TextView rest_title_textView;
    RadioButton short_radioButton;

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelDialog() {
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(getActivity(), R.style.CharacterDialog));
        View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.rest_dialog, (ViewGroup) null);
        builder.setView(viewInflate);
        MainActivity mainActivity = (MainActivity) getActivity();
        this.rest_title_textView = (TextView) viewInflate.findViewById(R.id.rest_title_textView);
        this.rest_radioGroup = (RadioGroup) viewInflate.findViewById(R.id.rest_radioGroup);
        this.short_radioButton = (RadioButton) viewInflate.findViewById(R.id.short_rest_radioButton);
        this.long_radioButton = (RadioButton) viewInflate.findViewById(R.id.long_rest_radioButton);
        mainActivity.setTextStyle(this.rest_title_textView, 1);
        mainActivity.setTextStyle(this.short_radioButton, 0);
        mainActivity.setTextStyle(this.long_radioButton, 0);
        this.rest_radioGroup.check(this.short_radioButton.getId());
        builder.setPositiveButton(R.string.alert_dialog_apply, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.RestDialog.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                RestDialog.this.applyRest();
            }
        });
        builder.setNegativeButton(R.string.alert_dialog_cancel, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.RestDialog.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                RestDialog.this.cancelDialog();
            }
        });
        return builder.create();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void applyRest() {
        ((MainActivity) getActivity()).applyRest(this.rest_radioGroup.getCheckedRadioButtonId() == this.long_radioButton.getId());
    }
}
