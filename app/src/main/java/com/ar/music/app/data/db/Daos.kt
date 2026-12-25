package com.ar.music.app.data.db

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface TrackDao {
    @Query("SELECT * FROM tracks WHERE id IN (:ids)")
    suspend fun byIds(ids: List<String>): List<TrackEntity>

    @Query("SELECT COUNT(*) FROM tracks")
    suspend fun count(): Int

    @Query("SELECT * FROM tracks")
    fun observeAll(): Flow<List<TrackEntity>>

    @Query("DELETE FROM tracks WHERE id NOT IN (:ids) AND id NOT IN (SELECT trackId FROM downloads)")
    suspend fun prune(ids: List<String>)

    @Upsert
    suspend fun upsert(track: TrackEntity)

    @Upsert
    suspend fun upsertAll(tracks: List<TrackEntity>)
}

@Dao
interface DownloadDao {
    @Query("SELECT * FROM downloads WHERE trackId = :trackId")
    suspend fun byTrackId(trackId: String): DownloadEntity?

    @Query("DELETE FROM downloads WHERE trackId = :trackId")
    suspend fun delete(trackId: String)

    @Query("SELECT * FROM downloads ORDER BY createdAt DESC")
    fun observeAll(): Flow<List<DownloadEntity>>

    @Upsert
    suspend fun upsert(download: DownloadEntity)
}

@Dao
interface PlaylistDao {
    @Query("DELETE FROM user_playlists WHERE id = :id")
    suspend fun delete(id: String)

    @Query("SELECT * FROM user_playlists ORDER BY createdAt DESC")
    fun observeAll(): Flow<List<PlaylistEntity>>

    @Upsert
    suspend fun upsert(playlist: PlaylistEntity)
}

@Dao
interface ProfileDao {
    @Query("DELETE FROM profiles WHERE id = :id")
    suspend fun delete(id: String)

    @Query("SELECT * FROM profiles WHERE id = :id")
    suspend fun findById(id: String): ProfileEntity?

    @Query("SELECT * FROM profiles WHERE username = :username LIMIT 1")
    suspend fun findByUsername(username: String): ProfileEntity?

    @Query("SELECT * FROM profiles ORDER BY createdAt ASC")
    fun observeAll(): Flow<List<ProfileEntity>>

    @Upsert
    suspend fun upsert(profile: ProfileEntity)
}
