import dev.rdh.aoc.*

private fun PuzzleInput.part1() = solve(broadcast = false)
private fun PuzzleInput.part2() = solve(broadcast = true)

private fun PuzzleInput.solve(broadcast: Boolean): Long = sections.productOf { section ->
    val grid = PuzzleInput(section).charGrid
    val robots = grid.positionsOf('@')
    val shelters = grid.positionsOf('S')
    val neighbors = grid.positions.associateWith { cell ->
        Direction4.map { direction ->
            val next = cell + direction.vec
            if (next in grid && grid[next] != '#') {
                next
            } else cell
        }
    }

    // bfs from all shelters -> each tile's distance to the nearest shelter
    val distances = bfs(shelters, neighbors::getValue)
    check(robots.all { it in distances }) { "robot cant reach any shelter" }

    if (!broadcast) {
        // robots are independent, so they are solved individually
        return@productOf robots.sumOf { distances.getValue(it).toLong() }
    }

    aStar(
        start = robots,
        isGoal = { positions -> positions.all { grid[it] == 'S' } },
        heuristic = { it.maxOf(distances::getValue).toLong() },
        neighbors = { positions -> buildList {
            for (d in Direction4) {
                val next = positions.map {
                    neighbors.getValue(it)[d.ordinal]
                }
                add(Edge(next, 1))
            }
        } }
    )!!
}

fun main() = PuzzleInput(2026, 10).withSolutions({ part1() }, { part2() }).run()
