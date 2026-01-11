package com.github.cecnull1

import be.tarsos.dsp.AudioEvent
import be.tarsos.dsp.io.TarsosDSPAudioFormat
import be.tarsos.dsp.io.jvm.AudioPlayer
import com.github.cecnull1.chip.Bit8PCM
import com.github.cecnull1.chip.ShaXinPian
import java.io.File

fun main() {
    val sampleRate = 44100f
    val bufferSize = 1024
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

val wavKick = readWav8Bit(File("kick.wav"))

val wavSnare = readWav8Bit(File("snare.wav"))

val wavHihat = readWav8Bit(File("hihat.wav"))

val chip = ShaXinPian()

val chip2 = Bit8PCM(wavKick.first.map {
    (it+127).toByte()
}.toByteArray(), wavKick.second)

val chip3 = Bit8PCM(wavSnare.first.map {
    (it+127).toByte()
}.toByteArray(), wavSnare.second)

val chip4 = Bit8PCM(wavHihat.first.map {
    (it+127).toByte()
}.toByteArray(), wavHihat.second)

val bassNotes = shortArrayOf(
    440_0,
    220_0,
    110_0,
    55_0,
)

val bassNotes2 = doubleArrayOf(
    1.0/1.0,
    5.0/4.0,
    3.0/2.0,
    3.0/2.0,
)

fun func(t: Long, s: Float): Double {
    val bpmt = t/s*128/60
    return (chip2.apply {
        isStart = (bpmt%1)<0.5
    }.update(t, s))/2 + (chip3.apply {
        isStart = (bpmt%2)>=1
    }.update(t, s))/2+ (chip4.apply {
        isStart = (bpmt%.5)<0.25
    }.update(t, s))/3 + (chip.apply {
        duty = (bpmt*8192.toDouble()).toInt().toShort()
        pitch = (bassNotes[(bpmt*4).toInt()%4]*bassNotes2[(bpmt/4).toInt()%4]).toInt().toShort()
    }.update(t, s))/8
}

class EndException: Exception("END") {
    override fun fillInStackTrace(): Throwable? {
        return null
    }
}