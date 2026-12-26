package com.ar.music.app.playback

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.media.AudioManager
import android.os.Build
import android.os.Bundle
import android.os.SystemClock
import androidx.core.content.ContextCompat
import androidx.media3.common.AudioAttributes
import androidx.media3.common.C
import androidx.media3.common.Player
import androidx.media3.common.util.UnstableApi
import androidx.media3.datasource.DefaultDataSource
import androidx.media3.exoplayer.DefaultLoadControl
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory
import androidx.media3.session.DefaultMediaNotificationProvider
import androidx.media3.session.LibraryResult
import androidx.media3.session.MediaLibraryService
import androidx.media3.session.MediaSession
import androidx.media3.session.SessionCommand
import androidx.media3.session.SessionResult
import com.ar.music.app.MainActivity
import com.ar.music.app.R
import com.ar.music.app.data.db.DownloadDao
import com.ar.music.app.data.db.PlaylistDao
import com.ar.music.app.data.db.TrackDao
import com.ar.music.app.data.prefs.UserPrefsStore
import com.ar.music.app.data.remote.ArApi
import com.ar.music.app.data.remote.ReplayGainUtil
import com.ar.music.app.data.remote.StreamResolver
import com.google.common.collect.ImmutableList
import com.google.common.util.concurrent.Futures
import com.google.common.util.concurrent.ListenableFuture
import java.util.concurrent.Callable
import java.util.concurrent.Executors
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import kotlin.math.abs
import kotlin.math.min
import kotlin.math.pow

/**
 * Media3 playback service hosting the [ExoPlayer] and [MediaSession].
 *
 * The player is configured for streaming audio through [ArStreamDataSourceFactory], with media
 * audio attributes, noisy-headphone handling, network wake mode and tuned buffer durations.
 * Repeat, shuffle, playback speed and pitch are controlled through the session's Player
 * interface (e.g. a MediaController); gapless transitions are handled by ExoPlayer. Volume,
 * ReplayGain leveling, skip-silence and crossfade arrive over a custom session command
 * ([SET_AUDIO_SETTINGS]) and are applied here: the effective volume is the listener's base
 * volume times the track's ReplayGain factor times the crossfade fade, so a track change
 * re-levels (and fades) without the controller fighting the ramp.
 */
@OptIn(UnstableApi::class)
@AndroidEntryPoint
class PlaybackService : MediaLibraryService() {

    @Inject
    lateinit var effects: AudioEffectsManager

    @Inject
    lateinit var streamDataSourceFactory: ArStreamDataSourceFactory

    @Inject
    lateinit var resolver: StreamResolver

    @Inject
    lateinit var trackDao: TrackDao

    @Inject
    lateinit var playlistDao: PlaylistDao

    @Inject
    lateinit var downloadDao: DownloadDao

    @Inject
    lateinit var prefs: UserPrefsStore

    @Inject
    lateinit var api: ArApi

    @Inject
    lateinit var downloads: OfflineDownloadManager

    private var player: ExoPlayer? = null
    private var mediaSession: MediaLibraryService.MediaLibrarySession? = null
    private val libraryExecutor = Executors.newCachedThreadPool { r -> Thread(r, "ar-auto-io").apply { isDaemon = true } }

    private val _audioSessionId = MutableStateFlow(0)
    val audioSessionIdFlow: StateFlow<Int> = _audioSessionId.asStateFlow()

    /**
     * Current ExoPlayer audio session id, or 0 before the audio sink is initialized.
     */
    val audioSessionId: Int
        get() = player?.audioSessionId ?: 0

    /**
     * Current ExoPlayer instance, exposed for diagnostics and service-local controls.
     */
    val exoPlayer: ExoPlayer?
        get() = player

    @Volatile
    var crossfadeDurationMs: Int = 0
        private set

    @Volatile
    var gaplessEnabled: Boolean = true
        private set

