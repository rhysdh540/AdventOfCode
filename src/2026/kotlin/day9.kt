import dev.rdh.aoc.*
import dev.rdh.aoc.Direction4.*

private fun PuzzleInput.part1() = solve(false)
private fun PuzzleInput.part2() = solve(true)

private fun PuzzleInput.solve(singleLoop: Boolean): Long {
    val w = charGrid.first().size
    val h = charGrid.size

    val connections = mapOf(
        '|' to setOf(UP, DOWN),
        '-' to setOf(LEFT, RIGHT),
        'F' to setOf(DOWN, RIGHT),
        '7' to setOf(DOWN, LEFT),
        'L' to setOf(UP, RIGHT),
        'J' to setOf(UP, LEFT)
    )

    val possible = charGrid.flatten().map { tile ->
        when (tile) {
            '#' -> emptySet()
            '.' -> connections.keys.toSet()
            else -> {
                require(tile in connections) { "Unknown tile: $tile" }
                setOf(tile)
            }
        }
    }.toMutableList()
    val cells = possible.indices.filter { possible[it].isNotEmpty() }
    val neighbors = Array(possible.size) { cell ->
        Direction4.entries.map { direction ->
            val x = cell % w + direction.vec.x
            val y = cell / w + direction.vec.y
            if (x in 0 until w && y in 0 until h) y * w + x else -1
        }
    }

    fun connects(shape: Char, direction: Direction4) = direction in connections.getValue(shape)
    fun forced(cell: Int, direction: Direction4) = possible[cell].all { connects(it, direction) }

    fun restrict(cell: Int, direction: Direction4, connected: Boolean): Boolean {
        val remaining = possible[cell].filterTo(mutableSetOf()) { connects(it, direction) == connected }
        check(remaining.isNotEmpty()) { "No trace fits at (${cell % w}, ${cell / w})" }
        if (remaining == possible[cell]) return false
        possible[cell] = remaining
        return true
    }

    for (cell in cells) for (d in Direction4.entries) {
        val neighbor = neighbors[cell][d.ordinal]
        if (neighbor == -1 || possible[neighbor].isEmpty()) restrict(cell, d, false)
    }

    fun propagate() {
        val queue = ArrayDeque(cells)
        while (queue.isNotEmpty()) {
            val cell = queue.removeFirst()
            for (d in Direction4.entries) {
                val n = neighbors[cell][d.ordinal]
                if (n == -1 || possible[n].isEmpty()) {
                    continue
                }
                val connected = when {
                    forced(cell, d) -> true
                    possible[cell].none { connects(it, d) } -> false
                    else -> continue
                }
                val opposite = d.opposite()
                if (restrict(n, opposite, connected)) {
                    queue.add(n)
                }
            }
        }
    }

    fun noLoop(): Boolean {
        val groups = UnionFind(possible.size)
        for (cell in cells) for (direction in listOf(RIGHT, DOWN)) {
            if (forced(cell, direction)) groups.union(cell, neighbors[cell][direction.ordinal])
        }
        val components = cells.groupBy(groups::find)
        check(components.values.none { component ->
            component.size < cells.size && component.all { possible[it].size == 1 }
        }) { "incomplete closed loop" }

        var changed = false
        for (cell in cells) for (direction in listOf(RIGHT, DOWN)) {
            val neighbor = neighbors[cell][direction.ordinal]
            if (neighbor == -1 || possible[neighbor].isEmpty() || forced(cell, direction)) {
                continue
            }
            if (possible[cell].none { connects(it, direction) }) {
                continue
            }
            val root = groups.find(cell)
            // only close if every tile is included
            if (root == groups.find(neighbor) && components.getValue(root).size < cells.size) {
                if (restrict(cell, direction, false)) changed = true
                if (restrict(neighbor, direction.turnRight().turnRight(), false)) changed = true
            }
        }
        return changed
    }

    // this might stall... but it works for me!
    do {
        propagate()
    } while (singleLoop && noLoop())

    return cells.sumOf { cell ->
        val time = when (possible[cell].singleOrNull()) {
            '|' -> 2
            '-' -> 3
            'F' -> 5
            '7' -> 7
            'L' -> 11
            'J' -> 13
            else -> 0
        }
        time * (1L + cell / w + 1000L * (cell % w))
    }
}

fun main() = PuzzleInput(2026, 9).withSolutions({ part1() }, { part2() }).run()
