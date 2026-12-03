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

    private fun findSquares(grid: Grid, topLeft: Point): List<Int> =
        grid.ray(topLeft, Direction.RIGHT)
            .filterIndexed { i, topRight -> isSquare(grid, topLeft, (topRight - topLeft).col) }
            .map { topRight -> (topRight - topLeft).row }

    override fun part1(input: String): String {
        val grid = Grid(input)
        return grid.findAll { it == '#' }
            .sumOf { findSquares(grid, it).size }
            .toString()
    }

    override fun part2(input: String): String {
        TODO("Not unlocked")
    }

}

