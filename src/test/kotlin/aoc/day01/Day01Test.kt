package aoc.day01

import aoc.AocTestUtil
import aoc.util.inputForDay
import kotlin.test.Ignore
import kotlin.test.Test

class Day01Test {

    private val day = Day01
    private val util: AocTestUtil = AocTestUtil(day)

    @Test
    fun testPart1_sample0() {
        util.testPart1(
            """
            57
            57
            55
            57
            76
            78
            57
            45
            43
            78
            43
            76
            43
            78
            57
            45
            57
            76
            43
            43
            76
            """.trimIndent(), "186276"
        )
    }

    @Test
    @Ignore
    fun testPart1() {
        util.testPart1(inputForDay(1), "52416072")
    }

    @Test
    fun testPart2_sample0() {
        util.testPart2(
            """
            57
            57
            55
            57
            76
            78
            57
            45
            43
            78
            43
            76
            43
            78
            57
            45
            57
            76
            43
            43
            76
            """.trimIndent(), "193050"
        )
    }

    @Test
    @Ignore
    fun testPart2() {
        util.testPart2(inputForDay(1), "21901376")
    }
}
