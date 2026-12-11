import dev.rdh.aoc.*

private data class Expr(val n: Long, val subtract: Boolean) {
    operator fun invoke(acc: Long): Long = if (subtract) n - acc else acc + n
    fun inverse(range: LongRange): LongRange = if (subtract) {
        (n - range.last)..(n - range.first)
    } else {
        (range.first - n)..(range.last - n)
    }
}

private data class Insn(val expr: Expr, val cond: LongRange = Long.MIN_VALUE..Long.MAX_VALUE) {
    operator fun invoke(acc: Long): Long = if (acc in cond) expr(acc) else acc
}

private val parser = parsing {
    val expr = firstOf(
        t("acc + {}", long) { Expr(it, false) },
        t("{} - acc", long) { Expr(it, true) }
    )
    val cond = firstOf(
        t("acc < {}", long) { Long.MIN_VALUE until it },
        t("acc > {}", long) { (it + 1)..Long.MAX_VALUE }
    )
    firstOf(
        t("acc = {}", expr, ::Insn),
        t("acc = {} if {}", expr, cond, ::Insn)
    )
}

private fun PuzzleInput.part1(): Any? {
    return lines.map(parser::parse).fold(2026L) { acc, insn -> insn(acc) }
}

private fun PuzzleInput.part2(): Any? {
    // work backwards, keeping all values that can still lead to the desired output
    val ranges = mutableListOf(2026L..2026L)
    for ((expr, cond) in lines.map(parser::parse).reversed()) {
        val prev = mutableListOf<LongRange>()
        fun add(range: LongRange, domain: LongRange) {
            range.intersect(domain)?.let(prev::add)
        }

        for (range in ranges) {
            // test the condition on the value before the instruction
            add(expr.inverse(range), cond)
            // if the instruction was skipped, the value stays unchanged and must be outside cond
            if (cond.isEmpty()) {
                prev.add(range)
            } else {
                if (cond.first > Long.MIN_VALUE) add(range, Long.MIN_VALUE until cond.first)
                if (cond.last < Long.MAX_VALUE) add(range, (cond.last + 1)..Long.MAX_VALUE)
            }
        }

        // deduplicate the new starting ranges
        ranges.clear()
        for (range in prev.sortedBy { it.first }) {
            val last = ranges.lastOrNull()
            if (last != null && (last.last == Long.MAX_VALUE || range.first <= last.last + 1)) {
                ranges[ranges.lastIndex] = last.first..maxOf(last.last, range.last)
            } else {
                ranges.add(range)
            }
        }
    }
    return ranges.sumOf { it.range }
}

fun main() = PuzzleInput(2026, 11).withSolutions({ part1() }, { part2() }).run()
