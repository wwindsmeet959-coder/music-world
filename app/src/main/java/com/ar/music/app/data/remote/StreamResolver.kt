package com.ar.music.app.data.remote

import android.net.Uri
import androidx.media3.exoplayer.source.ProgressiveMediaSource
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.io.IOException
import java.net.UnknownHostException
import java.util.Locale
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicBoolean
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.math.roundToInt

/**
 * Resolves a YouTube Music video id into a directly playable audio URL by asking the
 * InnerTube player endpoint with several embedded client apps, then probing that the
 * returned URL actually serves byte ranges.
 */
@Singleton
class StreamResolver @Inject constructor(private val client: OkHttpClient) {

    private data class App(
        val name: String,
        val id: Int,
        val version: String,
        val userAgent: String,
        val device: Map<String, Any>,
    )

    private data class Refused(val videos: Set<String>, val at: Long)

    private data class Visitor(val value: String, val at: Long)

    private val apps: List<App> = listOf(
        App(
            name = "VISIONOS",
            id = 101,
            version = "1.02",
            userAgent = "com.google.visionos.youtube/1.02(RealityDevice14,1; U; CPU visionOS 25_6_0 like Mac OS X; US)",
            device = mapOf(
                "deviceMake" to "Apple",
                "deviceModel" to "RealityDevice14,1",
                "osName" to "visionOS",
                "osVersion" to "25.6.0.23O471",
            ),
        ),
        App(
            name = "IOS",
            id = 5,
            version = "21.03.2",
            userAgent = "com.google.ios.youtube/21.03.2(iPhone16,2; U; CPU iOS 18_7_2 like Mac OS X; US)",
            device = mapOf(
                "deviceMake" to "Apple",
                "deviceModel" to "iPhone16,2",
                "osName" to "iPhone",
                "osVersion" to "18.7.2.22H124",
            ),
        ),
        App(
            name = "ANDROID_VR",
            id = 28,
            version = "1.65.10",
            userAgent = "com.google.android.apps.youtube.vr.oculus/1.65.10 (Linux; U; Android 12L; eureka-user Build/SQ3A.220605.009.A1) gzip",
            device = mapOf(
                "deviceMake" to "Oculus",
                "deviceModel" to "Quest 3",
                "androidSdkVersion" to 32,
                "osName" to "Android",
                "osVersion" to "12L",
            ),
        ),
    )

    private val visitors = ConcurrentHashMap<String, Visitor>()
    private val resolved = ConcurrentHashMap<String, ResolvedStream>()
    private val servedVia = ConcurrentHashMap<String, String>()
    private val refused = ConcurrentHashMap<String, Refused>()

    @Volatile
    private var lastServed: String? = null

    /**
     * Resolves [videoId] to a playable stream. [quality] carries an optional region code
     * ("US", "GB", ...); anything else falls back to "US".
     */
    fun resolve(videoId: String, preferLowLatency: Boolean = false, quality: String? = null): StreamOutcome {
        if (!VIDEO_ID_RE.matches(videoId)) return notFound()
        val region = if (quality != null && REGION_RE.matches(quality)) {
            quality.uppercase(Locale.ROOT)
        } else {
            "US"
        }
        val cacheKey = "$videoId|$preferLowLatency"
        val cached = resolved[cacheKey]
        if (cached != null) {
            val expiresAtMs = cached.expiresAtMs
            if (expiresAtMs == null || expiresAtMs - System.currentTimeMillis() > EXPIRY_MARGIN_MS) {
                return StreamOutcome.Ok(cached)
            }
            resolved.remove(cacheKey)
        }

        val orderedApps = apps.sortedBy { if (it.name == lastServed) 0 else 1 }
        var failure = StreamFailure(type = "not_playable")
        for (app in orderedApps) {
            when (val outcome = tryApp(app, videoId, preferLowLatency, region)) {
                is StreamOutcome.Ok -> {
                    lastServed = app.name
                    resolved[cacheKey] = outcome.stream
                    outcome.stream.servedVia?.let { servedVia[cacheKey] = it }
                    return outcome
                }
                is StreamOutcome.Err -> {
                    failure = outcome.error
                    when (failure.type) {
                        "rate_limited", "offline", "not_found" -> return outcome
                    }
                }
            }
        }
        return StreamOutcome.Err(failure)
    }

