package io.github.arhor.dnd.companion.ui;

import android.content.res.Resources;
import android.util.Log;

import androidx.fragment.app.FragmentManager;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.domain.Character;
import io.github.arhor.dnd.companion.domain.CharacterStats;
import io.github.arhor.dnd.companion.ui.character.create.CreationWizardArchetypeDialog;
import io.github.arhor.dnd.companion.ui.character.update.IncreaseAbilityScoresDialog;
import io.github.arhor.dnd.companion.ui.character.create.CreationWizardFighterManeuversDialog;
import io.github.arhor.dnd.companion.ui.character.create.CreationWizardFighterStyleDialog;
import io.github.arhor.dnd.companion.ui.character.create.CreationWizardLevelingChoicesDialog;
import io.github.arhor.dnd.companion.ui.character.create.CreationWizardMonkDisciplinesDialog;
import io.github.arhor.dnd.companion.ui.character.create.CreationWizardRogueExpertiseDialog;
import io.github.arhor.dnd.companion.ui.character.create.CreationWizardSkillsDialog;
import io.github.arhor.dnd.companion.ui.character.create.CreationWizardSorcererMetamagicDialog;
import io.github.arhor.dnd.companion.ui.character.create.CreationWizardWarlockInvocationsDialog;

@SuppressWarnings("RedundantLabeledSwitchRuleCodeBlock")
public final class CharacterLevelUpHandler {
    private static final String TAG = "CharacterLevelUpHandler";

    private static final int FEAT_MARTIAL_ADEPT_CODE = 22;
    private static final int RESOURCE_SUPERIORITY_DICE = 7;
    private static final int LEVEL_7_BATTLE_MASTER_SUPERIORITY_DICE_BASE = 5;
    private static final int LEVEL_7_BATTLE_MASTER_SUPERIORITY_DICE_WITH_MARTIAL_ADEPT = 6;

    private CharacterLevelUpHandler() {}

    public static void showLevelingChoiceSkillsDialog(
        final FragmentManager fragmentManager,
        final int choice
    ) {
        CreationWizardSkillsDialog dialog = new CreationWizardSkillsDialog();
        if (choice == 1) {
            dialog.bonus = 1;
            dialog.exitCode = 7;
        } else if (choice == 4) {
            dialog.bonus = 2;
            dialog.exitCode = 8;
        }
        dialog.show(fragmentManager, "fragment_edit_name");
    }

    public static void setCasterLevel(final Character character, final int[][] spellsPerLevel) {
            int i;
            char c;
            int i2;
            int[] iArr = new int[9];
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            iArr[3] = 0;
            iArr[4] = 0;
            iArr[5] = 0;
            int i3 = 6;
            iArr[6] = 0;
            iArr[7] = 0;
            int i4 = 8;
            iArr[8] = 0;
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            boolean z = false;
            int i8 = 0;
            int i9 = 0;
            while (i6 < character.classTracker.totalClasses) {
                int i10 = character.classTracker.getClass(i6);
                int classLevel = character.classTracker.getClassLevel(i10);
                if (classLevel > 0) {
                    int archetype = character.classTracker.getArchetypeCode(i10);
                    if (i10 == 0 || i10 == 3 || i10 == 5 || i10 == i3 || i10 == 10) {
                        i6 = i6;
                        c = 2;
                        i7++;
                        i5 += classLevel;
                        i8 += classLevel;
                        i9 = 0;
                    } else if (i10 == i4 || i10 == 9) {
                        i6 = i6;
                        c = 2;
                        i7++;
                        i5 += classLevel;
                        i8 += classLevel / 2;
                        i9 = 1;
                    } else {
                        if (i10 == 1) {
                            i2 = 2;
                            if (archetype != 2) {
                            }
                            i7++;
                            i5 += classLevel;
                            i8 += classLevel / 3;
                            i9 = 2;
                            c = 2;
                        } else {
                            i2 = 2;
                        }
                        if (i10 == i2 && archetype == i2) {
                            i7++;
                            i5 += classLevel;
                            i8 += classLevel / 3;
                            i9 = 2;
                            c = 2;
                        } else if (i10 == 11) {
                            i7++;
                            i5 += classLevel;
                            c = 2;
                            i6 = i6;
                            int iFloor = (int) Math.floor((classLevel + 1) / 2);
                            if (iFloor > 5) {
                                for (int i11 = 6; i11 < 10; i11++) {
                                    if (iFloor >= i11) {
                                        iArr[i11 - 1] = -1;
                                    }
                                }
                                iFloor = 5;
                            }
                            int i12 = 1;
                            if (classLevel != 1) {
                                i12 = (classLevel <= 1 || classLevel >= 11) ? (classLevel < 11 || classLevel >= 17) ? 4 : 3 : 2;
                            }
                            for (int i13 = 1; i13 < 5; i13++) {
                                if (iFloor > i13) {
                                    iArr[i13 - 1] = -1;
                                }
                            }
                            iArr[iFloor - 1] = i12;
                            i9 = 3;
                            z = true;
                        } else {
                            c = 2;
                        }
                    }
                } else {
                    c = 2;
                }
                i6++;
                i3 = 6;
                i4 = 8;
            }
            if (i7 == 0) {
                i = 1;
            } else {
                i = 1;
                if (i7 == 1) {
                    if (character.spellList.getCasterLevel() <= 0) {
                        character.spellList.setSpellProgression(i9);
                    }
                    character.spellList.setCasterLevel(i5);
                    if (z) {
                        character.spellList.setAllCustomSlots(iArr);
                    }
                } else if (!z) {
                    character.spellList.setCasterLevel(i8);
                    character.spellList.setSpellProgression(0);
                } else {
                    character.spellList.setSpellProgression(3);
                    for (int i14 = 0; i14 < 9; i14++) {
                        int i15 = i8 > 0 ? spellsPerLevel[i14 + 1][i8 - 1] : 0;
                        int i16 = iArr[i14];
                        if (i16 < 0 && i15 == 0) {
                            i15 = i16;
                        } else if (i16 > 0) {
                            i15 += i16;
                        }
                        character.spellList.setCustomSlots(i14, i15);
                    }
                }
            }
            for (int i17 = i; i17 < 10; i17++) {
                character.spellList.resetRemainingSlots(i17);
            }
        }

