package io.github.arhor.dnd.companion.ui.custom;


import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.method.ScrollingMovementMethod;
import android.util.Log;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.fragment.app.DialogFragment;

import java.util.List;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.domain.CustomArchetype;
import io.github.arhor.dnd.companion.domain.CustomClass;
import io.github.arhor.dnd.companion.domain.CustomManager;
import io.github.arhor.dnd.companion.ui.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public class CustomArchetypeMenuDialog extends DialogFragment {
    public List<CustomArchetype> archetypeList;
    public String className;
    public CustomManager customManager;
    public TextView entry_info_textView;
    public LinearLayout menu_layout;
    public RadioGroup menu_radioGroup;
    public TextView menu_title_textView;
    public int baseID = 2227;
    public CustomArchetype preselected = null;
    public RadioGroup.OnCheckedChangeListener menuChangeListener = new RadioGroup.OnCheckedChangeListener() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomArchetypeMenuDialog.4
        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            Log.i("Click", "" + i);
            int i2 = i - CustomArchetypeMenuDialog.this.baseID;
            if (CustomArchetypeMenuDialog.this.archetypeList != null && CustomArchetypeMenuDialog.this.archetypeList.size() > i2) {
                CustomArchetypeMenuDialog.this.entry_info_textView.setText(CustomArchetypeMenuDialog.this.archetypeList.get(i2).previewText);
            } else if (CustomArchetypeMenuDialog.this.archetypeList == null) {
                Log.i("Click", "NULL");
            } else {
                Log.i("Click", "size " + CustomArchetypeMenuDialog.this.archetypeList.size());
            }
        }
    };

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        CustomManager customManager;
        AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(getActivity(), R.style.CharacterDialog));
        View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.custom_menu_dialog, null);
        builder.setView(viewInflate);
        MainActivity mainActivity = (MainActivity) getActivity();
        this.entry_info_textView = viewInflate.findViewById(R.id.entry_info_textView);
        this.menu_layout = viewInflate.findViewById(R.id.menu_layout);
        this.menu_radioGroup = viewInflate.findViewById(R.id.menu_radio_group);
        this.entry_info_textView.setMovementMethod(new ScrollingMovementMethod());
        this.menu_layout.setVisibility(8);
        this.menu_radioGroup.setVisibility(0);
        int i = this.baseID;
        int iApplyDimension = (int) TypedValue.applyDimension(1, 26.0f, getResources().getDisplayMetrics());
        String str = this.className;
        String str2 = "";
        if (str != null && !str.isEmpty() && (customManager = this.customManager) != null) {
            CustomClass customClassByName = customManager.getCustomClassByName(this.className);
            str2 = customClassByName != null ? customClassByName.getName() + " " : "";
            this.archetypeList = this.customManager.getListOfArchetypesForClass(this.className);
            for (int i2 = 0; i2 < this.archetypeList.size(); i2++) {
                RadioButton radioButton = new RadioButton(viewInflate.getContext());
                radioButton.setId(this.baseID + i2);
                radioButton.setText(this.archetypeList.get(i2).getName());
                radioButton.setHeight(iApplyDimension);
                mainActivity.setTextStyle(radioButton, 0);
                this.menu_radioGroup.addView(radioButton);
                CustomArchetype customArchetype = this.preselected;
                if (customArchetype != null && customArchetype.name.equalsIgnoreCase(this.archetypeList.get(i2).name)) {
                    i = this.baseID + i2;
                }
            }
        }
        this.menu_radioGroup.setOnCheckedChangeListener(this.menuChangeListener);
        this.menu_radioGroup.check(i);
        TextView textView = viewInflate.findViewById(R.id.menu_title_textView);
        this.menu_title_textView = textView;
        textView.setText("Select " + str2 + "Archetype");
        mainActivity.setTextStyle(this.menu_title_textView, 1);
        mainActivity.setTextStyle(this.entry_info_textView, 0);
        CustomManager customManager2 = this.customManager;
        if (customManager2 != null && customManager2.creationManager != null && this.customManager.creationManager.creating) {
            builder.setPositiveButton(R.string.alert_dialog_next, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomArchetypeMenuDialog.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i3) {
                    CustomArchetypeMenuDialog.this.menuFinished();
                }
            });
            builder.setNegativeButton(R.string.alert_dialog_back, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomArchetypeMenuDialog.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i3) {
                    CustomArchetypeMenuDialog.this.goBack();
                }
            });
        } else {
            builder.setPositiveButton(R.string.alert_dialog_ok, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomArchetypeMenuDialog.3
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i3) {
                    CustomArchetypeMenuDialog.this.menuFinished();
                }
            });
        }
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setCancelable(false);
        alertDialogCreate.setCanceledOnTouchOutside(false);
        setCancelable(false);
        return alertDialogCreate;
    }

    private CustomArchetype getSelectedArchetype() {
        int checkedRadioButtonId;
        if (this.customManager == null || this.archetypeList == null || (checkedRadioButtonId = this.menu_radioGroup.getCheckedRadioButtonId() - this.baseID) < 0 || checkedRadioButtonId >= this.archetypeList.size()) {
            return null;
        }
        return this.archetypeList.get(checkedRadioButtonId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void menuFinished() {
        CustomManager customManager = this.customManager;
        if (customManager != null) {
            customManager.addArchetype(getSelectedArchetype());
            this.customManager.processFeatureStack();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void goBack() {
        String str;
        if (this.customManager != null) {
            if (getSelectedArchetype() == null) {
                str = "";
            } else {
                str = getSelectedArchetype().name;
            }
            this.customManager.creationManager.addArchetypeSelection(str, this.className, true);
            this.customManager.goBackToLastCreationStep();
        }
    }
}
