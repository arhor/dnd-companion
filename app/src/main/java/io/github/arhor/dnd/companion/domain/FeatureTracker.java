package io.github.arhor.dnd.companion.domain;

import java.util.List;

public class FeatureTracker {
    List<CustomFeature> featureList;
    int position;

    public FeatureTracker(List<CustomFeature> list) {
        this.featureList = list;
        this.position = 0;
    }
}
