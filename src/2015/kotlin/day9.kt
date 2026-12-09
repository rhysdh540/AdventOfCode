import dev.rdh.aoc.*
import dev.rdh.aoc.permutations

private fun PuzzleInput.part1(): Any? {
    return solve(Iterable2d<String>::minOf)
}

private fun PuzzleInput.part2(): Any? {
    return solve(Iterable2d<String>::maxOf)
}

private val parser = parsing {
    t("{} to {} = {}", word, word, int)
}

private inline fun PuzzleInput.solve(finder: Iterable2d<String>.((Iterable<String>) -> Int) -> Int): Int {
    val distances = mutableMapOf<Pair<String, String>, Int>()
    lines.forEach {
        val (from, to, dist) = parser.parse(it)
        distances[Pair(from, to)] = dist
        distances[Pair(to, from)] = dist
    }

    return distances.keys.map { it.first }.distinct().permutations().finder { perm ->
        perm.windowed(2).sumOf { distances[it.toPair()] }
    }
}

fun main() = PuzzleInput(2015, 9).withSolutions({ part1() }, { part2() }).run()