    public static void handleCharacterLevelUp(
        final MainActivity activity,
        final int classCode,
        final int archetypeCode,
        final int classLevel
    ) {
        boolean levelUpSucceeded;
        int i4;
        StringBuilder levelUpNote = new StringBuilder();
        int i10;
        String str2;
        String note;
        int iIndexOf;
        int iIndexOf2;
        String str3;
        String note2;
        int iIndexOf3;
        int iIndexOf4;
        String str4;
        String note3;
        int iIndexOf5;
        int iIndexOf6;
        String str5;
        String note4;
        int iIndexOf7;
        int iIndexOf8;
        int i13;

        String[] archetypeFeatures = new String[20];
        Resources resources = activity.getResources();
        try {
            if (classCode == Cleric.CODE) {
                archetypeFeatures = getClericFeatures(archetypeCode, resources, archetypeFeatures);
            } else if (classCode == Fighter.CODE) {
                archetypeFeatures = getFighterFeatures(archetypeCode, resources, archetypeFeatures);
            } else if (classCode == Rogue.CODE) {
                archetypeFeatures = getRogueFeatures(archetypeCode, resources, archetypeFeatures);
            } else if (classCode == Wizard.CODE) {
                archetypeFeatures = getWizardFeatures(archetypeCode, resources, archetypeFeatures);
            } else if (classCode == Barbarian.CODE) {
                archetypeFeatures = getBarbarianFeatures(archetypeCode, resources, archetypeFeatures);
            } else if (classCode == Bard.CODE) {
                archetypeFeatures = getBardFeatures(archetypeCode, resources, archetypeFeatures);
            } else if (classCode == Druid.CODE) {
                archetypeFeatures = getDruidFeatures(archetypeCode, resources, archetypeFeatures);
            } else if (classCode == Monk.CODE) {
                archetypeFeatures = getMonkFeatures(archetypeCode, resources, archetypeFeatures);
            } else if (classCode == Paladin.CODE) {
                archetypeFeatures = getPaladinFeatures(archetypeCode, resources, archetypeFeatures);
            } else if (classCode == Ranger.CODE) {
                archetypeFeatures = getRangerFeatures(archetypeCode, resources, archetypeFeatures);
            } else if (classCode == Sorcerer.CODE) {
                archetypeFeatures = getSorcererFeatures(archetypeCode, resources, archetypeFeatures);
            } else {
                String[] stringArray = new String[20];
                if (classCode == Warlock.CODE) {
                    stringArray = resources.getStringArray(R.array.warlock_features_array);
                    archetypeFeatures = getWarlockFeatures(archetypeCode, resources, archetypeFeatures);
                }
                if (archetypeCode < 0) {
                    archetypeFeatures = null;
                }

                String levelString = getLevelString(activity, resources);

                i4 = 4;
                if (activity.allData.raceCode == 0 && activity.allData.subraceCode == 0) {
                    i4++;
                }
                if (activity.allData.featCode.contains(39)) {
                    i4 += 2;
                }
                if (stringArray != null || stringArray.length < classLevel) {
                    levelUpNote = new StringBuilder();
                } else {
                    int currLvlIdx = classLevel - 1;
                    String lvlNote = stringArray[currLvlIdx];

                    levelUpNote = lvlNote.isEmpty()
                        ? new StringBuilder()
                        : new StringBuilder(lvlNote);
                }
                if (archetypeFeatures != null && archetypeFeatures.length >= classLevel) {
                    i13 = classLevel - 1;
                    if (!archetypeFeatures[i13].isEmpty()) {
                        levelUpNote.append(archetypeFeatures[i13]);
                    }
                }

                setCasterLevel(activity.allData, activity.spellsPerLevel);

                if (classLevel == 1) {
                    onLevel1__IN_ANALIZYS(activity, classCode, levelUpNote, resources);
                } else if (classLevel == 2) {
                    if (classCode == Cleric.CODE) {
                        activity.allData.setOffenseResourceWithRemaining(2, 3, 1);
                    } else if (classCode == Fighter.CODE) {
                        activity.allData.setOffenseResourceWithRemaining(2, 5, 1);
                    } else if (classCode != Wizard.CODE) {
                        if (classCode == Druid.CODE) {
                            activity.allData.setOffenseResourceWithRemaining(2, 4, 2);
                        }
                        FragmentManager supportFragmentManager4 = activity.getSupportFragmentManager();
                        CreationWizardArchetypeDialog creationWizardArchetypeDialog = new CreationWizardArchetypeDialog();
                        creationWizardArchetypeDialog.class_code = classCode;
                        creationWizardArchetypeDialog.show(supportFragmentManager4, "fragment_edit_name");
                    } else if (classCode == Bard.CODE) {
                        for (int i15 = 0; i15 < 18; i15++) {
                            activity.allData.skillInfo.setHalf(i15, true);
                        }
                    } else if (classCode == Monk.CODE) {
                        activity.allData.speedMiscMod += 10;
                        activity.allData.saveToDB |= 32;
                    } else if (classCode == Paladin.CODE || classCode == Ranger.CODE) {
                        FragmentManager supportFragmentManager5 = activity.getSupportFragmentManager();
                        CreationWizardFighterStyleDialog creationWizardFighterStyleDialog = new CreationWizardFighterStyleDialog();
                        creationWizardFighterStyleDialog.class_code = classCode;
                        creationWizardFighterStyleDialog.continue_wizard = false;
                        creationWizardFighterStyleDialog.show(supportFragmentManager5, "fragment_edit_name");
                    } else if (classCode == Warlock.CODE) {
                        showWarlockInvocationDialog(activity.getSupportFragmentManager(), classLevel);
                    }
                } else if (classLevel == 3) {
                    if (classCode == Cleric.CODE || archetypeCode < 0 || archetypeCode > 7) {
                        if (classCode >= Fighter.CODE || classCode > Ranger.CODE || classCode == Wizard.CODE) {
                        } else {
                            if (classCode != Druid.CODE) {
                                FragmentManager supportFragmentManager6 = activity.getSupportFragmentManager();
                                CreationWizardArchetypeDialog creationWizardArchetypeDialog2 = new CreationWizardArchetypeDialog();
                                creationWizardArchetypeDialog2.class_code = classCode;
                                creationWizardArchetypeDialog2.show(supportFragmentManager6, "fragment_edit_name");
                            }
                        }

                        if ((classCode != Druid.CODE && archetypeCode == 0) || classCode == Warlock.CODE) {
                            FragmentManager supportFragmentManager7 = activity.getSupportFragmentManager();
                            CreationWizardLevelingChoicesDialog creationWizardLevelingChoicesDialog = new CreationWizardLevelingChoicesDialog();
                            creationWizardLevelingChoicesDialog.class_code = classCode;
                            creationWizardLevelingChoicesDialog.level_code = classLevel;
                            creationWizardLevelingChoicesDialog.show(supportFragmentManager7, "fragment_edit_name");
                        } else if (classCode == Sorcerer.CODE) {
                            FragmentManager supportFragmentManager8 = activity.getSupportFragmentManager();
                            CreationWizardSorcererMetamagicDialog creationWizardSorcererMetamagicDialog = new CreationWizardSorcererMetamagicDialog();
                            creationWizardSorcererMetamagicDialog.setLevel(classLevel);
                            creationWizardSorcererMetamagicDialog.show(supportFragmentManager8, "fragment_edit_name");
                        }
                    } else {
                        addArchetypeSpellsToSpellbook(activity.allData, activity.getResources(), classCode, archetypeCode, 2);
                    }
                } else if (classLevel == 5) {
                    if (classCode != Cleric.CODE && archetypeCode >= 0 && archetypeCode <= 7) {
                        addArchetypeSpellsToSpellbook(activity.allData, activity.getResources(), classCode, archetypeCode, 3);
                    } else if (classCode == Fighter.CODE) {
                        if (activity.allData.classTracker.getClassLevel(Barbarian.CODE) < 5 &&
                            activity.allData.classTracker.getClassLevel(Monk.CODE) < 5 &&
                            activity.allData.classTracker.getClassLevel(Paladin.CODE) < 5 &&
                            activity.allData.classTracker.getClassLevel(Ranger.CODE) < 5 &&
                            (
                                (
                                    activity.allData.classTracker.getClassLevel(Bard.CODE) < 6 ||
                                        activity.allData.classTracker.getArchetypeCode(Bard.CODE) != Bard.Archetype.VALOR
                                ) && (
                                    activity.allData.classTracker.getClassLevel(Wizard.CODE) < 6 ||
                                        activity.allData.classTracker.getArchetypeCode(Wizard.CODE) != Wizard.Archetype.BLADESINGER
                                )
                            )) {
                            levelUpNote.append(resources.getString(R.string.feature_extra_attack));
                        }
                    } else if (classCode == Barbarian.CODE) {
                        activity.allData.speedMiscMod += 10;
                        activity.allData.saveToDB |= 32;
                        if (activity.allData.classTracker.getClassLevel(Fighter.CODE) < 5 &&
                            activity.allData.classTracker.getClassLevel(Monk.CODE) < 5 &&
                            activity.allData.classTracker.getClassLevel(Paladin.CODE) < 5 &&
                            activity.allData.classTracker.getClassLevel(Ranger.CODE) < 5 &&
                            (
                                (
                                    activity.allData.classTracker.getClassLevel(Bard.CODE) < 6 ||
                                        activity.allData.classTracker.getArchetypeCode(Bard.CODE) != Bard.Archetype.VALOR
                                ) && (
                                    activity.allData.classTracker.getClassLevel(Wizard.CODE) < 6 ||
                                        activity.allData.classTracker.getArchetypeCode(Wizard.CODE) != Wizard.Archetype.BLADESINGER
                                )
                            )) {
                            levelUpNote.append(resources.getString(R.string.feature_extra_attack));
                        }
                    } else if (classCode == Bard.CODE) {
                        activity.allData.setResourceExtra(2, 8);
                    } else if (classCode == Druid.CODE) {
                        int feature = activity.allData.classTracker.getFeature(classCode, 0, 0);
                        if (feature >= 0 && feature < 8) {
                            addArchetypeSpellsToSpellbook(activity.allData, activity.getResources(), classCode, feature, 3);
                        }
                    } else if (classCode == Monk.CODE) {
                        if (activity.allData.classTracker.getClassLevel(Fighter.CODE) < 5 &&
                            activity.allData.classTracker.getClassLevel(Barbarian.CODE) < 5 &&
                            activity.allData.classTracker.getClassLevel(Paladin.CODE) < 5 &&
                            activity.allData.classTracker.getClassLevel(Ranger.CODE) < 5 &&
                            (
                                (
                                    activity.allData.classTracker.getClassLevel(Bard.CODE) < 6 ||
                                        activity.allData.classTracker.getArchetypeCode(Bard.CODE) != Bard.Archetype.VALOR
                                ) && (
                                    activity.allData.classTracker.getClassLevel(Wizard.CODE) < 6 ||
                                        activity.allData.classTracker.getArchetypeCode(Wizard.CODE) != Wizard.Archetype.BLADESINGER
                                )
                            )) {
                            levelUpNote.append(resources.getString(R.string.feature_extra_attack));
                        }
                    } else if (classCode == Paladin.CODE) {
                        if (activity.allData.classTracker.getClassLevel(Fighter.CODE) < 5 &&
                            activity.allData.classTracker.getClassLevel(Barbarian.CODE) < 5 &&
                            activity.allData.classTracker.getClassLevel(Monk.CODE) < 5 &&
                            activity.allData.classTracker.getClassLevel(Ranger.CODE) < 5 &&
                            (
                                (
                                    activity.allData.classTracker.getClassLevel(Bard.CODE) < 6 ||
                                        activity.allData.classTracker.getArchetypeCode(Bard.CODE) != Bard.Archetype.VALOR
                                ) && (
                                    activity.allData.classTracker.getClassLevel(Wizard.CODE) < 6 ||
                                        activity.allData.classTracker.getArchetypeCode(Wizard.CODE) != Wizard.Archetype.BLADESINGER
                                )
                            )) {
                            levelUpNote.append(resources.getString(R.string.feature_extra_attack));
                        }
                        if (archetypeCode >= Paladin.Archetype.DEVOTION && archetypeCode <= Paladin.Archetype.OATHBREAKER) {
                            addArchetypeSpellsToSpellbook(activity.allData, activity.getResources(), classCode, archetypeCode, 2);
                        }
                    } else if (classCode == Ranger.CODE) {
                        if (activity.allData.classTracker.getClassLevel(Fighter.CODE) < 5 &&
                            activity.allData.classTracker.getClassLevel(Barbarian.CODE) < 5 &&
                            activity.allData.classTracker.getClassLevel(Monk.CODE) < 5 &&
                            activity.allData.classTracker.getClassLevel(Paladin.CODE) < 5 &&
                            (
                                (
                                    activity.allData.classTracker.getClassLevel(Bard.CODE) < 6 ||
                                        activity.allData.classTracker.getArchetypeCode(Bard.CODE) != Bard.Archetype.VALOR
                                ) && (
                                    activity.allData.classTracker.getClassLevel(Wizard.CODE) < 6 ||
                                        activity.allData.classTracker.getArchetypeCode(Wizard.CODE) != Wizard.Archetype.BLADESINGER
                                )
                            )) {
                            levelUpNote.append(resources.getString(R.string.feature_extra_attack));
                        }
                    } else if (classCode == Warlock.CODE) {
                        showWarlockInvocationDialog(activity.getSupportFragmentManager(), classLevel);
                    }
                } else if (classLevel == 6) {
                    if (classCode == Cleric.CODE) {
                        activity.allData.setResourceValue(3, 2);
                    } else if (classCode == Fighter.CODE) {
                        showAbilityScoreIncreaseDialog(activity.getSupportFragmentManager());
                    } else if (classCode == Rogue.CODE) {
                        FragmentManager supportFragmentManager9 = activity.getSupportFragmentManager();
                        CreationWizardRogueExpertiseDialog creationWizardRogueExpertiseDialog = new CreationWizardRogueExpertiseDialog();
                        creationWizardRogueExpertiseDialog.classNum = 2;
                        creationWizardRogueExpertiseDialog.continue_wizard = false;
                        creationWizardRogueExpertiseDialog.show(supportFragmentManager9, "fragment_edit_name");
                    } else if (classCode == Wizard.CODE) {
                        if (archetypeCode == Wizard.Archetype.NECROMANCY) {
                            if (!activity.allData.spellList.containsSpell(3, "Animate Dead")) {
                                if (activity.allData.spellList.getSlotsUsed(3) > 24) {
                                    activity.allData.spellList.removeSpell(3, activity.allData.spellList.getSlotsUsed(3) - 1);
                                }
                                activity.allData.spellList.addSpell(3, "Animate Dead");
                            }
                        } else if (archetypeCode == Wizard.Archetype.BLADESINGER &&
                            activity.allData.classTracker.getClassLevel(Fighter.CODE) < 5 &&
                            activity.allData.classTracker.getClassLevel(Barbarian.CODE) < 5 &&
                            activity.allData.classTracker.getClassLevel(Monk.CODE) < 5 &&
                            activity.allData.classTracker.getClassLevel(Paladin.CODE) < 5 &&
                            activity.allData.classTracker.getClassLevel(Ranger.CODE) < 5 &&
                            (
                                (
                                    activity.allData.classTracker.getClassLevel(Bard.CODE) < 6 ||
                                        activity.allData.classTracker.getArchetypeCode(Wizard.CODE) != 1
                                ) && (
                                    activity.allData.classTracker.getClassLevel(Warlock.CODE) < 5 ||
                                        !activity.allData.classTracker.getFeatureList(Warlock.CODE, 1).contains(27)
                                )
                            )) {
                            levelUpNote.append(resources.getString(R.string.feature_extra_attack));
                        }
                    } else if (classCode == Barbarian.CODE) {
                        if (archetypeCode == Barbarian.Archetype.TOTEM_WARRIOR) {
                            FragmentManager supportFragmentManager10 = activity.getSupportFragmentManager();
                            CreationWizardLevelingChoicesDialog creationWizardLevelingChoicesDialog2 = new CreationWizardLevelingChoicesDialog();
                            creationWizardLevelingChoicesDialog2.class_code = classCode;
                            creationWizardLevelingChoicesDialog2.level_code = classLevel;
                            creationWizardLevelingChoicesDialog2.show(supportFragmentManager10, "fragment_edit_name");
                        }
                    } else if (classCode == Bard.CODE) {
                        if (archetypeCode == Bard.Archetype.VALOR &&
                            activity.allData.classTracker.getClassLevel(Fighter.CODE) < 5 &&
                            activity.allData.classTracker.getClassLevel(Barbarian.CODE) < 5 &&
                            activity.allData.classTracker.getClassLevel(Monk.CODE) < 5 &&
                            activity.allData.classTracker.getClassLevel(Paladin.CODE) < 5 &&
                            activity.allData.classTracker.getClassLevel(Ranger.CODE) < 5 &&
                            (
                                (
                                    activity.allData.classTracker.getClassLevel(Wizard.CODE) < 6 ||
                                        activity.allData.classTracker.getArchetypeCode(Wizard.CODE) != Wizard.Archetype.BLADESINGER
                                ) && (
                                    activity.allData.classTracker.getClassLevel(Warlock.CODE) < 5 ||
                                        !activity.allData.classTracker.getFeatureList(Warlock.CODE, 1).contains(27)
                                )
                            )) {
                            levelUpNote.append(resources.getString(R.string.feature_extra_attack));
                        }
                    } else if (classCode == Monk.CODE) {
                        activity.allData.speedMiscMod += 5;
                        activity.allData.saveToDB |= 32;
                        if (archetypeCode == Monk.Archetype.ELEMENTS) {
                            FragmentManager supportFragmentManager11 = activity.getSupportFragmentManager();
                            CreationWizardMonkDisciplinesDialog creationWizardMonkDisciplinesDialog = new CreationWizardMonkDisciplinesDialog();
                            creationWizardMonkDisciplinesDialog.setLevel(classLevel);
                            creationWizardMonkDisciplinesDialog.show(supportFragmentManager11, "fragment_edit_name");
                        }
                    } else if (classCode == Paladin.CODE) {
                        activity.allData.abilityScores.setAbilityToAllSaves(6);
                    }
                } else if (classLevel == 7) {
                    if (classCode != Cleric.CODE && archetypeCode >= 0 && archetypeCode <= 7) {
                        addArchetypeSpellsToSpellbook(activity.allData, activity.getResources(), classCode, archetypeCode, 4);
                    } else if (classCode == Fighter.CODE) {
                        if (archetypeCode == Fighter.Archetype.CHAMPION) {
                            for (int i = 0; i < 4; i++) {
                                activity.allData.skillInfo.setHalf(i, true);
                                activity.allData.skillInfo.setRoundUp(i, true);
                            }
                        } else if (archetypeCode == Fighter.Archetype.BATTLE_MASTER) {
                            int superiorityDiceCount = getSuperiorityDiceCountOnLevel7(activity);

                            activity.allData.setResourceValue(RESOURCE_SUPERIORITY_DICE, superiorityDiceCount);
                            FragmentManager supportFragmentManager12 = activity.getSupportFragmentManager();
                            CreationWizardFighterManeuversDialog creationWizardFighterManeuversDialog = new CreationWizardFighterManeuversDialog();
                            creationWizardFighterManeuversDialog.setStartingVariables(classLevel, 0);
                            creationWizardFighterManeuversDialog.show(supportFragmentManager12, "fragment_edit_name");
                        } else if (archetypeCode == Fighter.Archetype.BANNERET) {
                            if (!activity.allData.skillInfo.getSkill(17)) {
                                activity.allData.skillInfo.setSkill(17, true);
                            } else {
                                showLevelingChoiceSkillsDialog(activity.getSupportFragmentManager(), 1);
                            }
                            activity.allData.skillInfo.setDouble(17, true);
                        }
                    } else if (classCode == Druid.CODE) {
                        int feature = activity.allData.classTracker.getFeature(classCode, 0, 0);
                        if (feature >= 0 && feature < 8) {
                            addArchetypeSpellsToSpellbook(activity.allData, activity.getResources(), classCode, feature, 4);
                        }
                    } else if (classCode == Ranger.CODE) {
                        if (archetypeCode == Ranger.Archetype.HUNTER) {
                            FragmentManager supportFragmentManager13 = activity.getSupportFragmentManager();
                            CreationWizardLevelingChoicesDialog creationWizardLevelingChoicesDialog3 = new CreationWizardLevelingChoicesDialog();
                            creationWizardLevelingChoicesDialog3.class_code = classCode;
                            creationWizardLevelingChoicesDialog3.level_code = classLevel;
                            creationWizardLevelingChoicesDialog3.show(supportFragmentManager13, "fragment_edit_name");
                        }
                    } else if (classCode == Warlock.CODE) {
                        showWarlockInvocationDialog(activity.getSupportFragmentManager(), classLevel);
                    }
                } else if (classLevel == 9) {
                    if (classCode != Cleric.CODE && archetypeCode >= 0 && archetypeCode <= 7) {
                        addArchetypeSpellsToSpellbook(activity.allData, activity.getResources(), classCode, archetypeCode, 5);
                    } else if (classCode == Fighter.CODE) {
                        activity.allData.setOffenseResourceWithRemaining(2, 6, 1);
                    } else if (classCode == Druid.CODE) {
                        int feature = activity.allData.classTracker.getFeature(classCode, 0, 0);
                        if (feature >= 0 && feature < 8) {
                            addArchetypeSpellsToSpellbook(activity.allData, activity.getResources(), classCode, feature, 5);
                        }
                    } else if (classCode == Paladin.CODE) {
                        if (archetypeCode >= Paladin.Archetype.DEVOTION && archetypeCode <= Paladin.Archetype.OATHBREAKER) {
                            addArchetypeSpellsToSpellbook(activity.allData, activity.getResources(), classCode, archetypeCode, 3);
                        }
                    } else if (classCode == Warlock.CODE) {
                        showWarlockInvocationDialog(activity.getSupportFragmentManager(), classLevel);
                    }
                } else if (classLevel == 10) {
                    if (classCode == Fighter.CODE) {
                        if (archetypeCode == Fighter.Archetype.CHAMPION) {
                            FragmentManager supportFragmentManager14 = activity.getSupportFragmentManager();
                            CreationWizardFighterStyleDialog creationWizardFighterStyleDialog2 = new CreationWizardFighterStyleDialog();
                            creationWizardFighterStyleDialog2.class_code = Fighter.CODE;
                            creationWizardFighterStyleDialog2.continue_wizard = false;
                            creationWizardFighterStyleDialog2.show(supportFragmentManager14, "fragment_edit_name");
                        } else if (archetypeCode == Fighter.Archetype.BATTLE_MASTER) {
                            activity.allData.setResourceExtra(7, 10);
                            FragmentManager supportFragmentManager15 = activity.getSupportFragmentManager();
                            CreationWizardFighterManeuversDialog creationWizardFighterManeuversDialog2 = new CreationWizardFighterManeuversDialog();
                            creationWizardFighterManeuversDialog2.setStartingVariables(classLevel, 0);
                            creationWizardFighterManeuversDialog2.show(supportFragmentManager15, "fragment_edit_name");
                        }
                    } else if (classCode == Rogue.CODE) {
                        showAbilityScoreIncreaseDialog(activity.getSupportFragmentManager());
                    } else if (classCode == Wizard.CODE) {
                        if (archetypeCode == Wizard.Archetype.TRANSMUTATION) {
                            if (activity.allData.spellList.getSlotsUsed(4) > 24) {
                                activity.allData.spellList.removeSpell(4, activity.allData.spellList.getSlotsUsed(4) - 1);
                            }
                            activity.allData.spellList.addSpell(4, "Polymorph");
                        }
                    } else if (classCode == Bard.CODE) {
                        activity.allData.setResourceExtra(2, 10);
                        FragmentManager supportFragmentManager16 = activity.getSupportFragmentManager();
                        CreationWizardRogueExpertiseDialog creationWizardRogueExpertiseDialog2 = new CreationWizardRogueExpertiseDialog();
                        creationWizardRogueExpertiseDialog2.classNum = 5;
                        creationWizardRogueExpertiseDialog2.continue_wizard = false;
                        creationWizardRogueExpertiseDialog2.show(supportFragmentManager16, "fragment_edit_name");
                    } else if (classCode == Monk.CODE) {
                        activity.allData.speedMiscMod += 5;
                        activity.allData.saveToDB |= 32;
                    } else if (classCode == Sorcerer.CODE) {
                        FragmentManager supportFragmentManager17 = activity.getSupportFragmentManager();
                        CreationWizardSorcererMetamagicDialog creationWizardSorcererMetamagicDialog2 = new CreationWizardSorcererMetamagicDialog();
                        creationWizardSorcererMetamagicDialog2.setLevel(classLevel);
                        creationWizardSorcererMetamagicDialog2.show(supportFragmentManager17, "fragment_edit_name");
                    }
                } else if (classLevel == 11) {
                    if (classCode == Monk.CODE) {
                        if (archetypeCode == Monk.Archetype.ELEMENTS) {
                            FragmentManager supportFragmentManager18 = activity.getSupportFragmentManager();
                            CreationWizardMonkDisciplinesDialog creationWizardMonkDisciplinesDialog2 = new CreationWizardMonkDisciplinesDialog();
                            creationWizardMonkDisciplinesDialog2.setLevel(classLevel);
                            creationWizardMonkDisciplinesDialog2.show(supportFragmentManager18, "fragment_edit_name");
                        }
                    } else if (classCode == Ranger.CODE && archetypeCode == Ranger.Archetype.HUNTER) {
                        FragmentManager supportFragmentManager19 = activity.getSupportFragmentManager();
                        CreationWizardLevelingChoicesDialog creationWizardLevelingChoicesDialog4 = new CreationWizardLevelingChoicesDialog();
                        creationWizardLevelingChoicesDialog4.class_code = classCode;
                        creationWizardLevelingChoicesDialog4.level_code = classLevel;
                        creationWizardLevelingChoicesDialog4.show(supportFragmentManager19, "fragment_edit_name");
                    }
                } else if (classLevel == 12) {
                    onLevel12(activity, classCode);
                } else if (classLevel == 13) {
                    onLevel13(activity, classCode, archetypeCode);
                } else if (classLevel == 14) {
                    if (classCode == Fighter.CODE) {
                        showAbilityScoreIncreaseDialog(activity.getSupportFragmentManager());
                    } else if (classCode == Barbarian.CODE) {
                        if (archetypeCode == Barbarian.Archetype.TOTEM_WARRIOR) {
                            FragmentManager supportFragmentManager20 = activity.getSupportFragmentManager();
                            CreationWizardLevelingChoicesDialog creationWizardLevelingChoicesDialog5 = new CreationWizardLevelingChoicesDialog();
                            creationWizardLevelingChoicesDialog5.class_code = classCode;
                            creationWizardLevelingChoicesDialog5.level_code = classLevel;
                            creationWizardLevelingChoicesDialog5.show(supportFragmentManager20, "fragment_edit_name");
                        }
                    } else if (classCode == Monk.CODE) {
                        activity.allData.speedMiscMod += 5;
                        activity.allData.saveToDB |= 32;
                        for (int i = 0; i < 6; i++) {
                            activity.allData.abilityScores.setSave(i, true);
                        }
                    } else if (classCode == Paladin.CODE) {
                        Character characterVar2 = activity.allData;
                        characterVar2.setOffenseResourceWithRemaining(2, 9, characterVar2.abilityScores.getMod(5));
                    }
                } else if (classLevel == 15) {
                    if (classCode == Fighter.CODE) {
                        if (archetypeCode == Fighter.Archetype.BATTLE_MASTER) {
                            int superiorityDiceCount = getSuperiorityDiceCountOnLevel7(activity);

                            activity.allData.setResourceValue(RESOURCE_SUPERIORITY_DICE, superiorityDiceCount);
                            FragmentManager supportFragmentManager21 = activity.getSupportFragmentManager();
                            CreationWizardFighterManeuversDialog creationWizardFighterManeuversDialog3 = new CreationWizardFighterManeuversDialog();
                            creationWizardFighterManeuversDialog3.setStartingVariables(classLevel, 0);
                            creationWizardFighterManeuversDialog3.show(supportFragmentManager21, "fragment_edit_name");
                        }
                    } else if (classCode == Rogue.CODE) {
                        activity.allData.abilityScores.setSave(4, true);
                    } else if (classCode == Bard.CODE) {
                        activity.allData.setResourceExtra(2, 12);
                    } else if (classCode == Ranger.CODE) {
                        if (archetypeCode == Ranger.Archetype.HUNTER) {
                            FragmentManager supportFragmentManager22 = activity.getSupportFragmentManager();
                            CreationWizardLevelingChoicesDialog creationWizardLevelingChoicesDialog6 = new CreationWizardLevelingChoicesDialog();
                            creationWizardLevelingChoicesDialog6.class_code = classCode;
                            creationWizardLevelingChoicesDialog6.level_code = classLevel;
                            creationWizardLevelingChoicesDialog6.show(supportFragmentManager22, "fragment_edit_name");
                        }
                    } else if (classCode == Warlock.CODE) {
                        showWarlockInvocationDialog(activity.getSupportFragmentManager(), classLevel);
                    }
                } else if (classLevel == 17) {
                    if (classCode == Fighter.CODE) {
                        activity.allData.setResourceValue(5, 2);
                        activity.allData.setResourceValue(6, 3);
                    }
                    if (classCode == Monk.CODE) {
                        if (archetypeCode == Monk.Archetype.ELEMENTS) {
                            FragmentManager supportFragmentManager23 = activity.getSupportFragmentManager();
                            CreationWizardMonkDisciplinesDialog creationWizardMonkDisciplinesDialog3 = new CreationWizardMonkDisciplinesDialog();
                            creationWizardMonkDisciplinesDialog3.setLevel(classLevel);
                            creationWizardMonkDisciplinesDialog3.show(supportFragmentManager23, "fragment_edit_name");
                        }
                    } else if (classCode == Paladin.CODE) {
                        if (archetypeCode >= Paladin.Archetype.DEVOTION && archetypeCode <= Paladin.Archetype.OATHBREAKER) {
                            addArchetypeSpellsToSpellbook(activity.allData, activity.getResources(), classCode, archetypeCode, 5);
                        }
                    } else if (classCode == Sorcerer.CODE) {
                        FragmentManager supportFragmentManager24 = activity.getSupportFragmentManager();
                        CreationWizardSorcererMetamagicDialog creationWizardSorcererMetamagicDialog3 = new CreationWizardSorcererMetamagicDialog();
                        creationWizardSorcererMetamagicDialog3.setLevel(classLevel);
                        creationWizardSorcererMetamagicDialog3.show(supportFragmentManager24, "fragment_edit_name");
                    }
                } else if (classLevel == 18) {
                    if (classCode == Cleric.CODE) {
                        activity.allData.setResourceValue(3, 3);
                    } else if (classCode != Fighter.CODE && archetypeCode == 1) {
                        activity.allData.setResourceExtra(7, 12);
                    } else if (classCode == Monk.CODE) {
                        activity.allData.speedMiscMod += 5;
                        activity.allData.saveToDB |= 32;
                    } else if (classCode == Warlock.CODE) {
                        showWarlockInvocationDialog(activity.getSupportFragmentManager(), classLevel);
                    }
                } else if (classLevel == 20) {
                    onLevel20(activity, classCode);
                } else if (classLevel != 4) {
                    showAbilityScoreIncreaseDialog(activity.getSupportFragmentManager());
                }

                if (classCode == Rogue.CODE) {
                    int i16 = (classLevel + 1) / 2;
                    activity.allData.setOffenseResourceWithRemaining(2, 11, i16);
                    activity.allData.setResourceExtra(11, 6);
                    str5 = "Sneak Attack (" + i16 + "d6)\n";
                    note4 = activity.allData.noteList.getNote(0);
                    iIndexOf7 = note4.indexOf("Sneak Attack");
                    if (iIndexOf7 > 0 && (iIndexOf8 = note4.indexOf("\n", iIndexOf7)) > 0) {
                        activity.allData.noteList.setNote(0, note4.substring(0, iIndexOf7) + str5 + note4.substring(iIndexOf8 + 1));
                    }
                } else if (classCode == Barbarian.CODE) {
                    int rageCount = getRageCount(classLevel);
                    activity.allData.setOffenseResourceWithRemaining(2, 1, rageCount);
                    str4 = "Rage: " + rageCount;
                    note3 = activity.allData.noteList.getNote(0);
                    iIndexOf5 = note3.indexOf("Rages: ");
                    if (iIndexOf5 > 0 && (iIndexOf6 = note3.indexOf("/day", iIndexOf5)) > 0) {
                        activity.allData.noteList.setNote(0, note3.substring(0, iIndexOf5) + str4 + note3.substring(iIndexOf6));
                    }
                } else {
                    i10 = 6;
                    if (classCode == Monk.CODE) {
                        if (classLevel > 1) {
                            activity.allData.setOffenseResourceWithRemaining(2, 8, classLevel);
                        }
                        if (classLevel >= 17) {
                            i10 = 10;
                        } else if (classLevel >= 11) {
                            i10 = 8;
                        } else if (classLevel < 5) {
                            i10 = 4;
                        }
                        for (int i = 0; i < activity.allData.weaponList.weaponCount; i++) {
                            if (activity.allData.weaponList.getWeaponName(i).toLowerCase().contains("unarmed")) {
                                activity.allData.weaponList.setWeaponDieSize(i, i10);
                            } else if ((!activity.allData.weaponList.getWeaponName(i).toLowerCase().contains("shortsword") || activity.allData.weaponList.getWeaponName(i).toLowerCase().contains("handaxe") || activity.allData.weaponList.getWeaponName(i).toLowerCase().contains("javelin") || activity.allData.weaponList.getWeaponName(i).toLowerCase().contains("light hammer") || activity.allData.weaponList.getWeaponName(i).toLowerCase().contains("mace") || activity.allData.weaponList.getWeaponName(i).toLowerCase().contains("quarterstaff") || activity.allData.weaponList.getWeaponName(i).toLowerCase().contains("sickle") || activity.allData.weaponList.getWeaponName(i).toLowerCase().contains("spear")) && activity.allData.weaponList.getWeaponDieSize(i) < i10) {
                                activity.allData.weaponList.setWeaponDieSize(i, i10);
                            }
                        }
                    } else if (classCode == Paladin.CODE) {
                        int i17 = classLevel * 5;
                        activity.allData.setOffenseResourceWithRemaining(2, 10, i17);
                        str3 = "healing power (" + i17 + ")";
                        note2 = activity.allData.noteList.getNote(0);
                        iIndexOf3 = note2.indexOf("healing power (");
                        if (iIndexOf3 > 0 && (iIndexOf4 = note2.indexOf(")", iIndexOf3)) > 0) {
                            activity.allData.noteList.setNote(0, note2.substring(0, iIndexOf3) + str3 + note2.substring(iIndexOf4 + 1));
                        }
                    } else if (classCode == Sorcerer.CODE) {
                        if (classLevel > 1) {
                            activity.allData.setOffenseResourceWithRemaining(2, 12, classLevel);
                        }
                        if (classLevel > 2) {
                            str2 = "You have a max of " + classLevel;
                            note = activity.allData.noteList.getNote(0);
                            iIndexOf = note.indexOf("You have a max of ");
                            if (iIndexOf > 0 && (iIndexOf2 = note.indexOf("sorcery", iIndexOf)) > 0) {
                                activity.allData.noteList.setNote(0, note.substring(0, iIndexOf) + str2 + note.substring(iIndexOf2));
                            }
                        }
                    }
                }
                if (activity.allData.raceCode == 4) {
                    updateDragonbornBreathWeaponNote(activity.allData);
                }

                activity.allData.maxHealth += i4 + activity.allData.abilityScores.getMod(2);
                activity.allData.currentHealth = activity.allData.maxHealth;
                activity.allData.noteList.appendNote(0, levelUpNote.toString());
                activity.allData.noteList.setNote(7, levelString);
                activity.allData.noteList.setNote(16, levelString);
                activity.allData.saveToDB |= 66;

                if (classCode == Warlock.CODE && (
                    classLevel == 4 ||
                        classLevel == 6 ||
                        classLevel == 8 ||
                        classLevel == 10 ||
                        classLevel == 11 ||
                        classLevel == 13 ||
                        classLevel == 14 ||
                        classLevel == 16 ||
                        classLevel == 17 ||
                        classLevel == 19 ||
                        classLevel == 20
                )) {

                    activity.characterWarlockReplaceInvocation(classLevel);
                }
                activity.updateAllFragments();
            }
            if (archetypeCode < 0) {
                archetypeFeatures = null;
            }
            levelUpSucceeded = true;
        } catch (Resources.NotFoundException e) {
            Log.w(TAG, e);
            levelUpSucceeded = false;
        }

        if (levelUpSucceeded) {
            String characterLevelSummary = getLevelString(activity, resources);

            i4 = 4;

            if (classCode == Sorcerer.CODE) {
                i4++;
            }
            if (activity.allData.raceCode == 0) {
                i4++;
            }
            if (activity.allData.featCode.contains(39)) {
                i4 += 2;
            }

            StringBuilder levelUpNotes = new StringBuilder();
            if (archetypeFeatures != null) {
                i13 = classLevel - 1;
                if (!archetypeFeatures[i13].isEmpty()) {
                    levelUpNotes.append(archetypeFeatures[i13]);
                }
            }
            setCasterLevel(activity.allData, activity.spellsPerLevel);

            dispatchLevelUp(activity, classCode, archetypeCode, classLevel, levelUpNotes, resources);

            if (classCode == Rogue.CODE) {
                int i18 = (classLevel + 1) / 2;
                activity.allData.setOffenseResourceWithRemaining(2, 11, i18);
                activity.allData.setResourceExtra(11, 6);
                str5 = "Sneak Attack (" + i18 + "d6)\n";
                note4 = activity.allData.noteList.getNote(0);
                iIndexOf7 = note4.indexOf("Sneak Attack");
                if (iIndexOf7 > 0) {
                    iIndexOf8 = note4.indexOf('\n', iIndexOf7);
                    if (iIndexOf8 < 0) iIndexOf8 = note4.length() - 1;
                    activity.allData.noteList.setNote(0, note4.substring(0, iIndexOf7) + str5 + note4.substring(iIndexOf8 + 1));
                }
            } else if (classCode == Barbarian.CODE) {
                int rageCount = getRageCount(classLevel);
                activity.allData.setOffenseResourceWithRemaining(2, 1, rageCount);
                str4 = "Rage: " + rageCount;
                note3 = activity.allData.noteList.getNote(0);
                iIndexOf5 = note3.indexOf("Rages: ");
                if (iIndexOf5 > 0) {
                    iIndexOf6 = note3.indexOf('\n', iIndexOf5);
                    if (iIndexOf6 < 0) iIndexOf6 = note3.length() - 1;
                    activity.allData.noteList.setNote(0, note3.substring(0, iIndexOf5) + str4 + note3.substring(iIndexOf6));
                }
            } else {
                i10 = 6;
                if (classCode == Monk.CODE) {
                    if (classLevel > 1) {
                        activity.allData.setOffenseResourceWithRemaining(2, 8, classLevel);
                    }
                    if (classLevel >= 17) {
                        i10 = 10;
                    } else if (classLevel >= 11) {
                        i10 = 8;
                    } else if (classLevel < 5) {
                        i10 = 4;
                    }
                    for (int weaponIndex = 0; weaponIndex < activity.allData.weaponList.weaponCount; weaponIndex++) {
                        if (activity.allData.weaponList.getWeaponName(weaponIndex).toLowerCase().contains("unarmed")) {
                            activity.allData.weaponList.setWeaponDieSize(weaponIndex, i10);
                        } else if (!activity.allData.weaponList.getWeaponName(weaponIndex).toLowerCase().contains("shortsword")) {
                            activity.allData.weaponList.setWeaponDieSize(weaponIndex, i10);
                        } else {
                            activity.allData.weaponList.setWeaponDieSize(weaponIndex, i10);
                        }
                    }
                } else if (classCode == Paladin.CODE) {
                    int i19 = classLevel * 5;
                    activity.allData.setOffenseResourceWithRemaining(2, 10, i19);
                    str3 = "healing power (" + i19 + ")";
                    note2 = activity.allData.noteList.getNote(0);
                    iIndexOf3 = note2.indexOf("healing power (");
                    if (iIndexOf3 > 0) {
                        iIndexOf4 = note2.indexOf('\n', iIndexOf3);
                        if (iIndexOf4 < 0) iIndexOf4 = note2.length() - 1;
                        activity.allData.noteList.setNote(0, note2.substring(0, iIndexOf3) + str3 + note2.substring(iIndexOf4 + 1));
                    }
                } else if (classCode == Sorcerer.CODE) {
                    if (classLevel > 1) {
                        activity.allData.setOffenseResourceWithRemaining(2, 12, classLevel);
                    }
                    if (classLevel > 2) {
                        str2 = "You have a max of " + classLevel;
                        note = activity.allData.noteList.getNote(0);
                        iIndexOf = note.indexOf("You have a max of ");
                        if (iIndexOf > 0) {
                            iIndexOf2 = note.indexOf('\n', iIndexOf);
                            if (iIndexOf2 < 0) iIndexOf2 = note.length();
                            activity.allData.noteList.setNote(0, note.substring(0, iIndexOf) + str2 + note.substring(iIndexOf2));
                        }
                    }
                }
            }
            if (activity.allData.raceCode == 4) {
                updateDragonbornBreathWeaponNote(activity.allData);
            }

            activity.allData.maxHealth += i4 + activity.allData.abilityScores.getMod(2);
            activity.allData.currentHealth = activity.allData.maxHealth;
            activity.allData.noteList.appendNote(0, levelUpNotes.toString());
            activity.allData.noteList.setNote(7, characterLevelSummary);
            activity.allData.noteList.setNote(16, characterLevelSummary);
            activity.allData.saveToDB |= 66;

            if (classCode == Warlock.CODE) {
                activity.characterWarlockReplaceInvocation(classLevel);
            }
        }
        activity.updateAllFragments();
    }

