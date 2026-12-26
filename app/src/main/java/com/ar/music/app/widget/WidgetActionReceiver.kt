package com.ar.music.app.widget

import android.content.BroadcastReceiver
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import androidx.media3.session.MediaController
import androidx.media3.session.SessionToken
import com.ar.music.app.playback.PlaybackService
import com.google.common.util.concurrent.MoreExecutors
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import kotlin.coroutines.resume
import kotlin.coroutines.suspendCoroutine

/**
 * The widget's keys, reaching the player without opening the app: toggle play/pause, next,
 * previous — the same commands the screen's keys send, through a short-lived controller.
 */
class WidgetActionReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent?) {
        val action = intent?.action ?: return
        if (action != MusicWidgetUpdater.ACTION_TOGGLE &&
            action != MusicWidgetUpdater.ACTION_NEXT &&
            action != MusicWidgetUpdater.ACTION_PREVIOUS
        ) {
            return
        }
        val pending = goAsync()
        CoroutineScope(SupervisorJob() + Dispatchers.Main).launch {
            try {
                val controller = connect(context)
                if (controller != null) {
                    when (action) {
                        MusicWidgetUpdater.ACTION_TOGGLE -> {
                            when {
                                controller.isPlaying -> controller.pause()
                                controller.playbackState == androidx.media3.common.Player.STATE_ENDED -> {
                                    controller.seekTo(0, 0L)
                                    controller.play()
                                }
                                controller.playbackState == androidx.media3.common.Player.STATE_IDLE -> {
                                    controller.prepare()
                                    controller.play()
                                }
                                else -> controller.play()
                            }
                        }
                        MusicWidgetUpdater.ACTION_NEXT -> {
                            if (controller.hasNextMediaItem()) controller.seekToNextMediaItem()
                        }
                        MusicWidgetUpdater.ACTION_PREVIOUS -> {
                            if (controller.currentPosition > 3_000L) controller.seekTo(0L)
                            else if (controller.hasPreviousMediaItem()) controller.seekToPreviousMediaItem()
                            else controller.seekTo(0L)
                        }
                    }
                    controller.release()
                }
            } catch (_: Throwable) {
            } finally {
                pending.finish()
            }
        }
    }

    private suspend fun connect(context: Context): MediaController? {
        val token = SessionToken(context, ComponentName(context, PlaybackService::class.java))
        val future = MediaController.Builder(context, token).buildAsync()
        return suspendCoroutine { cont ->
            future.addListener(
                { cont.resume(runCatching { future.get() }.getOrNull()) },
                MoreExecutors.directExecutor(),
            )
        }
    }
}
