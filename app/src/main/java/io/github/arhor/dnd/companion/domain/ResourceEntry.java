package io.github.arhor.dnd.companion.domain;

import java.util.ArrayList;
import java.util.Arrays;

public class ResourceEntry {
    public int current;
    public int dieSize;
    public int displayCode;
    public String displayName;
    public int max;
    public String name;
    public int reset;
    public int restoreLong;
    public int restoreShort;
    public int typeCode;

    public ResourceEntry() {
        this.name = "";
        this.displayName = "";
        this.max = 0;
        this.current = 0;
        this.dieSize = 0;
        this.reset = 2;
        this.restoreShort = 0;
        this.restoreLong = 0;
        this.displayCode = -1;
        this.typeCode = 0;
    }

    public ResourceEntry(String str) {
        this();
        if (str != null) {
            ArrayList<String> arrayList = new ArrayList<>(Arrays.asList(str.split(CustomData.subdivider)));
            if (arrayList.size() >= 9) {
                this.name = arrayList.get(0);
                this.displayName = arrayList.get(1);
                try {
                    this.max = Integer.parseInt(arrayList.get(2));
                    this.current = Integer.parseInt(arrayList.get(3));
                    this.dieSize = Integer.parseInt(arrayList.get(4));
                    this.reset = Integer.parseInt(arrayList.get(5));
                    this.restoreShort = Integer.parseInt(arrayList.get(6));
                    this.restoreLong = Integer.parseInt(arrayList.get(7));
                    this.displayCode = Integer.parseInt(arrayList.get(8));
                } catch (Exception unused) {
                }
                if (arrayList.size() == 10) {
                    try {
                        this.typeCode = Integer.parseInt(arrayList.get(9));
                    } catch (Exception unused2) {
                    }
                }
            }
        }
    }

    public String getDisplayName() {
        return this.displayName.isEmpty() ? this.name : this.displayName;
    }

    public void setCurrentToMax() {
        this.current = this.max;
    }

    public String toString() {
        return this.name + CustomData.subdivider + this.displayName + CustomData.subdivider + this.max + CustomData.subdivider + this.current + CustomData.subdivider + this.dieSize + CustomData.subdivider + this.reset + CustomData.subdivider + this.restoreShort + CustomData.subdivider + this.restoreLong + CustomData.subdivider + this.displayCode + CustomData.subdivider + this.typeCode;
    }
}
