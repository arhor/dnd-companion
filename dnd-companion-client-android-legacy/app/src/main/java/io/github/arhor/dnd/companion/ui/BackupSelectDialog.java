package io.github.arhor.dnd.companion.ui;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;

import java.util.List;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.domain.BackupStub;

public class BackupSelectDialog extends DialogFragment {

    private static final String TAG = "BackupSelectDialog";

    CustomAdapter customAdapter;
    List<BackupStub> backupInfo;
    List<String> backup_names;
    ListView character_listView;

    private final AdapterView.OnItemClickListener characterSelectedListener = (AdapterView<?> parent, View view, int position, long id) -> {
        final FragmentActivity activity = getActivity();

        if (!(activity instanceof MainActivity)) {
            Log.d(TAG, "Skip [select character] event: activity is not MainActivity");
            return;
        }

        final BackupStub backup = backupInfo.get(position);
        final String characterName = backup_names.get(position);

        if (backup == null || characterName == null) {
            Log.d(TAG, "Skip [select character] event: backup or character name is null");
            return;
        }

        ((MainActivity) activity).askToLoadBackup(backup.getDataId(), characterName, dialog -> dismiss());
    };

    private final View.OnClickListener deleteCharacterClickListener = view -> {
        final FragmentActivity activity = getActivity();
        final Object tag = view.getTag();

        if (!(activity instanceof MainActivity) || !(tag instanceof Integer)) {
            Log.d(TAG, "Skip [delete character] event: activity is not MainActivity or tag is not Integer");
            return;
        }

        final int intTag = (Integer) tag;
        final BackupStub backup = backupInfo.get(intTag);
        final String characterName = backup_names.get(intTag);

        if (backup == null || characterName == null) {
            Log.d(TAG, "Skip [delete character] event: backup or character name is null");
            return;
        }

        ((MainActivity) activity).askToDeleteBackup(backup.getDataId(), characterName, dialog -> {
            backup_names.remove(intTag);
            customAdapter.notifyDataSetChanged();
        });
    };

    @NonNull
    @Override
    public Dialog onCreateDialog(final Bundle bundle) {
        final FragmentActivity activity = getActivity();
        final AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(activity, R.style.CharacterDialog));

        if (activity != null) {
            final View viewInflate = activity.getLayoutInflater().inflate(R.layout.character_select_dialog, null);

            builder.setView(viewInflate);

            final MainActivity mainActivity = (MainActivity) activity;

            backupInfo = mainActivity.getBackupInfo();
            backup_names = mainActivity.getBackupNames(backupInfo);

            customAdapter = new CustomAdapter(mainActivity, R.layout.custom_list_item, R.id.text1, backup_names);

            character_listView = viewInflate.findViewById(R.id.character_listView);
            character_listView.setAdapter(customAdapter);
            character_listView.setOnItemClickListener(characterSelectedListener);
        }

        builder.setPositiveButton(R.string.alert_dialog_cancel, (dialog, which) -> dismiss());

        return builder.create();
    }

    private class CustomAdapter extends ArrayAdapter<String> {
        private final int textViewId;

        public CustomAdapter(Context context, int resource, int textViewResourceId, List<String> objects) {
            super(context, resource, textViewResourceId, objects);
            this.textViewId = textViewResourceId;
        }

        @NonNull
        @Override
        public View getView(
            final int position,
            final View convertView,
            @NonNull final ViewGroup parent
        ) {
            final View view = super.getView(position, convertView, parent);
            final Typeface typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL);

            final TextView textView1 = view.findViewById(textViewId);
            if (textView1 != null) {
                textView1.setTypeface(typeface);
            } else {
                Log.d(TAG, "Cannot find view with id: " + textViewId);
            }

            final TextView textView2 = view.findViewById(R.id.delete1);
            if (textView2 != null) {
                textView2.setTypeface(typeface);
                textView2.setTag(position);
                textView2.setOnClickListener(deleteCharacterClickListener);
            } else {
                Log.d(TAG, "Cannot find view with id: " + R.id.delete1);
            }

            return view;
        }
    }
}
