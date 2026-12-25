package io.github.arhor.dnd.companion.ui;

import android.content.res.Resources;

import androidx.fragment.app.FragmentManager;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.domain.Character;
import io.github.arhor.dnd.companion.ui.character.create.CreationWizardArchetypeDialog;
import io.github.arhor.dnd.companion.ui.character.create.CreationWizardFighterManeuversDialog;
import io.github.arhor.dnd.companion.ui.character.create.CreationWizardFighterStyleDialog;
import io.github.arhor.dnd.companion.ui.character.create.CreationWizardLevelingChoicesDialog;
import io.github.arhor.dnd.companion.ui.character.create.CreationWizardMonkDisciplinesDialog;
import io.github.arhor.dnd.companion.ui.character.create.CreationWizardRogueExpertiseDialog;
import io.github.arhor.dnd.companion.ui.character.create.CreationWizardSkillsDialog;
import io.github.arhor.dnd.companion.ui.character.create.CreationWizardSorcererMetamagicDialog;

public final class Levelisher {

    private Levelisher() {}

    public static void levelishness(
        MainActivity mainActivity,
        int classCode,
        int archetypeCode,
        int i3
    ) {
        boolean z;
        int i4;
        String str;
        int i5;
        int i6;
        int feature;
        int feature2;
        int i7;
        int i8;
        int feature3;
        int i9;
        int i10;
        String str2;
        String note;
        int iIndexOf;
        int iIndexOf2;
        String str3;
        String note2;
        int iIndexOf3;
        int iIndexOf4;
        int i11;
        int i12;
        String str4;
        String note3;
        int iIndexOf5;
        int iIndexOf6;
        String str5;
        String note4;
        int iIndexOf7;
        int iIndexOf8;
        int i13;
        String[] stringArray = new String[20];
        String[] stringArray2 = new String[20];
        Resources resources = mainActivity.getResources();
        try {
            if (classCode == 0) {
                if (archetypeCode == 0) {
                    stringArray2 = resources.getStringArray(R.array.cleric_knowledge_features);
                } else if (archetypeCode == 1) {
                    stringArray2 = resources.getStringArray(R.array.cleric_life_features);
                } else if (archetypeCode == 2) {
                    stringArray2 = resources.getStringArray(R.array.cleric_light_features);
                } else if (archetypeCode == 3) {
                    stringArray2 = resources.getStringArray(R.array.cleric_nature_features);
                } else if (archetypeCode == 4) {
                    stringArray2 = resources.getStringArray(R.array.cleric_tempest_features);
                } else if (archetypeCode == 5) {
                    stringArray2 = resources.getStringArray(R.array.cleric_trickery_features);
                } else if (archetypeCode == 6) {
                    stringArray2 = resources.getStringArray(R.array.cleric_war_features);
                } else if (archetypeCode == 7) {
                    stringArray2 = resources.getStringArray(R.array.cleric_death_features);
                } else if (archetypeCode == 8) {
                    stringArray2 = resources.getStringArray(R.array.cleric_arcana_features);
                }
            } else if (classCode == 1) {
                if (archetypeCode == 0) {
                    stringArray2 = resources.getStringArray(R.array.fighter_champion_features);
                } else if (archetypeCode == 1) {
                    stringArray2 = resources.getStringArray(R.array.fighter_master_features);
                } else if (archetypeCode == 2) {
                    stringArray2 = resources.getStringArray(R.array.fighter_eldritch_features);
                } else if (archetypeCode == 3) {
                    stringArray2 = resources.getStringArray(R.array.fighter_knight_features);
                }
            } else if (classCode == 2) {
                if (archetypeCode == 0) {
                    stringArray2 = resources.getStringArray(R.array.rogue_thief_features);
                } else if (archetypeCode == 1) {
                    stringArray2 = resources.getStringArray(R.array.rogue_assassin_features);
                } else if (archetypeCode == 2) {
                    stringArray2 = resources.getStringArray(R.array.rogue_trickster_features);
                } else if (archetypeCode == 3) {
                    stringArray2 = resources.getStringArray(R.array.rogue_mastermind_features);
                } else if (archetypeCode == 4) {
                    stringArray2 = resources.getStringArray(R.array.rogue_swashbuckler_features);
                }
            } else if (classCode == 3) {
                if (archetypeCode == 0) {
                    stringArray2 = resources.getStringArray(R.array.wizard_abjuration_features);
                } else if (archetypeCode == 1) {
                    stringArray2 = resources.getStringArray(R.array.wizard_conjuration_features);
                } else if (archetypeCode == 2) {
                    stringArray2 = resources.getStringArray(R.array.wizard_divination_features);
                } else if (archetypeCode == 3) {
                    stringArray2 = resources.getStringArray(R.array.wizard_enchantment_features);
                } else if (archetypeCode == 4) {
                    stringArray2 = resources.getStringArray(R.array.wizard_evocation_features);
                } else if (archetypeCode == 5) {
                    stringArray2 = resources.getStringArray(R.array.wizard_illusion_features);
                } else if (archetypeCode == 6) {
                    stringArray2 = resources.getStringArray(R.array.wizard_necromancy_features);
                } else if (archetypeCode == 7) {
                    stringArray2 = resources.getStringArray(R.array.wizard_transmutation_features);
                } else if (archetypeCode == 8) {
                    stringArray2 = resources.getStringArray(R.array.wizard_blade_features);
                }
            } else if (classCode == 4) {
                if (archetypeCode == 0) {
                    stringArray2 = resources.getStringArray(R.array.barbarian_berserker_features);
                } else if (archetypeCode == 1) {
                    stringArray2 = resources.getStringArray(R.array.barbarian_totem_features);
                } else if (archetypeCode == 2) {
                    stringArray2 = resources.getStringArray(R.array.barbarian_battlerager_features);
                }
            } else if (classCode == 5) {
                if (archetypeCode == 0) {
                    stringArray2 = resources.getStringArray(R.array.bard_lore_features);
                } else if (archetypeCode == 1) {
                    stringArray2 = resources.getStringArray(R.array.bard_valor_features);
                }
            } else if (classCode == 6) {
                if (archetypeCode == 0) {
                    stringArray2 = resources.getStringArray(R.array.druid_land_features);
                } else if (archetypeCode == 1) {
                    stringArray2 = resources.getStringArray(R.array.druid_moon_features);
                }
            } else if (classCode == 7) {
                if (archetypeCode == 0) {
                    stringArray2 = resources.getStringArray(R.array.monk_hand_features);
                } else if (archetypeCode == 1) {
                    stringArray2 = resources.getStringArray(R.array.monk_shadow_features);
                } else if (archetypeCode == 2) {
                    stringArray2 = resources.getStringArray(R.array.monk_elements_features);
                } else if (archetypeCode == 3) {
                    stringArray2 = resources.getStringArray(R.array.monk_death_features);
                } else if (archetypeCode == 4) {
                    stringArray2 = resources.getStringArray(R.array.monk_light_features);
                }
            } else if (classCode == 8) {
                if (archetypeCode == 0) {
                    stringArray2 = resources.getStringArray(R.array.paladin_devotion_features);
                } else if (archetypeCode == 1) {
                    stringArray2 = resources.getStringArray(R.array.paladin_ancients_features);
                } else if (archetypeCode == 2) {
                    stringArray2 = resources.getStringArray(R.array.paladin_vengeance_features);
                } else if (archetypeCode == 3) {
                    stringArray2 = resources.getStringArray(R.array.paladin_oathbreaker_features);
                } else if (archetypeCode == 4) {
                    stringArray2 = resources.getStringArray(R.array.paladin_crown_features);
                }
            } else if (classCode == 9) {
                if (archetypeCode == 0) {
                    stringArray2 = resources.getStringArray(R.array.ranger_hunter_features);
                } else if (archetypeCode == 1) {
                    stringArray2 = resources.getStringArray(R.array.ranger_beastmaster_features);
                }
            } else if (classCode == 10) {
                if (archetypeCode == 0) {
                    stringArray2 = resources.getStringArray(R.array.sorcerer_draconic_features);
                } else if (archetypeCode == 1) {
                    stringArray2 = resources.getStringArray(R.array.sorcerer_wild_features);
                } else if (archetypeCode == 2) {
                    stringArray2 = resources.getStringArray(R.array.sorcerer_storm_features);
                }
            } else {
                if (classCode == 11) {
                    stringArray = resources.getStringArray(R.array.warlock_features_array);
                    if (archetypeCode == 0) {
                        stringArray2 = resources.getStringArray(R.array.warlock_archfey_features);
                    } else if (archetypeCode == 1) {
                        stringArray2 = resources.getStringArray(R.array.warlock_fiend_features);
                    } else if (archetypeCode == 2) {
                        stringArray2 = resources.getStringArray(R.array.warlock_oldone_features);
                    } else if (archetypeCode == 3) {
                        stringArray2 = resources.getStringArray(R.array.warlock_undead_features);
                    }
                }
                if (archetypeCode < 0) {
                    stringArray2 = null;
                }
                z = true;
                if (z) {
                    String levelString = mainActivity.allData.classTracker.getLevelString(resources.getStringArray(R.array.class_names_array));
                    if (classCode != 3) {
                        i4 = 4;
                    } else if (classCode == 1 || classCode == 8 || classCode == 9) {
                        i4 = 6;
                    } else {
                        i4 = classCode == 4 ? 7 : 5;
                    }
                    if (classCode == 10 && archetypeCode == 0) {
                        i4++;
                    }
                    if (mainActivity.allData.raceCode == 0 && mainActivity.allData.subraceCode == 0) {
                        i4++;
                    }
                    if (mainActivity.allData.featCode.contains(39)) {
                        i4 += 2;
                    }
                    if (stringArray != null || stringArray.length < i3) {
                        str = "";
                    } else {
                        int i14 = i3 - 1;
                        if (!stringArray[i14].isEmpty()) {
                            str = stringArray[i14];
                        } else {
                            str = "";
                        }
                    }
                    if (stringArray2 != null && stringArray2.length >= i3) {
                        i13 = i3 - 1;
                        if (!stringArray2[i13].isEmpty()) {
                            str = str + stringArray2[i13];
                        }
                    }
                    mainActivity.setCasterLevel();
                    if (i3 == 1) {
                        if (classCode == 0 || classCode == 1) {
                            mainActivity.characterMulticlassProficiencies(classCode);
                            mainActivity.characterWizardStartingFeatureSelections(classCode);
                        }
                        if (classCode == 2) {
                            mainActivity.characterMulticlassProficiencies(classCode);
                            FragmentManager supportFragmentManager = mainActivity.getSupportFragmentManager();
                            CreationWizardSkillsDialog creationWizardSkillsDialog = new CreationWizardSkillsDialog();
                            creationWizardSkillsDialog.bonus = 1;
                            creationWizardSkillsDialog.exitCode = 5;
                            creationWizardSkillsDialog.show(supportFragmentManager, "fragment_edit_name");
                        } else if (classCode == 4) {
                            mainActivity.characterMulticlassProficiencies(classCode);
                            if (mainActivity.allData.classTracker.getClassLevel(7) > 0) {
                                str = str + resources.getString(R.string.feature_unarmored_defense_barbarian);
                            }
                        } else if (classCode == 5) {
                            io.github.arhor.dnd.companion.domain.Character characterVar = mainActivity.allData;
                            characterVar.setOffenseResourceWithRemaining(2, 2, characterVar.abilityScores.getMod(5));
                            mainActivity.allData.setResourceExtra(2, 6);
                            mainActivity.characterMulticlassProficiencies(classCode);
                            FragmentManager supportFragmentManager2 = mainActivity.getSupportFragmentManager();
                            CreationWizardSkillsDialog creationWizardSkillsDialog2 = new CreationWizardSkillsDialog();
                            creationWizardSkillsDialog2.bonus = 1;
                            creationWizardSkillsDialog2.exitCode = 4;
                            creationWizardSkillsDialog2.show(supportFragmentManager2, "fragment_edit_name");
                        } else if (classCode == 6) {
                            mainActivity.characterMulticlassProficiencies(classCode);
                        } else if (classCode == 7) {
                            mainActivity.characterMulticlassProficiencies(classCode);
                            if (mainActivity.allData.classTracker.getClassLevel(4) > 0) {
                                str = str + resources.getString(R.string.feature_unarmored_defense_monk);
                            }
                        } else if (classCode == 8) {
                            mainActivity.allData.setOffenseResourceWithRemaining(2, 9, 5);
                            mainActivity.characterMulticlassProficiencies(classCode);
                        } else if (classCode == 9) {
                            mainActivity.characterMulticlassProficiencies(classCode);
                            FragmentManager supportFragmentManager3 = mainActivity.getSupportFragmentManager();
                            CreationWizardSkillsDialog creationWizardSkillsDialog3 = new CreationWizardSkillsDialog();
                            creationWizardSkillsDialog3.bonus = 1;
                            creationWizardSkillsDialog3.exitCode = 6;
                            creationWizardSkillsDialog3.show(supportFragmentManager3, "fragment_edit_name");
                        } else if (classCode == 10) {
                            mainActivity.characterWizardStartingFeatureSelections(classCode);
                        } else if (classCode == 11) {
                            mainActivity.characterMulticlassProficiencies(classCode);
                            mainActivity.characterWizardStartingFeatureSelections(classCode);
                        }
                    } else if (i3 == 2) {
                        if (classCode == 0) {
                            mainActivity.allData.setOffenseResourceWithRemaining(2, 3, 1);
                        } else if (classCode == 1) {
                            mainActivity.allData.setOffenseResourceWithRemaining(2, 5, 1);
                        } else if (classCode != 3) {
                            if (classCode == 6) {
                                mainActivity.allData.setOffenseResourceWithRemaining(2, 4, 2);
                            }
                            FragmentManager supportFragmentManager4 = mainActivity.getSupportFragmentManager();
                            CreationWizardArchetypeDialog creationWizardArchetypeDialog = new CreationWizardArchetypeDialog();
                            creationWizardArchetypeDialog.class_code = classCode;
                            creationWizardArchetypeDialog.show(supportFragmentManager4, "fragment_edit_name");
                        } else if (classCode == 5) {
                            for (int i15 = 0; i15 < 18; i15++) {
                                mainActivity.allData.skillInfo.setHalf(i15, true);
                            }
                        } else if (classCode == 7) {
                            mainActivity.allData.speedMiscMod += 10;
                            mainActivity.allData.saveToDB |= 32;
                        } else if (classCode == 8 || classCode == 9) {
                            FragmentManager supportFragmentManager5 = mainActivity.getSupportFragmentManager();
                            CreationWizardFighterStyleDialog creationWizardFighterStyleDialog = new CreationWizardFighterStyleDialog();
                            creationWizardFighterStyleDialog.class_code = classCode;
                            creationWizardFighterStyleDialog.continue_wizard = false;
                            creationWizardFighterStyleDialog.show(supportFragmentManager5, "fragment_edit_name");
                        } else if (classCode == 11) {
                            mainActivity.characterWarlockInvocation(i3);
                        }
                    } else if (i3 == 3) {
                        if (classCode == 0 || archetypeCode < 0 || archetypeCode > 7) {
                            if (classCode >= 1 || classCode > 9 || classCode == 3) {
                                i9 = 6;
                            } else {
                                i9 = 6;
                                if (classCode != 6) {
                                    FragmentManager supportFragmentManager6 = mainActivity.getSupportFragmentManager();
                                    CreationWizardArchetypeDialog creationWizardArchetypeDialog2 = new CreationWizardArchetypeDialog();
                                    creationWizardArchetypeDialog2.class_code = classCode;
                                    creationWizardArchetypeDialog2.show(supportFragmentManager6, "fragment_edit_name");
                                }
                            }
                            if ((classCode != i9 && archetypeCode == 0) || classCode == 11) {
                                FragmentManager supportFragmentManager7 = mainActivity.getSupportFragmentManager();
                                CreationWizardLevelingChoicesDialog creationWizardLevelingChoicesDialog = new CreationWizardLevelingChoicesDialog();
                                creationWizardLevelingChoicesDialog.class_code = classCode;
                                creationWizardLevelingChoicesDialog.level_code = i3;
                                creationWizardLevelingChoicesDialog.show(supportFragmentManager7, "fragment_edit_name");
                            } else if (classCode == 10) {
                                FragmentManager supportFragmentManager8 = mainActivity.getSupportFragmentManager();
                                CreationWizardSorcererMetamagicDialog creationWizardSorcererMetamagicDialog = new CreationWizardSorcererMetamagicDialog();
                                creationWizardSorcererMetamagicDialog.setLevel(i3);
                                creationWizardSorcererMetamagicDialog.show(supportFragmentManager8, "fragment_edit_name");
                            }
                        } else {
                            mainActivity.addArchetypeSpellsToSpellbook(classCode, archetypeCode, 2);
                        }
                    } else if (i3 == 5) {
                        if (classCode != 0 && archetypeCode >= 0 && archetypeCode <= 7) {
                            mainActivity.addArchetypeSpellsToSpellbook(classCode, archetypeCode, 3);
                        } else if (classCode == 1) {
                            if (mainActivity.allData.classTracker.getClassLevel(4) < 5 && mainActivity.allData.classTracker.getClassLevel(7) < 5 && mainActivity.allData.classTracker.getClassLevel(8) < 5 && mainActivity.allData.classTracker.getClassLevel(9) < 5 && ((mainActivity.allData.classTracker.getClassLevel(5) < 6 || mainActivity.allData.classTracker.getArchetypeCode(5) != 1) && (mainActivity.allData.classTracker.getClassLevel(3) < 6 || mainActivity.allData.classTracker.getArchetypeCode(3) != 8))) {
                                str = str + resources.getString(R.string.feature_extra_attack);
                            }
                        } else if (classCode == 4) {
                            mainActivity.allData.speedMiscMod += 10;
                            mainActivity.allData.saveToDB |= 32;
                            if (mainActivity.allData.classTracker.getClassLevel(1) < 5 && mainActivity.allData.classTracker.getClassLevel(7) < 5 && mainActivity.allData.classTracker.getClassLevel(8) < 5 && mainActivity.allData.classTracker.getClassLevel(9) < 5 && ((mainActivity.allData.classTracker.getClassLevel(5) < 6 || mainActivity.allData.classTracker.getArchetypeCode(5) != 1) && (mainActivity.allData.classTracker.getClassLevel(3) < 6 || mainActivity.allData.classTracker.getArchetypeCode(3) != 8))) {
                                str = str + resources.getString(R.string.feature_extra_attack);
                            }
                        } else if (classCode == 5) {
                            mainActivity.allData.setResourceExtra(2, 8);
                        } else if (classCode == 6) {
                            feature3 = mainActivity.allData.classTracker.getFeature(classCode, 0, 0);
                            if (feature3 >= 0 && feature3 < 8) {
                                mainActivity.addArchetypeSpellsToSpellbook(classCode, feature3, 3);
                            }
                        } else if (classCode == 7) {
                            if (mainActivity.allData.classTracker.getClassLevel(1) < 5 && mainActivity.allData.classTracker.getClassLevel(4) < 5 && mainActivity.allData.classTracker.getClassLevel(8) < 5 && mainActivity.allData.classTracker.getClassLevel(9) < 5 && ((mainActivity.allData.classTracker.getClassLevel(5) < 6 || mainActivity.allData.classTracker.getArchetypeCode(5) != 1) && (mainActivity.allData.classTracker.getClassLevel(3) < 6 || mainActivity.allData.classTracker.getArchetypeCode(3) != 8))) {
                                str = str + resources.getString(R.string.feature_extra_attack);
                            }
                        } else if (classCode == 8) {
                            if (mainActivity.allData.classTracker.getClassLevel(1) < 5 && mainActivity.allData.classTracker.getClassLevel(4) < 5 && mainActivity.allData.classTracker.getClassLevel(7) < 5 && mainActivity.allData.classTracker.getClassLevel(9) < 5 && ((mainActivity.allData.classTracker.getClassLevel(5) < 6 || mainActivity.allData.classTracker.getArchetypeCode(5) != 1) && (mainActivity.allData.classTracker.getClassLevel(3) < 6 || mainActivity.allData.classTracker.getArchetypeCode(3) != 8))) {
                                str = str + resources.getString(R.string.feature_extra_attack);
                            }
                            if (archetypeCode >= 0 && archetypeCode <= 3) {
                                mainActivity.addArchetypeSpellsToSpellbook(classCode, archetypeCode, 2);
                            }
                        } else if (classCode == 9) {
                            if (mainActivity.allData.classTracker.getClassLevel(1) < 5 && mainActivity.allData.classTracker.getClassLevel(4) < 5 && mainActivity.allData.classTracker.getClassLevel(7) < 5 && mainActivity.allData.classTracker.getClassLevel(8) < 5 && ((mainActivity.allData.classTracker.getClassLevel(5) < 6 || mainActivity.allData.classTracker.getArchetypeCode(5) != 1) && (mainActivity.allData.classTracker.getClassLevel(3) < 6 || mainActivity.allData.classTracker.getArchetypeCode(3) != 8))) {
                                str = str + resources.getString(R.string.feature_extra_attack);
                            }
                        } else if (classCode == 11) {
                            mainActivity.characterWarlockInvocation(i3);
                        }
                    } else if (i3 == 6) {
                        if (classCode == 0) {
                            mainActivity.allData.setResourceValue(3, 2);
                        } else if (classCode == 1) {
                            mainActivity.characterStatIncrease();
                        } else if (classCode == 2) {
                            FragmentManager supportFragmentManager9 = mainActivity.getSupportFragmentManager();
                            CreationWizardRogueExpertiseDialog creationWizardRogueExpertiseDialog = new CreationWizardRogueExpertiseDialog();
                            creationWizardRogueExpertiseDialog.classNum = 2;
                            creationWizardRogueExpertiseDialog.continue_wizard = false;
                            creationWizardRogueExpertiseDialog.show(supportFragmentManager9, "fragment_edit_name");
                        } else if (classCode == 3) {
                            if (archetypeCode == 6) {
                                if (!mainActivity.allData.spellList.containsSpell(3, "Animate Dead")) {
                                    if (mainActivity.allData.spellList.getSlotsUsed(3) > 24) {
                                        mainActivity.allData.spellList.removeSpell(3, mainActivity.allData.spellList.getSlotsUsed(3) - 1);
                                    }
                                    mainActivity.allData.spellList.addSpell(3, "Animate Dead");
                                }
                            } else if (archetypeCode == 8 && mainActivity.allData.classTracker.getClassLevel(1) < 5 && mainActivity.allData.classTracker.getClassLevel(4) < 5 && mainActivity.allData.classTracker.getClassLevel(7) < 5 && mainActivity.allData.classTracker.getClassLevel(8) < 5 && mainActivity.allData.classTracker.getClassLevel(9) < 5 && ((mainActivity.allData.classTracker.getClassLevel(5) < 6 || mainActivity.allData.classTracker.getArchetypeCode(3) != 1) && (mainActivity.allData.classTracker.getClassLevel(11) < 5 || !mainActivity.allData.classTracker.getFeatureList(11, 1).contains(27)))) {
                                str = str + resources.getString(R.string.feature_extra_attack);
                            }
                        } else if (classCode == 4) {
                            if (archetypeCode == 1) {
                                FragmentManager supportFragmentManager10 = mainActivity.getSupportFragmentManager();
                                CreationWizardLevelingChoicesDialog creationWizardLevelingChoicesDialog2 = new CreationWizardLevelingChoicesDialog();
                                creationWizardLevelingChoicesDialog2.class_code = classCode;
                                creationWizardLevelingChoicesDialog2.level_code = i3;
                                creationWizardLevelingChoicesDialog2.show(supportFragmentManager10, "fragment_edit_name");
                            }
                        } else if (classCode == 5) {
                            if (archetypeCode == 1 && mainActivity.allData.classTracker.getClassLevel(1) < 5 && mainActivity.allData.classTracker.getClassLevel(4) < 5 && mainActivity.allData.classTracker.getClassLevel(7) < 5 && mainActivity.allData.classTracker.getClassLevel(8) < 5 && mainActivity.allData.classTracker.getClassLevel(9) < 5 && ((mainActivity.allData.classTracker.getClassLevel(3) < 6 || mainActivity.allData.classTracker.getArchetypeCode(3) != 8) && (mainActivity.allData.classTracker.getClassLevel(11) < 5 || !mainActivity.allData.classTracker.getFeatureList(11, 1).contains(27)))) {
                                str = str + resources.getString(R.string.feature_extra_attack);
                            }
                        } else if (classCode == 7) {
                            mainActivity.allData.speedMiscMod += 5;
                            mainActivity.allData.saveToDB |= 32;
                            if (archetypeCode == 2) {
                                FragmentManager supportFragmentManager11 = mainActivity.getSupportFragmentManager();
                                CreationWizardMonkDisciplinesDialog creationWizardMonkDisciplinesDialog = new CreationWizardMonkDisciplinesDialog();
                                creationWizardMonkDisciplinesDialog.setLevel(i3);
                                creationWizardMonkDisciplinesDialog.show(supportFragmentManager11, "fragment_edit_name");
                            }
                        } else if (classCode == 8) {
                            mainActivity.allData.abilityScores.setAbilityToAllSaves(6);
                        }
                    } else if (i3 == 7) {
                        if (classCode != 0 && archetypeCode >= 0 && archetypeCode <= 7) {
                            mainActivity.addArchetypeSpellsToSpellbook(classCode, archetypeCode, 4);
                        } else if (classCode == 1) {
                            if (archetypeCode == 0) {
                                for (i8 = 0; i8 < 4; i8++) {
                                    mainActivity.allData.skillInfo.setHalf(i8, true);
                                    mainActivity.allData.skillInfo.setRoundUp(i8, true);
                                }
                            } else if (archetypeCode == 1) {
                                if (mainActivity.allData.featCode.contains(22)) {
                                    i7 = 6;
                                } else {
                                    i7 = 5;
                                }
                                mainActivity.allData.setResourceValue(7, i7);
                                FragmentManager supportFragmentManager12 = mainActivity.getSupportFragmentManager();
                                CreationWizardFighterManeuversDialog creationWizardFighterManeuversDialog = new CreationWizardFighterManeuversDialog();
                                creationWizardFighterManeuversDialog.setStartingVariables(i3, 0);
                                creationWizardFighterManeuversDialog.show(supportFragmentManager12, "fragment_edit_name");
                            } else if (archetypeCode == 3) {
                                if (!mainActivity.allData.skillInfo.getSkill(17)) {
                                    mainActivity.allData.skillInfo.setSkill(17, true);
                                } else {
                                    mainActivity.levelingChoiceSkillsDialog(1);
                                }
                                mainActivity.allData.skillInfo.setDouble(17, true);
                            }
                        } else if (classCode == 6) {
                            feature2 = mainActivity.allData.classTracker.getFeature(classCode, 0, 0);
                            if (feature2 >= 0 && feature2 < 8) {
                                mainActivity.addArchetypeSpellsToSpellbook(classCode, feature2, 4);
                            }
                        } else if (classCode == 9) {
                            if (archetypeCode == 0) {
                                FragmentManager supportFragmentManager13 = mainActivity.getSupportFragmentManager();
                                CreationWizardLevelingChoicesDialog creationWizardLevelingChoicesDialog3 = new CreationWizardLevelingChoicesDialog();
                                creationWizardLevelingChoicesDialog3.class_code = classCode;
                                creationWizardLevelingChoicesDialog3.level_code = i3;
                                creationWizardLevelingChoicesDialog3.show(supportFragmentManager13, "fragment_edit_name");
                            }
                        } else if (classCode == 11) {
                            mainActivity.characterWarlockInvocation(i3);
                        }
                    } else if (i3 == 9) {
                        if (classCode != 0 && archetypeCode >= 0 && archetypeCode <= 7) {
                            mainActivity.addArchetypeSpellsToSpellbook(classCode, archetypeCode, 5);
                        } else if (classCode == 1) {
                            mainActivity.allData.setOffenseResourceWithRemaining(2, 6, 1);
                        } else if (classCode == 6) {
                            feature = mainActivity.allData.classTracker.getFeature(classCode, 0, 0);
                            if (feature >= 0 && feature < 8) {
                                mainActivity.addArchetypeSpellsToSpellbook(classCode, feature, 5);
                            }
                        } else if (classCode == 8) {
                            if (archetypeCode >= 0 && archetypeCode <= 3) {
                                mainActivity.addArchetypeSpellsToSpellbook(classCode, archetypeCode, 3);
                            }
                        } else if (classCode == 11) {
                            mainActivity.characterWarlockInvocation(i3);
                        }
                    } else if (i3 == 10) {
                        if (classCode == 1) {
                            if (archetypeCode == 0) {
                                FragmentManager supportFragmentManager14 = mainActivity.getSupportFragmentManager();
                                CreationWizardFighterStyleDialog creationWizardFighterStyleDialog2 = new CreationWizardFighterStyleDialog();
                                creationWizardFighterStyleDialog2.class_code = 1;
                                creationWizardFighterStyleDialog2.continue_wizard = false;
                                creationWizardFighterStyleDialog2.show(supportFragmentManager14, "fragment_edit_name");
                            } else if (archetypeCode == 1) {
                                mainActivity.allData.setResourceExtra(7, 10);
                                FragmentManager supportFragmentManager15 = mainActivity.getSupportFragmentManager();
                                CreationWizardFighterManeuversDialog creationWizardFighterManeuversDialog2 = new CreationWizardFighterManeuversDialog();
                                creationWizardFighterManeuversDialog2.setStartingVariables(i3, 0);
                                creationWizardFighterManeuversDialog2.show(supportFragmentManager15, "fragment_edit_name");
                            }
                        } else if (classCode == 2) {
                            mainActivity.characterStatIncrease();
                        } else if (classCode == 3) {
                            if (archetypeCode == 7) {
                                if (mainActivity.allData.spellList.getSlotsUsed(4) > 24) {
                                    mainActivity.allData.spellList.removeSpell(4, mainActivity.allData.spellList.getSlotsUsed(4) - 1);
                                }
                                mainActivity.allData.spellList.addSpell(4, "Polymorph");
                            }
                        } else if (classCode == 5) {
                            mainActivity.allData.setResourceExtra(2, 10);
                            FragmentManager supportFragmentManager16 = mainActivity.getSupportFragmentManager();
                            CreationWizardRogueExpertiseDialog creationWizardRogueExpertiseDialog2 = new CreationWizardRogueExpertiseDialog();
                            creationWizardRogueExpertiseDialog2.classNum = 5;
                            creationWizardRogueExpertiseDialog2.continue_wizard = false;
                            creationWizardRogueExpertiseDialog2.show(supportFragmentManager16, "fragment_edit_name");
                        } else if (classCode == 7) {
                            mainActivity.allData.speedMiscMod += 5;
                            mainActivity.allData.saveToDB |= 32;
                        } else if (classCode == 10) {
                            FragmentManager supportFragmentManager17 = mainActivity.getSupportFragmentManager();
                            CreationWizardSorcererMetamagicDialog creationWizardSorcererMetamagicDialog2 = new CreationWizardSorcererMetamagicDialog();
                            creationWizardSorcererMetamagicDialog2.setLevel(i3);
                            creationWizardSorcererMetamagicDialog2.show(supportFragmentManager17, "fragment_edit_name");
                        }
                    } else if (i3 == 11) {
                        if (classCode == 7) {
                            if (archetypeCode == 2) {
                                FragmentManager supportFragmentManager18 = mainActivity.getSupportFragmentManager();
                                CreationWizardMonkDisciplinesDialog creationWizardMonkDisciplinesDialog2 = new CreationWizardMonkDisciplinesDialog();
                                creationWizardMonkDisciplinesDialog2.setLevel(i3);
                                creationWizardMonkDisciplinesDialog2.show(supportFragmentManager18, "fragment_edit_name");
                            }
                        } else if (classCode == 9 && archetypeCode == 0) {
                            FragmentManager supportFragmentManager19 = mainActivity.getSupportFragmentManager();
                            CreationWizardLevelingChoicesDialog creationWizardLevelingChoicesDialog4 = new CreationWizardLevelingChoicesDialog();
                            creationWizardLevelingChoicesDialog4.class_code = classCode;
                            creationWizardLevelingChoicesDialog4.level_code = i3;
                            creationWizardLevelingChoicesDialog4.show(supportFragmentManager19, "fragment_edit_name");
                        }
                    } else if (i3 == 12) {
                        if (classCode == 11) {
                            mainActivity.characterWarlockInvocation(i3);
                        } else {
                            mainActivity.characterStatIncrease();
                        }
                    } else if (i3 == 13) {
                        if (classCode == 1) {
                            mainActivity.allData.setResourceValue(6, 2);
                        } else if (classCode == 8 && archetypeCode >= 0 && archetypeCode <= 3) {
                            mainActivity.addArchetypeSpellsToSpellbook(classCode, archetypeCode, 4);
                        }
                    } else if (i3 == 14) {
                        if (classCode == 1) {
                            mainActivity.characterStatIncrease();
                        } else if (classCode == 4) {
                            if (archetypeCode == 1) {
                                FragmentManager supportFragmentManager20 = mainActivity.getSupportFragmentManager();
                                CreationWizardLevelingChoicesDialog creationWizardLevelingChoicesDialog5 = new CreationWizardLevelingChoicesDialog();
                                creationWizardLevelingChoicesDialog5.class_code = classCode;
                                creationWizardLevelingChoicesDialog5.level_code = i3;
                                creationWizardLevelingChoicesDialog5.show(supportFragmentManager20, "fragment_edit_name");
                            }
                        } else if (classCode == 7) {
                            mainActivity.allData.speedMiscMod += 5;
                            mainActivity.allData.saveToDB |= 32;
                            for (i6 = 0; i6 < 6; i6++) {
                                mainActivity.allData.abilityScores.setSave(i6, true);
                            }
                        } else if (classCode == 8) {
                            io.github.arhor.dnd.companion.domain.Character characterVar2 = mainActivity.allData;
                            characterVar2.setOffenseResourceWithRemaining(2, 9, characterVar2.abilityScores.getMod(5));
                        }
                    } else if (i3 == 15) {
                        if (classCode == 1) {
                            if (archetypeCode == 1) {
                                if (mainActivity.allData.featCode.contains(22)) {
                                    i5 = 7;
                                } else {
                                    i5 = 6;
                                }
                                mainActivity.allData.setResourceValue(7, i5);
                                FragmentManager supportFragmentManager21 = mainActivity.getSupportFragmentManager();
                                CreationWizardFighterManeuversDialog creationWizardFighterManeuversDialog3 = new CreationWizardFighterManeuversDialog();
                                creationWizardFighterManeuversDialog3.setStartingVariables(i3, 0);
                                creationWizardFighterManeuversDialog3.show(supportFragmentManager21, "fragment_edit_name");
                            }
                        } else if (classCode == 2) {
                            mainActivity.allData.abilityScores.setSave(4, true);
                        } else if (classCode == 5) {
                            mainActivity.allData.setResourceExtra(2, 12);
                        } else if (classCode == 9) {
                            if (archetypeCode == 0) {
                                FragmentManager supportFragmentManager22 = mainActivity.getSupportFragmentManager();
                                CreationWizardLevelingChoicesDialog creationWizardLevelingChoicesDialog6 = new CreationWizardLevelingChoicesDialog();
                                creationWizardLevelingChoicesDialog6.class_code = classCode;
                                creationWizardLevelingChoicesDialog6.level_code = i3;
                                creationWizardLevelingChoicesDialog6.show(supportFragmentManager22, "fragment_edit_name");
                            }
                        } else if (classCode == 11) {
                            mainActivity.characterWarlockInvocation(i3);
                        }
                    } else if (i3 == 17) {
                        if (classCode == 1) {
                            mainActivity.allData.setResourceValue(5, 2);
                            mainActivity.allData.setResourceValue(6, 3);
                        }
                        if (classCode == 7) {
                            if (archetypeCode == 2) {
                                FragmentManager supportFragmentManager23 = mainActivity.getSupportFragmentManager();
                                CreationWizardMonkDisciplinesDialog creationWizardMonkDisciplinesDialog3 = new CreationWizardMonkDisciplinesDialog();
                                creationWizardMonkDisciplinesDialog3.setLevel(i3);
                                creationWizardMonkDisciplinesDialog3.show(supportFragmentManager23, "fragment_edit_name");
                            }
                        } else if (classCode == 8) {
                            if (archetypeCode >= 0 && archetypeCode <= 3) {
                                mainActivity.addArchetypeSpellsToSpellbook(classCode, archetypeCode, 5);
                            }
                        } else if (classCode == 10) {
                            FragmentManager supportFragmentManager24 = mainActivity.getSupportFragmentManager();
                            CreationWizardSorcererMetamagicDialog creationWizardSorcererMetamagicDialog3 = new CreationWizardSorcererMetamagicDialog();
                            creationWizardSorcererMetamagicDialog3.setLevel(i3);
                            creationWizardSorcererMetamagicDialog3.show(supportFragmentManager24, "fragment_edit_name");
                        }
                    } else if (i3 == 18) {
                        if (classCode == 0) {
                            mainActivity.allData.setResourceValue(3, 3);
                        } else if (classCode != 1 && archetypeCode == 1) {
                            mainActivity.allData.setResourceExtra(7, 12);
                        } else if (classCode == 7) {
                            mainActivity.allData.speedMiscMod += 5;
                            mainActivity.allData.saveToDB |= 32;
                        } else if (classCode == 11) {
                            mainActivity.characterWarlockInvocation(i3);
                        }
                    } else if (i3 == 20) {
                        if (classCode == 4) {
                            mainActivity.allData.abilityScores.setScore(0, mainActivity.allData.abilityScores.getScore(0) + 4);
                            mainActivity.allData.abilityScores.setScore(2, mainActivity.allData.abilityScores.getScore(2) + 4);
                        }
                    } else if (i3 != 4) {
                        mainActivity.characterStatIncrease();
                    }
                    if (classCode == 2) {
                        int i16 = (i3 + 1) / 2;
                        mainActivity.allData.setOffenseResourceWithRemaining(2, 11, i16);
                        mainActivity.allData.setResourceExtra(11, 6);
                        str5 = "Sneak Attack (" + i16 + "d6)\n";
                        note4 = mainActivity.allData.noteList.getNote(0);
                        iIndexOf7 = note4.indexOf("Sneak Attack");
                        if (iIndexOf7 > 0 && (iIndexOf8 = note4.indexOf("\n", iIndexOf7)) > 0) {
                            mainActivity.allData.noteList.setNote(0, note4.substring(0, iIndexOf7) + str5 + note4.substring(iIndexOf8 + 1));
                        }
                    } else if (classCode == 4) {
                        if (i3 >= 17) {
                            i12 = 6;
                        } else if (i3 >= 12) {
                            i12 = 5;
                        } else if (i3 >= 6) {
                            i12 = 4;
                        } else if (i3 >= 3) {
                            i12 = 3;
                        } else {
                            i12 = 2;
                        }
                        mainActivity.allData.setOffenseResourceWithRemaining(2, 1, i12);
                        str4 = "Rage: " + i12;
                        note3 = mainActivity.allData.noteList.getNote(0);
                        iIndexOf5 = note3.indexOf("Rages: ");
                        if (iIndexOf5 > 0 && (iIndexOf6 = note3.indexOf("/day", iIndexOf5)) > 0) {
                            mainActivity.allData.noteList.setNote(0, note3.substring(0, iIndexOf5) + str4 + note3.substring(iIndexOf6));
                        }
                    } else {
                        i10 = 6;
                        if (classCode == 7) {
                            if (i3 > 1) {
                                mainActivity.allData.setOffenseResourceWithRemaining(2, 8, i3);
                            }
                            if (i3 >= 17) {
                                i10 = 10;
                            } else if (i3 >= 11) {
                                i10 = 8;
                            } else if (i3 < 5) {
                                i10 = 4;
                            }
                            for (i11 = 0; i11 < mainActivity.allData.weaponList.weaponCount; i11++) {
                                if (mainActivity.allData.weaponList.getWeaponName(i11).toLowerCase().contains("unarmed")) {
                                    mainActivity.allData.weaponList.setWeaponDieSize(i11, i10);
                                } else if ((!mainActivity.allData.weaponList.getWeaponName(i11).toLowerCase().contains("shortsword") || mainActivity.allData.weaponList.getWeaponName(i11).toLowerCase().contains("handaxe") || mainActivity.allData.weaponList.getWeaponName(i11).toLowerCase().contains("javelin") || mainActivity.allData.weaponList.getWeaponName(i11).toLowerCase().contains("light hammer") || mainActivity.allData.weaponList.getWeaponName(i11).toLowerCase().contains("mace") || mainActivity.allData.weaponList.getWeaponName(i11).toLowerCase().contains("quarterstaff") || mainActivity.allData.weaponList.getWeaponName(i11).toLowerCase().contains("sickle") || mainActivity.allData.weaponList.getWeaponName(i11).toLowerCase().contains("spear")) && mainActivity.allData.weaponList.getWeaponDieSize(i11) < i10) {
                                    mainActivity.allData.weaponList.setWeaponDieSize(i11, i10);
                                }
                            }
                        } else if (classCode == 8) {
                            int i17 = i3 * 5;
                            mainActivity.allData.setOffenseResourceWithRemaining(2, 10, i17);
                            str3 = "healing power (" + i17 + ")";
                            note2 = mainActivity.allData.noteList.getNote(0);
                            iIndexOf3 = note2.indexOf("healing power (");
                            if (iIndexOf3 > 0 && (iIndexOf4 = note2.indexOf(")", iIndexOf3)) > 0) {
                                mainActivity.allData.noteList.setNote(0, note2.substring(0, iIndexOf3) + str3 + note2.substring(iIndexOf4 + 1));
                            }
                        } else if (classCode == 10) {
                            if (i3 > 1) {
                                mainActivity.allData.setOffenseResourceWithRemaining(2, 12, i3);
                            }
                            if (i3 > 2) {
                                str2 = "You have a max of " + i3;
                                note = mainActivity.allData.noteList.getNote(0);
                                iIndexOf = note.indexOf("You have a max of ");
                                if (iIndexOf > 0 && (iIndexOf2 = note.indexOf("sorcery", iIndexOf)) > 0) {
                                    mainActivity.allData.noteList.setNote(0, note.substring(0, iIndexOf) + str2 + note.substring(iIndexOf2));
                                }
                            }
                        }
                    }
                    if (mainActivity.allData.raceCode == 4) {
                        mainActivity.characterDragonbornUpdate();
                    }
                    mainActivity.allData.maxHealth += i4 + mainActivity.allData.abilityScores.getMod(2);
                    io.github.arhor.dnd.companion.domain.Character characterVar3 = mainActivity.allData;
                    characterVar3.currentHealth = characterVar3.maxHealth;
                    mainActivity.allData.noteList.appendNote(0, str);
                    mainActivity.allData.noteList.setNote(7, levelString);
                    mainActivity.allData.noteList.setNote(16, levelString);
                    mainActivity.allData.saveToDB |= 66;
                    if (classCode == 11 && i3 != 1 && i3 != 2 && i3 != 3 && i3 != 5 && i3 != 7 && i3 != 9 && i3 != 12 && i3 != 15 && i3 != 18) {
                        mainActivity.characterWarlockReplaceInvocation(i3);
                    }
                }
                mainActivity.updateAllFragments();
            }
            if (archetypeCode < 0) {
                stringArray2 = null;
            }
            z = true;
        } catch (Resources.NotFoundException unused) {
            z = false;
        }
        if (z) {
            String levelString2 = mainActivity.allData.classTracker.getLevelString(resources.getStringArray(R.array.class_names_array));
            i4 = 4;
            if (classCode == 10) {
                i4++;
            }
            if (mainActivity.allData.raceCode == 0) {
                i4++;
            }
            if (mainActivity.allData.featCode.contains(39)) {
                i4 += 2;
            }
            str = "";
            if (stringArray2 != null) {
                i13 = i3 - 1;
                if (!stringArray2[i13].isEmpty()) {
                    str = str + stringArray2[i13];
                }
            }
            mainActivity.setCasterLevel();
            if (i3 == 1) {
                mainActivity.characterMulticlassProficiencies(classCode);
                mainActivity.characterWizardStartingFeatureSelections(classCode);
                if (classCode == 2) {
                    mainActivity.characterMulticlassProficiencies(classCode);
                    FragmentManager supportFragmentManager25 = mainActivity.getSupportFragmentManager();
                    CreationWizardSkillsDialog creationWizardSkillsDialog4 = new CreationWizardSkillsDialog();
                    creationWizardSkillsDialog4.bonus = 1;
                    creationWizardSkillsDialog4.exitCode = 5;
                    creationWizardSkillsDialog4.show(supportFragmentManager25, "fragment_edit_name");
                } else if (classCode == 4) {
                    mainActivity.characterMulticlassProficiencies(classCode);
                    if (mainActivity.allData.classTracker.getClassLevel(7) > 0) {
                        str = str + resources.getString(R.string.feature_unarmored_defense_barbarian);
                    }
                } else if (classCode == 5) {
                    io.github.arhor.dnd.companion.domain.Character characterVar4 = mainActivity.allData;
                    characterVar4.setOffenseResourceWithRemaining(2, 2, characterVar4.abilityScores.getMod(5));
                    mainActivity.allData.setResourceExtra(2, 6);
                    mainActivity.characterMulticlassProficiencies(classCode);
                    FragmentManager supportFragmentManager26 = mainActivity.getSupportFragmentManager();
                    CreationWizardSkillsDialog creationWizardSkillsDialog5 = new CreationWizardSkillsDialog();
                    creationWizardSkillsDialog5.bonus = 1;
                    creationWizardSkillsDialog5.exitCode = 4;
                    creationWizardSkillsDialog5.show(supportFragmentManager26, "fragment_edit_name");
                } else if (classCode == 6) {
                    mainActivity.characterMulticlassProficiencies(classCode);
                } else if (classCode == 7) {
                    mainActivity.characterMulticlassProficiencies(classCode);
                    if (mainActivity.allData.classTracker.getClassLevel(4) > 0) {
                        str = str + resources.getString(R.string.feature_unarmored_defense_monk);
                    }
                } else if (classCode == 8) {
                    mainActivity.allData.setOffenseResourceWithRemaining(2, 9, 5);
                    mainActivity.characterMulticlassProficiencies(classCode);
                } else if (classCode == 9) {
                    mainActivity.characterMulticlassProficiencies(classCode);
                    FragmentManager supportFragmentManager27 = mainActivity.getSupportFragmentManager();
                    CreationWizardSkillsDialog creationWizardSkillsDialog6 = new CreationWizardSkillsDialog();
                    creationWizardSkillsDialog6.bonus = 1;
                    creationWizardSkillsDialog6.exitCode = 6;
                    creationWizardSkillsDialog6.show(supportFragmentManager27, "fragment_edit_name");
                } else if (classCode == 10) {
                    mainActivity.characterWizardStartingFeatureSelections(classCode);
                } else if (classCode == 11) {
                    mainActivity.characterMulticlassProficiencies(classCode);
                    mainActivity.characterWizardStartingFeatureSelections(classCode);
                }
            } else if (i3 == 2) {
                if (classCode == 0) {
                    mainActivity.allData.setOffenseResourceWithRemaining(2, 3, 1);
                } else if (classCode == 1) {
                    mainActivity.allData.setOffenseResourceWithRemaining(2, 5, 1);
                } else if (classCode != 3) {
                    if (classCode == 6) {
                        mainActivity.allData.setOffenseResourceWithRemaining(2, 4, 2);
                    }
                    FragmentManager supportFragmentManager28 = mainActivity.getSupportFragmentManager();
                    CreationWizardArchetypeDialog creationWizardArchetypeDialog3 = new CreationWizardArchetypeDialog();
                    creationWizardArchetypeDialog3.class_code = classCode;
                    creationWizardArchetypeDialog3.show(supportFragmentManager28, "fragment_edit_name");
                } else {
                    if (classCode == 6) {
                        mainActivity.allData.setOffenseResourceWithRemaining(2, 4, 2);
                    }
                    FragmentManager supportFragmentManager29 = mainActivity.getSupportFragmentManager();
                    CreationWizardArchetypeDialog creationWizardArchetypeDialog4 = new CreationWizardArchetypeDialog();
                    creationWizardArchetypeDialog4.class_code = classCode;
                    creationWizardArchetypeDialog4.show(supportFragmentManager29, "fragment_edit_name");
                }
            } else if (i3 == 3) {
                if (classCode == 0) {
                    if (classCode >= 1) {
                        i9 = 6;
                        if (classCode != i9) {
                            if (classCode == 10) {
                                FragmentManager supportFragmentManager30 = mainActivity.getSupportFragmentManager();
                                CreationWizardSorcererMetamagicDialog creationWizardSorcererMetamagicDialog4 = new CreationWizardSorcererMetamagicDialog();
                                creationWizardSorcererMetamagicDialog4.setLevel(i3);
                                creationWizardSorcererMetamagicDialog4.show(supportFragmentManager30, "fragment_edit_name");
                            }
                        } else if (classCode == 10) {
                            FragmentManager supportFragmentManager31 = mainActivity.getSupportFragmentManager();
                            CreationWizardSorcererMetamagicDialog creationWizardSorcererMetamagicDialog5 = new CreationWizardSorcererMetamagicDialog();
                            creationWizardSorcererMetamagicDialog5.setLevel(i3);
                            creationWizardSorcererMetamagicDialog5.show(supportFragmentManager31, "fragment_edit_name");
                        }
                    } else {
                        i9 = 6;
                        if (classCode != i9) {
                            if (classCode == 10) {
                                FragmentManager supportFragmentManager32 = mainActivity.getSupportFragmentManager();
                                CreationWizardSorcererMetamagicDialog creationWizardSorcererMetamagicDialog6 = new CreationWizardSorcererMetamagicDialog();
                                creationWizardSorcererMetamagicDialog6.setLevel(i3);
                                creationWizardSorcererMetamagicDialog6.show(supportFragmentManager32, "fragment_edit_name");
                            }
                        } else if (classCode == 10) {
                            FragmentManager supportFragmentManager33 = mainActivity.getSupportFragmentManager();
                            CreationWizardSorcererMetamagicDialog creationWizardSorcererMetamagicDialog7 = new CreationWizardSorcererMetamagicDialog();
                            creationWizardSorcererMetamagicDialog7.setLevel(i3);
                            creationWizardSorcererMetamagicDialog7.show(supportFragmentManager33, "fragment_edit_name");
                        }
                    }
                } else if (classCode >= 1) {
                    i9 = 6;
                    if (classCode != i9) {
                        if (classCode == 10) {
                            FragmentManager supportFragmentManager34 = mainActivity.getSupportFragmentManager();
                            CreationWizardSorcererMetamagicDialog creationWizardSorcererMetamagicDialog8 = new CreationWizardSorcererMetamagicDialog();
                            creationWizardSorcererMetamagicDialog8.setLevel(i3);
                            creationWizardSorcererMetamagicDialog8.show(supportFragmentManager34, "fragment_edit_name");
                        }
                    } else if (classCode == 10) {
                        FragmentManager supportFragmentManager35 = mainActivity.getSupportFragmentManager();
                        CreationWizardSorcererMetamagicDialog creationWizardSorcererMetamagicDialog9 = new CreationWizardSorcererMetamagicDialog();
                        creationWizardSorcererMetamagicDialog9.setLevel(i3);
                        creationWizardSorcererMetamagicDialog9.show(supportFragmentManager35, "fragment_edit_name");
                    }
                } else {
                    i9 = 6;
                    if (classCode != i9) {
                        if (classCode == 10) {
                            FragmentManager supportFragmentManager36 = mainActivity.getSupportFragmentManager();
                            CreationWizardSorcererMetamagicDialog creationWizardSorcererMetamagicDialog10 = new CreationWizardSorcererMetamagicDialog();
                            creationWizardSorcererMetamagicDialog10.setLevel(i3);
                            creationWizardSorcererMetamagicDialog10.show(supportFragmentManager36, "fragment_edit_name");
                        }
                    } else if (classCode == 10) {
                        FragmentManager supportFragmentManager37 = mainActivity.getSupportFragmentManager();
                        CreationWizardSorcererMetamagicDialog creationWizardSorcererMetamagicDialog11 = new CreationWizardSorcererMetamagicDialog();
                        creationWizardSorcererMetamagicDialog11.setLevel(i3);
                        creationWizardSorcererMetamagicDialog11.show(supportFragmentManager37, "fragment_edit_name");
                    }
                }
            } else if (i3 == 5) {
                if (classCode != 0) {
                    if (classCode == 1) {
                        if (mainActivity.allData.classTracker.getClassLevel(4) < 5) {
                            str = str + resources.getString(R.string.feature_extra_attack);
                        }
                    } else if (classCode == 4) {
                        mainActivity.allData.speedMiscMod += 10;
                        mainActivity.allData.saveToDB |= 32;
                        if (mainActivity.allData.classTracker.getClassLevel(1) < 5) {
                            str = str + resources.getString(R.string.feature_extra_attack);
                        }
                    } else if (classCode == 5) {
                        mainActivity.allData.setResourceExtra(2, 8);
                    } else if (classCode == 6) {
                        feature3 = mainActivity.allData.classTracker.getFeature(classCode, 0, 0);
                        if (feature3 >= 0) {
                            mainActivity.addArchetypeSpellsToSpellbook(classCode, feature3, 3);
                        }
                    } else if (classCode == 7) {
                        if (mainActivity.allData.classTracker.getClassLevel(1) < 5) {
                            str = str + resources.getString(R.string.feature_extra_attack);
                        }
                    } else if (classCode == 8) {
                        if (mainActivity.allData.classTracker.getClassLevel(1) < 5) {
                            str = str + resources.getString(R.string.feature_extra_attack);
                        }
                        if (archetypeCode >= 0) {
                            mainActivity.addArchetypeSpellsToSpellbook(classCode, archetypeCode, 2);
                        }
                    } else if (classCode == 9) {
                        if (mainActivity.allData.classTracker.getClassLevel(1) < 5) {
                            str = str + resources.getString(R.string.feature_extra_attack);
                        }
                    } else if (classCode == 11) {
                        mainActivity.characterWarlockInvocation(i3);
                    }
                } else if (classCode == 1) {
                    if (mainActivity.allData.classTracker.getClassLevel(4) < 5) {
                        str = str + resources.getString(R.string.feature_extra_attack);
                    }
                } else if (classCode == 4) {
                    mainActivity.allData.speedMiscMod += 10;
                    mainActivity.allData.saveToDB |= 32;
                    if (mainActivity.allData.classTracker.getClassLevel(1) < 5) {
                        str = str + resources.getString(R.string.feature_extra_attack);
                    }
                } else if (classCode == 5) {
                    mainActivity.allData.setResourceExtra(2, 8);
                } else if (classCode == 6) {
                    feature3 = mainActivity.allData.classTracker.getFeature(classCode, 0, 0);
                    if (feature3 >= 0) {
                        mainActivity.addArchetypeSpellsToSpellbook(classCode, feature3, 3);
                    }
                } else if (classCode == 7) {
                    if (mainActivity.allData.classTracker.getClassLevel(1) < 5) {
                        str = str + resources.getString(R.string.feature_extra_attack);
                    }
                } else if (classCode == 8) {
                    if (mainActivity.allData.classTracker.getClassLevel(1) < 5) {
                        str = str + resources.getString(R.string.feature_extra_attack);
                    }
                    if (archetypeCode >= 0) {
                        mainActivity.addArchetypeSpellsToSpellbook(classCode, archetypeCode, 2);
                    }
                } else if (classCode == 9) {
                    if (mainActivity.allData.classTracker.getClassLevel(1) < 5) {
                        str = str + resources.getString(R.string.feature_extra_attack);
                    }
                } else if (classCode == 11) {
                    mainActivity.characterWarlockInvocation(i3);
                }
            } else if (i3 == 6) {
                if (classCode == 0) {
                    mainActivity.allData.setResourceValue(3, 2);
                } else if (classCode == 1) {
                    mainActivity.characterStatIncrease();
                } else if (classCode == 2) {
                    FragmentManager supportFragmentManager38 = mainActivity.getSupportFragmentManager();
                    CreationWizardRogueExpertiseDialog creationWizardRogueExpertiseDialog3 = new CreationWizardRogueExpertiseDialog();
                    creationWizardRogueExpertiseDialog3.classNum = 2;
                    creationWizardRogueExpertiseDialog3.continue_wizard = false;
                    creationWizardRogueExpertiseDialog3.show(supportFragmentManager38, "fragment_edit_name");
                } else if (classCode == 3) {
                    if (archetypeCode == 6) {
                        if (!mainActivity.allData.spellList.containsSpell(3, "Animate Dead")) {
                            if (mainActivity.allData.spellList.getSlotsUsed(3) > 24) {
                                mainActivity.allData.spellList.removeSpell(3, mainActivity.allData.spellList.getSlotsUsed(3) - 1);
                            }
                            mainActivity.allData.spellList.addSpell(3, "Animate Dead");
                        }
                    } else if (archetypeCode == 8) {
                        str = str + resources.getString(R.string.feature_extra_attack);
                    }
                } else if (classCode == 4) {
                    if (archetypeCode == 1) {
                        FragmentManager supportFragmentManager110 = mainActivity.getSupportFragmentManager();
                        CreationWizardLevelingChoicesDialog creationWizardLevelingChoicesDialog7 = new CreationWizardLevelingChoicesDialog();
                        creationWizardLevelingChoicesDialog7.class_code = classCode;
                        creationWizardLevelingChoicesDialog7.level_code = i3;
                        creationWizardLevelingChoicesDialog7.show(supportFragmentManager110, "fragment_edit_name");
                    }
                } else if (classCode == 5) {
                    if (archetypeCode == 1) {
                        str = str + resources.getString(R.string.feature_extra_attack);
                    }
                } else if (classCode == 7) {
                    mainActivity.allData.speedMiscMod += 5;
                    mainActivity.allData.saveToDB |= 32;
                    if (archetypeCode == 2) {
                        FragmentManager supportFragmentManager111 = mainActivity.getSupportFragmentManager();
                        CreationWizardMonkDisciplinesDialog creationWizardMonkDisciplinesDialog4 = new CreationWizardMonkDisciplinesDialog();
                        creationWizardMonkDisciplinesDialog4.setLevel(i3);
                        creationWizardMonkDisciplinesDialog4.show(supportFragmentManager111, "fragment_edit_name");
                    }
                } else if (classCode == 8) {
                    mainActivity.allData.abilityScores.setAbilityToAllSaves(6);
                }
            } else if (i3 == 7) {
                if (classCode != 0) {
                    if (classCode == 1) {
                        if (archetypeCode == 0) {
                            for (int skill = 0; skill < 4; skill++) {
                                mainActivity.allData.skillInfo.setHalf(skill, true);
                                mainActivity.allData.skillInfo.setRoundUp(skill, true);
                            }
                        } else if (archetypeCode == 1) {
                            if (mainActivity.allData.featCode.contains(22)) {
                                i7 = 6;
                            } else {
                                i7 = 5;
                            }
                            mainActivity.allData.setResourceValue(7, i7);
                            FragmentManager supportFragmentManager112 = mainActivity.getSupportFragmentManager();
                            CreationWizardFighterManeuversDialog creationWizardFighterManeuversDialog4 = new CreationWizardFighterManeuversDialog();
                            creationWizardFighterManeuversDialog4.setStartingVariables(i3, 0);
                            creationWizardFighterManeuversDialog4.show(supportFragmentManager112, "fragment_edit_name");
                        } else if (archetypeCode == 3) {
                            if (!mainActivity.allData.skillInfo.getSkill(17)) {
                                mainActivity.allData.skillInfo.setSkill(17, true);
                            } else {
                                mainActivity.levelingChoiceSkillsDialog(1);
                            }
                            mainActivity.allData.skillInfo.setDouble(17, true);
                        }
                    } else if (classCode == 6) {
                        feature2 = mainActivity.allData.classTracker.getFeature(classCode, 0, 0);
                        if (feature2 >= 0) {
                            mainActivity.addArchetypeSpellsToSpellbook(classCode, feature2, 4);
                        }
                    } else if (classCode == 9) {
                        if (archetypeCode == 0) {
                            FragmentManager supportFragmentManager113 = mainActivity.getSupportFragmentManager();
                            CreationWizardLevelingChoicesDialog creationWizardLevelingChoicesDialog8 = new CreationWizardLevelingChoicesDialog();
                            creationWizardLevelingChoicesDialog8.class_code = classCode;
                            creationWizardLevelingChoicesDialog8.level_code = i3;
                            creationWizardLevelingChoicesDialog8.show(supportFragmentManager113, "fragment_edit_name");
                        }
                    } else if (classCode == 11) {
                        mainActivity.characterWarlockInvocation(i3);
                    }
                } else if (classCode == 1) {
                    if (archetypeCode == 0) {
                        for (int skill = 0; skill < 4; skill++) {
                            mainActivity.allData.skillInfo.setHalf(skill, true);
                            mainActivity.allData.skillInfo.setRoundUp(skill, true);
                        }
                    } else if (archetypeCode == 1) {
                        if (mainActivity.allData.featCode.contains(22)) {
                            i7 = 6;
                        } else {
                            i7 = 5;
                        }
                        mainActivity.allData.setResourceValue(7, i7);
                        FragmentManager supportFragmentManager114 = mainActivity.getSupportFragmentManager();
                        CreationWizardFighterManeuversDialog creationWizardFighterManeuversDialog5 = new CreationWizardFighterManeuversDialog();
                        creationWizardFighterManeuversDialog5.setStartingVariables(i3, 0);
                        creationWizardFighterManeuversDialog5.show(supportFragmentManager114, "fragment_edit_name");
                    } else if (archetypeCode == 3) {
                        if (!mainActivity.allData.skillInfo.getSkill(17)) {
                            mainActivity.allData.skillInfo.setSkill(17, true);
                        } else {
                            mainActivity.levelingChoiceSkillsDialog(1);
                        }
                        mainActivity.allData.skillInfo.setDouble(17, true);
                    }
                } else if (classCode == 6) {
                    feature2 = mainActivity.allData.classTracker.getFeature(classCode, 0, 0);
                    if (feature2 >= 0) {
                        mainActivity.addArchetypeSpellsToSpellbook(classCode, feature2, 4);
                    }
                } else if (classCode == 9) {
                    if (archetypeCode == 0) {
                        FragmentManager supportFragmentManager115 = mainActivity.getSupportFragmentManager();
                        CreationWizardLevelingChoicesDialog creationWizardLevelingChoicesDialog9 = new CreationWizardLevelingChoicesDialog();
                        creationWizardLevelingChoicesDialog9.class_code = classCode;
                        creationWizardLevelingChoicesDialog9.level_code = i3;
                        creationWizardLevelingChoicesDialog9.show(supportFragmentManager115, "fragment_edit_name");
                    }
                } else if (classCode == 11) {
                    mainActivity.characterWarlockInvocation(i3);
                }
            } else if (i3 == 9) {
                if (classCode != 0) {
                    if (classCode == 1) {
                        mainActivity.allData.setOffenseResourceWithRemaining(2, 6, 1);
                    } else if (classCode == 6) {
                        feature = mainActivity.allData.classTracker.getFeature(classCode, 0, 0);
                        if (feature >= 0) {
                            mainActivity.addArchetypeSpellsToSpellbook(classCode, feature, 5);
                        }
                    } else if (classCode == 8) {
                        if (archetypeCode >= 0) {
                            mainActivity.addArchetypeSpellsToSpellbook(classCode, archetypeCode, 3);
                        }
                    } else if (classCode == 11) {
                        mainActivity.characterWarlockInvocation(i3);
                    }
                } else if (classCode == 1) {
                    mainActivity.allData.setOffenseResourceWithRemaining(2, 6, 1);
                } else if (classCode == 6) {
                    feature = mainActivity.allData.classTracker.getFeature(classCode, 0, 0);
                    if (feature >= 0) {
                        mainActivity.addArchetypeSpellsToSpellbook(classCode, feature, 5);
                    }
                } else if (classCode == 8) {
                    if (archetypeCode >= 0) {
                        mainActivity.addArchetypeSpellsToSpellbook(classCode, archetypeCode, 3);
                    }
                } else if (classCode == 11) {
                    mainActivity.characterWarlockInvocation(i3);
                }
            } else if (i3 == 10) {
                if (classCode == 1) {
                    if (archetypeCode == 0) {
                        FragmentManager supportFragmentManager116 = mainActivity.getSupportFragmentManager();
                        CreationWizardFighterStyleDialog creationWizardFighterStyleDialog3 = new CreationWizardFighterStyleDialog();
                        creationWizardFighterStyleDialog3.class_code = 1;
                        creationWizardFighterStyleDialog3.continue_wizard = false;
                        creationWizardFighterStyleDialog3.show(supportFragmentManager116, "fragment_edit_name");
                    } else if (archetypeCode == 1) {
                        mainActivity.allData.setResourceExtra(7, 10);
                        FragmentManager supportFragmentManager117 = mainActivity.getSupportFragmentManager();
                        CreationWizardFighterManeuversDialog creationWizardFighterManeuversDialog6 = new CreationWizardFighterManeuversDialog();
                        creationWizardFighterManeuversDialog6.setStartingVariables(i3, 0);
                        creationWizardFighterManeuversDialog6.show(supportFragmentManager117, "fragment_edit_name");
                    }
                } else if (classCode == 2) {
                    mainActivity.characterStatIncrease();
                } else if (classCode == 3) {
                    if (archetypeCode == 7) {
                        if (mainActivity.allData.spellList.getSlotsUsed(4) > 24) {
                            mainActivity.allData.spellList.removeSpell(4, mainActivity.allData.spellList.getSlotsUsed(4) - 1);
                        }
                        mainActivity.allData.spellList.addSpell(4, "Polymorph");
                    }
                } else if (classCode == 5) {
                    mainActivity.allData.setResourceExtra(2, 10);
                    FragmentManager supportFragmentManager118 = mainActivity.getSupportFragmentManager();
                    CreationWizardRogueExpertiseDialog creationWizardRogueExpertiseDialog4 = new CreationWizardRogueExpertiseDialog();
                    creationWizardRogueExpertiseDialog4.classNum = 5;
                    creationWizardRogueExpertiseDialog4.continue_wizard = false;
                    creationWizardRogueExpertiseDialog4.show(supportFragmentManager118, "fragment_edit_name");
                } else if (classCode == 7) {
                    mainActivity.allData.speedMiscMod += 5;
                    mainActivity.allData.saveToDB |= 32;
                } else if (classCode == 10) {
                    FragmentManager supportFragmentManager119 = mainActivity.getSupportFragmentManager();
                    CreationWizardSorcererMetamagicDialog creationWizardSorcererMetamagicDialog12 = new CreationWizardSorcererMetamagicDialog();
                    creationWizardSorcererMetamagicDialog12.setLevel(i3);
                    creationWizardSorcererMetamagicDialog12.show(supportFragmentManager119, "fragment_edit_name");
                }
            } else if (i3 == 11) {
                if (classCode == 7) {
                    if (archetypeCode == 2) {
                        FragmentManager supportFragmentManager120 = mainActivity.getSupportFragmentManager();
                        CreationWizardMonkDisciplinesDialog creationWizardMonkDisciplinesDialog5 = new CreationWizardMonkDisciplinesDialog();
                        creationWizardMonkDisciplinesDialog5.setLevel(i3);
                        creationWizardMonkDisciplinesDialog5.show(supportFragmentManager120, "fragment_edit_name");
                    }
                } else if (classCode == 9) {
                    FragmentManager supportFragmentManager121 = mainActivity.getSupportFragmentManager();
                    CreationWizardLevelingChoicesDialog creationWizardLevelingChoicesDialog10 = new CreationWizardLevelingChoicesDialog();
                    creationWizardLevelingChoicesDialog10.class_code = classCode;
                    creationWizardLevelingChoicesDialog10.level_code = i3;
                    creationWizardLevelingChoicesDialog10.show(supportFragmentManager121, "fragment_edit_name");
                }
            } else if (i3 == 12) {
                if (classCode == 11) {
                    mainActivity.characterWarlockInvocation(i3);
                } else {
                    mainActivity.characterStatIncrease();
                }
            } else if (i3 == 13) {
                if (classCode == 1) {
                    mainActivity.allData.setResourceValue(6, 2);
                } else if (classCode == 8) {
                    mainActivity.addArchetypeSpellsToSpellbook(classCode, archetypeCode, 4);
                }
            } else if (i3 == 14) {
                if (classCode == 1) {
                    mainActivity.characterStatIncrease();
                } else if (classCode == 4) {
                    if (archetypeCode == 1) {
                        FragmentManager supportFragmentManager210 = mainActivity.getSupportFragmentManager();
                        CreationWizardLevelingChoicesDialog creationWizardLevelingChoicesDialog11 = new CreationWizardLevelingChoicesDialog();
                        creationWizardLevelingChoicesDialog11.class_code = classCode;
                        creationWizardLevelingChoicesDialog11.level_code = i3;
                        creationWizardLevelingChoicesDialog11.show(supportFragmentManager210, "fragment_edit_name");
                    }
                } else if (classCode == 7) {
                    mainActivity.allData.speedMiscMod += 5;
                    mainActivity.allData.saveToDB |= 32;
                    for (int save = 0; save < 6; save++)
                        mainActivity.allData.abilityScores.setSave(save, true);
                } else if (classCode == 8) {
                    io.github.arhor.dnd.companion.domain.Character characterVar5 = mainActivity.allData;
                    characterVar5.setOffenseResourceWithRemaining(2, 9, characterVar5.abilityScores.getMod(5));
                }
            } else if (i3 == 15) {
                if (classCode == 1) {
                    if (archetypeCode == 1) {
                        if (mainActivity.allData.featCode.contains(22)) {
                            i5 = 7;
                        } else {
                            i5 = 6;
                        }
                        mainActivity.allData.setResourceValue(7, i5);
                        FragmentManager supportFragmentManager211 = mainActivity.getSupportFragmentManager();
                        CreationWizardFighterManeuversDialog creationWizardFighterManeuversDialog7 = new CreationWizardFighterManeuversDialog();
                        creationWizardFighterManeuversDialog7.setStartingVariables(i3, 0);
                        creationWizardFighterManeuversDialog7.show(supportFragmentManager211, "fragment_edit_name");
                    }
                } else if (classCode == 2) {
                    mainActivity.allData.abilityScores.setSave(4, true);
                } else if (classCode == 5) {
                    mainActivity.allData.setResourceExtra(2, 12);
                } else if (classCode == 9) {
                    if (archetypeCode == 0) {
                        FragmentManager supportFragmentManager212 = mainActivity.getSupportFragmentManager();
                        CreationWizardLevelingChoicesDialog creationWizardLevelingChoicesDialog12 = new CreationWizardLevelingChoicesDialog();
                        creationWizardLevelingChoicesDialog12.class_code = classCode;
                        creationWizardLevelingChoicesDialog12.level_code = i3;
                        creationWizardLevelingChoicesDialog12.show(supportFragmentManager212, "fragment_edit_name");
                    }
                } else if (classCode == 11) {
                    mainActivity.characterWarlockInvocation(i3);
                }
            } else if (i3 == 17) {
                if (classCode == 1) {
                    mainActivity.allData.setResourceValue(5, 2);
                    mainActivity.allData.setResourceValue(6, 3);
                }
                if (classCode == 7) {
                    if (archetypeCode == 2) {
                        FragmentManager supportFragmentManager213 = mainActivity.getSupportFragmentManager();
                        CreationWizardMonkDisciplinesDialog creationWizardMonkDisciplinesDialog6 = new CreationWizardMonkDisciplinesDialog();
                        creationWizardMonkDisciplinesDialog6.setLevel(i3);
                        creationWizardMonkDisciplinesDialog6.show(supportFragmentManager213, "fragment_edit_name");
                    }
                } else if (classCode == 8) {
                    if (archetypeCode >= 0) {
                        mainActivity.addArchetypeSpellsToSpellbook(classCode, archetypeCode, 5);
                    }
                } else if (classCode == 10) {
                    FragmentManager supportFragmentManager214 = mainActivity.getSupportFragmentManager();
                    CreationWizardSorcererMetamagicDialog creationWizardSorcererMetamagicDialog13 = new CreationWizardSorcererMetamagicDialog();
                    creationWizardSorcererMetamagicDialog13.setLevel(i3);
                    creationWizardSorcererMetamagicDialog13.show(supportFragmentManager214, "fragment_edit_name");
                }
            } else if (i3 == 18) {
                if (classCode == 0) {
                    mainActivity.allData.setResourceValue(3, 3);
                } else if (classCode != 1) {
                    if (classCode == 7) {
                        mainActivity.allData.speedMiscMod += 5;
                        mainActivity.allData.saveToDB |= 32;
                    } else if (classCode == 11) {
                        mainActivity.characterWarlockInvocation(i3);
                    }
                } else if (classCode == 7) {
                    mainActivity.allData.speedMiscMod += 5;
                    mainActivity.allData.saveToDB |= 32;
                } else if (classCode == 11) {
                    mainActivity.characterWarlockInvocation(i3);
                }
            } else if (i3 == 20) {
                if (classCode == 4) {
                    mainActivity.allData.abilityScores.setScore(0, mainActivity.allData.abilityScores.getScore(0) + 4);
                    mainActivity.allData.abilityScores.setScore(2, mainActivity.allData.abilityScores.getScore(2) + 4);
                }
            } else if (i3 != 4) {
                mainActivity.characterStatIncrease();
            } else {
                mainActivity.characterStatIncrease();
            }
            if (classCode == 2) {
                int i18 = (i3 + 1) / 2;
                mainActivity.allData.setOffenseResourceWithRemaining(2, 11, i18);
                mainActivity.allData.setResourceExtra(11, 6);
                str5 = "Sneak Attack (" + i18 + "d6)\n";
                note4 = mainActivity.allData.noteList.getNote(0);
                iIndexOf7 = note4.indexOf("Sneak Attack");
                if (iIndexOf7 > 0) {
                    iIndexOf8 = note4.indexOf('\n', iIndexOf7);
                    if (iIndexOf8 < 0) iIndexOf8 = note4.length() - 1;
                    mainActivity.allData.noteList.setNote(0, note4.substring(0, iIndexOf7) + str5 + note4.substring(iIndexOf8 + 1));
                }
            } else if (classCode == 4) {
                if (i3 >= 17) {
                    i12 = 6;
                } else if (i3 >= 12) {
                    i12 = 5;
                } else if (i3 >= 6) {
                    i12 = 4;
                } else if (i3 >= 3) {
                    i12 = 3;
                } else {
                    i12 = 2;
                }
                mainActivity.allData.setOffenseResourceWithRemaining(2, 1, i12);
                str4 = "Rage: " + i12;
                note3 = mainActivity.allData.noteList.getNote(0);
                iIndexOf5 = note3.indexOf("Rages: ");
                if (iIndexOf5 > 0) {
                    iIndexOf6 = note3.indexOf('\n', iIndexOf5);
                    if (iIndexOf6 < 0) iIndexOf6 = note3.length() - 1;
                    mainActivity.allData.noteList.setNote(0, note3.substring(0, iIndexOf5) + str4 + note3.substring(iIndexOf6));
                }
            } else {
                i10 = 6;
                if (classCode == 7) {
                    if (i3 > 1) {
                        mainActivity.allData.setOffenseResourceWithRemaining(2, 8, i3);
                    }
                    if (i3 >= 17) {
                        i10 = 10;
                    } else if (i3 >= 11) {
                        i10 = 8;
                    } else if (i3 < 5) {
                        i10 = 4;
                    }
                    for (int weaponIndex = 0; weaponIndex < mainActivity.allData.weaponList.weaponCount; weaponIndex++) {
                        if (mainActivity.allData.weaponList.getWeaponName(weaponIndex).toLowerCase().contains("unarmed")) {
                            mainActivity.allData.weaponList.setWeaponDieSize(weaponIndex, i10);
                        } else if (!mainActivity.allData.weaponList.getWeaponName(weaponIndex).toLowerCase().contains("shortsword")) {
                            mainActivity.allData.weaponList.setWeaponDieSize(weaponIndex, i10);
                        } else {
                            mainActivity.allData.weaponList.setWeaponDieSize(weaponIndex, i10);
                        }
                    }
                } else if (classCode == 8) {
                    int i19 = i3 * 5;
                    mainActivity.allData.setOffenseResourceWithRemaining(2, 10, i19);
                    str3 = "healing power (" + i19 + ")";
                    note2 = mainActivity.allData.noteList.getNote(0);
                    iIndexOf3 = note2.indexOf("healing power (");
                    if (iIndexOf3 > 0) {
                        iIndexOf4 = note2.indexOf('\n', iIndexOf3);
                        if (iIndexOf4 < 0) iIndexOf4 = note2.length() - 1;
                        mainActivity.allData.noteList.setNote(0, note2.substring(0, iIndexOf3) + str3 + note2.substring(iIndexOf4 + 1));
                    }
                } else if (classCode == 10) {
                    if (i3 > 1) {
                        mainActivity.allData.setOffenseResourceWithRemaining(2, 12, i3);
                    }
                    if (i3 > 2) {
                        str2 = "You have a max of " + i3;
                        note = mainActivity.allData.noteList.getNote(0);
                        iIndexOf = note.indexOf("You have a max of ");
                        if (iIndexOf > 0) {
                            iIndexOf2 = note.indexOf('\n', iIndexOf);
                            if (iIndexOf2 < 0) iIndexOf2 = note.length();
                            mainActivity.allData.noteList.setNote(0, note.substring(0, iIndexOf) + str2 + note.substring(iIndexOf2));
                        }
                    }
                }
            }
            if (mainActivity.allData.raceCode == 4) {
                mainActivity.characterDragonbornUpdate();
            }
            mainActivity.allData.maxHealth += i4 + mainActivity.allData.abilityScores.getMod(2);
            Character characterVar6 = mainActivity.allData;
            characterVar6.currentHealth = characterVar6.maxHealth;
            mainActivity.allData.noteList.appendNote(0, str);
            mainActivity.allData.noteList.setNote(7, levelString2);
            mainActivity.allData.noteList.setNote(16, levelString2);
            mainActivity.allData.saveToDB |= 66;
            if (classCode == 11) {
                mainActivity.characterWarlockReplaceInvocation(i3);
            }
        }
        mainActivity.updateAllFragments();
    }
}
