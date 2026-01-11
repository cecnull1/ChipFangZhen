package com.github.cecnull1.chip

import java.lang.foreign.ValueLayout
import kotlin.math.round

class Bit8PCM(pcm: ByteArray, sampleRate: Long): Chip(1+pcm.size.toLong(), sampleRate) {
    init {
        pcm.forEachIndexed { index, byte ->
            registers[ValueLayout.JAVA_BYTE, index.toLong()+1] = byte
        }
    }

    var isStart: Boolean
        get() {
            return registers[ValueLayout.JAVA_BOOLEAN, 0]
        }
        set(value) {
            registers[ValueLayout.JAVA_BOOLEAN, 0] = value
        }

    private var pcmCount = .0

    override fun update(t: Long, s: Float): Double {
        if (isStart) {
            if (pcmCount < registers.byteSize()-1) {
                val b = registers[ValueLayout.JAVA_BYTE, pcmCount.toLong()+1]
                pcmCount += 1/s*clock
                return b/256.0
            }
        } else {
            pcmCount = .0
        }
        return .0
    }
}