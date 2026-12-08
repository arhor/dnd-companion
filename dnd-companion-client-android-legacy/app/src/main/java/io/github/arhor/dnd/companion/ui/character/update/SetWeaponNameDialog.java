package io.github.arhor.dnd.companion.ui.character.update;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.ui.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public class SetWeaponNameDialog extends DialogFragment {
    int abilityModCode;
    TextView ability_label_textView;
    Spinner ability_spinner;
    TextView damage_type_label_textView;
    Spinner damage_type_spinner;
    TextView handed_label_textView;
    Spinner handed_spinner;
    TextView name_label_textView;
    TextView range_label_textView;
    TextView range_type_label_textView;
    Spinner range_type_spinner;
    public int weaponNumber;
    int weapon_damage_type;
    int weapon_handed_type;
    String weapon_name;
    EditText weapon_name_editText;
    String weapon_range;
    EditText weapon_range_editText;
    int weapon_range_type;

    private final TextWatcher weaponNameChangeListener = new TextWatcher() {
        @Override
        public void afterTextChanged(Editable editable) {
        }

        @Override
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            String string;
            try {
                string = charSequence.toString();
            } catch (NumberFormatException unused) {
                string = "";
            }
            if (charSequence.hashCode() == SetWeaponNameDialog.this.weapon_name_editText.getText().hashCode()) {
                SetWeaponNameDialog.this.weapon_name = string;
            } else if (charSequence.hashCode() == SetWeaponNameDialog.this.weapon_range_editText.getText().hashCode()) {
                SetWeaponNameDialog.this.weapon_range = string;
            }
        }
    };

    private final AdapterView.OnItemSelectedListener abilityItemSelectedListener = new AdapterView.OnItemSelectedListener() {
        @Override
        public void onNothingSelected(AdapterView<?> adapterView) {
        }

        @Override
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            SetWeaponNameDialog.this.abilityModCode = i - 1;
        }
    };

    private final AdapterView.OnItemSelectedListener damageTypeItemSelectedListener = new AdapterView.OnItemSelectedListener() {
        @Override
        public void onNothingSelected(AdapterView<?> adapterView) {
        }

        @Override
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            SetWeaponNameDialog.this.weapon_damage_type = i - 1;
        }
    };

    private final AdapterView.OnItemSelectedListener rangeTypeItemSelectedListener = new AdapterView.OnItemSelectedListener() {
        @Override
        public void onNothingSelected(AdapterView<?> adapterView) {
        }

        @Override
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            SetWeaponNameDialog.this.weapon_range_type = i;
        }
    };
    private final AdapterView.OnItemSelectedListener handedItemSelectedListener = new AdapterView.OnItemSelectedListener() {
        @Override
        public void onNothingSelected(AdapterView<?> adapterView) {
        }

        @Override
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            SetWeaponNameDialog.this.weapon_handed_type = i;
        }
    };

    @NonNull
    @Override
    public Dialog onCreateDialog(final Bundle bundle) {
        final FragmentActivity activity = getActivity();
        final AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(activity, R.style.CharacterDialog));

        if (activity instanceof MainActivity) {
            final MainActivity mainActivity = (MainActivity) activity;
            final View viewInflate = activity.getLayoutInflater().inflate(R.layout.set_weapon_name_dialog, null);

            builder.setView(viewInflate);

            this.ability_spinner = viewInflate.findViewById(R.id.ability_spinner);
            ArrayList<String> arrayList = new ArrayList<>();
            arrayList.add("");
            arrayList.addAll(Arrays.asList(getResources().getStringArray(R.array.ability_array)));
            CustomAdapter customAdapter = new CustomAdapter(activity, R.layout.simpler_spinner_item, arrayList);
            customAdapter.setDropDownViewResource(R.layout.simpler_spinner_dropdown_item);
            this.ability_spinner.setAdapter(customAdapter);
            this.damage_type_spinner = viewInflate.findViewById(R.id.damage_type_spinner);
            ArrayList<String> arrayList2 = new ArrayList<>();
            arrayList2.add("");
            arrayList2.addAll(Arrays.asList(getResources().getStringArray(R.array.damage_type_array)));
            CustomAdapter customAdapter2 = new CustomAdapter(activity, R.layout.simpler_spinner_item, arrayList2);
            customAdapter2.setDropDownViewResource(R.layout.simpler_spinner_dropdown_item);
            this.damage_type_spinner.setAdapter(customAdapter2);
            this.range_type_spinner = viewInflate.findViewById(R.id.range_type_spinner);
            CustomAdapter customAdapter3 = new CustomAdapter(activity, R.layout.simpler_spinner_item, new String[]{"", "Melee", "Ranged"});
            customAdapter3.setDropDownViewResource(R.layout.simpler_spinner_dropdown_item);
            this.range_type_spinner.setAdapter(customAdapter3);
            this.handed_spinner = viewInflate.findViewById(R.id.handed_spinner);
            CustomAdapter customAdapter4 = new CustomAdapter(activity, R.layout.simpler_spinner_item, new String[]{"", "One Handed", "Two Handed"});
            customAdapter4.setDropDownViewResource(R.layout.simpler_spinner_dropdown_item);
            this.handed_spinner.setAdapter(customAdapter4);
            this.weapon_name_editText = viewInflate.findViewById(R.id.weapon_name_editText);
            this.weapon_range_editText = viewInflate.findViewById(R.id.weapon_range_editText);
            this.name_label_textView = viewInflate.findViewById(R.id.name_label_textView);
            this.range_label_textView = viewInflate.findViewById(R.id.range_label_textView);
            this.damage_type_label_textView = viewInflate.findViewById(R.id.damage_type_label_textView);
            this.ability_label_textView = viewInflate.findViewById(R.id.ability_label_textView);
            this.range_type_label_textView = viewInflate.findViewById(R.id.range_type_label_textView);
            this.handed_label_textView = viewInflate.findViewById(R.id.handed_label_textView);
            mainActivity.setTextStyle(this.name_label_textView, 0);
            mainActivity.setTextStyle(this.range_label_textView, 0);
            mainActivity.setTextStyle(this.damage_type_label_textView, 0);
            mainActivity.setTextStyle(this.ability_label_textView, 0);
            mainActivity.setTextStyle(this.range_type_label_textView, 0);
            mainActivity.setTextStyle(this.handed_label_textView, 0);
            this.weapon_name = mainActivity.allData.weaponList.getWeapon(this.weaponNumber).name;
            this.weapon_range = mainActivity.allData.weaponList.getWeapon(this.weaponNumber).range;

            int damageType = mainActivity.allData.weaponList.getWeapon(weaponNumber).getDamageType();
            if (damageType >= 0 && damageType <= 12) {
                weapon_damage_type = damageType;
            } else {
                weapon_damage_type = -1;
            }

            int abilityCode = mainActivity.allData.weaponList.getWeapon(weaponNumber).abilityCode;
            if (abilityCode >= -1 && abilityCode <= 5) {
                abilityModCode = abilityCode;
            } else {
                abilityModCode = -1;
            }

            weapon_range_type = mainActivity.allData.weaponList.getWeapon(weaponNumber).getRangeType();
            weapon_handed_type = mainActivity.allData.weaponList.getWeapon(weaponNumber).getHandedType();

            weapon_name_editText.setText(weapon_name);
            weapon_name_editText.addTextChangedListener(weaponNameChangeListener);

            weapon_range_editText.setText(weapon_range);
            weapon_range_editText.addTextChangedListener(weaponNameChangeListener);

            ability_spinner.setSelection(abilityModCode + 1);
            ability_spinner.setOnItemSelectedListener(abilityItemSelectedListener);

            damage_type_spinner.setSelection(weapon_damage_type + 1);
            damage_type_spinner.setOnItemSelectedListener(damageTypeItemSelectedListener);

            range_type_spinner.setSelection(weapon_range_type);
            range_type_spinner.setOnItemSelectedListener(rangeTypeItemSelectedListener);

            handed_spinner.setSelection(weapon_handed_type);
            handed_spinner.setOnItemSelectedListener(handedItemSelectedListener);
        }

        builder.setPositiveButton(R.string.alert_dialog_ok, (dialogInterface, i2) -> SetWeaponNameDialog.this.setName());

        return builder.create();
    }

    private static class CustomAdapter extends ArrayAdapter<String> {
        public CustomAdapter(Context context, int i, List<String> list) {
            super(context, i, list);
        }

        public CustomAdapter(Context context, int i, String[] strArr) {
            super(context, i, strArr);
        }

        @NonNull
        @Override
        public View getView(final int position, final View convertView, @NonNull final ViewGroup parent) {
            View view2 = super.getView(position, convertView, parent);
            ((TextView) view2).setTypeface(Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL));
            return view2;
        }
    }

    public void setName() {
        final FragmentActivity activity = getActivity();
        if (activity instanceof MainActivity) {
            final MainActivity mainActivity = (MainActivity) activity;
            mainActivity.allData.weaponList.setWeaponName(weaponNumber, weapon_name);
            mainActivity.allData.weaponList.setWeaponRange(weaponNumber, weapon_range);
            mainActivity.allData.weaponList.setWeaponDamageType(weaponNumber, weapon_damage_type);
            mainActivity.allData.weaponList.setWeaponAbility(weaponNumber, abilityModCode);
            mainActivity.allData.weaponList.setWeaponRangeType(weaponNumber, weapon_range_type);
            mainActivity.allData.weaponList.setWeaponHandedType(weaponNumber, weapon_handed_type);
            mainActivity.updateOffenseFragment(true);
        }
    }
}
