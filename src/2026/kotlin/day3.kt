import dev.rdh.aoc.*

private fun PuzzleInput.run(aligned: Boolean): Int {
    val grid = boolGrid('#')

    val points = mutableListOf<Vec2i>()
    for (y in grid.indices) {
        for (x in grid[y].indices) {
            if (grid[y][x]) {
                points.add(Vec2i(x, y))
            }
        }
    }

    val set = points.toSet()

    var squares = 0
    for (i in points.indices) {
        for (j in i + 1 until points.size) {
            val p1 = points[i]
            val p2 = points[j]

            val dx = p2.x - p1.x
            val dy = p2.y - p1.y

            if (aligned && dy != 0) break
            if (dx <= 0) continue

            val p3 = Vec2i(p1.x - dy, p1.y + dx)
            val p4 = Vec2i(p2.x - dy, p2.y + dx)

            if (p3 in set && p4 in set) {
                squares++
            }
        }
    }
    return squares
}

private fun PuzzleInput.part1(): Any? {
    return run(true)
}

private fun PuzzleInput.part2(): Any? {
    return run(false)
}

fun main() = PuzzleInput(2026, 3).withSolutions({ part1() }, { part2() }).run()