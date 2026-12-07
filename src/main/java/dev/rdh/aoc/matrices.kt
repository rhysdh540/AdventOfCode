@file:Suppress("unused")

package dev.rdh.aoc

import java.math.BigInteger
import java.util.Objects.checkIndex
import kotlin.math.abs

class Matrixl private constructor(
    val rows: Int,
    val columns: Int,
    private val values: LongArray
) {
    constructor(rows: Int, columns: Int, init: (Int, Int) -> Long) :
        this(rows, columns, LongArray(matrixSize(rows, columns)) { init(it / columns, it % columns) })

    operator fun get(row: Int, column: Int): Long {
        checkIndex(row, rows)
        checkIndex(column, columns)
        return values[row * columns + column]
    }

    operator fun plus(other: Matrixl): Matrixl {
        require(rows == other.rows && columns == other.columns) { "Matrix dimensions must match" }
        return Matrixl(rows, columns, LongArray(values.size) { values[it] + other.values[it] })
    }

    operator fun minus(other: Matrixl): Matrixl {
        require(rows == other.rows && columns == other.columns) { "Matrix dimensions must match" }
        return Matrixl(rows, columns, LongArray(values.size) { values[it] - other.values[it] })
    }

    operator fun unaryMinus() = this * -1L

    operator fun times(scalar: Long) =
        Matrixl(rows, columns, LongArray(values.size) { values[it] * scalar })

    operator fun times(other: Matrixl): Matrixl {
        require(columns == other.rows) { "Left columns must match right rows" }
        return Matrixl(rows, other.columns) { row, column ->
            var sum = 0L
            for (k in 0 until columns) {
                sum += values[row * columns + k] * other.values[k * other.columns + column]
            }
            sum
        }
    }

    operator fun times(vector: LongArray): LongArray {
        require(columns == vector.size) { "Vector size must match matrix columns" }
        return LongArray(rows) { row ->
            var sum = 0L
            for (column in 0 until columns) {
                sum += values[row * columns + column] * vector[column]
            }
            sum
        }
    }

    fun transpose() = Matrixl(columns, rows) { row, column -> this[column, row] }

    fun solve(rhs: LongArray): LongArray {
        val solution = solve(fromColumns(rhs))
        return LongArray(columns) { solution[it, 0] }
    }

    fun solve(rhs: Matrixl): Matrixl {
        val solution = reduce(rhs)
        require(solution.rank == columns) { "Linear system does not have a unique solution" }
        return Matrixl(columns, rhs.columns) { variable, column -> checkNotNull(solution[variable, column]) }
    }

    fun reduce(rhs: LongArray) = reduce(fromColumns(rhs))

    // determined values are converted on access, fractional/out-of-range results throw
    fun reduce(rhs: Matrixl): LinearSolution<Long> {
        require(rows == rhs.rows) { "Right-hand side must have one row per equation" }
        val remaining = MutableList(rows) { row ->
            IntegerEquation(
                (0 until columns).filter { this[row, it] != 0L }
                    .associateWith { this[row, it].toBigInteger() }.toMutableMap(),
                Array(rhs.columns) { rhs[row, it].toBigInteger() }
            )
        }
        val pivots = mutableMapOf<Int, IntegerEquation>()
        while (remaining.isNotEmpty()) {
            val pivot = remaining.minBy { it.coefficients.size }
            remaining.remove(pivot)
            if (pivot.coefficients.isEmpty()) {
                require(pivot.rhs.all { it.signum() == 0 }) { "Inconsistent linear system" }
                continue
            }
            val variable = pivot.coefficients.minBy { it.value.abs() }.key
            for (equation in remaining) equation.eliminate(pivot, variable)
            for (equation in pivots.values) equation.eliminate(pivot, variable)
            pivots[variable] = pivot
        }
        val determined = pivots.filterValues { it.coefficients.size == 1 }
        return LinearSolution(columns, rhs.columns, pivots.size) { variable, column ->
            determined[variable]?.let { equation ->
                val (value, remainder) = equation.rhs[column].divideAndRemainder(equation.coefficients.getValue(variable))
                require(remainder.signum() == 0) { "Non-integral solution for variable $variable, right-hand side $column" }
                value.longValueExact()
            }
        }
    }

    override fun equals(other: Any?): Boolean =
        other is Matrixl && rows == other.rows && columns == other.columns && values.contentEquals(other.values)

    override fun hashCode(): Int = 31 * (31 * rows + columns) + values.contentHashCode()

    override fun toString(): String = (0 until rows).joinToString(prefix = "[", postfix = "]", separator = ",\n ") { row ->
        (0 until columns).joinToString(prefix = "[", postfix = "]") { column -> this[row, column].toString() }
    }

    companion object {
        fun fromRows(vararg rows: LongArray): Matrixl {
            require(rows.isNotEmpty()) { "Matrix must have at least one row" }
            val columns = rows[0].size
            require(rows.all { it.size == columns }) { "Matrix rows must have equal lengths" }
            return Matrixl(rows.size, columns) { row, column -> rows[row][column] }
        }

        fun fromColumns(vararg columns: LongArray): Matrixl {
            require(columns.isNotEmpty()) { "Matrix must have at least one column" }
            val rows = columns[0].size
            require(columns.all { it.size == rows }) { "Matrix columns must have equal lengths" }
            return Matrixl(rows, columns.size) { row, column -> columns[column][row] }
        }
    }
}

