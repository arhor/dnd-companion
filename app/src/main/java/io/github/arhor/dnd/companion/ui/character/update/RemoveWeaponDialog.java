package io.github.arhor.dnd.companion.ui.character.update;

import android.app.AlertDialog;
import android.app.Dialog;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.ui.MainActivity;

public class RemoveWeaponDialog extends DialogFragment {
    TextView removed_textView;
    public String weaponName;
    public int weaponNumber;

    @NonNull
    @Override
    public Dialog onCreateDialog(Bundle bundle) {
        MainActivity mainActivity = (MainActivity) requireActivity();
        AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(mainActivity, R.style.CharacterDialog));
        View viewInflate = mainActivity.getLayoutInflater().inflate(R.layout.remove_weapon_dialog, null);
        builder.setView(viewInflate);
        TextView textView = viewInflate.findViewById(R.id.removed_weapon_name_textView);
        this.removed_textView = textView;
        textView.setText(getString(R.string.remove_weapon_confirmation, this.weaponName));
        mainActivity.setTextStyle(this.removed_textView, 1);
        builder.setPositiveButton(R.string.alert_dialog_remove, (dialogInterface, i) -> RemoveWeaponDialog.this.removeWeapon());
        builder.setNegativeButton(R.string.alert_dialog_cancel, (dialogInterface, i) -> {});
        return builder.create();
    }

    public void removeWeapon() {
        ((MainActivity) requireActivity()).removeWeapon(this.weaponNumber);
    }
}
