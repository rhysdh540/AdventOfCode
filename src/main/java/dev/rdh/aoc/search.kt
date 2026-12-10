@file:Suppress("unused")

package dev.rdh.aoc

import java.util.PriorityQueue

// states must keep stable equality and hash codes throughout a search
fun <S> bfs(starts: Iterable<S>, neighbors: (S) -> Iterable<S>): Map<S, Int> {
    val distances = mutableMapOf<S, Int>()
    val queue = ArrayDeque<S>()
    for (start in starts) {
        if (distances.putIfAbsent(start, 0) == null) queue.add(start)
    }
    while (queue.isNotEmpty()) {
        val state = queue.removeFirst()
        val distance = distances.getValue(state) + 1
        for (next in neighbors(state)) {
            if (distances.putIfAbsent(next, distance) == null) queue.add(next)
        }
    }
    return distances
}

fun <S> bfs(start: S, isGoal: (S) -> Boolean, neighbors: (S) -> Iterable<S>): Int? {
    val distances = mutableMapOf(start to 0)
    val queue = ArrayDeque(listOf(start))
    while (queue.isNotEmpty()) {
        val state = queue.removeFirst()
        val distance = distances.getValue(state)
        if (isGoal(state)) return distance
        for (next in neighbors(state)) {
            if (distances.putIfAbsent(next, distance + 1) == null) queue.add(next)
        }
    }
    return null
}

data class Edge<S>(val to: S, val cost: Long)

fun <S> dijkstra(start: S, isGoal: (S) -> Boolean, neighbors: (S) -> Iterable<Edge<S>>): Long? =
    aStar(start, isGoal, neighbors) { 0L }

// costs must be nonnegative; the heuristic must be nonnegative and never overestimate the cost to a goal
fun <S> aStar(
    start: S,
    isGoal: (S) -> Boolean,
    neighbors: (S) -> Iterable<Edge<S>>,
    heuristic: (S) -> Long
): Long? {
    val pending = PriorityQueue(compareBy<SearchEntry<S>> { it.priority }.thenByDescending { it.cost })
    val best = mutableMapOf(start to 0L)

    fun enqueue(state: S, cost: Long) {
        val remaining = heuristic(state)
        require(remaining >= 0) { "heuristic must be nonnegative" }
        pending.add(SearchEntry(state, cost, Math.addExact(cost, remaining)))
    }

    enqueue(start, 0L)
    while (pending.isNotEmpty()) {
        val (state, cost) = pending.remove()
        if (best[state] != cost) continue
        if (isGoal(state)) return cost
        for ((next, step) in neighbors(state)) {
            require(step >= 0) { "edge costs must be nonnegative" }
            val nextCost = Math.addExact(cost, step)
            val previous = best[next]
            if (previous != null && nextCost >= previous) continue
            best[next] = nextCost
            enqueue(next, nextCost)
        }
    }
    return null
}

private data class SearchEntry<S>(val state: S, val cost: Long, val priority: Long)
