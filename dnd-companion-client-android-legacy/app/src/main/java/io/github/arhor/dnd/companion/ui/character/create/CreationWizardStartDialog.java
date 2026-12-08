package io.github.arhor.dnd.companion.ui.character.create;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.fragment.app.DialogFragment;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.ui.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public class CreationWizardStartDialog extends DialogFragment {
    public int backgroundCode;
    public Spinner background_spinner;
    public TextView background_textView;
    public int classCode;
    public Spinner class_spinner;
    public TextView class_textView;
    public int raceCode;
    public Spinner race_spinner;
    public TextView race_textView;
    public int subraceCode;
    public LinearLayout subrace_layout;
    public Spinner subrace_spinner;
    public TextView subrace_textView;
    public boolean[] armorProficiencies = new boolean[4];
    public String backgroundName = "";
    public AdapterView.OnItemSelectedListener raceItemSelectedListener = new AdapterView.OnItemSelectedListener() { // from class: io.github.arhor.dnd.companion.ui.creationwizard.CreationWizardStartDialog.2
        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            CreationWizardStartDialog.this.raceCode = i;
            ArrayAdapter.createFromResource(CreationWizardStartDialog.this.getActivity(), R.array.race_array, R.layout.simpler_spinner_item).setDropDownViewResource(R.layout.simpler_spinner_dropdown_item);
            if (i == 0) {
                ArrayAdapter<CharSequence> arrayAdapterCreateFromResource = ArrayAdapter.createFromResource(CreationWizardStartDialog.this.getActivity(), R.array.dwarf_subraces_array, R.layout.simpler_spinner_item);
                arrayAdapterCreateFromResource.setDropDownViewResource(R.layout.simpler_spinner_dropdown_item);
                CreationWizardStartDialog.this.subrace_spinner.setAdapter(arrayAdapterCreateFromResource);
                CreationWizardStartDialog.this.subrace_layout.setVisibility(0);
                return;
            }
            if (i == 1) {
                ArrayAdapter<CharSequence> arrayAdapterCreateFromResource2 = ArrayAdapter.createFromResource(CreationWizardStartDialog.this.getActivity(), R.array.elf_subraces_array, R.layout.simpler_spinner_item);
                arrayAdapterCreateFromResource2.setDropDownViewResource(R.layout.simpler_spinner_dropdown_item);
                CreationWizardStartDialog.this.subrace_spinner.setAdapter(arrayAdapterCreateFromResource2);
                CreationWizardStartDialog.this.subrace_layout.setVisibility(0);
                return;
            }
            if (i == 2) {
                ArrayAdapter<CharSequence> arrayAdapterCreateFromResource3 = ArrayAdapter.createFromResource(CreationWizardStartDialog.this.getActivity(), R.array.halfling_subraces_array, R.layout.simpler_spinner_item);
                arrayAdapterCreateFromResource3.setDropDownViewResource(R.layout.simpler_spinner_dropdown_item);
                CreationWizardStartDialog.this.subrace_spinner.setAdapter(arrayAdapterCreateFromResource3);
                CreationWizardStartDialog.this.subrace_layout.setVisibility(0);
                return;
            }
            if (i == 3) {
                ArrayAdapter<CharSequence> arrayAdapterCreateFromResource4 = ArrayAdapter.createFromResource(CreationWizardStartDialog.this.getActivity(), R.array.human_subraces_array, R.layout.simpler_spinner_item);
                arrayAdapterCreateFromResource4.setDropDownViewResource(R.layout.simpler_spinner_dropdown_item);
                CreationWizardStartDialog.this.subrace_spinner.setAdapter(arrayAdapterCreateFromResource4);
                CreationWizardStartDialog.this.subrace_layout.setVisibility(0);
                return;
            }
            if (i == 5) {
                ArrayAdapter<CharSequence> arrayAdapterCreateFromResource5 = ArrayAdapter.createFromResource(CreationWizardStartDialog.this.getActivity(), R.array.gnome_subraces_array, R.layout.simpler_spinner_item);
                arrayAdapterCreateFromResource5.setDropDownViewResource(R.layout.simpler_spinner_dropdown_item);
                CreationWizardStartDialog.this.subrace_spinner.setAdapter(arrayAdapterCreateFromResource5);
                CreationWizardStartDialog.this.subrace_layout.setVisibility(0);
                return;
            }
            if (i == 6) {
                ArrayAdapter<CharSequence> arrayAdapterCreateFromResource6 = ArrayAdapter.createFromResource(CreationWizardStartDialog.this.getActivity(), R.array.halfelf_subraces_array, R.layout.simpler_spinner_item);
                arrayAdapterCreateFromResource6.setDropDownViewResource(R.layout.simpler_spinner_dropdown_item);
                CreationWizardStartDialog.this.subrace_spinner.setAdapter(arrayAdapterCreateFromResource6);
                CreationWizardStartDialog.this.subrace_layout.setVisibility(0);
                return;
            }
            if (i == 8) {
                ArrayAdapter<CharSequence> arrayAdapterCreateFromResource7 = ArrayAdapter.createFromResource(CreationWizardStartDialog.this.getActivity(), R.array.tiefling_subraces_array, R.layout.simpler_spinner_item);
                arrayAdapterCreateFromResource7.setDropDownViewResource(R.layout.simpler_spinner_dropdown_item);
                CreationWizardStartDialog.this.subrace_spinner.setAdapter(arrayAdapterCreateFromResource7);
                CreationWizardStartDialog.this.subrace_layout.setVisibility(0);
                return;
            }
            if (i == 11) {
                ArrayAdapter<CharSequence> arrayAdapterCreateFromResource8 = ArrayAdapter.createFromResource(CreationWizardStartDialog.this.getActivity(), R.array.genasi_subraces_array, R.layout.simpler_spinner_item);
                arrayAdapterCreateFromResource8.setDropDownViewResource(R.layout.simpler_spinner_dropdown_item);
                CreationWizardStartDialog.this.subrace_spinner.setAdapter(arrayAdapterCreateFromResource8);
                CreationWizardStartDialog.this.subrace_layout.setVisibility(0);
                return;
            }
            CreationWizardStartDialog.this.subrace_layout.setVisibility(8);
        }
    };
    public AdapterView.OnItemSelectedListener subraceItemSelectedListener = new AdapterView.OnItemSelectedListener() { // from class: io.github.arhor.dnd.companion.ui.creationwizard.CreationWizardStartDialog.3
        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            CreationWizardStartDialog.this.subraceCode = i;
        }
    };
    public AdapterView.OnItemSelectedListener classItemSelectedListener = new AdapterView.OnItemSelectedListener() { // from class: io.github.arhor.dnd.companion.ui.creationwizard.CreationWizardStartDialog.4
        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            if (i < 2) {
                CreationWizardStartDialog.this.classCode = i + 4;
                return;
            }
            if (i == 2) {
                CreationWizardStartDialog.this.classCode = 0;
                return;
            }
            if (i == 3) {
                CreationWizardStartDialog.this.classCode = 6;
                return;
            }
            if (i == 4) {
                CreationWizardStartDialog.this.classCode = 1;
                return;
            }
            if (i < 8) {
                CreationWizardStartDialog.this.classCode = i + 2;
            } else {
                if (i == 8) {
                    CreationWizardStartDialog.this.classCode = 2;
                    return;
                }
                if (i < 11) {
                    CreationWizardStartDialog.this.classCode = i + 1;
                } else if (i == 11) {
                    CreationWizardStartDialog.this.classCode = 3;
                }
            }
        }
    };
    public AdapterView.OnItemSelectedListener backgroundItemSelectedListener = new AdapterView.OnItemSelectedListener() { // from class: io.github.arhor.dnd.companion.ui.creationwizard.CreationWizardStartDialog.5
        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            CreationWizardStartDialog creationWizardStartDialog = CreationWizardStartDialog.this;
            creationWizardStartDialog.backgroundName = creationWizardStartDialog.getResources().getStringArray(R.array.background_array)[i];
            if (i == 0) {
                CreationWizardStartDialog.this.backgroundCode = 0;
                return;
            }
            if (i == 1) {
                CreationWizardStartDialog.this.backgroundCode = 6;
                return;
            }
            if (i == 2) {
                CreationWizardStartDialog.this.backgroundCode = 1;
                return;
            }
            if (i == 3) {
                CreationWizardStartDialog.this.backgroundCode = 7;
                return;
            }
            if (i == 4) {
                CreationWizardStartDialog.this.backgroundCode = 2;
                return;
            }
            if (i < 7) {
                CreationWizardStartDialog.this.backgroundCode = i + 3;
                return;
            }
            if (i == 7) {
                CreationWizardStartDialog.this.backgroundCode = 3;
                return;
            }
            if (i == 8) {
                CreationWizardStartDialog.this.backgroundCode = 10;
                return;
            }
            if (i == 9) {
                CreationWizardStartDialog.this.backgroundCode = 4;
                return;
            }
            if (i == 10) {
                CreationWizardStartDialog.this.backgroundCode = 11;
                return;
            }
            if (i == 11) {
                CreationWizardStartDialog.this.backgroundCode = 5;
            } else if (i == 12) {
                CreationWizardStartDialog.this.backgroundCode = 12;
            } else if (i == 13) {
                CreationWizardStartDialog.this.backgroundCode = 1001;
            }
        }
    };

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.creation_wizard_start_dialog, null);
        builder.setView(viewInflate);
        MainActivity mainActivity = (MainActivity) getActivity();
        this.race_textView = viewInflate.findViewById(R.id.race_selection_textView);
        this.subrace_textView = viewInflate.findViewById(R.id.subrace_selection_textView);
        this.class_textView = viewInflate.findViewById(R.id.class_selection_textView);
        this.background_textView = viewInflate.findViewById(R.id.background_selection_textView);
        mainActivity.setTextStyle(this.race_textView, 0);
        mainActivity.setTextStyle(this.subrace_textView, 0);
        mainActivity.setTextStyle(this.class_textView, 0);
        mainActivity.setTextStyle(this.background_textView, 0);
        CustomAdapter customAdapterCreateFromResource = CustomAdapter.createFromResource(getActivity(), R.array.race_array, R.layout.simpler_spinner_item);
        customAdapterCreateFromResource.setDropDownViewResource(R.layout.simpler_spinner_dropdown_item);
        Spinner spinner = viewInflate.findViewById(R.id.race_spinner);
        this.race_spinner = spinner;
        spinner.setAdapter(customAdapterCreateFromResource);
        this.subrace_spinner = viewInflate.findViewById(R.id.subrace_spinner);
        CustomAdapter customAdapterCreateFromResource2 = CustomAdapter.createFromResource(getActivity(), R.array.dwarf_subraces_array, R.layout.simpler_spinner_item);
        customAdapterCreateFromResource2.setDropDownViewResource(R.layout.simpler_spinner_dropdown_item);
        this.subrace_spinner.setAdapter(customAdapterCreateFromResource2);
        this.class_spinner = viewInflate.findViewById(R.id.class_spinner);
        CustomAdapter customAdapterCreateFromResource3 = CustomAdapter.createFromResource(getActivity(), R.array.class_array, R.layout.simpler_spinner_item);
        customAdapterCreateFromResource3.setDropDownViewResource(R.layout.simpler_spinner_dropdown_item);
        this.class_spinner.setAdapter(customAdapterCreateFromResource3);
        this.background_spinner = viewInflate.findViewById(R.id.background_spinner);
        CustomAdapter customAdapterCreateFromResource4 = CustomAdapter.createFromResource(getActivity(), R.array.background_array, R.layout.simpler_spinner_item);
        customAdapterCreateFromResource4.setDropDownViewResource(R.layout.simpler_spinner_dropdown_item);
        this.background_spinner.setAdapter(customAdapterCreateFromResource4);
        this.subrace_layout = viewInflate.findViewById(R.id.subrace_layout);
        this.raceCode = 0;
        this.subraceCode = 0;
        this.classCode = 0;
        this.backgroundCode = 0;
        for (int i = 0; i < 4; i++) {
            this.armorProficiencies[i] = false;
        }
        this.class_spinner.setSelection(2);
        this.background_spinner.setSelection(0);
        this.race_spinner.setOnItemSelectedListener(this.raceItemSelectedListener);
        this.subrace_spinner.setOnItemSelectedListener(this.subraceItemSelectedListener);
        this.class_spinner.setOnItemSelectedListener(this.classItemSelectedListener);
        this.background_spinner.setOnItemSelectedListener(this.backgroundItemSelectedListener);
        builder.setPositiveButton(R.string.alert_dialog_ok, new DialogInterface.OnClickListener() { // from class: io.github.arhor.dnd.companion.ui.creationwizard.CreationWizardStartDialog.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i2) {
                CreationWizardStartDialog.this.createCharacter();
            }
        });
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setCanceledOnTouchOutside(false);
        return alertDialogCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:121:0x076c  */
    /* JADX WARN: Code duplicated, block: B:122:0x07b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:123:0x07b8  */
    /* JADX WARN: Code duplicated, block: B:125:0x07f3  */
    /* JADX WARN: Code duplicated, block: B:127:0x081b  */
    /* JADX WARN: Code duplicated, block: B:129:0x081e  */
    /* JADX WARN: Code duplicated, block: B:130:0x0868  */
    /* JADX WARN: Code duplicated, block: B:132:0x086d  */
    /* JADX WARN: Code duplicated, block: B:133:0x08c7  */
    /* JADX WARN: Code duplicated, block: B:135:0x08ca  */
    /* JADX WARN: Code duplicated, block: B:136:0x0912  */
    /* JADX WARN: Code duplicated, block: B:138:0x0915  */
    /* JADX WARN: Code duplicated, block: B:139:0x095f  */
    /* JADX WARN: Code duplicated, block: B:141:0x0962  */
    /* JADX WARN: Code duplicated, block: B:142:0x09ac  */
    /* JADX WARN: Code duplicated, block: B:144:0x09af  */
    /* JADX WARN: Code duplicated, block: B:145:0x09f8  */
    /* JADX WARN: Code duplicated, block: B:147:0x09fc  */
    /* JADX WARN: Code duplicated, block: B:148:0x0a58  */
    /* JADX WARN: Code duplicated, block: B:150:0x0a5c  */
    /* JADX WARN: Code duplicated, block: B:151:0x0ab7  */
    /* JADX WARN: Code duplicated, block: B:153:0x0abb  */
    /* JADX WARN: Code duplicated, block: B:154:0x0b16  */
    /* JADX WARN: Code duplicated, block: B:156:0x0b1a  */
    /* JADX WARN: Code duplicated, block: B:157:0x0b63  */
    /* JADX WARN: Code duplicated, block: B:159:0x0b67  */
    /* JADX WARN: Code duplicated, block: B:162:0x0bb5  */
    /* JADX WARN: Code duplicated, block: B:165:0x0bbc  */
    /* JADX WARN: Code duplicated, block: B:167:0x0bc2  */
    /* JADX WARN: Code duplicated, block: B:171:0x0be3  */
    /* JADX WARN: Code duplicated, block: B:173:0x0bea  */
    /* JADX WARN: Code duplicated, block: B:177:0x0c18  */
    /* JADX WARN: Code duplicated, block: B:179:0x0c1f  */
    /* JADX WARN: Code duplicated, block: B:183:0x0c4c  */
    /* JADX WARN: Code duplicated, block: B:186:0x0d09  */
    /* JADX WARN: Code duplicated, block: B:188:0x0d0d  */
    public void createCharacter() {
        boolean z;
        String str;
        String strReplace;
        String str2;
        String str3 = "";
        String str4;
        boolean z2;
        String str5 = "";
        boolean z3 = false;
        String str6 = "";
        String str7 = "";
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String strConcat = "";
        String str14 = "";
        int i = 0;
        int i2;
        boolean[] zArr;
        String strConcat2 = "";
        String str15 = "";
        MainActivity mainActivity = (MainActivity) getActivity();
        Resources resources = getResources();
        int i3 = this.raceCode;
        if (i3 == 0) {
            mainActivity.allData.baseSpeed = 25;
            int i4 = this.subraceCode;
            str8 = "Smith's Tools OR Brewer's Supplies OR Mason's Tools\n";
            z = false;
            strReplace = "Common, Dwarvish\n";
            if (i4 == 0) {
                str = "Dwarf Features:\n• Within 60 feet of you, treat dim light as bright, darkness as dim light\n• Advantage on saves vs poison, poison damage resistance\n• Double proficiency bonus to History checks concerning stonework (even if not proficient)\n• Battleaxe, handaxe, throwing hammer, warhammer proficiency\nGain 1 extra hit point per level\n";
                str15 = "Hill Dwarf";
            } else if (i4 == 1) {
                boolean[] zArr2 = this.armorProficiencies;
                zArr2[0] = true;
                zArr2[1] = true;
                str = "Dwarf Features:\n• Within 60 feet of you, treat dim light as bright, darkness as dim light\n• Advantage on saves vs poison, poison damage resistance\n• Double proficiency bonus to History checks concerning stonework (even if not proficient)\n• Battleaxe, handaxe, throwing hammer, warhammer proficiency\n• Light, medium armor proficiency\n";
                str15 = "Mountain Dwarf";
            } else {
                str = "Dwarf Features:\n• Within 60 feet of you, treat dim light as bright, darkness as dim light\n• Advantage on saves vs poison, poison damage resistance\n• Double proficiency bonus to History checks concerning stonework (even if not proficient)\n• Battleaxe, handaxe, throwing hammer, warhammer proficiency\n".replace("Darkvision: Within 60 feet of you, treat dim", "Superior Darkvision: Within 120 feet of you, treat dim") + "• Advantage vs paralyze and charm\n• Can cast enlarge on self (1/day) at 3rd lvl. Invisibility on self (1/day) at 5th lvl\n• While in direct sunlight, you have disadvantage on attack rolls and perception checks\n";
                strReplace = "Common, Dwarvish\n".replace("Dwarvish\n", "Dwarvish, Undercommon\n");
                str2 = "Dark Dwarf";
                str4 = "Battleaxes, Handaxes, Throwing Hammers, Warhammers\n";
                str3 = str8;
                z2 = z;
            }
            str4 = "Battleaxes, Handaxes, Throwing Hammers, Warhammers\n";
            str3 = "Smith's Tools OR Brewer's Supplies OR Mason's Tools\n";
            z2 = false;
            str2 = str15;
        } else {
            z = false;
            if (i3 == 1) {
                mainActivity.allData.baseSpeed = 30;
                mainActivity.allData.skillInfo.setSkill(12, true);
                int i5 = this.subraceCode;
                if (i5 == 0) {
                    strReplace = "Common, Elvish\nExtra Language\n";
                    str = "Elf Features:\n• Within 60 feet of you, treat dim light as bright, darkness as dim light\n• Immune to magical sleep, advantage on saves vs charmed\n• Meditating 4 hours counts as 8 hours of rest\n• Perception proficiency\n• Longsword, shortsword, shortbow, longbow proficiency\n• Gain 1 wizard cantrip\n";
                    str9 = "Longswords, Shortswords, Shortbows, Longbows\n";
                    str10 = "High Elf";
                } else {
                    strReplace = "Common, Elvish\n";
                    if (i5 == 1) {
                        mainActivity.allData.baseSpeed = 35;
                        str = "Elf Features:\n• Within 60 feet of you, treat dim light as bright, darkness as dim light\n• Immune to magical sleep, advantage on saves vs charmed\n• Meditating 4 hours counts as 8 hours of rest\n• Perception proficiency\n• Can hide while lightly obscured by natural phenomena\n• Longsword, shortsword, shortbow, longbow proficiency\n";
                        str9 = "Longswords, Shortswords, Shortbows, Longbows\n";
                        str10 = "Wood Elf";
                    } else if (i5 == 2) {
                        str = "Elf Features:\n• Within 60 feet of you, treat dim light as bright, darkness as dim light\n• Immune to magical sleep, advantage on saves vs charmed\n• Meditating 4 hours counts as 8 hours of rest\n• Perception proficiency\n".replace("Darkvision: Within 60 feet of you, treat dim", "Superior Darkvision: Within 120 feet of you, treat dim") + "• While in direct sunlight, you have disadvantage on attack rolls and perception checks\n• Can cast the dancing lights cantrip. At 3rd level, faerie fire (1/day). At 5th level, darkness (1/day) (use Cha for DCs)\n• Training: Rapier, shortsword, and hand crossbow proficiency\n";
                        str9 = "Rapiers, Shortswords, Hand Crossbows\n";
                        str10 = "Dark Elf";
                    } else {
                        str = "Elf Features:\n• Within 60 feet of you, treat dim light as bright, darkness as dim light\n• Immune to magical sleep, advantage on saves vs charmed\n• Meditating 4 hours counts as 8 hours of rest\n• Perception proficiency\n• Longsword, shortsword, shortbow, longbow proficiency\n• Can cast misty step (1/rest)\n";
                        str9 = "Longswords, Shortswords, Shortbows, Longbows\n";
                        str10 = "Eladrin";
                    }
                }
                str2 = str10;
                str3 = "";
                str4 = str9;
            } else {
                if (i3 == 2) {
                    mainActivity.allData.baseSpeed = 25;
                    int i6 = this.subraceCode;
                    strReplace = "Common, Halfling\n";
                    if (i6 == 0) {
                        str = "Halfling Features:\n• Can reroll a natural 1\n• Advantage on saves vs frightened\n• Can move through larger creatures' spaces\n• Can hide while obscured by larger creatures\n";
                        str5 = "Lightfoot Halfling";
                    } else if (i6 == 1) {
                        str = "Halfling Features:\n• Can reroll a natural 1\n• Advantage on saves vs frightened\n• Can move through larger creatures' spaces\n• Advantage on saves vs poison, poison damage resistance\n";
                        str5 = "Stout Halfling";
                    } else {
                        str = "Halfling Features:\n• Can reroll a natural 1\n• Advantage on saves vs frightened\n• Can move through larger creatures' spaces\n• Speak telepathically with one creature within 30 ft\n";
                        str5 = "Ghastly Halfling";
                    }
                } else if (i3 == 3) {
                    mainActivity.allData.baseSpeed = 30;
                    strReplace = "Common\nExtra Language\n";
                    str5 = "Human";
                    if (this.subraceCode == 1) {
                        str = "Human Features:\n• One extra skill proficiency of your choosing\n• One bonus feat of your choosing\n";
                    } else {
                        str2 = "Human";
                        str = "";
                        str3 = str;
                    }
                    str4 = str3;
                } else if (i3 == 4) {
                    mainActivity.allData.baseSpeed = 30;
                    str = "Dragonborn Features:\n";
                    strReplace = "Common\nDraconic\n";
                    str5 = "Dragonborn";
                } else if (i3 == 5) {
                    mainActivity.allData.baseSpeed = 25;
                    int i7 = this.subraceCode;
                    strReplace = "Common\nGnomish\n";
                    if (i7 == 0) {
                        str = "Gnome Features:\n• Within 60 feet of you, treat dim light as bright, darkness as dim light\n• Advantage on Int, Wis, & Cha saves vs magic\n• Can cast the Minor Illusion cantrip (use Int for DC)\n• Can speak with beasts size small or smaller\n";
                        str5 = "Forest Gnome";
                    } else if (i7 == 1) {
                        str = "Gnome Features:\n• Within 60 feet of you, treat dim light as bright, darkness as dim light\n• Advantage on Int, Wis, & Cha saves vs magic\n• Gain twice your proficiency bonus on History checks relating to magical, technological, and alchemical items or objects\n• Gain proficiency with Tinker's Tools and can construct tiny clockwork devices (see rules)\n";
                        str8 = "Tinker's Tools\n";
                        str2 = "Rock Gnome";
                        str4 = "";
                        str3 = str8;
                    } else {
                        str = "Gnome Features:\n• Within 60 feet of you, treat dim light as bright, darkness as dim light\n• Advantage on Int, Wis, & Cha saves vs magic\n".replace("Within 60 feet of you, treat dim", "Superior Darkvision: Within 120 feet of you, treat dim") + "• While in rocky areas you gain advantage to stealth\n";
                        strReplace = "Common\nGnomish\nUndercommon\n";
                        str5 = "Deep Gnome";
                    }
                } else {
                    if (i3 == 6) {
                        mainActivity.allData.baseSpeed = 30;
                        str6 = "Half-Elf Features:\n• Within 60 feet of you, treat dim light as bright, darkness as dim light\n• Immune to magical sleep, advantage on saves vs charmed\nSTUB\n";
                        if (this.subraceCode > 0) {
                            z3 = true;
                        } else {
                            "Half-Elf Features:\n• Within 60 feet of you, treat dim light as bright, darkness as dim light\n• Immune to magical sleep, advantage on saves vs charmed\nSTUB\n".replace("STUB\n", "• Two extra skill proficiencies of your choosing\n");
                            z3 = false;
                        }
                        strReplace = "Common\nElvish\nExtra Language\n";
                        str7 = "Half-Elf";
                    } else if (i3 == 7) {
                        mainActivity.allData.baseSpeed = 30;
                        mainActivity.allData.skillInfo.setSkill(15, true);
                        str = "Half-Orc Features:\n• Within 60 feet of you, treat dim light as bright, darkness as dim light\n• Intimidation proficiency\n• Once before resting, you can drop to 1hp when you would have been reduced to 0hp\n• Gain one additional weapon die of damage on a critical hit\n";
                        strReplace = "Common\nOrc\n";
                        str5 = "Half-Orc";
                    } else if (i3 == 8) {
                        mainActivity.allData.baseSpeed = 30;
                        z3 = this.subraceCode > 0;
                        str6 = "Tiefling Features:\n• Within 60 feet of you, treat dim light as bright, darkness as dim light\n• Gain fire resistance\n• Can cast the thaumaturgy cantrip. At 3rd level, hellish rebuke (1/day). At 5th level, darkness (1/day) (use Cha for DCs)\n";
                        strReplace = "Common\nInfernal\n";
                        str7 = "Tiefling";
                    } else if (i3 == 9) {
                        mainActivity.allData.baseSpeed = 25;
                        str = "Aarakocra Features:\n• When not wearing heavy or medium armor, you can fly at a speed of 50 feet\n• Your unarmed strikes deal 1d4 slashing damage, and you are proficient with them\n";
                        strReplace = "Common\nAarakocra\nAuran\n";
                        str5 = "Aarakocra";
                    } else if (i3 == 10) {
                        mainActivity.allData.baseSpeed = 30;
                        str = "Aasimar Features:\n• Within 60 feet of you, treat dim light as bright, darkness as dim light\n• Gain radiant and necrotic resistance\n• Can cast the light cantrip. At 3rd level, lesser restoration (1/day). At 5th level, daylight (1/day) (use Cha for DCs)\n";
                        strReplace = "Common\nCelestial\n";
                        str5 = "Aasimar";
                    } else if (i3 == 11) {
                        mainActivity.allData.baseSpeed = 30;
                        int i8 = this.subraceCode;
                        strReplace = "Common\nPrimordial\n";
                        if (i8 == 0) {
                            str = "Genasi Features:\n• You don't run out of breath (see rules)\n• Can cast levitate 1/day\n";
                            str5 = "Air Genasi";
                        } else if (i8 == 1) {
                            str = "Genasi Features:\n• You ignore difficult terrain caused by stone or earth\n• Can cast pass without trace 1/day\n";
                            str5 = "Earth Genasi";
                        } else if (i8 == 2) {
                            str = "Genasi Features:\n• Within 60 feet of you, treat dim light as bright, darkness as dim light\n• Gain fire resistance\n• Can cast the produce flame cantrip. At 3rd level, burning hands (1/day) as if using a 1st level spell slot.\n";
                            str5 = "Fire Genasi";
                        } else {
                            str = "Genasi Features:\n• Gain acid resistance\n• You can breathe water in addition to air\n• You can swim at a speed of 30 feet\n• Can cast the shape water cantrip. At 3rd level, create of destroy water (1/day) as if using a 2nd level spell slot.\n";
                            str5 = "Water Genasi";
                        }
                    } else {
                        mainActivity.allData.baseSpeed = 30;
                        mainActivity.allData.skillInfo.setSkill(0, true);
                        str = "Goliath Features:\n• Athletics proficiency\n• As a reaction, you can reduce damage you would take by 1d12 + Con (1/rest)\n• You can lift, drag, push, and carry weight as if one size larger\n• You are adapted to cold climates and high altitudes (see rules)\n";
                        strReplace = "Common\nGiant\n";
                        str2 = "Goliath";
                        str3 = "";
                        str4 = str3;
                        z2 = false;
                    }
                    String str16 = str6;
                    z2 = z3;
                    str = str16;
                    str2 = str7;
                    str3 = "";
                    str4 = str3;
                }
                str2 = str5;
                str3 = "";
                str4 = str3;
            }
            z2 = z;
        }
        int i9 = this.classCode;
        if (i9 == 0) {
            mainActivity.allData.abilityScores.setSave(4, true);
            mainActivity.allData.abilityScores.setSave(5, true);
            mainActivity.allData.spellList.setCasterLevel(1);
            mainActivity.allData.castingStatCode = 4;
            str11 = resources.getStringArray(R.array.cleric_features_array)[0];
            str12 = str4 + "Simple Weapons\n";
            boolean[] zArr3 = this.armorProficiencies;
            zArr3[0] = true;
            zArr3[1] = true;
            zArr3[3] = true;
            mainActivity.allData.offenseAbilityDisplay = 0;
            mainActivity.characterAddWeapon(0, "Mace", 0);
            mainActivity.characterAddWeapon(1, "Light Crossbow", 1);
            str13 = "Cleric 1";
            strConcat = "mace\nshield\nholy symbol\nlight crossbow + 20 bolts OR one simple weapon\npriest's pack OR explorer's pack\n";
        } else {
            if (i9 == 1) {
                mainActivity.allData.abilityScores.setSave(0, true);
                mainActivity.allData.abilityScores.setSave(2, true);
                mainActivity.allData.spellList.setCasterLevel(-1);
                str11 = resources.getStringArray(R.array.fighter_features_array)[0];
                str12 = str4 + "Simple Weapons, Martial Weapons\n";
                boolean[] zArr4 = this.armorProficiencies;
                zArr4[0] = true;
                zArr4[1] = true;
                zArr4[2] = true;
                zArr4[3] = true;
                mainActivity.allData.offenseAbilityDisplay = 0;
                mainActivity.characterAddWeapon(0, "Greatsword", 0);
                mainActivity.characterAddWeapon(1, "Longsword", 0);
                mainActivity.characterAddWeapon(2, "Light Crossbow", 1);
                mainActivity.characterAddWeapon(3, "Handaxe", 0);
                str13 = "Fighter 1";
                strConcat = "martial weapon + shield OR two martial weapons\nlight crossbow + 20 bolts OR two hand axes\ndungeoneer's pack OR explorer's pack\n";
            } else {
                if (i9 == 2) {
                    mainActivity.allData.abilityScores.setSave(1, true);
                    mainActivity.allData.abilityScores.setSave(3, true);
                    mainActivity.allData.spellList.setCasterLevel(-1);
                    mainActivity.allData.armorBonus = 11;
                    str11 = resources.getStringArray(R.array.rogue_features_array)[0];
                    str12 = str4 + "Simple Weapons, Hand Crossbows, Longswords, Rapiers, Shortswords\n";
                    this.armorProficiencies[0] = true;
                    str3 = str3 + "Thieves' Tools\n";
                    mainActivity.allData.offenseAbilityDisplay = 1;
                    mainActivity.characterAddWeapon(0, "Rapier", 1);
                    mainActivity.characterAddWeapon(1, "Shortsword", 1);
                    mainActivity.characterAddWeapon(2, "Shortbow", 1);
                    mainActivity.characterAddWeapon(3, "Dagger", 1);
                    str13 = "Rogue 1";
                    str14 = "leather armor\ndaggers (2)\nthieves' tools\nrapier OR shortsword\nshortbow + 20 arrows OR shortsword\nburglar's pack OR dungeoneer's pack OR explorer's pack\n";
                } else {
                    if (i9 == 3) {
                        mainActivity.allData.abilityScores.setSave(3, true);
                        mainActivity.allData.abilityScores.setSave(4, true);
                        mainActivity.allData.spellList.setCasterLevel(1);
                        mainActivity.allData.castingStatCode = 3;
                        mainActivity.allData.armorBonus = 10;
                        str11 = resources.getStringArray(R.array.wizard_features_array)[0];
                        str12 = str4 + "Daggers, Darts, Slings, Quarterstaffs, Light Crossbows\n";
                        mainActivity.allData.offenseAbilityDisplay = 0;
                        mainActivity.characterAddWeapon(0, "Quarterstaff", 0);
                        mainActivity.characterAddWeapon(1, "Dagger", 0);
                        str13 = "Wizard 1";
                        strConcat = "spellbook\nquarterstaff OR dagger\ncomponent pouch OR arcane focus\nscholar's pack OR explorer's pack\n";
                    } else {
                        if (i9 == 4) {
                            mainActivity.allData.abilityScores.setSave(0, true);
                            mainActivity.allData.abilityScores.setSave(2, true);
                            mainActivity.allData.spellList.setCasterLevel(-1);
                            mainActivity.allData.armorBonus = 10;
                            mainActivity.allData.unarmoredDefense = 3;
                            str11 = resources.getStringArray(R.array.barbarian_features_array)[0] + resources.getString(R.string.feature_unarmored_defense_barbarian);
                            str12 = str4 + "Simple Weapons, Martial Weapons\n";
                            boolean[] zArr5 = this.armorProficiencies;
                            zArr5[0] = true;
                            zArr5[1] = true;
                            zArr5[3] = true;
                            mainActivity.allData.offenseAbilityDisplay = 0;
                            mainActivity.characterAddWeapon(0, "Greataxe", 0);
                            mainActivity.characterAddWeapon(1, "Handaxe", 0);
                            mainActivity.characterAddWeapon(2, "Javelin", 0);
                            str13 = "Barbarian 1";
                            strConcat = "greataxe OR martial weapon\ntwo hand axes OR simple weapon\nfour javelins\nexplorer's pack\n";
                            i = 12;
                        } else if (i9 == 5) {
                            mainActivity.allData.abilityScores.setSave(1, true);
                            mainActivity.allData.abilityScores.setSave(5, true);
                            mainActivity.allData.spellList.setCasterLevel(1);
                            mainActivity.allData.castingStatCode = 5;
                            mainActivity.allData.armorBonus = 11;
                            str11 = resources.getStringArray(R.array.bard_features_array)[0];
                            str12 = str4 + "Simple Weapons, Hand Crossbows, Longswords, Rapiers, Shortswords\n";
                            this.armorProficiencies[0] = true;
                            str3 = str3 + "Any three musical instruments\n";
                            mainActivity.allData.offenseAbilityDisplay = 0;
                            mainActivity.characterAddWeapon(0, "Rapier", 0);
                            mainActivity.characterAddWeapon(1, "Dagger", 0);
                            str13 = "Bard 1";
                            strConcat = "rapier OR longsword OR simple weapon\ndagger\nleather armor\ndiplomat's pouch OR entertainer's pouch\nlute OR any musical instrument\n";
                        } else if (i9 == 6) {
                            mainActivity.allData.abilityScores.setSave(3, true);
                            mainActivity.allData.abilityScores.setSave(4, true);
                            mainActivity.allData.spellList.setCasterLevel(1);
                            mainActivity.allData.castingStatCode = 4;
                            mainActivity.allData.armorBonus = 11;
                            str11 = resources.getStringArray(R.array.druid_features_array)[0];
                            strReplace = strReplace + "Druidic\n";
                            str12 = str4 + "Clubs, Daggers, Darts, Javelins, Maces, Quarterstaffs, Scimitars, Sickles, Slings, Spears\n";
                            boolean[] zArr6 = this.armorProficiencies;
                            zArr6[0] = true;
                            zArr6[1] = true;
                            zArr6[3] = true;
                            str3 = str3 + "Herbalism Kit\n";
                            mainActivity.allData.offenseAbilityDisplay = 0;
                            mainActivity.characterAddWeapon(0, "Scimitar", 0);
                            mainActivity.characterAddWeapon(1, "Dagger", 0);
                            str13 = "Druid 1";
                            str14 = "wooden shield OR simple weapon\nscimitar OR simple melee weapon\nleather armor\nexplorer's pack\ndruidic focus\n";
                        } else if (i9 == 7) {
                            mainActivity.allData.abilityScores.setSave(0, true);
                            mainActivity.allData.abilityScores.setSave(1, true);
                            mainActivity.allData.spellList.setCasterLevel(-1);
                            mainActivity.allData.armorBonus = 10;
                            mainActivity.allData.unarmoredDefense = 5;
                            str11 = resources.getString(R.string.feature_unarmored_defense_monk) + resources.getStringArray(R.array.monk_features_array)[0];
                            str12 = str4 + "Simple Weapons, Shortswords\n";
                            str3 = str3 + "One type of artisan's tools OR one musical instrument\n";
                            mainActivity.allData.offenseAbilityDisplay = 1;
                            mainActivity.characterAddWeapon(0, "Monk Unarmed Strike", 1);
                            mainActivity.characterAddWeapon(1, "Shortsword", 1);
                            mainActivity.characterAddWeapon(2, "Dart", 1);
                            str13 = "Monk 1";
                            strConcat = "shortsword OR simple weapon\nten darts\ndungeoneer's pack OR explorer's pack\n";
                        } else if (i9 == 8) {
                            mainActivity.allData.abilityScores.setSave(4, true);
                            mainActivity.allData.abilityScores.setSave(5, true);
                            mainActivity.allData.spellList.setCasterLevel(1);
                            mainActivity.allData.castingStatCode = 5;
                            mainActivity.allData.spellList.setSpellProgression(1);
                            mainActivity.allData.armorBonus = 16;
                            mainActivity.allData.maxDex = 0;
                            str11 = resources.getStringArray(R.array.paladin_features_array)[0];
                            str12 = str4 + "Simple Weapons, Martial Weapons\n";
                            boolean[] zArr7 = this.armorProficiencies;
                            zArr7[0] = true;
                            zArr7[1] = true;
                            zArr7[2] = true;
                            zArr7[3] = true;
                            str3 = str3;
                            mainActivity.allData.offenseAbilityDisplay = 0;
                            mainActivity.characterAddWeapon(0, "Longsword", 0);
                            mainActivity.characterAddWeapon(1, "Javelin", 0);
                            str13 = "Paladin 1";
                            strConcat = "martial weapon + shield OR two martial weapons\nfive javelins OR simple melee weapon\nchain mail\npriest's pack OR explorer's pack\nholy symbol\n";
                        } else if (i9 == 9) {
                            mainActivity.allData.abilityScores.setSave(0, true);
                            mainActivity.allData.abilityScores.setSave(1, true);
                            mainActivity.allData.spellList.setCasterLevel(1);
                            mainActivity.allData.castingStatCode = 4;
                            mainActivity.allData.spellList.setSpellProgression(1);
                            str11 = resources.getStringArray(R.array.ranger_features_array)[0];
                            str12 = str4 + "Simple Weapons, Martial Weapons\n";
                            boolean[] zArr8 = this.armorProficiencies;
                            zArr8[0] = true;
                            zArr8[1] = true;
                            zArr8[3] = true;
                            strReplace = strReplace + "Language spoken by favored enemy (if any)\n";
                            str3 = str3;
                            mainActivity.allData.offenseAbilityDisplay = 0;
                            mainActivity.characterAddWeapon(0, "Shortsword", 0);
                            mainActivity.characterAddWeapon(1, "Longbow", 1);
                            str13 = "Ranger 1";
                            strConcat = "two shortswords OR two simple melee weapons\nlongbow + 20 arrows\ndungeoneer's pack OR explorer's pack\n";
                        } else if (i9 == 10) {
                            mainActivity.allData.abilityScores.setSave(2, true);
                            mainActivity.allData.abilityScores.setSave(5, true);
                            mainActivity.allData.spellList.setCasterLevel(1);
                            mainActivity.allData.castingStatCode = 5;
                            mainActivity.allData.armorBonus = 10;
                            str11 = resources.getStringArray(R.array.sorcerer_features_array)[0];
                            str12 = str4 + "Daggers, Darts, Slings, Quarterstaffs, Light Crossbows\n";
                            str3 = str3;
                            mainActivity.allData.offenseAbilityDisplay = 0;
                            mainActivity.characterAddWeapon(0, "Dagger", 1);
                            mainActivity.characterAddWeapon(1, "Light Crossbow", 1);
                            str13 = "Sorcerer 1";
                            strConcat = "light crossbow + 20 bolts OR simple weapon\ntwo daggers\nleather armor\ncomponent pouch OR arcane focus\ndungeoneer's pack OR explorer's pack\n";
                        } else {
                            mainActivity.allData.abilityScores.setSave(4, true);
                            mainActivity.allData.abilityScores.setSave(5, true);
                            mainActivity.allData.spellList.setCasterLevel(1);
                            mainActivity.allData.castingStatCode = 5;
                            mainActivity.allData.spellList.setSpellProgression(3);
                            mainActivity.allData.spellList.setCustomSlots(0, 1);
                            mainActivity.allData.armorBonus = 11;
                            str11 = resources.getStringArray(R.array.warlock_features_array)[0];
                            str12 = str4 + "Simple Weapons\n";
                            this.armorProficiencies[0] = true;
                            str3 = str3;
                            mainActivity.allData.offenseAbilityDisplay = 0;
                            mainActivity.characterAddWeapon(0, "Quarterstaff", 0);
                            mainActivity.characterAddWeapon(1, "Dagger", 0);
                            mainActivity.characterAddWeapon(2, "Light Crossbow", 1);
                            str13 = "Warlock 1";
                            strConcat = "light crossbow + 20 bolts OR simple weapon\nsimple weapon\ntwo daggers\nleather armor\ncomponent pouch OR arcane focus\nscholar's pack OR dungeoneer's pack\n";
                        }
                        i2 = this.backgroundCode;
                        if (i2 == 0) {
                            mainActivity.allData.skillInfo.setSkill(10, true);
                            mainActivity.allData.skillInfo.setSkill(8, true);
                            mainActivity.allData.noteList.setResource(3, 15);
                            strConcat = strConcat.concat("holy symbol\nprayer book\nstick of incense (5)\nvestments\nset of common clothes\nbelt pouch\n");
                            strReplace = strReplace + "Two Extra Languages\n";
                            str = str + "Acolyte Feature:\n• Receive aid from those who share your faith\n";
                        } else if (i2 == 1) {
                            mainActivity.allData.skillInfo.setSkill(14, true);
                            mainActivity.allData.skillInfo.setSkill(3, true);
                            mainActivity.allData.noteList.setResource(3, 15);
                            strConcat = strConcat.concat("crowbar\nset of dark common clothes\nhood\nbelt pouch\n");
                            str3 = str3 + "One type of gaming set\n";
                            if (!str3.contains("Thieves'")) {
                                str3 = str3 + "Thieves' Tools\n";
                            }
                            str = str + "Criminal Feature:\n• You know someone who can connect you with other criminals\n";
                        } else if (i2 == 2) {
                            mainActivity.allData.skillInfo.setSkill(9, true);
                            mainActivity.allData.skillInfo.setSkill(13, true);
                            mainActivity.allData.noteList.setResource(3, 10);
                            strConcat = strConcat.concat("set of artisan's tools\nshovel\niron pot\nset of common clothes\nbelt pouch\n");
                            str3 = str3 + "One type of artisan's tools\nVehicles (land)\n";
                            str = str + "Folk Hero Feature:\n• Commoners are willing to shelter you from some trouble\n";
                        } else if (i2 == 3) {
                            mainActivity.allData.skillInfo.setSkill(5, true);
                            mainActivity.allData.skillInfo.setSkill(17, true);
                            mainActivity.allData.noteList.setResource(3, 25);
                            strConcat = strConcat.concat("set of fine clothes\nsignet ring\nscroll of pedigree\npurse\n");
                            str3 = str3 + "One type of gaming set\n";
                            strReplace = strReplace + "One Extra Language\n";
                            str = str + "Noble Feature:\n• You can secure an audience with a local noble\n";
                        } else if (i2 == 4) {
                            mainActivity.allData.skillInfo.setSkill(4, true);
                            mainActivity.allData.skillInfo.setSkill(5, true);
                            mainActivity.allData.noteList.setResource(3, 10);
                            strConcat = strConcat.concat("bottle of black ink\nquill\nsmall knife\nletter\nset of common clothes\nbelt pouch\n");
                            strReplace = strReplace + "Two Extra Languages\n";
                            str = str + "Sage Feature:\n• You frequently know where to find information concerning lore\n";
                        } else if (i2 == 5) {
                            mainActivity.allData.skillInfo.setSkill(0, true);
                            mainActivity.allData.skillInfo.setSkill(15, true);
                            mainActivity.allData.noteList.setResource(3, 10);
                            strConcat = strConcat.concat("rank insignia\ntrophy\nset of bone dice OR deck of cards\nset of common clothes\nbelt pouch\n");
                            str3 = str3 + "One type of gaming set\nVehicles (land)\n";
                            str = str + "Soldier Feature:\n• You have influence within your former army/organization\n";
                        } else if (i2 == 6) {
                            mainActivity.allData.skillInfo.setSkill(2, true);
                            mainActivity.allData.skillInfo.setSkill(14, true);
                            mainActivity.allData.noteList.setResource(3, 15);
                            strConcat = strConcat.concat("disguise kit\nten bottles of colored ink OR set of weighted dice OR deck of marked cards OR signet ring of fake duke\nset of fine clothes\nbelt pouch\n");
                            str3 = str3 + "Disguise kit\nForgery kit\n";
                            str = str + "Charlatan Feature:\n• You can forge documents after seeing an example to copy\n";
                        } else if (i2 == 7) {
                            mainActivity.allData.skillInfo.setSkill(1, true);
                            mainActivity.allData.skillInfo.setSkill(16, true);
                            mainActivity.allData.noteList.setResource(3, 15);
                            strConcat = strConcat.concat("one musical instrument of your choice\na favor from an admirer\ncostume\nbelt pouch\n");
                            str3 = str3 + "Disguise kit\nOne type of musical instrument\n";
                            str = str + "Entertainer Feature:\n• Your performances tend to make people like you, and you can always find somewhere to perform\n";
                        } else if (i2 == 8) {
                            mainActivity.allData.skillInfo.setSkill(10, true);
                            mainActivity.allData.skillInfo.setSkill(17, true);
                            mainActivity.allData.noteList.setResource(3, 15);
                            strConcat = strConcat.concat("set of artisan's tools of your choice\nletter of introduction\nset of bone dice OR deck of cards\nset of traveler's clothes\nbelt pouch\n");
                            str3 = str3 + "One type of artisan's tools\n";
                            strReplace = strReplace + "One Extra Language\n";
                            str = str + "Guild Artisan Feature:\n• While you are in good standing with your guild, your guild can gain you access to powerful politicians\n";
                        } else if (i2 == 9) {
                            mainActivity.allData.skillInfo.setSkill(8, true);
                            mainActivity.allData.skillInfo.setSkill(11, true);
                            mainActivity.allData.noteList.setResource(3, 5);
                            strConcat = strConcat.concat("scroll case full of notes\nwinter blanket\nherbalism kit\nset of common clothes\n");
                            str3 = str3 + "Herbalism kit\n";
                            strReplace = strReplace + "One Extra Language\n";
                            str = str + "Hermit Feature:\n• Your seclusion granted you a unique revelation\n";
                        } else if (i2 == 10) {
                            mainActivity.allData.skillInfo.setSkill(0, true);
                            mainActivity.allData.skillInfo.setSkill(13, true);
                            mainActivity.allData.noteList.setResource(3, 10);
                            strConcat = strConcat.concat("staff\nhunting trap\ntrophy\nset of traveler's clothes\nbelt pouch\n");
                            str3 = str3 + "One type of musical instrument\n";
                            strReplace = strReplace + "One Extra Language\n";
                            str = str + "Outlander Feature:\n• You can always remember the layout of a region's geographical features, and can usually find enough food and water for six people\n";
                        } else if (i2 == 11) {
                            mainActivity.allData.skillInfo.setSkill(0, true);
                            mainActivity.allData.skillInfo.setSkill(12, true);
                            mainActivity.allData.noteList.setResource(3, 10);
                            strConcat = strConcat.concat("belaying pin (club)\n50 feet of silk rope\nlucky charm\nset of common clothes\nbelt pouch\n");
                            str3 = str3 + "Navigator's tools\nVehicles (water)\n";
                            str = str + "Sailor Feature:\n• You can arrange free passage on a ship for your party\n";
                        } else if (i2 == 12) {
                            mainActivity.allData.skillInfo.setSkill(2, true);
                            mainActivity.allData.skillInfo.setSkill(3, true);
                            mainActivity.allData.noteList.setResource(3, 10);
                            strConcat = strConcat.concat("small knife\nmap of your home city\npet mouse\ntoken of your parents\nset of common clothes\nbelt pouch\n");
                            str3 = str3 + "Disguise kit\nThieve's tools\n";
                            str = str + "Urchin Feature:\n• Your party can travel through a city twice as fast when not in combat\n";
                        }
                        zArr = this.armorProficiencies;
                        strConcat2 = zArr[0] ? "Light Armor" : "";
                        if (zArr[1]) {
                            if (strConcat2.length() > 1) {
                                strConcat2 = strConcat2.concat(", ");
                            }
                            strConcat2 = strConcat2 + "Medium Armor";
                        }
                        if (this.armorProficiencies[2]) {
                            if (strConcat2.length() > 1) {
                                strConcat2 = strConcat2 + ", ";
                            }
                            strConcat2 = strConcat2 + "Heavy Armor";
                        }
                        if (this.armorProficiencies[3]) {
                            if (strConcat2.length() > 1) {
                                strConcat2 = strConcat2 + ", ";
                            }
                            strConcat2 = strConcat2 + "Shields";
                        }
                        if (strConcat2.length() > 4) {
                            strConcat2 = strConcat2 + "\n";
                        }
                        mainActivity.allData.noteList.setNote(0, str + "Class Features:\n" + str11);
                        mainActivity.allData.noteList.setNote(1, strConcat2);
                        mainActivity.allData.noteList.setNote(2, str12);
                        mainActivity.allData.noteList.setNote(3, str3);
                        mainActivity.allData.noteList.setNote(4, strReplace);
                        mainActivity.allData.noteList.setNote(5, strConcat);
                        mainActivity.allData.noteList.setNote(7, str13);
                        mainActivity.allData.noteList.setNote(8, str2);
                        mainActivity.allData.noteList.setNote(9, this.backgroundName);
                        mainActivity.allData.noteList.setNote(16, str13);
                        mainActivity.allData.noteList.setResource(5, 0);
                        mainActivity.allData.hitDiceList.setDie(0, 1, i, 1);
                        mainActivity.allData.raceCode = this.raceCode;
                        mainActivity.allData.subraceCode = this.subraceCode;
                        mainActivity.allData.backgroundCode = this.backgroundCode;
                        mainActivity.allData.classTracker.newClass(this.classCode);
                        mainActivity.allData.saveToDB |= 940;
                        mainActivity.resetRemainingSlots(1);
                        if (z2) {
                            mainActivity.characterWizardRacialVariant();
                        } else {
                            mainActivity.characterWizardSetStats();
                        }
                    }
                    i = 6;
                    i2 = this.backgroundCode;
                    if (i2 == 0) {
                        mainActivity.allData.skillInfo.setSkill(10, true);
                        mainActivity.allData.skillInfo.setSkill(8, true);
                        mainActivity.allData.noteList.setResource(3, 15);
                        strConcat = strConcat.concat("holy symbol\nprayer book\nstick of incense (5)\nvestments\nset of common clothes\nbelt pouch\n");
                        strReplace = strReplace + "Two Extra Languages\n";
                        str = str + "Acolyte Feature:\n• Receive aid from those who share your faith\n";
                    } else if (i2 == 1) {
                        mainActivity.allData.skillInfo.setSkill(14, true);
                        mainActivity.allData.skillInfo.setSkill(3, true);
                        mainActivity.allData.noteList.setResource(3, 15);
                        strConcat = strConcat.concat("crowbar\nset of dark common clothes\nhood\nbelt pouch\n");
                        str3 = str3 + "One type of gaming set\n";
                        if (!str3.contains("Thieves'")) {
                            str3 = str3 + "Thieves' Tools\n";
                        }
                        str = str + "Criminal Feature:\n• You know someone who can connect you with other criminals\n";
                    } else if (i2 == 2) {
                        mainActivity.allData.skillInfo.setSkill(9, true);
                        mainActivity.allData.skillInfo.setSkill(13, true);
                        mainActivity.allData.noteList.setResource(3, 10);
                        strConcat = strConcat.concat("set of artisan's tools\nshovel\niron pot\nset of common clothes\nbelt pouch\n");
                        str3 = str3 + "One type of artisan's tools\nVehicles (land)\n";
                        str = str + "Folk Hero Feature:\n• Commoners are willing to shelter you from some trouble\n";
                    } else if (i2 == 3) {
                        mainActivity.allData.skillInfo.setSkill(5, true);
                        mainActivity.allData.skillInfo.setSkill(17, true);
                        mainActivity.allData.noteList.setResource(3, 25);
                        strConcat = strConcat.concat("set of fine clothes\nsignet ring\nscroll of pedigree\npurse\n");
                        str3 = str3 + "One type of gaming set\n";
                        strReplace = strReplace + "One Extra Language\n";
                        str = str + "Noble Feature:\n• You can secure an audience with a local noble\n";
                    } else if (i2 == 4) {
                        mainActivity.allData.skillInfo.setSkill(4, true);
                        mainActivity.allData.skillInfo.setSkill(5, true);
                        mainActivity.allData.noteList.setResource(3, 10);
                        strConcat = strConcat.concat("bottle of black ink\nquill\nsmall knife\nletter\nset of common clothes\nbelt pouch\n");
                        strReplace = strReplace + "Two Extra Languages\n";
                        str = str + "Sage Feature:\n• You frequently know where to find information concerning lore\n";
                    } else if (i2 == 5) {
                        mainActivity.allData.skillInfo.setSkill(0, true);
                        mainActivity.allData.skillInfo.setSkill(15, true);
                        mainActivity.allData.noteList.setResource(3, 10);
                        strConcat = strConcat.concat("rank insignia\ntrophy\nset of bone dice OR deck of cards\nset of common clothes\nbelt pouch\n");
                        str3 = str3 + "One type of gaming set\nVehicles (land)\n";
                        str = str + "Soldier Feature:\n• You have influence within your former army/organization\n";
                    } else if (i2 == 6) {
                        mainActivity.allData.skillInfo.setSkill(2, true);
                        mainActivity.allData.skillInfo.setSkill(14, true);
                        mainActivity.allData.noteList.setResource(3, 15);
                        strConcat = strConcat.concat("disguise kit\nten bottles of colored ink OR set of weighted dice OR deck of marked cards OR signet ring of fake duke\nset of fine clothes\nbelt pouch\n");
                        str3 = str3 + "Disguise kit\nForgery kit\n";
                        str = str + "Charlatan Feature:\n• You can forge documents after seeing an example to copy\n";
                    } else if (i2 == 7) {
                        mainActivity.allData.skillInfo.setSkill(1, true);
                        mainActivity.allData.skillInfo.setSkill(16, true);
                        mainActivity.allData.noteList.setResource(3, 15);
                        strConcat = strConcat.concat("one musical instrument of your choice\na favor from an admirer\ncostume\nbelt pouch\n");
                        str3 = str3 + "Disguise kit\nOne type of musical instrument\n";
                        str = str + "Entertainer Feature:\n• Your performances tend to make people like you, and you can always find somewhere to perform\n";
                    } else if (i2 == 8) {
                        mainActivity.allData.skillInfo.setSkill(10, true);
                        mainActivity.allData.skillInfo.setSkill(17, true);
                        mainActivity.allData.noteList.setResource(3, 15);
                        strConcat = strConcat.concat("set of artisan's tools of your choice\nletter of introduction\nset of bone dice OR deck of cards\nset of traveler's clothes\nbelt pouch\n");
                        str3 = str3 + "One type of artisan's tools\n";
                        strReplace = strReplace + "One Extra Language\n";
                        str = str + "Guild Artisan Feature:\n• While you are in good standing with your guild, your guild can gain you access to powerful politicians\n";
                    } else if (i2 == 9) {
                        mainActivity.allData.skillInfo.setSkill(8, true);
                        mainActivity.allData.skillInfo.setSkill(11, true);
                        mainActivity.allData.noteList.setResource(3, 5);
                        strConcat = strConcat.concat("scroll case full of notes\nwinter blanket\nherbalism kit\nset of common clothes\n");
                        str3 = str3 + "Herbalism kit\n";
                        strReplace = strReplace + "One Extra Language\n";
                        str = str + "Hermit Feature:\n• Your seclusion granted you a unique revelation\n";
                    } else if (i2 == 10) {
                        mainActivity.allData.skillInfo.setSkill(0, true);
                        mainActivity.allData.skillInfo.setSkill(13, true);
                        mainActivity.allData.noteList.setResource(3, 10);
                        strConcat = strConcat.concat("staff\nhunting trap\ntrophy\nset of traveler's clothes\nbelt pouch\n");
                        str3 = str3 + "One type of musical instrument\n";
                        strReplace = strReplace + "One Extra Language\n";
                        str = str + "Outlander Feature:\n• You can always remember the layout of a region's geographical features, and can usually find enough food and water for six people\n";
                    } else if (i2 == 11) {
                        mainActivity.allData.skillInfo.setSkill(0, true);
                        mainActivity.allData.skillInfo.setSkill(12, true);
                        mainActivity.allData.noteList.setResource(3, 10);
                        strConcat = strConcat.concat("belaying pin (club)\n50 feet of silk rope\nlucky charm\nset of common clothes\nbelt pouch\n");
                        str3 = str3 + "Navigator's tools\nVehicles (water)\n";
                        str = str + "Sailor Feature:\n• You can arrange free passage on a ship for your party\n";
                    } else if (i2 == 12) {
                        mainActivity.allData.skillInfo.setSkill(2, true);
                        mainActivity.allData.skillInfo.setSkill(3, true);
                        mainActivity.allData.noteList.setResource(3, 10);
                        strConcat = strConcat.concat("small knife\nmap of your home city\npet mouse\ntoken of your parents\nset of common clothes\nbelt pouch\n");
                        str3 = str3 + "Disguise kit\nThieve's tools\n";
                        str = str + "Urchin Feature:\n• Your party can travel through a city twice as fast when not in combat\n";
                    }
                    zArr = this.armorProficiencies;
                    if (zArr[0]) {
                    }
                    if (zArr[1]) {
                        if (strConcat2.length() > 1) {
                            strConcat2 = strConcat2.concat(", ");
                        }
                        strConcat2 = strConcat2 + "Medium Armor";
                    }
                    if (this.armorProficiencies[2]) {
                        if (strConcat2.length() > 1) {
                            strConcat2 = strConcat2 + ", ";
                        }
                        strConcat2 = strConcat2 + "Heavy Armor";
                    }
                    if (this.armorProficiencies[3]) {
                        if (strConcat2.length() > 1) {
                            strConcat2 = strConcat2 + ", ";
                        }
                        strConcat2 = strConcat2 + "Shields";
                    }
                    if (strConcat2.length() > 4) {
                        strConcat2 = strConcat2 + "\n";
                    }
                    mainActivity.allData.noteList.setNote(0, str + "Class Features:\n" + str11);
                    mainActivity.allData.noteList.setNote(1, strConcat2);
                    mainActivity.allData.noteList.setNote(2, str12);
                    mainActivity.allData.noteList.setNote(3, str3);
                    mainActivity.allData.noteList.setNote(4, strReplace);
                    mainActivity.allData.noteList.setNote(5, strConcat);
                    mainActivity.allData.noteList.setNote(7, str13);
                    mainActivity.allData.noteList.setNote(8, str2);
                    mainActivity.allData.noteList.setNote(9, this.backgroundName);
                    mainActivity.allData.noteList.setNote(16, str13);
                    mainActivity.allData.noteList.setResource(5, 0);
                    mainActivity.allData.hitDiceList.setDie(0, 1, i, 1);
                    mainActivity.allData.raceCode = this.raceCode;
                    mainActivity.allData.subraceCode = this.subraceCode;
                    mainActivity.allData.backgroundCode = this.backgroundCode;
                    mainActivity.allData.classTracker.newClass(this.classCode);
                    mainActivity.allData.saveToDB |= 940;
                    mainActivity.resetRemainingSlots(1);
                    if (z2) {
                        mainActivity.characterWizardRacialVariant();
                    } else {
                        mainActivity.characterWizardSetStats();
                    }
                }
                strConcat = str14;
            }
            i = 10;
            i2 = this.backgroundCode;
            if (i2 == 0) {
                mainActivity.allData.skillInfo.setSkill(10, true);
                mainActivity.allData.skillInfo.setSkill(8, true);
                mainActivity.allData.noteList.setResource(3, 15);
                strConcat = strConcat.concat("holy symbol\nprayer book\nstick of incense (5)\nvestments\nset of common clothes\nbelt pouch\n");
                strReplace = strReplace + "Two Extra Languages\n";
                str = str + "Acolyte Feature:\n• Receive aid from those who share your faith\n";
            } else if (i2 == 1) {
                mainActivity.allData.skillInfo.setSkill(14, true);
                mainActivity.allData.skillInfo.setSkill(3, true);
                mainActivity.allData.noteList.setResource(3, 15);
                strConcat = strConcat.concat("crowbar\nset of dark common clothes\nhood\nbelt pouch\n");
                str3 = str3 + "One type of gaming set\n";
                if (!str3.contains("Thieves'")) {
                    str3 = str3 + "Thieves' Tools\n";
                }
                str = str + "Criminal Feature:\n• You know someone who can connect you with other criminals\n";
            } else if (i2 == 2) {
                mainActivity.allData.skillInfo.setSkill(9, true);
                mainActivity.allData.skillInfo.setSkill(13, true);
                mainActivity.allData.noteList.setResource(3, 10);
                strConcat = strConcat.concat("set of artisan's tools\nshovel\niron pot\nset of common clothes\nbelt pouch\n");
                str3 = str3 + "One type of artisan's tools\nVehicles (land)\n";
                str = str + "Folk Hero Feature:\n• Commoners are willing to shelter you from some trouble\n";
            } else if (i2 == 3) {
                mainActivity.allData.skillInfo.setSkill(5, true);
                mainActivity.allData.skillInfo.setSkill(17, true);
                mainActivity.allData.noteList.setResource(3, 25);
                strConcat = strConcat.concat("set of fine clothes\nsignet ring\nscroll of pedigree\npurse\n");
                str3 = str3 + "One type of gaming set\n";
                strReplace = strReplace + "One Extra Language\n";
                str = str + "Noble Feature:\n• You can secure an audience with a local noble\n";
            } else if (i2 == 4) {
                mainActivity.allData.skillInfo.setSkill(4, true);
                mainActivity.allData.skillInfo.setSkill(5, true);
                mainActivity.allData.noteList.setResource(3, 10);
                strConcat = strConcat.concat("bottle of black ink\nquill\nsmall knife\nletter\nset of common clothes\nbelt pouch\n");
                strReplace = strReplace + "Two Extra Languages\n";
                str = str + "Sage Feature:\n• You frequently know where to find information concerning lore\n";
            } else if (i2 == 5) {
                mainActivity.allData.skillInfo.setSkill(0, true);
                mainActivity.allData.skillInfo.setSkill(15, true);
                mainActivity.allData.noteList.setResource(3, 10);
                strConcat = strConcat.concat("rank insignia\ntrophy\nset of bone dice OR deck of cards\nset of common clothes\nbelt pouch\n");
                str3 = str3 + "One type of gaming set\nVehicles (land)\n";
                str = str + "Soldier Feature:\n• You have influence within your former army/organization\n";
            } else if (i2 == 6) {
                mainActivity.allData.skillInfo.setSkill(2, true);
                mainActivity.allData.skillInfo.setSkill(14, true);
                mainActivity.allData.noteList.setResource(3, 15);
                strConcat = strConcat.concat("disguise kit\nten bottles of colored ink OR set of weighted dice OR deck of marked cards OR signet ring of fake duke\nset of fine clothes\nbelt pouch\n");
                str3 = str3 + "Disguise kit\nForgery kit\n";
                str = str + "Charlatan Feature:\n• You can forge documents after seeing an example to copy\n";
            } else if (i2 == 7) {
                mainActivity.allData.skillInfo.setSkill(1, true);
                mainActivity.allData.skillInfo.setSkill(16, true);
                mainActivity.allData.noteList.setResource(3, 15);
                strConcat = strConcat.concat("one musical instrument of your choice\na favor from an admirer\ncostume\nbelt pouch\n");
                str3 = str3 + "Disguise kit\nOne type of musical instrument\n";
                str = str + "Entertainer Feature:\n• Your performances tend to make people like you, and you can always find somewhere to perform\n";
            } else if (i2 == 8) {
                mainActivity.allData.skillInfo.setSkill(10, true);
                mainActivity.allData.skillInfo.setSkill(17, true);
                mainActivity.allData.noteList.setResource(3, 15);
                strConcat = strConcat.concat("set of artisan's tools of your choice\nletter of introduction\nset of bone dice OR deck of cards\nset of traveler's clothes\nbelt pouch\n");
                str3 = str3 + "One type of artisan's tools\n";
                strReplace = strReplace + "One Extra Language\n";
                str = str + "Guild Artisan Feature:\n• While you are in good standing with your guild, your guild can gain you access to powerful politicians\n";
            } else if (i2 == 9) {
                mainActivity.allData.skillInfo.setSkill(8, true);
                mainActivity.allData.skillInfo.setSkill(11, true);
                mainActivity.allData.noteList.setResource(3, 5);
                strConcat = strConcat.concat("scroll case full of notes\nwinter blanket\nherbalism kit\nset of common clothes\n");
                str3 = str3 + "Herbalism kit\n";
                strReplace = strReplace + "One Extra Language\n";
                str = str + "Hermit Feature:\n• Your seclusion granted you a unique revelation\n";
            } else if (i2 == 10) {
                mainActivity.allData.skillInfo.setSkill(0, true);
                mainActivity.allData.skillInfo.setSkill(13, true);
                mainActivity.allData.noteList.setResource(3, 10);
                strConcat = strConcat.concat("staff\nhunting trap\ntrophy\nset of traveler's clothes\nbelt pouch\n");
                str3 = str3 + "One type of musical instrument\n";
                strReplace = strReplace + "One Extra Language\n";
                str = str + "Outlander Feature:\n• You can always remember the layout of a region's geographical features, and can usually find enough food and water for six people\n";
            } else if (i2 == 11) {
                mainActivity.allData.skillInfo.setSkill(0, true);
                mainActivity.allData.skillInfo.setSkill(12, true);
                mainActivity.allData.noteList.setResource(3, 10);
                strConcat = strConcat.concat("belaying pin (club)\n50 feet of silk rope\nlucky charm\nset of common clothes\nbelt pouch\n");
                str3 = str3 + "Navigator's tools\nVehicles (water)\n";
                str = str + "Sailor Feature:\n• You can arrange free passage on a ship for your party\n";
            } else if (i2 == 12) {
                mainActivity.allData.skillInfo.setSkill(2, true);
                mainActivity.allData.skillInfo.setSkill(3, true);
                mainActivity.allData.noteList.setResource(3, 10);
                strConcat = strConcat.concat("small knife\nmap of your home city\npet mouse\ntoken of your parents\nset of common clothes\nbelt pouch\n");
                str3 = str3 + "Disguise kit\nThieve's tools\n";
                str = str + "Urchin Feature:\n• Your party can travel through a city twice as fast when not in combat\n";
            }
            zArr = this.armorProficiencies;
            if (zArr[0]) {
            }
            if (zArr[1]) {
                if (strConcat2.length() > 1) {
                    strConcat2 = strConcat2.concat(", ");
                }
                strConcat2 = strConcat2 + "Medium Armor";
            }
            if (this.armorProficiencies[2]) {
                if (strConcat2.length() > 1) {
                    strConcat2 = strConcat2 + ", ";
                }
                strConcat2 = strConcat2 + "Heavy Armor";
            }
            if (this.armorProficiencies[3]) {
                if (strConcat2.length() > 1) {
                    strConcat2 = strConcat2 + ", ";
                }
                strConcat2 = strConcat2 + "Shields";
            }
            if (strConcat2.length() > 4) {
                strConcat2 = strConcat2 + "\n";
            }
            mainActivity.allData.noteList.setNote(0, str + "Class Features:\n" + str11);
            mainActivity.allData.noteList.setNote(1, strConcat2);
            mainActivity.allData.noteList.setNote(2, str12);
            mainActivity.allData.noteList.setNote(3, str3);
            mainActivity.allData.noteList.setNote(4, strReplace);
            mainActivity.allData.noteList.setNote(5, strConcat);
            mainActivity.allData.noteList.setNote(7, str13);
            mainActivity.allData.noteList.setNote(8, str2);
            mainActivity.allData.noteList.setNote(9, this.backgroundName);
            mainActivity.allData.noteList.setNote(16, str13);
            mainActivity.allData.noteList.setResource(5, 0);
            mainActivity.allData.hitDiceList.setDie(0, 1, i, 1);
            mainActivity.allData.raceCode = this.raceCode;
            mainActivity.allData.subraceCode = this.subraceCode;
            mainActivity.allData.backgroundCode = this.backgroundCode;
            mainActivity.allData.classTracker.newClass(this.classCode);
            mainActivity.allData.saveToDB |= 940;
            mainActivity.resetRemainingSlots(1);
            if (z2) {
                mainActivity.characterWizardRacialVariant();
            } else {
                mainActivity.characterWizardSetStats();
            }
        }
        i = 8;
        i2 = this.backgroundCode;
        if (i2 == 0) {
            mainActivity.allData.skillInfo.setSkill(10, true);
            mainActivity.allData.skillInfo.setSkill(8, true);
            mainActivity.allData.noteList.setResource(3, 15);
            strConcat = strConcat.concat("holy symbol\nprayer book\nstick of incense (5)\nvestments\nset of common clothes\nbelt pouch\n");
            strReplace = strReplace + "Two Extra Languages\n";
            str = str + "Acolyte Feature:\n• Receive aid from those who share your faith\n";
        } else if (i2 == 1) {
            mainActivity.allData.skillInfo.setSkill(14, true);
            mainActivity.allData.skillInfo.setSkill(3, true);
            mainActivity.allData.noteList.setResource(3, 15);
            strConcat = strConcat.concat("crowbar\nset of dark common clothes\nhood\nbelt pouch\n");
            str3 = str3 + "One type of gaming set\n";
            if (!str3.contains("Thieves'")) {
                str3 = str3 + "Thieves' Tools\n";
            }
            str = str + "Criminal Feature:\n• You know someone who can connect you with other criminals\n";
        } else if (i2 == 2) {
            mainActivity.allData.skillInfo.setSkill(9, true);
            mainActivity.allData.skillInfo.setSkill(13, true);
            mainActivity.allData.noteList.setResource(3, 10);
            strConcat = strConcat.concat("set of artisan's tools\nshovel\niron pot\nset of common clothes\nbelt pouch\n");
            str3 = str3 + "One type of artisan's tools\nVehicles (land)\n";
            str = str + "Folk Hero Feature:\n• Commoners are willing to shelter you from some trouble\n";
        } else if (i2 == 3) {
            mainActivity.allData.skillInfo.setSkill(5, true);
            mainActivity.allData.skillInfo.setSkill(17, true);
            mainActivity.allData.noteList.setResource(3, 25);
            strConcat = strConcat.concat("set of fine clothes\nsignet ring\nscroll of pedigree\npurse\n");
            str3 = str3 + "One type of gaming set\n";
            strReplace = strReplace + "One Extra Language\n";
            str = str + "Noble Feature:\n• You can secure an audience with a local noble\n";
        } else if (i2 == 4) {
            mainActivity.allData.skillInfo.setSkill(4, true);
            mainActivity.allData.skillInfo.setSkill(5, true);
            mainActivity.allData.noteList.setResource(3, 10);
            strConcat = strConcat.concat("bottle of black ink\nquill\nsmall knife\nletter\nset of common clothes\nbelt pouch\n");
            strReplace = strReplace + "Two Extra Languages\n";
            str = str + "Sage Feature:\n• You frequently know where to find information concerning lore\n";
        } else if (i2 == 5) {
            mainActivity.allData.skillInfo.setSkill(0, true);
            mainActivity.allData.skillInfo.setSkill(15, true);
            mainActivity.allData.noteList.setResource(3, 10);
            strConcat = strConcat.concat("rank insignia\ntrophy\nset of bone dice OR deck of cards\nset of common clothes\nbelt pouch\n");
            str3 = str3 + "One type of gaming set\nVehicles (land)\n";
            str = str + "Soldier Feature:\n• You have influence within your former army/organization\n";
        } else if (i2 == 6) {
            mainActivity.allData.skillInfo.setSkill(2, true);
            mainActivity.allData.skillInfo.setSkill(14, true);
            mainActivity.allData.noteList.setResource(3, 15);
            strConcat = strConcat.concat("disguise kit\nten bottles of colored ink OR set of weighted dice OR deck of marked cards OR signet ring of fake duke\nset of fine clothes\nbelt pouch\n");
            str3 = str3 + "Disguise kit\nForgery kit\n";
            str = str + "Charlatan Feature:\n• You can forge documents after seeing an example to copy\n";
        } else if (i2 == 7) {
            mainActivity.allData.skillInfo.setSkill(1, true);
            mainActivity.allData.skillInfo.setSkill(16, true);
            mainActivity.allData.noteList.setResource(3, 15);
            strConcat = strConcat.concat("one musical instrument of your choice\na favor from an admirer\ncostume\nbelt pouch\n");
            str3 = str3 + "Disguise kit\nOne type of musical instrument\n";
            str = str + "Entertainer Feature:\n• Your performances tend to make people like you, and you can always find somewhere to perform\n";
        } else if (i2 == 8) {
            mainActivity.allData.skillInfo.setSkill(10, true);
            mainActivity.allData.skillInfo.setSkill(17, true);
            mainActivity.allData.noteList.setResource(3, 15);
            strConcat = strConcat.concat("set of artisan's tools of your choice\nletter of introduction\nset of bone dice OR deck of cards\nset of traveler's clothes\nbelt pouch\n");
            str3 = str3 + "One type of artisan's tools\n";
            strReplace = strReplace + "One Extra Language\n";
            str = str + "Guild Artisan Feature:\n• While you are in good standing with your guild, your guild can gain you access to powerful politicians\n";
        } else if (i2 == 9) {
            mainActivity.allData.skillInfo.setSkill(8, true);
            mainActivity.allData.skillInfo.setSkill(11, true);
            mainActivity.allData.noteList.setResource(3, 5);
            strConcat = strConcat.concat("scroll case full of notes\nwinter blanket\nherbalism kit\nset of common clothes\n");
            str3 = str3 + "Herbalism kit\n";
            strReplace = strReplace + "One Extra Language\n";
            str = str + "Hermit Feature:\n• Your seclusion granted you a unique revelation\n";
        } else if (i2 == 10) {
            mainActivity.allData.skillInfo.setSkill(0, true);
            mainActivity.allData.skillInfo.setSkill(13, true);
            mainActivity.allData.noteList.setResource(3, 10);
            strConcat = strConcat.concat("staff\nhunting trap\ntrophy\nset of traveler's clothes\nbelt pouch\n");
            str3 = str3 + "One type of musical instrument\n";
            strReplace = strReplace + "One Extra Language\n";
            str = str + "Outlander Feature:\n• You can always remember the layout of a region's geographical features, and can usually find enough food and water for six people\n";
        } else if (i2 == 11) {
            mainActivity.allData.skillInfo.setSkill(0, true);
            mainActivity.allData.skillInfo.setSkill(12, true);
            mainActivity.allData.noteList.setResource(3, 10);
            strConcat = strConcat.concat("belaying pin (club)\n50 feet of silk rope\nlucky charm\nset of common clothes\nbelt pouch\n");
            str3 = str3 + "Navigator's tools\nVehicles (water)\n";
            str = str + "Sailor Feature:\n• You can arrange free passage on a ship for your party\n";
        } else if (i2 == 12) {
            mainActivity.allData.skillInfo.setSkill(2, true);
            mainActivity.allData.skillInfo.setSkill(3, true);
            mainActivity.allData.noteList.setResource(3, 10);
            strConcat = strConcat.concat("small knife\nmap of your home city\npet mouse\ntoken of your parents\nset of common clothes\nbelt pouch\n");
            str3 = str3 + "Disguise kit\nThieve's tools\n";
            str = str + "Urchin Feature:\n• Your party can travel through a city twice as fast when not in combat\n";
        }
        zArr = this.armorProficiencies;
        if (zArr[0]) {
        }
        if (zArr[1]) {
            if (strConcat2.length() > 1) {
                strConcat2 = strConcat2.concat(", ");
            }
            strConcat2 = strConcat2 + "Medium Armor";
        }
        if (this.armorProficiencies[2]) {
            if (strConcat2.length() > 1) {
                strConcat2 = strConcat2 + ", ";
            }
            strConcat2 = strConcat2 + "Heavy Armor";
        }
        if (this.armorProficiencies[3]) {
            if (strConcat2.length() > 1) {
                strConcat2 = strConcat2 + ", ";
            }
            strConcat2 = strConcat2 + "Shields";
        }
        if (strConcat2.length() > 4) {
            strConcat2 = strConcat2 + "\n";
        }
        mainActivity.allData.noteList.setNote(0, str + "Class Features:\n" + str11);
        mainActivity.allData.noteList.setNote(1, strConcat2);
        mainActivity.allData.noteList.setNote(2, str12);
        mainActivity.allData.noteList.setNote(3, str3);
        mainActivity.allData.noteList.setNote(4, strReplace);
        mainActivity.allData.noteList.setNote(5, strConcat);
        mainActivity.allData.noteList.setNote(7, str13);
        mainActivity.allData.noteList.setNote(8, str2);
        mainActivity.allData.noteList.setNote(9, this.backgroundName);
        mainActivity.allData.noteList.setNote(16, str13);
        mainActivity.allData.noteList.setResource(5, 0);
        mainActivity.allData.hitDiceList.setDie(0, 1, i, 1);
        mainActivity.allData.raceCode = this.raceCode;
        mainActivity.allData.subraceCode = this.subraceCode;
        mainActivity.allData.backgroundCode = this.backgroundCode;
        mainActivity.allData.classTracker.newClass(this.classCode);
        mainActivity.allData.saveToDB |= 940;
        mainActivity.resetRemainingSlots(1);
        if (z2) {
            mainActivity.characterWizardRacialVariant();
        } else {
            mainActivity.characterWizardSetStats();
        }
    }

    private static class CustomAdapter extends ArrayAdapter<CharSequence> {
        public CustomAdapter(Context context, int i, CharSequence[] charSequenceArr) {
            super(context, i, charSequenceArr);
        }

        public CustomAdapter(Context context, int i, int i2) {
            super(context, i, i2);
        }

        public static CustomAdapter createFromResource(Context context, int i, int i2) {
            return new CustomAdapter(context, i2, context.getResources().getTextArray(i));
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            View view2 = super.getView(i, view, viewGroup);
            ((TextView) view2).setTypeface(Typeface.create(Typeface.SANS_SERIF, 0));
            return view2;
        }
    }
}