    private static void applyMulticlassProficiencies(final Character character, final int classCode) {
        boolean z = classCode != 3 && classCode != 4 && classCode != 7 && classCode != 10;
        boolean z2 = classCode == 0 || classCode == 1 || classCode == 6 || classCode == 8 || classCode == 9;
        boolean z3 = classCode == 1 || classCode == 4 || classCode == 6 || classCode == 8 || classCode == 9;
        boolean z4 = classCode == 1 || classCode == 4 || classCode == 7 || classCode == 8 || classCode == 9 || classCode == 11;
        boolean z5 = classCode == 1 || classCode == 4 || classCode == 8 || classCode == 9;
        boolean z6 = classCode == 7;
        if (z && character.noteList.noteDoesNotContain(1, "Light Armor")) {
            character.noteList.appendNote(1, "Light Armor\n");
        }
        if (z2 && character.noteList.noteDoesNotContain(1, "Medium Armor")) {
            character.noteList.appendNote(1, "Medium Armor\n");
        }
        if (z3 && character.noteList.noteDoesNotContain(1, "Shields")) {
            character.noteList.appendNote(1, "Shields\n");
        }
        if (z4 && character.noteList.noteDoesNotContain(2, "Simple Weapons")) {
            character.noteList.appendNote(2, "Simple Weapons\n");
        }
        if (z5 && character.noteList.noteDoesNotContain(2, "Martial Weapons")) {
            character.noteList.appendNote(2, "Martial Weapons\n");
        }
        if (z6 && character.noteList.noteDoesNotContain(2, "Martial Weapons") && character.noteList.noteDoesNotContain(2, "Shortswords")) {
            character.noteList.appendNote(2, "Shortswords\n");
        }
        if (classCode == 2 && character.noteList.noteDoesNotContain(3, "Thieves'")) {
            character.noteList.appendNote(3, "Thieves' Tools\n");
        } else if (classCode == 5) {
            character.noteList.appendNote(3, "Any musical instrument\n");
        }
    }

