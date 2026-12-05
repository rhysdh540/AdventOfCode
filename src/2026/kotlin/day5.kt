import dev.rdh.aoc.*

private fun PuzzleInput.solve(valid: (Int) -> Boolean): Sequence<Set<Int>> {
    val insns: List<(Int) -> Int> = input.spaced.map { it.removeSurrounding("[", "]") }.map {
        when {
            it.startsWith("*") -> { d -> d * it.substring(1).toInt() }
            it.startsWith("/") -> { d -> d / it.substring(1).toInt() }
            it == "oct" -> { d -> d.toString(8).toInt() }
            it == "bksp" -> { d -> d / 10 }
            it.contains("->") -> {
                val (a, b) = it.split("->")
                return@map { d -> d.toString().replace(a, b).toInt() }
            }
            else -> { d -> "$d$it".toInt() }
        }
    }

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