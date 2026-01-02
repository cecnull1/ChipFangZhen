package com.github.cecnull1

import be.tarsos.dsp.AudioEvent
import be.tarsos.dsp.io.TarsosDSPAudioFormat
import be.tarsos.dsp.io.jvm.AudioPlayer
import com.github.cecnull1.song.pv1000Song

fun main() {
    val sampleRate = 48000f
    val bufferSize = 256
    val channels = 1

    val audioFormat = TarsosDSPAudioFormat(
        TarsosDSPAudioFormat.Encoding.PCM_SIGNED,
        sampleRate,
        16, // bits per sample
        channels,
        channels * 2, // frame size in bytes (16-bit = 2 bytes)
        sampleRate,
        false // little-endian (standard on most systems)
    )

    val player = AudioPlayer(audioFormat)

    var sampleCount: Long = 0

    try {
        while (true) {
            val buffer = FloatArray(bufferSize)
            for (i in buffer.indices) {
                val t = sampleCount + i
                buffer[i] = func(t,sampleRate).toFloat()
            }
            val event = AudioEvent(audioFormat)
            event.floatBuffer = buffer

            player.process(event)
            sampleCount += bufferSize
        }
    } catch (e: Exception) {
        e.printStackTrace()
    } finally {
        player.processingFinished()
    }
}

fun func(t: Long, s: Float): Double {
    return pv1000Song(t, s)
}

class EndException: Exception("END") {
    override fun fillInStackTrace(): Throwable? {
        return null
    }
}