package com.github.cecnull1.chip

import java.lang.foreign.Arena
import java.lang.foreign.MemorySegment

abstract class Chip(size: Long, val clock: Long = 40_000_000L) {
    protected open var clockTick: Double = .0
    protected val memory: Arena = Arena.ofAuto()
    protected val registers: MemorySegment = memory.allocate(size)
    abstract fun update(t: Long, s: Float): Double
}