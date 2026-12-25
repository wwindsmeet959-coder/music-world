package com.ar.music.app.playback

import android.net.Uri
import androidx.media3.common.C
import androidx.media3.common.util.UnstableApi
import androidx.media3.datasource.DataSource
import androidx.media3.datasource.DataSpec
import androidx.media3.datasource.DefaultHttpDataSource
import androidx.media3.datasource.TransferListener
import com.ar.music.app.data.remote.ResolvedStream
import com.ar.music.app.data.remote.StreamOutcome
import com.ar.music.app.data.remote.StreamResolver
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import java.io.IOException
import java.io.InputStream
import javax.inject.Inject

/**
 * Media3 [DataSource] that resolves `armusic://stream/<videoId>` URIs through [StreamResolver]
 * and streams the resolved audio URL using OkHttp, as a run of bounded ranges.
 *
 * googlevideo paces a single open-ended response down to roughly playback speed (about
 * 15 kB/s for a whole track), which starves the player; the same bytes asked for as bounded
 * ranges — sized by [StreamResolver.rangeBytesFor] — are served at line rate. When the
 * total length is unknown the request is forwarded as one open-ended read instead.
 * Non-stream URIs are delegated to [DefaultHttpDataSource].
 *
 * Expired or rejected stream URLs (HTTP 403/404/410 or an I/O failure on the first chunk)
 * are resolved again once after asking [StreamResolver] to forget the cached URL.
 */
