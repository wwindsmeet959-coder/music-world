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
 * and streams the resolved audio URL using OkHttp. Non-stream URIs are delegated to
 * [DefaultHttpDataSource].
 *
 * Expired or rejected stream URLs (HTTP 403/404/410 or an I/O failure on the first attempt)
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

        val videoId = dataSpec.uri.lastPathSegment?.trim().orEmpty()
        if (videoId.isEmpty()) {
            throw IOException("Missing song id.")
        }

        listeners.forEach { it.onTransferInitializing(this, dataSpec, true) }

        var stream = resolveOrThrow(videoId)
        var retried = false

        while (true) {
            val request = buildRequest(stream, dataSpec)
            val received: Response
            try {
                received = client.newCall(request).execute()
            } catch (e: IOException) {
                if (retried) throw e
                resolver.forgetStream(videoId)
                stream = resolveOrThrow(videoId)
                retried = true
                continue
            }

            val code = received.code
            if ((code == 403 || code == 404 || code == 410) && !retried) {
                received.close()
                resolver.forgetStream(videoId)
                stream = resolveOrThrow(videoId)
                retried = true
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

            val headerLength = received.header("Content-Length")?.toLongOrNull()
            val resolvedLength = headerLength ?: stream.contentLength
            bytesRemaining = if (resolvedLength != null && resolvedLength >= 0L) {
                resolvedLength
            } else {
                C.LENGTH_UNSET.toLong()
            }

            transferStarted = true
            listeners.forEach { it.onTransferStart(this, dataSpec, true) }
            return bytesRemaining
        }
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

        val stream = input ?: return C.RESULT_END_OF_INPUT
        val read = stream.read(buffer, offset, toRead)
        if (read == C.RESULT_END_OF_INPUT) return C.RESULT_END_OF_INPUT

        if (bytesRemaining != C.LENGTH_UNSET.toLong()) {
            bytesRemaining -= read
        }

        transferSpec?.let { spec ->
            listeners.forEach { it.onBytesTransferred(this, spec, true, read) }
        }
        return read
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

        if (transferStarted) {
            transferStarted = false
            transferSpec?.let { spec ->
                listeners.forEach { it.onTransferEnd(this, spec, true) }
            }
        }
        transferSpec = null
        bytesRemaining = C.LENGTH_UNSET.toLong()
    }

    private fun buildRequest(stream: ResolvedStream, dataSpec: DataSpec): Request {
        val position = dataSpec.position
        val length = dataSpec.length
        val builder = Request.Builder()
            .url(stream.url)
            .header("User-Agent", stream.userAgent)
            .header("Accept-Encoding", "identity")
            .header("Accept", "*/*")
            .get()

        if (length != C.LENGTH_UNSET.toLong() && length >= 0L) {
            builder.header("Range", "bytes=$position-${position + length - 1}")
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
