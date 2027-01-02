package io.github.arhor.dnd.companion.domain;

import java.util.List;

public class Resource {
    int extra;
    int id;
    String name;
    int remaining;
    int value;

    public Resource(int id, int value) {
        this.id = id;
        this.value = value;
        this.remaining = value;
        this.extra = 0;
        this.name = "";
    }

    public Resource(int id, int value, String name, int remaining, int extra) {
        this.id = id;
        this.value = value;
        this.name = name;
        this.remaining = remaining;
        this.extra = extra;
    }

    public int getId() {
        return id;
    }

    public int getValue() {
        return value;
    }

    public String getName() {
        return name;
    }

    public int getRemaining() {
        return remaining;
    }

    public int getExtra() {
        return extra;
    }

    public Resource(List<String> list) {
        if (list.size() != 5) {
            return;
        }
        this.id = CharacterResources.safeParseInt(list.get(0));
        this.value = CharacterResources.safeParseInt(list.get(1));
        this.name = list.get(2);
        this.remaining = CharacterResources.safeParseInt(list.get(3));
        this.extra = CharacterResources.safeParseInt(list.get(4));
    }

    public String print(char delimiter) {
        return Integer.toString(this.id) + delimiter + this.value + delimiter + this.name + delimiter + this.remaining + delimiter + this.extra;
    }
}
