package io.github.arhor.dnd.companion.domain;

import static java.util.stream.Collectors.joining;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class CharacterFeats {

    private static final Pattern PATTERN = Pattern.compile("\\s*,\\s*");

    List<Integer> feats;
    String separator;

    public CharacterFeats() {
        this.separator = ",";
        this.feats = new ArrayList<>();
    }

    public CharacterFeats(final String input) {
        this.separator = ",";
        this.feats = new ArrayList<>();

        if (input != null) {
            for (String elem : PATTERN.split(input)) {
                try {
                    int featCode = Integer.parseInt(elem);
                    if (featCode >= 0) {
                        this.feats.add(featCode);
                    }
                } catch (NumberFormatException ignored) {
                    // no-op
                }
            }
        }
    }

    public void add(int i) {
        this.feats.add(i);
    }

    public int get(final int featIdx) {
        int result = -1;
        if (featIdx >= 0 && featIdx < feats.size()) {

            Integer value = feats.get(featIdx);
            if (value != null) {
                result = value;
            }
        }
        return result;
    }

    public boolean contains(int featIdx) {
        return feats.contains(featIdx);
    }

    public int size() {
        return this.feats.size();
    }

    public List<Integer> getFeats() {
        return this.feats;
    }

    public String print(final boolean clearSave) {
        if (clearSave) {
        }
        return feats.stream()
            .map(String::valueOf)
            .collect(joining(separator));
    }
}
