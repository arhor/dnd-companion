package io.github.arhor.dnd.companion.domain;

import android.text.TextUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MulticlassData {
    public List<SingleClass> data;
    public boolean saveData;
    public int totalClasses;
    public int totalLevel;

    public MulticlassData() {
        this(null);
    }

    public MulticlassData(String str) {
        this.totalClasses = 0;
        this.totalLevel = 0;
        if (str != null) {
            List<String> listAsList = new ArrayList<>(Arrays.asList(str.split("\\s*,\\s*")));
            this.data = new ArrayList<>();
            this.totalClasses = 0;
            this.totalLevel = 0;
            int i = 0;
            while (listAsList.size() - i >= 5) {
                int i2 = Integer.parseInt(listAsList.get(i));
                int i3 = Integer.parseInt(listAsList.get(i + 1));
                int i4 = Integer.parseInt(listAsList.get(i + 2));
                int i5 = Integer.parseInt(listAsList.get(i + 3));
                int i6 = Integer.parseInt(listAsList.get(i + 4));
                int i7 = i + 5;
                int i8 = i7 + i5;
                int i9 = i8 + i6;
                this.totalClasses++;
                if (i2 > 0) {
                    this.totalLevel += i2;
                }
                this.data.add(new SingleClass(i2, i3, i4, i5, i6, listAsList.subList(i7, i8), listAsList.subList(i8, i9)));
                i = i9;
            }
            this.saveData = false;
            return;
        }
        this.totalClasses = 0;
        this.totalLevel = 0;
        this.data = new ArrayList<>();
        this.saveData = true;
    }

    public boolean newClass(int i) {
        int iFindClass = findClass(i);
        if (iFindClass >= 0 && this.data.get(iFindClass).level > 0) {
            return false;
        }
        if (iFindClass >= 0) {
            this.data.get(iFindClass).level = 1;
        } else {
            this.data.add(new SingleClass(i));
            this.totalClasses++;
        }
        this.totalLevel++;
        this.saveData = true;
        return true;
    }

    public int getClass(int i) {
        if (this.totalClasses <= i) {
            return -1;
        }
        return this.data.get(i).classCode;
    }

    public int getTotalLevel() {
        return this.totalLevel;
    }

    public boolean levelUpClass(int i) {
        int iFindClass = findClass(i);
        if (iFindClass < 0) {
            return false;
        }
        this.data.get(iFindClass).level++;
        this.totalLevel++;
        this.saveData = true;
        return true;
    }

    public int getClassLevel(int i) {
        int iFindClass = findClass(i);
        if (iFindClass < 0) {
            return -1;
        }
        return this.data.get(iFindClass).level;
    }

    public void addEmptyClass(final int classCode) {
        if (findClass(classCode) >= 0) {
            return;
        }
        this.data.add(new SingleClass(classCode));
        this.totalClasses++;
        this.saveData = true;
    }

    public boolean setArchetype(int i, int i2) {
        int iFindClass = findClass(i);
        if (iFindClass < 0) {
            return false;
        }
        this.data.get(iFindClass).archetypeCode = i2;
        this.saveData = true;
        return true;
    }

    public int getArchetype(int i) {
        int iFindClass = findClass(i);
        if (iFindClass < 0) {
            return -1;
        }
        return this.data.get(iFindClass).archetypeCode;
    }

    public boolean addFeature(int i, int i2, int i3) {
        int iFindClass = findClass(i);
        if (iFindClass < 0) {
            return false;
        }
        if (i2 == 0) {
            this.data.get(iFindClass).featureA.add(i3);
        } else {
            this.data.get(iFindClass).featureB.add(i3);
        }
        this.saveData = true;
        return true;
    }

    public int getFeature(int i, int i2, int i3) {
        int iFindClass = findClass(i);
        if (iFindClass < 0) {
            return -1;
        }
        if (i2 == 0) {
            if (this.data.get(iFindClass).featureA.size() <= i3) {
                return -1;
            }
            return this.data.get(iFindClass).featureA.get(i3);
        }
        if (this.data.get(iFindClass).featureB.size() <= i3) {
            return -1;
        }
        return this.data.get(iFindClass).featureB.get(i3);
    }

    public void removeFeature(int i, int i2, int i3) {
        int iFindClass = findClass(i);
        if (iFindClass >= 0) {
            List<Integer> featureA = this.data.get(iFindClass).featureA;
            List<Integer> featureB = this.data.get(iFindClass).featureB;

            if (i2 == 0 && featureA.contains(i3)) {
                featureA.remove((Integer) i3);
                this.saveData = true;
            } else if (i2 == 1 && featureB.contains(i3)) {
                featureB.remove((Integer) i3);
                this.saveData = true;
            }
        }
    }

    public List<Integer> getFeatureList(int i, int i2) {
        int iFindClass = findClass(i);
        if (iFindClass < 0) {
            return new ArrayList<>();
        }
        if (i2 == 0) {
            return this.data.get(iFindClass).featureA;
        }
        return this.data.get(iFindClass).featureB;
    }

    public boolean hasFeature(int i, int i2, int i3) {
        int iFindClass = findClass(i);
        if (iFindClass < 0) {
            return false;
        }
        if (i2 == 0) {
            return this.data.get(iFindClass).featureA.contains(i3);
        }
        return this.data.get(iFindClass).featureB.contains(i3);
    }

    public int findClass(int i) {
        for (int i2 = 0; i2 < this.data.size(); i2++) {
            if (this.data.get(i2).classCode == i) {
                return i2;
            }
        }
        return -1;
    }

    public List<Integer> getClassList() {
        List<Integer> arrayList = new ArrayList<>();
        for (int i = 0; i < this.data.size(); i++) {
            if (this.data.get(i).level > 0) {
                arrayList.add(this.data.get(i).classCode);
            }
        }
        return arrayList;
    }

    public String print(boolean z) {
        if (z) {
            this.saveData = false;
        }
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < this.data.size(); i++) {
            SingleClass singleClass = this.data.get(i);
            result.append(singleClass.level)
                    .append(",")
                    .append(singleClass.classCode)
                    .append(",")
                    .append(singleClass.archetypeCode)
                    .append(",")
                    .append(singleClass.featureA.size())
                    .append(",")
                    .append(singleClass.featureB.size());

            if (!singleClass.featureA.isEmpty()) {
                result.append(",").append(TextUtils.join(",", singleClass.featureA));
            }
            if (!singleClass.featureB.isEmpty()) {
                result.append(",").append(TextUtils.join(",", singleClass.featureB));
            }
            if (i < this.data.size() - 1) {
                result.append(",");
            }
        }
        return result.toString();
    }

    public String getLevelString(String[] strArr) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < this.totalClasses; i++) {
            SingleClass singleClass = this.data.get(i);

            if (singleClass.level > 0) {
                if (result.length() > 1) {
                    result.append(", ");
                }
                result.append(singleClass.printLevel(strArr));
            }
        }
        return result.toString();
    }
}