    private static void onLevel1__IN_ANALIZYS(MainActivity activity, int classCode, StringBuilder levelUpNote, Resources resources) {
        switch (classCode) {
            case Cleric.CODE, Fighter.CODE -> {
                applyMulticlassProficiencies(activity.allData, classCode);
                activity.characterWizardStartingFeatureSelections(classCode);
            }
            case Rogue.CODE -> {
                applyMulticlassProficiencies(activity.allData, classCode);

                CreationWizardSkillsDialog dialog = new CreationWizardSkillsDialog();

                dialog.bonus = 1;
                dialog.exitCode = 5;
                dialog.show(activity.getSupportFragmentManager(), "fragment_edit_name");
            }
            case Barbarian.CODE -> {
                applyMulticlassProficiencies(activity.allData, classCode);

                if (activity.allData.classTracker.getClassLevel(Monk.CODE) > 0) {
                    levelUpNote.append(resources.getString(R.string.feature_unarmored_defense_barbarian));
                }
            }
            case Bard.CODE -> {
                int chaMod = activity.allData.abilityScores.getMod(Ability.CHA);

                activity.allData.setOffenseResourceWithRemaining(2, 2, chaMod);
                activity.allData.setResourceExtra(2, 6);
                applyMulticlassProficiencies(activity.allData, classCode);

                CreationWizardSkillsDialog dialog = new CreationWizardSkillsDialog();

                dialog.bonus = 1;
                dialog.exitCode = 4;
                dialog.show(activity.getSupportFragmentManager(), "fragment_edit_name");
            }
            case Druid.CODE -> {
                applyMulticlassProficiencies(activity.allData, classCode);
            }
            case Monk.CODE -> {
                applyMulticlassProficiencies(activity.allData, classCode);

                if (activity.allData.classTracker.getClassLevel(Barbarian.CODE) > 0) {
                    levelUpNote.append(resources.getString(R.string.feature_unarmored_defense_monk));
                }
            }
            case Paladin.CODE -> {
                activity.allData.setOffenseResourceWithRemaining(2, 9, 5);
                applyMulticlassProficiencies(activity.allData, classCode);
            }
            case Ranger.CODE -> {
                applyMulticlassProficiencies(activity.allData, classCode);

                CreationWizardSkillsDialog dialog = new CreationWizardSkillsDialog();

                dialog.bonus = 1;
                dialog.exitCode = 6;
                dialog.show(activity.getSupportFragmentManager(), "fragment_edit_name");
            }
            case Sorcerer.CODE -> {
                activity.characterWizardStartingFeatureSelections(classCode);
            }
            case Warlock.CODE -> {
                applyMulticlassProficiencies(activity.allData, classCode);
                activity.characterWizardStartingFeatureSelections(classCode);
            }
        }
    }

