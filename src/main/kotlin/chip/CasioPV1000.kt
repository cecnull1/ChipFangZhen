package com.github.cecnull1.chip

import java.lang.foreign.ValueLayout
import java.util.logging.Logger.getLogger
import kotlin.experimental.and
import kotlin.math.pow

class CasioPV1000: Chip(4, 17_897_727) {
    override fun update(t: Long, s: Float): Double {
        clockTick += clock/16/s

        val raw1 = chanRaw(pitch1)
        val raw2 = chanRaw(pitch2)
        val raw3 = chanRaw(pitch3)

        val out1 = if (am.and(0x2) != 0.toByte()) raw1 * raw2 else raw1
        val out2 = if (am.and(0x1) != 0.toByte()) raw2 * raw3 else raw2

        return mix(out1, out2, raw3)
    }

    private fun mix(n1: Double, n2: Double, n3: Double): Double {
        val sum = n1 + n2 + n3
        return 1.0 - 0.5.pow(sum)
    }

    private fun chanRaw(pitch: Byte): Double {
        return if (pitch != 0x3f.toByte()) e(clockTick / (0x3f - pitch)) else 1.0
    }

    private fun e(t: Double): Double {
        return (t%128>=64).compareTo(true).toDouble()
    }

    var pitch1: Byte
        get() = registers[ValueLayout.JAVA_BYTE, 0]
        set(value) {
            registers[ValueLayout.JAVA_BYTE, 0] = value
        }

    var pitch2: Byte
        get() = registers[ValueLayout.JAVA_BYTE, 1]
        set(value) {
            registers[ValueLayout.JAVA_BYTE, 1] = value
        }

    var pitch3: Byte
        get() = registers[ValueLayout.JAVA_BYTE, 2]
        set(value) {
            registers[ValueLayout.JAVA_BYTE, 2] = value
        }

    var am: Byte
        get() = registers[ValueLayout.JAVA_BYTE, 3]
        set(value) {
            registers[ValueLayout.JAVA_BYTE, 3] = value
        }
}