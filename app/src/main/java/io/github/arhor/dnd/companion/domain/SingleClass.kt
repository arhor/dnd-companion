package io.github.arhor.dnd.companion.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SingleClass {
    private int archetypeCode;
    private int classCode;
    private List<Integer> featureA;
    private List<Integer> featureB;
    private int level;

    public SingleClass(final int classCode) {
        this(1, classCode, -1, 0, 0, Collections.emptyList(), Collections.emptyList());
    }

    public SingleClass(
        final int level,
        final int classCode,
        final int archetypeCode,
        final int featureACodesCount,
        final int featureBCodesCount,
        final List<String> featureACodes,
        final List<String> featureBCodes
    ) {
        this.level = level;
        this.classCode = classCode;
        this.archetypeCode = archetypeCode;
        this.featureA = new ArrayList<>();
        this.featureB = new ArrayList<>();

        for (int i = 0; i < featureACodesCount; i++) {
            int featureACode = Integer.parseInt(featureACodes.get(i));
            if (featureACode >= 0) {
                this.featureA.add(featureACode);
            }
        }

        for (int i = 0; i < featureBCodesCount; i++) {
            int featureBCode = Integer.parseInt(featureBCodes.get(i));
            if (featureBCode >= 0) {
                this.featureB.add(featureBCode);
            }
        }
    }

    public int getArchetypeCode() {
        return archetypeCode;
    }

    public void setArchetypeCode(int archetypeCode) {
        this.archetypeCode = archetypeCode;
    }

    public int getClassCode() {
        return classCode;
    }

    public void setClassCode(int classCode) {
        this.classCode = classCode;
    }

    public List<Integer> getFeatureA() {
        return featureA;
    }

    public void setFeatureA(List<Integer> featureA) {
        this.featureA = featureA;
    }

    public List<Integer> getFeatureB() {
        return featureB;
    }

    public void setFeatureB(List<Integer> featureB) {
        this.featureB = featureB;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public String printLevel(final String[] classNames) {
        if (level < 1) {
            return "";
        }
        return classNames[classCode] + " " + level;
    }
}
