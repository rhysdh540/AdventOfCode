import dev.rdh.aoc.*
import java.util.PriorityQueue

private fun PuzzleInput.part1() = solve(broadcast = false)
private fun PuzzleInput.part2() = solve(broadcast = true)

private data class State(val positions: List<Int>, val moves: Int, val remaining: Int)

private fun PuzzleInput.solve(broadcast: Boolean): Long = sections.productOf { section ->
    val grid = PuzzleInput(section).charGrid
    val w = grid.first().size
    val tiles = grid.flatten()
    val robots = tiles.indices.filter { tiles[it] == '@' }
    val shelters = tiles.indices.filter { tiles[it] == 'S' }
    val neighbors = Array(tiles.size) { cell ->
        Direction4.entries.map { direction ->
            val (x, y) = v(cell % w, cell / w) + direction.vec
            if (x in 0 until w && y in grid.indices && grid[x, y] != '#') {
                y * w + x
            } else cell
        }
    }

    // bfs from all shelters -> each tile's distance to the nearest shelter
    val distances = IntArray(tiles.size) { -1 }
    val queue = ArrayDeque(shelters)
    for (shelter in shelters) distances[shelter] = 0
    while (queue.isNotEmpty()) {
        val cell = queue.removeFirst()
        for (next in neighbors[cell]) {
            if (distances[next] == -1) {
                distances[next] = distances[cell] + 1
                queue.add(next)
            }
        }
    }
    check(robots.all { distances[it] >= 0 }) { "robot cant reach any shelter" }

    // lower bound: individual instructions must cover the sum of the distances,
    // while broadcasts need at least enough instructions for the furthest robot
    fun remaining(positions: List<Int>): Int =
        if (broadcast) positions.maxOf { distances[it] } else positions.sumOf { distances[it] }

    // A*: prioritize (moves so far + lower bound); ties favor deeper states
    val pending = PriorityQueue(compareBy<State> { it.moves + it.remaining }.thenByDescending { it.moves })
    val best = mutableMapOf(robots to 0)
    pending.add(State(robots, 0, remaining(robots)))
    var minimum: Int? = null
    while (pending.isNotEmpty()) {
        val state = pending.remove()
        if (best[state.positions] != state.moves) continue // a shorter route replaced this path
        if (state.remaining == 0) {
            minimum = state.moves
            break
        }

        // generate the next states:
        // go through each robot and try moving it in each direction,
        // or if broadcast mode, move every robot in one direction
        val recipients = if (broadcast) listOf(-1) else robots.indices.toList()
        for (r in recipients) for (direction in Direction4.entries) {
            val next = state.positions.mapIndexed { robot, cell ->
                if ((r == -1 || r == robot)) {
                    neighbors[cell][direction.ordinal]
                } else cell
            }
            if (next.toSet().size != next.size) continue
            val moves = state.moves + 1
            if (moves >= best.getOrDefault(next, Int.MAX_VALUE)) continue
            best[next] = moves
            pending.add(State(next, moves, remaining(next)))
        }
    }
    minimum!!
}

fun main() = PuzzleInput(2026, 10).withSolutions({ part1() }, { part2() }).run()
