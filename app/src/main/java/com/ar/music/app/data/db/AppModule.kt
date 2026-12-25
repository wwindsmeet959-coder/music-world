package com.ar.music.app.data.db

import android.content.Context
import androidx.room.Room
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    private val MIGRATION_1_2 = object : Migration(1, 2) {
        override fun migrate(db: SupportSQLiteDatabase) {
            db.execSQL(
                "CREATE TABLE IF NOT EXISTS `profiles` (`id` TEXT NOT NULL, `username` TEXT NOT NULL, `displayName` TEXT NOT NULL, `bio` TEXT NOT NULL, `location` TEXT NOT NULL, `avatarFile` TEXT, `themeKey` TEXT NOT NULL, `genresJson` TEXT NOT NULL, `artistsJson` TEXT NOT NULL, `isPrivate` INTEGER NOT NULL, `showListeningHistory` INTEGER NOT NULL, `showRecentlyPlayed` INTEGER NOT NULL, `showProfilePicture` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL, PRIMARY KEY(`id`))"
            )
        }
    }

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): ArDatabase =
        Room.databaseBuilder(context, ArDatabase::class.java, ArDatabase.NAME)
            .addMigrations(MIGRATION_1_2)
            .build()

    @Provides
    @Singleton
    fun provideTrackDao(db: ArDatabase): TrackDao = db.trackDao()

    @Provides
    @Singleton
    fun provideDownloadDao(db: ArDatabase): DownloadDao = db.downloadDao()

    @Provides
    @Singleton
    fun providePlaylistDao(db: ArDatabase): PlaylistDao = db.playlistDao()

    @Provides
    @Singleton
    fun provideProfileDao(db: ArDatabase): ProfileDao = db.profileDao()
}