    fun forgetStream(videoId: String) {
        val resolvedKeys = resolved.keys.filter { it == videoId || it.startsWith("$videoId|") }
        for (key in resolvedKeys) resolved.remove(key)

        val via = LinkedHashSet<String>()
        val viaKeys = servedVia.keys.filter { it.startsWith("$videoId|") }
        for (key in viaKeys) {
            servedVia.remove(key)?.let { via.add(it) }
        }
        if (via.isEmpty()) return

        val now = System.currentTimeMillis()
        val existing = refused[videoId]
        val videos = LinkedHashSet<String>()
        if (existing != null && now - existing.at < REFUSED_MS) {
            videos.addAll(existing.videos)
        }
        videos.addAll(via)
        refused[videoId] = Refused(videos, now)
    }

    fun rangeBytesFor(stream: ResolvedStream): Int {
        return try {
            val c = Uri.parse(stream.url).getQueryParameter("c")
            if (c == "ANDROID_VR" || (c != null && c.startsWith("TVHTML5_SIMPLY"))) {
                ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES
            } else {
                DEFAULT_RANGE_BYTES
            }
        } catch (_: Throwable) {
            DEFAULT_RANGE_BYTES
        }
    }

    private fun notFound(): StreamOutcome.Err =
        StreamOutcome.Err(StreamFailure(type = "not_found"))

    private fun itagString(json: JSONObject): String = json.optLongOrNull("itag")?.toString() ?: "null"

    private fun playableStream(json: JSONObject, app: App, videoId: String): ResolvedStream {
        val url = json.text("url")
        val mimeType = json.text("mimeType")
        val contentLength = json.optLongOrNull("contentLength") ?: queryLong(url, "clen")
        val expiresAtMs = queryLong(url, "expire")?.let { it * 1000L }
        val codec = when {
            mimeType.contains("opus", ignoreCase = false) -> "opus"
            mimeType.contains("mp4", ignoreCase = false) -> {
                if (mimeType.contains("mp4a.40.5", ignoreCase = false)) "aac-he" else "aac"
            }
            else -> null
        }
        val bitrateKbps = json.optDoubleOrNull("bitrate")?.let { (it / 1000.0).roundToInt() }
        val sampleRateHz = json.opt("audioSampleRate")?.let { raw ->
            raw.toString().toDoubleOrNull()?.toInt()
        }
        val itag = json.optLongOrNull("itag")?.toInt()
        return ResolvedStream(
            videoId = videoId,
            url = url,
            userAgent = app.userAgent,
            mimeType = mimeType.substringBefore(';'),
            bitrateKbps = bitrateKbps,
            codec = codec,
            contentLength = contentLength,
            expiresAtMs = expiresAtMs,
            itag = itag,
            sampleRateHz = sampleRateHz,
            servedVia = "${app.name}:$itag",
        )
    }

    private fun queryLong(url: String, name: String): Long? {
        val actualQuery = url.substringAfter('?', "")
        if (actualQuery.isEmpty()) return null
        for (part in actualQuery.split('&')) {
            if (part.startsWith("$name=")) {
                val raw = part.substring(name.length + 1)
                val number = raw.toDoubleOrNull() ?: if (raw.isEmpty()) 0.0 else null
                return number?.toLong()
            }
        }
        return null
    }

    private fun probeRange(url: String, userAgent: String, range: String): Boolean {
        val request = Request.Builder()
            .url(url)
            .header("User-Agent", userAgent)
            .header("Range", "bytes=$range")
            .get()
            .build()
        val call = client.newCall(request)
        call.timeout().timeout(8, TimeUnit.SECONDS)
        return try {
            call.execute().use { response ->
                if (response.isSuccessful) {
                    try {
                        response.body?.byteStream()?.use { input ->
                            input.read(ByteArray(2))
                        }
                    } catch (_: Throwable) {
                        // A successful status is enough even if the tiny read is interrupted.
                    }
                    true
                } else {
                    false
                }
            }
        } catch (_: Exception) {
            false
        }
    }

