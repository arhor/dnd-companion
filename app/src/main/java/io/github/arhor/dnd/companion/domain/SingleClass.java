package io.github.arhor.dnd.companion.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SingleClass {
    public int archetypeCode;
    public int classCode;
    public List<Integer> featureA;
    public List<Integer> featureB;
    public int level;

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

    public String printLevel(final String[] classNames) {
        if (level < 1) {
            return "";
        }
        return classNames[classCode] + " " + level;
    }
}
