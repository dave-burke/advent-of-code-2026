package aoc.day08

import aoc.AocTestUtil
import aoc.util.inputForDay
import kotlin.test.Test
import kotlin.test.Ignore
import kotlin.test.assertEquals

class Day08Test {

    private val day = Day08
    private val util: AocTestUtil = AocTestUtil(day)

    @Test
    fun testPart1_sample0() {
        util.testPart1(
            """
            Seed: abcde
            Password start: 60
            Password length: 8
            """.trimIndent(), "dceacbed"
        )
    }

    @Test
    @Ignore
    fun testPart1() {
        util.testPart1(inputForDay(8), "shjgrcqwhjqcshqc")
    }

    @Test
    fun testPart2_sample0() {
        util.testPart2(
            """
            Seed: abcde
            Password start: 60
            Password length: 8
            """.trimIndent(), "edebcaac"
        )
    }

    @Test
    @Ignore
    fun testPart2() {
        util.testPart2(inputForDay(8), "TODO")
    }

}

