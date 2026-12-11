package aoc.day07

import aoc.AocTestUtil
import aoc.util.inputForDay
import kotlin.test.Test
import kotlin.test.Ignore
import kotlin.test.assertEquals

class Day07Test {

    private val day = Day07
    private val util: AocTestUtil = AocTestUtil(day)

    @Test
    fun testPart1_sample0() {
        util.testPart1(
            """
            A is at 10606,13707
            B is +17,-161 from A
            C is -91,+60 from D
            E is at 10379,13888
            G is +0,-0 from H
            SHOVEL is between F and C
            F is at 9960,13817
            D is between E and B
            """.trimIndent(), "10185,13797"
        )
    }

    @Test
    fun testPart1() {
        util.testPart1(inputForDay(7), "10353,11370")
    }

    @Test
    @Ignore
    fun testPart2_sample0() {
        util.testPart2("", "TODO")
    }

    @Test
    @Ignore
    fun testPart2() {
        util.testPart2(inputForDay(7), "TODO")
    }

}

