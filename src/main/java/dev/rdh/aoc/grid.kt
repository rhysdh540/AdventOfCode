@file:Suppress("unused")

package dev.rdh.aoc

operator fun <T> List2d<T>.contains(pos: Vec2i): Boolean =
    pos.y in indices && pos.x in this[pos.y].indices

fun <T> List2d<T>.getOrNull(pos: Vec2i): T? = getOrNull(pos.y)?.getOrNull(pos.x)

val <T> List2d<T>.positions: List<Vec2i>
    get() = flatMapIndexed { y, row -> row.indices.map { x -> v(x, y) } }

fun <T> List2d<T>.positionsOf(value: T): List<Vec2i> = positions.filter { this[it] == value }

fun <T> List2d<T>.positionOf(value: T): Vec2i = positionsOf(value).single()

// neighbors are in bounds; passability is up to the caller
fun <T> List2d<T>.neighbors4(pos: Vec2i): List<Vec2i> =
    Direction4.entries.map { pos + it.vec }.filter { it in this }

fun <T> List2d<T>.neighbors8(pos: Vec2i): List<Vec2i> =
    Direction8.entries.map { pos + it.vec }.filter { it in this }

fun <T, R> List2d<T>.mapCells(transform: (Vec2i, T) -> R): List2d<R> =
    mapIndexed { y, row -> row.mapIndexed { x, value -> transform(v(x, y), value) } }
