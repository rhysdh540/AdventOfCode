import dev.rdh.aoc.*

private val parser = parsing {
    line("{} = ({}, {})", word, word, word) { node, left, right ->
        node to (left to right)
    }
}

private fun PuzzleInput.part1(): Any? {
    val (instructions, allNodes) = sections.map { it.lines() }
    val insns = instructions[0].toCharArray().map { it == 'R' }.toBooleanArray()
    val nodes = allNodes.associate(parser::parse)

    return generateSequence("AAA" to 0) { (it, count) ->
        if (it == "ZZZ") null
        else {
            val (left, right) = nodes[it]!!
            val next = if (insns[count % insns.size]) right else left
            next to count + 1
        }
    }.last().second
}

private fun PuzzleInput.part2(): Any? {
    val (instructions, allNodes) = sections.map { it.lines() }
    val insns = instructions[0].toCharArray().map { it == 'R' }.toBooleanArray()
    val nodes = allNodes.associate(parser::parse)

    val periods = nodes.filter { it.key[2] == 'A' }.map {
        generateSequence(it.key to 0) { (it, count) ->
            if (it[2] == 'Z') null
            else {
                val (left, right) = nodes[it]!!
                val next = if (insns[count % insns.size]) right else left
                next to count + 1
            }
        }.last().second.toLong()
    }

    return periods.reduce(Long::lcm)
}

fun main() = PuzzleInput(2023, 8).withSolutions({ part1() }, { part2() }).run()