class Matrixd private constructor(
    val rows: Int,
    val columns: Int,
    private val values: DoubleArray
) {
    constructor(rows: Int, columns: Int, init: (Int, Int) -> Double) :
        this(rows, columns, DoubleArray(matrixSize(rows, columns)) { init(it / columns, it % columns) })

    operator fun get(row: Int, column: Int): Double {
        checkIndex(row, rows)
        checkIndex(column, columns)
        return values[row * columns + column]
    }

    operator fun plus(other: Matrixd): Matrixd {
        require(rows == other.rows && columns == other.columns) { "Matrix dimensions must match" }
        return Matrixd(rows, columns, DoubleArray(values.size) { values[it] + other.values[it] })
    }

    operator fun minus(other: Matrixd): Matrixd {
        require(rows == other.rows && columns == other.columns) { "Matrix dimensions must match" }
        return Matrixd(rows, columns, DoubleArray(values.size) { values[it] - other.values[it] })
    }

    operator fun unaryMinus() = this * -1.0

    operator fun times(scalar: Double) =
        Matrixd(rows, columns, DoubleArray(values.size) { values[it] * scalar })

    operator fun times(other: Matrixd): Matrixd {
        require(columns == other.rows) { "Left columns must match right rows" }
        return Matrixd(rows, other.columns) { row, column ->
            var sum = 0.0
            for (k in 0 until columns) {
                sum += values[row * columns + k] * other.values[k * other.columns + column]
            }
            sum
        }
    }

    operator fun times(vector: DoubleArray): DoubleArray {
        require(columns == vector.size) { "Vector size must match matrix columns" }
        return DoubleArray(rows) { row ->
            var sum = 0.0
            for (column in 0 until columns) {
                sum += values[row * columns + column] * vector[column]
            }
            sum
        }
    }

    fun transpose() = Matrixd(columns, rows) { row, column -> this[column, row] }

    fun solve(rhs: DoubleArray, epsilon: Double = 1e-10): DoubleArray {
        val solution = solve(fromColumns(rhs), epsilon)
        return DoubleArray(columns) { solution[it, 0] }
    }

    fun solve(rhs: Matrixd, epsilon: Double = 1e-10): Matrixd {
        val solution = reduce(rhs, epsilon)
        require(solution.rank == columns) { "Linear system does not have a unique solution" }
        return Matrixd(columns, rhs.columns) { variable, column -> checkNotNull(solution[variable, column]) }
    }

    fun reduce(rhs: DoubleArray, epsilon: Double = 1e-10) = reduce(fromColumns(rhs), epsilon)

    // epsilon must be in [0, 1) and is the absolute 0 threshold for coeffs/residuals
    fun reduce(rhs: Matrixd, epsilon: Double = 1e-10): LinearSolution<Double> {
        require(rows == rhs.rows) { "Right-hand side must have one row per equation" }
        require(epsilon.isFinite() && epsilon >= 0.0 && epsilon < 1.0) { "Epsilon must be in [0, 1)" }
        require(values.all { it.isFinite() } && rhs.values.all { it.isFinite() }) { "System values must be finite" }
        val width = Math.addExact(columns, rhs.columns)
        val reduced = Array(rows) { row ->
            DoubleArray(width) { column ->
                if (column < columns) this[row, column] else rhs[row, column - columns]
            }
        }
        val pivots = IntArray(columns) { -1 }
        var nextRow = 0
        for (column in 0 until columns) {
            if (nextRow == rows) break
            val best = (nextRow until rows).maxBy { abs(reduced[it][column]) }
            if (abs(reduced[best][column]) <= epsilon) {
                for (row in nextRow until rows) reduced[row][column] = 0.0
                continue
            }
            val swap = reduced[nextRow]
            reduced[nextRow] = reduced[best]
            reduced[best] = swap
            val pivot = reduced[nextRow]
            val divisor = pivot[column]
            for (c in column + 1 until width) pivot[c] /= divisor
            pivot[column] = 1.0
            check(pivot.all { it.isFinite() }) { "Floating-point overflow during elimination" }
            for (row in reduced.indices) {
                if (row == nextRow) continue
                val factor = reduced[row][column]
                if (factor == 0.0) continue
                for (c in column + 1 until width) reduced[row][c] -= factor * pivot[c]
                reduced[row][column] = 0.0
                check(reduced[row].all { it.isFinite() }) { "Floating-point overflow during elimination" }
            }
            pivots[column] = nextRow++
        }
        for (row in reduced) {
            if ((0 until columns).all { abs(row[it]) <= epsilon }) {
                require((columns until width).all { abs(row[it]) <= epsilon }) { "Inconsistent linear system" }
            }
        }
        return LinearSolution(columns, rhs.columns, nextRow) { variable, column ->
            val row = pivots[variable]
            if (row == -1 || (0 until columns).any { it != variable && abs(reduced[row][it]) > epsilon }) {
                null
            } else {
                reduced[row][columns + column]
            }
        }
    }

    override fun equals(other: Any?): Boolean =
        other is Matrixd && rows == other.rows && columns == other.columns && values.contentEquals(other.values)

    override fun hashCode(): Int = 31 * (31 * rows + columns) + values.contentHashCode()

    override fun toString(): String = (0 until rows).joinToString(prefix = "[", postfix = "]", separator = ",\n ") { row ->
        (0 until columns).joinToString(prefix = "[", postfix = "]") { column -> this[row, column].toString() }
    }

    companion object {
        fun fromRows(vararg rows: DoubleArray): Matrixd {
            require(rows.isNotEmpty()) { "Matrix must have at least one row" }
            val columns = rows[0].size
            require(rows.all { it.size == columns }) { "Matrix rows must have equal lengths" }
            return Matrixd(rows.size, columns) { row, column -> rows[row][column] }
        }

        fun fromColumns(vararg columns: DoubleArray): Matrixd {
            require(columns.isNotEmpty()) { "Matrix must have at least one column" }
            val rows = columns[0].size
            require(columns.all { it.size == rows }) { "Matrix columns must have equal lengths" }
            return Matrixd(rows, columns.size) { row, column -> columns[column][row] }
        }
    }
}

