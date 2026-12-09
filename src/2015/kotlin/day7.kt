import dev.rdh.aoc.*

private fun PuzzleInput.part1(): Any? {
    return mappings.second("a")
}

private fun PuzzleInput.part2(): Any? {
    val (resolved, get) = mappings
    val a = get("a")
    resolved.clear()
    resolved["b"] = a
    return get("a")
}

// resolved: a cache of output to value (so it doesn't take forever)
// get: a function that takes an input and returns the value (this is what we use to get the value of "a")
private val PuzzleInput.mappings: Pair<MutableMap<String, UShort>, (String) -> UShort>
    get() {
        val mappings = mutableMapOf<String, () -> UShort>()
        val resolved = mutableMapOf<String, UShort>()

        fun get(input: String): UShort {
            if (resolved.contains(input)) return resolved[input]!!
            return if (mappings.contains(input)) {
                mappings[input]!!.invoke()
            } else {
                input.toUShort()
            }.also {
                resolved[input] = it
            }
        }

        val parser = parsing {
            firstOf(
                t("{} AND {} -> {}", word, word, word) { a, b, out ->
                    mappings[out] = { get(a) and get(b) }
                },
                t("{} OR {} -> {}", word, word, word) { a, b, out ->
                    mappings[out] = { get(a) or get(b) }
                },
                t("{} LSHIFT {} -> {}", word, word, word) { a, b, out ->
                    mappings[out] = { get(a) shl get(b) }
                },
                t("{} RSHIFT {} -> {}", word, word, word) { a, b, out ->
                    mappings[out] = { get(a) shr get(b) }
                },
                t("NOT {} -> {}", word, word) { a, out ->
                    mappings[out] = { get(a).inv() }
                },
                t("{} -> {}", word, word) { a, out ->
                    mappings[out] = { get(a) }
                }
            )
        }

        lines.forEach(parser::parse)
        return Pair(resolved, ::get)
    }

fun main() = PuzzleInput(2015, 7).withSolutions({ part1() }, { part2() }).run()