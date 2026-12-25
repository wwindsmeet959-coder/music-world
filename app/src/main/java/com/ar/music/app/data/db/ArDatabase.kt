package com.ar.music.app.data.db

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [
        TrackEntity::class,
        PlaylistEntity::class,
        DownloadEntity::class,
        ProfileEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class ArDatabase : RoomDatabase() {
    abstract fun downloadDao(): DownloadDao
    abstract fun playlistDao(): PlaylistDao
    abstract fun profileDao(): ProfileDao
    abstract fun trackDao(): TrackDao

    companion object {
        const val NAME = "ar-music-native.db"
    }
}