    private static String getLevelString(MainActivity activity, Resources resources) {
        return activity
            .allData
            .classTracker
            .getLevelString(resources.getStringArray(R.array.class_names_array));
    }

    private static int getRageCount(final int classLevel) {
        return switch (classLevel) {
            case 1, 2 -> 2;
            case 3, 4, 5 -> 3;
            case 6, 7, 8, 9, 10, 11 -> 4;
            case 12, 13, 14, 15, 16 -> 5;
            case 17, 18, 19, 20 -> 6;
            default -> throw new IllegalArgumentException("Class level must be between 1 and 20, got: " + classLevel);
        };
    }

    private static void dispatchLevelUp(MainActivity activity, int classCode, int archetypeCode, int classLevel, StringBuilder levelUpNotes, Resources resources) {
        switch (classLevel) {
            case 1 -> onLevel1(activity, classCode, levelUpNotes, resources);
            case 2 -> onLevel2(activity, classCode);
            case 3 -> onLevel3(activity, classCode);
            case 4 -> onLevel4(activity);
            case 5 -> onLevel5(activity, classCode, archetypeCode, levelUpNotes, resources);
            case 6 -> onLevel6(activity, classCode, archetypeCode, levelUpNotes, resources);
            case 7 -> onLevel7(activity, classCode, archetypeCode);
            case 8 -> onLevel8(activity);
            case 9 -> onLevel9(activity, classCode, archetypeCode);
            case 10 -> onLevel10(activity, classCode, archetypeCode);
            case 11 -> onLevel11(activity, classCode, archetypeCode);
            case 12 -> onLevel12(activity, classCode);
            case 13 -> onLevel13(activity, classCode, archetypeCode);
            case 14 -> onLevel14(activity, classCode, archetypeCode);
            case 15 -> onLevel15(activity, classCode, archetypeCode);
            case 16 -> onLevel16(activity);
            case 17 -> onLevel17(activity, classCode, archetypeCode);
            case 18 -> onLevel18(activity, classCode);
            case 19 -> onLevel19(activity);
            case 20 -> onLevel20(activity, classCode);
            default -> {
            }
        }
    }

