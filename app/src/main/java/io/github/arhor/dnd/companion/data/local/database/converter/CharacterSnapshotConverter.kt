package io.github.arhor.dnd.companion.data.local.database.converter

import androidx.room.ProvidedTypeConverter
import androidx.room.TypeConverter
import io.github.arhor.dnd.companion.data.local.database.model.CharacterSnapshot
import kotlinx.serialization.json.Json
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
@ProvidedTypeConverter
class CharacterSnapshotConverter @Inject constructor(
    private val json: Json,
) {
    @TypeConverter
    fun fromSnapshot(snapshot: CharacterSnapshot): String =
        json.encodeToString(CharacterSnapshot.serializer(), snapshot)

    @TypeConverter
    fun toSnapshot(value: String): CharacterSnapshot =
        json.decodeFromString(CharacterSnapshot.serializer(), value)
}
