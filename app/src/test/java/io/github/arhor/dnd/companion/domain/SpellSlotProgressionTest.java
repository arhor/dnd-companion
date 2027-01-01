package io.github.arhor.dnd.companion.domain;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class SpellSlotProgressionTest {
    @Test
    public void preservesTheLegacyFullCasterProgression() {
        final int[][] table = SpellSlotProgression.createTable();

        assertEquals(3, table[0][0]);
        assertEquals(4, table[0][8]);
        assertEquals(5, table[0][9]);

        assertEquals(2, table[1][0]);
        assertEquals(3, table[1][1]);
        assertEquals(4, table[1][2]);

        assertEquals(0, table[2][1]);
        assertEquals(2, table[2][2]);
        assertEquals(3, table[2][3]);

        assertEquals(0, table[4][5]);
        assertEquals(1, table[4][6]);
        assertEquals(2, table[4][7]);
        assertEquals(3, table[4][8]);

        assertEquals(1, table[5][8]);
        assertEquals(2, table[5][9]);
        assertEquals(2, table[5][16]);
        assertEquals(3, table[5][17]);
        assertEquals(0, table[6][9]);
        assertEquals(1, table[6][10]);
        assertEquals(1, table[6][17]);
        assertEquals(2, table[6][18]);
        assertEquals(1, table[7][12]);
        assertEquals(1, table[7][18]);
        assertEquals(2, table[7][19]);
        assertEquals(1, table[8][14]);
        assertEquals(1, table[9][16]);
    }

    @Test
    public void createsIndependentTables() {
        final int[][] first = SpellSlotProgression.createTable();
        final int[][] second = SpellSlotProgression.createTable();

        first[0][0] = 99;
        assertArrayEquals(new int[]{3, 3, 3, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5}, second[0]);
    }
}
