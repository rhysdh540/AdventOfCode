@file:Suppress("unused")

package dev.rdh.aoc

import org.intellij.lang.annotations.Language

@DslMarker
annotation class ParsingDsl

class Parser<out T : Any> internal constructor(
    internal val expected: String,
    internal val matches: (String) -> Boolean,
    internal val convert: (String) -> T,
    private val explainFailure: ((String) -> String)? = null
) {
    fun parse(input: String): T =
        parseOrNull(input) ?: throw IllegalArgumentException("Could not parse '$input'\n${describeFailure(input)}")

    fun parseOrNull(input: String): T? = if (matches(input)) convert(input) else null

    internal fun describeFailure(input: String): String =
        explainFailure?.invoke(input) ?: "Expected $expected"

    fun <R : Any> map(transform: (T) -> R): Parser<R> =
        Parser(expected, matches, { input -> transform(convert(input)) }, ::describeFailure)

    fun separatedBy(separator: String): Parser<List<T>> {
        require(separator.isNotEmpty()) { "Separator must not be empty" }
        return Parser(
            "$expected separated by '$separator'",
            { input -> input.isNotEmpty() && input.split(separator).all { it.isNotEmpty() && matches(it) } },
            { input -> input.split(separator).map(convert) },
            { input ->
                val items = input.split(separator)
                val index = items.indexOfFirst { it.isEmpty() || !matches(it) }
                when {
                    input.isEmpty() -> "Expected a nonempty list with separator '$separator'"
                    index == -1 -> "Expected items with separator '$separator'"
                    items[index].isEmpty() -> "List item ${index + 1} is empty (separator '$separator')"
                    else -> "List item ${index + 1} (separator '$separator'), got '${items[index]}':\n${describeFailure(items[index]).prependIndent("  ")}"
                }
            }
        )
    }

    fun invoke(p1: String): T {
        return parse(p1)
    }
}

typealias Field<T> = Parser<T>

// {} is a field
// {{ and }} are literal braces
// {_} is ignored text
@ParsingDsl
class ParsingScope internal constructor() {
    val text = field(Regex("[\\s\\S]+")) { it }
    val word = field(Regex("\\S+")) { it }
    val int = field(Regex("[+-]?[0-9]+")) { it.toInt() }
    val long = field(Regex("[+-]?[0-9]+")) { it.toLong() }

    fun <T : Any> field(regex: Regex, convert: (String) -> T): Field<T> =
        Parser(regex.pattern, regex::matches, convert)

    fun <T : Any> field(@Language("regexp") regex: String, convert: (String) -> T) = field(regex.toRegex(), convert)

    fun field(regex: Regex): Field<String> = Parser(regex.pattern, regex::matches, { it })
    fun field(@Language("regexp") regex: String): Field<String> = field(regex.toRegex())

    fun <T : Any> firstOf(first: Parser<T>, vararg rest: Parser<T>): Parser<T> {
        val parsers = listOf(first) + rest
        return Parser(
            parsers.joinToString(" or ") { it.expected },
            { input -> parsers.any { it.matches(input) } },
            { input -> parsers.first { it.matches(input) }.convert(input) },
            { input -> parsers.mapIndexed { index, parser ->
                "Alternative ${index + 1}:\n${parser.describeFailure(input).prependIndent("  ")}"
            }.joinToString("\n") }
        )
    }

    // region line() overloads
    fun <R : Any> t(template: String, transform: () -> R): Parser<R> =
        compile(template, emptyList()) { transform() }

    fun <A : Any, R : Any> t(
        template: String,
        a: Field<A>,
        transform: (A) -> R
    ): Parser<R> = compile(template, listOf(a)) { values ->
        transform(a.convert(values[0]))
    }

    fun <A : Any> t(
        template: String,
        a: Field<A>,
    ) = t(template, a) { it }

    fun <A : Any, B : Any, R : Any> t(
        template: String,
        a: Field<A>,
        b: Field<B>,
        transform: (A, B) -> R
    ): Parser<R> = compile(template, listOf(a, b)) { values ->
        transform(a.convert(values[0]), b.convert(values[1]))
    }

    fun <A : Any, B : Any> t(
        template: String,
        a: Field<A>,
        b: Field<B>
    ) = t(template, a, b, ::Pair)

    fun <A : Any, B : Any, C : Any, R : Any> t(
        template: String,
        a: Field<A>,
        b: Field<B>,
        c: Field<C>,
        transform: (A, B, C) -> R
    ): Parser<R> = compile(template, listOf(a, b, c)) { values ->
        transform(a.convert(values[0]), b.convert(values[1]), c.convert(values[2]))
    }

    fun  <A : Any, B : Any, C : Any> t(
        template: String,
        a: Field<A>,
        b: Field<B>,
        c: Field<C>
    ) = t(template, a, b, c, ::Triple)

    fun <A : Any, B : Any, C : Any, D : Any, R : Any> t(
        template: String,
        a: Field<A>,
        b: Field<B>,
        c: Field<C>,
        d: Field<D>,
        transform: (A, B, C, D) -> R
    ): Parser<R> = compile(template, listOf(a, b, c, d)) { values ->
        transform(a.convert(values[0]), b.convert(values[1]), c.convert(values[2]), d.convert(values[3]))
    }

    fun <A : Any, B : Any, C : Any, D : Any, E : Any, R : Any> t(
        template: String,
        a: Field<A>,
        b: Field<B>,
        c: Field<C>,
        d: Field<D>,
        e: Field<E>,
        transform: (A, B, C, D, E) -> R
    ): Parser<R> = compile(template, listOf(a, b, c, d, e)) { values ->
        transform(a.convert(values[0]), b.convert(values[1]), c.convert(values[2]), d.convert(values[3]), e.convert(values[4]))
    }

