package com.github.cecnull1.song

import com.github.cecnull1.EndException
import com.github.cecnull1.chip.CasioPV1000

val casioPV1000 = CasioPV1000()

val channel2Notes = byteArrayOf(
    0x1F, 0x0E, 0x1F, 0x0E,
    0x1F, 0x0E, 0x1F, 0x0E,
    0x27, 0x16, 0x27, 0x16,
    0x27, 0x16, 0x27, 0x16,
    0x1B, 0x08, 0x1B, 0x08,
    0x1B, 0x08, 0x1B, 0x08,
    0x1F, 0x16, 0x1F, 0x16,
    0x1F, 0x16, 0x1F, 0x16
)

val channel3Notes = byteArrayOf(
    0x0f, 0x17, 0x09, 0x17
)

val channel3Kick = byteArrayOf(
    0x28, 0x24, 0x1f, 0x19,
    0x12, 0x09, 0x00, 0x3f,
    0x3f, 0x3f, 0x3f, 0x3f,
    0x3f, 0x3f, 0x3f, 0x3f
)

val channel2Kick = byteArrayOf(
    0x2c, 0x2b, 0x29, 0x27,
    0x25, 0x22, 0x1f, 0x1d,
    0x3f, 0x3f, 0x3f, 0x3f,
    0x3f, 0x3f, 0x3f, 0x3f
)

val channel1Kick = byteArrayOf(
    0x1f, 0x1b, 0x17, 0x12,
    0x0c, 0x06, 0x00, 0x3f,
    0x3f, 0x3f, 0x3f, 0x3f,
    0x3f, 0x3f, 0x3f, 0x3f
)

val channel3Lead = arrayOf(
    // 1
    byteArrayOf(
        0x2d, 0x2d, 0x2d, 0x2d,
        0x2b, 0x2b, 0x2b, 0x2b,
        0x3f, 0x3f, 0x3f, 0x3f,
        0x2d, 0x2f, 0x2f, 0x2f,
    ),
    byteArrayOf(
        0x24, 0x24, 0x27, 0x27,
        0x2b, 0x2b, 0x27, 0x27,
        0x3f, 0x3f, 0x3f, 0x3f,
        0x24, 0x24, 0x1f, 0x1f,
    ),
    byteArrayOf(
        0x2e, 0x2e, 0x2d, 0x2d,
        0x2b, 0x2b, 0x27, 0x27,
        0x3f, 0x3f, 0x3f, 0x3f,
        0x2f, 0x2f, 0x33, 0x33,
    ),
    byteArrayOf(
        0x2d, 0x2d, 0x2b, 0x2b,
        0x2d, 0x2d, 0x2b, 0x2b,
        0x3f, 0x3f, 0x3f, 0x3f,
        0x2d, 0x2d, 0x2e, 0x2e,
    ),

    // 2
    byteArrayOf(
        0x2d, 0x2d, 0x2d, 0x2d,
        0x2b, 0x2b, 0x2b, 0x2b,
        0x3f, 0x3f, 0x3f, 0x3f,
        0x2d, 0x2f, 0x2f, 0x2f,
    ),
    byteArrayOf(
        0x24, 0x24, 0x27, 0x27,
        0x2b, 0x2b, 0x27, 0x27,
        0x3f, 0x3f, 0x3f, 0x3f,
        0x24, 0x24, 0x1f, 0x1f,
    ),
    byteArrayOf(
        0x2e, 0x2e, 0x2d, 0x2d,
        0x2b, 0x2b, 0x27, 0x27,
        0x3f, 0x3f, 0x3f, 0x3f,
        0x2f, 0x2f, 0x33, 0x33,
    ),
    byteArrayOf(
        0x2d, 0x2d, 0x2b, 0x2b,
        0x2d, 0x2d, 0x2b, 0x2b,
        0x3f, 0x3f, 0x3f, 0x3f,
        0x2d, 0x2d, 0x2e, 0x2e,
    ),


)

