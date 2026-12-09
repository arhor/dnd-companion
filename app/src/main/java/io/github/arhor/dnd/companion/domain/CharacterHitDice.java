package io.github.arhor.dnd.companion.domain;

import android.annotation.SuppressLint;

import androidx.room.RoomDatabase;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class CharacterHitDice {
    List<HitDie> hitDice;
    boolean saveData;
    char separator = 8864;

    public static class HitDie {
        int number;
        int remaining;
        int size;

        public HitDie(final int number, final int size) {
            this.number = number;
            this.size = size;
            this.remaining = number;
        }

        public HitDie(final List<String> rawValues) {
            if (rawValues.size() == 3) {
                this.number = safeParseInt(rawValues.get(0));
                this.size = safeParseInt(rawValues.get(1));
                this.remaining = safeParseInt(rawValues.get(2));
            }
        }

        public String print(final char delimiter) {
            return Integer.toString(number) + delimiter + size + delimiter + remaining;
        }
    }

    public CharacterHitDice() {
        this.hitDice = new ArrayList<>(Collections.singletonList(new HitDie(1, 8)));
        this.saveData = true;
    }

    public CharacterHitDice(final int dieSize) {
        this.hitDice = new ArrayList<>(Collections.singletonList(new HitDie(1, dieSize)));
        this.saveData = true;
    }

    public CharacterHitDice(final String serializedHitDice) {
        if (serializedHitDice != null) {
            final List<String> hitDiceParts = Arrays.asList(serializedHitDice.split(String.valueOf(separator)));
            if (!hitDiceParts.isEmpty()) {
                hitDice = new ArrayList<>();
                final int diceCount = safeParseInt(hitDiceParts.get(0));
                for (int i = 0; i < diceCount; i++) {
                    final int fromIndex = i * 3;
                    final int untilIndex = fromIndex + 4;

                    if (hitDiceParts.size() >= untilIndex) {
                        hitDice.add(new HitDie(hitDiceParts.subList(fromIndex + 1, untilIndex)));
                    }
                }
                saveData = false;
                return;
            }
        }
        this.hitDice = new ArrayList<>(Collections.singletonList(new HitDie(1, 8)));
        this.saveData = true;
    }

    public void addDie(final int count, final int sides) {
        this.hitDice.add(new HitDie(count, sides));
        this.saveData = true;
    }

    public void removeDie(final int dieIndex) {
        if (dieIndex < 0 || dieIndex >= hitDice.size()) {
            return;
        }
        hitDice.remove(dieIndex);
        saveData = true;
    }

    public void setDie(final int dieIndex, final int number, final int size, final int remaining) {
        if (dieIndex < 0 || dieIndex >= hitDice.size()) {
            return;
        }
        final HitDie die = hitDice.get(dieIndex);
        if (die != null) {
            die.number = number;
            die.size = size;
            die.remaining = remaining;
            saveData = true;
        }
    }

    public void addNumberByValue(final int dieSize) {
        for (int i = 0; i < hitDice.size(); i++) {
            final HitDie die = hitDice.get(i);
            if (die != null && die.size == dieSize) {
                die.number++;
                die.remaining++;
                saveData = true;
                return;
            }
        }
        if (hitDice.size() == 4) {
            return;
        }
        hitDice.add(new HitDie(1, dieSize));
        saveData = true;
    }

    public int getNumber(final int dieIndex) {
        if (dieIndex < 0 || dieIndex >= hitDice.size()) {
            return 0;
        }
        final HitDie die = hitDice.get(dieIndex);
        return die != null ? die.number : 0;
    }

    public int getSize(final int dieIndex) {
        if (dieIndex < 0 || dieIndex >= hitDice.size()) {
            return 0;
        }
        final HitDie die = hitDice.get(dieIndex);
        return die != null ? die.size : 0;
    }

    public int getRemaining(final int dieIndex) {
        if (dieIndex < 0 || dieIndex >= hitDice.size()) {
            return 0;
        }
        final HitDie die = hitDice.get(dieIndex);
        return die != null ? die.remaining : 0;
    }

    public void setRemaining(final int dieIndex, final int remaining) {
        if (dieIndex < 0 || dieIndex >= hitDice.size()) {
            return;
        }
        final HitDie die = hitDice.get(dieIndex);
        if (die != null) {
            die.remaining = remaining;
            saveData = true;
        }
    }

    public int[] getAllNumbers() {
        int[] result = new int[4];
        for (int i = 0; i < hitDice.size(); i++) {
            final HitDie die = hitDice.get(i);
            if (die != null) {
                result[i] = die.number;
            }
        }
        return result;
    }

    public int[] getAllSizes() {
        final int[] result = new int[4];
        for (int i = 0; i < hitDice.size(); i++) {
            final HitDie die = hitDice.get(i);
            if (die != null) {
                result[i] = die.size;
            }
        }
        return result;
    }

    public int[] getAllRemaining() {
        final int[] result = new int[4];
        for (int i = 0; i < hitDice.size(); i++) {
            final HitDie die = hitDice.get(i);
            if (die != null) {
                result[i] = die.remaining;
            }
        }
        return result;
    }

    public int count() {
        return hitDice.size();
    }

    @SuppressLint("RestrictedApi")
    public List<Integer> descendingDiceSize() {
        final ArrayList<Integer> result = new ArrayList<>();
        final int totalCount = count();

        int maxLimit = RoomDatabase.MAX_BIND_PARAMETER_CNT;
        int processedCount = 0;
        int candidateIndex = 0;
        while (processedCount < totalCount) {
            int maxValidSize = -999;
            for (int i = 0; i < totalCount; i++) {
                int size = getSize(i);
                if (size > maxValidSize && size < maxLimit) {
                    candidateIndex = i;
                    maxValidSize = size;
                }
            }
            result.add(candidateIndex);
            processedCount++;
            maxLimit = maxValidSize;
        }
        return result;
    }

    public void restoreHitDice(final int amount) {
        final int totalCount = count();
        if (totalCount < 1) {
            return;
        }

        int amountLeft = amount;
        if (totalCount == 1) {
            int number = getNumber(0);
            int remaining = getRemaining(0) + amountLeft;
            if (remaining <= number) {
                number = remaining;
            }
            setRemaining(0, number);
            return;
        }

        final List<Integer> sortedDiceIndices = descendingDiceSize();
        for (int i = 0; i < totalCount && amountLeft > 0; i++) {
            final int dieIndex = sortedDiceIndices.get(i);
            final int number = getNumber(dieIndex);
            final int oldRemaining = getRemaining(dieIndex);
            final int newRemaining = oldRemaining + amountLeft;
            if (newRemaining <= number) {
                setRemaining(dieIndex, newRemaining);
                amountLeft = 0;
            } else if (oldRemaining < number) {
                setRemaining(dieIndex, number);
                amountLeft -= number - oldRemaining;
            }
        }
    }

    public String print(final boolean clearSave) {
        if (clearSave) {
            saveData = false;
        }
        final int dieSize = hitDice.size();
        final StringBuilder result = new StringBuilder(Integer.toString(dieSize));
        for (int i = 0; i < dieSize; i++) {
            final HitDie die = hitDice.get(i);
            if (die != null) {
                result.append(separator).append(die.print(separator));
            }
        }
        return result.toString();
    }

    public static int safeParseInt(final String value) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException unused) {
            return 0;
        }
    }
}
