package aoc.util

enum class Direction(val rowDelta: Int, val colDelta: Int) {
    UP(-1, 0),
    RIGHT(0, 1),
    DOWN(1, 0),
    LEFT(0, -1);

    companion object {
        fun fromChar(c: Char): Direction? = when {
            c in "^UN" -> UP
            c in ">RE" -> RIGHT
            c in "VDS" -> DOWN
            c in "<LW" -> LEFT
            else -> null
        }
    }

    fun turnCounterClockwise(): Direction = when (this) {
        UP -> LEFT
        LEFT -> DOWN
        DOWN -> RIGHT
        RIGHT -> UP
    }

    fun turnClockwise(): Direction = when (this) {
        UP -> RIGHT
        RIGHT -> DOWN
        DOWN -> LEFT
        LEFT -> UP
    }

    fun reverse(): Direction = when (this) {
        UP -> DOWN
        RIGHT -> LEFT
        DOWN -> UP
        LEFT -> RIGHT
    }
}
