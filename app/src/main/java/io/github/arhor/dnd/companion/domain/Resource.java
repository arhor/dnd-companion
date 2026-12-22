package io.github.arhor.dnd.companion.domain;

import java.util.List;

public class Resource {
    int extra;
    int id;
    String name;
    int remaining;
    int value;

    public Resource() {
        this.id = -1;
        this.value = 0;
        this.remaining = 0;
        this.extra = 0;
        this.name = "";
    }

    public Resource(int i, int i2) {
        this.id = i;
        this.value = i2;
        this.remaining = i2;
        this.extra = 0;
        this.name = "";
    }

    public Resource(int i, int i2, int i3) {
        this.id = i;
        this.value = i2;
        this.remaining = i3;
        this.extra = 0;
        this.name = "";
    }

    public Resource(int i, int i2, int i3, int i4) {
        this.id = i;
        this.value = i2;
        this.remaining = i3;
        this.extra = i4;
        this.name = "";
    }

    public Resource(int i, int i2, int i3, int i4, String str) {
        this.id = i;
        this.value = i2;
        this.remaining = i3;
        this.extra = i4;
        this.name = str;
    }

    public Resource(List<String> list) {
        if (list.size() == 5) {
            this.id = CharacterResources.safeParseInt(list.get(0));
            this.value = CharacterResources.safeParseInt(list.get(1));
            this.name = list.get(2);
            this.remaining = CharacterResources.safeParseInt(list.get(3));
            this.extra = CharacterResources.safeParseInt(list.get(4));
        }
    }

    public String print(char c) {
        return Integer.toString(this.id) + c + this.value + c + this.name + c + this.remaining + c + this.extra;
    }
}
