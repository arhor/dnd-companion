package io.github.arhor.dnd.companion.domain;

import android.util.Log;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.StringJoiner;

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

    public ResourceEntry(String rawData) {
        this();
        if (rawData != null) {
            ArrayList<String> arrayList = new ArrayList<>(Arrays.asList(rawData.split(CustomData.subdivider)));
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
                } catch (Exception e) {
                    Log.w(getClass().getSimpleName(), e);
                }
                if (arrayList.size() == 10) {
                    try {
                        this.typeCode = Integer.parseInt(arrayList.get(9));
                    } catch (Exception e) {
                        Log.w(getClass().getSimpleName(), e);
                    }
                }
            }
        }
    }

    public String getDisplayName() {
        return displayName.isEmpty() ? name : displayName;
    }

    public String toString() {
        return  new StringJoiner(CustomData.subdivider)
            .add(name)
            .add(displayName)
            .add(String.valueOf(max))
            .add(String.valueOf(current))
            .add(String.valueOf(dieSize))
            .add(String.valueOf(reset))
            .add(String.valueOf(restoreShort))
            .add(String.valueOf(restoreLong))
            .add(String.valueOf(displayCode))
            .add(String.valueOf(typeCode))
            .toString();
    }
}
