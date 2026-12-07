@file:Suppress("unused")

package dev.rdh.aoc

@ConsistentCopyVisibility
data class Mat2l private constructor(val row0: Vec2l, val row1: Vec2l) {
    operator fun get(row: Int, column: Int): Long {
        val values = when (row) {
            0 -> row0
            1 -> row1
            else -> throw IndexOutOfBoundsException("Row $row outside 0..2")
        }
        return when (column) {
            0 -> values.x
            1 -> values.y
            else -> throw IndexOutOfBoundsException("Column $column outside 0..2")
        }
    }

    val column0: Vec2l get() = v(row0.x, row1.x)
    val column1: Vec2l get() = v(row0.y, row1.y)

    operator fun plus(other: Mat2l) = Mat2l(row0 + other.row0, row1 + other.row1)
    operator fun minus(other: Mat2l) = Mat2l(row0 - other.row0, row1 - other.row1)
    operator fun unaryMinus() = Mat2l(-row0, -row1)
    operator fun times(scalar: Long) = Mat2l(row0 * scalar, row1 * scalar)
    operator fun times(other: Vec2l) = v(row0 dot other, row1 dot other)
    operator fun times(other: Vec2i) = this * v(other.x.toLong(), other.y.toLong())
    operator fun times(other: Mat2l) = Mat2l.fromColumns(this * other.column0, this * other.column1)
    operator fun times(other: Mat2x3l) = Mat2x3l.fromColumns(this * other.column0, this * other.column1, this * other.column2)

    fun transpose() = Mat2l(column0, column1)
    fun determinant(): Long = row0.x * row1.y - row0.y * row1.x

    companion object {
        val IDENTITY = Mat2l(v(1L, 0L), v(0L, 1L))

        fun fromRows(row0: Vec2l, row1: Vec2l) = Mat2l(row0, row1)
        fun fromColumns(column0: Vec2l, column1: Vec2l) = Mat2l(
            v(column0.x, column1.x),
            v(column0.y, column1.y)
        )
    }
}

@ConsistentCopyVisibility
data class Mat2x3l private constructor(val row0: Vec3l, val row1: Vec3l) {
    operator fun get(row: Int, column: Int): Long {
        val values = when (row) {
            0 -> row0
            1 -> row1
            else -> throw IndexOutOfBoundsException("Row $row outside 0..2")
        }
        return when (column) {
            0 -> values.x
            1 -> values.y
            2 -> values.z
            else -> throw IndexOutOfBoundsException("Column $column outside 0..3")
        }
    }

    val column0: Vec2l get() = v(row0.x, row1.x)
    val column1: Vec2l get() = v(row0.y, row1.y)
    val column2: Vec2l get() = v(row0.z, row1.z)

    operator fun plus(other: Mat2x3l) = Mat2x3l(row0 + other.row0, row1 + other.row1)
    operator fun minus(other: Mat2x3l) = Mat2x3l(row0 - other.row0, row1 - other.row1)
    operator fun unaryMinus() = Mat2x3l(-row0, -row1)
    operator fun times(scalar: Long) = Mat2x3l(row0 * scalar, row1 * scalar)
    operator fun times(other: Vec3l) = v(row0 dot other, row1 dot other)
    operator fun times(other: Vec3i) = this * v(other.x.toLong(), other.y.toLong(), other.z.toLong())
    operator fun times(other: Mat3x2l) = Mat2l.fromColumns(this * other.column0, this * other.column1)
    operator fun times(other: Mat3l) = fromColumns(this * other.column0, this * other.column1, this * other.column2)

    fun transpose() = Mat3x2l.fromRows(column0, column1, column2)

    companion object {
        fun fromRows(row0: Vec3l, row1: Vec3l) = Mat2x3l(row0, row1)
        fun fromColumns(column0: Vec2l, column1: Vec2l, column2: Vec2l) = Mat2x3l(
            v(column0.x, column1.x, column2.x),
            v(column0.y, column1.y, column2.y)
        )
    }
}

@ConsistentCopyVisibility
data class Mat3x2l private constructor(val row0: Vec2l, val row1: Vec2l, val row2: Vec2l) {
    operator fun get(row: Int, column: Int): Long {
        val values = when (row) {
            0 -> row0
            1 -> row1
            2 -> row2
            else -> throw IndexOutOfBoundsException("Row $row outside 0..3")
        }
        return when (column) {
            0 -> values.x
            1 -> values.y
            else -> throw IndexOutOfBoundsException("Column $column outside 0..2")
        }
    }

