package aoc.util

class Cursor(val grid: Grid, var position: Point, var facing: Direction) {

    fun turnLeft() {
        facing = facing.turnCounterClockwise()
    }

    fun turnRight() {
        facing = facing.turnClockwise()
    }

    fun turnAround() {
        facing = facing.reverse()
    }

    fun step() {
        val destination = position.go(facing)
        check(grid.inBounds(destination)) { "Cannot go $facing from $position: Destination out of bounds" }
        position = destination
    }

    fun peek(dir: Direction = facing) = grid.peek(position, dir)

}
