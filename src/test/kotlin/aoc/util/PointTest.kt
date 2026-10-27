package aoc.util

import aoc.util.*
import kotlin.test.Ignore
import kotlin.test.Test
import kotlin.test.assertEquals

class PointTest {

	@Test
	fun testAdd() {
		// given
		val p = Point(0, 0)

		// when
		val result = p.add(1, 2)

		// then
		assertEquals(Point(1, 2), result)
	}

	@Test
	fun testSubtract() {
		// given
		val p = Point(1, 2)

		// when
		val result = p.subtract(1, 2)

		// then
		assertEquals(Point(0, 0), result)
	}

	@Test
	fun testScale() {
		// given
		val p = Point(1, 2)

		// when
		val result = p.scale(2)

		// then
		assertEquals(Point(2, 4), result)
	}

	@Test
	fun testNegate() {
		// given
		val p = Point(1, 2)

		// when
		val result = p.negate()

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
		assertEquals(Point(-1, 0), p.go(Direction.NORTH))
		assertEquals(Point(0, 1), p.go(Direction.WEST))
		assertEquals(Point(1, 0), p.go(Direction.SOUTH))
		assertEquals(Point(0, -1), p.go(Direction.EAST))
	}

}
