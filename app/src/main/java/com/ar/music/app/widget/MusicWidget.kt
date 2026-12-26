package com.ar.music.app.widget

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.widget.RemoteViews
import com.ar.music.app.MainActivity
import com.ar.music.app.R
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream
import java.net.HttpURLConnection

/**
 * The home-screen widget (cover, song, transport keys), in the classic RemoteViews form:
 * [MusicWidgetUpdater] keeps a small snapshot of what the player last said, so the widget is
 * right with the app closed, and the playback service refreshes it as songs change.
 */
class MusicWidgetProvider : AppWidgetProvider() {
    override fun onUpdate(context: Context, appWidgetManager: AppWidgetManager, appWidgetIds: IntArray) {
        MusicWidgetUpdater.pushAll(context)
    }
}

object MusicWidgetUpdater {

    const val ACTION_TOGGLE = "com.ar.music.app.widget.TOGGLE"
    const val ACTION_NEXT = "com.ar.music.app.widget.NEXT"
    const val ACTION_PREVIOUS = "com.ar.music.app.widget.PREVIOUS"

    private const val PREFS = "widget_state"
    private const val KEY_TITLE = "title"
    private const val KEY_ARTIST = "artist"
    private const val KEY_PLAYING = "playing"
    private const val KEY_ART = "art_file"

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    /** A track changed: remember it, fetch its cover, then redraw every widget. */
    fun onTrackChanged(context: Context, title: String?, artist: String?, artworkUri: Uri?) {
        val app = context.applicationContext
        app.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit()
            .putString(KEY_TITLE, title?.takeIf { it.isNotBlank() } ?: "AR Music")
            .putString(KEY_ARTIST, artist?.takeIf { it.isNotBlank() } ?: "Nothing playing yet")
            .apply()
        scope.launch {
            val artFile = artworkUri?.let { loadCover(app, it) }
            app.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit()
                .putString(KEY_ART, artFile?.absolutePath)
                .apply()
            pushAll(app)
        }
    }

    /** Play/pause changed: remember it and redraw (the key itself flips). */
    fun onPlayingChanged(context: Context, isPlaying: Boolean) {
        val app = context.applicationContext
        app.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit()
            .putBoolean(KEY_PLAYING, isPlaying)
            .apply()
        scope.launch { pushAll(app) }
    }

    fun pushAll(context: Context) {
        val app = context.applicationContext
        val manager = AppWidgetManager.getInstance(app)
        val ids = manager.getAppWidgetIds(ComponentName(app, MusicWidgetProvider::class.java))
        if (ids.isEmpty()) return
        val prefs = app.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val title = prefs.getString(KEY_TITLE, null) ?: "AR Music"
        val artist = prefs.getString(KEY_ARTIST, null) ?: "Nothing playing yet"
        val playing = prefs.getBoolean(KEY_PLAYING, false)
        val artPath = prefs.getString(KEY_ART, null)
        val artwork = artPath?.let { path ->
            runCatching { BitmapFactory.decodeFile(path) }.getOrNull()
        }
        for (id in ids) {
            manager.updateAppWidget(id, buildViews(app, title, artist, playing, artwork))
        }
    }

    private fun buildViews(
        context: Context,
        title: String,
        artist: String,
        playing: Boolean,
        artwork: Bitmap?,
    ): RemoteViews {
        val views = RemoteViews(context.packageName, R.layout.widget_music)
        views.setTextViewText(R.id.widget_title, title)
        views.setTextViewText(R.id.widget_artist, artist)
        if (artwork != null) {
            views.setImageViewBitmap(R.id.widget_cover, artwork)
        } else {
            views.setImageViewResource(R.id.widget_cover, R.drawable.ic_widget_cover)
        }
        views.setImageViewResource(
            R.id.widget_playpause,
            if (playing) R.drawable.ic_widget_pause else R.drawable.ic_widget_play,
        )
        views.setOnClickPendingIntent(R.id.widget_prev, actionIntent(context, ACTION_PREVIOUS))
        views.setOnClickPendingIntent(R.id.widget_playpause, actionIntent(context, ACTION_TOGGLE))
        views.setOnClickPendingIntent(R.id.widget_next, actionIntent(context, ACTION_NEXT))
        val openIntent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_SINGLE_TOP or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }
        val openPending = PendingIntent.getActivity(
            context,
            OPEN_REQUEST,
            openIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )
        views.setOnClickPendingIntent(R.id.widget_root, openPending)
        views.setOnClickPendingIntent(R.id.widget_title, openPending)
        views.setOnClickPendingIntent(R.id.widget_artist, openPending)
        views.setOnClickPendingIntent(R.id.widget_cover, openPending)
        return views
    }

    private fun actionIntent(context: Context, action: String): PendingIntent {
        val intent = Intent(context, WidgetActionReceiver::class.java).setAction(action)
        return PendingIntent.getBroadcast(
            context,
            action.hashCode(),
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )
    }

    private suspend fun loadCover(context: Context, uri: Uri): File? = withContext(Dispatchers.IO) {
        runCatching {
            val bytes = when (uri.scheme) {
                "content", "file", "android.resource" -> {
                    context.contentResolver.openInputStream(uri)?.use { it.readBytes() }
                }
                else -> {
                    val connection = (java.net.URL(uri.toString()).openConnection() as? HttpURLConnection) ?: return@runCatching null
                    try {
                        connection.connectTimeout = 6_000
                        connection.readTimeout = 8_000
                        if (connection.responseCode !in 200..299) null
                        else connection.inputStream.use { it.readBytes() }
                    } finally {
                        connection.disconnect()
                    }
                }
            } ?: return@runCatching null
            val decoded = BitmapFactory.decodeByteArray(bytes, 0, bytes.size) ?: return@runCatching null
            val scaled = if (decoded.width > 256 || decoded.height > 256) {
                Bitmap.createScaledBitmap(decoded, 256, 256, true)
            } else {
                decoded
            }
            val file = File(context.cacheDir, "widget_art.jpg")
            FileOutputStream(file).use { out ->
                scaled.compress(Bitmap.CompressFormat.JPEG, 85, out)
            }
            file
        }.getOrNull()
    }

    private const val OPEN_REQUEST = 9100
}
