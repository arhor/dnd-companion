package io.github.arhor.dnd.companion.data;

import android.content.res.Resources;
import android.util.Log;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.domain.CustomManager;

/**
 * Loads and merges the bundled custom-content master list.
 */
public final class BuiltInContentLoader {
    private BuiltInContentLoader() {
    }

    public static void load(final Resources resources, final CustomManager customManager) {
        final StringBuilder json = new StringBuilder();
        try (
            BufferedReader reader = new BufferedReader(
                new InputStreamReader(resources.openRawResource(R.raw.custom_master_list))
            )
        ) {
            reader.lines().forEach(json::append);
        } catch (IOException e) {
            Log.e("CustomData", "Unable to read built-in content", e);
            return;
        }

        try {
            customManager.hardcodedLists.importCustomDataAsJSONObject(
                new JSONObject(json.toString())
            );
            customManager.combineCustomLists();
            customManager.initialized = true;
        } catch (JSONException e) {
            Log.e("External Error", "Invalid built-in custom data", e);
        }
    }
}
