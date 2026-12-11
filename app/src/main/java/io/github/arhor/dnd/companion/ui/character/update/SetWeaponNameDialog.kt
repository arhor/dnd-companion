package io.github.arhor.dnd.companion.ui.character.update

import android.app.AlertDialog
import android.app.Dialog
import android.content.Context
import android.graphics.Typeface
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.ContextThemeWrapper
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.AdapterView.OnItemSelectedListener
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import androidx.fragment.app.DialogFragment
import io.github.arhor.dnd.companion.R
import io.github.arhor.dnd.companion.ui.MainActivity

fun interface SimpleOnItemSelectedListener : OnItemSelectedListener {
    override fun onNothingSelected(parent: AdapterView<*>?) {}
}

class SetWeaponNameDialog : DialogFragment() {
    var weaponNumber: Int = 0

    private var abilityModCode = 0
    private var weaponDamageType = 0
    private var weaponHandedType = 0
    private var weaponRangeType = 0
    private var weaponName: String? = null
    private var weaponNameEdittext: EditText? = null
    private var weaponRange: String? = null
    private var weaponRangeEdittext: EditText? = null

    private val weaponNameChangeListener = object : TextWatcher {
        override fun afterTextChanged(editable: Editable?) {}

        override fun beforeTextChanged(text: CharSequence, start: Int, count: Int, after: Int) {}

        override fun onTextChanged(text: CharSequence, start: Int, before: Int, count: Int) {
            val input = try {
                text.toString()
            } catch (_: NumberFormatException) {
                ""
            }
            weaponNameEdittext?.text?.let {
                if (it.contentEquals(input)) {
                    weaponName = input
                    return
                }
            }
            weaponRangeEdittext?.text?.let {
                if (it.contentEquals(input)) {
                    weaponRange = input
                    return
                }
            }
        }
    }

    private val abilityItemSelectedListener = SimpleOnItemSelectedListener { _, _, position, _ ->
        abilityModCode = position - 1
    }
    private val damageTypeItemSelectedListener = SimpleOnItemSelectedListener { _, _, position, _ ->
        weaponDamageType = position - 1
    }
    private val rangeTypeItemSelectedListener = SimpleOnItemSelectedListener { _, _, position, _ ->
        weaponRangeType = position
    }
    private val handedItemSelectedListener = SimpleOnItemSelectedListener { _, _, position, _ ->
        weaponHandedType = position
    }

    override fun onCreateDialog(bundle: Bundle?): Dialog {
        val activity = getActivity()
        val builder = AlertDialog.Builder(ContextThemeWrapper(activity, R.style.CharacterDialog))

        if (activity is MainActivity) {
            val viewInflate = activity.layoutInflater.inflate(R.layout.set_weapon_name_dialog, null)

            builder.setView(viewInflate)

            val abilitySpinner = viewInflate.findViewById<Spinner>(R.id.ability_spinner).apply {
                setAdapter(
                    CustomAdapter(
                        context = activity,
                        resource = R.layout.simpler_spinner_item,
                        objects = arrayListOf("", *resources.getStringArray(R.array.ability_array)),
                    ) {
                        setDropDownViewResource(R.layout.simpler_spinner_dropdown_item)
                    },
                )
            }

            val damageTypeSpinner = viewInflate.findViewById<Spinner>(R.id.damage_type_spinner).apply {
                setAdapter(
                    CustomAdapter(
                        context = activity,
                        resource = R.layout.simpler_spinner_item,
                        objects = arrayListOf("", *resources.getStringArray(R.array.damage_type_array)),
                    ) {
                        setDropDownViewResource(R.layout.simpler_spinner_dropdown_item)
                    }
                )
            }

            val rangeTypeSpinner = viewInflate.findViewById<Spinner>(R.id.range_type_spinner).apply {
                setAdapter(
                    CustomAdapter(
                        context = activity,
                        resource = R.layout.simpler_spinner_item,
                        objects = arrayListOf("", "Melee", "Ranged")
                    ) {
                        setDropDownViewResource(R.layout.simpler_spinner_dropdown_item)
                    }
                )
            }

            val handedSpinner = viewInflate.findViewById<Spinner>(R.id.handed_spinner).apply {
                setAdapter(
                    CustomAdapter(
                        context = activity,
                        resource = R.layout.simpler_spinner_item,
                        objects = arrayListOf("", "One Handed", "Two Handed")
                    ) {
                        setDropDownViewResource(R.layout.simpler_spinner_dropdown_item)
                    }
                )
            }

            weaponNameEdittext = viewInflate.findViewById<EditText?>(R.id.weapon_name_editText)
            weaponRangeEdittext = viewInflate.findViewById<EditText?>(R.id.weapon_range_editText)

            for (resourceId in arrayOf(
                R.id.name_label_textView,
                R.id.range_label_textView,
                R.id.damage_type_label_textView,
                R.id.ability_label_textView,
                R.id.range_type_label_textView,
                R.id.handed_label_textView,
            )) {
                val view = viewInflate.findViewById<TextView>(resourceId)
                if (view != null) {
                    activity.setTextStyle(view, 0)
                }
            }

            val weapons = activity.allData.weaponList
            val weapon = weapons.getWeapon(weaponNumber)

            weaponName = weapon.name
            weaponRange = weapon.range

            weaponDamageType = weapon.damageType.takeIf { it in 0..12 } ?: -1

            abilityModCode = weapon.abilityCode.takeIf { it >= -1 && it <= 5 } ?: -1

            weaponRangeType = weapon.rangeType
            weaponHandedType = weapon.handedType

            weaponNameEdittext?.let {
                it.setText(weaponName)
                it.addTextChangedListener(weaponNameChangeListener)
            }

            weaponRangeEdittext?.let {
                it.setText(weaponRange)
                it.addTextChangedListener(weaponNameChangeListener)
            }

            abilitySpinner.setSelection(abilityModCode + 1)
            abilitySpinner.onItemSelectedListener = abilityItemSelectedListener

            damageTypeSpinner.setSelection(weaponDamageType + 1)
            damageTypeSpinner.onItemSelectedListener = damageTypeItemSelectedListener

            rangeTypeSpinner.setSelection(weaponRangeType)
            rangeTypeSpinner.onItemSelectedListener = rangeTypeItemSelectedListener

            handedSpinner.setSelection(weaponHandedType)
            handedSpinner.onItemSelectedListener = handedItemSelectedListener
        }

        builder.setPositiveButton(R.string.alert_dialog_ok) { _, _ -> setName() }

        return builder.create()
    }

    private class CustomAdapter(
        context: Context,
        resource: Int,
        objects: MutableList<String?>,
        initialize: CustomAdapter.() -> Unit,
    ) : ArrayAdapter<String?>(context, resource, objects) {

        init {
            initialize(this)
        }

        override fun getView(position: Int, convertView: View?, parent: ViewGroup): View =
            super.getView(position, convertView, parent).also {
                if (it is TextView) {
                    it.setTypeface(Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL))
                }
            }
    }

    fun setName() {
        (activity as? MainActivity)?.run {
            allData.weaponList.let {
                it.setWeaponName(weaponNumber, weaponName)
                it.setWeaponRange(weaponNumber, weaponRange)
                it.setWeaponDamageType(weaponNumber, weaponDamageType)
                it.setWeaponAbility(weaponNumber, abilityModCode)
                it.setWeaponRangeType(weaponNumber, weaponRangeType)
                it.setWeaponHandedType(weaponNumber, weaponHandedType)
            }
            updateOffenseFragment(true)
        }
    }
}
