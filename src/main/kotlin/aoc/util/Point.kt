package aoc.util

import kotlin.math.abs

data class Point(val row: Int, val col: Int) {
	fun add(rows: Int, cols: Int): Point {
		return Point(row + rows, col + cols)
	}

	fun subtract(rows: Int, cols: Int): Point {
		return Point(row - rows, col - cols)
	}

	fun scale(magnitude: Int): Point {
		return Point(row * magnitude, col * magnitude)
	}

	fun negate(): Point {
		return Point(row * -1, col * -1)
	}

	fun manhattanDistance(other: Point): Int {
		return abs(row - other.row) + abs(col - other.col)
	}

	fun go(dir: Direction): Point {
		return when (dir) {
			Direction.NORTH -> this.add(-1, 0)
			Direction.WEST -> this.add(0, -1)
			Direction.SOUTH -> this.add(1, 0)
			Direction.EAST -> this.add(0, 1)
		}
	}
}
