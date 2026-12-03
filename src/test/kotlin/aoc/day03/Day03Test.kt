package aoc.day03

import aoc.AocTestUtil
import aoc.util.inputForDay
import kotlin.test.Test
import kotlin.test.Ignore
import kotlin.test.assertEquals

class Day03Test {

    private val day = Day03
    private val util: AocTestUtil = AocTestUtil(day)

    @Test
    fun `part1 sample 1 has 1 square`() {
        val input = """
            #...#
            .....
            .....
            .....
            #...#
            """.trimIndent()
        util.testPart1(input, "1")
    }

    @Test
    fun `part1 sample 2 has 1 square`() {
        val input = """
            .#..#
            .....
            .....
            .#..#
            .....
            """.trimIndent()
        util.testPart1(input, "1")
    }

    @Test
    fun `part1 sample 3 has 1 square`() {
        val input = """
            .....
            .....
            .##..
            .##..
            .....
            """.trimIndent()
        util.testPart1(input, "1")
    }

    @Test
    fun `part1 sample 4 has 1 square`() {
        val input = """
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#
            """.trimIndent()
        util.testPart1(input, "1")
    }

    @Test
    fun `part1 sample 5 has 2 squares`() {
        val input = """
            #..#
            .##.
            .##.
            #..#
            """.trimIndent()
        util.testPart1(input, "2")
    }

    @Test
    fun `part1 sample 6 has 2 squares`() {
        val input = """
            #...#
            .....
            ..#.#
            .....
            #.#.#
            """.trimIndent()
        util.testPart1(input, "2")
    }

    @Test
    fun `part1 sample 7 has 2 squares`() {
        val input = """
            #...#..
            .......
            ..#...#
            .......
            #...#..
            .......
            ..#...#
            """.trimIndent()
        util.testPart1(input, "2")
    }

    @Test
    fun `part1 sample 8 has 2 squares`() {
        val input = """
            .##..
            .##.#
            .....
            #.##.
            ..##.
            """.trimIndent()
        util.testPart1(input, "2")
    }

    @Test
    fun `part1 sample 9 has 5 squares`() {
        val input = """
            #.#.#
            .....
            #.#.#
            .....
            #.#.#
            """.trimIndent()
        util.testPart1(input, "5")
    }

    @Test
    fun `part1 sample 10 has 30 squares`() {
        val input = """
            #####
            #####
            #####
            #####
            #####
            """.trimIndent()
        util.testPart1(input, "30")
    }

    @Test
    @Ignore
    fun testPart1() {
        util.testPart1(inputForDay(3), "402")
    }

    @Test
    fun `part2 sample 1 has 1 squares`() {
        val input = """
            #...#
            .....
            .....
            .....
            #...#
            """.trimIndent()
        util.testPart2(input, "1")
    }

    @Test
    fun `part2 sample 2 has 1 squares`() {
        val input = """
            .#...
            ....#
            .....
            #....
            ...#.
            """.trimIndent()
        util.testPart2(input, "1")
    }

    @Test
    fun `part2 sample 3 has 1 squares`() {
        val input = """
            ..#..
            .....
            #...#
            .....
            ..#..
            """.trimIndent()
        util.testPart2(input, "1")
    }

    @Test
    fun `part2 sample 4 has 1 squares`() {
        val input = """
            ....#..
            .......
            #......
            .......
            ......#
            .......
            ..#....
            """.trimIndent()
        util.testPart2(input, "1")
    }

    @Test
    fun `part2 sample 5 has 6 squares`() {
        val input = """
            #..#..#
            .......
            .......
            #..#..#
            .......
            .......
            #..#..#
            """.trimIndent()
        util.testPart2(input, "6")
    }

    @Test
    fun `part2 sample 6 has 6 squares`() {
        val input = """
            ..#....
            ....#..
            .#....#
            ...#...
            #....#.
            ..#....
            ....#..
            """.trimIndent()
        util.testPart2(input, "6")
    }

    @Test
    fun `part2 sample 7 has 5 squares`() {
        val input = """
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#
            """.trimIndent()
        util.testPart2(input, "5")
    }

    @Test
    fun `part2 sample 8 has 196 squares`() {
        val input = """
            #######
            #######
            #######
            #######
            #######
            #######
            #######
            """.trimIndent()
        util.testPart2(input, "196")
    }

    @Test
    @Ignore
    fun testPart2() {
        util.testPart2(inputForDay(3), "1929")
    }

}

