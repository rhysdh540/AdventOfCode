import dev.rdh.aoc.*

private fun PuzzleInput.part1(): Any? {
    return sections.map { parseInput(it, 0) }.sumOf { it.solve() }
}

private fun PuzzleInput.part2(): Any? {
    return sections.map { parseInput(it, 10_000_000_000_000) }.sumOf { it.solve() }
}

private data class ClawMachine(val a: Vec2l, val b: Vec2l, val prize: Vec2l) {
    fun solve(): Long {
        val d = Mat2l.fromColumns(a, b).determinant()
        if (d == 0L) {
            // since the determinant of the matrix is 0, the equations are linearly dependent
            // and cramer's rule doesn't apply
            return 0
        }

        // cramer's rule
        // [aX bX] [n1] = [pX]
        // [aY bY] [n2] = [pY]
        // essentially:
        // n1 = [pX bX] / d
        //      [pY bY]
        // n2 = [aX pX] / d
        //      [aY pY]
        val d1 = Mat2l.fromColumns(prize, b).determinant()
        val d2 = Mat2l.fromColumns(a, prize).determinant()

        if (d1 % d != 0L || d2 % d != 0L) {
            // can't push a button a fractional number of times
            return 0
        }

        val aPresses = d1 / d
        val bPresses = d2 / d

        if (aPresses < 0 || bPresses < 0) {
            // can't push a button a negative number of times
            return 0
        }

        return 3 * aPresses + bPresses
    }
}

private val buttonParser = parsing { line("Button {_}: X+{}, Y+{}", long, long, ::v) }
private val prizeParser = parsing { line("Prize: X={}, Y={}", long, long, ::v) }

private fun parseInput(input: String, prizeOffset: Long): ClawMachine {
    val lines = input.lines()
    return ClawMachine(
        a = buttonParser.parse(lines[0]),
        b = buttonParser.parse(lines[1]),
        prize = prizeParser.parse(lines[2]) + v(prizeOffset, prizeOffset)
    )
}

fun main() = PuzzleInput(2024, 13).withSolutions({ part1() }, { part2() }).run()
