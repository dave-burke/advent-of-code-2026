package aoc.day04

import aoc.AocTestUtil
import aoc.util.inputForDay
import org.junit.jupiter.api.assertAll
import kotlin.test.Test
import kotlin.test.Ignore
import kotlin.test.assertEquals

class Day04Test {

    private val day = Day04
    private val util: AocTestUtil = AocTestUtil(day)

    @Test
    fun testIsValidPattern() {
        assertAll(
            { day.isValidPattern("rgbrgbrgbr", "rgb") },
            { day.isValidPattern("?rv", "vr") },
            { day.isValidPattern("o??v???y", "ovyvo") },
            { day.isValidPattern("??bg?v??", "bvbg") },
            { day.isValidPattern("??b?????", "b") },
            { day.isValidPattern("???", "r") },
        )
    }

    @Test
    fun testPart1_samples() {
        assertAll(
            { util.testPart1("rgbrgbrgbr", "3") },
            { util.testPart1("?rv", "2") },
            { util.testPart1("o??v???y", "5") },
            { util.testPart1("??bg?v??", "4") },
            { util.testPart1("??b?????", "1") },
            { util.testPart1("???", "1") },
        )
    }

    @Test
    @Ignore
    fun testPart1() {
        util.testPart1(inputForDay(4), "8132")
    }

    @Test
    @Ignore
    fun testPart2_sample0() {
        util.testPart2("", "TODO")
    }

    @Test
    @Ignore
    fun testPart2() {
        util.testPart2(inputForDay(4), "TODO")
    }

}

