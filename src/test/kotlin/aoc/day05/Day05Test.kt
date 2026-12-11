package aoc.day05

import aoc.AocTestUtil
import aoc.util.inputForDay
import kotlin.test.Test
import kotlin.test.Ignore
import kotlin.test.assertEquals

class Day05Test {

    private val day = Day05
    private val util: AocTestUtil = AocTestUtil(day)

    @Test
    fun `(3) appends 3`() {
        // given
        val label = "[3]"
        val input = 12

        // when
        val result = day.parse(label)(input)

        // then
        assertEquals(123, result)
    }

    @Test
    fun `(3) replaces zero`() {
        // given
        val label = "[3]"
        val input = 0

        // when
        val result = day.parse(label)(input)

        // then
        assertEquals(3, result)
    }

    @Test
    fun `(star11) multiplies by eleven`() {
        // given
        val label = "[*11]"
        val input = 123

        // when
        val result = day.parse(label)(input)

        // then
        assertEquals(1353, result)
    }

    @Test
    fun `(slash7) divides by 7`() {
        // given
        val label = "[/7]"

        // when
        val button = day.parse(label)

        // then
        assertEquals(16, button(118))
        assertEquals(2, button(16))
    }

    @Test
    fun `(AtoB) replaces A with B`() {
        // given
        val label = "[1->8]"
        val input = 101

        // when
        val result = day.parse(label)(input)

        // then
        assertEquals(808, result)
    }

    @Test
    fun `(oct) converts to oct`() {
        // given
        val label = "[oct]"
        val input = 123

        // when
        val result = day.parse(label)(input)

        // then
        assertEquals(173, result)
    }

    @Test
    fun `(bksp) deletes last char`() {
        // given
        val label = "[bksp]"
        val input = 123

        // when
        val result = day.parse(label)(input)

        // then
        assertEquals(12, result)
    }

    @Test
    fun `(bksp) leaves zero if empty`() {
        // given
        val label = "[bksp]"
        val input = 5

        // when
        val result = day.parse(label)(input)

        // then
        assertEquals(0, result)
    }

    @Test
    fun testPart1_sample0() {
        util.testPart1("[9] [*9] [/2] [1->9] [oct] [bksp]", "4268")
    }

    @Test
    @Ignore
    fun testPart1() {
        util.testPart1(inputForDay(5), "26902")
    }

    @Test
    @Ignore
    fun testPart2_sample0() {
        util.testPart2("[9] [*9] [/2] [1->9] [oct] [bksp]", "35332647")
    }

    @Test
    @Ignore
    fun testPart2() {
        util.testPart2(inputForDay(5), "TODO")
    }

}

