package io.github.arhor.dnd.companion.ui.character.update;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.fragment.app.DialogFragment;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.domain.CustomWeapon;
import io.github.arhor.dnd.companion.ui.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public class NewWeaponDialog extends DialogFragment {
    private final AdapterView.OnItemSelectedListener weaponGroupItemSelectedListener = new AdapterView.OnItemSelectedListener() { // from class: io.github.arhor.dnd.companion.ui.NewWeaponDialog.2
        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            int selectedItemPosition = NewWeaponDialog.this.weapon_type_spinner.getSelectedItemPosition();
            int selectedItemPosition2 = NewWeaponDialog.this.weapon_range_spinner.getSelectedItemPosition();
            NewWeaponDialog newWeaponDialog = NewWeaponDialog.this;
            CustomAdapter customAdapter = newWeaponDialog.new CustomAdapter(newWeaponDialog.getActivity(), R.layout.simpler_spinner_item, NewWeaponDialog.this.getResources().getTextArray(NewWeaponDialog.this.weapon_lists[selectedItemPosition][selectedItemPosition2]));
            customAdapter.setDropDownViewResource(R.layout.simpler_spinner_dropdown_item);
            NewWeaponDialog.this.weapon_name_spinner.setAdapter(customAdapter);
        }
    };
    private final AdapterView.OnItemSelectedListener chooseWeaponItemSelectedListener = new AdapterView.OnItemSelectedListener() { // from class: io.github.arhor.dnd.companion.ui.NewWeaponDialog.3
        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            NewWeaponDialog newWeaponDialog = NewWeaponDialog.this;
            newWeaponDialog.setInfo(newWeaponDialog.weapon_type_spinner.getSelectedItemPosition(), NewWeaponDialog.this.weapon_range_spinner.getSelectedItemPosition(), i);
        }
    };
    private final RadioGroup.OnCheckedChangeListener customWeaponChangeListener = new RadioGroup.OnCheckedChangeListener() { // from class: io.github.arhor.dnd.companion.ui.NewWeaponDialog.4
        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            if (i == NewWeaponDialog.this.custom_radio.getId()) {
                NewWeaponDialog.this.weapon_type_spinner.setEnabled(false);
                NewWeaponDialog.this.weapon_range_spinner.setEnabled(false);
                NewWeaponDialog.this.weapon_name_spinner.setEnabled(false);
                NewWeaponDialog.this.weapon_damage_info_textView.setText("");
                NewWeaponDialog.this.weapon_range_info_textView.setText("");
                NewWeaponDialog.this.weapon_properties_info_textView.setText("");
                return;
            }
            NewWeaponDialog.this.weapon_type_spinner.setEnabled(true);
            NewWeaponDialog.this.weapon_range_spinner.setEnabled(true);
            NewWeaponDialog.this.weapon_name_spinner.setEnabled(true);
            NewWeaponDialog.this.weapon_name_spinner.setSelection(0);
            NewWeaponDialog newWeaponDialog = NewWeaponDialog.this;
            newWeaponDialog.setInfo(newWeaponDialog.weapon_type_spinner.getSelectedItemPosition(), NewWeaponDialog.this.weapon_range_spinner.getSelectedItemPosition(), 0);
        }
    };
    int abilityModCode;
    RadioButton custom_radio;
    TextView damage_title_textView;
    RadioButton dexterity_finesse_radio;
    int die_number;
    int die_size;
    LinearLayout finesse_layout;
    RadioGroup finesse_radioGroup;
    TextView finesse_textView;
    List<String> finesse_weapons;
    int monkCode;
    List<String> monk_weapons;
    TextView properties_textView;
    TextView range_title_textView;
    RadioButton select_radio;
    RadioButton strength_finesse_radio;
    TextView title_textView;
    boolean unarmedFeat;
    TextView weapon_damage_info_textView;
    int weapon_damage_type;
    String weapon_name;
    Spinner weapon_name_spinner;
    TextView weapon_properties_info_textView;
    RadioGroup weapon_radioGroup;
    String weapon_range;
    TextView weapon_range_info_textView;
    Spinner weapon_range_spinner;
    Spinner weapon_type_spinner;
    int[][] weapon_lists = (int[][]) Array.newInstance(Integer.TYPE, 2, 2);

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(getActivity(), R.style.CharacterDialog));
        View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.new_weapon_dialog, null);
        builder.setView(viewInflate);
        MainActivity mainActivity = (MainActivity) getActivity();
        Resources resources = getResources();
        this.weapon_type_spinner = viewInflate.findViewById(R.id.weapon_type_spinner);
        CustomAdapter customAdapter = new CustomAdapter(getActivity(), R.layout.simpler_spinner_item, resources.getTextArray(R.array.weapon_groups));
        customAdapter.setDropDownViewResource(R.layout.simpler_spinner_dropdown_item);
        this.weapon_type_spinner.setAdapter(customAdapter);
        this.weapon_range_spinner = viewInflate.findViewById(R.id.weapon_range_spinner);
        CustomAdapter customAdapter2 = new CustomAdapter(getActivity(), R.layout.simpler_spinner_item, resources.getTextArray(R.array.weapon_ranges));
        customAdapter2.setDropDownViewResource(R.layout.simpler_spinner_dropdown_item);
        this.weapon_range_spinner.setAdapter(customAdapter2);
        this.weapon_name_spinner = viewInflate.findViewById(R.id.weapon_name_spinner);
        this.weapon_radioGroup = viewInflate.findViewById(R.id.new_weapon_radioGroup);
        this.finesse_radioGroup = viewInflate.findViewById(R.id.finesse_radioGroup);
        this.custom_radio = viewInflate.findViewById(R.id.custom_weapon_radioButton);
        this.select_radio = viewInflate.findViewById(R.id.select_weapon_radioButton);
        this.strength_finesse_radio = viewInflate.findViewById(R.id.strength_finesse_radioButton);
        this.dexterity_finesse_radio = viewInflate.findViewById(R.id.dexterity_finesse_radioButton);
        this.finesse_layout = viewInflate.findViewById(R.id.new_weapon_finesse_layout);
        this.title_textView = viewInflate.findViewById(R.id.new_weapon_title_textView);
        this.damage_title_textView = viewInflate.findViewById(R.id.damage_title_textView);
        this.range_title_textView = viewInflate.findViewById(R.id.range_title_textView);
        this.properties_textView = viewInflate.findViewById(R.id.properties_title_textView);
        this.weapon_damage_info_textView = viewInflate.findViewById(R.id.weapon_damage_info_textView);
        this.weapon_range_info_textView = viewInflate.findViewById(R.id.weapon_range_info_textView);
        this.weapon_properties_info_textView = viewInflate.findViewById(R.id.weapon_properties_info_textView);
        this.finesse_textView = viewInflate.findViewById(R.id.weapon_finesse_textView);
        mainActivity.setTextStyle(this.title_textView, 1);
        mainActivity.setTextStyle(this.damage_title_textView, 1);
        mainActivity.setTextStyle(this.range_title_textView, 1);
        mainActivity.setTextStyle(this.properties_textView, 1);
        mainActivity.setTextStyle(this.weapon_damage_info_textView, 0);
        mainActivity.setTextStyle(this.weapon_range_info_textView, 0);
        mainActivity.setTextStyle(this.weapon_properties_info_textView, 0);
        mainActivity.setTextStyle(this.finesse_textView, 1);
        mainActivity.setTextStyle(this.custom_radio, 0);
        mainActivity.setTextStyle(this.select_radio, 0);
        mainActivity.setTextStyle(this.strength_finesse_radio, 0);
        mainActivity.setTextStyle(this.dexterity_finesse_radio, 0);
        int classLevel = mainActivity.allData.classTracker.getClassLevel(7);
        if (classLevel >= 17) {
            this.monkCode = 5;
        } else if (classLevel >= 11) {
            this.monkCode = 4;
        } else if (classLevel >= 5) {
            this.monkCode = 3;
        } else if (classLevel > 0) {
            this.monkCode = 2;
        } else {
            this.monkCode = 1;
        }
        int[][] iArr = this.weapon_lists;
        int[] iArr2 = iArr[0];
        iArr2[0] = R.array.simple_melee_weapon_names;
        iArr2[1] = R.array.simple_ranged_weapon_names;
        int[] iArr3 = iArr[1];
        iArr3[0] = R.array.martial_melee_weapon_names;
        iArr3[1] = R.array.martial_ranged_weapon_names;
        this.unarmedFeat = mainActivity.allData.featCode.contains(38);
        this.finesse_weapons = new ArrayList();
        this.monk_weapons = new ArrayList();
        this.finesse_weapons.add("Dagger");
        this.finesse_weapons.add("Dart");
        this.finesse_weapons.add("Rapier");
        this.finesse_weapons.add("Scimitar");
        this.finesse_weapons.add("Shortsword");
        this.finesse_weapons.add("Whip");
        if (this.monkCode > 1) {
            this.monk_weapons.add("Club");
            this.monk_weapons.add("Dagger");
            this.monk_weapons.add("Handaxe");
            this.monk_weapons.add("Javelin");
            this.monk_weapons.add("Light Hammer");
            this.monk_weapons.add("Mace");
            this.monk_weapons.add("Quarterstaff");
            this.monk_weapons.add("Quarterstaff (2h)");
            this.monk_weapons.add("Sickle");
            this.monk_weapons.add("Spear");
            this.monk_weapons.add("Spear (2h)");
            this.monk_weapons.add("Unarmed Strike");
        }
        this.weapon_type_spinner.setOnItemSelectedListener(this.weaponGroupItemSelectedListener);
        this.weapon_range_spinner.setOnItemSelectedListener(this.weaponGroupItemSelectedListener);
        this.weapon_name_spinner.setOnItemSelectedListener(this.chooseWeaponItemSelectedListener);
        this.weapon_radioGroup.setOnCheckedChangeListener(this.customWeaponChangeListener);
        this.finesse_radioGroup.check(this.strength_finesse_radio.getId());
        this.weapon_radioGroup.check(this.custom_radio.getId());
        builder.setPositiveButton(R.string.alert_dialog_ok, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.NewWeaponDialog.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                NewWeaponDialog.this.setName();
            }
        });
        return builder.create();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setInfo(int i, int i2, int i3) {
        int[] iArr;
        String str;
        int i4;
        if (i == 0) {
            if (i2 == 0) {
                iArr = new int[]{R.array.simple_melee_weapon_names, R.array.simple_melee_weapon_properties, R.array.simple_melee_weapon_range, R.array.simple_melee_weapon_damage_dice, R.array.simple_melee_weapon_damage_types};
            } else {
                iArr = new int[]{R.array.simple_ranged_weapon_names, R.array.simple_ranged_weapon_properties, R.array.simple_ranged_weapon_range, R.array.simple_ranged_weapon_damage_dice, R.array.simple_ranged_weapon_damage_types};
            }
        } else if (i2 == 0) {
            iArr = new int[]{R.array.martial_melee_weapon_names, R.array.martial_melee_weapon_properties, R.array.martial_melee_weapon_range, R.array.martial_melee_weapon_damage_dice, R.array.martial_melee_weapon_damage_types};
        } else {
            iArr = new int[]{R.array.martial_ranged_weapon_names, R.array.martial_ranged_weapon_properties, R.array.martial_ranged_weapon_range, R.array.martial_ranged_weapon_damage_dice, R.array.martial_ranged_weapon_damage_types};
        }
        this.weapon_name = getResources().getStringArray(iArr[0])[i3];
        String str2 = getResources().getStringArray(iArr[1])[i3];
        this.weapon_range = getResources().getStringArray(iArr[2])[i3];
        int i5 = getResources().getIntArray(iArr[3])[i3];
        if (!this.monk_weapons.contains(this.weapon_name) || (i4 = this.monkCode) <= 1) {
            if (this.weapon_name.equals("Unarmed Strike") && this.unarmedFeat) {
                i5 = 2;
            }
        } else if (i4 > i5) {
            i5 = i4;
        }
        this.weapon_damage_type = getResources().getIntArray(iArr[4])[i3];
        this.die_number = 1;
        if (i5 == 0) {
            this.die_number = 0;
            this.die_size = 0;
            str = "-";
        } else if (i5 == 1) {
            this.die_size = 1;
            str = "1";
        } else if (i5 == 2) {
            this.die_size = 4;
            str = "1d4";
        } else if (i5 == 3) {
            this.die_size = 6;
            str = "1d6";
        } else if (i5 == 4) {
            this.die_size = 8;
            str = "1d8";
        } else if (i5 == 5) {
            this.die_size = 10;
            str = "1d10";
        } else if (i5 == 6) {
            this.die_size = 12;
            str = "1d12";
        } else if (i5 != 7) {
            str = "";
        } else {
            this.die_number = 2;
            this.die_size = 6;
            str = "2d6";
        }
        if (i5 > 0) {
            str = str + " " + getResources().getStringArray(R.array.damage_type_array)[this.weapon_damage_type];
        }
        if (this.finesse_weapons.contains(this.weapon_name) || this.monk_weapons.contains(this.weapon_name)) {
            this.finesse_layout.setVisibility(0);
        } else {
            this.finesse_layout.setVisibility(8);
        }
        if (this.weapon_radioGroup.getCheckedRadioButtonId() == this.select_radio.getId()) {
            this.weapon_damage_info_textView.setText(str);
            this.weapon_range_info_textView.setText(this.weapon_range);
            this.weapon_properties_info_textView.setText(str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setName() {
        int i;
        int range;
        MainActivity mainActivity = (MainActivity) getActivity();
        if (this.weapon_radioGroup.getCheckedRadioButtonId() == this.custom_radio.getId()) {
            mainActivity.allData.weaponList.addWeapon();
        } else {
            if (this.finesse_layout.getVisibility() == 0) {
                if (this.finesse_radioGroup.getCheckedRadioButtonId() == this.strength_finesse_radio.getId()) {
                    this.abilityModCode = 0;
                } else {
                    this.abilityModCode = 1;
                }
            } else {
                this.abilityModCode = this.weapon_range_spinner.getSelectedItemPosition();
            }
            CustomWeapon customWeaponByName = mainActivity.customManager.getCustomWeaponByName(this.weapon_name);
            if (customWeaponByName != null) {
                int handed = customWeaponByName.getHanded();
                range = customWeaponByName.getRange();
                i = handed;
            } else {
                i = 0;
                range = 0;
            }
            mainActivity.allData.weaponList.addWeapon(this.weapon_name, this.weapon_range, this.weapon_damage_type, this.abilityModCode, this.die_number, this.die_size, i, range);
        }
        mainActivity.updateOffenseFragment(true);
    }

    private class CustomAdapter extends ArrayAdapter<CharSequence> {
        public CustomAdapter(Context context, int i, CharSequence[] charSequenceArr) {
            super(context, i, charSequenceArr);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            View view2 = super.getView(i, view, viewGroup);
            ((TextView) view2).setTypeface(Typeface.create(Typeface.SANS_SERIF, 0));
            return view2;
        }
    }
}