class LinearSolution<T> internal constructor(
    val variables: Int,
    val rightHandSides: Int,
    val rank: Int,
    private val value: (Int, Int) -> T?
) {
    // returns null when the variable depends on free variables
    operator fun get(variable: Int, column: Int = 0): T? {
        checkIndex(variable, variables)
        checkIndex(column, rightHandSides)
        return value(variable, column)
    }
}

private class IntegerEquation(
    val coefficients: MutableMap<Int, BigInteger>,
    val rhs: Array<BigInteger>
) {
    fun eliminate(other: IntegerEquation, variable: Int) {
        val a = coefficients[variable] ?: return
        val b = other.coefficients.getValue(variable)
        val gcd = a.gcd(b)
        val m = b / gcd
        val n = a / gcd
        coefficients.replaceAll { _, value -> value * m }
        for ((key, value) in other.coefficients) {
            val result = (coefficients[key] ?: BigInteger.ZERO) - value * n
            if (result.signum() == 0) coefficients.remove(key) else coefficients[key] = result
        }
        for (column in rhs.indices) rhs[column] = rhs[column] * m - other.rhs[column] * n
        val divisor = (coefficients.values + rhs).fold(BigInteger.ZERO) { g, value -> g.gcd(value) }
        if (divisor > BigInteger.ONE) {
            coefficients.replaceAll { _, value -> value / divisor }
            for (column in rhs.indices) rhs[column] /= divisor
        }
    }
}

private fun matrixSize(rows: Int, columns: Int): Int {
    require(rows > 0 && columns > 0) { "Matrix dimensions must be positive" }
    return Math.multiplyExact(rows, columns)
}
