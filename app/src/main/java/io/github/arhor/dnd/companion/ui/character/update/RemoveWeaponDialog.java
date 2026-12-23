package io.github.arhor.dnd.companion.ui.character.update;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;

import io.github.arhor.dnd.companion.R;
import io.github.arhor.dnd.companion.ui.MainActivity;

public class RemoveWeaponDialog extends DialogFragment {
    TextView removed_textView;
    public String weaponName;
    public int weaponNumber;

    public void cancelDialog() {
    }

    @Override
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(getActivity(), R.style.CharacterDialog));
        View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.remove_weapon_dialog, (ViewGroup) null);
        builder.setView(viewInflate);
        MainActivity mainActivity = (MainActivity) getActivity();
        TextView textView = (TextView) viewInflate.findViewById(R.id.removed_weapon_name_textView);
        this.removed_textView = textView;
        textView.setText("Remove " + this.weaponName + "?");
        mainActivity.setTextStyle(this.removed_textView, 1);
        builder.setPositiveButton(R.string.alert_dialog_remove, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                RemoveWeaponDialog.this.removeWeapon();
            }
        });
        builder.setNegativeButton(R.string.alert_dialog_cancel, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                RemoveWeaponDialog.this.cancelDialog();
            }
        });
        return builder.create();
    }

    public void removeWeapon() {
        ((MainActivity) getActivity()).removeWeapon(this.weaponNumber);
    }
}
