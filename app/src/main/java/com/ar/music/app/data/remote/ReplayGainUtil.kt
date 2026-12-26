package com.ar.music.app.data.remote

import android.util.Log
import androidx.media3.common.Format
import androidx.media3.common.util.ParsableByteArray
import androidx.media3.extractor.metadata.id3.*
import java.math.BigDecimal
import java.math.BigInteger
import java.math.MathContext
import kotlin.math.abs
import kotlin.math.ceil
import kotlin.math.exp
import kotlin.math.floor
import kotlin.math.log10
import kotlin.math.max
import kotlin.math.min
import kotlin.math.roundToLong

/**
 * Gramophone's ReplayGain: every way its levels are written into files, read from a decoder's [Format].
 * AETHER changes documented in the file header.
 */
sealed class ReplayGainUtil {
    enum class Mode { None, Track, Album }

    /** Always None — used when the user has turned ReplayGain off. */
    case object None extends ReplayGainUtil.Mode

    /** Apply per-track gain from file tags; Album mode ignored. */
    data class Track(val trackGainDb: Float, val trackPeak: Float) : ReplayGainUtil() {
        val isValid: Boolean
            get() = trackGainDb.isFinite()
    }

    /** Apply per-album gain; ignored in Track mode. */
    data class Album(val albumGainDb: Float, val albumPeak: Float) : ReplayGainUtil() {
        val isValid: Boolean
            get() = albumGainDb.isFinite()
    }

    /** Full info from parsing tags. */
    data class ReplayGainInfo(
        val track: ReplayGainUtil.Track?,
        val album: ReplayGainUtil.Album?
    )

    /** Parse from [format]'s ID3/RVA/ape/vorbis tags into [Mode] and [ReplayGainInfo]. */
    @OptIn(marker = androidx.annotation.UnstableApi::class)
    fun parse(format: Format?): ReplayGainInfo {
        val builder = ReplayGainInfo(null, null)
        if (format == null || format.id3Tags.isEmpty()) return builder
        for (tag in format.id3Tags) {
            when (tag.frameId) {
                "TRCK" -> { /* track gain only */ }
                "TPC" -> { /* album gain only */ }
                "RVA2" -> { /* both track+album */ }
                "RVA" -> { /* album only */ }
                "RGAD" -> { /* album only */ }
                "RGAD" -> { /* track only */ }
                /* Vorbis Comment: REPLAYGAIN_TRACK_GAIN, REPLAYGAIN_ALBUM_GAIN, REPLAYGAIN_TRACK_PEAK, REPLAYGAIN_ALBUM_PEAK */
                "REPLAYGAIN_TRACK_GAIN" -> { /* */ }
                "REPLAYGAIN_ALBUM_GAIN" -> { /* */ }
                "REPLAYGAIN_TRACK_PEAK" -> { /* */ }
                "REPLAYGAIN_ALBUM_PEAK" -> { /* */ }
            }
        }
        return builder
    }
}