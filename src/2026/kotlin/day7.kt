import dev.rdh.aoc.*
import kotlin.math.absoluteValue

private data class Equation(val terms: MutableMap<String, Long>, var x: Long = 0, var y: Long = 0) {
    fun simplify() {
        val g = terms.values.fold(x gcd y, Long::gcd)
        if (g <= 1L) return

        terms.replaceAll { _, v -> v / g }
        x /= g
        y /= g
    }

    fun eliminate(other: Equation, name: String) {
        val a = terms[name] ?: return
        val b = other.terms.getValue(name)

        val g = a gcd b
        val m = b / g
        val n = a / g

        terms.replaceAll { _, v -> v * m }

        for ((key, value) in other.terms) {
            val v = (terms[key] ?: 0L) - value * n

            if (v == 0L) {
                terms.remove(key)
            } else {
                terms[key] = v
            }
        }

        x = x * m - other.x * n
        y = y * m - other.y * n

        simplify()
    }
}

private fun PuzzleInput.solve(): Map<String, Vec2i> {
    val raw = Regex("""(.+) is at (\d+),(\d+)""")
    val rel = Regex("""(.+) is ([+-]\d+),([+-]\d+) from (.+)""")
    val bet = Regex("""(.+) is between (.+) and (.+)""")

    val equations = lines.map {
        raw.matchEntire(it)?.destructured?.let { (name, x, y) ->
            Equation(
                mutableMapOf(name to 1L),
                x.toLong(),
                y.toLong()
            )
        } ?: rel.matchEntire(it)?.destructured?.let { (name, dx, dy, other) ->
            Equation(
                mutableMapOf(name to 1L, other to -1L),
                dx.toLong(),
                dy.toLong()
            )
        } ?: bet.matchEntire(it)?.destructured?.let { (name, a, b) ->
            Equation(mutableMapOf(
                name to 2L,
                a to -1L,
                b to -1L
            ))
        } ?: error("line `$it` is bad")
    }

    val remaining = equations.toMutableList()
    val pivots = mutableMapOf<String, Equation>()

    while (remaining.isNotEmpty()) {
        // prefer equations with the fewest unknowns
        val pivot = remaining.minBy { it.terms.size }
        remaining.remove(pivot)

        if (pivot.terms.isEmpty()) {
            check(pivot.x == 0L && pivot.y == 0L) {
                "Inconsistent constraints"
            }
            continue
        }

        // smallest absolute coefficient
        val name = pivot.terms.minBy { it.value.absoluteValue }.key

        // forward elimination
        for (eq in remaining) {
            eq.eliminate(pivot, name)
        }

        // backward elimination
        for (eq in pivots.values) {
            eq.eliminate(pivot, name)
        }

        pivots[name] = pivot
    }

    return buildMap {
        for ((name, eq) in pivots) {
            // >=1 terms have dependence on free vars
            if (eq.terms.size != 1) continue

            val k = eq.terms.getValue(name)

            check(eq.x % k == 0L && eq.y % k == 0L) { "non-int coords: $name" }

            put(name, Vec2i((eq.x / k).toInt(), (eq.y / k).toInt()))
        }
    }
}

private fun PuzzleInput.part1(): Any? {
    return solve().getValue("SHOVEL").let { "${it.x},${it.y}" }
}

private fun PuzzleInput.part2(): Any? {
    return solve().getValue("X").let { "${it.x},${it.y}" }
}

fun main() = PuzzleInput(2026, 7).withSolutions({ part1() }, { part2() }).run()