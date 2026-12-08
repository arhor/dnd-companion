package io.github.arhor.dnd.companion.ui.custom;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.method.ScrollingMovementMethod;
import android.util.Log;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.core.internal.view.SupportMenu;
import androidx.fragment.app.DialogFragment;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.domain.CustomFeature;
import io.github.arhor.dnd.companion.domain.CustomManager;
import io.github.arhor.dnd.companion.ui.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public class CustomMenuDialog extends DialogFragment {
    private final View.OnTouchListener menuTouchListener = new View.OnTouchListener() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomMenuDialog.5
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int id = view.getId() - CustomMenuDialog.this.baseID;
            if (CustomMenuDialog.this.entryList.size() <= id) {
                return false;
            }
            CustomMenuDialog.this.entry_info_textView.setText(CustomMenuDialog.this.entryList.get(id).previewText.getString(CustomMenuDialog.this.customManager));
            return false;
        }
    };
    private final CompoundButton.OnCheckedChangeListener menuCheckedChangeListener = new CompoundButton.OnCheckedChangeListener() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomMenuDialog.6
        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            compoundButton.getId();
            int i = CustomMenuDialog.this.baseID;
            if (z) {
                CustomMenuDialog.this.chosenEntries++;
                if (CustomMenuDialog.this.chosenEntries == CustomMenuDialog.this.totalSelections) {
                    for (int i2 = 0; i2 < CustomMenuDialog.this.checkBoxList.size(); i2++) {
                        if (!CustomMenuDialog.this.checkBoxList.get(i2).isChecked() && CustomMenuDialog.this.checkBoxList.get(i2).isEnabled()) {
                            CustomMenuDialog.this.checkBoxList.get(i2).setEnabled(false);
                        }
                    }
                }
                if (CustomMenuDialog.this.replacementCheckBoxList.contains(compoundButton)) {
                    if (CustomMenuDialog.this.replacementsChanged == CustomMenuDialog.this.replacements) {
                        for (int i3 = 0; i3 < CustomMenuDialog.this.replacementCheckBoxList.size(); i3++) {
                            if (CustomMenuDialog.this.replacementCheckBoxList.get(i3).isChecked() && !CustomMenuDialog.this.replacementCheckBoxList.get(i3).isEnabled()) {
                                CustomMenuDialog.this.replacementCheckBoxList.get(i3).setEnabled(true);
                            }
                        }
                    }
                    CustomMenuDialog.this.replacementsChanged--;
                    return;
                }
                return;
            }
            if (CustomMenuDialog.this.chosenEntries == CustomMenuDialog.this.totalSelections) {
                for (int i4 = 0; i4 < CustomMenuDialog.this.checkBoxList.size(); i4++) {
                    if (!CustomMenuDialog.this.checkBoxList.get(i4).isChecked() && !CustomMenuDialog.this.checkBoxList.get(i4).isEnabled() && !CustomMenuDialog.this.notEligible.contains(CustomMenuDialog.this.checkBoxList.get(i4))) {
                        CustomMenuDialog.this.checkBoxList.get(i4).setEnabled(true);
                    }
                }
            }
            CustomMenuDialog.this.chosenEntries--;
            if (CustomMenuDialog.this.replacementCheckBoxList.contains(compoundButton)) {
                CustomMenuDialog.this.replacementsChanged++;
                if (CustomMenuDialog.this.replacementsChanged == CustomMenuDialog.this.replacements) {
                    for (int i5 = 0; i5 < CustomMenuDialog.this.replacementCheckBoxList.size(); i5++) {
                        if (CustomMenuDialog.this.replacementCheckBoxList.get(i5).isChecked() && CustomMenuDialog.this.replacementCheckBoxList.get(i5).isEnabled()) {
                            CustomMenuDialog.this.replacementCheckBoxList.get(i5).setEnabled(false);
                        }
                    }
                }
            }
        }
    };
    public CustomManager customManager;
    public List<CustomFeature.CustomMenuEntry> entryList;
    public TextView entry_info_textView;
    public CustomFeature.CustomMenu menuData;
    public LinearLayout menu_layout;
    public RadioGroup menu_radioGroup;
    public TextView menu_title_textView;
    public int baseID = 5251;
    public List<CheckBox> checkBoxList = new ArrayList<>();
    public List<CheckBox> replacementCheckBoxList = new ArrayList<>();
    public List<CheckBox> notEligible = new ArrayList<>();
    public List<String> previousSelections = new ArrayList<>();
    public int chosenEntries = 0;
    public int totalSelections = 1;
    public int replacements = 0;
    public int replacementsChanged = 0;
    public boolean singleSelectionMode = false;
    public List<String> preselected = null;
    public List<String> prereplaced = null;
    public RadioGroup.OnCheckedChangeListener menuRadioChangeListener = new RadioGroup.OnCheckedChangeListener() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomMenuDialog.7
        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            int i2 = i - CustomMenuDialog.this.baseID;
            if (CustomMenuDialog.this.entryList.size() > i2) {
                CustomMenuDialog.this.entry_info_textView.setText(CustomMenuDialog.this.entryList.get(i2).previewText.getString(CustomMenuDialog.this.customManager));
            }
        }
    };

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        String str;
        AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(getActivity(), R.style.CharacterDialog));
        View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.custom_menu_dialog, null);
        builder.setView(viewInflate);
        MainActivity mainActivity = (MainActivity) getActivity();
        this.entry_info_textView = viewInflate.findViewById(R.id.entry_info_textView);
        this.menu_layout = viewInflate.findViewById(R.id.menu_layout);
        this.menu_radioGroup = viewInflate.findViewById(R.id.menu_radio_group);
        this.entry_info_textView.setMovementMethod(new ScrollingMovementMethod());
        this.entryList = new ArrayList();
        int iApplyDimension = (int) TypedValue.applyDimension(1, 26.0f, getResources().getDisplayMetrics());
        CustomFeature.CustomMenu customMenu = this.menuData;
        if (customMenu == null || this.customManager == null) {
            str = "";
        } else {
            this.singleSelectionMode = customMenu.singleSelection;
            for (int i = 0; i < this.menuData.storeString.size(); i++) {
                this.menuData.storeString.get(i).performFeatureChange(this.customManager);
            }
            if (this.menuData.sharedClassFeatureMenu) {
                this.totalSelections = this.customManager.getMenuSelectionCount(this.menuData.selections);
                this.replacements = this.customManager.getMenuReplacementCount(this.menuData.replacements);
            } else {
                this.totalSelections = this.menuData.selections;
                this.replacements = this.menuData.replacements;
            }
            str = this.menuData.text;
            if (this.menuData.hidePreviewText) {
                this.entry_info_textView.setVisibility(8);
            }
            if (!this.menuData.name.isEmpty() && this.customManager.getCharacter().customData.menuSelections.containsKey(this.menuData.name.toLowerCase())) {
                this.previousSelections = this.customManager.getCharacter().customData.menuSelections.get(this.menuData.name.toLowerCase());
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            this.entryList.addAll(this.menuData.entries);
            Log.i("CUSTOM JSON", "Entry Check");
            List<CustomFeature.CustomMenuEntry> menuEntryListForMenu = this.customManager.getMenuEntryListForMenu(this.menuData.name);
            Log.i("CUSTOM JSON", "Entry Count: " + menuEntryListForMenu.size());
            mergeEntryLists(menuEntryListForMenu);
            if (this.singleSelectionMode) {
                this.menu_layout.setVisibility(8);
                this.menu_radioGroup.setVisibility(0);
                int i2 = this.baseID;
                for (int i3 = 0; i3 < this.entryList.size(); i3++) {
                    RadioButton radioButton = new RadioButton(viewInflate.getContext());
                    radioButton.setId(this.baseID + i3);
                    radioButton.setText(this.entryList.get(i3).getName());
                    radioButton.setHeight(iApplyDimension);
                    mainActivity.setTextStyle(radioButton, 0);
                    this.menu_radioGroup.addView(radioButton);
                    List<String> list = this.preselected;
                    if (list != null && list.contains(this.entryList.get(i3).name)) {
                        i2 = this.baseID + i3;
                    }
                }
                if (!this.menuData.hidePreviewText) {
                    this.menu_radioGroup.setOnCheckedChangeListener(this.menuRadioChangeListener);
                }
                this.menu_radioGroup.check(i2);
            } else {
                for (int i4 = 0; i4 < this.entryList.size(); i4++) {
                    CheckBox checkBox = new CheckBox(viewInflate.getContext());
                    checkBox.setId(this.baseID + i4);
                    checkBox.setText(this.entryList.get(i4).getName());
                    checkBox.setHeight(iApplyDimension);
                    if (this.previousSelections.size() > 0) {
                        if (this.previousSelections.contains(this.entryList.get(i4).name)) {
                            checkBox.setChecked(true);
                            this.replacementCheckBoxList.add(checkBox);
                            checkBox.setTextColor(-16776961);
                            if (this.replacements <= 0) {
                                checkBox.setEnabled(false);
                            } else {
                                List<String> list2 = this.prereplaced;
                                if (list2 != null && list2.contains(this.entryList.get(i4).name)) {
                                    arrayList2.add(checkBox);
                                }
                            }
                        } else if (this.totalSelections == 0) {
                            checkBox.setEnabled(false);
                        }
                    }
                    List<String> list3 = this.preselected;
                    if (list3 != null && list3.contains(this.entryList.get(i4).name) && checkBox.isEnabled() && !checkBox.isChecked() && !arrayList2.contains(checkBox)) {
                        arrayList.add(checkBox);
                    }
                    checkBox.setOnCheckedChangeListener(this.menuCheckedChangeListener);
                    if (!this.menuData.hidePreviewText) {
                        checkBox.setOnTouchListener(this.menuTouchListener);
                    }
                    mainActivity.setTextStyle(checkBox, 0);
                    this.checkBoxList.add(checkBox);
                    if (this.entryList.get(i4).prerequisites.areConditionsMet(this.customManager)) {
                        this.menu_layout.addView(checkBox);
                    } else if (!this.entryList.get(i4).hideIfNotEligible) {
                        checkBox.setEnabled(false);
                        checkBox.setTextColor(SupportMenu.CATEGORY_MASK);
                        this.notEligible.add(checkBox);
                        this.menu_layout.addView(checkBox);
                    }
                }
            }
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                ((CheckBox) arrayList2.get(i5)).setChecked(false);
            }
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                ((CheckBox) arrayList.get(i6)).setChecked(true);
            }
        }
        if (!this.singleSelectionMode) {
            String str2 = this.totalSelections > 0 ? "Select " + this.totalSelections : "";
            if (this.replacements > 0) {
                if (str2.length() > 0) {
                    str2 = str2 + " ";
                }
                str2 = str2 + "(Replace " + this.replacements + ")";
            }
            if (str2.length() > 0) {
                str = str + "\n" + str2;
            }
        }
        TextView textView = viewInflate.findViewById(R.id.menu_title_textView);
        this.menu_title_textView = textView;
        textView.setText(str);
        mainActivity.setTextStyle(this.menu_title_textView, 1);
        mainActivity.setTextStyle(this.entry_info_textView, 0);
        if (this.preselected != null) {
            builder.setPositiveButton(R.string.alert_dialog_next, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomMenuDialog.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i7) {
                    CustomMenuDialog.this.menuFinished();
                }
            });
            builder.setNegativeButton(R.string.alert_dialog_back, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomMenuDialog.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i7) {
                    CustomMenuDialog.this.goBack();
                }
            });
        } else {
            builder.setPositiveButton(R.string.alert_dialog_ok, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomMenuDialog.3
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i7) {
                    CustomMenuDialog.this.menuFinished();
                }
            });
        }
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setCancelable(false);
        alertDialogCreate.setCanceledOnTouchOutside(false);
        setCancelable(false);
        return alertDialogCreate;
    }

    private void mergeEntryLists(List<CustomFeature.CustomMenuEntry> list) {
        if (this.entryList == null || list == null) {
            return;
        }
        for (CustomFeature.CustomMenuEntry customMenuEntry : list) {
            if (this.entryList.contains(customMenuEntry)) {
                List<CustomFeature.CustomMenuEntry> list2 = this.entryList;
                list2.set(list2.indexOf(customMenuEntry), customMenuEntry);
            } else {
                this.entryList.add(customMenuEntry);
            }
        }
        Collections.sort(this.entryList, new Comparator<CustomFeature.CustomMenuEntry>() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomMenuDialog.4
            @Override // java.util.Comparator
            public int compare(CustomFeature.CustomMenuEntry customMenuEntry2, CustomFeature.CustomMenuEntry customMenuEntry3) {
                return customMenuEntry2.getName().compareToIgnoreCase(customMenuEntry3.getName());
            }
        });
    }

    private List<String> getSelections() {
        ArrayList arrayList = new ArrayList();
        if (this.menuData != null) {
            if (this.singleSelectionMode) {
                int checkedRadioButtonId = this.menu_radioGroup.getCheckedRadioButtonId() - this.baseID;
                if (checkedRadioButtonId >= 0 && checkedRadioButtonId < this.entryList.size()) {
                    arrayList.add(this.entryList.get(checkedRadioButtonId).name);
                    return arrayList;
                }
            } else {
                for (int size = this.checkBoxList.size() - 1; size >= 0; size--) {
                    if (this.checkBoxList.get(size).isChecked() && !this.replacementCheckBoxList.contains(this.checkBoxList.get(size))) {
                        arrayList.add(this.entryList.get(size).name);
                    }
                }
            }
        }
        return arrayList;
    }

    private List<String> getReplaced() {
        ArrayList arrayList = new ArrayList();
        if (this.menuData != null && this.replacementsChanged > 0) {
            for (int i = 0; i < this.replacementCheckBoxList.size(); i++) {
                if (!this.replacementCheckBoxList.get(i).isChecked()) {
                    arrayList.add(this.entryList.get(this.replacementCheckBoxList.get(i).getId() - this.baseID).name);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void menuFinished() {
        if (this.customManager == null || this.menuData == null) {
            return;
        }
        this.customManager.applyCustomMenuSelections(this.menuData, getSelections(), getReplaced());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void goBack() {
        if (this.customManager != null) {
            this.customManager.creationManager.addMenuSelections(this.menuData.name, getSelections(), getReplaced(), true);
            this.customManager.goBackToLastCreationStep();
        }
    }
}
