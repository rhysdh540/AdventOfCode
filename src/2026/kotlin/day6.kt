import dev.rdh.aoc.*

private fun PuzzleInput.getGrid(): Map<Int, Vec2i> {
    val conn = mutableMapOf<Int, MutableSet<Int>>()

    for (line in input.lines) {
        val (a, b) = line.split("-")
        val node = a.toInt()

        for (neighbor in b.split(",").ints) {
            conn.getOrPut(node) { mutableSetOf() }.add(neighbor)
            conn.getOrPut(neighbor) { mutableSetOf() }.add(node)
        }
    }

    fun dists(start: Int): Map<Int, Int> {
        val d = mutableMapOf(start to 0)
        val queue = ArrayDeque<Int>()
        queue += start

        while (queue.isNotEmpty()) {
            val node = queue.removeFirst()

            for (neighbor in conn.getValue(node)) {
                if (neighbor !in d) {
                    d[neighbor] = d.getValue(node) + 1
                    queue += neighbor
                }
            }
        }

        return d
    }

    // find 2 adjacent corners
    val corners = conn.keys.filter { conn.getValue(it).size == 2 }
    val a = corners.first()
    val distA = dists(a)
    val b = corners.filter { it != a }.minBy { distA.getValue(it) }
    val distB = dists(b)

    // number of edges along one side of the grid
    val length = distA.getValue(b)

    // treat A as (0, 0) and B as (length, 0)
    // the shortest distances through the grid are manhattan distances:
    // dA = x + y
    // dB = (length - x) + y
    // solving these two equations gives the coordinates of each light
    val grid = conn.keys.associateWith { id ->
        val da = distA.getValue(id)
        val db = distB.getValue(id)

        Vec2i(
            (da - db + length) / 2,
            (da + db - length) / 2
        )
    }

    // there's 8 possible orientations: optionally swap the axes, and/or reverse each axis
    val origin = grid.getValue(1)
    val targetOrigin = Vec2i(47, 30)

    for (swap in listOf(false, true)) {
        for (sx in listOf(1, -1)) {
            for (sy in listOf(1, -1)) {

                fun transform(pos: Vec2i): Vec2i {
                    // relative to light 1
                    val p = pos - origin

                    // rotate and/or reflect the grid around light 1
                    val x = if (swap) p.y else p.x
                    val y = if (swap) p.x else p.y

                    // move light 1 to its required position
                    return Vec2i(x * sx, y * sy) + targetOrigin
                }

                // check whether this orientation places the other two reference lights at their required coordinates
                if (transform(grid.getValue(2)) == Vec2i(29, 59) && transform(grid.getValue(3)) == Vec2i(56, 35)) {
                    return grid.mapValues { transform(it.value) }
                }
            }
        }
    }

    error("Could not orient grid")
}

private fun PuzzleInput.part1(): Any? {
    val grid = getGrid()

    val center = Vec2i(
        (grid.values.minOf { it.x } + grid.values.maxOf { it.x }) / 2,
        (grid.values.minOf { it.y } + grid.values.maxOf { it.y }) / 2
    )

    return grid.entries.single { it.value == center }.key
}

private fun PuzzleInput.part2(): Any? {
    return getGrid().getValue(2026).let { "${it.x},${it.y}" }
}

fun main() = PuzzleInput(2026, 6).withSolutions({ part1() }, { part2() }).run()