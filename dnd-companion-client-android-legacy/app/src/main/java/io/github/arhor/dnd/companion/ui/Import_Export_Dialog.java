package io.github.arhor.dnd.companion.ui;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.fragment.app.DialogFragment;

import io.github.arhor.dnd.companion.R;

public class Import_Export_Dialog extends DialogFragment {
    TextView export_info_textView;
    RadioButton export_legacy_radio;
    RadioGroup export_radioGroup;
    TextView export_title_textView;
    RadioButton import_legacy_radio;
    private CompoundButton.OnCheckedChangeListener legacyChangeListener = new CompoundButton.OnCheckedChangeListener() { // from class: io.github.arhor.dnd.companion.ui.Import_Export_Dialog.2
        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (z) {
                Import_Export_Dialog.this.import_legacy_radio.setEnabled(true);
                Import_Export_Dialog.this.export_legacy_radio.setEnabled(true);
                Import_Export_Dialog.this.export_info_textView.setText(Import_Export_Dialog.this.pathInfo);
                return;
            }
            Import_Export_Dialog.this.import_legacy_radio.setEnabled(false);
            Import_Export_Dialog.this.export_legacy_radio.setEnabled(false);
            Import_Export_Dialog.this.export_info_textView.setText("");
        }
    };
    CheckBox legacy_checkBox;
    String pathInfo;

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(getActivity(), R.style.CharacterDialog));
        View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.import_export_dialog, (ViewGroup) null);
        builder.setView(viewInflate);
        MainActivity mainActivity = (MainActivity) getActivity();
        this.export_title_textView = (TextView) viewInflate.findViewById(R.id.import_export_title_textView);
        this.export_info_textView = (TextView) viewInflate.findViewById(R.id.import_export_info_textView);
        this.export_radioGroup = (RadioGroup) viewInflate.findViewById(R.id.import_export_radioGroup);
        this.export_legacy_radio = (RadioButton) viewInflate.findViewById(R.id.export_database_radioButton);
        this.import_legacy_radio = (RadioButton) viewInflate.findViewById(R.id.import_database_radioButton);
        this.legacy_checkBox = (CheckBox) viewInflate.findViewById(R.id.import_legacy_checkBox);
        this.export_radioGroup.check(this.export_legacy_radio.getId());
        mainActivity.setType(this.export_title_textView, 1);
        mainActivity.setType(this.export_info_textView, 0);
        mainActivity.setType(this.export_legacy_radio, 0);
        mainActivity.setType(this.import_legacy_radio, 0);
        mainActivity.setType(this.legacy_checkBox, 0);
        this.pathInfo = "Database is saved";
        this.export_info_textView.setText("");
        this.legacy_checkBox.setOnCheckedChangeListener(this.legacyChangeListener);
        builder.setNegativeButton(R.string.alert_dialog_apply, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.Import_Export_Dialog.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                Import_Export_Dialog.this.processDB();
            }
        });
        return builder.create();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processDB() {
        MainActivity mainActivity = (MainActivity) getActivity();
        if (mainActivity != null && this.legacy_checkBox.isChecked()) {
            if (this.export_radioGroup.getCheckedRadioButtonId() == this.export_legacy_radio.getId()) {
                mainActivity.exportDatabase();
            } else {
                mainActivity.importConfirm();
            }
        }
    }
}
