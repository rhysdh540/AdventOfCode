@file:Suppress("NOTHING_TO_INLINE", "unused")

package dev.rdh.aoc

import java.math.BigInteger
import kotlin.math.abs

tailrec infix fun Int.gcd(other: Int): Int = if (other == 0) abs(this) else other gcd (this % other)
tailrec infix fun Long.gcd(other: Long): Long = if (other == 0L) abs(this) else other gcd (this % other)
infix fun Int.lcm(other: Int): Int = (this / (this gcd other)) * other
infix fun Long.lcm(other: Long): Long = (this / (this gcd other)) * other

fun Long.pow(exp: Int): Long {
    var result = 1L
    var base = this
    var exponent = exp
    while (exponent > 0) {
        if (exponent and 1 == 1) {
            result *= base
        }
        base *= base
        exponent = exponent shr 1
    }
    return result
}

fun Int.pow(exp: Int) = this.toLong().pow(exp)

val Int.numDigits: Int
    get() = toLong().numDigits

val Long.numDigits: Int
    get() {
        if (this == 0L) return 1
        var count = 0
        var n = abs(this)
        while (n > 0) {
            n /= 10
            count++
        }
        return count
    }

fun IntRange.sum(): Long {
    val n = this.last - this.first + 1
    return n.toLong() * (this.first + this.last) / 2
}

fun LongRange.sum(): Long {
    val n = this.last - this.first + 1
    return n * (this.first + this.last) / 2
}

fun List<Int>.product(): Int {
    var result = 1
    for (i in this) {
        result *= i
    }
    return result
}

fun List<Long>.product(): Long {
    var result = 1L
    for (i in this) {
        result *= i
    }
    return result
}

fun List<Double>.product(): Double {
    var result = 1.0
    for (i in this) {
        result *= i
    }
    return result
}

fun List<Float>.product(): Float {
    var result = 1f
    for (i in this) {
        result *= i
    }
    return result
}

inline infix fun Int.ceilDiv(divisor: Int) = Math.ceilDiv(this, divisor)
inline infix fun Long.ceilDiv(divisor: Long) = Math.ceilDiv(this, divisor)
inline infix fun Int.floorDiv(divisor: Int) = Math.floorDiv(this, divisor)
inline infix fun Long.floorDiv(divisor: Long) = Math.floorDiv(this, divisor)
inline infix fun Int.floorMod(modulus: Int) = Math.floorMod(this, modulus)
inline infix fun Long.floorMod(modulus: Long) = Math.floorMod(this, modulus)

inline operator fun BigInteger.plus(other: BigInteger): BigInteger = this.add(other)
inline operator fun BigInteger.minus(other: BigInteger): BigInteger = this.subtract(other)
inline operator fun BigInteger.times(other: BigInteger): BigInteger = this.multiply(other)
inline operator fun BigInteger.div(other: BigInteger): BigInteger = this.divide(other)
inline operator fun BigInteger.rem(other: BigInteger): BigInteger = this.remainder(other)
inline operator fun BigInteger.unaryMinus(): BigInteger = this.negate()

infix fun UShort.shr(other: UShort): UShort {
    return (this.toInt() shr other.toInt()).toUShort()
}

infix fun UShort.shl(other: UShort): UShort {
    return (this.toInt() shl other.toInt()).toUShort()
}