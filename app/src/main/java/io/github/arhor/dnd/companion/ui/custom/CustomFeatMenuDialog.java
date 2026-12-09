package io.github.arhor.dnd.companion.ui.custom;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.method.ScrollingMovementMethod;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.core.internal.view.SupportMenu;
import androidx.fragment.app.DialogFragment;

import java.util.ArrayList;
import java.util.List;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.domain.CustomManager;
import io.github.arhor.dnd.companion.ui.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public class CustomFeatMenuDialog extends DialogFragment {
    private final View.OnTouchListener menuTouchListener = new View.OnTouchListener() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomFeatMenuDialog.5
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int id = view.getId() - CustomFeatMenuDialog.this.baseID;
            if (CustomFeatMenuDialog.this.customManager == null || CustomFeatMenuDialog.this.customManager.feats.size() <= id) {
                return false;
            }
            CustomFeatMenuDialog.this.entry_info_textView.setText(CustomFeatMenuDialog.this.customManager.feats.get(id).previewText.getString(CustomFeatMenuDialog.this.customManager));
            return false;
        }
    };
    private final CompoundButton.OnCheckedChangeListener menuCheckedChangeListener = new CompoundButton.OnCheckedChangeListener() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomFeatMenuDialog.6
        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (z) {
                CustomFeatMenuDialog.this.chosenEntries++;
                if (CustomFeatMenuDialog.this.chosenEntries == CustomFeatMenuDialog.this.totalSelections) {
                    for (int i = 0; i < CustomFeatMenuDialog.this.checkBoxList.size(); i++) {
                        if (!CustomFeatMenuDialog.this.checkBoxList.get(i).isChecked() && CustomFeatMenuDialog.this.checkBoxList.get(i).isEnabled()) {
                            CustomFeatMenuDialog.this.checkBoxList.get(i).setEnabled(false);
                        }
                    }
                    return;
                }
                return;
            }
            if (CustomFeatMenuDialog.this.chosenEntries == CustomFeatMenuDialog.this.totalSelections) {
                for (int i2 = 0; i2 < CustomFeatMenuDialog.this.checkBoxList.size(); i2++) {
                    if (!CustomFeatMenuDialog.this.checkBoxList.get(i2).isChecked() && !CustomFeatMenuDialog.this.checkBoxList.get(i2).isEnabled() && !CustomFeatMenuDialog.this.notEligible.contains(CustomFeatMenuDialog.this.checkBoxList.get(i2))) {
                        CustomFeatMenuDialog.this.checkBoxList.get(i2).setEnabled(true);
                    }
                }
            }
            CustomFeatMenuDialog.this.chosenEntries--;
        }
    };
    public CustomManager customManager;
    public TextView entry_info_textView;
    public LinearLayout menu_layout;
    public TextView menu_title_textView;
    public int baseID = 9224;
    public List<CheckBox> checkBoxList = new ArrayList();
    public List<CheckBox> replacementCheckBoxList = new ArrayList();
    public List<CheckBox> notEligible = new ArrayList();
    public List<String> previousSelections = new ArrayList();
    public int chosenEntries = 0;
    public int totalSelections = 1;
    public List<String> preselected = null;
    public boolean increaseAbility = false;

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        String str;
        AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(getActivity(), R.style.CharacterDialog));
        View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.custom_menu_dialog, null);
        builder.setView(viewInflate);
        MainActivity mainActivity = (MainActivity) getActivity();
        this.entry_info_textView = viewInflate.findViewById(R.id.entry_info_textView);
        this.menu_layout = viewInflate.findViewById(R.id.menu_layout);
        this.entry_info_textView.setMovementMethod(new ScrollingMovementMethod());
        int iApplyDimension = (int) TypedValue.applyDimension(1, 26.0f, getResources().getDisplayMetrics());
        CustomManager customManager = this.customManager;
        if (customManager == null) {
            str = "";
        } else {
            this.previousSelections = customManager.getCharacter().customData.feats;
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < this.customManager.feats.size(); i++) {
                CheckBox checkBox = new CheckBox(viewInflate.getContext());
                checkBox.setId(this.baseID + i);
                checkBox.setText(this.customManager.feats.get(i).getName());
                checkBox.setHeight(iApplyDimension);
                if (this.previousSelections.size() > 0 && this.previousSelections.contains(this.customManager.feats.get(i).name)) {
                    checkBox.setChecked(true);
                    this.replacementCheckBoxList.add(checkBox);
                    checkBox.setEnabled(false);
                }
                List<String> list = this.preselected;
                if (list != null && list.contains(this.customManager.feats.get(i).name) && checkBox.isEnabled() && !checkBox.isChecked()) {
                    arrayList.add(checkBox);
                }
                checkBox.setOnCheckedChangeListener(this.menuCheckedChangeListener);
                checkBox.setOnTouchListener(this.menuTouchListener);
                mainActivity.setTextStyle(checkBox, 0);
                this.checkBoxList.add(checkBox);
                if (this.customManager.feats.get(i).prerequisites.areConditionsMet(this.customManager)) {
                    this.menu_layout.addView(checkBox);
                } else if (!this.customManager.feats.get(i).hideIfNotEligible) {
                    checkBox.setEnabled(false);
                    checkBox.setTextColor(SupportMenu.CATEGORY_MASK);
                    this.notEligible.add(checkBox);
                    this.menu_layout.addView(checkBox);
                }
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((CheckBox) arrayList.get(i2)).setChecked(true);
            }
            str = "Select Feat";
        }
        TextView textView = viewInflate.findViewById(R.id.menu_title_textView);
        this.menu_title_textView = textView;
        textView.setText(str);
        mainActivity.setTextStyle(this.menu_title_textView, 1);
        mainActivity.setTextStyle(this.entry_info_textView, 0);
        CustomManager customManager2 = this.customManager;
        if (customManager2 != null && customManager2.creationManager.creating) {
            builder.setPositiveButton(R.string.alert_dialog_next, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomFeatMenuDialog.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i3) {
                    CustomFeatMenuDialog.this.menuFinished();
                }
            });
            builder.setNegativeButton(R.string.alert_dialog_back, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomFeatMenuDialog.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i3) {
                    CustomFeatMenuDialog.this.goBack();
                }
            });
        } else {
            builder.setPositiveButton(R.string.alert_dialog_ok, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomFeatMenuDialog.3
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i3) {
                    CustomFeatMenuDialog.this.menuFinished();
                }
            });
            if (this.increaseAbility) {
                builder.setNegativeButton(R.string.alert_dialog_stats, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomFeatMenuDialog.4
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i3) {
                        CustomFeatMenuDialog.this.chooseAbilityIncrease();
                    }
                });
            }
        }
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setCancelable(false);
        alertDialogCreate.setCanceledOnTouchOutside(false);
        setCancelable(false);
        return alertDialogCreate;
    }

    private List<String> getSelections() {
        ArrayList arrayList = new ArrayList();
        if (this.customManager != null) {
            for (int size = this.checkBoxList.size() - 1; size >= 0; size--) {
                if (this.checkBoxList.get(size).isChecked() && !this.replacementCheckBoxList.contains(this.checkBoxList.get(size))) {
                    arrayList.add(this.customManager.feats.get(size).name);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void menuFinished() {
        if (this.customManager != null) {
            this.customManager.applyCustomFeatMenuSelections(getSelections());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void chooseAbilityIncrease() {
        CustomManager customManager = this.customManager;
        if (customManager != null) {
            customManager.showCustomAbilityScoreImprovementDialog();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void goBack() {
        if (this.customManager != null) {
            List<String> selections = getSelections();
            if (selections.size() > 0) {
                this.customManager.creationManager.addFeatMenuSelection(selections.get(0), true);
            }
            this.customManager.goBackToLastCreationStep();
        }
    }
}
