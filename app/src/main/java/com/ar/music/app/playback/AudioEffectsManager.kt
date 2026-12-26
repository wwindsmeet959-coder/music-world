package com.ar.music.app.playback

import android.media.audiofx.BassBoost
import android.media.audiofx.Equalizer
import android.media.audiofx.LoudnessEnhancer
import android.media.audiofx.Visualizer
import android.util.Log
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.math.abs
import kotlin.math.log10
import kotlin.math.roundToInt

/**
 * Owns the audio effects attached to the playback audio session.
 *
 * - 5-band equalizer mapped onto the device equalizer's bands.
 * - Optional bass boost.
 * - Optional [Visualizer] that publishes a 64-bin waveform for the UI.
 *
 * Instances are shared application-wide via Hilt so the ViewModel can update settings while
 * [PlaybackService] reports the active audio session id.
 */
@Singleton
class AudioEffectsManager @Inject constructor() {

    private val lock = Any()

    private val _waveform = MutableStateFlow(FloatArray(WAVEFORM_BINS))
    val waveform: StateFlow<FloatArray> = _waveform.asStateFlow()

    private val _active = MutableStateFlow(false)
    val active: StateFlow<Boolean> = _active.asStateFlow()

    private var sessionId: Int = 0
    private var eqEnabled: Boolean = false
    private var eqBands: List<Float> = List(EQ_BANDS) { 0f }
    private var bassEnabled: Boolean = false
    private var bassStrength: Float = 0.5f
    private var loudnessBoostGainMb: Int = 0
    private var loudnessUnavailableSessionId: Int = 0

    private var equalizer: Equalizer? = null
    private var bassBoost: BassBoost? = null
    private var loudnessEnhancer: LoudnessEnhancer? = null
    private var visualizer: Visualizer? = null

    @Volatile
    private var visualizerPermitted: Boolean = false

    @Volatile
    private var visualizerWanted: Boolean = false

    private val uiFrequenciesMilliHz = intArrayOf(
        60_000,     // 60 Hz
        240_000,    // 240 Hz
        1_000_000,  // 1 kHz
        3_500_000,  // 3.5 kHz
        9_000_000,  // 9 kHz
    )

    /**
     * Applies the equalizer configuration. [bands] are gains in `-1f..1f` ordered from low to
     * high frequency. A list without exactly five entries resets the bands to flat.
     */
    fun applyEqualizer(enabled: Boolean, bands: List<Float>) {
        synchronized(lock) {
            eqEnabled = enabled
            eqBands = bands.take(EQ_BANDS).takeIf { it.size == EQ_BANDS }
                ?: List(EQ_BANDS) { 0f }
            rebuildEqualizerLocked()
        }
    }

    /**
     * Enables or disables bass boost with a strength in `0f..1f`.
     */
    fun applyBassBoost(enabled: Boolean, strength: Float = 0.5f) {
        synchronized(lock) {
            bassEnabled = enabled
            bassStrength = strength.coerceIn(0f, 1f)
            rebuildBassBoostLocked()
        }
    }

    /**
     * Applies an automatic loudness gain in millibels (`0` disables the enhancer).
     * Clamped to 160% linear gain (+4.08 dB ≈ 408 mB).
     */
    fun applyLoudnessBoost(gainMb: Int) {
        val clamped = gainMb.coerceIn(0, MAX_LOUDNESS_GAIN_MB)
        synchronized(lock) {
            if (clamped == loudnessBoostGainMb && (clamped == 0 || loudnessEnhancer != null || loudnessUnavailableSessionId == sessionId)) {
                return
            }
            loudnessBoostGainMb = clamped
            updateLoudnessEnhancerLocked()
        }
    }

    /**
     * Attaches effects to an ExoPlayer audio session id. Called from [PlaybackService].
     */
    fun attachSession(id: Int) {
        synchronized(lock) {
            if (id == sessionId && id != 0) return
            releaseEffectsLocked()
            sessionId = id
            loudnessUnavailableSessionId = 0
            if (id != 0) {
                rebuildEqualizerLocked()
                rebuildBassBoostLocked()
                updateLoudnessEnhancerLocked()
                refreshVisualizerLocked()
            }
        }
    }

    /**
     * Releases all effects and detaches from the current audio session.
     */
    fun detachSession() {
        synchronized(lock) {
            releaseEffectsLocked()
            sessionId = 0
            _active.value = false
        }
    }

    fun setVisualizerPermission(permitted: Boolean) {
        visualizerPermitted = permitted
        synchronized(lock) { refreshVisualizerLocked() }
    }

    fun setVisualizerWanted(wanted: Boolean) {
        visualizerWanted = wanted
        synchronized(lock) { refreshVisualizerLocked() }
    }