    fun <A : Any, B : Any, C : Any, D : Any, E : Any, F : Any, R : Any> t(
        template: String,
        a: Field<A>,
        b: Field<B>,
        c: Field<C>,
        d: Field<D>,
        e: Field<E>,
        f: Field<F>,
        transform: (A, B, C, D, E, F) -> R
    ): Parser<R> = compile(template, listOf(a, b, c, d, e, f)) { values ->
        transform(a.convert(values[0]), b.convert(values[1]), c.convert(values[2]), d.convert(values[3]), e.convert(values[4]), f.convert(values[5]))
    }

    fun <A : Any, B : Any, C : Any, D : Any, E : Any, F : Any, G: Any, R : Any> t(
        template: String,
        a: Field<A>,
        b: Field<B>,
        c: Field<C>,
        d: Field<D>,
        e: Field<E>,
        f: Field<F>,
        g: Field<G>,
        transform: (A, B, C, D, E, F, G) -> R
    ): Parser<R> = compile(template, listOf(a, b, c, d, e, f, g)) { values ->
        transform(a.convert(values[0]), b.convert(values[1]), c.convert(values[2]), d.convert(values[3]), e.convert(values[4]), f.convert(values[5]), g.convert(values[6]))
    }
    // endregion

    private fun <T : Any> compile(
        template: String,
        fields: List<Field<*>>,
        transform: (List<String>) -> T
    ): Parser<T> {
        val (literals, ignored) = templateParts(template)
        require(ignored.count { !it } == fields.size) { "Placeholder count must match field count: $template" }
        require((1 until literals.lastIndex).all { literals[it].isNotEmpty() }) {
            "Adjacent placeholders need a literal delimiter: $template"
        }
        var fieldIndex = 0
        val matchers = ignored.map { if (it) text else fields[fieldIndex++] }
        fun captures(input: String, report: ((Int, String) -> Unit)? = null): List<String>? {
            if (!input.startsWith(literals[0])) {
                report?.invoke(input.commonPrefixWith(literals[0]).length, "Expected literal '${literals[0]}'")
                return null
            }
            if (!input.endsWith(literals.last())) {
                report?.invoke(input.length, "Expected literal '${literals.last()}' at end of input")
                return null
            }
            if (matchers.isEmpty()) {
                if (input == literals[0]) return emptyList()
                report?.invoke(literals[0].length, "Expected end of input")
                return null
            }
            val captures = MutableList(matchers.size) { "" }
            val visited = mutableSetOf<Pair<Int, Int>>()

            fun fieldName(index: Int): String =
                if (ignored[index]) "Ignored capture" else "Field ${ignored.take(index + 1).count { !it }}"

            fun reportField(index: Int, start: Int, value: String) {
                report?.invoke(start, "${fieldName(index)} got '$value':\n${matchers[index].describeFailure(value).prependIndent("  ")}")
            }

            fun matchField(index: Int, start: Int): Boolean {
                if (!visited.add(index to start)) return false
                val delimiter = literals[index + 1]
                if (index == matchers.lastIndex) {
                    val end = input.length - delimiter.length
                    if (end < start) {
                        reportField(index, start, "")
                        return false
                    }
                    val value = input.substring(start, end)
                    if (!matchers[index].matches(value)) {
                        reportField(index, start, value)
                        return false
                    }
                    captures[index] = value
                    return true
                }
                var end = input.indexOf(delimiter, start)
                if (end == -1) report?.invoke(start, "Expected delimiter '$delimiter' after ${fieldName(index)}")
                while (end >= 0) {
                    val value = input.substring(start, end)
                    if (matchers[index].matches(value)) {
                        captures[index] = value
                        if (matchField(index + 1, end + delimiter.length)) return true
                    } else {
                        reportField(index, start, value)
                    }
                    end = input.indexOf(delimiter, end + 1)
                }
                return false
            }

            return if (matchField(0, literals[0].length)) {
                captures.filterIndexed { index, _ -> !ignored[index] }
            } else null
        }
        return Parser(
            template,
            { captures(it) != null },
            { input -> transform(checkNotNull(captures(input))) },
            { input ->
                var furthest = -1
                var failure = "Input does not match"
                captures(input) { offset, message ->
                    if (offset >= furthest) {
                        furthest = offset
                        failure = message
                    }
                }
                val prefix = input.take(furthest.coerceAtLeast(0))
                val line = prefix.count { it == '\n' } + 1
                val column = prefix.length - prefix.lastIndexOf('\n')
                "Template '$template', line $line, column $column:\n${failure.prependIndent("  ")}"
            }
        )
    }
}

fun <T : Any> parsing(block: ParsingScope.() -> Parser<T>): Parser<T> =
    ParsingScope().block()

private fun templateParts(template: String): Pair<List<String>, List<Boolean>> {
    val literals = mutableListOf(StringBuilder())
    val ignored = mutableListOf<Boolean>()
    var index = 0
    while (index < template.length) {
        when {
            template.startsWith("{{", index) -> {
                literals.last().append('{')
                index += 2
            }
            template.startsWith("}}", index) -> {
                literals.last().append('}')
                index += 2
            }
            template.startsWith("{_}", index) -> {
                literals.add(StringBuilder())
                ignored.add(true)
                index += 3
            }
            template.startsWith("{}", index) -> {
                literals.add(StringBuilder())
                ignored.add(false)
                index += 2
            }
            else -> literals.last().append(template[index++])
        }
    }
    return literals.map { it.toString() } to ignored
}
