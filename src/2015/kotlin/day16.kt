import dev.rdh.aoc.*

private fun PuzzleInput.part1(): Any? {
    val properties = getProperties()
    return solve { sue ->
        sue.properties.all { (key, value) ->
            properties[key] == value
        }
    }
}

private fun PuzzleInput.part2(): Any? {
    val properties = getProperties()
    return solve { sue ->
        sue.properties.all { (key, value) ->
            when (key) {
                "cats", "trees" -> properties[key]!! < value
                "pomeranians", "goldfish" -> properties[key]!! > value
                else -> properties[key] == value
            }
        }
    }
}

private val parser = parsing {
    val property = line("{}: {}", word, int) { name, value -> name to value }
    line("Sue {}: {}", int, property.separatedBy(", ")) { number, properties ->
        Sue(number, properties.toMap())
    }
}

private inline fun PuzzleInput.solve(selector: (Sue) -> Boolean): Any? {
    val aunts = lines.map(parser::parse)

    return aunts.first(selector).number
}

private data class Sue(val number: Int, val properties: Map<String, Int>)

fun getProperties() = """
        children: 3
        cats: 7
        samoyeds: 2
        pomeranians: 3
        akitas: 0
        vizslas: 0
        goldfish: 5
        trees: 3
        cars: 2
        perfumes: 1
    """.trimIndent().lines().associate {
    val (key, value) = it.split(": ")
    key to value.toInt()
}

fun main() = PuzzleInput(2015, 16).withSolutions({ part1() }, { part2() }).run()