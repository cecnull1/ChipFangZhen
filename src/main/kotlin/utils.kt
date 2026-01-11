package com.github.cecnull1

import java.io.File
import javax.sound.sampled.AudioSystem

fun readWav8Bit(file: File): Pair<ByteArray, Long> {
    AudioSystem.getAudioInputStream(file).use { audioStream ->
        val format = audioStream.format

        // 检查是否为 8 位 PCM
        require(format.encoding == javax.sound.sampled.AudioFormat.Encoding.PCM_SIGNED ||
                format.encoding == javax.sound.sampled.AudioFormat.Encoding.PCM_UNSIGNED) {
            "Only PCM WAV files supported"
        }

        require(format.sampleSizeInBits == 8) {
            "Only 8-bit depth supported, got ${format.sampleSizeInBits}"
        }

        // 对于 8-bit，frame size 应等于 channels（因为每采样点 1 字节）
        val channels = format.channels
        val frameSize = format.frameSize
        require(frameSize == channels) {
            "Unexpected frame size for 8-bit audio"
        }

        // 读取全部音频数据
        val totalBytes = audioStream.available().toLong()
        val rawData = ByteArray(totalBytes.toInt())
        var bytesRead = 0
        while (bytesRead < rawData.size) {
            val result = audioStream.read(rawData, bytesRead, rawData.size - bytesRead)
            if (result == -1) break
            bytesRead += result
        }
        // 调整长度（以防 available() 预估不准）
        val actualData = if (bytesRead < rawData.size) {
            rawData.copyOf(bytesRead)
        } else {
            rawData
        }

        val sampleRate = format.sampleRate.toLong()

        return actualData to sampleRate
    }
}