import dev.rdh.aoc.*

private val parser = parsing {
    val action = field(Regex("turn on|turn off|toggle")) { it }
    line("{} {},{} through {},{}", action, int, int, int, int) { action, x1, y1, x2, y2 ->
        Triple(action, v(x1, y1), v(x2, y2))
    }
}

private fun PuzzleInput.part1(): Any? {
    val instructions = lines.map(parser::parse)

    val grid = Array(1000) { BooleanArray(1000) }
    instructions.forEach { (action, p1, p2) ->
        val (x1, y1) = p1
        val (x2, y2) = p2

        for (x in x1..x2) {
            for (y in y1..y2) {
                when (action) {
                    "turn on" -> grid[x][y] = true
                    "turn off" -> grid[x][y] = false
                    "toggle" -> grid[x][y] = !grid[x][y]
                }
            }
        }
    }

    return grid.sumOf { it.cardinality() }
}

private fun PuzzleInput.part2(): Any? {
    val instructions = lines.map(parser::parse)

    val grid = Array(1000) { IntArray(1000) }
    instructions.forEach { (action, p1, p2) ->
        val (x1, y1) = p1
        val (x2, y2) = p2

        for (x in x1..x2) {
            for (y in y1..y2) {
                when (action) {
                    "turn on" -> grid[x][y]++
                    "turn off" -> grid[x][y] = maxOf(0, grid[x][y] - 1)
                    "toggle" -> grid[x][y] += 2
                }
            }
        }
    }

    return grid.sumOf { it.sum() }
}

fun main() = PuzzleInput(2015, 6).withSolutions({ part1() }, { part2() }).run()