import dev.rdh.aoc.*
import java.util.Arrays

private fun PuzzleInput.part1(): Any? {
    return solve(jokers = false)
}

private fun PuzzleInput.part2(): Any? {
    return solve(jokers = true)
}

private fun PuzzleInput.solve(jokers: Boolean): Int {
    val parser = parsing {
        t("{} {}", word, int) { hand, bid -> Hand(hand, getHandType(hand, jokers), bid) }
    }

    return lines.map(parser::parse).sortedWith { a, b ->
        if (a.type != b.type) {
            return@sortedWith a.type.compareTo(b.type)
        }

        val (a, b) = listOf(a, b).map { it.cards.map { getCardValue(it, jokers) }.toIntArray() }
        return@sortedWith Arrays.mismatch(a, b).let {
            b[it] - a[it]
        }
    }.reversed().sumIndexed { i, h ->
        h.bid * (i + 1)
    }
}

private fun getCardValue(card: Char, jokers: Boolean): Int {
    return when (card) {
        'A' -> 14
        'K' -> 13
        'Q' -> 12
        'J' -> if (jokers) 1 else 11
        'T' -> 10
        else -> card.digitToInt()
    }
}

private fun getHandType(hand: String, jokers: Boolean): HandType {
    var hand = hand
    if (hand.contains("J") && jokers) {
        hand = replaceJoker(hand)
    }

    return when (hand.toCharArray().distinct().size) {
        1 -> HandType.FIVE_OF_A_KIND
        2 -> evaluateTwoUnique(hand)
        3 -> evaluateThreeUnique(hand)
        4 -> HandType.ONE_PAIR
        else -> HandType.HIGH_CARD
    }
}

private fun replaceJoker(hand: String): String {
    val frequencyMap = hand.replace("J", "").groupingBy { it }.eachCount().toMutableMap()
    val mostFrequentCard = frequencyMap.maxByOrNull { it.value }?.key
    return hand.replace('J', mostFrequentCard ?: 'A') // if all jokers, replace with A
}

private fun evaluateTwoUnique(hand: String): HandType {
    return hand.count(hand[0]).let {
        if (it == 4 || it == 1) HandType.FOUR_OF_A_KIND else HandType.FULL_HOUSE
    }
}

private fun evaluateThreeUnique(hand: String): HandType {
    val freq = IntArray(128) {
        hand.count { c -> c.code == it }
    }

    val (countOfOne, countOfTwo, countOfThree) = listOf(1, 2, 3).map { i ->
        freq.count { i == it }
    }

    return when {
        countOfThree == 1 && (countOfTwo == 1 || countOfOne == 2) -> HandType.THREE_OF_A_KIND
        countOfThree == 1 && countOfOne == 1 -> HandType.FULL_HOUSE
        else -> HandType.TWO_PAIR
    }
}

private data class Hand(val cards: String, val type: HandType, val bid: Int)

private enum class HandType {
    FIVE_OF_A_KIND,
    FOUR_OF_A_KIND,
    FULL_HOUSE,
    THREE_OF_A_KIND,
    TWO_PAIR,
    ONE_PAIR,
    HIGH_CARD
}

fun main() = PuzzleInput(2023, 7).withSolutions({ part1() }, { part2() }).run()