    val column0: Vec3l get() = v(row0.x, row1.x, row2.x)
    val column1: Vec3l get() = v(row0.y, row1.y, row2.y)

    operator fun plus(other: Mat3x2l) = Mat3x2l(row0 + other.row0, row1 + other.row1, row2 + other.row2)
    operator fun minus(other: Mat3x2l) = Mat3x2l(row0 - other.row0, row1 - other.row1, row2 - other.row2)
    operator fun unaryMinus() = Mat3x2l(-row0, -row1, -row2)
    operator fun times(scalar: Long) = Mat3x2l(row0 * scalar, row1 * scalar, row2 * scalar)
    operator fun times(other: Vec2l) = v(row0 dot other, row1 dot other, row2 dot other)
    operator fun times(other: Vec2i) = this * v(other.x.toLong(), other.y.toLong())
    operator fun times(other: Mat2l) = fromColumns(this * other.column0, this * other.column1)
    operator fun times(other: Mat2x3l) = Mat3l.fromColumns(this * other.column0, this * other.column1, this * other.column2)

    fun transpose() = Mat2x3l.fromRows(column0, column1)

    companion object {
        fun fromRows(row0: Vec2l, row1: Vec2l, row2: Vec2l) = Mat3x2l(row0, row1, row2)
        fun fromColumns(column0: Vec3l, column1: Vec3l) = Mat3x2l(
            v(column0.x, column1.x),
            v(column0.y, column1.y),
            v(column0.z, column1.z)
        )
    }
}

@ConsistentCopyVisibility
data class Mat3l private constructor(val row0: Vec3l, val row1: Vec3l, val row2: Vec3l) {
    operator fun get(row: Int, column: Int): Long {
        val values = when (row) {
            0 -> row0
            1 -> row1
            2 -> row2
            else -> throw IndexOutOfBoundsException("Row $row outside 0..3")
        }
        return when (column) {
            0 -> values.x
            1 -> values.y
            2 -> values.z
            else -> throw IndexOutOfBoundsException("Column $column outside 0..3")
        }
    }

    val column0: Vec3l get() = v(row0.x, row1.x, row2.x)
    val column1: Vec3l get() = v(row0.y, row1.y, row2.y)
    val column2: Vec3l get() = v(row0.z, row1.z, row2.z)

    operator fun plus(other: Mat3l) = Mat3l(row0 + other.row0, row1 + other.row1, row2 + other.row2)
    operator fun minus(other: Mat3l) = Mat3l(row0 - other.row0, row1 - other.row1, row2 - other.row2)
    operator fun unaryMinus() = Mat3l(-row0, -row1, -row2)
    operator fun times(scalar: Long) = Mat3l(row0 * scalar, row1 * scalar, row2 * scalar)
    operator fun times(other: Vec3l) = v(row0 dot other, row1 dot other, row2 dot other)
    operator fun times(other: Vec3i) = this * v(other.x.toLong(), other.y.toLong(), other.z.toLong())
    operator fun times(other: Mat3x2l) = Mat3x2l.fromColumns(this * other.column0, this * other.column1)
    operator fun times(other: Mat3l) = fromColumns(this * other.column0, this * other.column1, this * other.column2)

    fun transpose() = Mat3l(column0, column1, column2)
    fun determinant(): Long =
        row0.x * (row1.y * row2.z - row1.z * row2.y) -
        row0.y * (row1.x * row2.z - row1.z * row2.x) +
        row0.z * (row1.x * row2.y - row1.y * row2.x)

    companion object {
        val IDENTITY = Mat3l(v(1L, 0L, 0L), v(0L, 1L, 0L), v(0L, 0L, 1L))

        fun fromRows(row0: Vec3l, row1: Vec3l, row2: Vec3l) = Mat3l(row0, row1, row2)
        fun fromColumns(column0: Vec3l, column1: Vec3l, column2: Vec3l) = Mat3l(
            v(column0.x, column1.x, column2.x),
            v(column0.y, column1.y, column2.y),
            v(column0.z, column1.z, column2.z)
        )
    }
}

