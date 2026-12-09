package io.github.arhor.dnd.companion.ui;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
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

public class CharacterSelectDialog extends DialogFragment {
    CustomAdapter customAdapter;
    ListView character_listView;
    List<String> character_names;

    private final AdapterView.OnItemClickListener characterSelectedListener = (parent, view, position, id) -> {
        final FragmentActivity activity = getActivity();

        if (activity instanceof MainActivity) {
            ((MainActivity) activity).setCurrentCharacter(position);
        }
        dismiss();
    };
    private final View.OnClickListener deleteCharacterClickListener = view -> {
        final FragmentActivity activity = getActivity();
        final Object tag = view.getTag();

        if (activity instanceof MainActivity && tag instanceof Integer) {
            final int characterNumber = (Integer) tag;
            final MainActivity mainActivity = (MainActivity) activity;

            mainActivity.askToDelete(characterNumber, character_names.get(characterNumber), dialog -> {
                character_names.remove(characterNumber);
                customAdapter.notifyDataSetChanged();
            });
        }
    };

    @NonNull
    @Override
    public Dialog onCreateDialog(final Bundle bundle) {
        final FragmentActivity activity = getActivity();
        final AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(activity, R.style.CharacterDialog));

        if (activity instanceof MainActivity) {
            final MainActivity mainActivity = (MainActivity) activity;
            final View viewInflate = mainActivity.getLayoutInflater().inflate(R.layout.character_select_dialog, null);

            builder.setView(viewInflate);

            character_names = mainActivity.getCharacterNames();
            customAdapter = new CustomAdapter(mainActivity, R.layout.custom_list_item, R.id.text1, this.character_names);
            character_listView = viewInflate.findViewById(R.id.character_listView);
            character_listView.setAdapter(customAdapter);
            character_listView.setOnItemClickListener(characterSelectedListener);

            builder.setPositiveButton(R.string.alert_dialog_new, (dialog, which) -> newCharacter());
        }
        return builder.create();
    }

    public void newCharacter() {
        FragmentActivity activity = getActivity();
        if (activity instanceof MainActivity) {
            ((MainActivity) activity).createNewCharacter(true);
        }
    }

    private class CustomAdapter extends ArrayAdapter<String> {
        int textField;

        public CustomAdapter(Context context, int i, int i2, List<String> list) {
            super(context, i, i2, list);
            this.textField = i2;
        }

        @NonNull
        @Override
        public View getView(final int position, final View convertView, @NonNull final ViewGroup parent) {
            final View view = super.getView(position, convertView, parent);
            final Typeface typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL);

            final TextView textView1 = view.findViewById(textField);
            textView1.setTypeface(typeface);

            final TextView textView2 = view.findViewById(R.id.delete1);
            textView2.setTypeface(typeface);
            textView2.setTag(position);
            textView2.setOnClickListener(deleteCharacterClickListener);

            return view;
        }
    }
}
