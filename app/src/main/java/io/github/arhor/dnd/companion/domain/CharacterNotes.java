package io.github.arhor.dnd.companion.domain;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CharacterNotes {
    List<String> notes;
    List<Integer> resources;
    boolean saveData;
    char separator;

    public CharacterNotes() {
        this.separator = (char) 8864;
        this.notes = new ArrayList<>();
        for (int i = 0; i < 15; i++) {
            this.notes.add("");
        }
        this.notes.add("Name");
        this.notes.add("Level");
        this.resources = new ArrayList<>();
        for (int i2 = 0; i2 < 6; i2++) {
            this.resources.add(0);
        }
        this.saveData = true;
    }

    public CharacterNotes(String str) {
        this.separator = (char) 8864;
        int i = 0;
        if (str != null) {
            ArrayList<String> arrayList = new ArrayList<>(Arrays.asList(str.split(String.valueOf(this.separator))));
            if (arrayList.size() == 23) {
                this.notes = arrayList.subList(0, 17);
                this.resources = new ArrayList<>();
                for (int i2 = 0; i2 < 6; i2++) {
                    this.resources.add(Integer.parseInt(arrayList.get(i2 + 17)));
                }
                this.saveData = false;
                return;
            }
            if (arrayList.size() == 18) {
                this.notes = arrayList.subList(0, 17);
                this.resources = new ArrayList<>();
                while (i < 6) {
                    this.resources.add(0);
                    i++;
                }
                this.saveData = true;
                return;
            }
        }
        this.notes = new ArrayList<>();
        for (int i3 = 0; i3 < 15; i3++) {
            this.notes.add("");
        }
        this.notes.add("Name");
        this.notes.add("Level");
        this.resources = new ArrayList<>();
        while (i < 6) {
            this.resources.add(0);
            i++;
        }
        this.saveData = true;
    }

    public String getNote(int i) {
        if (i < 0 || i >= this.notes.size()) {
            return null;
        }
        return this.notes.get(i);
    }

    public boolean setNote(int i, String str) {
        if (i < 0 || i >= this.notes.size()) {
            return false;
        }
        this.notes.set(i, str);
        this.saveData = true;
        return true;
    }

    public boolean appendNote(int i, String str) {
        if (i < 0 || i >= this.notes.size()) {
            return false;
        }
        List<String> list = this.notes;
        list.set(i, list.get(i).concat(str));
        this.saveData = true;
        return true;
    }

    public void replaceFirstPartOfNote(int i, String str, String str2) {
        if (i < 0 || i >= this.notes.size()) {
            return;
        }
        int iIndexOf = this.notes.get(i).indexOf(str);
        int length = str.length();
        if (iIndexOf < 0) {
            return;
        }
        this.notes.set(i, this.notes.get(i).substring(0, iIndexOf) + str2 + this.notes.get(i).substring(length + iIndexOf));
    }

    public boolean replacePartOfNote(int i, String str, String str2) {
        if (i < 0 || i >= this.notes.size()) {
            return false;
        }
        List<String> list = this.notes;
        list.set(i, list.get(i).replace(str, str2));
        this.saveData = true;
        return true;
    }

    public void replaceLineFromNote(int i, String str, String str2, String str3) {
        if (i < 0 || i >= this.notes.size()) {
            return;
        }
        String str4 = this.notes.get(i);
        int i2 = 0;
        boolean z = true;
        while (z && i2 < str4.length()) {
            int iIndexOf = str4.indexOf(str, i2);
            if (iIndexOf >= 0) {
                if (iIndexOf == 0 || str4.charAt(iIndexOf - 1) == '\n') {
                    int iIndexOf2 = str4.indexOf("\n", iIndexOf);
                    if (iIndexOf2 < 0) {
                        iIndexOf2 = str4.length();
                    }
                    if (str2.isEmpty() || str4.substring(iIndexOf, iIndexOf2).contains(str2)) {
                        String str5 = str4.substring(0, iIndexOf) + str3 + str4.substring(iIndexOf2);
                        if (str4.substring(iIndexOf2).isEmpty()) {
                            str5 = str5 + "\n";
                        }
                        this.notes.set(i, str5);
                        return;
                    }
                }
                i2 = iIndexOf + 1;
            } else {
                z = false;
            }
        }
    }

    public int indexInsideNote(int i, String str, int i2) {
        if (i < 0 || i >= this.notes.size()) {
            return 0;
        }
        return this.notes.get(i).indexOf(str, i2);
    }

    public boolean noteDoesNotContain(int i, String str) {
        if (i < 0 || i >= this.notes.size()) {
            return true;
        }
        return !this.notes.get(i).contains(str);
    }

    public int getResource(int i) {
        if (i < 0 || i >= this.resources.size()) {
            return 0;
        }
        return this.resources.get(i);
    }

    public void setResource(int i, int i2) {
        if (i < 0 || i >= this.resources.size()) {
            return;
        }
        this.resources.set(i, i2);
        this.saveData = true;
    }

    public List<String> getAllNotes() {
        return this.notes;
    }

    public List<Integer> getAllResources() {
        return this.resources;
    }

    public String print(boolean z) {
        if (z) {
            this.saveData = false;
        }
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < 17; i++) {
            result.append(this.notes.get(i)).append(this.separator);
        }
        for (int i2 = 0; i2 < 5; i2++) {
            result.append(this.resources.get(i2).toString()).append(this.separator);
        }
        return result + this.resources.get(5).toString();
    }
}
