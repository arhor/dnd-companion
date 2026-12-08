package io.github.arhor.dnd.companion.ui.custom;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.os.Bundle;
import android.util.Log;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.core.internal.view.SupportMenu;
import androidx.fragment.app.DialogFragment;

import java.util.ArrayList;
import java.util.List;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.domain.CustomClass;
import io.github.arhor.dnd.companion.domain.CustomManager;
import io.github.arhor.dnd.companion.ui.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public class CustomLevelUpDialog extends DialogFragment {
    public final int baseID = 2153;
    private final RadioGroup.OnCheckedChangeListener levelUpListener = new RadioGroup.OnCheckedChangeListener() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomLevelUpDialog.3
        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            if (i == CustomLevelUpDialog.this.multiclass_button.getId()) {
                CustomLevelUpDialog.this.levelUp_spinner.setVisibility(0);
            } else {
                CustomLevelUpDialog.this.levelUp_spinner.setVisibility(8);
            }
        }
    };
    public CustomManager customManager;
    public boolean isLevelable;
    public RadioGroup levelUp_radioGroup;
    public Spinner levelUp_spinner;
    public TextView levelUp_textView;
    public Button multiclass_button;
    public TextView primary_textView;
    public List<CustomClass> classList = new ArrayList();

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelDialog() {
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        boolean zAreConditionsMet;
        int size;
        boolean z;
        AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(getActivity(), R.style.CharacterDialog));
        View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.creation_wizard_level_up_dialog, null);
        builder.setView(viewInflate);
        MainActivity mainActivity = (MainActivity) getActivity();
        getResources();
        this.levelUp_textView = viewInflate.findViewById(R.id.level_up_character_textView);
        this.primary_textView = viewInflate.findViewById(R.id.primary_prereq_textView);
        this.levelUp_radioGroup = viewInflate.findViewById(R.id.level_up_radioGroup);
        this.levelUp_spinner = viewInflate.findViewById(R.id.level_up_class_spinner);
        this.levelUp_textView.setText("This character wasn't made\nusing the Character Wizard");
        CustomManager customManager = this.customManager;
        if (customManager != null) {
            this.classList = customManager.getSortedListOfCustomClasses();
            CustomManager customManager2 = this.customManager;
            CustomClass customClassByName = customManager2.getCustomClassByName(customManager2.getCharacter().customData.getPrimaryClassName());
            if (customClassByName == null) {
                this.isLevelable = false;
                zAreConditionsMet = false;
            } else {
                this.isLevelable = true;
                this.levelUp_textView.setText("Level Up " + this.customManager.getCharacter().noteList.getNote(15) + "?");
                zAreConditionsMet = customClassByName.multiclassAbilities.areConditionsMet(this.customManager);
            }
            CustomAdapter customAdapter = new CustomAdapter(getActivity(), R.layout.simpler_spinner_item, this.customManager.getListOfClassNames());
            customAdapter.setDropDownViewResource(R.layout.simpler_spinner_dropdown_item);
            this.levelUp_spinner.setAdapter(customAdapter);
        } else {
            Log.i("Primary", "Custom Manager is Null");
            zAreConditionsMet = false;
        }
        mainActivity.setTextStyle(this.levelUp_textView, 1);
        mainActivity.setTextStyle(this.primary_textView, 0);
        if (this.isLevelable) {
            int iApplyDimension = (int) TypedValue.applyDimension(1, 26.0f, getResources().getDisplayMetrics());
            CustomManager customManager3 = this.customManager;
            if (customManager3 != null) {
                size = customManager3.getCharacter().customData.classList.size();
                for (int i = 0; i < size; i++) {
                    CustomManager customManager4 = this.customManager;
                    CustomClass customClassByName2 = customManager4.getCustomClassByName(customManager4.getCharacter().customData.classList.get(i).className);
                    if (customClassByName2 != null) {
                        RadioButton radioButton = new RadioButton(viewInflate.getContext());
                        radioButton.setId(i + 2153);
                        radioButton.setHeight(iApplyDimension);
                        mainActivity.setTextStyle(radioButton, 0);
                        radioButton.setText(customClassByName2.getName());
                        if (customClassByName2.maxLevel <= this.customManager.getCharacter().getClassLevel(customClassByName2.name)) {
                            radioButton.setTextColor(SupportMenu.CATEGORY_MASK);
                        }
                        this.levelUp_radioGroup.addView(radioButton);
                    }
                }
            } else {
                size = 0;
            }
            RadioButton radioButton2 = new RadioButton(viewInflate.getContext());
            radioButton2.setId(size + 2153);
            radioButton2.setHeight(iApplyDimension);
            mainActivity.setTextStyle(radioButton2, 0);
            radioButton2.setText("Multiclass");
            this.multiclass_button = radioButton2;
            this.levelUp_radioGroup.addView(radioButton2);
            this.levelUp_radioGroup.check(radioButton2.getId() - size);
            this.levelUp_radioGroup.setOnCheckedChangeListener(this.levelUpListener);
            if (this.customManager != null) {
                int size2 = 0;
                z = false;
                while (size2 < this.classList.size()) {
                    if (!this.customManager.getCharacter().isClass(this.classList.get(size2).name) && this.classList.get(size2).multiclassAbilities.areConditionsMet(this.customManager)) {
                        this.levelUp_spinner.setSelection(size2);
                        size2 = this.classList.size();
                        z = true;
                    }
                    size2++;
                }
            } else {
                z = false;
            }
            this.multiclass_button.setEnabled(z && zAreConditionsMet);
            if (!zAreConditionsMet) {
                this.primary_textView.setVisibility(0);
            }
            builder.setPositiveButton(R.string.alert_dialog_apply, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomLevelUpDialog.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i2) {
                    CustomLevelUpDialog.this.levelCharacter();
                }
            });
        }
        builder.setNegativeButton(R.string.alert_dialog_cancel, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomLevelUpDialog.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i2) {
                CustomLevelUpDialog.this.cancelDialog();
            }
        });
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setCancelable(false);
        alertDialogCreate.setCanceledOnTouchOutside(false);
        setCancelable(false);
        return alertDialogCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void levelCharacter() {
        if (this.customManager != null) {
            MainActivity mainActivity = (MainActivity) getActivity();
            if (mainActivity != null) {
                mainActivity.createCharacterBackup();
            }
            if (this.levelUp_radioGroup.getCheckedRadioButtonId() == this.multiclass_button.getId()) {
                int selectedItemPosition = this.levelUp_spinner.getSelectedItemPosition();
                if (selectedItemPosition < 0 || selectedItemPosition >= this.classList.size()) {
                    return;
                }
                this.customManager.levelUpClass(this.classList.get(selectedItemPosition).name);
                return;
            }
            int checkedRadioButtonId = this.levelUp_radioGroup.getCheckedRadioButtonId() - 2153;
            if (checkedRadioButtonId < 0 || checkedRadioButtonId >= this.customManager.getCharacter().customData.classList.size()) {
                return;
            }
            CustomManager customManager = this.customManager;
            customManager.levelUpClass(customManager.getCharacter().customData.classList.get(checkedRadioButtonId).className);
        }
    }

    private class CustomAdapter extends ArrayAdapter<String> {
        Typeface tf;

        public CustomAdapter(Context context, int i, List<String> list) {
            super(context, i, list);
            this.tf = Typeface.create(Typeface.SANS_SERIF, 0);
        }

        public CustomAdapter(Context context, int i, int i2) {
            super(context, i, i2);
            this.tf = Typeface.create(Typeface.SANS_SERIF, 0);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            View view2 = super.getView(i, view, viewGroup);
            ((TextView) view2).setTypeface(this.tf);
            return view2;
        }

        @Override
        // android.widget.ArrayAdapter, android.widget.BaseAdapter, android.widget.SpinnerAdapter
        public View getDropDownView(int i, View view, ViewGroup viewGroup) {
            View dropDownView = super.getDropDownView(i, view, viewGroup);
            if (CustomLevelUpDialog.this.customManager != null) {
                if (CustomLevelUpDialog.this.customManager.getCharacter().isClass(CustomLevelUpDialog.this.classList.get(i).name) || !CustomLevelUpDialog.this.classList.get(i).multiclassAbilities.areConditionsMet(CustomLevelUpDialog.this.customManager)) {
                    dropDownView.setEnabled(false);
                    dropDownView.setClickable(true);
                } else {
                    dropDownView.setEnabled(true);
                    dropDownView.setClickable(false);
                    return dropDownView;
                }
            }
            return dropDownView;
        }
    }
}
