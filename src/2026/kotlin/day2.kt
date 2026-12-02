import dev.rdh.aoc.*

fun dist(a: Int, b: Int): Int {
    val d = b - a
    return if (d <= 0) d + 6 else d
}

private fun PuzzleInput.part1(): Any? {
    var t = 0L
    var last = 0

    input.map { "roygbv".indexOf(it) }.forEach {
        t += dist(last, it)
        last = it
    }

    return t
}

private fun PuzzleInput.part2(): Any? {
    val counts = IntArray(6)
    for (c in input) {
        counts["roygbv".indexOf(c)]++
    }

    var t = 1 + 6 * counts[0]
    var c = 1
    for (i in 5 downTo 1) {
        if (counts[i] > 0) {
            t += dist(c, i) + 6 * (counts[i] - 1)
            c = i
        }
    }
    return t
}

fun main() = PuzzleInput(2026, 2).withSolutions({ part1() }, { part2() }).run()