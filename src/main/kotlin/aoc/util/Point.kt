package aoc.util

import kotlin.math.abs

data class Point(val row: Int, val col: Int) {
    operator fun plus(p: Point): Point = Point(row + p.row, col + p.col)

    operator fun minus(p: Point): Point = Point(row - p.row, col - p.col)

    operator fun times(magnitude: Int): Point = Point(row * magnitude, col * magnitude)

    operator fun unaryMinus(): Point = Point(row * -1, col * -1)

    fun manhattanDistance(other: Point): Int = abs(row - other.row) + abs(col - other.col)

    fun go(dir: Direction): Point = this + Point(dir.rowDelta, dir.colDelta)
}
