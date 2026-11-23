package aoc.util

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

private const val DEFAULT_INPUT = """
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
		assertEquals('a', grid[Point(0, 1)])
		assertEquals('b', grid[Point(1, 0)])
		assertEquals('c', grid[Point(1, 2)])
		assertEquals('d', grid[Point(2, 1)])
		assertNull(grid[Point(10, 10)])
	}

	@Test
	fun testSet() {
		// when
		val grid = Grid(DEFAULT_INPUT)

		// then
		assertEquals('.', grid[Point(1, 1)])
		grid[Point(1, 1)] = '-'
		assertEquals('-', grid[Point(1, 1)])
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
	fun testPeek() {
		// when
		val grid = Grid(DEFAULT_INPUT)
		val point = Point(1, 1)

		// then
		assertEquals('a', grid.peek(point, Direction.UP))
		assertEquals('b', grid.peek(point, Direction.LEFT))
		assertEquals('c', grid.peek(point, Direction.RIGHT))
		assertEquals('d', grid.peek(point, Direction.DOWN))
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
				.map { grid[it] }
				.joinToString("")
		}

		// then
		assertEquals("7890", rayString(grid, Point(1, 0), Direction.RIGHT))
		assertEquals("8ch", rayString(grid, Point(0, 2), Direction.DOWN))
		assertEquals("4321", rayString(grid, Point(0, 4), Direction.LEFT))
		assertEquals("d94", rayString(grid, Point(3, 3), Direction.UP))
	}

	@Test
	fun `exclusive ray is empty when the first step is already a stop point`() {
		// given
		val grid = Grid(
			"""
			abc
			def
			""".trimIndent()
		)
		val onTopEdge = Point(0, 1)

		// when
		val result = grid.ray(onTopEdge, Direction.UP)

		// then
		assertEquals(emptyList(), result)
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
		val searchDown = { p: Point -> !grid.inBounds(p) || grid[p] == '0' }
		val searchLeft = { p: Point -> !grid.inBounds(p) || grid.peek(p, Direction.DOWN) == '.' }

		var cur = grid.find('S') ?: throw IllegalStateException("Cannot find start Point")
		assertEquals(Point(0, 6), cur)

		// when/then
		cur = grid.ray(cur, Direction.DOWN, includeLast = false, searchDown).last()
		assertEquals(Point(1, 6), cur)
		cur = grid.ray(cur, Direction.LEFT, includeLast = true, searchLeft).last()
		assertEquals(Point(1, 5), cur)
		cur = grid.ray(cur, Direction.DOWN, includeLast = false, searchDown).last()
		assertEquals(Point(4, 5), cur)
		cur = grid.ray(cur, Direction.LEFT, includeLast = true, searchLeft).last()
		assertEquals(Point(4, 2), cur)
		cur = grid.ray(cur, Direction.DOWN, includeLast = false, searchDown).last()
		assertEquals(Point(6, 2), cur)
		cur = grid.ray(cur, Direction.LEFT, includeLast = true, searchLeft).last()
		assertEquals(Point(6, 1), cur)
		cur = grid.ray(cur, Direction.DOWN, includeLast = false, searchDown).last()
		assertEquals(Point(9, 1), cur)
	}
}
