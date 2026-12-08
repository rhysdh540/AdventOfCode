import dev.rdh.aoc.*

private val parser = parsing<(Int) -> Int> {
    firstOf(
        t("[*{}]", int) { factor -> { d -> d * factor } },
        t("[/{}]", int) { divisor -> { d -> d / divisor } },
        t("[oct]") { { d -> d.toString(8).toInt() } },
        t("[bksp]") { { d -> d / 10 } },
        t("[{}->{}]", text, text) { from, to -> { d -> d.toString().replace(from, to).toInt() } },
        t("[{}]", text) { suffix -> { d -> "$d$suffix".toInt() } }
    )
}

private fun PuzzleInput.solve(valid: (Int) -> Boolean): Sequence<Set<Int>> {
    val insns = input.spaced.map(parser::parse)

    return generateSequence(setOf(0)) { seen ->
        seen.plus(seen.flatMap { n -> insns.map { it(n) } }.filter(valid))
            .takeUnless { it == seen }
    }
}

private fun PuzzleInput.part1(): Any? {
    return solve { true }.take(4).last().sum()
}

private fun PuzzleInput.part2(): Any? {
    return solve { it in 0..9999 }.last().sum()
}

fun main() = PuzzleInput(2026, 5).withSolutions({ part1() }, { part2() }).run()