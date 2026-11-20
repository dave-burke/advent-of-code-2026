package aoc.util

import kotlin.math.abs

data class Point(val row: Int, val col: Int) {
	operator fun plus(p: Point): Point {
		return Point(row + p.row, col + p.col)
	}

	operator fun minus(p: Point): Point {
		return Point(row - p.row, col - p.col)
	}

	operator fun times(magnitude: Int): Point {
		return Point(row * magnitude, col * magnitude)
	}

	operator fun unaryMinus(): Point {
		return Point(row * -1, col * -1)
	}

	fun manhattanDistance(other: Point): Int {
		return abs(row - other.row) + abs(col - other.col)
	}

	fun go(dir: Direction): Point {
		return this + Point(dir.rowDelta, dir.colDelta)
	}
}
