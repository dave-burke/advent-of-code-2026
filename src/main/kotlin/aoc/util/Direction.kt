package aoc.util

fun fromChar(c: Char): Direction? {
	return when {
		arrayOf('^', 'U', 'N').contains(c) -> Direction.UP
		arrayOf('>', 'R', 'E').contains(c) -> Direction.RIGHT
		arrayOf('V', 'D', 'S').contains(c) -> Direction.DOWN
		arrayOf('<', 'L', 'W').contains(c) -> Direction.LEFT
		else -> null
	}
}

enum class Direction {
	UP,
	DOWN,
	RIGHT,
	LEFT;

	fun turnCounterClockwise(): Direction {
		return when (this) {
			Direction.UP -> Direction.LEFT
			Direction.LEFT -> Direction.DOWN
			Direction.DOWN -> Direction.RIGHT
			Direction.RIGHT -> Direction.UP
		}
	}

	fun turnClockwise(): Direction {
		return when (this) {
			Direction.UP -> Direction.RIGHT
			Direction.RIGHT -> Direction.DOWN
			Direction.DOWN -> Direction.LEFT
			Direction.LEFT -> Direction.UP
		}
	}

	fun reverse(): Direction {
		return when (this) {
			Direction.UP -> Direction.DOWN
			Direction.RIGHT -> Direction.LEFT
			Direction.DOWN -> Direction.UP
			Direction.LEFT -> Direction.RIGHT
		}
	}
}
