package io.github.arhor.dnd.companion.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView

@Composable
internal fun MainActivityContent(activity: MainActivity) {
    AndroidView(
        factory = { activity.takeLegacyContentView() },
        modifier = Modifier.fillMaxSize(),
    )
}
