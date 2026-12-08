import dev.rdh.aoc.*

private val partParser = parsing {
    t("{{x={},m={},a={},s={}}}", int, int, int, int, ::Part)
}

private val workflowParser = parsing {
    val attribute = field("[xmas]") { it.single() }
    val destination = field("[A-Za-z]+") { it }
    val rule = firstOf(
        t("{}<{}:{}", attribute, int, destination) { field, value, output -> Rule(field, '<', value, output) },
        t("{}>{}:{}", attribute, int, destination) { field, value, output -> Rule(field, '>', value, output) },
        t("{}", destination) { Rule(null, null, null, it) }
    )
    t("{}{{{}}}", destination, rule.separatedBy(","))
}

private fun PuzzleInput.part1(): Any? {
    val (workflowsS, partsS) = sections.map { it.lines }
    val workflows = workflowsS.associate(workflowParser::parse)
    val parts = partsS.map(partParser::parse)

    val accepted = mutableSetOf<Part>()

    for (part in parts) {
        var currentWorkflow = "in"

        while (true) {
            val rules = workflows[currentWorkflow] ?: error("No workflow named $currentWorkflow")
            val rule = rules.firstOrNull { it.matches(part) }
                ?: error("No rule matched for $part in workflow $currentWorkflow")
            if (rule.output == "A") {
                accepted.add(part)
                break
            } else if (rule.output == "R") {
                break
            } else {
                currentWorkflow = rule.output
            }
        }
    }

    return accepted.sumOf { it.x + it.m + it.a + it.s }
}

private fun PuzzleInput.part2(): Any? {
    data class Box(val xr: IntRange, val mr: IntRange, val ar: IntRange, val sr: IntRange) {
        fun count(): Long =
            xr.count().toLong() * mr.count() * ar.count() * sr.count()
    }

    val (workflowsS, _) = sections.map { it.lines() }
    val workflows = workflowsS.associate(workflowParser::parse)

    fun split(box: Box, rule: Rule): Pair<Box?, Box?> {
        val field = rule.field ?: return box to null
        val op = rule.op!!
        val v = rule.value!!

        val get = when (field) {
            'x' -> box.xr
            'm' -> box.mr
            'a' -> box.ar
            's' -> box.sr
            else -> error("bad field")
        }
        val trueRange: IntRange
        val falseRange: IntRange
        if (op == '<') {
            trueRange = get.first..<v
            falseRange = v..get.last
        } else {
            trueRange = if (v < get.last) (v + 1)..get.last else IntRange.EMPTY
            falseRange = get.first..v
        }

        val tR = get.intersect(trueRange)
        val fR = get.intersect(falseRange)
        val tBox = tR?.let {
            when (field) {
                'x' -> box.copy(xr = it)
                'm' -> box.copy(mr = it)
                'a' -> box.copy(ar = it)
                's' -> box.copy(sr = it)
                else -> box
            }
        }
        val fBox = fR?.let {
            when (field) {
                'x' -> box.copy(xr = it)
                'm' -> box.copy(mr = it)
                'a' -> box.copy(ar = it)
                's' -> box.copy(sr = it)
                else -> box
            }
        }
        return tBox to fBox
    }

    val initial = Box(1..4000, 1..4000, 1..4000, 1..4000)

    fun dfs(workflow: String, box: Box): Long {
        return when (workflow) {
            "A" -> box.count()
            "R" -> 0L
            else -> {
                var remaining: Box? = box
                var acc = 0L
                for (rule in workflows.getValue(workflow)) {
                    if (remaining == null) break
                    if (rule.field == null) {
                        acc += dfs(rule.output, remaining)
                        remaining = null
                    } else {
                        val (passBox, failBox) = split(remaining, rule)
                        if (passBox != null) acc += dfs(rule.output, passBox)
                        remaining = failBox
                    }
                }
                acc
            }
        }
    }

    return dfs("in", initial)
}

private data class Part(val x: Int, val m: Int, val a: Int, val s: Int)

private data class Rule(val field: Char?, val op: Char?, val value: Int?, val output: String) {
    fun matches(part: Part): Boolean {
        val actual = when (field) {
            null -> return true
            'x' -> part.x
            'm' -> part.m
            'a' -> part.a
            's' -> part.s
            else -> error("Unknown field: $field")
        }
        return when (op) {
            '<' -> actual < value!!
            '>' -> actual > value!!
            else -> error("Unknown operator: $op")
        }
    }
}

fun main() = PuzzleInput(2023, 19).withSolutions({ part1() }, { part2() }).run()