@ConsistentCopyVisibility
data class Mat2d private constructor(val row0: Vec2d, val row1: Vec2d) {
    operator fun get(row: Int, column: Int): Double {
        val values = when (row) {
            0 -> row0
            1 -> row1
            else -> throw IndexOutOfBoundsException("Row $row outside 0..2")
        }
        return when (column) {
            0 -> values.x
            1 -> values.y
            else -> throw IndexOutOfBoundsException("Column $column outside 0..2")
        }
    }

    val column0: Vec2d get() = v(row0.x, row1.x)
    val column1: Vec2d get() = v(row0.y, row1.y)

    operator fun plus(other: Mat2d) = Mat2d(row0 + other.row0, row1 + other.row1)
    operator fun minus(other: Mat2d) = Mat2d(row0 - other.row0, row1 - other.row1)
    operator fun unaryMinus() = Mat2d(-row0, -row1)
    operator fun times(scalar: Double) = Mat2d(row0 * scalar, row1 * scalar)
    operator fun times(other: Vec2d) = v(row0 dot other, row1 dot other)
    operator fun times(other: Vec2i) = this * v(other.x.toDouble(), other.y.toDouble())
    operator fun times(other: Mat2d) = Mat2d.fromColumns(this * other.column0, this * other.column1)
    operator fun times(other: Mat2x3d) = Mat2x3d.fromColumns(this * other.column0, this * other.column1, this * other.column2)

    fun transpose() = Mat2d(column0, column1)
    fun determinant(): Double = row0.x * row1.y - row0.y * row1.x

    companion object {
        val IDENTITY = Mat2d(v(1.0, 0.0), v(0.0, 1.0))

        fun fromRows(row0: Vec2d, row1: Vec2d) = Mat2d(row0, row1)
        fun fromColumns(column0: Vec2d, column1: Vec2d) = Mat2d(
            v(column0.x, column1.x),
            v(column0.y, column1.y)
        )
    }
}

@ConsistentCopyVisibility
data class Mat2x3d private constructor(val row0: Vec3d, val row1: Vec3d) {
    operator fun get(row: Int, column: Int): Double {
        val values = when (row) {
            0 -> row0
            1 -> row1
            else -> throw IndexOutOfBoundsException("Row $row outside 0..2")
        }
        return when (column) {
            0 -> values.x
            1 -> values.y
            2 -> values.z
            else -> throw IndexOutOfBoundsException("Column $column outside 0..3")
        }
    }

    val column0: Vec2d get() = v(row0.x, row1.x)
    val column1: Vec2d get() = v(row0.y, row1.y)
    val column2: Vec2d get() = v(row0.z, row1.z)

    operator fun plus(other: Mat2x3d) = Mat2x3d(row0 + other.row0, row1 + other.row1)
    operator fun minus(other: Mat2x3d) = Mat2x3d(row0 - other.row0, row1 - other.row1)
    operator fun unaryMinus() = Mat2x3d(-row0, -row1)
    operator fun times(scalar: Double) = Mat2x3d(row0 * scalar, row1 * scalar)
    operator fun times(other: Vec3d) = v(row0 dot other, row1 dot other)
    operator fun times(other: Vec3i) = this * v(other.x.toDouble(), other.y.toDouble(), other.z.toDouble())
    operator fun times(other: Mat3x2d) = Mat2d.fromColumns(this * other.column0, this * other.column1)
    operator fun times(other: Mat3d) = Mat2x3d.fromColumns(this * other.column0, this * other.column1, this * other.column2)

    fun transpose() = Mat3x2d.fromRows(column0, column1, column2)

    companion object {
        fun fromRows(row0: Vec3d, row1: Vec3d) = Mat2x3d(row0, row1)
        fun fromColumns(column0: Vec2d, column1: Vec2d, column2: Vec2d) = Mat2x3d(
            v(column0.x, column1.x, column2.x),
            v(column0.y, column1.y, column2.y)
        )
    }
}

@ConsistentCopyVisibility
data class Mat3x2d private constructor(val row0: Vec2d, val row1: Vec2d, val row2: Vec2d) {
    operator fun get(row: Int, column: Int): Double {
        val values = when (row) {
            0 -> row0
            1 -> row1
            2 -> row2
            else -> throw IndexOutOfBoundsException("Row $row outside 0..3")
        }
        return when (column) {
            0 -> values.x
            1 -> values.y
            else -> throw IndexOutOfBoundsException("Column $column outside 0..2")
        }
    }