    private fun serves(url: String, userAgent: String, contentLength: Long?): Boolean {
        val startProbeOk = AtomicBoolean(false)
        val thread = Thread({
            startProbeOk.set(probeRange(url, userAgent, "0-"))
        }, "ar-stream-probe")
        thread.start()
        val tailProbeOk = if (contentLength == null || contentLength <= 2L) {
            true
        } else {
            probeRange(url, userAgent, "${contentLength - 2}-${contentLength - 1}")
        }
        try {
            thread.join(8500L)
        } catch (_: Throwable) {
        }
        return startProbeOk.get() && tailProbeOk
    }

    private fun visitorFor(app: App): String? {
        val cached = visitors[app.name]
        if (cached != null && System.currentTimeMillis() - cached.at < VISITOR_TTL_MS) {
            return cached.value
        }
        return try {
            val clientInfo = JSONObject().apply {
                put("clientName", app.name)
                put("clientVersion", app.version)
                for ((key, value) in app.device) put(key, value)
                put("hl", "en")
                put("gl", "US")
            }
            val payload = JSONObject().apply {
                put("context", JSONObject().put("client", clientInfo))
            }
            val request = Request.Builder()
                .url("https://www.youtube.com/youtubei/v1/visitor_id?prettyPrint=false")
                .post(payload.toString().toRequestBody(JSON_MEDIA_TYPE))
                .header("Content-Type", "application/json")
                .header("User-Agent", app.userAgent)
                .header("X-Youtube-Client-Name", app.id.toString())
                .header("X-Youtube-Client-Version", app.version)
                .build()
            val call = client.newCall(request)
            call.timeout().timeout(8, TimeUnit.SECONDS)
            val visitorData = call.execute().use { response ->
                if (!response.isSuccessful) return@use null
                val body = response.body?.string().orEmpty()
                val responseContext = JSONObject(body).optJSONObject("responseContext")
                responseContext?.text("visitorData")?.ifEmpty { null }
            }
            if (visitorData != null) {
                visitors[app.name] = Visitor(visitorData, System.currentTimeMillis())
            }
            visitorData
        } catch (_: Exception) {
            null
        }
    }

