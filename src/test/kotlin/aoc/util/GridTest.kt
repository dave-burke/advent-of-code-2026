package aoc.util

import aoc.util.*
import kotlin.test.Ignore
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

const val DEFAULT_INPUT = """
	.a.
	b.c
	.d.
	""".trimIndent()

class GridTest {

	@Test
	fun testConstructor() {
		// when
		val grid = Grid(DEFAULT_INPUT)

		// then
		assertEquals(3, grid.rows.size)
		assertEquals(3, grid.rows[0].size)
	}

	@Test
	fun testInbounds() {
		// when
		val grid = Grid(DEFAULT_INPUT)

		// then
		assertTrue(grid.inBounds(Point(0, 0)))
		assertTrue(grid.inBounds(Point(2, 2)))
		assertFalse(grid.inBounds(Point(0, 3)))
		assertFalse(grid.inBounds(Point(3, 0)))
	}

	@Test
	fun testGet() {
		// when
		val grid = Grid(DEFAULT_INPUT)

		// then
		assertEquals('a', grid.get(Point(0, 1)))
		assertEquals('b', grid.get(Point(1, 0)))
		assertEquals('c', grid.get(Point(1, 2)))
		assertEquals('d', grid.get(Point(2, 1)))
		assertNull(grid.get(Point(10, 10)))
	}

	@Test
	fun testSet() {
		// when
		val grid = Grid(DEFAULT_INPUT)

		// then
		assertEquals('.', grid.get(Point(1, 1)))
		grid.set(Point(1, 1), '-')
		assertEquals('-', grid.get(Point(1, 1)))
	}

	@Test
	fun testRow() {
		// when
		val grid = Grid(DEFAULT_INPUT)

		// then
		assertEquals("b.c", grid.row(1).joinToString(""))
	}

	@Test
	fun testCol() {
		// when
		val grid = Grid(DEFAULT_INPUT)

		// then
		assertEquals("a.d", grid.col(1).joinToString(""))
	}

	@Test
	fun testPeak() {
		// when
		val grid = Grid(DEFAULT_INPUT)
		val point = Point(1, 1)

		// then
		assertEquals('a', grid.peak(point, Direction.NORTH))
		assertEquals('b', grid.peak(point, Direction.WEST))
		assertEquals('c', grid.peak(point, Direction.EAST))
		assertEquals('d', grid.peak(point, Direction.SOUTH))
	}

	@Test
	fun testFind() {
		// when
		val grid = Grid(DEFAULT_INPUT)

		// then
		assertEquals(Point(0, 1), grid.find('a'))
		assertEquals(Point(1, 0), grid.find('b'))
		assertEquals(Point(1, 2), grid.find('c'))
		assertEquals(Point(2, 1), grid.find('d'))
	}

	@Test
	fun testNeighbors4() {
		// when
		val grid = Grid(DEFAULT_INPUT)

		// then
		assertEquals("acdb", grid.neighbors4(Point(1, 1)).map(grid::get).joinToString(""))
	}

	@Test
	fun testNeighbors8() {
		// when
		val grid = Grid(DEFAULT_INPUT)

		// then
		assertEquals("a.c.d.b.", grid.neighbors8(Point(1, 1)).map(grid::get).joinToString(""))
	}

	@Test
	fun testRay() {
		// given
		val grid = Grid(
			"""
			12345
			67890
			abcde
			fghij
			""".trimIndent()
		)
		val rayString = { grid: Grid, point: Point, dir: Direction ->
			grid
				.ray(point, dir)
				.map { grid.get(it) }
				.joinToString("")
		}

		// then
		assertEquals("7890", rayString(grid, Point(1, 0), Direction.EAST))
		assertEquals("8ch", rayString(grid, Point(0, 2), Direction.SOUTH))
		assertEquals("4321", rayString(grid, Point(0, 4), Direction.WEST))
		assertEquals("d94", rayString(grid, Point(3, 3), Direction.NORTH))
	}

	@Test
	fun testRayCustomStop() {
		// given
		val grid = Grid(
			"""
			......S...
			..........
			......0...
			..........
			..........
			...000....
			..........
			..0.......
			..........
			..........
			""".trimIndent()
		)
		val searchDown = { p: Point -> !grid.inBounds(p) || grid.get(p) == '0' }
		val searchLeft = { p: Point -> !grid.inBounds(p) || grid.peak(p, Direction.SOUTH) == '.' }

		var cur = grid.find('S') ?: throw IllegalStateException("Cannot find start Point")
		assertEquals(Point(0, 6), cur)

		// when/then
		cur = grid.ray(cur, Direction.SOUTH, searchDown).last()
		assertEquals(Point(1, 6), cur)
		cur = grid.ray(cur, Direction.WEST, searchLeft, true).last()
		assertEquals(Point(1, 5), cur)
		cur = grid.ray(cur, Direction.SOUTH, searchDown).last()
		assertEquals(Point(4, 5), cur)
		cur = grid.ray(cur, Direction.WEST, searchLeft, true).last()
		assertEquals(Point(4, 2), cur)
		cur = grid.ray(cur, Direction.SOUTH, searchDown).last()
		assertEquals(Point(6, 2), cur)
		cur = grid.ray(cur, Direction.WEST, searchLeft, true).last()
		assertEquals(Point(6, 1), cur)
		cur = grid.ray(cur, Direction.SOUTH, searchDown).last()
		assertEquals(Point(9, 1), cur)
	}
}
