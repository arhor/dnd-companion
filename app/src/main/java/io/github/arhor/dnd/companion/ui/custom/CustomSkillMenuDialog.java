package io.github.arhor.dnd.companion.ui.custom;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.method.ScrollingMovementMethod;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.fragment.app.DialogFragment;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.domain.CustomFeature;
import io.github.arhor.dnd.companion.domain.CustomManager;
import io.github.arhor.dnd.companion.ui.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public class CustomSkillMenuDialog extends DialogFragment {
    public static String[] skillNames = {"Athletics", "Acrobatics", "Sleight of Hand", "Stealth", "Arcana", "History", "Investigation", "Nature", "Religion", "Animal Handling", "Insight", "Medicine", "Perception", "Survival", "Deception", "Intimidation", "Performance", "Persuasion"};
    private final CompoundButton.OnCheckedChangeListener menuCheckedChangeListener = new CompoundButton.OnCheckedChangeListener() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomSkillMenuDialog.5
        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            compoundButton.getId();
            int i = CustomSkillMenuDialog.this.baseID;
            if (z) {
                CustomSkillMenuDialog.this.chosenEntries++;
                if (CustomSkillMenuDialog.this.chosenEntries == CustomSkillMenuDialog.this.totalSelections) {
                    for (int i2 = 0; i2 < CustomSkillMenuDialog.this.checkBoxList.size(); i2++) {
                        if (!CustomSkillMenuDialog.this.checkBoxList.get(i2).isChecked() && CustomSkillMenuDialog.this.checkBoxList.get(i2).isEnabled()) {
                            CustomSkillMenuDialog.this.checkBoxList.get(i2).setEnabled(false);
                        }
                    }
                    return;
                }
                return;
            }
            if (CustomSkillMenuDialog.this.chosenEntries == CustomSkillMenuDialog.this.totalSelections) {
                for (int i3 = 0; i3 < CustomSkillMenuDialog.this.checkBoxList.size(); i3++) {
                    if (!CustomSkillMenuDialog.this.checkBoxList.get(i3).isChecked() && !CustomSkillMenuDialog.this.checkBoxList.get(i3).isEnabled()) {
                        CustomSkillMenuDialog.this.checkBoxList.get(i3).setEnabled(true);
                    }
                }
            }
            CustomSkillMenuDialog.this.chosenEntries--;
        }
    };
    public List<String> alphabeticalSkillList;
    public CustomManager customManager;
    public TextView entry_info_textView;
    public CustomFeature.CustomSkillMenu menuData;
    public LinearLayout menu_layout;
    public TextView menu_title_textView;
    public List<String> skillList;
    public int baseID = 8849;
    public List<CheckBox> checkBoxList = new ArrayList<>();
    public List<String> availableSkills = new ArrayList<>();
    public List<String> previousSelections = new ArrayList<>();
    public int chosenEntries = 0;
    public int totalSelections = 1;
    public List<String> preselected = null;

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(getActivity(), R.style.CharacterDialog));
        View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.custom_menu_dialog, null);
        builder.setView(viewInflate);
        MainActivity mainActivity = (MainActivity) getActivity();
        this.entry_info_textView = viewInflate.findViewById(R.id.entry_info_textView);
        this.menu_layout = viewInflate.findViewById(R.id.menu_layout);
        this.entry_info_textView.setMovementMethod(new ScrollingMovementMethod());
        int iApplyDimension = (int) TypedValue.applyDimension(1, 26.0f, getResources().getDisplayMetrics());
        CustomFeature.CustomSkillMenu customSkillMenu = this.menuData;
        if (customSkillMenu != null && this.customManager != null) {
            this.totalSelections = customSkillMenu.selections.getIntValue(this.customManager);
            this.entry_info_textView.setVisibility(8);
            this.previousSelections = this.customManager.getCharacter().skillInfo.getListOfProficientSkills();
            for (int i = 0; i < this.menuData.skills.size(); i++) {
                this.availableSkills.add(this.menuData.skills.get(i).toLowerCase());
            }
            this.skillList = new ArrayList<>(Arrays.asList(skillNames));
            ArrayList<String> arrayList = new ArrayList<>(Arrays.asList(skillNames));
            this.alphabeticalSkillList = arrayList;
            Collections.sort(arrayList);
            ArrayList<CheckBox> arrayList2 = new ArrayList<>();
            for (int i2 = 0; i2 < this.alphabeticalSkillList.size(); i2++) {
                CheckBox checkBox = new CheckBox(viewInflate.getContext());
                checkBox.setId(this.baseID + this.skillList.indexOf(this.alphabeticalSkillList.get(i2)));
                checkBox.setText(this.alphabeticalSkillList.get(i2));
                checkBox.setHeight(iApplyDimension);
                if (this.previousSelections.size() > 0 && this.previousSelections.contains(this.alphabeticalSkillList.get(i2).toLowerCase())) {
                    checkBox.setChecked(true);
                    checkBox.setEnabled(false);
                }
                checkBox.setOnCheckedChangeListener(this.menuCheckedChangeListener);
                mainActivity.setTextStyle(checkBox, 0);
                this.checkBoxList.add(checkBox);
                if (this.availableSkills.contains(this.alphabeticalSkillList.get(i2).toLowerCase())) {
                    this.menu_layout.addView(checkBox);
                    List<String> list = this.preselected;
                    if (list != null && list.contains(this.alphabeticalSkillList.get(i2).toLowerCase()) && checkBox.isEnabled() && !checkBox.isChecked()) {
                        arrayList2.add(checkBox);
                    }
                } else if (checkBox.isChecked() && !checkBox.isEnabled()) {
                    this.menu_layout.addView(checkBox);
                    checkBox.setTextColor(-16776961);
                }
            }
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                arrayList2.get(i3).setChecked(true);
            }
        }
        TextView textView = viewInflate.findViewById(R.id.menu_title_textView);
        this.menu_title_textView = textView;
        textView.setText("Select " + this.totalSelections + " Skills");
        mainActivity.setTextStyle(this.menu_title_textView, 1);
        mainActivity.setTextStyle(this.entry_info_textView, 0);
        builder.setPositiveButton(R.string.alert_dialog_ok, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomSkillMenuDialog.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i4) {
                CustomSkillMenuDialog.this.menuFinished();
            }
        });
        if (this.preselected != null) {
            builder.setPositiveButton(R.string.alert_dialog_next, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomSkillMenuDialog.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i4) {
                    CustomSkillMenuDialog.this.menuFinished();
                }
            });
            builder.setNegativeButton(R.string.alert_dialog_back, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomSkillMenuDialog.3
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i4) {
                    CustomSkillMenuDialog.this.goBack();
                }
            });
        } else {
            builder.setPositiveButton(R.string.alert_dialog_ok, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomSkillMenuDialog.4
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i4) {
                    CustomSkillMenuDialog.this.menuFinished();
                }
            });
        }
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setCancelable(false);
        alertDialogCreate.setCanceledOnTouchOutside(false);
        setCancelable(false);
        return alertDialogCreate;
    }

    private List<String> getSelections() {
        ArrayList arrayList = new ArrayList();
        if (this.customManager != null && this.menuData != null) {
            for (int i = 0; i < this.checkBoxList.size(); i++) {
                if (this.checkBoxList.get(i).isChecked() && this.checkBoxList.get(i).isEnabled()) {
                    arrayList.add(this.checkBoxList.get(i).getText().toString().toLowerCase());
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
        this.customManager.applyCustomSkillMenuSelections(this.menuData, getSelections());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void goBack() {
        if (this.customManager != null) {
            this.customManager.creationManager.addSkillMenuSelections(getSelections(), true);
            this.customManager.goBackToLastCreationStep();
        }
    }
}
