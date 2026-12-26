package io.github.arhor.dnd.companion.ui;

import android.content.res.Resources;
import android.util.Log;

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

@SuppressWarnings("RedundantLabeledSwitchRuleCodeBlock")
public final class CharacterLevelUpHandler {
    private static final String TAG = "CharacterLevelUpHandler";

    private static final int FEAT_MARTIAL_ADEPT_CODE = 22;
    private static final int RESOURCE_SUPERIORITY_DICE = 7;
    private static final int LEVEL_7_BATTLE_MASTER_SUPERIORITY_DICE_BASE = 5;
    private static final int LEVEL_7_BATTLE_MASTER_SUPERIORITY_DICE_WITH_MARTIAL_ADEPT = 6;

    private CharacterLevelUpHandler() {}

    public static void handleCharacterLevelUp(
        final MainActivity activity,
        final int classCode,
        final int archetypeCode,
        final int classLevel
    ) {
        boolean levelUpSucceeded;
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
                if (classCode == Warlock.CODE) {
                    stringArray = resources.getStringArray(R.array.warlock_features_array);
                    archetypeFeatures = getWarlockFeatures(archetypeCode, resources, archetypeFeatures);
                }
                if (archetypeCode < 0) {
                    archetypeFeatures = null;
                }
                levelUpSucceeded = true;
                if (levelUpSucceeded) {
                    String levelString = activity.allData.classTracker.getLevelString(resources.getStringArray(R.array.class_names_array));
                    if (classCode != Wizard.CODE) {
                        i4 = 4;
                    } else if (classCode == Fighter.CODE || classCode == Paladin.CODE || classCode == Ranger.CODE) {
                        i4 = 6;
                    } else {
                        i4 = classCode == Barbarian.CODE ? 7 : 5;
                    }
                    if (classCode == Sorcerer.CODE && archetypeCode == Sorcerer.Archetype.DRACONIC) {
                        i4++;
                    }
                    if (activity.allData.raceCode == 0 && activity.allData.subraceCode == 0) {
                        i4++;
                    }
                    if (activity.allData.featCode.contains(39)) {
                        i4 += 2;
                    }
                    if (stringArray != null || stringArray.length < classLevel) {
                        str = "";
                    } else {
                        int i14 = classLevel - 1;
                        if (!stringArray[i14].isEmpty()) {
                            str = stringArray[i14];
                        } else {
                            str = "";
                        }
                    }
                    if (archetypeFeatures != null && archetypeFeatures.length >= classLevel) {
                        i13 = classLevel - 1;
                        if (!archetypeFeatures[i13].isEmpty()) {
                            str = str + archetypeFeatures[i13];
                        }
                    }
                    activity.setCasterLevel();
                    if (classLevel == 1) {
                        if (classCode == Cleric.CODE || classCode == Fighter.CODE) {
                            activity.characterMulticlassProficiencies(classCode);
                            activity.characterWizardStartingFeatureSelections(classCode);
                        }
                        if (classCode == Rogue.CODE) {
                            activity.characterMulticlassProficiencies(classCode);
                            FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
                            CreationWizardSkillsDialog creationWizardSkillsDialog = new CreationWizardSkillsDialog();
                            creationWizardSkillsDialog.bonus = 1;
                            creationWizardSkillsDialog.exitCode = 5;
                            creationWizardSkillsDialog.show(supportFragmentManager, "fragment_edit_name");
                        } else if (classCode == Barbarian.CODE) {
                            activity.characterMulticlassProficiencies(classCode);
                            if (activity.allData.classTracker.getClassLevel(Monk.CODE) > 0) {
                                str = str + resources.getString(R.string.feature_unarmored_defense_barbarian);
                            }
                        } else if (classCode == Bard.CODE) {
                            io.github.arhor.dnd.companion.domain.Character characterVar = activity.allData;
                            characterVar.setOffenseResourceWithRemaining(2, 2, characterVar.abilityScores.getMod(5));
                            activity.allData.setResourceExtra(2, 6);
                            activity.characterMulticlassProficiencies(classCode);
                            FragmentManager supportFragmentManager2 = activity.getSupportFragmentManager();
                            CreationWizardSkillsDialog creationWizardSkillsDialog2 = new CreationWizardSkillsDialog();
                            creationWizardSkillsDialog2.bonus = 1;
                            creationWizardSkillsDialog2.exitCode = 4;
                            creationWizardSkillsDialog2.show(supportFragmentManager2, "fragment_edit_name");
                        } else if (classCode == Druid.CODE) {
                            activity.characterMulticlassProficiencies(classCode);
                        } else if (classCode == Monk.CODE) {
                            activity.characterMulticlassProficiencies(classCode);
                            if (activity.allData.classTracker.getClassLevel(Barbarian.CODE) > 0) {
                                str = str + resources.getString(R.string.feature_unarmored_defense_monk);
                            }
                        } else if (classCode == Paladin.CODE) {
                            activity.allData.setOffenseResourceWithRemaining(2, 9, 5);
                            activity.characterMulticlassProficiencies(classCode);
                        } else if (classCode == Ranger.CODE) {
                            activity.characterMulticlassProficiencies(classCode);
                            FragmentManager supportFragmentManager3 = activity.getSupportFragmentManager();
                            CreationWizardSkillsDialog creationWizardSkillsDialog3 = new CreationWizardSkillsDialog();
                            creationWizardSkillsDialog3.bonus = 1;
                            creationWizardSkillsDialog3.exitCode = 6;
                            creationWizardSkillsDialog3.show(supportFragmentManager3, "fragment_edit_name");
                        } else if (classCode == Sorcerer.CODE) {
                            activity.characterWizardStartingFeatureSelections(classCode);
                        } else if (classCode == Warlock.CODE) {
                            activity.characterMulticlassProficiencies(classCode);
                            activity.characterWizardStartingFeatureSelections(classCode);
                        }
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
                            activity.characterWarlockInvocation(classLevel);
                        }
                    } else if (classLevel == 3) {
                        if (classCode == Cleric.CODE || archetypeCode < 0 || archetypeCode > 7) {
                            if (classCode >= Fighter.CODE || classCode > Ranger.CODE || classCode == Wizard.CODE) {
                                i9 = Druid.CODE;
                            } else {
                                i9 = Druid.CODE;
                                if (classCode != Druid.CODE) {
                                    FragmentManager supportFragmentManager6 = activity.getSupportFragmentManager();
                                    CreationWizardArchetypeDialog creationWizardArchetypeDialog2 = new CreationWizardArchetypeDialog();
                                    creationWizardArchetypeDialog2.class_code = classCode;
                                    creationWizardArchetypeDialog2.show(supportFragmentManager6, "fragment_edit_name");
                                }
                            }
                            if ((classCode != i9 && archetypeCode == 0) || classCode == Warlock.CODE) {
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
                            activity.addArchetypeSpellsToSpellbook(classCode, archetypeCode, 2);
                        }
                    } else if (classLevel == 5) {
                        if (classCode != Cleric.CODE && archetypeCode >= 0 && archetypeCode <= 7) {
                            activity.addArchetypeSpellsToSpellbook(classCode, archetypeCode, 3);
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
                                str = str + resources.getString(R.string.feature_extra_attack);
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
                                str = str + resources.getString(R.string.feature_extra_attack);
                            }
                        } else if (classCode == Bard.CODE) {
                            activity.allData.setResourceExtra(2, 8);
                        } else if (classCode == Druid.CODE) {
                            feature3 = activity.allData.classTracker.getFeature(classCode, 0, 0);
                            if (feature3 >= 0 && feature3 < 8) {
                                activity.addArchetypeSpellsToSpellbook(classCode, feature3, 3);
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
                                str = str + resources.getString(R.string.feature_extra_attack);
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
                                str = str + resources.getString(R.string.feature_extra_attack);
                            }
                            if (archetypeCode >= Paladin.Archetype.DEVOTION && archetypeCode <= Paladin.Archetype.OATHBREAKER) {
                                activity.addArchetypeSpellsToSpellbook(classCode, archetypeCode, 2);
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
                                str = str + resources.getString(R.string.feature_extra_attack);
                            }
                        } else if (classCode == Warlock.CODE) {
                            activity.characterWarlockInvocation(classLevel);
                        }
                    } else if (classLevel == 6) {
                        if (classCode == Cleric.CODE) {
                            activity.allData.setResourceValue(3, 2);
                        } else if (classCode == Fighter.CODE) {
                            activity.characterStatIncrease();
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
                                str = str + resources.getString(R.string.feature_extra_attack);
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
                                str = str + resources.getString(R.string.feature_extra_attack);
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
                            activity.addArchetypeSpellsToSpellbook(classCode, archetypeCode, 4);
                        } else if (classCode == Fighter.CODE) {
                            if (archetypeCode == Fighter.Archetype.CHAMPION) {
                                for (i8 = 0; i8 < 4; i8++) {
                                    activity.allData.skillInfo.setHalf(i8, true);
                                    activity.allData.skillInfo.setRoundUp(i8, true);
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
                                    activity.levelingChoiceSkillsDialog(1);
                                }
                                activity.allData.skillInfo.setDouble(17, true);
                            }
                        } else if (classCode == Druid.CODE) {
                            feature2 = activity.allData.classTracker.getFeature(classCode, 0, 0);
                            if (feature2 >= 0 && feature2 < 8) {
                                activity.addArchetypeSpellsToSpellbook(classCode, feature2, 4);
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
                            activity.characterWarlockInvocation(classLevel);
                        }
                    } else if (classLevel == 9) {
                        if (classCode != Cleric.CODE && archetypeCode >= 0 && archetypeCode <= 7) {
                            activity.addArchetypeSpellsToSpellbook(classCode, archetypeCode, 5);
                        } else if (classCode == Fighter.CODE) {
                            activity.allData.setOffenseResourceWithRemaining(2, 6, 1);
                        } else if (classCode == Druid.CODE) {
                            feature = activity.allData.classTracker.getFeature(classCode, 0, 0);
                            if (feature >= 0 && feature < 8) {
                                activity.addArchetypeSpellsToSpellbook(classCode, feature, 5);
                            }
                        } else if (classCode == Paladin.CODE) {
                            if (archetypeCode >= Paladin.Archetype.DEVOTION && archetypeCode <= Paladin.Archetype.OATHBREAKER) {
                                activity.addArchetypeSpellsToSpellbook(classCode, archetypeCode, 3);
                            }
                        } else if (classCode == Warlock.CODE) {
                            activity.characterWarlockInvocation(classLevel);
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
                            activity.characterStatIncrease();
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
                        if (classCode == Warlock.CODE) {
                            activity.characterWarlockInvocation(classLevel);
                        } else {
                            activity.characterStatIncrease();
                        }
                    } else if (classLevel == 13) {
                        if (classCode == Fighter.CODE) {
                            activity.allData.setResourceValue(6, 2);
                        } else if (classCode == Paladin.CODE && archetypeCode >= Paladin.Archetype.DEVOTION && archetypeCode <= Paladin.Archetype.OATHBREAKER) {
                            activity.addArchetypeSpellsToSpellbook(classCode, archetypeCode, 4);
                        }
                    } else if (classLevel == 14) {
                        if (classCode == Fighter.CODE) {
                            activity.characterStatIncrease();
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
                            for (i6 = 0; i6 < 6; i6++) {
                                activity.allData.abilityScores.setSave(i6, true);
                            }
                        } else if (classCode == Paladin.CODE) {
                            io.github.arhor.dnd.companion.domain.Character characterVar2 = activity.allData;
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
                            activity.characterWarlockInvocation(classLevel);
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
                                activity.addArchetypeSpellsToSpellbook(classCode, archetypeCode, 5);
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
                            activity.characterWarlockInvocation(classLevel);
                        }
                    } else if (classLevel == 20) {
                        if (classCode == Barbarian.CODE) {
                            activity.allData.abilityScores.setScore(0, activity.allData.abilityScores.getScore(0) + 4);
                            activity.allData.abilityScores.setScore(2, activity.allData.abilityScores.getScore(2) + 4);
                        }
                    } else if (classLevel != 4) {
                        activity.characterStatIncrease();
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
                        if (classLevel >= 17) {
                            i12 = 6;
                        } else if (classLevel >= 12) {
                            i12 = 5;
                        } else if (classLevel >= 6) {
                            i12 = 4;
                        } else if (classLevel >= 3) {
                            i12 = 3;
                        } else {
                            i12 = 2;
                        }
                        activity.allData.setOffenseResourceWithRemaining(2, 1, i12);
                        str4 = "Rage: " + i12;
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
                            for (i11 = 0; i11 < activity.allData.weaponList.weaponCount; i11++) {
                                if (activity.allData.weaponList.getWeaponName(i11).toLowerCase().contains("unarmed")) {
                                    activity.allData.weaponList.setWeaponDieSize(i11, i10);
                                } else if ((!activity.allData.weaponList.getWeaponName(i11).toLowerCase().contains("shortsword") || activity.allData.weaponList.getWeaponName(i11).toLowerCase().contains("handaxe") || activity.allData.weaponList.getWeaponName(i11).toLowerCase().contains("javelin") || activity.allData.weaponList.getWeaponName(i11).toLowerCase().contains("light hammer") || activity.allData.weaponList.getWeaponName(i11).toLowerCase().contains("mace") || activity.allData.weaponList.getWeaponName(i11).toLowerCase().contains("quarterstaff") || activity.allData.weaponList.getWeaponName(i11).toLowerCase().contains("sickle") || activity.allData.weaponList.getWeaponName(i11).toLowerCase().contains("spear")) && activity.allData.weaponList.getWeaponDieSize(i11) < i10) {
                                    activity.allData.weaponList.setWeaponDieSize(i11, i10);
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
                        activity.characterDragonbornUpdate();
                    }
                    activity.allData.maxHealth += i4 + activity.allData.abilityScores.getMod(2);
                    io.github.arhor.dnd.companion.domain.Character characterVar3 = activity.allData;
                    characterVar3.currentHealth = characterVar3.maxHealth;
                    activity.allData.noteList.appendNote(0, str);
                    activity.allData.noteList.setNote(7, levelString);
                    activity.allData.noteList.setNote(16, levelString);
                    activity.allData.saveToDB |= 66;
                    if (classCode == Warlock.CODE && classLevel != 1 && classLevel != 2 && classLevel != 3 && classLevel != 5 && classLevel != 7 && classLevel != 9 && classLevel != 12 && classLevel != 15 && classLevel != 18) {
                        activity.characterWarlockReplaceInvocation(classLevel);
                    }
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
            String characterLevelSummary =
                activity
                    .allData
                    .classTracker
                    .getLevelString(resources.getStringArray(R.array.class_names_array));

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
            activity.setCasterLevel();

            if (classLevel == 1) {
                onLevel1(activity, classCode, levelUpNotes, resources);
            } else if (classLevel == 2) {
                onLevel2(activity, classCode);
            } else if (classLevel == 3) {
                onLevel3(activity, classCode, classLevel);
            } else if (classLevel == 5) {
                onLevel5(activity, classCode, archetypeCode, classLevel, levelUpNotes, resources);
            } else if (classLevel == 6) {
                onLevel6(activity, classCode, archetypeCode, classLevel, levelUpNotes, resources);
            } else if (classLevel == 7) {
                onLevel7(activity, classCode, archetypeCode, classLevel);
            } else if (classLevel == 9) {
                onLevel9(activity, classCode, archetypeCode, classLevel);
            } else if (classLevel == 10) {
                if (classCode == Fighter.CODE) {
                    if (archetypeCode == Fighter.Archetype.CHAMPION) {
                        FragmentManager supportFragmentManager116 = activity.getSupportFragmentManager();
                        CreationWizardFighterStyleDialog creationWizardFighterStyleDialog3 = new CreationWizardFighterStyleDialog();
                        creationWizardFighterStyleDialog3.class_code = Fighter.CODE;
                        creationWizardFighterStyleDialog3.continue_wizard = false;
                        creationWizardFighterStyleDialog3.show(supportFragmentManager116, "fragment_edit_name");
                    } else if (archetypeCode == Fighter.Archetype.BATTLE_MASTER) {
                        activity.allData.setResourceExtra(7, 10);
                        FragmentManager supportFragmentManager117 = activity.getSupportFragmentManager();
                        CreationWizardFighterManeuversDialog creationWizardFighterManeuversDialog6 = new CreationWizardFighterManeuversDialog();
                        creationWizardFighterManeuversDialog6.setStartingVariables(classLevel, 0);
                        creationWizardFighterManeuversDialog6.show(supportFragmentManager117, "fragment_edit_name");
                    }
                } else if (classCode == Rogue.CODE) {
                    activity.characterStatIncrease();
                } else if (classCode == Wizard.CODE) {
                    if (archetypeCode == Wizard.Archetype.TRANSMUTATION) {
                        if (activity.allData.spellList.getSlotsUsed(4) > 24) {
                            activity.allData.spellList.removeSpell(4, activity.allData.spellList.getSlotsUsed(4) - 1);
                        }
                        activity.allData.spellList.addSpell(4, "Polymorph");
                    }
                } else if (classCode == Bard.CODE) {
                    activity.allData.setResourceExtra(2, 10);
                    FragmentManager supportFragmentManager118 = activity.getSupportFragmentManager();
                    CreationWizardRogueExpertiseDialog creationWizardRogueExpertiseDialog4 = new CreationWizardRogueExpertiseDialog();
                    creationWizardRogueExpertiseDialog4.classNum = 5;
                    creationWizardRogueExpertiseDialog4.continue_wizard = false;
                    creationWizardRogueExpertiseDialog4.show(supportFragmentManager118, "fragment_edit_name");
                } else if (classCode == Monk.CODE) {
                    activity.allData.speedMiscMod += 5;
                    activity.allData.saveToDB |= 32;
                } else if (classCode == Sorcerer.CODE) {
                    FragmentManager supportFragmentManager119 = activity.getSupportFragmentManager();
                    CreationWizardSorcererMetamagicDialog creationWizardSorcererMetamagicDialog12 = new CreationWizardSorcererMetamagicDialog();
                    creationWizardSorcererMetamagicDialog12.setLevel(classLevel);
                    creationWizardSorcererMetamagicDialog12.show(supportFragmentManager119, "fragment_edit_name");
                }
            } else if (classLevel == 11) {
                if (classCode == Monk.CODE) {
                    if (archetypeCode == Monk.Archetype.ELEMENTS) {
                        FragmentManager supportFragmentManager120 = activity.getSupportFragmentManager();
                        CreationWizardMonkDisciplinesDialog creationWizardMonkDisciplinesDialog5 = new CreationWizardMonkDisciplinesDialog();
                        creationWizardMonkDisciplinesDialog5.setLevel(classLevel);
                        creationWizardMonkDisciplinesDialog5.show(supportFragmentManager120, "fragment_edit_name");
                    }
                } else if (classCode == Ranger.CODE) {
                    FragmentManager supportFragmentManager121 = activity.getSupportFragmentManager();
                    CreationWizardLevelingChoicesDialog creationWizardLevelingChoicesDialog10 = new CreationWizardLevelingChoicesDialog();
                    creationWizardLevelingChoicesDialog10.class_code = classCode;
                    creationWizardLevelingChoicesDialog10.level_code = classLevel;
                    creationWizardLevelingChoicesDialog10.show(supportFragmentManager121, "fragment_edit_name");
                }
            } else if (classLevel == 12) {
                if (classCode == Warlock.CODE) {
                    activity.characterWarlockInvocation(classLevel);
                } else {
                    activity.characterStatIncrease();
                }
            } else if (classLevel == 13) {
                if (classCode == Fighter.CODE) {
                    activity.allData.setResourceValue(6, 2);
                } else if (classCode == Paladin.CODE) {
                    activity.addArchetypeSpellsToSpellbook(classCode, archetypeCode, 4);
                }
            } else if (classLevel == 14) {
                if (classCode == Fighter.CODE) {
                    activity.characterStatIncrease();
                } else if (classCode == Barbarian.CODE) {
                    if (archetypeCode == Barbarian.Archetype.TOTEM_WARRIOR) {
                        FragmentManager supportFragmentManager210 = activity.getSupportFragmentManager();
                        CreationWizardLevelingChoicesDialog creationWizardLevelingChoicesDialog11 = new CreationWizardLevelingChoicesDialog();
                        creationWizardLevelingChoicesDialog11.class_code = classCode;
                        creationWizardLevelingChoicesDialog11.level_code = classLevel;
                        creationWizardLevelingChoicesDialog11.show(supportFragmentManager210, "fragment_edit_name");
                    }
                } else if (classCode == Monk.CODE) {
                    activity.allData.speedMiscMod += 5;
                    activity.allData.saveToDB |= 32;
                    for (int save = 0; save < 6; save++)
                        activity.allData.abilityScores.setSave(save, true);
                } else if (classCode == Paladin.CODE) {
                    io.github.arhor.dnd.companion.domain.Character characterVar5 = activity.allData;
                    characterVar5.setOffenseResourceWithRemaining(2, 9, characterVar5.abilityScores.getMod(5));
                }
            } else if (classLevel == 15) {
                if (classCode == Fighter.CODE) {
                    if (archetypeCode == Fighter.Archetype.BATTLE_MASTER) {
                        int superiorityDiceCount = getSuperiorityDiceCountOnLevel7(activity);

                        activity.allData.setResourceValue(RESOURCE_SUPERIORITY_DICE, superiorityDiceCount);
                        FragmentManager supportFragmentManager211 = activity.getSupportFragmentManager();
                        CreationWizardFighterManeuversDialog creationWizardFighterManeuversDialog7 = new CreationWizardFighterManeuversDialog();
                        creationWizardFighterManeuversDialog7.setStartingVariables(classLevel, 0);
                        creationWizardFighterManeuversDialog7.show(supportFragmentManager211, "fragment_edit_name");
                    }
                } else if (classCode == Rogue.CODE) {
                    activity.allData.abilityScores.setSave(4, true);
                } else if (classCode == Bard.CODE) {
                    activity.allData.setResourceExtra(2, 12);
                } else if (classCode == Ranger.CODE) {
                    if (archetypeCode == Ranger.Archetype.HUNTER) {
                        FragmentManager supportFragmentManager212 = activity.getSupportFragmentManager();
                        CreationWizardLevelingChoicesDialog creationWizardLevelingChoicesDialog12 = new CreationWizardLevelingChoicesDialog();
                        creationWizardLevelingChoicesDialog12.class_code = classCode;
                        creationWizardLevelingChoicesDialog12.level_code = classLevel;
                        creationWizardLevelingChoicesDialog12.show(supportFragmentManager212, "fragment_edit_name");
                    }
                } else if (classCode == Warlock.CODE) {
                    activity.characterWarlockInvocation(classLevel);
                }
            } else if (classLevel == 17) {
                if (classCode == Fighter.CODE) {
                    activity.allData.setResourceValue(5, 2);
                    activity.allData.setResourceValue(6, 3);
                }
                if (classCode == Monk.CODE) {
                    if (archetypeCode == Monk.Archetype.ELEMENTS) {
                        FragmentManager supportFragmentManager213 = activity.getSupportFragmentManager();
                        CreationWizardMonkDisciplinesDialog creationWizardMonkDisciplinesDialog6 = new CreationWizardMonkDisciplinesDialog();
                        creationWizardMonkDisciplinesDialog6.setLevel(classLevel);
                        creationWizardMonkDisciplinesDialog6.show(supportFragmentManager213, "fragment_edit_name");
                    }
                } else if (classCode == Paladin.CODE) {
                    if (archetypeCode >= 0) {
                        activity.addArchetypeSpellsToSpellbook(classCode, archetypeCode, 5);
                    }
                } else if (classCode == Sorcerer.CODE) {
                    FragmentManager supportFragmentManager214 = activity.getSupportFragmentManager();
                    CreationWizardSorcererMetamagicDialog creationWizardSorcererMetamagicDialog13 = new CreationWizardSorcererMetamagicDialog();
                    creationWizardSorcererMetamagicDialog13.setLevel(classLevel);
                    creationWizardSorcererMetamagicDialog13.show(supportFragmentManager214, "fragment_edit_name");
                }
            } else if (classLevel == 18) {
                if (classCode == Cleric.CODE) {
                    activity.allData.setResourceValue(3, 3);
                } else if (classCode != Fighter.CODE) {
                    if (classCode == Monk.CODE) {
                        activity.allData.speedMiscMod += 5;
                        activity.allData.saveToDB |= 32;
                    } else if (classCode == Warlock.CODE) {
                        activity.characterWarlockInvocation(classLevel);
                    }
                } else if (classCode == Monk.CODE) {
                    activity.allData.speedMiscMod += 5;
                    activity.allData.saveToDB |= 32;
                } else if (classCode == Warlock.CODE) {
                    activity.characterWarlockInvocation(classLevel);
                }
            } else if (classLevel == 20) {
                if (classCode == Barbarian.CODE) {
                    activity.allData.abilityScores.setScore(0, activity.allData.abilityScores.getScore(0) + 4);
                    activity.allData.abilityScores.setScore(2, activity.allData.abilityScores.getScore(2) + 4);
                }
            } else if (classLevel != 4) {
                activity.characterStatIncrease();
            } else {
                activity.characterStatIncrease();
            }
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
                if (classLevel >= 17) {
                    i12 = 6;
                } else if (classLevel >= 12) {
                    i12 = 5;
                } else if (classLevel >= 6) {
                    i12 = 4;
                } else if (classLevel >= 3) {
                    i12 = 3;
                } else {
                    i12 = 2;
                }
                activity.allData.setOffenseResourceWithRemaining(2, 1, i12);
                str4 = "Rage: " + i12;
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
                activity.characterDragonbornUpdate();
            }
            activity.allData.maxHealth += i4 + activity.allData.abilityScores.getMod(2);
            Character characterVar6 = activity.allData;
            characterVar6.currentHealth = characterVar6.maxHealth;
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

    private static void onLevel1(MainActivity activity, int classCode, StringBuilder levelUpNotes, Resources resources) {
        activity.characterMulticlassProficiencies(classCode);
        activity.characterWizardStartingFeatureSelections(classCode);
        if (classCode == Rogue.CODE) {
            activity.characterMulticlassProficiencies(classCode);
            FragmentManager supportFragmentManager25 = activity.getSupportFragmentManager();
            CreationWizardSkillsDialog creationWizardSkillsDialog4 = new CreationWizardSkillsDialog();
            creationWizardSkillsDialog4.bonus = 1;
            creationWizardSkillsDialog4.exitCode = 5;
            creationWizardSkillsDialog4.show(supportFragmentManager25, "fragment_edit_name");
        } else if (classCode == Barbarian.CODE) {
            activity.characterMulticlassProficiencies(classCode);
            if (activity.allData.classTracker.getClassLevel(Monk.CODE) > 0) {
                levelUpNotes.append(resources.getString(R.string.feature_unarmored_defense_barbarian));
            }
        } else if (classCode == Bard.CODE) {
            Character characterVar4 = activity.allData;
            characterVar4.setOffenseResourceWithRemaining(2, 2, characterVar4.abilityScores.getMod(5));
            activity.allData.setResourceExtra(2, 6);
            activity.characterMulticlassProficiencies(classCode);
            FragmentManager supportFragmentManager26 = activity.getSupportFragmentManager();
            CreationWizardSkillsDialog creationWizardSkillsDialog5 = new CreationWizardSkillsDialog();
            creationWizardSkillsDialog5.bonus = 1;
            creationWizardSkillsDialog5.exitCode = 4;
            creationWizardSkillsDialog5.show(supportFragmentManager26, "fragment_edit_name");
        } else if (classCode == Druid.CODE) {
            activity.characterMulticlassProficiencies(classCode);
        } else if (classCode == Monk.CODE) {
            activity.characterMulticlassProficiencies(classCode);
            if (activity.allData.classTracker.getClassLevel(Barbarian.CODE) > 0) {
                levelUpNotes.append(resources.getString(R.string.feature_unarmored_defense_monk));
            }
        } else if (classCode == Paladin.CODE) {
            activity.allData.setOffenseResourceWithRemaining(2, 9, 5);
            activity.characterMulticlassProficiencies(classCode);
        } else if (classCode == Ranger.CODE) {
            activity.characterMulticlassProficiencies(classCode);
            FragmentManager supportFragmentManager27 = activity.getSupportFragmentManager();
            CreationWizardSkillsDialog creationWizardSkillsDialog6 = new CreationWizardSkillsDialog();
            creationWizardSkillsDialog6.bonus = 1;
            creationWizardSkillsDialog6.exitCode = 6;
            creationWizardSkillsDialog6.show(supportFragmentManager27, "fragment_edit_name");
        } else if (classCode == Sorcerer.CODE) {
            activity.characterWizardStartingFeatureSelections(classCode);
        } else if (classCode == Warlock.CODE) {
            activity.characterMulticlassProficiencies(classCode);
            activity.characterWizardStartingFeatureSelections(classCode);
        }
    }

    private static void onLevel2(MainActivity activity, int classCode) {
        if (classCode == Cleric.CODE) {
            activity.allData.setOffenseResourceWithRemaining(2, 3, 1);
        } else if (classCode == Fighter.CODE) {
            activity.allData.setOffenseResourceWithRemaining(2, 5, 1);
        } else if (classCode != Wizard.CODE) {
            if (classCode == Druid.CODE) {
                activity.allData.setOffenseResourceWithRemaining(2, 4, 2);
            }
            FragmentManager supportFragmentManager28 = activity.getSupportFragmentManager();
            CreationWizardArchetypeDialog creationWizardArchetypeDialog3 = new CreationWizardArchetypeDialog();
            creationWizardArchetypeDialog3.class_code = classCode;
            creationWizardArchetypeDialog3.show(supportFragmentManager28, "fragment_edit_name");
        } else {
            if (classCode == Druid.CODE) {
                activity.allData.setOffenseResourceWithRemaining(2, 4, 2);
            }
            FragmentManager supportFragmentManager29 = activity.getSupportFragmentManager();
            CreationWizardArchetypeDialog creationWizardArchetypeDialog4 = new CreationWizardArchetypeDialog();
            creationWizardArchetypeDialog4.class_code = classCode;
            creationWizardArchetypeDialog4.show(supportFragmentManager29, "fragment_edit_name");
        }
    }

    private static void onLevel3(MainActivity activity, int classCode, int classLevel) {
        int i9;
        if (classCode == Cleric.CODE) {
            if (classCode >= Fighter.CODE) {
                i9 = Druid.CODE;
                if (classCode != i9) {
                    if (classCode == Sorcerer.CODE) {
                        FragmentManager supportFragmentManager30 = activity.getSupportFragmentManager();
                        CreationWizardSorcererMetamagicDialog creationWizardSorcererMetamagicDialog4 = new CreationWizardSorcererMetamagicDialog();
                        creationWizardSorcererMetamagicDialog4.setLevel(classLevel);
                        creationWizardSorcererMetamagicDialog4.show(supportFragmentManager30, "fragment_edit_name");
                    }
                } else if (classCode == Sorcerer.CODE) {
                    FragmentManager supportFragmentManager31 = activity.getSupportFragmentManager();
                    CreationWizardSorcererMetamagicDialog creationWizardSorcererMetamagicDialog5 = new CreationWizardSorcererMetamagicDialog();
                    creationWizardSorcererMetamagicDialog5.setLevel(classLevel);
                    creationWizardSorcererMetamagicDialog5.show(supportFragmentManager31, "fragment_edit_name");
                }
            } else {
                i9 = Druid.CODE;
                if (classCode != i9) {
                    if (classCode == Sorcerer.CODE) {
                        FragmentManager supportFragmentManager32 = activity.getSupportFragmentManager();
                        CreationWizardSorcererMetamagicDialog creationWizardSorcererMetamagicDialog6 = new CreationWizardSorcererMetamagicDialog();
                        creationWizardSorcererMetamagicDialog6.setLevel(classLevel);
                        creationWizardSorcererMetamagicDialog6.show(supportFragmentManager32, "fragment_edit_name");
                    }
                } else if (classCode == Sorcerer.CODE) {
                    FragmentManager supportFragmentManager33 = activity.getSupportFragmentManager();
                    CreationWizardSorcererMetamagicDialog creationWizardSorcererMetamagicDialog7 = new CreationWizardSorcererMetamagicDialog();
                    creationWizardSorcererMetamagicDialog7.setLevel(classLevel);
                    creationWizardSorcererMetamagicDialog7.show(supportFragmentManager33, "fragment_edit_name");
                }
            }
        } else if (classCode >= Fighter.CODE) {
            i9 = Druid.CODE;
            if (classCode != i9) {
                if (classCode == Sorcerer.CODE) {
                    FragmentManager supportFragmentManager34 = activity.getSupportFragmentManager();
                    CreationWizardSorcererMetamagicDialog creationWizardSorcererMetamagicDialog8 = new CreationWizardSorcererMetamagicDialog();
                    creationWizardSorcererMetamagicDialog8.setLevel(classLevel);
                    creationWizardSorcererMetamagicDialog8.show(supportFragmentManager34, "fragment_edit_name");
                }
            } else if (classCode == Sorcerer.CODE) {
                FragmentManager supportFragmentManager35 = activity.getSupportFragmentManager();
                CreationWizardSorcererMetamagicDialog creationWizardSorcererMetamagicDialog9 = new CreationWizardSorcererMetamagicDialog();
                creationWizardSorcererMetamagicDialog9.setLevel(classLevel);
                creationWizardSorcererMetamagicDialog9.show(supportFragmentManager35, "fragment_edit_name");
            }
        } else {
            i9 = Druid.CODE;
            if (classCode != i9) {
                if (classCode == Sorcerer.CODE) {
                    FragmentManager supportFragmentManager36 = activity.getSupportFragmentManager();
                    CreationWizardSorcererMetamagicDialog creationWizardSorcererMetamagicDialog10 = new CreationWizardSorcererMetamagicDialog();
                    creationWizardSorcererMetamagicDialog10.setLevel(classLevel);
                    creationWizardSorcererMetamagicDialog10.show(supportFragmentManager36, "fragment_edit_name");
                }
            } else if (classCode == Sorcerer.CODE) {
                FragmentManager supportFragmentManager37 = activity.getSupportFragmentManager();
                CreationWizardSorcererMetamagicDialog creationWizardSorcererMetamagicDialog11 = new CreationWizardSorcererMetamagicDialog();
                creationWizardSorcererMetamagicDialog11.setLevel(classLevel);
                creationWizardSorcererMetamagicDialog11.show(supportFragmentManager37, "fragment_edit_name");
            }
        }
    }

    private static void onLevel5(MainActivity activity, int classCode, int archetypeCode, int classLevel, StringBuilder levelUpNotes, Resources resources) {
        int feature3;
        if (classCode == Fighter.CODE) {
            if (activity.allData.classTracker.getClassLevel(Barbarian.CODE) < 5) {
                levelUpNotes.append(resources.getString(R.string.feature_extra_attack));
            }
        } else if (classCode == Barbarian.CODE) {
            activity.allData.speedMiscMod += 10;
            activity.allData.saveToDB |= 32;
            if (activity.allData.classTracker.getClassLevel(Fighter.CODE) < 5) {
                levelUpNotes.append(resources.getString(R.string.feature_extra_attack));
            }
        } else if (classCode == Bard.CODE) {
            activity.allData.setResourceExtra(2, 8);
        } else if (classCode == Druid.CODE) {
            feature3 = activity.allData.classTracker.getFeature(classCode, 0, 0);
            if (feature3 >= 0) {
                activity.addArchetypeSpellsToSpellbook(classCode, feature3, 3);
            }
        } else if (classCode == Monk.CODE) {
            if (activity.allData.classTracker.getClassLevel(Fighter.CODE) < 5) {
                levelUpNotes.append(resources.getString(R.string.feature_extra_attack));
            }
        } else if (classCode == Paladin.CODE) {
            if (activity.allData.classTracker.getClassLevel(Fighter.CODE) < 5) {
                levelUpNotes.append(resources.getString(R.string.feature_extra_attack));
            }
            if (archetypeCode >= 0) {
                activity.addArchetypeSpellsToSpellbook(classCode, archetypeCode, 2);
            }
        } else if (classCode == Ranger.CODE) {
            if (activity.allData.classTracker.getClassLevel(Fighter.CODE) < 5) {
                levelUpNotes.append(resources.getString(R.string.feature_extra_attack));
            }
        } else if (classCode == Warlock.CODE) {
            activity.characterWarlockInvocation(classLevel);
        }
    }

    private static void onLevel6(MainActivity activity, int classCode, int archetypeCode, int classLevel, StringBuilder levelUpNotes, Resources resources) {
        if (classCode == Cleric.CODE) {
            activity.allData.setResourceValue(3, 2);
        } else if (classCode == Fighter.CODE) {
            activity.characterStatIncrease();
        } else if (classCode == Rogue.CODE) {
            FragmentManager supportFragmentManager38 = activity.getSupportFragmentManager();
            CreationWizardRogueExpertiseDialog creationWizardRogueExpertiseDialog3 = new CreationWizardRogueExpertiseDialog();
            creationWizardRogueExpertiseDialog3.classNum = 2;
            creationWizardRogueExpertiseDialog3.continue_wizard = false;
            creationWizardRogueExpertiseDialog3.show(supportFragmentManager38, "fragment_edit_name");
        } else if (classCode == Wizard.CODE) {
            if (archetypeCode == Wizard.Archetype.NECROMANCY) {
                if (!activity.allData.spellList.containsSpell(3, "Animate Dead")) {
                    if (activity.allData.spellList.getSlotsUsed(3) > 24) {
                        activity.allData.spellList.removeSpell(3, activity.allData.spellList.getSlotsUsed(3) - 1);
                    }
                    activity.allData.spellList.addSpell(3, "Animate Dead");
                }
            } else if (archetypeCode == Wizard.Archetype.BLADESINGER) {
                levelUpNotes.append(resources.getString(R.string.feature_extra_attack));
            }
        } else if (classCode == Barbarian.CODE) {
            if (archetypeCode == Barbarian.Archetype.TOTEM_WARRIOR) {
                FragmentManager supportFragmentManager110 = activity.getSupportFragmentManager();
                CreationWizardLevelingChoicesDialog creationWizardLevelingChoicesDialog7 = new CreationWizardLevelingChoicesDialog();
                creationWizardLevelingChoicesDialog7.class_code = classCode;
                creationWizardLevelingChoicesDialog7.level_code = classLevel;
                creationWizardLevelingChoicesDialog7.show(supportFragmentManager110, "fragment_edit_name");
            }
        } else if (classCode == Bard.CODE) {
            if (archetypeCode == Bard.Archetype.VALOR) {
                levelUpNotes.append(resources.getString(R.string.feature_extra_attack));
            }
        } else if (classCode == Monk.CODE) {
            activity.allData.speedMiscMod += 5;
            activity.allData.saveToDB |= 32;
            if (archetypeCode == Monk.Archetype.ELEMENTS) {
                FragmentManager supportFragmentManager111 = activity.getSupportFragmentManager();
                CreationWizardMonkDisciplinesDialog creationWizardMonkDisciplinesDialog4 = new CreationWizardMonkDisciplinesDialog();
                creationWizardMonkDisciplinesDialog4.setLevel(classLevel);
                creationWizardMonkDisciplinesDialog4.show(supportFragmentManager111, "fragment_edit_name");
            }
        } else if (classCode == Paladin.CODE) {
            activity.allData.abilityScores.setAbilityToAllSaves(6);
        }
    }

    private static void onLevel7(MainActivity activity, int classCode, int archetypeCode, int classLevel) {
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

                        dialog.setStartingVariables(classLevel, 0);
                        dialog.show(activity.getSupportFragmentManager(), "fragment_edit_name");
                    }

                    case Fighter.Archetype.BANNERET -> {
                        if (activity.allData.skillInfo.getSkill(17)) {
                            activity.levelingChoiceSkillsDialog(1);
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
                    activity.addArchetypeSpellsToSpellbook(classCode, feature, 4);
                }
            }

            case Ranger.CODE -> {
                if (archetypeCode == Ranger.Archetype.HUNTER) {
                    CreationWizardLevelingChoicesDialog dialog = new CreationWizardLevelingChoicesDialog();

                    dialog.class_code = classCode;
                    dialog.level_code = classLevel;
                    dialog.show(activity.getSupportFragmentManager(), "fragment_edit_name");
                }
            }

            case Warlock.CODE -> {
                activity.characterWarlockInvocation(classLevel);
            }
        }
    }

    private static int getSuperiorityDiceCountOnLevel7(MainActivity activity) {
        return activity.allData.featCode.contains(FEAT_MARTIAL_ADEPT_CODE)
            ? LEVEL_7_BATTLE_MASTER_SUPERIORITY_DICE_WITH_MARTIAL_ADEPT
            : LEVEL_7_BATTLE_MASTER_SUPERIORITY_DICE_BASE;
    }

    private static void onLevel9(MainActivity activity, int classCode, int archetypeCode, int classLevel) {
        switch (classCode) {
            case Fighter.CODE -> {
                activity.allData.setOffenseResourceWithRemaining(2, 6, 1);
            }
            case Druid.CODE -> {
                int feature = activity.allData.classTracker.getFeature(classCode, 0, 0);
                if (feature >= 0) {
                    activity.addArchetypeSpellsToSpellbook(classCode, feature, 5);
                }
            }
            case Paladin.CODE -> {
                if (archetypeCode > -1) {
                    activity.addArchetypeSpellsToSpellbook(classCode, archetypeCode, 3);
                }
            }
            case Warlock.CODE -> {
                activity.characterWarlockInvocation(classLevel);
            }
        }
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
