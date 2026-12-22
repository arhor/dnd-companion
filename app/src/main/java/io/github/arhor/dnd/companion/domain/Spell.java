package io.github.arhor.dnd.companion.domain;

import java.util.List;
import java.util.StringJoiner;

public class Spell {
    public String casting_time;
    public int color;
    public String duration;
    public int level;
    public String name;
    public boolean prepared;
    public String range;
    public String save;
    public String text;

    public Spell() {
        this.name = "";
        this.range = "";
        this.casting_time = "";
        this.save = "";
        this.duration = "";
        this.text = "";
        this.prepared = true;
        this.level = 0;
        this.color = 0;
    }

    public Spell(int level, String name) {
        this.name = name;
        this.range = "";
        this.casting_time = "";
        this.save = "";
        this.duration = "";
        this.text = "";
        this.prepared = true;
        this.level = level;
        this.color = 0;
    }

    public Spell(List<String> rawData) {
        if (rawData.size() != 9) {
            return;
        }
        this.level = CharacterSpells.safeParseInt(rawData.get(0));
        this.name = rawData.get(1);
        this.range = rawData.get(2);
        this.casting_time = rawData.get(3);
        this.save = rawData.get(4);
        this.duration = rawData.get(5);
        this.text = rawData.get(6);
        this.prepared = CharacterSpells.fullParseBoolean(rawData.get(7));
        this.color = CharacterSpells.safeParseInt(rawData.get(8));
    }

    public String print(char delimiter) {
        return new StringJoiner(String.valueOf(delimiter))
            .add(Integer.toString(level))
            .add(name)
            .add(range)
            .add(casting_time)
            .add(save)
            .add(duration)
            .add(text)
            .add(String.valueOf(prepared))
            .add(String.valueOf(color))
            .toString();
    }
}
