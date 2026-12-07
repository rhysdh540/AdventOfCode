import dev.rdh.aoc.*

private data class Equation(val terms: Map<String, Long>, val x: Long = 0, val y: Long = 0)

private val parser = parsing {
    val at = line("{} is at {},{}", text, long, long) { name, x, y ->
        Equation(terms(name to 1L), x, y)
    }
    val relative = line("{} is {},{} from {}", text, long, long, text) { name, dx, dy, other ->
        Equation(terms(name to 1L, other to -1L), dx, dy)
    }
    val between = line("{} is between {} and {}", text, text, text) { name, a, b ->
        Equation(terms(name to 2L, a to -1L, b to -1L))
    }
    firstOf(at, relative, between)
}

private fun terms(vararg pairs: Pair<String, Long>): Map<String, Long> =
    pairs.groupingBy { it.first }
        .fold(0L) { acc, pair -> acc + pair.second }
        .filterValues { it != 0L }

private fun PuzzleInput.solve(target: String): Vec2i {
    val equations = lines.map(parser::parse)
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