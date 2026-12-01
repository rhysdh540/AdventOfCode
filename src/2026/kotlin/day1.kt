import dev.rdh.aoc.*

private fun PuzzleInput.get(): List<Int> {
    val counts = mutableMapOf<Int, Int>()
    for (i in lines.ints) {
        counts[i] = counts.getOrDefault(i, 0) + 1
    }
    return counts.entries.sortedByDescending { it.value }.map { it.key }
}

private fun PuzzleInput.part1(): Any? {
    return get().take(3).product()
}

private fun PuzzleInput.part2(): Any? {
    return get().takeLast(3).product()
}

fun main() = PuzzleInput(2026, 1).withSolutions({ part1() }, { part2() }).run()