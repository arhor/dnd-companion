package io.github.arhor.dnd.companion.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import java.lang.reflect.Array;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.domain.AttackPane;
import io.github.arhor.dnd.companion.domain.CustomData;

/* JADX INFO: loaded from: classes.dex */
public class OffenseFragment extends Fragment {
    private final View.OnClickListener newWeaponClickListener = new View.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.OffenseFragment.1
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MainActivity mainActivity = (MainActivity) OffenseFragment.this.getActivity();
            if (mainActivity.allData.weaponList.weaponCount < OffenseFragment.this.TOTAL_WEAPONS) {
                mainActivity.onOffenseNewWeaponButtonPress();
            }
        }
    };
    private final View.OnClickListener removeWeaponClickListener = new View.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.OffenseFragment.2
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MainActivity mainActivity = (MainActivity) OffenseFragment.this.getActivity();
            String resourceEntryName = OffenseFragment.this.getResources().getResourceEntryName(view.getId());
            int i = Integer.parseInt(resourceEntryName.substring(6, resourceEntryName.indexOf(95))) - 1;
            mainActivity.onRemoveWeaponButtonPress(i, OffenseFragment.this.attackButtons[i][0].getText().toString());
        }
    };
    private final View.OnLongClickListener offenseAbilityLongClickListener = new View.OnLongClickListener() { // from class: io.github.arhor.dnd.companion.ui.OffenseFragment.3
        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            ((MainActivity) OffenseFragment.this.getActivity()).onOffenseAbilityButtonPress();
            return true;
        }
    };
    private final View.OnLongClickListener offenseProficiencyLongClickListener = new View.OnLongClickListener() { // from class: io.github.arhor.dnd.companion.ui.OffenseFragment.4
        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            ((MainActivity) OffenseFragment.this.getActivity()).onOffenseProficiencyButtonPress();
            return false;
        }
    };
    private final View.OnClickListener thirdButtonClickListener = new View.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.OffenseFragment.5
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((MainActivity) OffenseFragment.this.getActivity()).onOffenseResourceButtonPress();
        }
    };
    private final View.OnLongClickListener editWeaponLongClickListener = new View.OnLongClickListener() { // from class: io.github.arhor.dnd.companion.ui.OffenseFragment.6
        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            MainActivity mainActivity = (MainActivity) OffenseFragment.this.getActivity();
            String resourceEntryName = OffenseFragment.this.getResources().getResourceEntryName(view.getId());
            int iIndexOf = resourceEntryName.indexOf(95);
            int i = Integer.parseInt(resourceEntryName.substring(6, iIndexOf)) - 1;
            String strSubstring = resourceEntryName.substring(iIndexOf + 1, iIndexOf + 5);
            if (strSubstring.equals("atta")) {
                mainActivity.onOffenseWeaponAttackButtonPress(i);
                return false;
            }
            if (strSubstring.equals("dama")) {
                mainActivity.onOffenseWeaponDamageButtonPress(i);
                return false;
            }
            mainActivity.onOffenseWeaponNameButtonPress(i);
            return false;
        }
    };
    OffenseFragment actualPage;
    Button attack_ability_mod_button;
    TextView attack_ability_mod_textView;
    Button new_attack_button;
    ScrollView offense_scrollView;
    Button proficiency_bonus_button;
    TextView proficiency_bonus_textView;
    Button third_button;
    TextView third_textView;
    int weaponAttackWidth1;
    int weaponAttackWidth2;
    int weaponDamageWidth1;
    int weaponDamageWidth2;
    int weaponDamageWidth3;
    int weaponHeight;
    Button[][] attackButtons = (Button[][]) Array.newInstance(Button.class, 10, 6);
    RelativeLayout[] attackLayouts = new RelativeLayout[10];
    RelativeLayout[] box_layouts = new RelativeLayout[3];
    int TOTAL_WEAPONS = 10;
    boolean wrap_mirror = false;
    int wrap_position = -1;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String displayName;
        int i;
        int i2;
        int i3;
        int i4 = 0;
        View viewInflate = layoutInflater.inflate(R.layout.offense_fragment, viewGroup, false);
        MainActivity mainActivity = (MainActivity) getActivity();
        int i5 = 0;
        while (i5 < this.TOTAL_WEAPONS) {
            int i6 = i5 + 1;
            this.attackLayouts[i5] = viewInflate.findViewById(getResources().getIdentifier("weapon" + i6 + "_relative", "id", getActivity().getPackageName()));
            this.attackButtons[i5][0] = viewInflate.findViewById(getResources().getIdentifier("weapon" + i6 + "_name_button", "id", getActivity().getPackageName()));
            this.attackButtons[i5][0].setOnLongClickListener(this.editWeaponLongClickListener);
            this.attackButtons[i5][1] = viewInflate.findViewById(getResources().getIdentifier("weapon" + i6 + "_range_button", "id", getActivity().getPackageName()));
            this.attackButtons[i5][1].setOnLongClickListener(this.editWeaponLongClickListener);
            this.attackButtons[i5][2] = viewInflate.findViewById(getResources().getIdentifier("weapon" + i6 + "_crit_button", "id", getActivity().getPackageName()));
            this.attackButtons[i5][2].setOnLongClickListener(this.editWeaponLongClickListener);
            this.attackButtons[i5][3] = viewInflate.findViewById(getResources().getIdentifier("weapon" + i6 + "_attack_bonus_button", "id", getActivity().getPackageName()));
            this.attackButtons[i5][3].setOnLongClickListener(this.editWeaponLongClickListener);
            this.attackButtons[i5][4] = viewInflate.findViewById(getResources().getIdentifier("weapon" + i6 + "_damage_button", "id", getActivity().getPackageName()));
            this.attackButtons[i5][4].setOnLongClickListener(this.editWeaponLongClickListener);
            this.attackButtons[i5][5] = viewInflate.findViewById(getResources().getIdentifier("weapon" + i6 + "_remove_button", "id", getActivity().getPackageName()));
            this.attackButtons[i5][5].setOnClickListener(this.removeWeaponClickListener);
            i5 = i6;
        }
        this.offense_scrollView = viewInflate.findViewById(R.id.offense_scrollView);
        this.proficiency_bonus_textView = viewInflate.findViewById(R.id.proficiency_textView);
        this.attack_ability_mod_textView = viewInflate.findViewById(R.id.ability_textView);
        this.third_textView = viewInflate.findViewById(R.id.offense_third_display_textView);
        this.proficiency_bonus_button = viewInflate.findViewById(R.id.offense_proficiency_button);
        this.attack_ability_mod_button = viewInflate.findViewById(R.id.offense_stat_button);
        this.third_button = viewInflate.findViewById(R.id.offense_third_display_button);
        this.new_attack_button = viewInflate.findViewById(R.id.new_weapon_button);
        this.box_layouts[0] = viewInflate.findViewById(R.id.offense_display1_layout);
        this.box_layouts[1] = viewInflate.findViewById(R.id.offense_display2_layout);
        this.box_layouts[2] = viewInflate.findViewById(R.id.offense_display3_layout);
        this.proficiency_bonus_button.setOnLongClickListener(this.offenseProficiencyLongClickListener);
        this.attack_ability_mod_button.setOnLongClickListener(this.offenseAbilityLongClickListener);
        this.third_button.setOnLongClickListener(this.offenseAbilityLongClickListener);
        this.third_button.setOnClickListener(this.thirdButtonClickListener);
        this.new_attack_button.setOnClickListener(this.newWeaponClickListener);
        mainActivity.setTextStyle(this.proficiency_bonus_textView, 0);
        mainActivity.setTextStyle(this.attack_ability_mod_textView, 0);
        mainActivity.setTextStyle(this.third_textView, 0);
        mainActivity.setTextStyle(this.proficiency_bonus_button, 1);
        mainActivity.setTextStyle(this.attack_ability_mod_button, 1);
        mainActivity.setTextStyle(this.third_button, 1);
        mainActivity.setTextStyle(this.new_attack_button, 0);
        for (int i7 = 0; i7 < this.TOTAL_WEAPONS; i7++) {
            for (int i8 = 0; i8 < 6; i8++) {
                mainActivity.setTextStyle(this.attackButtons[i7][i8], 0);
            }
        }
        this.weaponHeight = (int) getResources().getDimension(R.dimen.weapon_button_height);
        this.weaponDamageWidth1 = (int) getResources().getDimension(R.dimen.weapon_damage_width1);
        this.weaponDamageWidth2 = (int) getResources().getDimension(R.dimen.weapon_damage_width2);
        this.weaponDamageWidth3 = (int) getResources().getDimension(R.dimen.weapon_damage_width3);
        this.weaponAttackWidth1 = (int) getResources().getDimension(R.dimen.weapon_attack_width1);
        this.weaponAttackWidth2 = (int) getResources().getDimension(R.dimen.weapon_attack_width2);
        initializeOffenseButtons();
        updateOffenseButtons(mainActivity.allData.proficiencyBonus, mainActivity.allData.offenseAbilityDisplay, mainActivity.allData.abilityScores.getMod(mainActivity.allData.offenseAbilityDisplay));
        CustomData.ResourceEntry resourceEntryWithDisplayCode = mainActivity.allData.customData.getResourceEntryWithDisplayCode(303);
        if (resourceEntryWithDisplayCode == null) {
            displayName = "";
            i = 0;
            i2 = 0;
        } else {
            if (resourceEntryWithDisplayCode.typeCode == 0) {
                i3 = resourceEntryWithDisplayCode.current;
            } else {
                i3 = resourceEntryWithDisplayCode.max;
            }
            int i9 = resourceEntryWithDisplayCode.dieSize;
            displayName = resourceEntryWithDisplayCode.getDisplayName();
            i = i3;
            i4 = 1000;
            i2 = i9;
        }
        updateThirdOffenseButton(i4, i, i2, displayName);
        updateWeaponLayouts(mainActivity.allData.weaponList.weaponCount);
        if (bundle != null) {
            boolean z = bundle.getBoolean("wrap_mirror");
            this.wrap_mirror = z;
            if (!z) {
                mainActivity.offense_fragment = this;
            }
        }
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("wrap_mirror", this.wrap_mirror);
        bundle.putInt("wrap_position", this.wrap_position);
    }

    public void setWeaponButtons(int i, String str, String str2, String str3, String str4, String str5, int i2) {
        this.attackButtons[i][0].setText(str);
        this.attackButtons[i][1].setText(str2);
        this.attackButtons[i][2].setText(str3);
        this.attackButtons[i][3].setText(str4);
        this.attackButtons[i][4].setText(str5);
        setWeaponDamageButtonSize(i, i2);
    }

    private void setWeaponDamageButtonSize(int i, int i2) {
        int i3 = this.weaponHeight;
        if (i2 == 1) {
            this.attackButtons[i][3].setLayoutParams(new LinearLayout.LayoutParams(this.weaponAttackWidth1, i3));
            this.attackButtons[i][4].setLayoutParams(new LinearLayout.LayoutParams(this.weaponDamageWidth1, i3));
            return;
        }
        if (i2 == 2) {
            this.attackButtons[i][3].setLayoutParams(new LinearLayout.LayoutParams(this.weaponAttackWidth1, i3));
            this.attackButtons[i][4].setLayoutParams(new LinearLayout.LayoutParams(this.weaponDamageWidth2, i3));
            return;
        }
        if (i2 == 3) {
            this.attackButtons[i][3].setLayoutParams(new LinearLayout.LayoutParams(this.weaponAttackWidth1, i3));
            this.attackButtons[i][4].setLayoutParams(new LinearLayout.LayoutParams(this.weaponDamageWidth2, i3));
            return;
        }
        this.attackButtons[i][3].setLayoutParams(new LinearLayout.LayoutParams(this.weaponAttackWidth2, i3));
        this.attackButtons[i][4].setLayoutParams(new LinearLayout.LayoutParams(this.weaponDamageWidth3, i3));
    }

    public void updateWeaponLayouts(int i) {
        int i2;
        int i3 = 0;
        while (true) {
            i2 = this.TOTAL_WEAPONS;
            if (i3 >= i2) {
                break;
            }
            if (i3 < i) {
                this.attackLayouts[i3].setVisibility(0);
            } else {
                this.attackLayouts[i3].setVisibility(8);
            }
            i3++;
        }
        if (i == i2) {
            this.new_attack_button.setVisibility(8);
        } else {
            this.new_attack_button.setVisibility(0);
        }
    }

    public void updateOffenseButtons(int i, int i2, int i3) {
        String str;
        this.proficiency_bonus_textView.setText("+" + i);
        if (i2 == 0) {
            str = "Strength";
        } else if (i2 == 1) {
            str = "Dexterity";
        } else if (i2 == 2) {
            str = "Constitution";
        } else if (i2 == 3) {
            str = "Intelligence";
        } else if (i2 == 4) {
            str = "Wisdom";
        } else {
            str = "Charisma";
        }
        String string = Integer.toString(i3);
        if (i3 > 0) {
            string = "+" + string;
        }
        this.attack_ability_mod_textView.setText(string);
        this.attack_ability_mod_button.setText(str);
    }

    public void updateThirdOffenseButton(int i, int i2, int i3, String str) {
        String string;
        if (i <= 0) {
            this.box_layouts[2].setVisibility(8);
            return;
        }
        this.box_layouts[2].setVisibility(0);
        if (i2 < 0) {
            string = "";
        } else {
            string = Integer.toString(i2);
        }
        if (i >= 1000) {
            if (i3 > 0) {
                string = string + "d" + i3;
            }
            if (str.equals("")) {
                str = "Resource";
            }
        } else if (i == 1) {
            str = "Rages";
        } else if (i == 2) {
            str = "Inspiration";
            if (i3 > 0) {
                string = string + "d" + i3;
            }
        } else if (i == 3) {
            str = "Channel Div";
        } else if (i == 4) {
            str = "Wild Shape";
        } else if (i == 5) {
            str = "Act. Surge";
        } else if (i == 6) {
            str = "Indomitable";
        } else if (i == 7) {
            str = "Superiority";
            if (i3 > 0) {
                string = string + "d" + i3;
            }
        } else if (i == 8) {
            str = "Ki Points";
        } else if (i == 9) {
            str = "Cleansing";
        } else if (i == 10) {
            str = "Lay Hands";
        } else if (i == 11) {
            str = "Sneak Atk";
            if (i3 > 0) {
                string = string + "d" + i3;
            }
        } else {
            str = i == 12 ? "Sorcery Pts" : "";
        }
        this.third_textView.setText(string);
        this.third_button.setText(str);
    }

    public void initializeOffenseButtons() {
        String strSubstring;
        MainActivity mainActivity = (MainActivity) getActivity();
        int i = mainActivity.allData.weaponList.weaponCount;
        for (int i2 = 0; i2 < i; i2++) {
            AttackPane.Weapon weapon = mainActivity.allData.weaponList.getWeapon(i2);
            if (weapon == null) {
                return;
            }
            int mod = mainActivity.allData.abilityScores.getMod(weapon.abilityCode);
            int totalGlobalAttackBonusForWeaponTypes = weapon.attackMagicBonus + mod + weapon.attackMiscBonus + mainActivity.allData.customData.getTotalGlobalAttackBonusForWeaponTypes(weapon.getHandedType(), weapon.getRangeType());
            if (weapon.proficient) {
                totalGlobalAttackBonusForWeaponTypes += mainActivity.allData.proficiencyBonus;
            }
            String string = Integer.toString(totalGlobalAttackBonusForWeaponTypes);
            if (totalGlobalAttackBonusForWeaponTypes > 0) {
                string = "+" + string;
            }
            int totalGlobalDamageBonusForWeaponTypes = weapon.damageMagicBonus + weapon.damageMiscBonus + mainActivity.allData.customData.getTotalGlobalDamageBonusForWeaponTypes(weapon.getHandedType(), weapon.getRangeType());
            if (weapon.damageAddAbility) {
                totalGlobalDamageBonusForWeaponTypes += mod;
            }
            String strSubstring2 = "";
            if (weapon.totalDamageDice < 1 || weapon.getDieNumber(0) == 0) {
                strSubstring = "0";
            } else {
                strSubstring = "";
                for (int i3 = 0; i3 < weapon.totalDamageDice; i3++) {
                    if (weapon.getDieSize(i3) != 1) {
                        strSubstring = strSubstring + weapon.getDieNumber(i3) + "d" + weapon.getDieSize(i3) + "+";
                    } else {
                        totalGlobalDamageBonusForWeaponTypes += weapon.getDieNumber(i3);
                    }
                }
                if (totalGlobalDamageBonusForWeaponTypes <= 0 && strSubstring.length() > 0) {
                    strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                }
                if (totalGlobalDamageBonusForWeaponTypes != 0) {
                    strSubstring = strSubstring + totalGlobalDamageBonusForWeaponTypes;
                }
            }
            String[] stringArray = getResources().getStringArray(R.array.damage_type_array);
            int damageType = weapon.getDamageType();
            if (damageType > 12) {
                damageType = 0;
            }
            if (damageType >= 0) {
                strSubstring2 = stringArray[damageType];
                if (damageType == 0) {
                    strSubstring2 = strSubstring2.substring(0, 8);
                }
            }
            setWeaponButtons(i2, weapon.name, weapon.range, strSubstring2, string, strSubstring, weapon.totalDamageDice);
        }
    }

    public void updateEntireFragment(OffenseFragment offenseFragment) {
        if (offenseFragment != null) {
            this.proficiency_bonus_textView.setText(offenseFragment.proficiency_bonus_textView.getText());
            this.attack_ability_mod_textView.setText(offenseFragment.attack_ability_mod_textView.getText());
            this.attack_ability_mod_button.setText(offenseFragment.attack_ability_mod_button.getText());
            this.new_attack_button.setVisibility(offenseFragment.new_attack_button.getVisibility());
            for (int i = 0; i < this.TOTAL_WEAPONS; i++) {
                this.attackLayouts[i].setVisibility(offenseFragment.attackLayouts[i].getVisibility());
                for (int i2 = 0; i2 < 5; i2++) {
                    this.attackButtons[i][i2].setText(offenseFragment.attackButtons[i][i2].getText());
                    if (i2 > 2) {
                        Button button = this.attackButtons[i][i2];
                        button.setLayoutParams(button.getLayoutParams());
                    }
                }
            }
        }
    }
}