    val column0: Vec3d get() = v(row0.x, row1.x, row2.x)
    val column1: Vec3d get() = v(row0.y, row1.y, row2.y)

    operator fun plus(other: Mat3x2d) = Mat3x2d(row0 + other.row0, row1 + other.row1, row2 + other.row2)
    operator fun minus(other: Mat3x2d) = Mat3x2d(row0 - other.row0, row1 - other.row1, row2 - other.row2)
    operator fun unaryMinus() = Mat3x2d(-row0, -row1, -row2)
    operator fun times(scalar: Double) = Mat3x2d(row0 * scalar, row1 * scalar, row2 * scalar)
    operator fun times(other: Vec2d) = v(row0 dot other, row1 dot other, row2 dot other)
    operator fun times(other: Vec2i) = this * v(other.x.toDouble(), other.y.toDouble())
    operator fun times(other: Mat2d) = Mat3x2d.fromColumns(this * other.column0, this * other.column1)
    operator fun times(other: Mat2x3d) = Mat3d.fromColumns(this * other.column0, this * other.column1, this * other.column2)

    fun transpose() = Mat2x3d.fromRows(column0, column1)

    companion object {
        fun fromRows(row0: Vec2d, row1: Vec2d, row2: Vec2d) = Mat3x2d(row0, row1, row2)
        fun fromColumns(column0: Vec3d, column1: Vec3d) = Mat3x2d(
            v(column0.x, column1.x),
            v(column0.y, column1.y),
            v(column0.z, column1.z)
        )
    }
}

@ConsistentCopyVisibility
data class Mat3d private constructor(val row0: Vec3d, val row1: Vec3d, val row2: Vec3d) {
    operator fun get(row: Int, column: Int): Double {
        val values = when (row) {
            0 -> row0
            1 -> row1
            2 -> row2
            else -> throw IndexOutOfBoundsException("Row $row outside 0 until 3")
        }
        return when (column) {
            0 -> values.x
            1 -> values.y
            2 -> values.z
            else -> throw IndexOutOfBoundsException("Column $column outside 0 until 3")
        }
    }

    val column0: Vec3d get() = v(row0.x, row1.x, row2.x)
    val column1: Vec3d get() = v(row0.y, row1.y, row2.y)
    val column2: Vec3d get() = v(row0.z, row1.z, row2.z)

    operator fun plus(other: Mat3d) = Mat3d(row0 + other.row0, row1 + other.row1, row2 + other.row2)
    operator fun minus(other: Mat3d) = Mat3d(row0 - other.row0, row1 - other.row1, row2 - other.row2)
    operator fun unaryMinus() = Mat3d(-row0, -row1, -row2)
    operator fun times(scalar: Double) = Mat3d(row0 * scalar, row1 * scalar, row2 * scalar)
    operator fun times(other: Vec3d) = v(row0 dot other, row1 dot other, row2 dot other)
    operator fun times(other: Vec3i) = this * v(other.x.toDouble(), other.y.toDouble(), other.z.toDouble())
    operator fun times(other: Mat3x2d) = Mat3x2d.fromColumns(this * other.column0, this * other.column1)
    operator fun times(other: Mat3d) = Mat3d.fromColumns(this * other.column0, this * other.column1, this * other.column2)

    fun transpose() = Mat3d(column0, column1, column2)
    fun determinant(): Double =
        row0.x * (row1.y * row2.z - row1.z * row2.y) -
        row0.y * (row1.x * row2.z - row1.z * row2.x) +
        row0.z * (row1.x * row2.y - row1.y * row2.x)

    companion object {
        val IDENTITY = Mat3d(v(1.0, 0.0, 0.0), v(0.0, 1.0, 0.0), v(0.0, 0.0, 1.0))

        fun fromRows(row0: Vec3d, row1: Vec3d, row2: Vec3d) = Mat3d(row0, row1, row2)
        fun fromColumns(column0: Vec3d, column1: Vec3d, column2: Vec3d) = Mat3d(
            v(column0.x, column1.x, column2.x),
            v(column0.y, column1.y, column2.y),
            v(column0.z, column1.z, column2.z)
        )
    }
}
