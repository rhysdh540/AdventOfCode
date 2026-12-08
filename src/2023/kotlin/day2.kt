import dev.rdh.aoc.*

private fun PuzzleInput.part1(): Any? {
    var sum = 0
    lines.forEachIndexed { index, it ->
        val (r, g, b) = getRGB(it)
        if (r <= 12 && g <= 13 && b <= 14) {
            sum += index + 1
        }
    }

    return sum
}

private fun PuzzleInput.part2(): Any? {
    return lines.sumOf {
        val (r, g, b) = getRGB(it)
        r * g * b
    }
}

val game = parsing {
    val rgb = firstOf(
        t("{} red", int) { v(it, 0, 0) },
        t("{} green", int) { v(0, it, 0) },
        t("{} blue", int) { v(0, 0, it) }
    )

    t("Game {_}: {}", rgb.separatedBy(", ").separatedBy("; ").map { it.flatten() })
}

private fun getRGB(line: String): Vec3i {
    val nums = game.parse(line)
    return v(nums.maxOf { it.r }, nums.maxOf { it.g }, nums.maxOf { it.b })
}

fun main() = PuzzleInput(2023, 2).withSolutions({ part1() }, { part2() }).run()