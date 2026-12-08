import dev.rdh.aoc.*

private fun PuzzleInput.part1() = solve { it.toLong() }
private fun PuzzleInput.part2() = solve { it + 100000000000000 }

private val parser = parsing {
    t("""
        Seed: {}
        Password start: {}
        Password length: {}
    """.trimIndent(), word, int, int)
}

private fun PuzzleInput.solve(transform: (Int) -> Long): String {
    val (seed, start, length) = parser.parse(input)

    return (start - 1 until start + length - 1).map { seed.charAt(transform(it)) }.joinToString("")
}

tailrec fun String.charAt(idx: Long): Char {
    if (idx < this.length) return this[idx.toInt()]

    // number of additional characters needed to reach idx
    val n = idx - this.length + 1

    // each block adds k characters, so the total number of added
    // characters after k blocks is k(k + 1)/2
    // so find the smallest integer k such that k(k + 1)/2 >= n
    // inverting the triangular number formula (and accounting for rounding) gives:
    // floor((1 + sqrt(8n - 7)) / 2)
    val k = (1 + isqrt(8 * n - 7)) / 2

    // the total length of the expanded string after adding k blocks
    val len = this.length + (0..k).sum()

    // the kth block is at [len - k, len)
    val offset = idx - (len - k)

    // copies are in reverse order, so this maps indices [len - k, len) to [k - 1, 2k - 1) in reverse
    return charAt(2 * k - 2 - offset)
}

fun isqrt(n: Long): Long {
    var x = n
    var y = (x + n / x) / 2

    while (y < x) {
        x = y
        y = (x + n / x) / 2
    }

    return x
}

fun main() = PuzzleInput(2026, 8).withSolutions({ part1() }, { part2() }).run()