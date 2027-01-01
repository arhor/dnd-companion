package io.github.arhor.dnd.companion.ui.character.update

import android.app.AlertDialog
import android.app.Dialog
import android.os.Bundle
import android.view.ContextThemeWrapper
import android.view.ViewGroup
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupProperties
import androidx.fragment.app.DialogFragment
import io.github.arhor.dnd.companion.R
import io.github.arhor.dnd.companion.ui.MainActivity

class SetWeaponNameDialog : DialogFragment() {
    var weaponNumber: Int = 0

    private val abilityModCode = mutableIntStateOf(0)
    private val weaponDamageType = mutableIntStateOf(0)
    private val weaponHandedType = mutableIntStateOf(0)
    private val weaponRangeType = mutableIntStateOf(0)
    private val weaponName = mutableStateOf("")
    private val weaponRange = mutableStateOf("")

    override fun onCreateDialog(bundle: Bundle?): Dialog {
        val activity = getActivity()
        val builder = AlertDialog.Builder(ContextThemeWrapper(activity, R.style.CharacterDialog))

        if (activity is MainActivity) {
            val weapon = activity.currentCharacter()!!.weaponList.getWeapon(weaponNumber)
            weaponName.value = weapon.name ?: ""
            weaponRange.value = weapon.range ?: ""
            weaponDamageType.intValue = weapon.damageType.takeIf { it in 0..12 } ?: -1
            abilityModCode.intValue = weapon.abilityCode.takeIf { it in -1..5 } ?: -1
            weaponRangeType.intValue = weapon.rangeType.coerceIn(0, 2)
            weaponHandedType.intValue = weapon.handedType.coerceIn(0, 2)

            builder.setView(
                ComposeView(activity).apply {
                    setContent {
                        SetWeaponNameDialogContent(
                            weaponName = weaponName,
                            weaponRange = weaponRange,
                            damageType = weaponDamageType,
                            abilityCode = abilityModCode,
                            rangeType = weaponRangeType,
                            handedType = weaponHandedType,
                            abilities = listOf("", *resources.getStringArray(R.array.ability_array)),
                            damageTypes = listOf("", *resources.getStringArray(R.array.damage_type_array)),
                        )
                    }
                    layoutParams = ViewGroup.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT,
                    )
                },
            )
        }

        builder.setPositiveButton(R.string.alert_dialog_ok) { _, _ -> setName() }
        return builder.create()
    }

    fun setName() {
        (activity as? MainActivity)?.run {
            currentCharacter().weaponList.let {
                it.setWeaponName(weaponNumber, weaponName.value)
                it.setWeaponRange(weaponNumber, weaponRange.value)
                it.setWeaponDamageType(weaponNumber, weaponDamageType.intValue)
                it.setWeaponAbility(weaponNumber, abilityModCode.intValue)
                it.setWeaponRangeType(weaponNumber, weaponRangeType.intValue)
                it.setWeaponHandedType(weaponNumber, weaponHandedType.intValue)
            }
            updateOffenseFragment(true)
        }
    }
}

@Composable
fun SetWeaponNameDialogContent(
    weaponName: MutableState<String>,
    weaponRange: MutableState<String>,
    damageType: MutableState<Int>,
    abilityCode: MutableState<Int>,
    rangeType: MutableState<Int>,
    handedType: MutableState<Int>,
    abilities: List<String>,
    damageTypes: List<String>,
) {
    val weaponNameLabel = stringResource(R.string.weapon_name)
    val rangeLabel = stringResource(R.string.range)
    val damageTypeLabel = stringResource(R.string.damage_type_label)
    val attackAbilityLabel = stringResource(R.string.attack_ability_label)
    val rangedTypeLabel = stringResource(R.string.ranged_type_label)
    val handedTypeLabel = stringResource(R.string.handed_type_label)

    Column(
        modifier = Modifier
            .wrapContentWidth(Alignment.CenterHorizontally),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            LabeledWeaponInput(
                value = weaponName.value,
                onValueChange = { weaponName.value = it },
                label = weaponNameLabel,
                width = 160.dp,
                capitalization = KeyboardCapitalization.Words,
            )
            LabeledWeaponInput(
                value = weaponRange.value,
                onValueChange = { weaponRange.value = it },
                label = rangeLabel,
                width = 80.dp,
                capitalization = KeyboardCapitalization.None,
            )
        }

        WeaponOptionRow(damageTypeLabel, damageTypes, damageType, selectionOffset = -1)
        WeaponOptionRow(attackAbilityLabel, abilities, abilityCode, selectionOffset = -1)
        WeaponOptionRow(
            rangedTypeLabel,
            listOf("", stringResource(R.string.melee), stringResource(R.string.ranged)),
            rangeType,
        )
        WeaponOptionRow(
            handedTypeLabel,
            listOf("", stringResource(R.string.one_handed), stringResource(R.string.two_handed)),
            handedType,
        )
    }
}

