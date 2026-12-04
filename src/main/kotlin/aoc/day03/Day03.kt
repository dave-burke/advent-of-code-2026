package aoc.day03

import aoc.Day
import aoc.util.Direction
import aoc.util.Grid
import aoc.util.Point

object Day03 : Day {

    private fun isSquare(grid: Grid, topLeft: Point, len: Int): Boolean =
        listOf(
            grid[topLeft], // top left
            grid[topLeft + Point(0, len)], // top right
            grid[topLeft + Point(len, len)], // bottom right
            grid[topLeft + Point(len, 0)], // bottom left
        ).all { it == '#' }

    private fun countSquares(grid: Grid, topLeft: Point): Int =
        grid.ray(topLeft, Direction.RIGHT)
            .filterIndexed { i, topRight -> isSquare(grid, topLeft, (topRight - topLeft).col) }
            .size

    override fun part1(input: String): String {
        val grid = Grid(input)
        return grid.findAll { it == '#' }
            .sumOf { countSquares(grid, it) }
            .toString()
    }

    private fun isValidTopRight(topLeft: Point, topRightCandidate: Point) =
        topRightCandidate.row >= topLeft.row && topRightCandidate.col > topLeft.col

    private fun isTopOfSquare(grid: Grid, topLeft: Point, topRight: Point): Boolean {
        val [down, right] = topRight - topLeft
        val clockwiseOffset = Point(right, -down)
        val bottomLeft = topLeft + clockwiseOffset
        val bottomRight = topRight + clockwiseOffset
        return grid[bottomLeft] == '#' && grid[bottomRight] == '#'
    }

    override fun part2(input: String): String {
        val grid = Grid(input)
        val trees = grid.findAll { it == '#' }
        var results = 0
        trees.forEach { topLeft ->
            results += trees
                .filter { tree -> isValidTopRight(topLeft, tree) }
                .count { topRight -> isTopOfSquare(grid, topLeft, topRight) }
        }
        return results.toString()
    }

}

