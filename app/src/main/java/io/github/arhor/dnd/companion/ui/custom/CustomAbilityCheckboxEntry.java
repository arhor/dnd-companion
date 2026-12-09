package io.github.arhor.dnd.companion.ui.custom;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.domain.CustomRace;

/* JADX INFO: loaded from: classes.dex */
public class CustomAbilityCheckboxEntry extends LinearLayout {
    public CompoundButton.OnCheckedChangeListener abilityCheckedChangeListener;
    CheckBox[] abilityCheckbox;
    LinearLayout abilityLayout1;
    LinearLayout abilityLayout2;
    CustomRace.AbilityScoreBonus abilityScoreBonus;
    int selections;
    TextView title;

    public CustomAbilityCheckboxEntry(Context context) {
        super(context);
        this.abilityCheckbox = new CheckBox[6];
        this.abilityCheckedChangeListener = new CompoundButton.OnCheckedChangeListener() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomAbilityCheckboxEntry.1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                if (z) {
                    CustomAbilityCheckboxEntry.this.selections++;
                    if (CustomAbilityCheckboxEntry.this.selections == CustomAbilityCheckboxEntry.this.abilityScoreBonus.choices) {
                        for (int i = 0; i < 6; i++) {
                            CustomAbilityCheckboxEntry.this.abilityCheckbox[i].setEnabled(CustomAbilityCheckboxEntry.this.abilityCheckbox[i].isChecked());
                        }
                        return;
                    }
                    return;
                }
                if (CustomAbilityCheckboxEntry.this.selections == CustomAbilityCheckboxEntry.this.abilityScoreBonus.choices) {
                    for (int i2 = 0; i2 < 6; i2++) {
                        CustomAbilityCheckboxEntry.this.abilityCheckbox[i2].setEnabled(CustomAbilityCheckboxEntry.this.abilityScoreBonus.bonus[i2] > 0);
                    }
                }
                CustomAbilityCheckboxEntry.this.selections--;
            }
        };
        DefaultSettings(context);
    }

    public CustomAbilityCheckboxEntry(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.abilityCheckbox = new CheckBox[6];
        this.abilityCheckedChangeListener = new CompoundButton.OnCheckedChangeListener() { // from class: io.github.arhor.dnd.companion.ui.custom.CustomAbilityCheckboxEntry.1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                if (z) {
                    CustomAbilityCheckboxEntry.this.selections++;
                    if (CustomAbilityCheckboxEntry.this.selections == CustomAbilityCheckboxEntry.this.abilityScoreBonus.choices) {
                        for (int i = 0; i < 6; i++) {
                            CustomAbilityCheckboxEntry.this.abilityCheckbox[i].setEnabled(CustomAbilityCheckboxEntry.this.abilityCheckbox[i].isChecked());
                        }
                        return;
                    }
                    return;
                }
                if (CustomAbilityCheckboxEntry.this.selections == CustomAbilityCheckboxEntry.this.abilityScoreBonus.choices) {
                    for (int i2 = 0; i2 < 6; i2++) {
                        CustomAbilityCheckboxEntry.this.abilityCheckbox[i2].setEnabled(CustomAbilityCheckboxEntry.this.abilityScoreBonus.bonus[i2] > 0);
                    }
                }
                CustomAbilityCheckboxEntry.this.selections--;
            }
        };
        DefaultSettings(context);
    }

    private void DefaultSettings(Context context) {
        ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.custom_ability_checkbox_array, this, true);
        setOrientation(1);
        this.title = (TextView) getChildAt(0);
        this.abilityLayout1 = (LinearLayout) getChildAt(1);
        this.abilityLayout2 = (LinearLayout) getChildAt(2);
        this.abilityCheckbox[0] = (CheckBox) this.abilityLayout1.getChildAt(0);
        this.abilityCheckbox[1] = (CheckBox) this.abilityLayout1.getChildAt(1);
        this.abilityCheckbox[2] = (CheckBox) this.abilityLayout1.getChildAt(2);
        this.abilityCheckbox[3] = (CheckBox) this.abilityLayout2.getChildAt(0);
        this.abilityCheckbox[4] = (CheckBox) this.abilityLayout2.getChildAt(1);
        this.abilityCheckbox[5] = (CheckBox) this.abilityLayout2.getChildAt(2);
        setType(this.title, 0);
        this.selections = 0;
        for (int i = 0; i < 6; i++) {
            this.abilityCheckbox[i].setOnCheckedChangeListener(this.abilityCheckedChangeListener);
            setType(this.abilityCheckbox[i], 0);
        }
    }

    public void setAbilityScoreBonus(CustomRace.AbilityScoreBonus abilityScoreBonus) {
        if (abilityScoreBonus != null) {
            this.abilityScoreBonus = abilityScoreBonus;
            this.abilityLayout1.setVisibility(abilityScoreBonus.choices > 0 ? 0 : 8);
            this.abilityLayout2.setVisibility(abilityScoreBonus.choices <= 0 ? 8 : 0);
            disableUnusedCheckboxes();
            updateTitle();
        }
    }

    public void disableUnusedCheckboxes() {
        if (this.abilityScoreBonus.choices > 0) {
            for (int i = 0; i < 6; i++) {
                this.abilityCheckbox[i].setEnabled(this.abilityScoreBonus.bonus[i] > 0);
            }
        }
    }

    public void updateTitle() {
        CustomRace.AbilityScoreBonus abilityScoreBonus = this.abilityScoreBonus;
        if (abilityScoreBonus == null || abilityScoreBonus.isEmpty()) {
            return;
        }
        int i = 0;
        String[] strArr = {"Str", "Dex", "Con", "Int", "Wis", "Cha"};
        String[] strArr2 = {"One", "Two", "Three", "Four", "Five"};
        String str = "";
        if (this.abilityScoreBonus.choices > 0) {
            int singleBonus = this.abilityScoreBonus.getSingleBonus();
            if (singleBonus > 0) {
                if (this.abilityScoreBonus.choices < 6) {
                    str = "+" + singleBonus + " to " + strArr2[this.abilityScoreBonus.choices - 1] + ":";
                }
            } else if (singleBonus == 0 || singleBonus == -9994) {
                if (singleBonus == -9994) {
                    ArrayList arrayList = new ArrayList();
                    for (int i2 = 0; i2 < 6; i2++) {
                        String str2 = this.abilityScoreBonus.bonus[i2] + " " + strArr[i2];
                        if (this.abilityScoreBonus.bonus[i2] > 0) {
                            str2 = "+" + str2;
                        }
                        arrayList.add(str2);
                    }
                    while (i < arrayList.size()) {
                        if (str.length() > 0) {
                            str = str + ", ";
                            if (i == arrayList.size() - 1) {
                                str = str + "or ";
                            }
                        }
                        str = str + arrayList.get(i);
                        i++;
                    }
                }
            } else if (this.abilityScoreBonus.choices < 6) {
                str = singleBonus + " to " + strArr2[this.abilityScoreBonus.choices - 1] + ":";
            }
        } else {
            String str3 = "";
            while (i < 6) {
                if (this.abilityScoreBonus.bonus[i] != 0 && this.abilityScoreBonus.bonus[i] != -9994) {
                    if (str3.length() > 0) {
                        str3 = str3 + ", ";
                    }
                    str3 = str3 + (this.abilityScoreBonus.bonus[i] > 0 ? "+" : "") + this.abilityScoreBonus.bonus[i] + " " + strArr[i];
                }
                i++;
            }
            str = str3;
        }
        this.title.setText(str);
    }

    public void setType(TextView textView, int i) {
        textView.setTypeface(Typeface.create(Typeface.SANS_SERIF, i));
    }

    public List<Integer> getSelections() {
        ArrayList arrayList = new ArrayList();
        if (this.abilityScoreBonus.choices > 0) {
            for (int i = 0; i < 6; i++) {
                if (this.abilityCheckbox[i].isChecked()) {
                    arrayList.add(Integer.valueOf(i));
                }
            }
        }
        return arrayList;
    }

    public void setSelections(List<Integer> list) {
        if (this.abilityScoreBonus.choices > 0) {
            for (int i = 0; i < list.size(); i++) {
                int iIntValue = list.get(i).intValue();
                if (iIntValue >= 0 && iIntValue < 6) {
                    this.abilityCheckbox[iIntValue].setChecked(true);
                }
            }
        }
    }
}
