package aoc.day02

import aoc.AocTestUtil
import aoc.util.inputForDay
import kotlin.test.Test
import kotlin.test.Ignore
import kotlin.test.assertEquals

class Day02Test {

    private val day = Day02
    private val util: AocTestUtil = AocTestUtil(day)

    @Test
    fun testPart1_sample0() {
        util.testPart1("obbvb", "16")
        util.testPart1("roygbv", "11")
        util.testPart1("vbgyor", "30")
        util.testPart1("vvvvvv", "35")
    }

    @Test
    @Ignore
    fun testPart1() {
        util.testPart1(inputForDay(2), "3527")
    }

    @Test
    fun testPart2_sample0() {
        util.testPart2("rybryb", "32")
        util.testPart2("vrvbvg", "33")
        util.testPart2("groovyyoyo", "55")
        util.testPart2("roygbvroygbvroygbv", "103")
    }

    @Test
    @Ignore
    fun testPart2() {
        util.testPart2(inputForDay(2), "5851")
    }

}

