package io.github.arhor.dnd.companion.data.legacy

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CharacterSelectionStore @Inject constructor(
    @ApplicationContext context: Context,
) {
    private val preferences = context.getSharedPreferences(
        "FifthEditionCharacterSheetPreferences",
        Context.MODE_PRIVATE,
    )

    var selectedCharacterId: Long?
        get() = preferences.getLong(KEY_SELECTED_CHARACTER_ID, NO_SELECTION)
            .takeIf { it != NO_SELECTION }
        set(value) {
            preferences.edit()
                .putLong(KEY_SELECTED_CHARACTER_ID, value ?: NO_SELECTION)
                .apply()
        }

    private companion object {
        const val KEY_SELECTED_CHARACTER_ID = "selectedCharacterId"
        const val NO_SELECTION = -1L
    }
}
