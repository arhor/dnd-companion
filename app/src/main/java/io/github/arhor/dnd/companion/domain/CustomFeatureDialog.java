package io.github.arhor.dnd.companion.domain;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class CustomFeatureDialog extends CustomFeature {
    public String acceptText = "Accept";
    public String declineText = "Decline";
    public List<CustomFeature> acceptFeatures = new ArrayList<>();
    public List<CustomFeature> declineFeatures = new ArrayList<>();

    public static CustomFeatureDialog parseJSONObjectIntoCustomFeatureDialog(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        CustomFeatureDialog customFeatureDialog = new CustomFeatureDialog();
        Object objOpt = jSONObject.opt("title");
        if (objOpt instanceof String) {
            customFeatureDialog.text = (String) objOpt;
        }
        Object objOpt2 = jSONObject.opt("acceptbuttontext");
        if (objOpt2 instanceof String) {
            customFeatureDialog.acceptText = (String) objOpt2;
        }
        Object objOpt3 = jSONObject.opt("declinebuttontext");
        if (objOpt3 instanceof String) {
            customFeatureDialog.declineText = (String) objOpt3;
        }
        Object objOpt4 = jSONObject.opt("accepteffects");
        int i = 0;
        if (objOpt4 instanceof JSONObject) {
            customFeatureDialog.addAcceptFeature(CustomFeature.parseJSONObjectIntoCustomFeature((JSONObject) objOpt4));
        } else if (objOpt4 instanceof JSONArray jSONArray) {
            int i2 = 0;
            while (true) {
                if (i2 >= jSONArray.length()) {
                    break;
                }
                customFeatureDialog.addAcceptFeature(CustomFeature.parseJSONObjectIntoCustomFeature(jSONArray.optJSONObject(i2)));
                i2++;
            }
        }
        Object objOpt5 = jSONObject.opt("declineeffects");
        if (objOpt5 instanceof JSONObject) {
            customFeatureDialog.addDeclineFeature(CustomFeature.parseJSONObjectIntoCustomFeature((JSONObject) objOpt5));
            return customFeatureDialog;
        }
        if (objOpt5 instanceof JSONArray jSONArray2) {
            while (true) {
                if (i >= jSONArray2.length()) {
                    break;
                }
                customFeatureDialog.addDeclineFeature(CustomFeature.parseJSONObjectIntoCustomFeature(jSONArray2.optJSONObject(i)));
                i++;
            }
        }
        return customFeatureDialog;
    }

    @Override
    public JSONObject getCustomFeatureAsJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (!this.text.isEmpty()) {
                jSONObject2.put("title", this.text);
            }
            if (!this.acceptText.equals("Accept")) {
                jSONObject2.put("acceptbuttontext", this.acceptText);
            }
            if (!this.declineText.equals("Decline")) {
                jSONObject2.put("declinebuttontext", this.declineText);
            }
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < this.acceptFeatures.size(); i++) {
                jSONArray.put(this.acceptFeatures.get(i).getCustomFeatureAsJSON());
            }
            if (jSONArray.length() > 0) {
                jSONObject2.put("accepteffects", jSONArray);
            }
            JSONArray jSONArray2 = new JSONArray();
            for (int i2 = 0; i2 < this.declineFeatures.size(); i2++) {
                jSONArray2.put(this.declineFeatures.get(i2).getCustomFeatureAsJSON());
            }
            if (jSONArray2.length() > 0) {
                jSONObject2.put("declineeffects", jSONArray2);
            }
            jSONObject.put("showyesnodialog", jSONObject2);
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    @Override // io.github.arhor.dnd.companion.domain.CustomFeature
    public boolean performFeatureChange(CustomManager customManager) {
        showDialog(customManager);
        return false;
    }

    public void showDialog(CustomManager customManager) {
        if (customManager != null) {
            customManager.showCustomAlertDialog(this);
        }
    }

    public void addAcceptFeature(CustomFeature customFeature) {
        if (customFeature != null) {
            this.acceptFeatures.add(customFeature);
        }
    }

    public void addDeclineFeature(CustomFeature customFeature) {
        if (customFeature != null) {
            this.declineFeatures.add(customFeature);
        }
    }
}
