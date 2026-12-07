import dev.rdh.aoc.*

private data class Equation(val terms: Map<String, Long>, val x: Long = 0, val y: Long = 0)

private fun PuzzleInput.solve(target: String): Vec2i {
    val raw = Regex("""(.+) is at (\d+),(\d+)""")
    val rel = Regex("""(.+) is ([+-]\d+),([+-]\d+) from (.+)""")
    val bet = Regex("""(.+) is between (.+) and (.+)""")

    val equations = lines.map {
        raw.matchEntire(it)?.destructured?.let { (name, x, y) ->
            Equation(
                mapOf(name to 1L),
                x.toLong(),
                y.toLong()
            )
        } ?: rel.matchEntire(it)?.destructured?.let { (name, dx, dy, other) ->
            Equation(
                mapOf(name to 1L, other to -1L),
                dx.toLong(),
                dy.toLong()
            )
        } ?: bet.matchEntire(it)?.destructured?.let { (name, a, b) ->
            Equation(mapOf(
                name to 2L,
                a to -1L,
                b to -1L
            ))
        } ?: error("line `$it` is bad")
    }

    val names = equations.flatMap { it.terms.keys }.distinct()
    val coefficients = Matrixl(equations.size, names.size) { row, column ->
        equations[row].terms[names[column]] ?: 0L
    }
    val rhs = Matrixl.fromColumns(
        LongArray(equations.size) { equations[it].x },
        LongArray(equations.size) { equations[it].y }
    )
    val solution = coefficients.reduce(rhs)
    val variable = names.indexOf(target)
    check(variable >= 0) { "Unknown location: $target" }
    val x = checkNotNull(solution[variable, 0]) { "Undetermined location: $target" }
    val y = checkNotNull(solution[variable, 1]) { "Undetermined location: $target" }
    return v(Math.toIntExact(x), Math.toIntExact(y))
}

private fun PuzzleInput.part1(): Any? {
    return solve("SHOVEL").aoc
}

private fun PuzzleInput.part2(): Any? {
    return solve("X").aoc
}

fun main() = PuzzleInput(2026, 7).withSolutions({ part1() }, { part2() }).run()