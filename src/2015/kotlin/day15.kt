import dev.rdh.aoc.*

private fun PuzzleInput.part1(): Any? {
    return solve()
}

private fun PuzzleInput.part2(): Any? {
    return solve(calorieCount = 500)
}

private data class Ingredient(
    val name: String,
    val capacity: Int,
    val durability: Int,
    val flavor: Int,
    val texture: Int,
    val calories: Int
)

private val parser = parsing {
    line(
        "{}: capacity {}, durability {}, flavor {}, texture {}, calories {}",
        word, int, int, int, int, int,
        ::Ingredient
    )
}

private fun PuzzleInput.solve(calorieCount: Int? = null): Int {
    val ingredients = lines.map(parser::parse)

    val combinations = (0..100).flatMap { a ->
        (0..100 - a).flatMap { b ->
            (0..100 - a - b).map { c ->
                listOf(a, b, c, 100 - a - b - c)
            }
        }
    }

    return combinations.maxOf { l ->
        val capacity = ingredients.zip(l).sumOf { (i, n) -> i.capacity * n }
        val durability = ingredients.zip(l).sumOf { (i, n) -> i.durability * n }
        val flavor = ingredients.zip(l).sumOf { (i, n) -> i.flavor * n }
        val texture = ingredients.zip(l).sumOf { (i, n) -> i.texture * n }
        val calories = ingredients.zip(l).sumOf { (i, n) -> i.calories * n }

        if (capacity < 0 || durability < 0 || flavor < 0 || texture < 0 || (calorieCount != null && calories != calorieCount)) {
            return@maxOf 0
        }

        return@maxOf capacity * durability * flavor * texture
    }
}

fun main() = PuzzleInput(2015, 15).withSolutions({ part1() }, { part2() }).run()