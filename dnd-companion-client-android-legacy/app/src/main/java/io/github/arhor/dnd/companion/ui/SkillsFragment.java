package io.github.arhor.dnd.companion.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.Fragment;

import io.github.arhor.dnd.companion.R;

/* JADX INFO: loaded from: classes.dex */
public class SkillsFragment extends Fragment {
    SkillsFragment actualPage;
    TextView[] ability_mod_textViews = new TextView[5];
    Button[] ability_mod_Buttons = new Button[5];
    TextView[] skillTextViews = new TextView[18];
    Button[] skillButtons = new Button[18];
    boolean wrap_mirror = false;
    int wrap_position = -1;
    private View.OnLongClickListener skillLongClickListener = new View.OnLongClickListener() { // from class: io.github.arhor.dnd.companion.ui.SkillsFragment.1
        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            ((MainActivity) SkillsFragment.this.getActivity()).onSkillsButtonPress(SkillsFragment.this.getResources().getResourceEntryName(view.getId()), ((Button) view).getText().toString());
            return false;
        }
    };

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int mod;
        int iFloor;
        View viewInflate = layoutInflater.inflate(R.layout.skills_fragment, viewGroup, false);
        MainActivity mainActivity = (MainActivity) getActivity();
        int i = 0;
        while (i < 18) {
            int i2 = i + 1;
            this.skillTextViews[i] = (TextView) viewInflate.findViewById(getResources().getIdentifier("skills" + Integer.toString(i2) + "_text", "id", getActivity().getPackageName()));
            mainActivity.setTextStyle(this.skillTextViews[i], 0);
            this.skillButtons[i] = (Button) viewInflate.findViewById(getResources().getIdentifier("skills" + Integer.toString(i2) + "_btn", "id", getActivity().getPackageName()));
            mainActivity.setTextStyle(this.skillButtons[i], 0);
            this.skillButtons[i].setOnLongClickListener(this.skillLongClickListener);
            i = i2;
        }
        this.ability_mod_textViews[0] = (TextView) viewInflate.findViewById(R.id.skills_str_mod_textView);
        this.ability_mod_textViews[1] = (TextView) viewInflate.findViewById(R.id.skills_dex_mod_textView);
        this.ability_mod_textViews[2] = (TextView) viewInflate.findViewById(R.id.skills_int_mod_textView);
        this.ability_mod_textViews[3] = (TextView) viewInflate.findViewById(R.id.skills_wis_mod_textView);
        this.ability_mod_textViews[4] = (TextView) viewInflate.findViewById(R.id.skills_cha_mod_textView);
        this.ability_mod_Buttons[0] = (Button) viewInflate.findViewById(R.id.str_skills_btn);
        this.ability_mod_Buttons[1] = (Button) viewInflate.findViewById(R.id.dex_skills_btn);
        this.ability_mod_Buttons[2] = (Button) viewInflate.findViewById(R.id.int_skills_btn);
        this.ability_mod_Buttons[3] = (Button) viewInflate.findViewById(R.id.wis_skills_btn);
        this.ability_mod_Buttons[4] = (Button) viewInflate.findViewById(R.id.cha_skills_btn);
        for (int i3 = 0; i3 < 5; i3++) {
            mainActivity.setTextStyle(this.ability_mod_textViews[i3], 1);
            mainActivity.setTextStyle(this.ability_mod_Buttons[i3], 1);
        }
        for (int i4 = 0; i4 < 18; i4++) {
            if (i4 == 0) {
                mod = mainActivity.allData.abilityScores.getMod(0);
            } else if (i4 < 4) {
                mod = mainActivity.allData.abilityScores.getMod(1);
            } else if (i4 < 9) {
                mod = mainActivity.allData.abilityScores.getMod(3);
            } else if (i4 < 14) {
                mod = mainActivity.allData.abilityScores.getMod(4);
            } else {
                mod = mainActivity.allData.abilityScores.getMod(5);
            }
            int bonus = mainActivity.allData.skillInfo.getBonus(i4) + mod;
            if (mainActivity.allData.skillInfo.getSkill(i4)) {
                bonus += mainActivity.allData.proficiencyBonus;
                if (mainActivity.allData.skillInfo.getDouble(i4)) {
                    iFloor = mainActivity.allData.proficiencyBonus;
                    bonus += iFloor;
                }
            } else if (mainActivity.allData.skillInfo.getHalf(i4)) {
                iFloor = (int) Math.floor(mainActivity.allData.proficiencyBonus / 2);
                if (mainActivity.allData.skillInfo.getRoundUp(i4)) {
                    iFloor = (int) Math.ceil(mainActivity.allData.proficiencyBonus / 2);
                }
                bonus += iFloor;
            }
            setSkills(i4, bonus, mainActivity.allData.skillInfo.getSkill(i4));
        }
        updateAbilityMods(mainActivity.allData.abilityScores.getAllMods());
        if (bundle != null) {
            boolean z = bundle.getBoolean("wrap_mirror");
            this.wrap_mirror = z;
            if (!z) {
                mainActivity.skills_fragment = this;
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

    public void setSkills(int i, int i2, boolean z) {
        TextView textView = this.skillTextViews[i];
        if (textView != null) {
            textView.setText(Integer.toString(i2));
            if (z) {
                this.skillButtons[i].setBackgroundResource(R.drawable.buttonshape10green);
            } else {
                this.skillButtons[i].setBackgroundResource(R.drawable.buttonshape10);
            }
        }
    }

    public void updateAbilityMods(int[] iArr) {
        String string = Integer.toString(iArr[0]);
        if (iArr[0] > 0) {
            string = "+" + string;
        }
        this.ability_mod_textViews[0].setText(string);
        String string2 = Integer.toString(iArr[1]);
        if (iArr[1] > 0) {
            string2 = "+" + string2;
        }
        this.ability_mod_textViews[1].setText(string2);
        String string3 = Integer.toString(iArr[3]);
        if (iArr[3] > 0) {
            string3 = "+" + string3;
        }
        this.ability_mod_textViews[2].setText(string3);
        String string4 = Integer.toString(iArr[4]);
        if (iArr[4] > 0) {
            string4 = "+" + string4;
        }
        this.ability_mod_textViews[3].setText(string4);
        String string5 = Integer.toString(iArr[5]);
        if (iArr[5] > 0) {
            string5 = "+" + string5;
        }
        this.ability_mod_textViews[4].setText(string5);
    }

    public void updateEntireFragment(SkillsFragment skillsFragment) {
        if (skillsFragment != null) {
            for (int i = 0; i < 5; i++) {
                this.ability_mod_textViews[i].setText(skillsFragment.ability_mod_textViews[i].getText());
            }
            for (int i2 = 0; i2 < 18; i2++) {
                this.skillTextViews[i2].setText(skillsFragment.skillTextViews[i2].getText());
                this.skillButtons[i2].setBackgroundDrawable(skillsFragment.skillButtons[i2].getBackground());
            }
        }
    }
}
