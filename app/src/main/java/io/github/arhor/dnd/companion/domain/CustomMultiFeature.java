package io.github.arhor.dnd.companion.domain;

import java.util.ArrayList;
import java.util.List;

public class CustomMultiFeature extends CustomFeature {
    List<CustomFeature> featureList = new ArrayList<>();

    @Override
    public boolean performFeatureChange(CustomManager customManager) {
        return true;
    }

    public void addCustomFeature(CustomFeature customFeature) {
        if (customFeature != null) {
            this.featureList.add(customFeature);
        }
    }
}