    private static void onLevel1(MainActivity activity, int classCode, StringBuilder levelUpNotes, Resources resources) {
        applyMulticlassProficiencies(activity.allData, classCode);
        activity.characterWizardStartingFeatureSelections(classCode);

        switch (classCode) {
            case Rogue.CODE -> {
                applyMulticlassProficiencies(activity.allData, classCode);

                CreationWizardSkillsDialog dialog = new CreationWizardSkillsDialog();

                dialog.bonus = 1;
                dialog.exitCode = 5;
                dialog.show(activity.getSupportFragmentManager(), "fragment_edit_name");
            }
            case Barbarian.CODE -> {
                applyMulticlassProficiencies(activity.allData, classCode);

                if (activity.allData.classTracker.getClassLevel(Monk.CODE) > 0) {
                    levelUpNotes.append(resources.getString(R.string.feature_unarmored_defense_barbarian));
                }
            }
            case Bard.CODE -> {
                int chaMod = activity.allData.abilityScores.getMod(Ability.CHA);

                activity.allData.setOffenseResourceWithRemaining(2, 2, chaMod);
                activity.allData.setResourceExtra(2, 6);
                applyMulticlassProficiencies(activity.allData, classCode);

                CreationWizardSkillsDialog dialog = new CreationWizardSkillsDialog();

                dialog.bonus = 1;
                dialog.exitCode = 4;
                dialog.show(activity.getSupportFragmentManager(), "fragment_edit_name");
            }
            case Druid.CODE -> {
                applyMulticlassProficiencies(activity.allData, classCode);
            }
            case Monk.CODE -> {
                applyMulticlassProficiencies(activity.allData, classCode);

                if (activity.allData.classTracker.getClassLevel(Barbarian.CODE) > 0) {
                    levelUpNotes.append(resources.getString(R.string.feature_unarmored_defense_monk));
                }
            }
            case Paladin.CODE -> {
                activity.allData.setOffenseResourceWithRemaining(2, 9, 5);
                applyMulticlassProficiencies(activity.allData, classCode);
            }
            case Ranger.CODE -> {
                applyMulticlassProficiencies(activity.allData, classCode);

                CreationWizardSkillsDialog dialog = new CreationWizardSkillsDialog();

                dialog.bonus = 1;
                dialog.exitCode = 6;
                dialog.show(activity.getSupportFragmentManager(), "fragment_edit_name");
            }
            case Sorcerer.CODE -> {
                activity.characterWizardStartingFeatureSelections(classCode);
            }
            case Warlock.CODE -> {
                applyMulticlassProficiencies(activity.allData, classCode);
                activity.characterWizardStartingFeatureSelections(classCode);
            }
        }
    }

    private static void onLevel2(MainActivity activity, int classCode) {
        switch (classCode) {
            case Cleric.CODE -> {
                activity.allData.setOffenseResourceWithRemaining(2, 3, 1);
            }
            case Fighter.CODE -> {
                activity.allData.setOffenseResourceWithRemaining(2, 5, 1);
            }
            default -> {
                if (classCode == Druid.CODE) {
                    activity.allData.setOffenseResourceWithRemaining(2, 4, 2);
                }

                CreationWizardArchetypeDialog dialog = new CreationWizardArchetypeDialog();

                dialog.class_code = classCode;
                dialog.show(activity.getSupportFragmentManager(), "fragment_edit_name");
            }
        }
    }

    private static void onLevel3(MainActivity activity, int classCode) {
        if (classCode == Sorcerer.CODE) {
            CreationWizardSorcererMetamagicDialog dialog = new CreationWizardSorcererMetamagicDialog();

            dialog.setLevel(3);
            dialog.show(activity.getSupportFragmentManager(), "fragment_edit_name");
        }
    }

    private static void onLevel4(MainActivity activity) {
        showAbilityScoreIncreaseDialog(activity.getSupportFragmentManager());
    }

    private static void onLevel5(MainActivity activity, int classCode, int archetypeCode, StringBuilder levelUpNotes, Resources resources) {
        switch (classCode) {
            case Fighter.CODE -> {
                if (activity.allData.classTracker.getClassLevel(Barbarian.CODE) >= 5) {
                    return;
                }
                levelUpNotes.append(resources.getString(R.string.feature_extra_attack));
            }
            case Barbarian.CODE -> {
                activity.allData.speedMiscMod += 10;
                activity.allData.saveToDB |= 32;

                appendExtraAttackNote(activity, levelUpNotes, resources);
            }
            case Bard.CODE -> {
                activity.allData.setResourceExtra(2, 8);
            }
            case Druid.CODE -> {
                int feature = activity.allData.classTracker.getFeature(classCode, 0, 0);
                if (feature >= 0) {
                    addArchetypeSpellsToSpellbook(activity.allData, activity.getResources(), classCode, feature, 3);
                }
            }
            case Monk.CODE -> {
                appendExtraAttackNote(activity, levelUpNotes, resources);
            }
            case Paladin.CODE -> {
                appendExtraAttackNote(activity, levelUpNotes, resources);

                if (archetypeCode >= 0) {
                    addArchetypeSpellsToSpellbook(activity.allData, activity.getResources(), classCode, archetypeCode, 2);
                }
            }
            case Ranger.CODE -> {
                appendExtraAttackNote(activity, levelUpNotes, resources);
            }
            case Warlock.CODE -> {
                showWarlockInvocationDialog(activity.getSupportFragmentManager(), 5);
            }
        }
    }

    private static void onLevel6(MainActivity activity, int classCode, int archetypeCode, StringBuilder levelUpNotes, Resources resources) {
        switch (classCode) {
            case Cleric.CODE -> {
                activity.allData.setResourceValue(3, 2);
            }
            case Fighter.CODE -> {
                showAbilityScoreIncreaseDialog(activity.getSupportFragmentManager());
            }
            case Rogue.CODE -> {
                CreationWizardRogueExpertiseDialog dialog = new CreationWizardRogueExpertiseDialog();

                dialog.classNum = 2;
                dialog.continue_wizard = false;
                dialog.show(activity.getSupportFragmentManager(), "fragment_edit_name");
            }
            case Wizard.CODE -> {
                switch (archetypeCode) {
                    case Wizard.Archetype.NECROMANCY -> {
                        if (!activity.allData.spellList.containsSpell(3, "Animate Dead")) {
                            int slotsUsed = activity.allData.spellList.getSlotsUsed(3);
                            if (slotsUsed > 24) {
                                activity.allData.spellList.removeSpell(3, slotsUsed - 1);
                            }
                            activity.allData.spellList.addSpell(3, "Animate Dead");
                        }
                    }
                    case Wizard.Archetype.BLADESINGER -> {
                        levelUpNotes.append(resources.getString(R.string.feature_extra_attack));
                    }
                }
            }
            case Barbarian.CODE -> {
                if (archetypeCode == Barbarian.Archetype.TOTEM_WARRIOR) {
                    CreationWizardLevelingChoicesDialog dialog = new CreationWizardLevelingChoicesDialog();

                    dialog.class_code = classCode;
                    dialog.level_code = 6;
                    dialog.show(activity.getSupportFragmentManager(), "fragment_edit_name");
                }
            }
            case Bard.CODE -> {
                if (archetypeCode == Bard.Archetype.VALOR) {
                    levelUpNotes.append(resources.getString(R.string.feature_extra_attack));
                }
            }
            case Monk.CODE -> {
                activity.allData.speedMiscMod += 5;
                activity.allData.saveToDB |= 32;

                if (archetypeCode == Monk.Archetype.ELEMENTS) {
                    CreationWizardMonkDisciplinesDialog dialog = new CreationWizardMonkDisciplinesDialog();

                    dialog.setLevel(6);
                    dialog.show(activity.getSupportFragmentManager(), "fragment_edit_name");
                }
            }
            case Paladin.CODE -> {
                activity.allData.abilityScores.setAbilityToAllSaves(6);
            }
        }
    }

    private static void onLevel7(MainActivity activity, int classCode, int archetypeCode) {
        if (classCode == Cleric.CODE) {
            return;
        }

        switch (classCode) {
            case Fighter.CODE -> {
                switch (archetypeCode) {
                    case Fighter.Archetype.CHAMPION -> {
                        for (int skill = 0; skill < 4; skill++) {
                            activity.allData.skillInfo.setHalf(skill, true);
                            activity.allData.skillInfo.setRoundUp(skill, true);
                        }
                    }
                    case Fighter.Archetype.BATTLE_MASTER -> {
                        int superiorityDiceCount = getSuperiorityDiceCountOnLevel7(activity);

                        activity.allData.setResourceValue(RESOURCE_SUPERIORITY_DICE, superiorityDiceCount);

                        CreationWizardFighterManeuversDialog dialog = new CreationWizardFighterManeuversDialog();

                        dialog.setStartingVariables(7, 0);
                        dialog.show(activity.getSupportFragmentManager(), "fragment_edit_name");
                    }
                    case Fighter.Archetype.BANNERET -> {
                        if (activity.allData.skillInfo.getSkill(17)) {
                            showLevelingChoiceSkillsDialog(activity.getSupportFragmentManager(), 1);
                        } else {
                            activity.allData.skillInfo.setSkill(17, true);
                        }
                        activity.allData.skillInfo.setDouble(17, true);
                    }
                }
            }
            case Druid.CODE -> {
                int feature = activity.allData.classTracker.getFeature(classCode, 0, 0);
                if (feature >= 0) {
                    addArchetypeSpellsToSpellbook(activity.allData, activity.getResources(), classCode, feature, 4);
                }
            }
            case Ranger.CODE -> {
                if (archetypeCode == Ranger.Archetype.HUNTER) {
                    CreationWizardLevelingChoicesDialog dialog = new CreationWizardLevelingChoicesDialog();

                    dialog.class_code = classCode;
                    dialog.level_code = 7;
                    dialog.show(activity.getSupportFragmentManager(), "fragment_edit_name");
                }
            }
            case Warlock.CODE -> {
                showWarlockInvocationDialog(activity.getSupportFragmentManager(), 7);
            }
        }
    }

