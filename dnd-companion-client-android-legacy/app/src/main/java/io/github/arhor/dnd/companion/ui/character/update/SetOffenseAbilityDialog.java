package io.github.arhor.dnd.companion.ui.character.update;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.fragment.app.DialogFragment;

import java.util.ArrayList;
import java.util.List;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.domain.Character;
import io.github.arhor.dnd.companion.domain.CustomData;
import io.github.arhor.dnd.companion.ui.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public class SetOffenseAbilityDialog extends DialogFragment {
    private final AdapterView.OnItemSelectedListener abilityItemSelectedListener = new AdapterView.OnItemSelectedListener() { // from class: io.github.arhor.dnd.companion.ui.SetOffenseAbilityDialog.4
        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            SetOffenseAbilityDialog.this.abilityModCode = i;
        }
    };
    private final AdapterView.OnItemSelectedListener resourceItemSelectedListener = new AdapterView.OnItemSelectedListener() { // from class: io.github.arhor.dnd.companion.ui.SetOffenseAbilityDialog.5
        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            CustomData.ResourceEntry resourceEntry;
            SetOffenseAbilityDialog.this.resourceCode = i;
            int i2 = SetOffenseAbilityDialog.this.resourceCode - 1;
            Log.i("Adapter", i + ": " + i2);
            SetOffenseAbilityDialog.this.remove_resource_button.setEnabled(i2 >= 0);
            SetOffenseAbilityDialog.this.remove_resource_button.setAlpha(i2 >= 0 ? 1.0f : 0.3f);
            SetOffenseAbilityDialog.this.name_textView.setEnabled(i2 >= 0);
            SetOffenseAbilityDialog.this.name_editText.setEnabled(i2 >= 0);
            SetOffenseAbilityDialog.this.display_textView.setEnabled(i2 >= 0);
            SetOffenseAbilityDialog.this.display_editText.setEnabled(i2 >= 0);
            SetOffenseAbilityDialog.this.max_editText.setEnabled(i2 >= 0);
            SetOffenseAbilityDialog.this.max_textView.setEnabled(i2 >= 0);
            SetOffenseAbilityDialog.this.dice_editText.setEnabled(i2 >= 0);
            SetOffenseAbilityDialog.this.dice_textView.setEnabled(i2 >= 0);
            SetOffenseAbilityDialog.this.regain_short_textView.setEnabled(i2 >= 0);
            SetOffenseAbilityDialog.this.regain_short_editText.setEnabled(i2 >= 0);
            SetOffenseAbilityDialog.this.regain_long_textView.setEnabled(i2 >= 0);
            SetOffenseAbilityDialog.this.regain_long_editText.setEnabled(i2 >= 0);
            SetOffenseAbilityDialog.this.reset_title.setEnabled(i2 >= 0);
            SetOffenseAbilityDialog.this.reset_short_button.setEnabled(i2 >= 0);
            SetOffenseAbilityDialog.this.reset_long_button.setEnabled(i2 >= 0);
            SetOffenseAbilityDialog.this.reset_never_button.setEnabled(i2 >= 0);
            SetOffenseAbilityDialog.this.spendable_button.setEnabled(i2 >= 0);
            SetOffenseAbilityDialog.this.static_button.setEnabled(i2 >= 0);
            if (i2 >= 0 && i2 < SetOffenseAbilityDialog.this.entryList.size() && (resourceEntry = SetOffenseAbilityDialog.this.entryList.get(i2)) != null) {
                SetOffenseAbilityDialog.this.maxValue = resourceEntry.max;
                SetOffenseAbilityDialog.this.diceSize = resourceEntry.dieSize;
                SetOffenseAbilityDialog.this.customName = resourceEntry.name;
                SetOffenseAbilityDialog.this.displayName = resourceEntry.getDisplayName();
                SetOffenseAbilityDialog.this.shortRest = resourceEntry.restoreShort;
                SetOffenseAbilityDialog.this.longRest = resourceEntry.restoreLong;
                SetOffenseAbilityDialog.this.resetType = resourceEntry.reset;
                SetOffenseAbilityDialog.this.spendableCode = resourceEntry.typeCode;
                if (SetOffenseAbilityDialog.this.resetType == 0) {
                    SetOffenseAbilityDialog.this.reset_radioGroup.check(SetOffenseAbilityDialog.this.reset_never_button.getId());
                } else if (SetOffenseAbilityDialog.this.resetType == 1) {
                    SetOffenseAbilityDialog.this.reset_radioGroup.check(SetOffenseAbilityDialog.this.reset_short_button.getId());
                } else {
                    SetOffenseAbilityDialog.this.reset_radioGroup.check(SetOffenseAbilityDialog.this.reset_long_button.getId());
                }
                if (SetOffenseAbilityDialog.this.spendableCode == 0) {
                    SetOffenseAbilityDialog.this.spend_radioGroup.check(SetOffenseAbilityDialog.this.spendable_button.getId());
                } else {
                    SetOffenseAbilityDialog.this.spend_radioGroup.check(SetOffenseAbilityDialog.this.static_button.getId());
                }
                SetOffenseAbilityDialog.this.name_editText.setText(SetOffenseAbilityDialog.this.customName);
                SetOffenseAbilityDialog.this.display_editText.setText(SetOffenseAbilityDialog.this.displayName);
            }
            SetOffenseAbilityDialog.this.updateTextBoxes();
        }
    };
    private final RadioGroup.OnCheckedChangeListener resetResourceChangeListener = new RadioGroup.OnCheckedChangeListener() { // from class: io.github.arhor.dnd.companion.ui.SetOffenseAbilityDialog.6
        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            if (i == SetOffenseAbilityDialog.this.reset_short_button.getId()) {
                SetOffenseAbilityDialog.this.resetType = 1;
            } else if (i == SetOffenseAbilityDialog.this.reset_long_button.getId()) {
                SetOffenseAbilityDialog.this.resetType = 2;
            } else {
                SetOffenseAbilityDialog.this.resetType = 0;
            }
            SetOffenseAbilityDialog.this.regain_short_editText.setEnabled(SetOffenseAbilityDialog.this.resetType != 1);
            SetOffenseAbilityDialog.this.regain_long_editText.setEnabled(SetOffenseAbilityDialog.this.resetType == 0);
            SetOffenseAbilityDialog.this.short_layout.setAlpha(SetOffenseAbilityDialog.this.resetType != 1 ? 1.0f : 0.3f);
            SetOffenseAbilityDialog.this.long_layout.setAlpha(SetOffenseAbilityDialog.this.resetType != 0 ? 0.3f : 1.0f);
        }
    };
    private final RadioGroup.OnCheckedChangeListener spendResourceChangeListener = new RadioGroup.OnCheckedChangeListener() { // from class: io.github.arhor.dnd.companion.ui.SetOffenseAbilityDialog.7
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            boolean isSpendable = i == SetOffenseAbilityDialog.this.spendable_button.getId();
            SetOffenseAbilityDialog.this.spendableCode = isSpendable ? 1 : 0;
            SetOffenseAbilityDialog.this.enableResetLayout(isSpendable);
        }
    };
    private final TextWatcher resourceNumberChangeListener = new TextWatcher() { // from class: io.github.arhor.dnd.companion.ui.SetOffenseAbilityDialog.8
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            int i4;
            try {
                i4 = Integer.parseInt(charSequence.toString());
            } catch (NumberFormatException unused) {
                i4 = 0;
            }
            if (charSequence.hashCode() == SetOffenseAbilityDialog.this.max_editText.getText().hashCode()) {
                SetOffenseAbilityDialog.this.maxValue = i4;
                return;
            }
            if (charSequence.hashCode() == SetOffenseAbilityDialog.this.dice_editText.getText().hashCode()) {
                SetOffenseAbilityDialog.this.diceSize = i4;
            } else if (charSequence.hashCode() == SetOffenseAbilityDialog.this.regain_short_editText.getText().hashCode()) {
                SetOffenseAbilityDialog.this.shortRest = i4;
            } else if (charSequence.hashCode() == SetOffenseAbilityDialog.this.regain_long_editText.getText().hashCode()) {
                SetOffenseAbilityDialog.this.longRest = i4;
            }
        }
    };
    private final TextWatcher customNameChangeListener = new TextWatcher() { // from class: io.github.arhor.dnd.companion.ui.SetOffenseAbilityDialog.9
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            try {
                SetOffenseAbilityDialog.this.customName = charSequence.toString();
            } catch (NumberFormatException unused) {
                SetOffenseAbilityDialog.this.customName = "Resource";
            }
        }
    };
    int abilityModCode;
    Spinner ability_spinner;
    TextView ability_title;
    ImageButton add_resource_button;
    public Character allData;
    String customName;
    int diceSize;
    EditText dice_editText;
    LinearLayout dice_layout;
    TextView dice_textView;
    String displayName;
    EditText display_editText;
    TextView display_textView;
    int longRest;
    LinearLayout long_layout;
    int maxValue;
    EditText max_editText;
    LinearLayout max_layout;
    TextView max_textView;
    EditText name_editText;
    LinearLayout name_layout;
    TextView name_textView;
    EditText regain_long_editText;
    TextView regain_long_textView;
    EditText regain_short_editText;
    TextView regain_short_textView;
    ImageButton remove_resource_button;
    int resetType;
    LinearLayout reset_layout;
    RadioButton reset_long_button;
    RadioButton reset_never_button;
    RadioGroup reset_radioGroup;
    RadioButton reset_short_button;
    TextView reset_title;
    int resourceCode;
    LinearLayout resource_layouts;
    Spinner resource_spinner;
    TextView resource_title;
    int shortRest;
    LinearLayout short_layout;
    RadioGroup spend_radioGroup;
    int spendableCode;
    RadioButton spendable_button;
    RadioButton static_button;
    List<String> resourceNames = new ArrayList();
    List<CustomData.ResourceEntry> entryList = new ArrayList();

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(getActivity(), R.style.CharacterDialog));
        View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.set_offense_ability_dialog, null);
        builder.setView(viewInflate);
        final MainActivity mainActivity = (MainActivity) getActivity();
        if (mainActivity != null) {
            List<String> listOfResourcesToDisplay = mainActivity.allData.getListOfResourcesToDisplay();
            this.resourceNames = listOfResourcesToDisplay;
            listOfResourcesToDisplay.add(0, "None");
            this.entryList = mainActivity.allData.customData.getResourceList();
        }
        this.ability_spinner = viewInflate.findViewById(R.id.ability_spinner);
        ArrayAdapter<CharSequence> arrayAdapterCreateFromResource = CustomAdapter.createFromResource(getActivity(), R.array.ability_array, R.layout.simpler_spinner_item);
        arrayAdapterCreateFromResource.setDropDownViewResource(R.layout.simpler_spinner_dropdown_item);
        this.ability_spinner.setAdapter(arrayAdapterCreateFromResource);
        this.resource_spinner = viewInflate.findViewById(R.id.resource_shown_spinner);
        CustomAdapter customAdapter = new CustomAdapter(viewInflate.getContext(), R.layout.simpler_spinner_item, this.resourceNames);
        customAdapter.setDropDownViewResource(R.layout.simpler_spinner_dropdown_item);
        this.resource_spinner.setAdapter(customAdapter);
        this.max_layout = viewInflate.findViewById(R.id.resource_max_layout);
        this.dice_layout = viewInflate.findViewById(R.id.resource_die_size_layout);
        this.name_layout = viewInflate.findViewById(R.id.resource_name_layout);
        this.short_layout = viewInflate.findViewById(R.id.short_resource_layout);
        this.long_layout = viewInflate.findViewById(R.id.long_resource_layout);
        this.resource_layouts = viewInflate.findViewById(R.id.resource_master_layout);
        this.reset_layout = viewInflate.findViewById(R.id.reset_layout);
        this.reset_radioGroup = viewInflate.findViewById(R.id.resource_reset_radioGroup);
        this.spend_radioGroup = viewInflate.findViewById(R.id.spend_radioGroup);
        this.ability_title = viewInflate.findViewById(R.id.offense_ability_mod_title_textView);
        this.resource_title = viewInflate.findViewById(R.id.offense_resource_shown_title_textView);
        this.reset_title = viewInflate.findViewById(R.id.reset_resource_title_textView);
        this.max_textView = viewInflate.findViewById(R.id.resource_max_textView);
        this.dice_textView = viewInflate.findViewById(R.id.resource_die_size_textView);
        this.name_textView = viewInflate.findViewById(R.id.resource_name_textView);
        this.display_textView = viewInflate.findViewById(R.id.resource_abreviation_textView);
        this.regain_short_textView = viewInflate.findViewById(R.id.regain_resource_short_textView);
        this.regain_long_textView = viewInflate.findViewById(R.id.regain_resource_long_textView);
        this.max_editText = viewInflate.findViewById(R.id.resource_max_editText);
        this.dice_editText = viewInflate.findViewById(R.id.resource_die_size_editText);
        this.name_editText = viewInflate.findViewById(R.id.resource_name_editText);
        this.display_editText = viewInflate.findViewById(R.id.resource_abreviation_editText);
        this.regain_short_editText = viewInflate.findViewById(R.id.regain_resource_short_editText);
        this.regain_long_editText = viewInflate.findViewById(R.id.regain_resource_long_editText);
        this.add_resource_button = viewInflate.findViewById(R.id.add_resource_button);
        this.remove_resource_button = viewInflate.findViewById(R.id.remove_resource_button);
        this.reset_short_button = viewInflate.findViewById(R.id.short_reset_radioButton);
        this.reset_long_button = viewInflate.findViewById(R.id.long_reset_radioButton);
        this.reset_never_button = viewInflate.findViewById(R.id.never_reset_radioButton);
        this.spendable_button = viewInflate.findViewById(R.id.spendable_radioButton);
        this.static_button = viewInflate.findViewById(R.id.static_radioButton);
        mainActivity.setTextStyle(this.ability_title, 1);
        mainActivity.setTextStyle(this.resource_title, 1);
        mainActivity.setTextStyle(this.reset_title, 0);
        mainActivity.setTextStyle(this.max_textView, 0);
        mainActivity.setTextStyle(this.dice_textView, 0);
        mainActivity.setTextStyle(this.name_textView, 0);
        mainActivity.setTextStyle(this.display_textView, 0);
        mainActivity.setTextStyle(this.regain_short_textView, 0);
        mainActivity.setTextStyle(this.regain_long_textView, 0);
        mainActivity.setTextStyle(this.max_editText, 0);
        mainActivity.setTextStyle(this.dice_editText, 0);
        mainActivity.setTextStyle(this.name_editText, 0);
        mainActivity.setTextStyle(this.display_editText, 0);
        mainActivity.setTextStyle(this.regain_short_editText, 0);
        mainActivity.setTextStyle(this.regain_long_editText, 0);
        mainActivity.setTextStyle(this.reset_short_button, 0);
        mainActivity.setTextStyle(this.reset_long_button, 0);
        mainActivity.setTextStyle(this.reset_never_button, 0);
        mainActivity.setTextStyle(this.spendable_button, 0);
        mainActivity.setTextStyle(this.static_button, 0);
        int i = mainActivity.allData.offenseAbilityDisplay;
        this.abilityModCode = i;
        this.ability_spinner.setSelection(i);
        this.resource_spinner.setOnItemSelectedListener(this.resourceItemSelectedListener);
        CustomData.ResourceEntry resourceEntryWithDisplayCode = mainActivity.allData.customData.getResourceEntryWithDisplayCode(303);
        if (resourceEntryWithDisplayCode != null) {
            this.maxValue = resourceEntryWithDisplayCode.max;
            this.diceSize = resourceEntryWithDisplayCode.dieSize;
            this.customName = resourceEntryWithDisplayCode.name;
            this.displayName = resourceEntryWithDisplayCode.getDisplayName();
            this.shortRest = resourceEntryWithDisplayCode.restoreShort;
            this.longRest = resourceEntryWithDisplayCode.restoreLong;
            this.resetType = resourceEntryWithDisplayCode.reset;
            this.spendableCode = resourceEntryWithDisplayCode.typeCode;
            int iIndexOf = this.entryList.indexOf(resourceEntryWithDisplayCode) + 1;
            this.resourceCode = iIndexOf;
            if (iIndexOf < 0 || iIndexOf >= this.resourceNames.size()) {
                this.resourceCode = 0;
            }
        }
        updateTextBoxes();
        this.resource_spinner.setSelection(this.resourceCode);
        this.ability_spinner.setOnItemSelectedListener(this.abilityItemSelectedListener);
        this.max_editText.addTextChangedListener(this.resourceNumberChangeListener);
        this.dice_editText.addTextChangedListener(this.resourceNumberChangeListener);
        this.regain_short_editText.addTextChangedListener(this.resourceNumberChangeListener);
        this.regain_long_editText.addTextChangedListener(this.resourceNumberChangeListener);
        this.name_editText.addTextChangedListener(this.customNameChangeListener);
        this.add_resource_button.setOnClickListener(new View.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.SetOffenseAbilityDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                mainActivity.allData.customData.addNewCustomResource();
                SetOffenseAbilityDialog.this.resourceNames = mainActivity.allData.getListOfResourcesToDisplay();
                SetOffenseAbilityDialog.this.resourceNames.add(0, "None");
                CustomAdapter customAdapter2 = SetOffenseAbilityDialog.this.new CustomAdapter(view.getContext(), R.layout.simpler_spinner_item, SetOffenseAbilityDialog.this.resourceNames);
                customAdapter2.setDropDownViewResource(R.layout.simpler_spinner_dropdown_item);
                SetOffenseAbilityDialog.this.resource_spinner.setAdapter(customAdapter2);
                SetOffenseAbilityDialog.this.resource_spinner.setSelection(SetOffenseAbilityDialog.this.resource_spinner.getCount() - 1);
            }
        });
        this.remove_resource_button.setOnClickListener(new View.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.SetOffenseAbilityDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(final View view) {
                final int selectedItemPosition = SetOffenseAbilityDialog.this.resource_spinner.getSelectedItemPosition();
                if (selectedItemPosition > 0) {
                    final String string = SetOffenseAbilityDialog.this.resource_spinner.getSelectedItem().toString();
                    new AlertDialog.Builder(new ContextThemeWrapper(view.getContext(), R.style.CharacterDialog)).setTitle("Remove " + string + "?").setPositiveButton(R.string.alert_dialog_remove, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.SetOffenseAbilityDialog.2.2
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i2) {
                            mainActivity.allData.customData.removeCustomResourceWithName(string);
                            SetOffenseAbilityDialog.this.resourceNames = mainActivity.allData.getListOfResourcesToDisplay();
                            SetOffenseAbilityDialog.this.resourceNames.add(0, "None");
                            CustomAdapter customAdapter2 = SetOffenseAbilityDialog.this.new CustomAdapter(view.getContext(), R.layout.simpler_spinner_item, SetOffenseAbilityDialog.this.resourceNames);
                            customAdapter2.setDropDownViewResource(R.layout.simpler_spinner_dropdown_item);
                            SetOffenseAbilityDialog.this.resource_spinner.setAdapter(customAdapter2);
                            SetOffenseAbilityDialog.this.resource_spinner.setSelection(selectedItemPosition - 1);
                        }
                    }).setNegativeButton(R.string.alert_dialog_cancel, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.SetOffenseAbilityDialog.2.1
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i2) {
                        }
                    }).show();
                }
            }
        });
        this.reset_radioGroup.setOnCheckedChangeListener(this.resetResourceChangeListener);
        int i2 = this.resetType;
        if (i2 == 0) {
            this.reset_radioGroup.check(this.reset_never_button.getId());
        } else if (i2 == 1) {
            this.reset_radioGroup.check(this.reset_short_button.getId());
        } else {
            this.reset_radioGroup.check(this.reset_long_button.getId());
        }
        this.spend_radioGroup.setOnCheckedChangeListener(this.spendResourceChangeListener);
        if (this.spendableCode == 0) {
            this.spend_radioGroup.check(this.spendable_button.getId());
        } else {
            this.spend_radioGroup.check(this.static_button.getId());
        }
        builder.setPositiveButton(R.string.alert_dialog_ok, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.SetOffenseAbilityDialog.3
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i3) {
                SetOffenseAbilityDialog.this.setName();
            }
        });
        return builder.create();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTextBoxes() {
        int i = this.diceSize;
        String string = i > 0 ? Integer.toString(i) : "";
        int i2 = this.maxValue;
        String string2 = i2 >= 0 ? Integer.toString(i2) : "";
        int i3 = this.shortRest;
        String string3 = i3 >= 0 ? Integer.toString(i3) : "";
        int i4 = this.longRest;
        String string4 = i4 >= 0 ? Integer.toString(i4) : "";
        this.dice_editText.setText(string);
        this.max_editText.setText(string2);
        this.regain_short_editText.setText(string3);
        this.regain_long_editText.setText(string4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enableResetLayout(boolean z) {
        this.reset_layout.setAlpha(z ? 1.0f : 0.3f);
        this.reset_radioGroup.setEnabled(z);
        this.regain_short_editText.setEnabled(z);
        this.regain_long_editText.setEnabled(z);
        this.reset_short_button.setEnabled(z);
        this.reset_long_button.setEnabled(z);
        this.reset_never_button.setEnabled(z);
        boolean z2 = false;
        this.short_layout.setEnabled(z && this.resetType != 1);
        LinearLayout linearLayout = this.long_layout;
        if (z && this.resetType == 0) {
            z2 = true;
        }
        linearLayout.setEnabled(z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setName() {
        MainActivity mainActivity = (MainActivity) getActivity();
        int i = this.resourceCode;
        if (i > 0) {
            this.entryList.get(i - 1).max = this.maxValue;
            this.entryList.get(this.resourceCode - 1).dieSize = this.diceSize;
            this.entryList.get(this.resourceCode - 1).name = this.customName;
            this.entryList.get(this.resourceCode - 1).displayName = this.display_editText.getText().toString();
            this.entryList.get(this.resourceCode - 1).restoreShort = this.shortRest;
            this.entryList.get(this.resourceCode - 1).restoreLong = this.longRest;
            this.entryList.get(this.resourceCode - 1).reset = this.resetType;
            this.entryList.get(this.resourceCode - 1).typeCode = this.spendableCode;
            CustomData.ResourceEntry resourceEntryWithDisplayCode = mainActivity.allData.customData.getResourceEntryWithDisplayCode(303);
            if (resourceEntryWithDisplayCode != null) {
                resourceEntryWithDisplayCode.displayCode = -1;
            }
            this.entryList.get(this.resourceCode - 1).displayCode = 303;
        } else {
            CustomData.ResourceEntry resourceEntryWithDisplayCode2 = mainActivity.allData.customData.getResourceEntryWithDisplayCode(303);
            if (resourceEntryWithDisplayCode2 != null) {
                resourceEntryWithDisplayCode2.displayCode = -1;
            }
        }
        mainActivity.allData.offenseAbilityDisplay = this.abilityModCode;
        mainActivity.updateOffenseFragment(true);
    }

    private class CustomAdapter extends ArrayAdapter<String> {
        public CustomAdapter(Context context, int i, List<String> list) {
            super(context, i, list);
        }

        public CustomAdapter(Context context, int i, int i2) {
            super(context, i, i2);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            View view2 = super.getView(i, view, viewGroup);
            ((TextView) view2).setTypeface(Typeface.create(Typeface.SANS_SERIF, 0));
            return view2;
        }
    }
}
