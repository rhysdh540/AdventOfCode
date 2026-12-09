import dev.rdh.aoc.*

private fun PuzzleInput.part1(): Any? {
    return solve {}
}

private fun PuzzleInput.part2(): Any? {
    return solve { happinesses ->
        happinesses["Me"] = mutableMapOf()
        happinesses.keys.forEach {
            if (it != "Me") {
                happinesses[it]!!["Me"] = 0
                happinesses["Me"]!![it] = 0
            }
        }
    }
}

private val parser = parsing {
    val sign = field("gain|lose") { if (it == "gain") 1 else -1 }
    t("{} would {} {} happiness units by sitting next to {}.", word, sign, int, word) { a, sign, mag, b ->
        Triple(a, b, sign * mag)
    }
}

private inline fun PuzzleInput.solve(addMe: (MutableMap<String, MutableMap<String, Int>>) -> Unit): Any? {
    val happinesses = mutableMapOf<String, MutableMap<String, Int>>()

    lines.forEach {
        val (person, neighbor, value) = parser.parse(it)
        happinesses.getOrPut(person) { mutableMapOf() }[neighbor] = value
    }

    addMe(happinesses)

    return happinesses.keys.toList().permutations().maxOfOrNull { perm ->
        perm.windowed(2).sumOf { (a, b) ->
            happinesses[a]!![b]!! + happinesses[b]!![a]!!
        } + happinesses[perm.first()]!![perm.last()]!! + happinesses[perm.last()]!![perm.first()]!!
    }
}

fun main() = PuzzleInput(2015, 13).withSolutions({ part1() }, { part2() }).run()