@Composable
private fun LabeledWeaponInput(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    width: androidx.compose.ui.unit.Dp,
    capitalization: KeyboardCapitalization,
) {
    val focusManager = LocalFocusManager.current
    Column(
        modifier = Modifier.width(width),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp, vertical = 4.dp)
                .drawBehind {
                    val y = size.height - 1.dp.toPx()
                    drawLine(Color.Gray, Offset(0f, y), Offset(size.width, y), 1.dp.toPx())
                },
            singleLine = true,
            textStyle = TextStyle(
                color = Color.Black,
                fontSize = 18.sp,
                textAlign = TextAlign.Center,
            ),
            keyboardOptions = KeyboardOptions(
                capitalization = capitalization,
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Done,
            ),
            keyboardActions = KeyboardActions(onDone = { focusManager.clearFocus() }),
        )
        BasicText(
            text = label,
            style = TextStyle(
                color = Color.Black,
                fontSize = 14.sp,
            ),
            modifier = Modifier.padding(top = 2.dp, bottom = 8.dp),
        )
    }
}

@Composable
private fun WeaponOptionRow(
    label: String,
    options: List<String>,
    selectedValue: MutableState<Int>,
    selectionOffset: Int = 0,
) {
    Row(
            modifier = Modifier.wrapContentWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        BasicText(
            text = label,
            style = TextStyle(
                color = Color.Black,
                fontSize = 14.sp,
            ),
            modifier = Modifier
                .width(94.dp)
                .padding(top = 10.dp),
        )
        WeaponDropdown(
            options = options,
            selectedIndex = (selectedValue.value - selectionOffset).coerceIn(options.indices),
            onSelection = { selectedValue.value = it + selectionOffset },
        )
    }
}

@Composable
private fun WeaponDropdown(
    options: List<String>,
    selectedIndex: Int,
    onSelection: (Int) -> Unit,
) {
    val expanded = remember { mutableStateOf(false) }
    val menuOffset = with(LocalDensity.current) { IntOffset(0, 40.dp.roundToPx()) }
    Box {
        Row(
            modifier = Modifier
                .clickable(role = Role.Button) { expanded.value = true }
                .padding(start = 4.dp, end = 8.dp, top = 8.dp, bottom = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            BasicText(
                text = options[selectedIndex],
                style = TextStyle(color = Color.Black, fontSize = 14.sp, fontFamily = FontFamily.SansSerif),
            )
            Box(
                modifier = Modifier
                    .padding(start = 8.dp)
                    .width(12.dp)
                    .height(8.dp)
                    .drawBehind {
                        val path = Path().apply {
                            moveTo(0f, 0f)
                            lineTo(size.width / 2f, size.height)
                            lineTo(size.width, 0f)
                        }
                        drawPath(path, Color.DarkGray, style = Stroke(width = 1.5.dp.toPx()))
                    },
            )
        }
        if (expanded.value) {
            Popup(
                alignment = Alignment.TopStart,
                offset = menuOffset,
                onDismissRequest = { expanded.value = false },
                properties = PopupProperties(focusable = true),
            ) {
                Column(
                    modifier = Modifier
                        .wrapContentWidth()
                        .shadow(8.dp)
                        .background(Color.White),
                ) {
                    options.forEachIndexed { index, option ->
                        BasicText(
                            text = option,
                            style = TextStyle(
                                color = Color.Black,
                                fontSize = 14.sp,
                                fontFamily = FontFamily.SansSerif,
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable(role = Role.Button) {
                                    onSelection(index)
                                    expanded.value = false
                                }
                                .padding(horizontal = 16.dp, vertical = 10.dp),
                        )
                    }
                }
            }
        }
    }
}
