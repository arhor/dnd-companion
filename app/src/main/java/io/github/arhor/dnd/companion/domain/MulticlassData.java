package io.github.arhor.dnd.companion.domain;

import android.text.TextUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MulticlassData {
    private static final int CLASS_RECORD_HEADER_SIZE = 5;

    public List<SingleClass> data;
    public boolean saveData;
    public int totalClasses;
    public int totalLevel;

    public MulticlassData() {
        this(null);
    }

    public MulticlassData(final String rawData) {
        this.totalClasses = 0;
        this.totalLevel = 0;

        if (rawData != null) {
            final var lines = new ArrayList<>(Arrays.asList(rawData.split("\\s*,\\s*")));

            this.data = new ArrayList<>();
            this.totalClasses = 0;
            this.totalLevel = 0;

            int i = 0;
            while (lines.size() - i >= CLASS_RECORD_HEADER_SIZE) {
                int level = Integer.parseInt(lines.get(i));
                int classCode = Integer.parseInt(lines.get(i + 1));
                int archetypeCode = Integer.parseInt(lines.get(i + 2));

                int featureACount = Integer.parseInt(lines.get(i + 3));
                int featureBCount = Integer.parseInt(lines.get(i + 4));

                int featureAStartIdx = i + CLASS_RECORD_HEADER_SIZE;
                int featureBStartIdx = featureAStartIdx + featureACount;
                int currRecordEndIdx = featureBStartIdx + featureBCount;

                totalClasses++;
                if (level > 0) {
                    totalLevel += level;
                }
                data.add(
                    new SingleClass(
                        level,
                        classCode,
                        archetypeCode,
                        featureACount,
                        featureBCount,
                        lines.subList(featureAStartIdx, featureBStartIdx),
                        lines.subList(featureBStartIdx, currRecordEndIdx)
                    )
                );
                i = currRecordEndIdx;
            }
            saveData = false;
            return;
        }
        totalClasses = 0;
        totalLevel = 0;
        data = new ArrayList<>();
        saveData = true;
    }

    public void newClass(final int classCode) {
        final var classIdx = findClass(classCode);
        if (classIdx >= 0 && (classIdx >= data.size())) {
            return;
        }

        final var singleClass = data.get(classIdx);
        if (singleClass.level > 0) {
            return;
        }
        if (classIdx >= 0) {
            singleClass.level = 1;
        } else {
            data.add(new SingleClass(classCode));
            totalClasses++;
        }
        totalLevel++;
        saveData = true;
    }

    public int getClass(final int classIdx) {
        if (totalClasses > classIdx) {
            SingleClass singleClass = data.get(classIdx);
            if (singleClass != null) {
                return singleClass.classCode;
            }
        }
        return -1;
    }

    public void levelUpClass(final int classCode) {
        int iFindClass = findClass(classCode);
        if (iFindClass < 0) {
            return;
        }
        data.get(iFindClass).level++;
        totalLevel++;
        saveData = true;
    }

    public int getClassLevel(final int classCode) {
        int classIdx = findClass(classCode);
        if (classIdx < 0) {
            return -1;
        }
        return data.get(classIdx).level;
    }

    public void addEmptyClass(final int classCode) {
        if (findClass(classCode) >= 0) {
            return;
        }
        data.add(new SingleClass(classCode));
        totalClasses++;
        saveData = true;
    }

    public void setArchetype(int i, int i2) {
        int iFindClass = findClass(i);
        if (iFindClass < 0) {
            return;
        }
        data.get(iFindClass).archetypeCode = i2;
        saveData = true;
    }

    public int getArchetype(int i) {
        int iFindClass = findClass(i);
        if (iFindClass < 0) {
            return -1;
        }
        return data.get(iFindClass).archetypeCode;
    }

    public void addFeature(int i, int i2, int i3) {
        int iFindClass = findClass(i);
        if (iFindClass < 0) {
            return;
        }
        if (i2 == 0) {
            data.get(iFindClass).featureA.add(i3);
        } else {
            data.get(iFindClass).featureB.add(i3);
        }
        saveData = true;
    }

    public int getFeature(int i, int i2, int i3) {
        int iFindClass = findClass(i);
        if (iFindClass < 0) {
            return -1;
        }
        if (i2 == 0) {
            if (data.get(iFindClass).featureA.size() <= i3) {
                return -1;
            }
            return data.get(iFindClass).featureA.get(i3);
        }
        if (data.get(iFindClass).featureB.size() <= i3) {
            return -1;
        }
        return data.get(iFindClass).featureB.get(i3);
    }

    public void removeFeature(int i, int i2, int i3) {
        int iFindClass = findClass(i);
        if (iFindClass >= 0) {
            List<Integer> featureA = data.get(iFindClass).featureA;
            List<Integer> featureB = data.get(iFindClass).featureB;

            if (i2 == 0 && featureA.contains(i3)) {
                featureA.remove((Integer) i3);
                saveData = true;
            } else if (i2 == 1 && featureB.contains(i3)) {
                featureB.remove((Integer) i3);
                saveData = true;
            }
        }
    }

    public List<Integer> getFeatureList(int i, int i2) {
        int iFindClass = findClass(i);
        if (iFindClass < 0) {
            return new ArrayList<>();
        }
        if (i2 == 0) {
            return data.get(iFindClass).featureA;
        }
        return data.get(iFindClass).featureB;
    }

    public boolean hasFeature(int i, int i2, int i3) {
        int iFindClass = findClass(i);
        if (iFindClass < 0) {
            return false;
        }
        if (i2 == 0) {
            return data.get(iFindClass).featureA.contains(i3);
        }
        return data.get(iFindClass).featureB.contains(i3);
    }

    public int findClass(final int classCode) {
        for (int i = 0; i < data.size(); i++) {
            final var singleClass = data.get(i);

            if (singleClass != null && singleClass.classCode == classCode) {
                return i;
            }
        }
        return -1;
    }

    public List<Integer> getClassList() {
        List<Integer> arrayList = new ArrayList<>();
        for (int i = 0; i < data.size(); i++) {
            if (data.get(i).level > 0) {
                arrayList.add(data.get(i).classCode);
            }
        }
        return arrayList;
    }

    public String print(boolean z) {
        if (z) {
            saveData = false;
        }
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < data.size(); i++) {
            SingleClass singleClass = data.get(i);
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
            if (i < data.size() - 1) {
                result.append(",");
            }
        }
        return result.toString();
    }

    public String getLevelString(String[] strArr) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < totalClasses; i++) {
            SingleClass singleClass = data.get(i);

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
