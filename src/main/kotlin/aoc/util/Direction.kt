package aoc.util

fun fromChar(c: Char): Direction? {
	return when {
		arrayOf('^', 'U', 'N').contains(c) -> Direction.NORTH
		arrayOf('>', 'R', 'E').contains(c) -> Direction.EAST
		arrayOf('V', 'D', 'S').contains(c) -> Direction.SOUTH
		arrayOf('<', 'L', 'W').contains(c) -> Direction.WEST
		else -> null
	}
}

enum class Direction {
	NORTH,
	SOUTH,
	EAST,
	WEST;

	fun turnLeft(): Direction {
		return when (this) {
			Direction.NORTH -> Direction.WEST
			Direction.WEST -> Direction.SOUTH
			Direction.SOUTH -> Direction.EAST
			Direction.EAST -> Direction.NORTH
		}
	}

	fun turnRight(): Direction {
		return when (this) {
			Direction.NORTH -> Direction.EAST
			Direction.EAST -> Direction.SOUTH
			Direction.SOUTH -> Direction.WEST
			Direction.WEST -> Direction.NORTH
		}
	}

	fun reverse(): Direction {
		return when (this) {
			Direction.NORTH -> Direction.SOUTH
			Direction.EAST -> Direction.WEST
			Direction.SOUTH -> Direction.NORTH
			Direction.WEST -> Direction.EAST
		}
	}
}
