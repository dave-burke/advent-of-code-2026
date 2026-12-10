package aoc.util

import kotlin.test.Test
import kotlin.test.assertEquals
import aoc.util.Counter
import kotlin.test.assertContentEquals

class CounterTest {

    @Test
    fun `init with first value (zero)`() {
        // given
        val counter = Counter("ab")

        // then
        assertEquals("a", counter.toString())
    }

    @Test
    fun testInc() {
        // given
        var counter = Counter("01")

        // then
        assertEquals("1", (++counter).toString())
    }

    @Test
    fun testCarry() {
        // given
        val one = Counter("01", "1")

        // then
        assertEquals("10", (one + one).toString())
    }

    @Test
    fun testCount() {
        // given
        val counter = Counter("0123456789")

        // when
        val result = counter.asSequence().map { it.toString() }.take(12).toList()

        // then
        assertContentEquals(listOf("0", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11"), result)
    }

    @Test
    fun testCombinations() {
        // given
        val counter = Counter("abc")

        // when
        val result = counter.asSequence()
            .takeWhile { it.value.size <= 3 }
            .toList()

        // then
        assertEquals(3 * 3 * 3, result.size)
    }
}
