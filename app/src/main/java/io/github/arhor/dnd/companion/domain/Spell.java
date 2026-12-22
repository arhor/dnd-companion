package io.github.arhor.dnd.companion.domain;

import java.util.List;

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

    public Spell(int i, String str) {
        this.name = str;
        this.range = "";
        this.casting_time = "";
        this.save = "";
        this.duration = "";
        this.text = "";
        this.prepared = true;
        this.level = i;
        this.color = 0;
    }

    public Spell(List<String> list) {
        if (list.size() != 9) {
            return;
        }
        this.level = CharacterSpells.safeParseInt(list.get(0));
        this.name = list.get(1);
        this.range = list.get(2);
        this.casting_time = list.get(3);
        this.save = list.get(4);
        this.duration = list.get(5);
        this.text = list.get(6);
        this.prepared = CharacterSpells.fullParseBoolean(list.get(7));
        this.color = CharacterSpells.safeParseInt(list.get(8));
    }

    public String print(char c) {
        return Integer.toString(this.level) + c + this.name + c + this.range + c + this.casting_time + c + this.save + c + this.duration + c + this.text + c + this.prepared + c + this.color;
    }
}
