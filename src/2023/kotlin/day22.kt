import dev.rdh.aoc.*

private fun PuzzleInput.part1(): Any? {
    val (supporting, supported) = lines.map {
        val (min, max) = it.split('~').map { it.split(',').ints.toVec3() }.toPair()
        AABB(min, max)
    }.let { stabilize(it) }

    // return all bricks that either supporting nothing, or where none of the bricks it supports depend solely on it
    return supporting.filter { s -> s.value.none { supported[it]!! == listOf(s.key) } }.size
}

private fun stabilize(bricks: List<AABB>): Pair<Map<AABB, List<AABB>>, Map<AABB, List<AABB>>> {
    val bricks = bricks.sortedBy { it.minZ }.toMutableList()

    // brick -> which bricks does this support?
    val supporting = mutableMapOf<AABB, MutableList<AABB>>()

    // brick -> which bricks support this?
    val supported = mutableMapOf<AABB, MutableList<AABB>>()

    for (i in bricks.indices) {
        var brick = bricks[i]
        val newMinZ = bricks.filter { brick.intersectsXY(it) && it.maxZ < brick.minZ }.maxOfOrNull { it.maxZ + 1 } ?: 1
        val newMaxZ = newMinZ + (brick.maxZ - brick.minZ)
        if (newMinZ != brick.minZ) {
            brick = AABB(brick.minX, brick.minY, newMinZ, brick.maxX, brick.maxY, newMaxZ)
            bricks[i] = brick
        }

        val supportingBricks = bricks.filter { brick.intersectsXY(it) && it.maxZ + 1 == brick.minZ }
        for (supportingBrick in supportingBricks) {
            supporting.getOrPut(supportingBrick) { mutableListOf() }.add(brick)
            supported.getOrPut(brick) { mutableListOf() }.add(supportingBrick)
        }
    }

    for (brick in bricks) {
        supporting.computeIfAbsent(brick) { mutableListOf() }
        supported.computeIfAbsent(brick) { mutableListOf() }
    }

    return supporting to supported
}

private fun PuzzleInput.part2(): Any? {
    val (supporting, supported) = lines.map {
        val (min, max) = it.split('~').map { it.split(',').ints.toVec3() }.toPair()
        AABB(min, max)
    }.let { stabilize(it) }

    return supporting.keys.sumOf {
        val loose = ArrayDeque<AABB>().apply { add(it) }
        val removed = mutableSetOf<AABB>()

        while (loose.isNotEmpty()) {
            val brick = loose.removeFirst()
            removed.add(brick)
            val supportees = supporting[brick]!!.filter { supported[it]!!.all { it in removed } }
            loose.addAll(supportees)
        }

        removed.size - 1
    }
}

fun AABB.intersectsXY(other: AABB): Boolean {
    return !(other.minX > maxX || other.maxX < minX ||
            other.minY > maxY || other.maxY < minY)
}

fun main() = PuzzleInput(2023, 22).withSolutions({ part1() }, { part2() }).benchmark()