    private static void onLevel8(MainActivity activity) {
        showAbilityScoreIncreaseDialog(activity.getSupportFragmentManager());
    }

    private static void onLevel9(MainActivity activity, int classCode, int archetypeCode) {
        switch (classCode) {
            case Fighter.CODE -> {
                activity.allData.setOffenseResourceWithRemaining(2, 6, 1);
            }
            case Druid.CODE -> {
                int feature = activity.allData.classTracker.getFeature(classCode, 0, 0);
                if (feature >= 0) {
                    addArchetypeSpellsToSpellbook(activity.allData, activity.getResources(), classCode, feature, 5);
                }
            }
            case Paladin.CODE -> {
                if (archetypeCode > -1) {
                    addArchetypeSpellsToSpellbook(activity.allData, activity.getResources(), classCode, archetypeCode, 3);
                }
            }
            case Warlock.CODE -> {
                showWarlockInvocationDialog(activity.getSupportFragmentManager(), 9);
            }
        }
    }

    private static void onLevel10(MainActivity activity, int classCode, int archetypeCode) {
        switch (classCode) {
            case Fighter.CODE -> {
                if (archetypeCode == Fighter.Archetype.CHAMPION) {
                    CreationWizardFighterStyleDialog dialog = new CreationWizardFighterStyleDialog();

                    dialog.class_code = Fighter.CODE;
                    dialog.continue_wizard = false;
                    dialog.show(activity.getSupportFragmentManager(), "fragment_edit_name");
                } else if (archetypeCode == Fighter.Archetype.BATTLE_MASTER) {
                    activity.allData.setResourceExtra(7, 10);

                    CreationWizardFighterManeuversDialog dialog = new CreationWizardFighterManeuversDialog();

                    dialog.setStartingVariables(10, 0);
                    dialog.show(activity.getSupportFragmentManager(), "fragment_edit_name");
                }
            }
            case Rogue.CODE -> {
                showAbilityScoreIncreaseDialog(activity.getSupportFragmentManager());
            }
            case Wizard.CODE -> {
                if (archetypeCode == Wizard.Archetype.TRANSMUTATION) {
                    if (activity.allData.spellList.getSlotsUsed(4) > 24) {
                        activity.allData.spellList.removeSpell(4, activity.allData.spellList.getSlotsUsed(4) - 1);
                    }
                    activity.allData.spellList.addSpell(4, "Polymorph");
                }
            }
            case Bard.CODE -> {
                activity.allData.setResourceExtra(2, 10);
                CreationWizardRogueExpertiseDialog dialog = new CreationWizardRogueExpertiseDialog();

                dialog.classNum = 5;
                dialog.continue_wizard = false;
                dialog.show(activity.getSupportFragmentManager(), "fragment_edit_name");
            }
            case Monk.CODE -> {
                activity.allData.speedMiscMod += 5;
                activity.allData.saveToDB |= 32;
            }
            case Sorcerer.CODE -> {
                CreationWizardSorcererMetamagicDialog dialog = new CreationWizardSorcererMetamagicDialog();

                dialog.setLevel(10);
                dialog.show(activity.getSupportFragmentManager(), "fragment_edit_name");
            }
        }
    }

    private static void onLevel11(MainActivity activity, int classCode, int archetypeCode) {
        switch (classCode) {
            case Monk.CODE -> {
                if (archetypeCode == Monk.Archetype.ELEMENTS) {
                    CreationWizardMonkDisciplinesDialog dialog = new CreationWizardMonkDisciplinesDialog();

                    dialog.setLevel(11);
                    dialog.show(activity.getSupportFragmentManager(), "fragment_edit_name");
                }
            }
            case Ranger.CODE -> {
                CreationWizardLevelingChoicesDialog dialog = new CreationWizardLevelingChoicesDialog();

                dialog.class_code = classCode;
                dialog.level_code = 11;
                dialog.show(activity.getSupportFragmentManager(), "fragment_edit_name");
            }
        }
    }

    private static void onLevel12(MainActivity activity, int classCode) {
        if (classCode == Warlock.CODE) {
            showWarlockInvocationDialog(activity.getSupportFragmentManager(), 12);
        } else {
            showAbilityScoreIncreaseDialog(activity.getSupportFragmentManager());
        }
    }

    private static void onLevel13(MainActivity activity, int classCode, int archetypeCode) {
        switch (classCode) {
            case Fighter.CODE -> {
                activity.allData.setResourceValue(6, 2);
            }
            case Paladin.CODE -> {
                addArchetypeSpellsToSpellbook(activity.allData, activity.getResources(), classCode, archetypeCode, 4);
            }
        }
    }

    private static void onLevel14(MainActivity activity, int classCode, int archetypeCode) {
        switch (classCode) {
            case Fighter.CODE -> {
                showAbilityScoreIncreaseDialog(activity.getSupportFragmentManager());
            }
            case Barbarian.CODE -> {
                if (archetypeCode == Barbarian.Archetype.TOTEM_WARRIOR) {
                    CreationWizardLevelingChoicesDialog dialog = new CreationWizardLevelingChoicesDialog();

                    dialog.class_code = classCode;
                    dialog.level_code = 14;
                    dialog.show(activity.getSupportFragmentManager(), "fragment_edit_name");
                }
            }
            case Monk.CODE -> {
                activity.allData.speedMiscMod += 5;
                activity.allData.saveToDB |= 32;

                for (var ability : Ability.INSTANCE) {
                    activity.allData.abilityScores.setSave(ability, true);
                }
            }
            case Paladin.CODE -> {
                int chaMod = activity.allData.abilityScores.getMod(Ability.CHA);

                activity.allData.setOffenseResourceWithRemaining(2, 9, chaMod);
            }
        }
    }

    private static void onLevel15(MainActivity activity, int classCode, int archetypeCode) {
        switch (classCode) {
            case Fighter.CODE -> {
                if (archetypeCode == Fighter.Archetype.BATTLE_MASTER) {
                    int superiorityDiceCount = getSuperiorityDiceCountOnLevel7(activity);

                    activity.allData.setResourceValue(RESOURCE_SUPERIORITY_DICE, superiorityDiceCount);

                    CreationWizardFighterManeuversDialog dialog = new CreationWizardFighterManeuversDialog();

                    dialog.setStartingVariables(15, 0);
                    dialog.show(activity.getSupportFragmentManager(), "fragment_edit_name");
                }
            }
            case Rogue.CODE -> {
                activity.allData.abilityScores.setSave(4, true);
            }
            case Bard.CODE -> {
                activity.allData.setResourceExtra(2, 12);
            }
            case Ranger.CODE -> {
                if (archetypeCode == Ranger.Archetype.HUNTER) {
                    CreationWizardLevelingChoicesDialog dialog = new CreationWizardLevelingChoicesDialog();

                    dialog.class_code = classCode;
                    dialog.level_code = 15;
                    dialog.show(activity.getSupportFragmentManager(), "fragment_edit_name");
                }
            }
            case Warlock.CODE -> {
                showWarlockInvocationDialog(activity.getSupportFragmentManager(), 15);
            }
        }
    }

    private static void onLevel16(MainActivity activity) {
        showAbilityScoreIncreaseDialog(activity.getSupportFragmentManager());
    }

    private static void onLevel17(MainActivity activity, int classCode, int archetypeCode) {
        if (classCode == Fighter.CODE) {
            activity.allData.setResourceValue(5, 2);
            activity.allData.setResourceValue(6, 3);
        } else if (classCode == Monk.CODE) {
            if (archetypeCode == Monk.Archetype.ELEMENTS) {
                CreationWizardMonkDisciplinesDialog dialog = new CreationWizardMonkDisciplinesDialog();

                dialog.setLevel(17);
                dialog.show(activity.getSupportFragmentManager(), "fragment_edit_name");
            }
        } else if (classCode == Paladin.CODE) {
            addArchetypeSpellsToSpellbook(activity.allData, activity.getResources(), classCode, archetypeCode, 5);
        } else if (classCode == Sorcerer.CODE) {
            CreationWizardSorcererMetamagicDialog dialog = new CreationWizardSorcererMetamagicDialog();

            dialog.setLevel(17);
            dialog.show(activity.getSupportFragmentManager(), "fragment_edit_name");
        }
    }

    private static void onLevel18(MainActivity activity, int classCode) {
        switch (classCode) {
            case Cleric.CODE -> {
                activity.allData.setResourceValue(3, 3);
            }
            case Monk.CODE -> {
                activity.allData.speedMiscMod += 5;
                activity.allData.saveToDB |= 32;
            }
            case Warlock.CODE -> {
                showWarlockInvocationDialog(activity.getSupportFragmentManager(), 18);
            }
        }
    }

    private static void onLevel19(MainActivity activity) {
        showAbilityScoreIncreaseDialog(activity.getSupportFragmentManager());
    }

    private static void onLevel20(MainActivity activity, int classCode) {
        if (classCode == Barbarian.CODE) {
            CharacterStats currAbilityScores = activity.allData.abilityScores;

            int currStr = currAbilityScores.getScore(Ability.STR);
            int currCon = currAbilityScores.getScore(Ability.CON);

            currAbilityScores.setScore(Ability.STR, currStr + 4);
            currAbilityScores.setScore(Ability.CON, currCon + 4);
        }
    }

    public static void showAbilityScoreIncreaseDialog(final FragmentManager fragmentManager) {
        new IncreaseAbilityScoresDialog().show(fragmentManager, "fragment_edit_name");
    }

    public static void showWarlockInvocationDialog(final FragmentManager fragmentManager, final int level) {
        final var dialog = new CreationWizardWarlockInvocationsDialog();

        dialog.setLevel(level);
        dialog.show(fragmentManager, "fragment_edit_name");
    }

    static void updateDragonbornBreathWeaponNote(final Character character) {
        boolean z;
        int iIndexOf;
        int iIndexOf2;
        boolean z2 = true;
        String str = "(once between rests), dealing " + (((character.classTracker.totalLevel - 1) / 5) + 2);
        String str2 = "save for half damage (DC " + (character.proficiencyBonus + 8 + character.abilityScores.getMod(2));
        String note = character.noteList.getNote(0);
        int iIndexOf3 = note.indexOf("You can breathe a ");
        if (iIndexOf3 > 0) {
            int iIndexOf4 = note.indexOf("(once between rests), dealing ", iIndexOf3);
            if (iIndexOf4 <= 0 || (iIndexOf2 = note.indexOf("d6 ", iIndexOf4)) <= 0) {
                z = false;
            } else {
                note = note.substring(0, iIndexOf4) + str + note.substring(iIndexOf2);
                z = true;
            }
            int iIndexOf5 = note.indexOf("save for half damage (DC ", iIndexOf4);
            if (iIndexOf5 <= 0 || (iIndexOf = note.indexOf("). DC = 8 + Con mod + prof", iIndexOf5)) <= 0) {
                z2 = z;
            } else {
                note = note.substring(0, iIndexOf5) + str2 + note.substring(iIndexOf);
            }
            if (z2) {
                character.noteList.setNote(0, note);
            }
        }
    }

