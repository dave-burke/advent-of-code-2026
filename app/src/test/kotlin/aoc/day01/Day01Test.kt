package aoc.day01

import aoc.AocTestUtil
import aoc.inputForDay
import kotlin.test.Ignore
import kotlin.test.Test

class Day01Test {

    private val day = Day01
    private val util: AocTestUtil = AocTestUtil(day)

    @Test
    fun testPart1_sample0() {
        util.testPart1(listOf(""), "done")
    }

    @Test
    @Ignore
    fun testPart1() {
        util.testPart1(inputForDay(1), "TODO")
    }

    @Test
    @Ignore
    fun testPart2_sample0() {
        util.testPart2(listOf(""), "TODO")
    }

    @Test
    @Ignore
    fun testPart2() {
        util.testPart2(inputForDay(1), "TODO")
    }
}