    private fun rebuildEqualizerLocked() {
        releaseEqualizerLocked()
        if (!eqEnabled || sessionId == 0) return
        try {
            val eq = Equalizer(0, sessionId)
            val range = eq.bandLevelRange
            val minLevel = range[0].toInt()
            val maxLevel = range[1].toInt()
            val numberOfBands = eq.numberOfBands.toInt()

            if (numberOfBands > 0) {
                val bandLevels = IntArray(numberOfBands) { Int.MIN_VALUE }

                for (i in 0 until EQ_BANDS) {
                    var bestDiff = Int.MAX_VALUE
                    var bestBand = 0
                    for (band in 0 until numberOfBands) {
                        val diff = abs(
                            eq.getCenterFreq(band.toShort()) - uiFrequenciesMilliHz[i]
                        )
                        if (diff < bestDiff) {
                            bestDiff = diff
                            bestBand = band
                        }
                    }
                    val gain = (eqBands[i].coerceIn(-1f, 1f) * 1200f).toInt()
                    bandLevels[bestBand] = gain.coerceIn(minLevel, maxLevel)
                }

                for (band in 0 until numberOfBands) {
                    val stored = bandLevels[band]
                    val level = if (stored == Int.MIN_VALUE) {
                        0.coerceIn(minLevel, maxLevel)
                    } else {
                        stored
                    }
                    try {
                        eq.setBandLevel(band.toShort(), level.toShort())
                    } catch (t: Throwable) {
                        Log.w(TAG, "Unable to set equalizer band $band", t)
                    }
                }
            }

            eq.enabled = true
            equalizer = eq
        } catch (t: Throwable) {
            Log.w(TAG, "Equalizer unavailable for session $sessionId", t)
        }
    }

    private fun rebuildBassBoostLocked() {
        releaseBassBoostLocked()
        if (!bassEnabled || sessionId == 0) return
        try {
            val boost = BassBoost(0, sessionId)
            boost.setStrength((bassStrength * 1000f).toInt().toShort())
            boost.enabled = true
            bassBoost = boost
        } catch (t: Throwable) {
            Log.w(TAG, "Bass boost unavailable for session $sessionId", t)
        }
    }

    private fun updateLoudnessEnhancerLocked() {
        if (loudnessBoostGainMb <= 0 || sessionId == 0) {
            releaseLoudnessEnhancerLocked()
            return
        }
        if (loudnessUnavailableSessionId == sessionId) return
        try {
            val enhancer = loudnessEnhancer ?: LoudnessEnhancer(sessionId).also {
                loudnessEnhancer = it
            }
            enhancer.setTargetGain(loudnessBoostGainMb)
            if (!enhancer.enabled) {
                enhancer.enabled = true
            }
        } catch (t: Throwable) {
            Log.w(TAG, "Loudness enhancer unavailable for session $sessionId", t)
            loudnessUnavailableSessionId = sessionId
            releaseLoudnessEnhancerLocked()
        }
    }

    private fun refreshVisualizerLocked() {
        val shouldRun = visualizerWanted && visualizerPermitted && sessionId != 0
        if (!shouldRun) {
            releaseVisualizerLocked()
            _active.value = false
            return
        }

        if (visualizer != null) {
            _active.value = true
            return
        }

        try {
            val captureSize = Visualizer.getCaptureSizeRange()[0].coerceAtLeast(128)
            val instance = Visualizer(sessionId)
            instance.captureSize = captureSize
            instance.setDataCaptureListener(
                object : Visualizer.OnDataCaptureListener {
                    override fun onWaveFormDataCapture(
                        visualizer: Visualizer?,
                        waveform: ByteArray?,
                        samplingRate: Int,
                    ) {
                        if (waveform == null || waveform.isEmpty()) return
                        val samples = FloatArray(WAVEFORM_BINS)
                        val length = waveform.size
                        for (i in 0 until WAVEFORM_BINS) {
                            val index = ((length * i) / WAVEFORM_BINS)
                                .coerceIn(0, length - 1)
                            samples[i] = (((waveform[index].toInt() and 0xFF) - 128) / 128f)
                                .coerceIn(-1f, 1f)
                        }
                        _waveform.value = samples
                    }

                    override fun onFftDataCapture(
                        visualizer: Visualizer?,
                        fft: ByteArray?,
                        samplingRate: Int,
                    ) = Unit
                },
                Visualizer.getMaxCaptureRate() / 2,
                true,
                false,
            )
            instance.enabled = true
            visualizer = instance
            _active.value = true
        } catch (t: Throwable) {
            Log.w(TAG, "Visualizer unavailable", t)
            visualizer = null
            _active.value = false
        }
    }

    private fun releaseEqualizerLocked() {
        equalizer?.let { eq ->
            try {
                eq.enabled = false
            } catch (_: Throwable) {
            }
            try {
                eq.release()
            } catch (_: Throwable) {
            }
        }
        equalizer = null
    }

    private fun releaseBassBoostLocked() {
        bassBoost?.let { boost ->
            try {
                boost.enabled = false
            } catch (_: Throwable) {
            }
            try {
                boost.release()
            } catch (_: Throwable) {
            }
        }
        bassBoost = null
    }

    private fun releaseLoudnessEnhancerLocked() {
        loudnessEnhancer?.let { enhancer ->
            try {
                enhancer.enabled = false
            } catch (_: Throwable) {
            }
            try {
                enhancer.release()
            } catch (_: Throwable) {
            }
        }
        loudnessEnhancer = null
    }

    private fun releaseVisualizerLocked() {
        visualizer?.let { instance ->
            try {
                instance.enabled = false
            } catch (_: Throwable) {
            }
            try {
                instance.release()
            } catch (_: Throwable) {
            }
        }
        visualizer = null
    }

    private fun releaseEffectsLocked() {
        releaseEqualizerLocked()
        releaseBassBoostLocked()
        releaseLoudnessEnhancerLocked()
        releaseVisualizerLocked()
        _active.value = false
    }

    companion object {
        private const val TAG = "AudioEffectsManager"
        private const val EQ_BANDS = 5
        private const val WAVEFORM_BINS = 64

        /** Linear 1.6x amplitude (160% volume) expressed in millibels (+4.08 dB ≈ 408 mB). */
        val MAX_LOUDNESS_GAIN_MB: Int = (2000.0 * log10(1.6)).roundToInt()
    }
}
