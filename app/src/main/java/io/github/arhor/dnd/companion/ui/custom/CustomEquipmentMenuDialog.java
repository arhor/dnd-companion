package io.github.arhor.dnd.companion.ui.custom;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.method.ScrollingMovementMethod;
import android.util.Log;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;

import java.util.ArrayList;
import java.util.List;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.domain.CustomClass;
import io.github.arhor.dnd.companion.domain.CustomManager;

/* JADX INFO: loaded from: classes.dex */
public class CustomEquipmentMenuDialog extends DialogFragment {
    public final RadioGroup.OnCheckedChangeListener weaponRadioChangeListener = new RadioGroup.OnCheckedChangeListener() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomEquipmentMenuDialog.3
        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            int iIndexOf = CustomEquipmentMenuDialog.this.radioGroupList.indexOf(radioGroup);
            if (iIndexOf < 0 || iIndexOf >= CustomEquipmentMenuDialog.this.buttonList.size()) {
                return;
            }
            int i2 = (i - CustomEquipmentMenuDialog.this.baseID) - (CustomEquipmentMenuDialog.this.baseStep * iIndexOf);
            List<Button> list = CustomEquipmentMenuDialog.this.buttonList.get(iIndexOf);
            for (int i3 = 0; i3 < list.size(); i3++) {
                list.get(i3).setEnabled((list.get(i3).getId() / 100) + (-80) == i2);
            }
        }
    };
    public final View.OnClickListener buttonClickListener = new View.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomEquipmentMenuDialog.4
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CustomEquipmentMenuDialog.this.customManager != null) {
                FragmentManager supportFragmentManager = CustomEquipmentMenuDialog.this.customManager.fragmentActivity.getSupportFragmentManager();
                CustomWeaponSelectDialog customWeaponSelectDialog = new CustomWeaponSelectDialog();
                customWeaponSelectDialog.customManager = CustomEquipmentMenuDialog.this.customManager;
                customWeaponSelectDialog.creation = true;
                Button button = (Button) view;
                CustomClass.WeaponEquipment weaponEquipmentForButton = CustomEquipmentMenuDialog.this.getWeaponEquipmentForButton(button);
                if (weaponEquipmentForButton == null || !weaponEquipmentForButton.name.isEmpty()) {
                    return;
                }
                customWeaponSelectDialog.typeRestriction = weaponEquipmentForButton.getType();
                customWeaponSelectDialog.rangeRestriction = weaponEquipmentForButton.getRange();
                customWeaponSelectDialog.preselectedWeapon = button.getText().toString();
                customWeaponSelectDialog.targetButton = button;
                customWeaponSelectDialog.show(supportFragmentManager, "custom_weapon_select_dialog");
            }
        }
    };
    public CustomClass customClass;
    public CustomManager customManager;
    public TextView entry_info_textView;
    public LinearLayout menu_layout;
    public TextView menu_title_textView;
    public int baseID = 3163;
    public int baseStep = 817;
    public List<CheckBox> checkBoxList = new ArrayList();
    public List<CheckBox> replacementCheckBoxList = new ArrayList();
    public List<CheckBox> notEligible = new ArrayList();
    public List<RadioGroup> radioGroupList = new ArrayList();
    public List<List<Button>> buttonList = new ArrayList();
    public List<Integer> preselected = null;
    public List<String> prebuttons = null;

    private boolean validWeaponNameForEquipment(String str, CustomClass.WeaponEquipment weaponEquipment) {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27, types: [int] */
    /* JADX WARN: Type inference failed for: r5v50 */
    /* JADX WARN: Type inference failed for: r7v15, types: [int] */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        CustomManager customManager;
        Object obj;
        AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(getActivity(), R.style.CharacterDialog));
        View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.custom_menu_dialog, null);
        builder.setView(viewInflate);
        this.entry_info_textView = viewInflate.findViewById(R.id.entry_info_textView);
        this.menu_layout = viewInflate.findViewById(R.id.menu_layout);
        this.entry_info_textView.setMovementMethod(new ScrollingMovementMethod());
        this.entry_info_textView.setVisibility(8);
        int iApplyDimension = (int) TypedValue.applyDimension(1, 26.0f, getResources().getDisplayMetrics());
        boolean z = false;
        if (this.customClass != null && (customManager = this.customManager) != null) {
            if (customManager.creationManager.gearClassName.equalsIgnoreCase(this.customClass.name)) {
                int i = 0;
                for (int i2 = 0; i2 < this.customClass.equipment.size(); i2++) {
                    if (this.customClass.equipment.get(i2) instanceof CustomClass.WeaponEquipment) {
                        if (((CustomClass.WeaponEquipment) this.customClass.equipment.get(i2)).weaponChoice()) {
                            i++;
                        }
                    } else if (this.customClass.equipment.get(i2) instanceof CustomClass.SelectEquipment) {
                        i += ((CustomClass.SelectEquipment) this.customClass.equipment.get(i2)).totalWeaponChoices();
                    }
                }
                if (this.customClass.equipment.size() == this.customManager.creationManager.gearMenuSelections.size() && i == this.customManager.creationManager.gearWeaponSelections.size()) {
                    this.preselected = this.customManager.creationManager.gearMenuSelections;
                    this.prebuttons = this.customManager.creationManager.gearWeaponSelections;
                } else if (this.customClass.equipment.size() == this.customManager.creationManager.gearMenuSelections.size()) {
                    Log.i("Gear Preselect", "No Total Match");
                } else {
                    Log.i("Gear Preselect", "No Menu Size Match");
                }
            }
            int i3 = 0;
            int i4 = 0;
            while (i3 < this.customClass.equipment.size()) {
                ArrayList arrayList = new ArrayList();
                int i5 = this.baseID + (this.baseStep * i3);
                boolean zMeetsEquipmentRequirements = meetsEquipmentRequirements(this.customClass.equipment.get(i3));
                if (this.customClass.equipment.get(i3) instanceof CustomClass.WeaponEquipment) {
                    TextView textView = new TextView(viewInflate.getContext());
                    textView.setHeight(iApplyDimension);
                    textView.setTextSize(18.0f);
                    textView.setText("• " + this.customClass.equipment.get(i3).getName());
                    setType(textView, z ? 1 : 0);
                    if (zMeetsEquipmentRequirements) {
                        this.menu_layout.addView(textView);
                    }
                    if (((CustomClass.WeaponEquipment) this.customClass.equipment.get(i3)).weaponChoice()) {
                        Button button = new Button(viewInflate.getContext());
                        button.setAllCaps(z);
                        button.setHeight(iApplyDimension);
                        button.setId(i3 + 7000);
                        List<String> list = this.prebuttons;
                        if (list != null && validWeaponNameForEquipment(list.get(i4), (CustomClass.WeaponEquipment) this.customClass.equipment.get(i3))) {
                            button.setText(this.prebuttons.get(i4));
                            i4++;
                        } else {
                            button.setText(this.customClass.equipment.get(i3).getName());
                        }
                        button.setOnClickListener(this.buttonClickListener);
                        arrayList.add(button);
                        if (zMeetsEquipmentRequirements) {
                            this.menu_layout.addView(button);
                            TextView textView2 = new TextView(viewInflate.getContext());
                            textView2.setHeight(iApplyDimension);
                            setType(textView2, z ? 1 : 0);
                            this.menu_layout.addView(textView2);
                        }
                    }
                } else if (this.customClass.equipment.get(i3) instanceof CustomClass.ArmorEquipment) {
                    TextView textView3 = new TextView(viewInflate.getContext());
                    textView3.setHeight(iApplyDimension);
                    textView3.setTextSize(18.0f);
                    textView3.setText("• " + this.customClass.equipment.get(i3).getName());
                    setType(textView3, z ? 1 : 0);
                    if (zMeetsEquipmentRequirements) {
                        this.menu_layout.addView(textView3);
                    }
                } else if (this.customClass.equipment.get(i3) instanceof CustomClass.SelectEquipment) {
                    RadioGroup radioGroup = new RadioGroup(viewInflate.getContext());
                    CustomClass.SelectEquipment selectEquipment = (CustomClass.SelectEquipment) this.customClass.equipment.get(i3);
                    int i6 = z ? 1 : 0;
                    while (i6 < selectEquipment.entries.size()) {
                        RadioButton radioButton = new RadioButton(viewInflate.getContext());
                        radioButton.setHeight(iApplyDimension);
                        radioButton.setText(selectEquipment.entries.get(i6).getName());
                        radioButton.setMaxLines(10);
                        radioButton.setId(this.baseID + (this.baseStep * i3) + i6);
                        if (meetsEquipmentRequirements(selectEquipment.entries.get(i6))) {
                            radioGroup.addView(radioButton);
                            List<Integer> list2 = this.preselected;
                            if (list2 != null && i3 < list2.size() && this.preselected.get(i3).intValue() == i6) {
                                i5 = this.baseID + (this.baseStep * i3) + i6;
                            }
                            if ((selectEquipment.entries.get(i6) instanceof CustomClass.WeaponEquipment) && ((CustomClass.WeaponEquipment) selectEquipment.entries.get(i6)).weaponChoice()) {
                                Button button2 = new Button(viewInflate.getContext());
                                button2.setHeight(iApplyDimension);
                                button2.setId((i6 * 100) + 8000);
                                List<String> list3 = this.prebuttons;
                                if (list3 != null && validWeaponNameForEquipment(list3.get(i4), (CustomClass.WeaponEquipment) selectEquipment.entries.get(i6))) {
                                    button2.setText(this.prebuttons.get(i4));
                                    i4++;
                                } else {
                                    button2.setText(selectEquipment.entries.get(i6).getName());
                                }
                                button2.setOnClickListener(this.buttonClickListener);
                                arrayList.add(button2);
                                radioGroup.addView(button2);
                            } else if (selectEquipment.entries.get(i6) instanceof CustomClass.SelectEquipment) {
                                CustomClass.SelectEquipment selectEquipment2 = (CustomClass.SelectEquipment) selectEquipment.entries.get(i6);
                                for (int nestedIndex = 0; nestedIndex < selectEquipment2.entries.size(); nestedIndex++) {
                                    if ((selectEquipment2.entries.get(nestedIndex) instanceof CustomClass.WeaponEquipment) && ((CustomClass.WeaponEquipment) selectEquipment2.entries.get(nestedIndex)).weaponChoice()) {
                                        Button button3 = new Button(viewInflate.getContext());
                                        button3.setHeight(iApplyDimension);
                                        button3.setId((i6 * 100) + 8000 + nestedIndex);
                                        List<String> list4 = this.prebuttons;
                                        if (list4 != null && validWeaponNameForEquipment(list4.get(i4), (CustomClass.WeaponEquipment) selectEquipment2.entries.get(nestedIndex))) {
                                            button3.setText(this.prebuttons.get(i4));
                                            i4++;
                                        } else {
                                            button3.setText(selectEquipment2.entries.get(nestedIndex).getName());
                                        }
                                        button3.setOnClickListener(this.buttonClickListener);
                                        arrayList.add(button3);
                                        radioGroup.addView(button3);
                                    }
                                }
                            }
                        }
                        i6++;
                        z = false;
                    }
                    radioGroup.setOnCheckedChangeListener(this.weaponRadioChangeListener);
                    this.radioGroupList.add(radioGroup);
                    TextView textView4 = new TextView(viewInflate.getContext());
                    textView4.setHeight(iApplyDimension);
                    textView4.setTextSize(18.0f);
                    textView4.setText("• Select:");
                    setType(textView4, 0);
                    this.menu_layout.addView(textView4);
                    this.menu_layout.addView(radioGroup);
                    TextView textView5 = new TextView(viewInflate.getContext());
                    textView5.setHeight(iApplyDimension);
                    setType(textView5, 0);
                    this.menu_layout.addView(textView5);
                } else if (this.customClass.equipment.get(i3) != null) {
                    TextView textView6 = new TextView(viewInflate.getContext());
                    textView6.setHeight(iApplyDimension);
                    textView6.setTextSize(18.0f);
                    textView6.setText("• " + this.customClass.equipment.get(i3).getName());
                    setType(textView6, 0);
                    this.menu_layout.addView(textView6);
                }
                this.buttonList.add(arrayList);
                if (i3 >= this.radioGroupList.size()) {
                    obj = null;
                    this.radioGroupList.add(null);
                } else {
                    obj = null;
                    this.radioGroupList.get(i3).check(i5);
                }
                i3++;
                z = false;
            }
        }
        TextView textView7 = viewInflate.findViewById(R.id.menu_title_textView);
        this.menu_title_textView = textView7;
        textView7.setText("Equipment");
        setType(this.menu_title_textView, 1);
        setType(this.entry_info_textView, 0);
        builder.setPositiveButton(R.string.alert_dialog_next, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomEquipmentMenuDialog.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i7) {
                CustomEquipmentMenuDialog.this.menuFinished();
            }
        });
        builder.setNegativeButton(R.string.alert_dialog_back, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomEquipmentMenuDialog.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i7) {
                CustomEquipmentMenuDialog.this.goBack();
            }
        });
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setCancelable(false);
        alertDialogCreate.setCanceledOnTouchOutside(false);
        setCancelable(false);
        return alertDialogCreate;
    }

    private boolean meetsEquipmentRequirements(CustomClass.Equipment equipment) {
        Log.i("Check", "Check");
        if (equipment instanceof CustomClass.WeaponEquipment) {
            CustomClass.WeaponEquipment weaponEquipment = (CustomClass.WeaponEquipment) equipment;
            if (weaponEquipment.showOnlyIfProficient) {
                Log.i("Check", "Weapon");
                if (weaponEquipment.getType() == 1) {
                    return this.customManager.getCharacter().hasWeaponProficiency("simple weapons", this.customManager);
                }
                if (weaponEquipment.getType() == 2) {
                    return this.customManager.getCharacter().hasWeaponProficiency("martial weapons", this.customManager);
                }
                return this.customManager.getCharacter().hasWeaponProficiency(equipment.name, this.customManager);
            }
        }
        if (!(equipment instanceof CustomClass.ArmorEquipment) || !((CustomClass.ArmorEquipment) equipment).showOnlyIfProficient) {
            return true;
        }
        Log.i("Check", "Armor");
        return this.customManager.getCharacter().hasArmorProficiency(equipment.name);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public CustomClass.WeaponEquipment getWeaponEquipmentForButton(Button button) {
        if (this.customClass == null) {
            return null;
        }
        int id = button.getId();
        if (id < 8000) {
            int i = id - 7000;
            if (i >= 0 && i < this.customClass.equipment.size() && (this.customClass.equipment.get(i) instanceof CustomClass.WeaponEquipment)) {
                return (CustomClass.WeaponEquipment) this.customClass.equipment.get(i);
            }
        } else {
            int i2 = (id / 100) - 80;
            for (int i3 = 0; i3 < this.buttonList.size(); i3++) {
                if (this.buttonList.get(i3).contains(button)) {
                    if (i3 < this.customClass.equipment.size() && (this.customClass.equipment.get(i3) instanceof CustomClass.SelectEquipment)) {
                        CustomClass.SelectEquipment selectEquipment = (CustomClass.SelectEquipment) this.customClass.equipment.get(i3);
                        if (i2 >= 0 && i2 < selectEquipment.entries.size()) {
                            if (selectEquipment.entries.get(i2) instanceof CustomClass.WeaponEquipment) {
                                return (CustomClass.WeaponEquipment) selectEquipment.entries.get(i2);
                            }
                            if (selectEquipment.entries.get(i2) instanceof CustomClass.SelectEquipment) {
                                CustomClass.SelectEquipment selectEquipment2 = (CustomClass.SelectEquipment) selectEquipment.entries.get(i2);
                                int i4 = id % 100;
                                if (i4 >= 0 && i4 < selectEquipment2.entries.size() && (selectEquipment2.entries.get(i4) instanceof CustomClass.WeaponEquipment)) {
                                    return (CustomClass.WeaponEquipment) selectEquipment2.entries.get(i4);
                                }
                            }
                        }
                    }
                    return null;
                }
            }
        }
        return null;
    }

    private List<Integer> getSelections() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.radioGroupList.size(); i++) {
            if (this.radioGroupList.get(i) == null) {
                arrayList.add(-1);
            } else {
                int checkedRadioButtonId = (this.radioGroupList.get(i).getCheckedRadioButtonId() - this.baseID) - (this.baseStep * i);
                if (checkedRadioButtonId < 0) {
                    Log.i("Radio Select", "Base Step Wrong?");
                    arrayList.add(-1);
                } else {
                    arrayList.add(Integer.valueOf(checkedRadioButtonId));
                    Log.i("Radio Select", "Value " + checkedRadioButtonId);
                }
            }
        }
        return arrayList;
    }

    private List<String> getWeaponChoices() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.buttonList.size(); i++) {
            for (int i2 = 0; i2 < this.buttonList.get(i).size(); i2++) {
                arrayList.add(this.buttonList.get(i).get(i2).getText().toString());
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void menuFinished() {
        if (this.customManager == null || this.customClass == null) {
            return;
        }
        this.customManager.applyCustomEquipmentSelections(this.customClass, getSelections(), getWeaponChoices());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void goBack() {
        if (this.customManager == null || this.customClass == null) {
            return;
        }
        this.customManager.creationManager.addGearMenuSelections(this.customClass.name, getSelections(), getWeaponChoices());
        this.customManager.goBackToLastCreationStep();
    }

    public void setType(TextView textView, int i) {
        textView.setTypeface(Typeface.create(Typeface.SANS_SERIF, i));
    }
}
