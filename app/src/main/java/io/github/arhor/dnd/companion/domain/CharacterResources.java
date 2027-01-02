package io.github.arhor.dnd.companion.domain;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CharacterResources {
    List<Resource> data;
    int[] defense;
    int[] offense;
    boolean saveData;
    char separator;
    int[] spells;


    public CharacterResources() {
        this.separator = (char) 8864;
        this.data = new ArrayList<>();
        this.defense = new int[]{-1, -1, -1, -1, -1, -1};
        this.offense = new int[]{1, 2, 1000};
        this.spells = new int[]{3, 4, 5};
        this.saveData = true;
    }

    public CharacterResources(String str) {
        this.separator = (char) 8864;
        this.data = new ArrayList<>();
        this.defense = new int[6];
        this.offense = new int[3];
        this.spells = new int[3];
        if (str != null) {
            List<String> arrayList = new ArrayList<>(Arrays.asList(str.split(java.lang.Character.toString(this.separator))));
            if (arrayList.size() >= 12) {
                for (int i = 0; i < 6; i++) {
                    this.defense[i] = safeParseInt(arrayList.get(i));
                }
                List<String> listSubList = arrayList.subList(6, arrayList.size());
                for (int i2 = 0; i2 < 3; i2++) {
                    this.offense[i2] = safeParseInt(listSubList.get(i2));
                }
                List<String> listSubList2 = listSubList.subList(3, listSubList.size());
                for (int i3 = 0; i3 < 3; i3++) {
                    this.spells[i3] = safeParseInt(listSubList2.get(i3));
                }
                for (List<String> listSubList3 = listSubList2.subList(3, listSubList2.size()); listSubList3.size() >= 5; listSubList3 = listSubList3.subList(5, listSubList3.size())) {
                    this.data.add(new Resource(listSubList3.subList(0, 5)));
                }
                this.saveData = false;
                return;
            }
        }
        this.defense = new int[]{-1, -1, -1, -1, -1, -1};
        this.offense = new int[]{1, 2, 1000};
        this.spells = new int[]{3, 4, 5};
        this.saveData = true;
    }

    public static int safeParseInt(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    public boolean addResource(int i, int i2) {
        if (findResource(i) >= 0) {
            return false;
        }
        this.data.add(new Resource(i, i2));
        this.saveData = true;
        return true;
    }

    public int getValue(int i) {
        int iFindResource = findResource(i);
        if (iFindResource < 0) {
            return -1;
        }
        return this.data.get(iFindResource).value;
    }

    public void setValue(int i, int i2) {
        this.saveData = true;
        int iFindResource = findResource(i);
        if (iFindResource < 0) {
            this.data.add(new Resource(i, i2));
            return;
        }
        this.data.get(iFindResource).value = i2;
    }

    public int getRemaining(int i) {
        int iFindResource = findResource(i);
        if (iFindResource < 0) {
            return -1;
        }
        return this.data.get(iFindResource).remaining;
    }

    public void setRemaining(int i, int i2) {
        int iFindResource = findResource(i);
        if (iFindResource < 0) {
            return;
        }
        this.saveData = true;
        this.data.get(iFindResource).remaining = i2;
    }

    public boolean setRemainingToMax(int i) {
        int iFindResource = findResource(i);
        if (iFindResource < 0) {
            return false;
        }
        if (this.data.get(iFindResource).remaining < this.data.get(iFindResource).value) {
            this.saveData = true;
            this.data.get(iFindResource).remaining = this.data.get(iFindResource).value;
        }
        return true;
    }

    public int getExtra(int i) {
        int iFindResource = findResource(i);
        if (iFindResource < 0) {
            return -1;
        }
        return this.data.get(iFindResource).extra;
    }

    public boolean setExtra(int i, int i2) {
        int iFindResource = findResource(i);
        if (iFindResource < 0) {
            return false;
        }
        this.saveData = true;
        this.data.get(iFindResource).extra = i2;
        return true;
    }

    public String getName(int i) {
        int iFindResource = findResource(i);
        if (iFindResource < 0) {
            return "";
        }
        return this.data.get(iFindResource).name;
    }

    public boolean setName(int i, String str) {
        int iFindResource = findResource(i);
        if (iFindResource < 0) {
            return false;
        }
        this.saveData = true;
        this.data.get(iFindResource).name = str;
        return true;
    }

    public int findResource(int i) {
        for (int i2 = 0; i2 < this.data.size(); i2++) {
            if (this.data.get(i2).id == i) {
                return i2;
            }
        }
        return -1;
    }

    public int getDefenseResource(int i) {
        if (i < 0 || i > 5) {
            return -1;
        }
        return this.defense[i];
    }

    public void setDefenseResource(int i, int value) {
        if (i < 0 || i > 5) {
            return;
        }
        this.defense[i] = value;
    }

    public int getSpellResource(int i) {
        if (i < 0 || i > 2) {
            return -1;
        }
        return this.spells[i];
    }

    public void setSpellResource(int i, int value) {
        if (i < 0 || i > 2) {
            return;
        }
        this.spells[i] = value;
    }

    public List<Resource> getResources() {
        return this.data;
    }

    public void setResources(List<Resource> resources) {
        this.data = new ArrayList<>(resources);
    }

    public int getOffenseResource(int i) {
        if (i < 0 || i > 2) {
            return -1;
        }
        return this.offense[i];
    }

    public boolean setOffenseResource(int i, int i2) {
        if (i < 0 || i > 2) {
            return false;
        }
        this.saveData = true;
        this.offense[i] = i2;
        return true;
    }

    public void setOffenseResourceIfNotUsed(int i, int i2) {
        if (i < 0 || i > 2) {
            return;
        }
        int[] iArr = this.offense;
        int i3 = iArr[i];
        if (i3 != 0 && i3 < 1000) {
            return;
        }
        this.saveData = true;
        iArr[i] = i2;
    }

    public boolean setOffenseResourceWithRemaining(int i, int i2, int i3) {
        if (i < 0 || i > 2) {
            return false;
        }
        this.saveData = true;
        setValue(i2, i3);
        setRemaining(i2, i3);
        setOffenseResourceIfNotUsed(i, i2);
        return true;
    }

    public String print(boolean z) {
        if (z) {
            this.saveData = false;
        }
        StringBuilder str = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            str.append(this.defense[i]).append(this.separator);
        }
        for (int i2 = 0; i2 < 3; i2++) {
            str.append(this.offense[i2]).append(this.separator);
        }
        str.append(this.spells[0]);
        str.append(this.separator);
        str.append(this.spells[1]);
        str.append(this.separator);
        str.append(this.spells[2]);
        for (int i3 = 0; i3 < this.data.size(); i3++) {
            str.append(this.separator).append(this.data.get(i3).print(this.separator));
        }
        return str.toString();
    }
}
