package io.github.arhor.dnd.companion.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import io.github.arhor.dnd.companion.data.local.database.converter.CharacterSnapshotConverter
import io.github.arhor.dnd.companion.data.local.database.dao.CharacterBackupDao
import io.github.arhor.dnd.companion.data.local.database.dao.CharacterDao
import io.github.arhor.dnd.companion.data.local.database.dao.LegacyImportStateDao
import io.github.arhor.dnd.companion.data.local.database.entity.CharacterBackupEntity
import io.github.arhor.dnd.companion.data.local.database.entity.CharacterEntity
import io.github.arhor.dnd.companion.data.local.database.entity.LegacyImportStateEntity

@Database(
    entities = [
        CharacterEntity::class,
        CharacterBackupEntity::class,
        LegacyImportStateEntity::class,
    ],
    version = 1,
    exportSchema = true,
)
@TypeConverters(CharacterSnapshotConverter::class)
abstract class CharacterDatabase : RoomDatabase() {
    abstract fun characterDao(): CharacterDao
    abstract fun characterBackupDao(): CharacterBackupDao
    abstract fun legacyImportStateDao(): LegacyImportStateDao
}