fun pv1000Song(t: Long, s: Float): Double = casioPV1000.apply {
    am = 0b11
    val bpmt = (t/s)*60/(3+4)
    val switch = booleanArrayOf(
        true,  true,  true, true,
        false, false, true, true
    )[(bpmt%8).toInt()]
    val switch2 = booleanArrayOf(
        true,  true,  true,  true,
        false, false, false, false,
        false, false, false, false,
        true,  true,  true,  true
    )[(bpmt%16).toInt()]
    when (bpmt.toInt()) {
        in 0..63 -> {
            pitch1 = 0x3f
            pitch2 = channel2Notes[(bpmt/2%32).toInt()]
            pitch3 = channel3Notes[(bpmt/16%4).toInt()]
        }
        in 64..127 -> {
            pitch1 = if (switch) 0x3f else {
                channel1Kick[(bpmt*8%16).toInt()]
            }
            pitch2 = if (switch) {
                (channel2Notes[(bpmt/2%32).toInt()])
            } else {
                channel2Kick[(bpmt*8%16).toInt()]
            }
            pitch3 = if (switch) {
                (channel3Notes[(bpmt/16%4).toInt()])
            } else {
                channel3Kick[(bpmt*8%16).toInt()]
            }
        }
        in 128..383 -> {
            pitch1 = if (switch) 0x3f else {
                channel1Kick[(bpmt*8%16).toInt()]
            }
            pitch2 = if (switch) {
                if (switch2) {
                    (channel2Notes[(bpmt/2%32).toInt()])
                } else {
                    0x3f
                }
            } else {
                channel2Kick[(bpmt*8%16).toInt()]
            }
            pitch3 = if (switch) {
                if (switch2) {
                    (channel3Notes[(bpmt/16%4).toInt()])
                } else {
                    (channel3Lead[(bpmt.toInt()-128)/16%channel3Lead.size][(bpmt*2%16).toInt()])
                }
            } else {
                channel3Kick[(bpmt*8%16).toInt()]
            }
            am = if (switch && !switch2) {
                0x00
            } else {
                0x11
            }
        }
        in 384..447 -> {
            pitch1 = if (switch) 0x3f else {
                channel1Kick[(bpmt*8%16).toInt()]
            }
            pitch2 = if (switch) {
                (channel2Notes[(bpmt/2%32).toInt()])
            } else {
                channel2Kick[(bpmt*8%16).toInt()]
            }
            pitch3 = if (switch) {
                (channel3Notes[(bpmt/16%4).toInt()])
            } else {
                channel3Kick[(bpmt*8%16).toInt()]
            }
        }
        in 448..575 -> {
            pitch1 = if (switch) 0x3f else {
                channel1Kick[(bpmt*8%16).toInt()]
            }
            pitch2 = if (switch) {
                if (switch2) {
                    (channel2Notes[(bpmt/2%32).toInt()])
                } else {
                    0x3f
                }
            } else {
                channel2Kick[(bpmt*8%16).toInt()]
            }
            pitch3 = if (switch) {
                if (switch2) {
                    (channel3Notes[(bpmt/16%4).toInt()])
                } else {
                    0x3f
                }
            } else {
                channel3Kick[(bpmt*8%16).toInt()]
            }
        }
        in 576..639 -> {
            pitch1 = if (switch) 0x3f else {
                channel1Kick[(bpmt*8%16).toInt()]
            }
            pitch2 = if (switch) {
                (channel2Notes[(bpmt/2%32).toInt()])
            } else {
                channel2Kick[(bpmt*8%16).toInt()]
            }
            pitch3 = if (switch) {
                (channel3Notes[(bpmt/16%4).toInt()])
            } else {
                channel3Kick[(bpmt*8%16).toInt()]
            }
        }
        else -> {
            throw EndException()
        }
    }
}.update(t, s)