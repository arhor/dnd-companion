package io.github.arhor.dnd.companion.domain;

import android.app.ProgressDialog;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import io.github.arhor.dnd.companion.data.HTTPDataHandler;

public class CustomContentStatus {
    public static final String HEADER_NAME = "1YW-HFSnoIxxJlmAyJPgrv1mXxdg3-tlT";
    public CustomManager customManager;

    public CustomContentStatus(CustomManager customManager) {
        this.customManager = customManager;
    }

    public static String getURL(String str) {
        return "https://drive.google.com/uc?export=download&id=" + str;
    }

    public void check() {
        try (ExecutorService executor = Executors.newSingleThreadExecutor()) {
            new Handler(Looper.getMainLooper());
            executor.execute(new DownloadHeader(customManager));
        }
    }

    public void update(JSONArray data) {
        try (ExecutorService executor = Executors.newSingleThreadExecutor()) {
            new Handler(Looper.getMainLooper());
            executor.execute(new DownloadTask(customManager, data));
        }
    }

    private static class DownloadHeader implements Runnable {
        private final CustomManager customManager;

        public DownloadHeader(CustomManager customManager) {
            this.customManager = customManager;
        }

        @Override // java.lang.Runnable
        public void run() {
            String strGetHTTPData = new HTTPDataHandler().getHttpData(CustomContentStatus.getURL(CustomContentStatus.HEADER_NAME));
            if (strGetHTTPData != null) {
                try {
                    final JSONArray jSONArray = new JSONArray(strGetHTTPData);
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                        if (jSONObjectOptJSONObject != null) {
                            int iOptInt = jSONObjectOptJSONObject.optInt("a");
                            int iOptInt2 = jSONObjectOptJSONObject.optInt("b", -1);
                            String strOptString = jSONObjectOptJSONObject.optString("c");
                            if (this.customManager != null && iOptInt2 >= 0 && strOptString.length() > 0 && iOptInt > this.customManager.getContentVersion()) {
                                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: io.github.arhor.dnd.companion.domain.CustomContentStatus.DownloadHeader.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        DownloadHeader.this.customManager.showDownloadContentUpdateDialog(jSONArray);
                                    }
                                });
                            }
                        }
                    }
                } catch (Exception unused) {
                    Log.i("", "");
                }
            }
        }
    }

    private static class DownloadTask implements Runnable {
        private final CustomManager customManager;
        private final JSONArray jsonArray;
        private ProgressDialog dialog;

        public DownloadTask(CustomManager customManager, JSONArray jSONArray) {
            this.customManager = customManager;
            this.jsonArray = jSONArray;
        }

        @Override // java.lang.Runnable
        public void run() {
            CustomManager customManager;
            String string;
            if (this.jsonArray == null || (customManager = this.customManager) == null || customManager.fragmentActivity == null) {
                return;
            }
            new HTTPDataHandler();
            this.customManager.fragmentActivity.runOnUiThread(new Runnable() { // from class: io.github.arhor.dnd.companion.domain.CustomContentStatus.DownloadTask.1
                @Override // java.lang.Runnable
                public void run() {
                    DownloadTask downloadTask = DownloadTask.this;
                    downloadTask.dialog = ProgressDialog.show(downloadTask.customManager.fragmentActivity, "", "Loading. Please wait...", true);
                }
            });
            for (int i = 0; i < this.jsonArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = this.jsonArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    int iOptInt = jSONObjectOptJSONObject.optInt("a");
                    int iOptInt2 = jSONObjectOptJSONObject.optInt("b", -1);
                    String strOptString = jSONObjectOptJSONObject.optString("c");
                    if (this.customManager != null && iOptInt2 >= 0 && strOptString.length() > 0 && iOptInt > this.customManager.getContentVersion()) {
                        try {
                            URL url = new URL(CustomContentStatus.getURL(strOptString));
                            url.openConnection().getContentLength();
                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(url.openStream()));
                            StringBuilder sb = new StringBuilder();
                            while (true) {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                                if (sb.length() > 0) {
                                    sb.append('\n');
                                }
                                sb.append(line);
                            }
                            string = sb.toString();
                        } catch (Exception e) {
                            Log.e("Error: ", e.getMessage());
                            string = null;
                        }
                        if (string != null) {
                            this.customManager.buildContentUpdateString(iOptInt, iOptInt2, string.replace(String.valueOf((char) 65279), ""));
                        }
                    }
                }
            }
            this.dialog.dismiss();
        }
    }
}
