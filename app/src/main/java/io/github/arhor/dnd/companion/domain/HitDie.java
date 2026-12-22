package io.github.arhor.dnd.companion.domain;

import java.util.List;

public class HitDie {
    int number;
    int remaining;
    int size;

    public HitDie(final int number, final int size) {
        this.number = number;
        this.size = size;
        this.remaining = number;
    }

    public HitDie(final List<String> rawValues) {
        if (rawValues.size() != 3) {
            return;
        }
        this.number = CharacterHitDice.safeParseInt(rawValues.get(0));
        this.size = CharacterHitDice.safeParseInt(rawValues.get(1));
        this.remaining = CharacterHitDice.safeParseInt(rawValues.get(2));
    }

    public String print(final char delimiter) {
        return Integer.toString(number) + delimiter + size + delimiter + remaining;
    }
}