    public static void addArchetypeSpellsToSpellbook(
        final Character character,
        final Resources resources,
        final int classCode,
        final int archetypeCode,
        final int spellCode
    ) {
        int spellsResId = switch (classCode) {
            case Cleric.CODE -> switch (spellCode) {
                case 1 -> R.array.cleric_domain_spells_1st;
                case 2 -> R.array.cleric_domain_spells_2nd;
                case 3 -> R.array.cleric_domain_spells_3rd;
                case 4 -> R.array.cleric_domain_spells_4th;
                case 5 -> R.array.cleric_domain_spells_5th;
                default -> 0;
            };

            case Druid.CODE -> switch (spellCode) {
                case 2 -> R.array.druid_circle_spells_2nd;
                case 3 -> R.array.druid_circle_spells_3rd;
                case 4 -> R.array.druid_circle_spells_4th;
                case 5 -> R.array.druid_circle_spells_5th;
                default -> 0;
            };

            case Paladin.CODE -> switch (spellCode) {
                case 1 -> R.array.paladin_oath_spells_1st;
                case 2 -> R.array.paladin_oath_spells_2nd;
                case 3 -> R.array.paladin_oath_spells_3rd;
                case 4 -> R.array.paladin_oath_spells_4th;
                case 5 -> R.array.paladin_oath_spells_5th;
                default -> 0;
            };

            default -> 0;
        };

        if (spellsResId == 0) {
            return;
        }
        if (character.spellList.getSlotsUsed(spellCode) > 24) {
            character.spellList.removeSpell(spellCode, 24);
        }
        if (character.spellList.getSlotsUsed(spellCode) > 23) {
            character.spellList.removeSpell(spellCode, 23);
        }

        // Each archetype contributes 2 spells per spell level, stored back to back in the array
        int firstSpellIndex = archetypeCode * 2;
        String[] spellNames = resources.getStringArray(spellsResId);

        character.spellList.addSpell(spellCode, spellNames[firstSpellIndex]);
        character.spellList.addSpell(spellCode, spellNames[firstSpellIndex + 1]);
    }

    private static void appendExtraAttackNote(MainActivity activity, StringBuilder levelUpNotes, Resources resources) {
        if (activity.allData.classTracker.getClassLevel(Fighter.CODE) >= 5) {
            return;
        }
        levelUpNotes.append(resources.getString(R.string.feature_extra_attack));
    }

    private static int getSuperiorityDiceCountOnLevel7(MainActivity activity) {
        return activity.allData.featCode.contains(FEAT_MARTIAL_ADEPT_CODE)
            ? LEVEL_7_BATTLE_MASTER_SUPERIORITY_DICE_WITH_MARTIAL_ADEPT
            : LEVEL_7_BATTLE_MASTER_SUPERIORITY_DICE_BASE;
    }

    private static String[] getClericFeatures(
        final int archetypeCode,
        final Resources resources,
        final String[] fallback
    ) {
        return switch (archetypeCode) {
            case Cleric.Domain.KNOWLEDGE -> resources.getStringArray(R.array.cleric_knowledge_features);
            case Cleric.Domain.LIFE -> resources.getStringArray(R.array.cleric_life_features);
            case Cleric.Domain.LIGHT -> resources.getStringArray(R.array.cleric_light_features);
            case Cleric.Domain.NATURE -> resources.getStringArray(R.array.cleric_nature_features);
            case Cleric.Domain.TEMPEST -> resources.getStringArray(R.array.cleric_tempest_features);
            case Cleric.Domain.TRICKERY -> resources.getStringArray(R.array.cleric_trickery_features);
            case Cleric.Domain.WAR -> resources.getStringArray(R.array.cleric_war_features);
            case Cleric.Domain.DEATH -> resources.getStringArray(R.array.cleric_death_features);
            case Cleric.Domain.ARCANA -> resources.getStringArray(R.array.cleric_arcana_features);
            default -> fallback;
        };
    }

    private static String[] getFighterFeatures(
        final int archetypeCode,
        final Resources resources,
        final String[] fallback
    ) {
        return switch (archetypeCode) {
            case Fighter.Archetype.CHAMPION -> resources.getStringArray(R.array.fighter_champion_features);
            case Fighter.Archetype.BATTLE_MASTER -> resources.getStringArray(R.array.fighter_master_features);
            case Fighter.Archetype.ELDRITCH_KNIGHT -> resources.getStringArray(R.array.fighter_eldritch_features);
            case Fighter.Archetype.BANNERET -> resources.getStringArray(R.array.fighter_knight_features);
            default -> fallback;
        };
    }

    private static String[] getRogueFeatures(
        final int archetypeCode,
        final Resources resources,
        final String[] fallback
    ) {
        return switch (archetypeCode) {
            case Rogue.Archetype.THIEF -> resources.getStringArray(R.array.rogue_thief_features);
            case Rogue.Archetype.ASSASSIN -> resources.getStringArray(R.array.rogue_assassin_features);
            case Rogue.Archetype.TRICKSTER -> resources.getStringArray(R.array.rogue_trickster_features);
            case Rogue.Archetype.MASTERMIND -> resources.getStringArray(R.array.rogue_mastermind_features);
            case Rogue.Archetype.SWASHBUCKLER -> resources.getStringArray(R.array.rogue_swashbuckler_features);
            default -> fallback;
        };
    }

    private static String[] getWizardFeatures(
        final int archetypeCode,
        final Resources resources,
        final String[] fallback
    ) {
        return switch (archetypeCode) {
            case Wizard.Archetype.ABJURATION -> resources.getStringArray(R.array.wizard_abjuration_features);
            case Wizard.Archetype.CONJURATION -> resources.getStringArray(R.array.wizard_conjuration_features);
            case Wizard.Archetype.DIVINATION -> resources.getStringArray(R.array.wizard_divination_features);
            case Wizard.Archetype.ENCHANTMENT -> resources.getStringArray(R.array.wizard_enchantment_features);
            case Wizard.Archetype.EVOCATION -> resources.getStringArray(R.array.wizard_evocation_features);
            case Wizard.Archetype.ILLUSION -> resources.getStringArray(R.array.wizard_illusion_features);
            case Wizard.Archetype.NECROMANCY -> resources.getStringArray(R.array.wizard_necromancy_features);
            case Wizard.Archetype.TRANSMUTATION -> resources.getStringArray(R.array.wizard_transmutation_features);
            case Wizard.Archetype.BLADESINGER -> resources.getStringArray(R.array.wizard_blade_features);
            default -> fallback;
        };
    }

    private static String[] getBarbarianFeatures(
        final int archetypeCode,
        final Resources resources,
        final String[] fallback
    ) {
        return switch (archetypeCode) {
            case Barbarian.Archetype.BERSERKER -> resources.getStringArray(R.array.barbarian_berserker_features);
            case Barbarian.Archetype.TOTEM_WARRIOR -> resources.getStringArray(R.array.barbarian_totem_features);
            case Barbarian.Archetype.BATTLERAGER -> resources.getStringArray(R.array.barbarian_battlerager_features);
            default -> fallback;
        };
    }

    private static String[] getBardFeatures(
        final int archetypeCode,
        final Resources resources,
        final String[] fallback
    ) {
        return switch (archetypeCode) {
            case Bard.Archetype.LORE -> resources.getStringArray(R.array.bard_lore_features);
            case Bard.Archetype.VALOR -> resources.getStringArray(R.array.bard_valor_features);
            default -> fallback;
        };
    }

    private static String[] getDruidFeatures(
        final int archetypeCode,
        final Resources resources,
        final String[] fallback
    ) {
        return switch (archetypeCode) {
            case Druid.Archetype.LAND -> resources.getStringArray(R.array.druid_land_features);
            case Druid.Archetype.MOON -> resources.getStringArray(R.array.druid_moon_features);
            default -> fallback;
        };
    }

    private static String[] getMonkFeatures(
        final int archetypeCode,
        final Resources resources,
        final String[] fallback
    ) {
        return switch (archetypeCode) {
            case Monk.Archetype.OPEN_HAND -> resources.getStringArray(R.array.monk_hand_features);
            case Monk.Archetype.SHADOW -> resources.getStringArray(R.array.monk_shadow_features);
            case Monk.Archetype.ELEMENTS -> resources.getStringArray(R.array.monk_elements_features);
            case Monk.Archetype.LONG_DEATH -> resources.getStringArray(R.array.monk_death_features);
            case Monk.Archetype.SUN_SOUL -> resources.getStringArray(R.array.monk_light_features);
            default -> fallback;
        };
    }

    private static String[] getPaladinFeatures(
        final int archetypeCode,
        final Resources resources,
        final String[] fallback
    ) {
        return switch (archetypeCode) {
            case Paladin.Archetype.DEVOTION -> resources.getStringArray(R.array.paladin_devotion_features);
            case Paladin.Archetype.ANCIENTS -> resources.getStringArray(R.array.paladin_ancients_features);
            case Paladin.Archetype.VENGEANCE -> resources.getStringArray(R.array.paladin_vengeance_features);
            case Paladin.Archetype.OATHBREAKER -> resources.getStringArray(R.array.paladin_oathbreaker_features);
            case Paladin.Archetype.CROWN -> resources.getStringArray(R.array.paladin_crown_features);
            default -> fallback;
        };
    }

    private static String[] getRangerFeatures(
        final int archetypeCode,
        final Resources resources,
        final String[] fallback
    ) {
        return switch (archetypeCode) {
            case Ranger.Archetype.HUNTER -> resources.getStringArray(R.array.ranger_hunter_features);
            case Ranger.Archetype.BEAST_MASTER -> resources.getStringArray(R.array.ranger_beastmaster_features);
            default -> fallback;
        };
    }

    private static String[] getSorcererFeatures(
        final int archetypeCode,
        final Resources resources,
        final String[] fallback
    ) {
        return switch (archetypeCode) {
            case Sorcerer.Archetype.DRACONIC -> resources.getStringArray(R.array.sorcerer_draconic_features);
            case Sorcerer.Archetype.WILD_MAGIC -> resources.getStringArray(R.array.sorcerer_wild_features);
            case Sorcerer.Archetype.STORM -> resources.getStringArray(R.array.sorcerer_storm_features);
            default -> fallback;
        };
    }

    private static String[] getWarlockFeatures(
        final int archetypeCode,
        final Resources resources,
        final String[] fallback
    ) {
        return switch (archetypeCode) {
            case Warlock.Archetype.ARCHFEY -> resources.getStringArray(R.array.warlock_archfey_features);
            case Warlock.Archetype.FIEND -> resources.getStringArray(R.array.warlock_fiend_features);
            case Warlock.Archetype.GREAT_OLD_ONE -> resources.getStringArray(R.array.warlock_oldone_features);
            case Warlock.Archetype.UNDEAD -> resources.getStringArray(R.array.warlock_undead_features);
            default -> fallback;
        };
    }
}