    // The audio engine's ears: base volume from settings, per-track ReplayGain factor and the
    // crossfade fade, multiplied into the player's volume. See applyVolume.
    @Volatile private var baseVolume = 1f
    @Volatile private var replayGainEnabled = false
    @Volatile private var replayFactor = 1f
    @Volatile private var fadeFactor = 1f
    @Volatile private var transitionAtMs = 0L
    @Volatile private var deviceVolumeAtMax = false
    private var currentBoostMb = 0
    private var lastAppliedBoostMb = 0
    private var lastVolumePollMs = 0L
    private var audioManager: AudioManager? = null
    private var volumeReceiverRegistered = false
    private val volumeReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent?) {
            refreshDeviceVolumeState()
            tickLoudnessBoost(SystemClock.uptimeMillis(), forceCheck = false)
        }
    }
    private val engineScope = CoroutineScope(SupervisorJob() + Dispatchers.Main)

    override fun onCreate() {
        super.onCreate()

        ensureNotificationChannel()
        audioManager = getSystemService(AudioManager::class.java)
        refreshDeviceVolumeState()
        try {
            val filter = IntentFilter(ACTION_VOLUME_CHANGED)
            ContextCompat.registerReceiver(this, volumeReceiver, filter, ContextCompat.RECEIVER_NOT_EXPORTED)
            volumeReceiverRegistered = true
        } catch (_: Throwable) {
            volumeReceiverRegistered = false
        }

        val audioAttributes = AudioAttributes.Builder()
            .setUsage(C.USAGE_MEDIA)
            .setContentType(C.AUDIO_CONTENT_TYPE_MUSIC)
            .build()

        val loadControl = DefaultLoadControl.Builder()
            .setBufferDurationsMs(
                /* minBufferMs = */ 15_000,
                /* maxBufferMs = */ 60_000,
                /* bufferForPlaybackMs = */ 1_500,
                /* bufferForPlaybackAfterRebufferMs = */ 3_000,
            )
            .build()

        val mediaSourceFactory = DefaultMediaSourceFactory(
            DefaultDataSource.Factory(this, streamDataSourceFactory)
        )

        val exoPlayer = ExoPlayer.Builder(this)
            .setMediaSourceFactory(mediaSourceFactory)
            .setAudioAttributes(audioAttributes, /* handleAudioFocus = */ true)
            .setHandleAudioBecomingNoisy(true)
            .setWakeMode(C.WAKE_MODE_NETWORK)
            .setLoadControl(loadControl)
            .build()

        exoPlayer.addListener(object : Player.Listener {
            override fun onAudioSessionIdChanged(audioSessionId: Int) {
                _audioSessionId.value = audioSessionId
                effects.attachSession(audioSessionId)
            }

            override fun onMediaItemTransition(mediaItem: androidx.media3.common.MediaItem?, reason: Int) {
                transitionAtMs = SystemClock.uptimeMillis()
                updateReplayFactor(mediaItem)
                applyVolume()
                val metadata = mediaItem?.mediaMetadata
                com.ar.music.app.widget.MusicWidgetUpdater.onTrackChanged(
                    this@PlaybackService,
                    metadata?.title?.toString(),
                    metadata?.artist?.toString(),
                    metadata?.artworkUri,
                )
            }

            override fun onIsPlayingChanged(isPlaying: Boolean) {
                com.ar.music.app.widget.MusicWidgetUpdater.onPlayingChanged(this@PlaybackService, isPlaying)
                tickLoudnessBoost(SystemClock.uptimeMillis(), forceCheck = true)
            }

            override fun onPlaybackStateChanged(playbackState: Int) {
                if (playbackState == Player.STATE_ENDED) {
                    com.ar.music.app.widget.MusicWidgetUpdater.onPlayingChanged(this@PlaybackService, false)
                }
            }
        })
        engineScope.launch {
            while (isActive) {
                tickCrossfade()
                tickLoudnessBoost(SystemClock.uptimeMillis(), forceCheck = false)
                delay(50)
            }
        }

        player = exoPlayer

        val contentIntent = Intent(this, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_SINGLE_TOP or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }
        val pendingIntent = PendingIntent.getActivity(
            this,
            0,
            contentIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )

        val tree = LibraryTree(this, trackDao, playlistDao, downloadDao, prefs, api, downloads)
        val libraryCallback = object : MediaLibraryService.MediaLibrarySession.Callback {
            override fun onConnect(
                session: MediaSession,
                controller: MediaSession.ControllerInfo,
            ): MediaSession.ConnectionResult {
                val commands = MediaSession.ConnectionResult.DEFAULT_SESSION_COMMANDS
                    .buildUpon()
                    .add(CMD_SET_AUDIO)
                    .build()
                return MediaSession.ConnectionResult.AcceptedResultBuilder(session)
                    .setAvailableSessionCommands(commands)
                    .build()
            }

            override fun onCustomCommand(
                session: MediaSession,
                controller: MediaSession.ControllerInfo,
                command: SessionCommand,
                args: Bundle,
            ): ListenableFuture<SessionResult> {
                if (command.customAction == ACTION_SET_AUDIO) {
                    applyAudioSettings(args)
                }
                return Futures.immediateFuture(SessionResult(SessionResult.RESULT_SUCCESS, Bundle.EMPTY))
            }

            override fun onGetLibraryRoot(
                session: MediaLibraryService.MediaLibrarySession,
                browser: MediaSession.ControllerInfo,
                params: MediaLibraryService.LibraryParams?,
            ): ListenableFuture<LibraryResult<androidx.media3.common.MediaItem>> =
                Futures.immediateFuture(LibraryResult.ofItem(tree.rootItem(), params))

            override fun onGetChildren(
                session: MediaLibraryService.MediaLibrarySession,
                browser: MediaSession.ControllerInfo,
                parentId: String,
                page: Int,
                pageSize: Int,
                params: MediaLibraryService.LibraryParams?,
            ): ListenableFuture<LibraryResult<ImmutableList<androidx.media3.common.MediaItem>>> =
                Futures.submit(Callable {
                    val all = kotlinx.coroutines.runBlocking(Dispatchers.IO) { tree.children(parentId) }
                    val from = (page * pageSize).coerceIn(0, all.size)
                    val to = minOf(from + pageSize, all.size)
                    LibraryResult.ofItemList(all.subList(from, to), params)
                }, libraryExecutor)

            override fun onGetItem(
                session: MediaLibraryService.MediaLibrarySession,
                browser: MediaSession.ControllerInfo,
                mediaId: String,
            ): ListenableFuture<LibraryResult<androidx.media3.common.MediaItem>> =
                Futures.submit(Callable {
                    val item = kotlinx.coroutines.runBlocking(Dispatchers.IO) { tree.item(mediaId) }
                    if (item != null) {
                        LibraryResult.ofItem(item, null)
                    } else {
                        LibraryResult.ofError<androidx.media3.common.MediaItem>(LibraryResult.RESULT_ERROR_NOT_SUPPORTED)
                    }
                }, libraryExecutor)

            override fun onSearch(
                session: MediaLibraryService.MediaLibrarySession,
                browser: MediaSession.ControllerInfo,
                query: String,
                params: MediaLibraryService.LibraryParams?,
            ): ListenableFuture<LibraryResult<Void>> =
                Futures.immediateFuture(LibraryResult.ofVoid(params))

            override fun onGetSearchResult(
                session: MediaLibraryService.MediaLibrarySession,
                browser: MediaSession.ControllerInfo,
                query: String,
                page: Int,
                pageSize: Int,
                params: MediaLibraryService.LibraryParams?,
            ): ListenableFuture<LibraryResult<ImmutableList<androidx.media3.common.MediaItem>>> =
                Futures.submit(Callable {
                    val all = kotlinx.coroutines.runBlocking(Dispatchers.IO) { tree.search(query) }
                    val from = (page * pageSize).coerceIn(0, all.size)
                    val to = minOf(from + pageSize, all.size)
                    LibraryResult.ofItemList(all.subList(from, to), params)
                }, libraryExecutor)
        }
        mediaSession = MediaLibraryService.MediaLibrarySession.Builder(this, exoPlayer, libraryCallback)
            .setSessionActivity(pendingIntent)
            .setId(SESSION_ID)
            .build()

        val notificationProvider = DefaultMediaNotificationProvider.Builder(this)
            .setChannelId(CHANNEL_ID)
            .setNotificationId(NOTIFICATION_ID)
            .build()
        notificationProvider.setSmallIcon(R.drawable.ic_stat_ar)
        setMediaNotificationProvider(notificationProvider)
    }

    override fun onGetSession(controllerInfo: MediaSession.ControllerInfo): MediaLibraryService.MediaLibrarySession? =
        mediaSession

    override fun onTaskRemoved(rootIntent: Intent?) {
        val current = player
        if (current == null ||
            !current.playWhenReady ||
            current.mediaItemCount == 0 ||
            current.playbackState == Player.STATE_ENDED
        ) {
            stopSelf()
        }
    }

    override fun onDestroy() {
        engineScope.cancel()
        if (volumeReceiverRegistered) {
            try {
                unregisterReceiver(volumeReceiver)
            } catch (_: Throwable) {
            }
            volumeReceiverRegistered = false
        }
        if (::effects.isInitialized) {
            effects.applyLoudnessBoost(0)
            effects.detachSession()
        }
        val session = mediaSession
        if (session != null) {
            session.player.release()
            session.release()
        } else {
            player?.release()
        }
        mediaSession = null
        player = null
        _audioSessionId.value = 0
        super.onDestroy()
    }

    // ---- Service-local player controls (also available on the MediaSession's Player) ----

    fun setRepeatMode(mode: Int) {
        player?.repeatMode = mode
    }

    fun setShuffle(enabled: Boolean) {
        player?.shuffleModeEnabled = enabled
    }

    fun setPlaybackSpeed(speed: Float) {
        player?.setPlaybackSpeed(speed.coerceAtLeast(0.25f))
    }

    fun setVolume(volume: Float) {
        baseVolume = volume.coerceIn(0f, 1f)
        applyVolume()
        tickLoudnessBoost(SystemClock.uptimeMillis(), forceCheck = true)
    }

    // ---- The audio engine: volume, ReplayGain, crossfade ------------------------------------

    /** Settings from the controller: base volume, leveling, crossfade length, skip-silence. */
    private fun applyAudioSettings(args: Bundle) {
        baseVolume = args.getFloat(KEY_VOLUME, baseVolume).coerceIn(0f, 1f)
        replayGainEnabled = args.getBoolean(KEY_REPLAY_GAIN, replayGainEnabled)
        crossfadeDurationMs = args.getInt(KEY_CROSSFADE_MS, crossfadeDurationMs).coerceAtLeast(0)
        val skipSilence = args.getBoolean(KEY_SKIP_SILENCE, false)
        try {
            player?.setSkipSilenceEnabled(skipSilence)
        } catch (_: Throwable) {
        }
        updateReplayFactor(player?.currentMediaItem)
        applyVolume()
        tickLoudnessBoost(SystemClock.uptimeMillis(), forceCheck = true)
    }

    private fun refreshDeviceVolumeState() {
        val manager = audioManager ?: return
        deviceVolumeAtMax = try {
            val current = manager.getStreamVolume(AudioManager.STREAM_MUSIC)
            val max = manager.getStreamMaxVolume(AudioManager.STREAM_MUSIC)
            max > 0 && current >= max
        } catch (_: Throwable) {
            false
        }
    }

    /**
     * Automatically boosts playback gain from 100% up to 160% when both device media volume
     * and in-app volume are at maximum. Scales down during crossfade fades and drops immediately
     * when the listener lowers volume.
     */
    private fun tickLoudnessBoost(nowMs: Long, forceCheck: Boolean) {
        if (!::effects.isInitialized) return
        if (forceCheck || nowMs - lastVolumePollMs >= VOLUME_POLL_INTERVAL_MS) {
            lastVolumePollMs = nowMs
            refreshDeviceVolumeState()
        }
        val shouldBoost = deviceVolumeAtMax && baseVolume >= 0.999f && (player?.isPlaying == true)
        val maxGainMb = AudioEffectsManager.MAX_LOUDNESS_GAIN_MB
        currentBoostMb = if (shouldBoost) {
            (currentBoostMb + BOOST_RAMP_STEP_MB).coerceAtMost(maxGainMb)
        } else {
            0
        }
        val effectiveGainMb = (currentBoostMb * fadeFactor).toInt().coerceIn(0, maxGainMb)
        if (effectiveGainMb != lastAppliedBoostMb) {
            lastAppliedBoostMb = effectiveGainMb
            effects.applyLoudnessBoost(effectiveGainMb)
        }
    }

    /** The player's volume: base × this track's leveling × the crossfade fade. */
    private fun applyVolume() {
        val p = player ?: return
        p.volume = (baseVolume * replayFactor * fadeFactor).coerceIn(0f, 1f)
    }

    /**
     * This track's ReplayGain factor from its own loudness: a track measured at [REPLAY_REFERENCE_DB]
     * plays at unity, louder tracks are turned down and quieter ones lifted, clamped so nothing
     * is ever pushed hard either way.
     */
    private fun updateReplayFactor(mediaItem: androidx.media3.common.MediaItem?) {
        replayFactor = if (!replayGainEnabled || mediaItem == null || !::resolver.isInitialized) {
            1f
        } else {
            val videoId = mediaItem.mediaId.removePrefix("ytm-")
            // Try ReplayGain from file tags first; fall back to loudnessDb.
            val rgInfo = ReplayGainUtil.parse(mediaItem.format)
            val rgFactor = if (rgInfo.track?.isValid == true) {
                -rgInfo.track.trackGainDb / 20f
            } else {
                val loudnessDb = resolver.loudnessFor(videoId)
                if (loudnessDb == null) 1f else 10.0.pow((REPLAY_REFERENCE_DB - loudnessDb) / 20.0).toFloat().coerceIn(0.5f, 1.8f)
            }
            rgFactor.coerceIn(0.5f, 1.8f)
        }
    }

    /**
     * The crossfade ramp, ticked every 50 ms: out over the last [crossfadeDurationMs] of a song
     * that has a next (and does not repeat), back in over the same span at the next song's start.
     * One player and one continuous stream, so the blend is a fade through the join rather than
     * an overlap — smooth, gapless in feel, and it can never double the audio.
     */
    private fun tickCrossfade() {
        val p = player ?: return
        val cf = crossfadeDurationMs
        if (cf <= 0) {
            if (fadeFactor != 1f) {
                fadeFactor = 1f
                applyVolume()
            }
            return
        }
        // A one-repeat never crossfades (CrossfadeRules.applies requires a next song).
        if (p.repeatMode == Player.REPEAT_MODE_ONE) {
            if (fadeFactor != 1f) {
                fadeFactor = 1f
                applyVolume()
            }
            return
        }
        var target = 1f
        val sinceTransition = SystemClock.uptimeMillis() - transitionAtMs
        if (transitionAtMs > 0L && sinceTransition in 0 until cf.toLong()) {
            // Equal-power fade for the outgoing song (AETHER's CrossfadeRules.fadeOut).
            val progress = sinceTransition / cf.toLong().toFloat()
            target = min(target, CrossfadeRules.fadeOut(progress))
        }
        val duration = p.duration
        val position = p.currentPosition
        if (p.repeatMode == Player.REPEAT_MODE_OFF && p.hasNextMediaItem() && duration > 0 && position >= 0L) {
            val remaining = duration - position
            if (remaining in 0 until cf.toLong()) {
                target = min(target, remaining.toFloat() / cf)
            }
        }
        if (abs(target - fadeFactor) > 0.01f) {
            fadeFactor = target
            applyVolume()
        }
    }

    fun setCrossfade(durationMs: Int) {
        crossfadeDurationMs = durationMs.coerceAtLeast(0)
    }

    fun setGapless(enabled: Boolean) {
        gaplessEnabled = enabled
    }

    private fun ensureNotificationChannel() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return
        val manager = getSystemService(NotificationManager::class.java) ?: return
        if (manager.getNotificationChannel(CHANNEL_ID) != null) return
        val channel = NotificationChannel(
            CHANNEL_ID,
            CHANNEL_NAME,
            NotificationManager.IMPORTANCE_LOW,
        ).apply {
            description = "Playback controls and now playing information"
            setShowBadge(false)
            lockscreenVisibility = Notification.VISIBILITY_PUBLIC
        }
        manager.createNotificationChannel(channel)
    }

    companion object {
        const val CHANNEL_ID = "ar_music_playback"
        const val CHANNEL_NAME = "Now playing"
        const val NOTIFICATION_ID = 1001
        const val SESSION_ID = "ar-music"

        /** The controller's audio-settings command (base volume, leveling, crossfade, skip-silence). */
        const val ACTION_SET_AUDIO = "com.ar.music.app.SET_AUDIO_SETTINGS"
        const val KEY_VOLUME = "base_volume"
        const val KEY_REPLAY_GAIN = "replay_gain"
        const val KEY_CROSSFADE_MS = "crossfade_ms"
        const val KEY_SKIP_SILENCE = "skip_silence"

        /** Streams measured around this loudness play at unity under ReplayGain. */
        private const val REPLAY_REFERENCE_DB = -9.0
        private const val ACTION_VOLUME_CHANGED = "android.media.VOLUME_CHANGED_ACTION"
        private const val VOLUME_POLL_INTERVAL_MS = 500L
        private const val BOOST_RAMP_STEP_MB = 51

        /** The audio-settings command, advertised to controllers in onConnect. */
        val CMD_SET_AUDIO: SessionCommand = SessionCommand(ACTION_SET_AUDIO, Bundle.EMPTY)

        fun setAudioCommand(
            volume: Float,
            replayGain: Boolean,
            crossfadeMs: Int,
            skipSilence: Boolean,
        ): SessionCommand = CMD_SET_AUDIO

        fun setAudioArgs(
            volume: Float,
            replayGain: Boolean,
            crossfadeMs: Int,
            skipSilence: Boolean,
        ): Bundle = Bundle().apply {
            putFloat(KEY_VOLUME, volume)
            putBoolean(KEY_REPLAY_GAIN, replayGain)
            putInt(KEY_CROSSFADE_MS, crossfadeMs)
            putBoolean(KEY_SKIP_SILENCE, skipSilence)
        }
    }
}