    private fun tryApp(app: App, videoId: String, preferLowLatency: Boolean, region: String): StreamOutcome {
        val visitor = visitorFor(app)
        return try {
            val clientInfo = JSONObject().apply {
                put("clientName", app.name)
                put("clientVersion", app.version)
                for ((key, value) in app.device) put(key, value)
                put("hl", "en")
                put("gl", region)
                if (visitor != null) put("visitorData", visitor)
            }
            val context = JSONObject().apply {
                put("client", clientInfo)
                put("user", JSONObject().put("lockedSafetyMode", false))
            }
            val payload = JSONObject().apply {
                put("context", context)
                put("videoId", videoId)
                put("contentCheckOk", true)
                put("racyCheckOk", true)
                put(
                    "playbackContext",
                    JSONObject().put(
                        "contentPlaybackContext",
                        JSONObject().put("html5Preference", "HTML5_PREF_WANTS"),
                    ),
                )
            }
            val requestBuilder = Request.Builder()
                .url("https://www.youtube.com/youtubei/v1/player?prettyPrint=false")
                .post(payload.toString().toRequestBody(JSON_MEDIA_TYPE))
                .header("Content-Type", "application/json")
                .header("User-Agent", app.userAgent)
                .header("X-Youtube-Client-Name", app.id.toString())
                .header("X-Youtube-Client-Version", app.version)
            if (visitor != null) requestBuilder.header("X-Goog-Visitor-Id", visitor)
            val call = client.newCall(requestBuilder.build())
            call.timeout().timeout(10, TimeUnit.SECONDS)

            call.execute().use { response ->
                val code = response.code
                if (code == 429) {
                    val retryAfterMs = response.header("Retry-After")
                        ?.toDoubleOrNull()
                        ?.takeIf { it.isFinite() }
                        ?.let { (it * 1000.0).toLong() }
                    return StreamOutcome.Err(
                        StreamFailure(type = "rate_limited", retryAfterMs = retryAfterMs),
                    )
                }
                if (!response.isSuccessful) {
                    return StreamOutcome.Err(StreamFailure(type = "server", status = code))
                }
                val body = response.body?.string().orEmpty()
                val json = JSONObject(body)

                val playability = json.optJSONObject("playabilityStatus")
                val status = playability?.text("status")
                if (status == "ERROR") {
                    return StreamOutcome.Err(StreamFailure(type = "not_found"))
                }
                if (status != "OK") {
                    val reason = playability?.text("reason")?.takeIf { it.isNotEmpty() }
                        ?: status?.takeIf { it.isNotEmpty() }
                        ?: "unplayable"
                    return StreamOutcome.Err(
                        StreamFailure(type = "not_playable", reason = reason),
                    )
                }

                val details = json.optJSONObject("videoDetails")
                val returnedVideoId = details?.text("videoId")
                if (!returnedVideoId.isNullOrEmpty() && returnedVideoId != videoId) {
                    return StreamOutcome.Err(
                        StreamFailure(type = "not_playable", reason = "another video"),
                    )
                }

                val streamingData = json.optJSONObject("streamingData")
                val adaptiveFormats: List<JSONObject> =
                    (streamingData?.arr("adaptiveFormats") ?: JSONArray()).objects()
                val audioFormats = ArrayList<JSONObject>()
                for (format in adaptiveFormats) {
                    val mime = format.opt("mimeType") as? String
                    if (mime != null && mime.startsWith("audio/") && format.text("url").isNotEmpty()) {
                        audioFormats.add(format)
                    }
                }
                val nonDrc = ArrayList<JSONObject>()
                for (format in audioFormats) {
                    if (format.optBoolean("isDrc", false)) continue
                    val xtags = format.opt("xtags") as? String
                    if (xtags != null && xtags.lowercase(Locale.ROOT).contains("drc")) continue
                    nonDrc.add(format)
                }
                if (nonDrc.isEmpty()) {
                    return StreamOutcome.Err(
                        StreamFailure(type = "not_playable", reason = "no audio"),
                    )
                }

                val sorted: List<JSONObject> = if (preferLowLatency) {
                    val ascending = nonDrc.sortedBy { it.optDoubleOrNull("bitrate") ?: Double.POSITIVE_INFINITY }
                    val aboveFloor = ascending.filter { (it.optDoubleOrNull("bitrate") ?: 0.0) >= 60000.0 }
                    if (aboveFloor.isNotEmpty()) aboveFloor else ascending
                } else {
                    nonDrc.sortedWith(
                        compareByDescending<JSONObject> { it.text("mimeType").contains("opus", ignoreCase = false) }
                            .thenByDescending { it.optDoubleOrNull("bitrate") ?: 0.0 },
                    )
                }

                val existingRefused = refused[videoId]
                val refusedSet: Set<String> = if (
                    existingRefused == null || System.currentTimeMillis() - existingRefused.at >= REFUSED_MS
                ) {
                    emptySet()
                } else {
                    existingRefused.videos
                }
                val candidates = sorted.filter { "${app.name}:${itagString(it)}" !in refusedSet }

                for (format in candidates.take(2)) {
                    val url = format.text("url")
                    val contentLength = format.optLongOrNull("contentLength") ?: queryLong(url, "clen")
                    if (serves(url, app.userAgent, contentLength)) {
                        return StreamOutcome.Ok(playableStream(format, app, videoId))
                    }
                }
                StreamOutcome.Err(StreamFailure(type = "not_playable", reason = "refused"))
            }
        } catch (_: UnknownHostException) {
            StreamOutcome.Err(StreamFailure(type = "offline"))
        } catch (e: IOException) {
            StreamOutcome.Err(StreamFailure(type = "network", reason = e.message.orEmpty()))
        } catch (_: JSONException) {
            StreamOutcome.Err(StreamFailure(type = "server"))
        } catch (_: Exception) {
            StreamOutcome.Err(StreamFailure(type = "server"))
        }
    }

    private companion object {
        const val API = "https://www.youtube.com/youtubei/v1"
        const val EXPIRY_MARGIN_MS = 60_000L
        const val REFUSED_MS = 600_000L
        const val VISITOR_TTL_MS = 21_600_000L
        const val DEFAULT_RANGE_BYTES = 2_097_152

        val JSON_MEDIA_TYPE = "application/json; charset=utf-8".toMediaType()
        val VIDEO_ID_RE = Regex("^[A-Za-z0-9_-]{11}$")
        val REGION_RE = Regex("^[A-Za-z]{2}$")
    }
}
