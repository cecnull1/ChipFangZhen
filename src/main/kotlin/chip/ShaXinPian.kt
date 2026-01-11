package com.github.cecnull1.chip

import java.lang.foreign.ValueLayout

class ShaXinPian: Chip(4) {
    var pulseCount: Double = .0

    override fun update(t: Long, s: Float): Double {
        pulseCount += pitch.toUShort().toDouble()/10/s
        pulseCount %= 1
        return if (pulseCount>=(duty.toUShort().toDouble()/65535.0)) 1.0 else -1.0
    }

    var duty: Short
        get() {
            return registers[ValueLayout.JAVA_SHORT_UNALIGNED, 0]
        }
        set(value) {
            registers[ValueLayout.JAVA_SHORT_UNALIGNED, 0] = value
        }

    var pitch: Short
        get() {
            return registers[ValueLayout.JAVA_SHORT_UNALIGNED, 2]
        }
        set(value) {
            registers[ValueLayout.JAVA_SHORT_UNALIGNED, 2] = value
        }
}