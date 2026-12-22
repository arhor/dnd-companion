package io.github.arhor.dnd.companion.domain;

import java.util.ArrayList;
import java.util.Arrays;

public class ClassEntry {
    public String archetype;
    public String className;
    public int level;
    public boolean roundUp;
    public int spellProgression;

    public ClassEntry() {
        this.className = "";
        this.archetype = "";
        this.level = 0;
        this.spellProgression = -1;
        this.roundUp = false;
    }

    public ClassEntry(CustomData customData, String str) {
        this();
        if (str != null) {
            ArrayList<String> arrayList = new ArrayList<>(Arrays.asList(str.split(CustomData.subdivider)));
            if (arrayList.size() < 4 || arrayList.size() > 5) {
                return;
            }
            this.className = arrayList.get(0);
            this.archetype = arrayList.get(1);
            try {
                this.level = Integer.parseInt(arrayList.get(2));
                this.spellProgression = Integer.parseInt(arrayList.get(3));
            } catch (Exception unused) {
            }
            if (arrayList.size() == 5) {
                this.roundUp = arrayList.get(4).equals("1");
            }
        }
    }

    public String toString() {
        return this.className + CustomData.subdivider + this.archetype + CustomData.subdivider + this.level + CustomData.subdivider + this.spellProgression + CustomData.subdivider + (this.roundUp ? "1" : "0");
    }

    public int getCasterLevel() {
        int i;
        int i2 = this.spellProgression;
        if (i2 < 0 || i2 >= 3 || (i = this.level) <= 0) {
            return 0;
        }
        return i;
    }

    public int getEffectiveCasterLevel() {
        int i;
        int i2 = this.spellProgression;
        if (i2 < 0 || i2 >= 3 || (i = this.level) <= 0) {
            return 0;
        }
        if (this.roundUp) {
            return (int) Math.ceil(((double) i) / (((double) i2) + 1.0d));
        }
        return i / (i2 + 1);
    }
}
