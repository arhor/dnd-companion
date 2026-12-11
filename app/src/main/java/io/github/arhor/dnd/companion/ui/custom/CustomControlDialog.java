package io.github.arhor.dnd.companion.ui.custom;

import static android.content.Context.LAYOUT_INFLATER_SERVICE;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;

import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.domain.CustomListContainer;
import io.github.arhor.dnd.companion.domain.CustomManager;
import io.github.arhor.dnd.companion.ui.MainActivity;

@SuppressLint("InflateParams")
public class CustomControlDialog extends DialogFragment {
    public CustomListContainer container;
    public CustomManager customManager;

    private CustomAdapter customAdapter;
    private boolean change = false;
    private final List<DataString> customList = new ArrayList<>();

    public final View.OnClickListener deleteDataClickListener = view -> {
        if (container != null && view.getTag() instanceof Integer tag) {
            final int type = tag / 1000;
            final int position = tag % 1000;
            final String name = container.getNameOfTypeAndPosition(type, position);

            new AlertDialog.Builder(getActivity())
                .setTitle("Remove " + name + "?")
                .setPositiveButton(R.string.alert_dialog_remove, (dialog, which) -> onAlertDialogRemoveClick(type, position))
                .setNegativeButton(R.string.alert_dialog_cancel, (dialog, which) -> {})
                .create()
                .show();
        }
    };

    @NonNull
    @Override
    public Dialog onCreateDialog(final Bundle bundle) {
        final FragmentActivity activity = getActivity();
        final AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(activity, R.style.CharacterDialog));

        if (activity instanceof MainActivity mainActivity) {
            final View viewInflate = activity.getLayoutInflater().inflate(R.layout.character_select_dialog, null);
            builder.setView(viewInflate);
            buildCustomList();
            customAdapter = new CustomAdapter(mainActivity, R.layout.custom_list_item, R.id.text1, customList);
            final ListView characterListView = viewInflate.findViewById(R.id.character_listView);
            characterListView.setAdapter(customAdapter);
            builder.setTitle("Custom Data");
        }
        return builder.create();
    }

    @Override
    public void onDismiss(@NonNull final DialogInterface dialog) {
        if (change && customManager != null) {
            if (customManager.fragmentActivity instanceof MainActivity activity) {
                Optional.ofNullable(customManager.importedLists)
                    .map(CustomListContainer::getListContainerAsJSONObject)
                    .map(JSONObject::toString)
                    .ifPresent(activity.dbTools::updateCustomJSONString);
            }
            customManager.combineCustomLists();
        }
        super.onDismiss(dialog);
    }

    private void onAlertDialogRemoveClick(final int type, final int position) {
        container.removeObjectOfTypeAndPosition(type, position);
        change = true;
        buildCustomList();
        customAdapter.notifyDataSetChanged();
    }

    private void buildCustomList() {
        if (container == null) {
            return;
        }
        customList.clear();

        addTitledItems(container.backgrounds, "Backgrounds", 0, it -> it.name);
        addTitledItems(container.races, "Races", 1, it -> it.name);
        addTitledItems(container.subraces, "Subraces", 2, it -> it.name);
        addTitledItems(container.classes, "Classes", 3, it -> it.name);
        addTitledItems(container.archetypes, "Archetypes", 4, it -> it.name);
        addTitledItems(container.sharedFeatures, "Shared Features", 5, it -> it.name);
        addTitledItems(container.sharedFeatureMenus, "Shared Feature Menus", 6, it -> it.name);
        addTitledItems(container.feats, "Feats", 7, it -> it.name);
        addTitledItems(container.weapons, "Weapons", 8, it -> it.name);
    }

    private <T> void addTitledItems(
        final List<T> items,
        final String title,
        final int type,
        final Function<T, String> nameExtractor
    ) {
        if (!items.isEmpty()) {
            customList.add(new DataTitle(title));

            for (int i = 0; i < items.size(); i++) {
                final T item = items.get(i);
                final String name = nameExtractor.apply(item);
                final DataString string = new DataString(name, type, i);

                customList.add(string);
            }
        }
    }

    private class CustomAdapter extends ArrayAdapter<DataString> {
        int textViewResourceId;

        public CustomAdapter(
            final Context context,
            final int resource,
            final int textViewResourceId,
            final List<DataString> objects
        ) {
            super(context, resource, textViewResourceId, objects);
            this.textViewResourceId = textViewResourceId;
        }

        @NonNull
        @Override
        public View getView(
            final int position,
            final View convertView,
            @NonNull final ViewGroup parent
        ) {
            View resultView = convertView;

            final DataString item = getItem(position);
            final Context ctx = getContext();

            if (item != null && ctx.getSystemService(LAYOUT_INFLATER_SERVICE) instanceof LayoutInflater inflater) {
                final Typeface typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL);

                if (item.isTitle()) {
                    resultView = inflater.inflate(R.layout.simple_centered_list_item, null);

                    final TextView textView = convertView.findViewById(R.id.text1);
                    textView.setTypeface(typeface);
                    textView.setText(item.string);
                } else {
                    resultView = inflater.inflate(R.layout.custom_list_item, null);

                    final TextView textView1 = convertView.findViewById(textViewResourceId);
                    textView1.setTypeface(typeface);
                    textView1.setText(item.string);

                    final TextView textView2 = convertView.findViewById(R.id.delete1);
                    textView2.setTypeface(typeface);
                    textView2.setTag((item.type * 1000) + item.position);
                    textView2.setOnClickListener(deleteDataClickListener);
                }
            }
            return resultView;
        }
    }

    private static class DataString {
        String string;
        int type;
        int position;

        public DataString(final String string) {
            this.string = string;
            this.type = 0;
            this.position = 0;
        }

        public DataString(final String string, final int type, final int position) {
            this.string = string;
            this.type = type;
            this.position = position;
        }

        public boolean isTitle() {
            return false;
        }
    }

    private static class DataTitle extends DataString {
        public DataTitle(final String string) {
            super(string);
            this.type = -1;
        }

        @Override
        public boolean isTitle() {
            return true;
        }
    }
}
