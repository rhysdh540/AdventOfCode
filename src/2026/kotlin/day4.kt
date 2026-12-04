import dev.rdh.aoc.*

private fun PuzzleInput.part1(): Any? {
    return lines.sumOf { min(it) }
}

private fun PuzzleInput.part2(): Any? {
    return min(input.replace("\n", ""))
}

fun min(code: String): Int {
    return (1..code.length).first { period ->
        val insns = CharArray(period) { '?' }
        code.withIndex().all { (i, c) ->
            val slot = i % period
            when {
                c == '?' -> true
                insns[slot] == '?' -> {
                    insns[slot] = c
                    true
                }
                else -> insns[slot] == c
            }
        }
    }
}

fun main() = PuzzleInput(2026, 4).withSolutions({ part1() }, { part2() }).benchmark()