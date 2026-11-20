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
enum class Direction(val rowDelta: Int, val colDelta: Int) {
	UP(-1, 0),
	RIGHT(0, 1),
	DOWN(1, 0),
	LEFT(0, -1);


	fun turnCounterClockwise(): Direction {
		return when (this) {
			UP -> LEFT
			LEFT -> DOWN
			DOWN -> RIGHT
			RIGHT -> UP
		}
	}

	fun turnClockwise(): Direction {
		return when (this) {
			UP -> RIGHT
			RIGHT -> DOWN
			DOWN -> LEFT
			LEFT -> UP
		}
	}

	fun reverse(): Direction {
		return when (this) {
			UP -> DOWN
			RIGHT -> LEFT
			DOWN -> UP
			LEFT -> RIGHT
		}
	}
}
