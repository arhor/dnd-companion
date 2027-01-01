package io.github.arhor.dnd.companion.ui.character.update

import android.app.AlertDialog
import android.app.Dialog
import android.os.Bundle
import android.view.ContextThemeWrapper
import android.view.ViewGroup
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.fragment.app.DialogFragment
import io.github.arhor.dnd.companion.R
import io.github.arhor.dnd.companion.ui.MainActivity

class StabilizeDialog : DialogFragment() {
    override fun onCreateDialog(bundle: Bundle?): Dialog {
        val activity = getActivity()
        val builder = AlertDialog.Builder(ContextThemeWrapper(activity, R.style.CharacterDialog))

        if (activity is MainActivity) {
            builder.setView(
                ComposeView(activity).apply {
                    setContent {
                        StabilizeDialogContent(
                            maxHealth = activity.currentCharacter()!!.maxHealth,
                        )
                    }
                    layoutParams = ViewGroup.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT,
                    )
                }
            )
        }

        builder.setPositiveButton(R.string.alert_dialog_apply) { _, _ -> stabilize() }
        builder.setNegativeButton(R.string.alert_dialog_cancel) { _, _ -> }

        return builder.create()
    }

    fun stabilize() {
        (activity as? MainActivity)?.run {
            currentCharacter().also { character ->
                character.deathSaveSuccesses = 0
                character.deathSaveFailures = 0
                character.currentHealth = 1
                character.saveToDB = character.saveToDB or 18
            }
            updateDefenseFragment(true)
        }
    }
}

@Composable
fun StabilizeDialogContent(maxHealth: Int) {
    val healthText = stringResource(R.string.health_current_of_max, 0, maxHealth)
    val titleText = stringResource(R.string.stabilize_character_question)
    val style = TextStyle(
        color = Color.Black,
        fontSize = 14.sp,
        fontWeight = FontWeight.Bold,
    )
    val measurer = rememberTextMeasurer()

    val health = measurer.measure(healthText, style = style)
    val title = measurer.measure(titleText, style = style)

    val horizontalMargin = 10.dp
    val verticalSpace = 4.dp + 10.dp + 4.dp + 10.dp

    Layout(
        content = {},
        modifier = Modifier
            .drawBehind {
                drawText(
                    textLayoutResult = health,
                    topLeft = Offset(
                        x = (size.width - health.size.width) / 2f,
                        y = 4.dp.toPx(),
                    ),
                )
                drawText(
                    textLayoutResult = title,
                    topLeft = Offset(
                        x = (size.width - title.size.width) / 2f,
                        y = 4.dp.toPx() + health.size.height + 4.dp.toPx() + 10.dp.toPx(),
                    ),
                )
            },
    ) { _, constraints ->
        val desiredW = maxOf(health.size.width, title.size.width) + (horizontalMargin * 2f).roundToPx()
        val desiredH = health.size.height + title.size.height + verticalSpace.roundToPx()

        val actualW = desiredW.coerceIn(constraints.minWidth, constraints.maxWidth)
        val actualH = desiredH.coerceIn(constraints.minHeight, constraints.maxHeight)

        layout(width = actualW, height = actualH) {}
    }
}