@OptIn(UnstableApi::class)
class ArStreamDataSource(
    private val resolver: StreamResolver,
    private val client: OkHttpClient,
) : DataSource {

    private val listeners = ArrayList<TransferListener>()

    private var currentUri: Uri = Uri.EMPTY
    private var delegate: DataSource? = null
    private var input: InputStream? = null
    private var response: Response? = null
    private var transferSpec: DataSpec? = null
    private var transferStarted = false
    private var bytesRemaining = C.LENGTH_UNSET.toLong()

    // Chunked-range state for stream URIs.
    private var stream: ResolvedStream? = null
    private var videoId = ""
    private var requestStart = 0L
    private var requestEnd = C.LENGTH_UNSET.toLong()
    private var nextPosition = 0L
    private var chunkBytes = DEFAULT_CHUNK_BYTES
    private var unbounded = false
    private var retried = false
    private var firstChunk = true

    override fun addTransferListener(transferListener: TransferListener) {
        listeners.add(transferListener)
    }

    override fun getUri(): Uri = currentUri

    @Throws(IOException::class)
    override fun open(dataSpec: DataSpec): Long {
        currentUri = dataSpec.uri
        transferSpec = dataSpec
        transferStarted = false

        if (dataSpec.uri.scheme != STREAM_SCHEME) {
            val httpDataSource = DefaultHttpDataSource.Factory().createDataSource()
            listeners.forEach(httpDataSource::addTransferListener)
            delegate = httpDataSource
            return httpDataSource.open(dataSpec)
        }

        videoId = dataSpec.uri.lastPathSegment?.trim().orEmpty()
        if (videoId.isEmpty()) {
            throw IOException("Missing song id.")
        }

        listeners.forEach { it.onTransferInitializing(this, dataSpec, true) }

        stream = resolveOrThrow(videoId)
        retried = false
        firstChunk = true
        requestStart = dataSpec.position
        nextPosition = requestStart
        val rangeBytes = resolver.rangeBytesFor(stream!!).toLong()
        unbounded = rangeBytes >= Int.MAX_VALUE.toLong() || totalLength(stream!!) == null
        updateRequestEnd(dataSpec, stream!!)
        chunkBytes = if (rangeBytes >= 1L) rangeBytes else DEFAULT_CHUNK_BYTES

        if (unbounded) {
            openUnbounded(stream!!, dataSpec)
        } else {
            openChunk()
        }

        bytesRemaining = if (requestEnd == C.LENGTH_UNSET.toLong()) {
            val headerLength = response?.header("Content-Length")?.toLongOrNull()
            headerLength ?: stream?.contentLength ?: C.LENGTH_UNSET.toLong()
        } else {
            (requestEnd - requestStart).coerceAtLeast(0L)
        }
        transferStarted = true
        listeners.forEach { it.onTransferStart(this, dataSpec, true) }
        return bytesRemaining
    }

    override fun read(buffer: ByteArray, offset: Int, length: Int): Int {
        if (length == 0) return 0

        delegate?.let { return it.read(buffer, offset, length) }

        if (bytesRemaining == 0L) return C.RESULT_END_OF_INPUT

        val toRead = if (bytesRemaining != C.LENGTH_UNSET.toLong()) {
            minOf(length.toLong(), bytesRemaining).toInt()
        } else {
            length
        }

        var emptyChunks = 0
        while (true) {
            val current = input ?: return C.RESULT_END_OF_INPUT
            val read = current.read(buffer, offset, toRead)
            if (read == C.RESULT_END_OF_INPUT) {
                if (!unbounded && requestEnd != C.LENGTH_UNSET.toLong() && nextPosition < requestEnd) {
                    if (++emptyChunks > 2) {
                        throw IOException("Stream source returned an empty range.")
                    }
                    openChunk()
                    continue
                }
                return C.RESULT_END_OF_INPUT
            }
            nextPosition += read
            if (bytesRemaining != C.LENGTH_UNSET.toLong()) {
                bytesRemaining -= read
            }
            transferSpec?.let { spec ->
                listeners.forEach { it.onBytesTransferred(this, spec, true, read) }
            }
            return read
        }
    }

    override fun close() {
        delegate?.let { dataSource ->
            delegate = null
            try {
                dataSource.close()
            } catch (_: Throwable) {
                // Ignore close failures while tearing the source down.
            }
        }

        try {
            input?.close()
        } catch (_: IOException) {
        }
        input = null

        try {
            response?.close()
        } catch (_: Throwable) {
        }
        response = null
        stream = null
        videoId = ""
        requestStart = 0L
        requestEnd = C.LENGTH_UNSET.toLong()
        nextPosition = 0L
        unbounded = false
        retried = false
        firstChunk = true

        if (transferStarted) {
            transferStarted = false
            transferSpec?.let { spec ->
                listeners.forEach { it.onTransferEnd(this, spec, true) }
            }
        }
        transferSpec = null
        bytesRemaining = C.LENGTH_UNSET.toLong()
    }

    /** One open-ended request, as before, for streams whose total length is not known. */
    private fun openUnbounded(resolved: ResolvedStream, dataSpec: DataSpec) {
        var current = resolved
        var attemptRetried = false
        while (true) {
            val endInclusive: Long? = if (dataSpec.length != C.LENGTH_UNSET.toLong() && dataSpec.length >= 0L) {
                dataSpec.position + dataSpec.length - 1
            } else {
                null
            }
            val request = buildRequest(current, dataSpec.position, endInclusive)
            val received: Response
            try {
                received = client.newCall(request).execute()
            } catch (e: IOException) {
                if (attemptRetried) throw e
                attemptRetried = true
                retried = true
                resolver.forgetStream(videoId)
                current = resolveOrThrow(videoId)
                stream = current
                updateRequestEnd(dataSpec, current)
                continue
            }

            val code = received.code
            if ((code == 403 || code == 404 || code == 410) && !attemptRetried) {
                received.close()
                attemptRetried = true
                retried = true
                resolver.forgetStream(videoId)
                current = resolveOrThrow(videoId)
                stream = current
                updateRequestEnd(dataSpec, current)
                continue
            }

            if (!received.isSuccessful) {
                received.close()
                throw IOException("Stream source answered HTTP $code.")
            }

            val body = received.body
            if (body == null) {
                received.close()
                throw IOException("Stream source returned an empty body.")
            }

            response = received
            input = body.byteStream()
            nextPosition = dataSpec.position
            firstChunk = false
            return
        }
    }

    /** The next bounded range: [nextPosition] until the chunk cap or the request's end. */
    private fun openChunk() {
        if (requestEnd == C.LENGTH_UNSET.toLong()) {
            // A re-resolved stream whose length is unknown: fall back to one open-ended read.
            unbounded = true
            openUnbounded(stream ?: throw IOException("Stream source is not open."), transferSpec!!)
            return
        }
        val current = stream ?: throw IOException("Stream source is not open.")
        val endExclusive = minOf(nextPosition + chunkBytes, requestEnd)
        if (endExclusive <= nextPosition) {
            input = null
            return
        }
        val request = buildRequest(current, nextPosition, endExclusive - 1)
        val received: Response
        try {
            received = client.newCall(request).execute()
        } catch (e: IOException) {
            if (firstChunk && !retried) {
                retried = true
                resolver.forgetStream(videoId)
                stream = resolveOrThrow(videoId)
                updateRequestEnd(transferSpec!!, stream!!)
                openChunk()
                return
            }
            throw e
        }

        val code = received.code
        if ((code == 403 || code == 404 || code == 410) && firstChunk && !retried) {
            received.close()
            retried = true
            resolver.forgetStream(videoId)
            stream = resolveOrThrow(videoId)
            updateRequestEnd(transferSpec!!, stream!!)
            openChunk()
            return
        }

        if (!received.isSuccessful) {
            received.close()
            throw IOException("Stream source answered HTTP $code.")
        }
        if (code == 200 && nextPosition > 0L) {
            // The server ignored the range and sent the file from the start: this
            // chunk's bytes would be the wrong ones.
            received.close()
            throw IOException("Stream source ignored the requested range.")
        }

        val body = received.body
        if (body == null) {
            received.close()
            throw IOException("Stream source returned an empty body.")
        }

        response = received
        input = body.byteStream()
        if (code == 200) {
            // Sent from the start unbounded: read to the request's end from here.
            unbounded = true
        }
        firstChunk = false
    }

    private fun updateRequestEnd(dataSpec: DataSpec, resolved: ResolvedStream) {
        val total = totalLength(resolved)
        requestEnd = when {
            dataSpec.length != C.LENGTH_UNSET.toLong() && dataSpec.length >= 0L -> {
                val wanted = dataSpec.position + dataSpec.length
                if (total != null) minOf(wanted, total) else wanted
            }
            total != null -> total
            else -> C.LENGTH_UNSET.toLong()
        }
    }

    private fun totalLength(resolved: ResolvedStream): Long? =
        resolved.contentLength ?: queryLong(resolved.url, "clen")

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

    private fun buildRequest(stream: ResolvedStream, position: Long, endInclusive: Long?): Request {
        val builder = Request.Builder()
            .url(stream.url)
            .header("User-Agent", stream.userAgent)
            .header("Accept-Encoding", "identity")
            .header("Accept", "*/*")
            .get()

        if (endInclusive != null) {
            builder.header("Range", "bytes=$position-$endInclusive")
        } else if (position > 0L) {
            builder.header("Range", "bytes=$position-")
        }
        return builder.build()
    }

    private fun resolveOrThrow(videoId: String): ResolvedStream {
        return when (val outcome = resolver.resolve(videoId, false, "US")) {
            is StreamOutcome.Ok -> outcome.stream
            is StreamOutcome.Err -> throw IOException(
                "Unable to resolve stream (${outcome.error.type})."
            )
            else -> throw IOException("Unable to resolve stream.")
        }
    }

    private companion object {
        const val STREAM_SCHEME = "armusic"
        const val DEFAULT_CHUNK_BYTES = 1024L * 1024L
    }
}

/**
 * Factory creating [ArStreamDataSource] instances.
 */
@OptIn(UnstableApi::class)
class ArStreamDataSourceFactory @Inject constructor(
    private val resolver: StreamResolver,
    private val client: OkHttpClient,
) : DataSource.Factory {

    override fun createDataSource(): DataSource = ArStreamDataSource(resolver, client)
}
