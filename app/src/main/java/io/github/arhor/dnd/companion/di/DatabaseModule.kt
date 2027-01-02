package io.github.arhor.dnd.companion.di

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import io.github.arhor.dnd.companion.data.legacy.LegacyDatabaseImporter
import io.github.arhor.dnd.companion.data.local.database.CharacterDatabase
import io.github.arhor.dnd.companion.data.local.database.converter.CharacterSnapshotConverter
import io.github.arhor.dnd.companion.data.local.database.dao.CharacterBackupDao
import io.github.arhor.dnd.companion.data.local.database.dao.CharacterDao
import kotlinx.serialization.json.Json
import java.time.Clock
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun provideJson(): Json = Json {
        encodeDefaults = true
        ignoreUnknownKeys = true
    }

    @Provides
    @Singleton
    fun provideClock(): Clock = Clock.systemUTC()

    @Provides
    @Singleton
    fun provideCharacterDatabase(
        @ApplicationContext context: Context,
        converter: CharacterSnapshotConverter,
        legacyDatabaseImporter: LegacyDatabaseImporter,
    ): CharacterDatabase = Room.databaseBuilder(
        context,
        CharacterDatabase::class.java,
        "dnd-companion.db",
    )
        .addTypeConverter(converter)
        .build()
        .also(legacyDatabaseImporter::importIfNeeded)

    @Provides
    fun provideCharacterDao(database: CharacterDatabase): CharacterDao = database.characterDao()

    @Provides
    fun provideCharacterBackupDao(database: CharacterDatabase): CharacterBackupDao =
        database.characterBackupDao()
}
