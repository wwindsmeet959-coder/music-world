package com.ar.music.app.playback

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Intent
import android.os.Build
import androidx.media3.common.AudioAttributes
import androidx.media3.common.C
import androidx.media3.common.Player
import androidx.media3.common.util.UnstableApi
import androidx.media3.datasource.DefaultDataSource
import androidx.media3.exoplayer.DefaultLoadControl
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory
import androidx.media3.session.DefaultMediaNotificationProvider
import androidx.media3.session.MediaSession
import androidx.media3.session.MediaSessionService
import com.ar.music.app.MainActivity
import com.ar.music.app.R
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

/**
 * Media3 playback service hosting the [ExoPlayer] and [MediaSession].
 *
 * The player is configured for streaming audio through [ArStreamDataSourceFactory], with media
 * audio attributes, noisy-headphone handling, network wake mode and tuned buffer durations.
 * Repeat, shuffle, playback speed and volume are controlled through the session's Player
 * interface (e.g. a MediaController); gapless transitions are handled by ExoPlayer and
 * crossfade duration/gapless flags are exposed for the app's playback settings.
 */
@OptIn(UnstableApi::class)
@AndroidEntryPoint
class PlaybackService : MediaSessionService() {

    @Inject
    lateinit var effects: AudioEffectsManager

    @Inject
    lateinit var streamDataSourceFactory: ArStreamDataSourceFactory

    private var player: ExoPlayer? = null
    private var mediaSession: MediaSession? = null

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

    override fun onCreate() {
        super.onCreate()

        ensureNotificationChannel()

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
        })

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

        mediaSession = MediaSession.Builder(this, exoPlayer)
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

    override fun onGetSession(controllerInfo: MediaSession.ControllerInfo): MediaSession? =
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
        if (::effects.isInitialized) {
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
        player?.volume = volume.coerceIn(0f, 1f)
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
    }
}
