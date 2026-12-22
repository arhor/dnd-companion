package io.github.arhor.dnd.companion.domain;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class ClassLevel implements Comparable<ClassLevel> {
    List<CustomFeature> features;
    int level;

    public ClassLevel() {
        this.level = 0;
        this.features = new ArrayList();
    }

    public ClassLevel(int i) {
        this.level = i;
        this.features = new ArrayList();
    }

    public static ClassLevel parseObjectIntoClassLevel(int i, Object obj) {
        ClassLevel classLevel = new ClassLevel(i);
        if (obj instanceof JSONArray jSONArray) {
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i2);
                if (jSONObjectOptJSONObject != null) {
                    classLevel.addFeatureFromJSONObject(jSONObjectOptJSONObject);
                }
            }
        } else if (obj instanceof JSONObject) {
            classLevel.addFeatureFromJSONObject((JSONObject) obj);
        }
        return classLevel;
    }

    @Override // java.lang.Comparable
    public int compareTo(ClassLevel classLevel) {
        return this.level - classLevel.level;
    }

    public void addFeatureFromJSONObject(JSONObject jSONObject) {
        CustomFeature jSONObjectIntoCustomFeature = CustomFeature.parseJSONObjectIntoCustomFeature(jSONObject);
        if (jSONObjectIntoCustomFeature != null) {
            this.features.add(jSONObjectIntoCustomFeature);
        }
    }

    public boolean isEmpty() {
        return this.features.isEmpty();
    }
}
