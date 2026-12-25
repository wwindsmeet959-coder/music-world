package com.ar.music.app.playback

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFocusRequest
import android.media.AudioFormat
import android.media.AudioManager
import android.media.AudioTrack
import java.util.Random
import kotlin.math.exp
import kotlin.math.max
import kotlin.math.min
import kotlin.math.pow
import kotlin.math.sin

/**
 * Short synthesized launch chime played on app start.
 *
 * The sound is two short sine tones (C5 + G5) with a small upward pitch glide, an exponential
 * decay and a brief noise transient. Synthesis matches the original app's 0.9 s, 44.1 kHz mono
 * PCM chime. Playback respects the device ringer mode and the requested volume.
 */
object LaunchSound {

    private const val SAMPLE_RATE = 44_100
    private const val CHIME_DURATION_SECONDS = 0.9
    private const val PLAY_DURATION_MS = 1050
    private const val NOISE_LENGTH = 3969

    @Volatile
    private var activeTrack: AudioTrack? = null

    @Volatile
    private var generation: Int = 0

    @Volatile
    private var pcm: ShortArray? = null

    /**
     * Plays the launch chime. [context] is optional; when supplied it is used for audio focus
     * and ringer-mode checks. [volume] is a linear multiplier in `0f..1f`.
     */
    @JvmOverloads
    fun play(context: Context? = null, volume: Float = 1f) {
        val safeVolume = volume.coerceIn(0f, 1f)
        if (safeVolume <= 0f) {
            stop()
            return
        }

        val appContext = context?.applicationContext
        val currentGeneration = synchronized(this) {
            generation++
            generation
        }

        val samples = pcm ?: synthesize().also { pcm = it }
        Thread(
            {
                render(appContext, currentGeneration, samples, safeVolume)
            },
            "ar-launch-sound",
        ).start()
    }

    /**
     * Stops the chime if it is currently playing.
     */
    fun stop() {
        val track: AudioTrack?
        synchronized(this) {
            generation++
            track = activeTrack
            activeTrack = null
        }
        if (track != null) {
            try {
                track.pause()
            } catch (_: Throwable) {
            }
            try {
                track.flush()
            } catch (_: Throwable) {
            }
            try {
                track.release()
            } catch (_: Throwable) {
            }
        }
    }

    private fun render(
        context: Context?,
        expectedGeneration: Int,
        samples: ShortArray,
        volume: Float,
    ) {
        val audioManager = context?.getSystemService(AudioManager::class.java)

        val focusAttributes = AudioAttributes.Builder()
            .setUsage(AudioAttributes.USAGE_ASSISTANCE_SONIFICATION)
            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
            .build()

        val focusRequest = if (context != null) {
            AudioFocusRequest.Builder(AudioManager.AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK)
                .setAudioAttributes(focusAttributes)
                .setWillPauseWhenDucked(false)
                .setOnAudioFocusChangeListener { _ -> }
                .build()
        } else {
            null
        }

        var focusGranted = false
        var track: AudioTrack? = null
        try {
            if (expectedGeneration != generation) return

            val focusResult = if (audioManager != null && focusRequest != null) {
                audioManager.requestAudioFocus(focusRequest)
            } else {
                AudioManager.AUDIOFOCUS_REQUEST_GRANTED
            }
            if (focusResult != AudioManager.AUDIOFOCUS_REQUEST_GRANTED) return
            focusGranted = true

            if (expectedGeneration != generation) return

            val ringerMode = runCatching { audioManager?.ringerMode }.getOrNull()
            if (ringerMode == AudioManager.RINGER_MODE_SILENT) return

            val trackAttributes = AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_ASSISTANCE_SONIFICATION)
                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                .build()

            val format = AudioFormat.Builder()
                .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                .setSampleRate(SAMPLE_RATE)
                .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                .build()

            val minBuffer = AudioTrack.getMinBufferSize(
                SAMPLE_RATE,
                AudioFormat.CHANNEL_OUT_MONO,
                AudioFormat.ENCODING_PCM_16BIT,
            )
            val built = AudioTrack.Builder()
                .setAudioAttributes(trackAttributes)
                .setAudioFormat(format)
                .setBufferSizeInBytes(max(minBuffer, samples.size * 2))
                .setTransferMode(AudioTrack.MODE_STATIC)
                .build()
            track = built

            val published = synchronized(this) {
                if (expectedGeneration == generation) {
                    activeTrack = built
                    true
                } else {
                    false
                }
            }
            if (!published) return

            built.setVolume(volume)
            built.write(samples, 0, samples.size)
            if (expectedGeneration == generation) {
                built.play()
            }

            var elapsed = 0
            while (elapsed < PLAY_DURATION_MS && expectedGeneration == generation) {
                try {
                    Thread.sleep(25L)
                } catch (_: InterruptedException) {
                    break
                }
                elapsed += 25
            }
        } catch (_: Throwable) {
            // Audio playback is best-effort; ignore device audio failures.
        } finally {
            if (track != null) {
                try {
                    track.stop()
                } catch (_: Throwable) {
                }
                try {
                    track.flush()
                } catch (_: Throwable) {
                }
                try {
                    track.release()
                } catch (_: Throwable) {
                }
                synchronized(this) {
                    if (activeTrack === track) {
                        activeTrack = null
                    }
                }
            }
            if (focusGranted && audioManager != null && focusRequest != null) {
                try {
                    audioManager.abandonAudioFocusRequest(focusRequest)
                } catch (_: Throwable) {
                }
            }
        }
    }

    private fun synthesize(): ShortArray {
        val sampleRate = SAMPLE_RATE.toDouble()
        val totalSamples = (CHIME_DURATION_SECONDS * sampleRate).toInt()
        val output = ShortArray(totalSamples)
        val frequencies = doubleArrayOf(523.25, 783.99)

        val random = Random()
        val noise = DoubleArray(NOISE_LENGTH) { random.nextDouble() * 2.0 - 1.0 }

        for (i in 0 until totalSamples) {
            val t = i / sampleRate
            var sample = 0.0

            for (frequency in frequencies) {
                val glide = min(t / 0.08, 1.0)
                val targetFrequency = (glide * 0.15 + 1.0) * frequency
                val phase = if (t < 0.08) {
                    frequency * t + (targetFrequency - frequency) * 0.5 * t
                } else {
                    (t - 0.08) * (targetFrequency - frequency) +
                        (0.15 * frequency * 0.5 * 0.08) +
                        frequency * t
                }
                sample += sin(phase * 2.0 * Math.PI) *
                    exp(-t / 0.22) *
                    0.55 *
                    0.38
            }

            if (t < 0.09) {
                val index = (t * sampleRate).toInt().coerceIn(0, NOISE_LENGTH - 1)
                val previous = if (index > 0) noise[index - 1] else 0.0
                sample += (1.0 - index.toDouble() / NOISE_LENGTH).pow(2.0) *
                    0.12 *
                    (noise[index] - previous)
            }

            output[i] = (sample.coerceIn(-1.0, 1.0) * 32767.0 * 0.8).toInt().toShort()
        }
        return output
    }
}
