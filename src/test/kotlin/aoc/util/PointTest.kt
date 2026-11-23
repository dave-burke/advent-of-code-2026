package aoc.util

import kotlin.test.Test
import kotlin.test.assertEquals

class PointTest {

    @Test
    fun testPlus() {
        // given
        val p = Point(0, 0)

        // when
        val result = p + Point(1, 2)

        // then
        assertEquals(Point(1, 2), result)
    }

    @Test
    fun testMinus() {
        // given
        val p = Point(1, 2)

        // when
        val result = p - Point(1, 2)

        // then
        assertEquals(Point(0, 0), result)
    }

    @Test
    fun testTimes() {
        // given
        val p = Point(1, 2)

        // when
        val result = p * 2

        // then
        assertEquals(Point(2, 4), result)
    }

    @Test
    fun testUnaryMinus() {
        // given
        val p = Point(1, 2)

        // when
        val result = -p

        // then
        assertEquals(Point(-1, -2), result)
    }

    @Test
    fun testManhattanDistance() {
        // given
        val p1 = Point(0, 0)
        val p2 = Point(3, 5)

        // when
        val result = p1.manhattanDistance(p2)

        // then
        assertEquals(8, result)
    }

    @Test
    fun testGo() {
        // given
        val p = Point(0, 0)

        // then
        assertEquals(Point(-1, 0), p.go(Direction.UP))
        assertEquals(Point(0, -1), p.go(Direction.LEFT))
        assertEquals(Point(1, 0), p.go(Direction.DOWN))
        assertEquals(Point(0, 1), p.go(Direction.RIGHT))
    }

}
