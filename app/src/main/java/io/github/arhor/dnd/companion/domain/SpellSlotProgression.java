package io.github.arhor.dnd.companion.domain;

/**
 * The built-in full-caster spell slot progression table used by the legacy sheet.
 */
public final class SpellSlotProgression {
    private SpellSlotProgression() {
    }

    public static int[][] createTable() {
        final int[][] spellsPerLevel = new int[10][20];
        for (int characterLevel = 0; characterLevel < 20; characterLevel++) {
            spellsPerLevel[0][characterLevel] = characterLevel < 3 ? 3
                : characterLevel < 9 ? 4
                : 5;

            spellsPerLevel[1][characterLevel] = characterLevel == 0 ? 2
                : characterLevel == 1 ? 3
                : 4;

            spellsPerLevel[2][characterLevel] = characterLevel < 2 ? 0
                : characterLevel == 2 ? 2
                : 3;

            spellsPerLevel[3][characterLevel] = characterLevel < 4 ? 0
                : characterLevel == 4 ? 2
                : 3;

            spellsPerLevel[4][characterLevel] = characterLevel < 6 ? 0
                : characterLevel == 6 ? 1
                : characterLevel == 7 ? 2
                : 3;

            spellsPerLevel[5][characterLevel] = characterLevel < 8 ? 0
                : characterLevel == 8 ? 1
                : characterLevel < 17 ? 2
                : 3;

            spellsPerLevel[6][characterLevel] = characterLevel < 10 ? 0
                : characterLevel < 18 ? 1
                : 2;

            spellsPerLevel[7][characterLevel] = characterLevel < 12 ? 0
                : characterLevel < 19 ? 1
                : 2;

            spellsPerLevel[8][characterLevel] = characterLevel < 14 ? 0 : 1;
            spellsPerLevel[9][characterLevel] = characterLevel < 16 ? 0 : 1;
        }
        return spellsPerLevel;
    }
}
