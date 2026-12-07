package com.example.audio

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import android.media.ToneGenerator
import android.media.AudioManager
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.sin

object SoundEffects {
    private var musicJob: Job? = null
    private val scope = CoroutineScope(Dispatchers.Default)

    fun playTap(enabled: Boolean) {
        if (!enabled) return
        playTone(ToneGenerator.TONE_PROP_BEEP, 55)
    }

    fun playCorrect(enabled: Boolean) {
        if (!enabled) return
        scope.launch {
            playSynthNotes(listOf(523.25, 659.25, 783.99), noteDurationMs = 90)
        }
    }

    fun playWrong(enabled: Boolean) {
        if (!enabled) return
        scope.launch {
            playSynthNotes(listOf(280.0, 220.0), noteDurationMs = 120)
        }
    }

    fun playLevelUp(enabled: Boolean) {
        if (!enabled) return
        scope.launch {
            playSynthNotes(listOf(523.25, 659.25, 783.99, 1046.5), noteDurationMs = 130)
        }
    }

    fun updateAmbientMusic(enabled: Boolean) {
        musicJob?.cancel()
        if (!enabled) return
        musicJob = scope.launch {
            val scale = listOf(261.63, 329.63, 392.00, 493.88, 392.00, 329.63)
            var idx = 0
            while (isActive) {
                playSoftNote(scale[idx % scale.size], durationMs = 450, amplitude = 0.06f)
                idx++
                delay(650)
            }
        }
    }

    private fun playTone(toneType: Int, durationMs: Int) {
        try {
            val tg = ToneGenerator(AudioManager.STREAM_MUSIC, 45)
            tg.startTone(toneType, durationMs)
            scope.launch {
                delay((durationMs + 40).toLong())
                tg.release()
            }
        } catch (_: Exception) {
        }
    }

    private suspend fun playSynthNotes(freqs: List<Double>, noteDurationMs: Int) {
        for (f in freqs) {
            playSoftNote(f, noteDurationMs, amplitude = 0.16f)
            delay(noteDurationMs.toLong())
        }
    }

    private fun playSoftNote(freqHz: Double, durationMs: Int, amplitude: Float) {
        try {
            val sampleRate = 22050
            val count = (sampleRate * (durationMs / 1000.0)).toInt().coerceAtLeast(1)
            val buffer = ShortArray(count)
            for (i in 0 until count) {
                val env = (1f - i.toFloat() / count).coerceIn(0f, 1f)
                val sample = sin(2.0 * PI * freqHz * i / sampleRate) * amplitude * env
                buffer[i] = (sample * Short.MAX_VALUE).toInt().toShort()
            }
            val track = AudioTrack.Builder()
                .setAudioAttributes(
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_GAME)
                        .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                        .build()
                )
                .setAudioFormat(
                    AudioFormat.Builder()
                        .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                        .setSampleRate(sampleRate)
                        .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                        .build()
                )
                .setBufferSizeInBytes(buffer.size * 2)
                .setTransferMode(AudioTrack.MODE_STATIC)
                .build()
            track.write(buffer, 0, buffer.size)
            track.play()
            scope.launch {
                delay((durationMs + 60).toLong())
                try {
                    track.stop()
                    track.release()
                } catch (_: Exception) {
                }
            }
        } catch (_: Exception) {
        }
    }
}
