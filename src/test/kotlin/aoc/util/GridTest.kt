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

private val DEFAULT_GRID = Grid(DEFAULT_INPUT)

class GridTest {

    @Test
    fun testConstructor() {
        assertEquals(3, DEFAULT_GRID.rows.size)
        assertEquals(3, DEFAULT_GRID.rows[0].size)
    }

    @Test
    fun testInbounds() {
        assertTrue(DEFAULT_GRID.inBounds(Point(0, 0)))
        assertTrue(DEFAULT_GRID.inBounds(Point(2, 2)))
        assertFalse(DEFAULT_GRID.inBounds(Point(0, 3)))
        assertFalse(DEFAULT_GRID.inBounds(Point(3, 0)))
    }

    @Test
    fun testGet() {
        assertEquals('a', DEFAULT_GRID[Point(0, 1)])
        assertEquals('b', DEFAULT_GRID[Point(1, 0)])
        assertEquals('c', DEFAULT_GRID[Point(1, 2)])
        assertEquals('d', DEFAULT_GRID[Point(2, 1)])
        assertNull(DEFAULT_GRID[Point(10, 10)])
    }

    @Test
    fun testSet() {
        assertEquals('.', DEFAULT_GRID[Point(1, 1)])
        DEFAULT_GRID[Point(1, 1)] = '-'
        assertEquals('-', DEFAULT_GRID[Point(1, 1)])
    }

    @Test
    fun testRow() {
        assertEquals("b.c", DEFAULT_GRID.row(1).concatToString())
    }

    @Test
    fun testCol() {
        assertEquals("a.d", DEFAULT_GRID.col(1).concatToString())
    }

    @Test
    fun testPeek() {
        // when
        val point = Point(1, 1)

        // then
        assertEquals('a', DEFAULT_GRID.peek(point, Direction.UP))
        assertEquals('b', DEFAULT_GRID.peek(point, Direction.LEFT))
        assertEquals('c', DEFAULT_GRID.peek(point, Direction.RIGHT))
        assertEquals('d', DEFAULT_GRID.peek(point, Direction.DOWN))
    }

    @Test
    fun testFind() {
        assertEquals(Point(0, 1), DEFAULT_GRID.find('a'))
        assertEquals(Point(1, 0), DEFAULT_GRID.find('b'))
        assertEquals(Point(1, 2), DEFAULT_GRID.find('c'))
        assertEquals(Point(2, 1), DEFAULT_GRID.find('d'))
    }

    @Test
    fun testNeighbors4() {
        assertEquals("acdb", DEFAULT_GRID.neighbors4(Point(1, 1)).map(DEFAULT_GRID::get).joinToString(""))
    }

    @Test
    fun testNeighbors8() {
        assertEquals("a.c.d.b.", DEFAULT_GRID.neighbors8(Point(1, 1)).map(DEFAULT_GRID::get).joinToString(""))
    }

    @Test
    fun testRay() {
        // given
        val input = Grid(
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
        assertEquals("7890", rayString(input, Point(1, 0), Direction.RIGHT))
        assertEquals("8ch", rayString(input, Point(0, 2), Direction.DOWN))
        assertEquals("4321", rayString(input, Point(0, 4), Direction.LEFT))
        assertEquals("d94", rayString(input, Point(3, 3), Direction.UP))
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
    fun `ray works with inclusive and exclusive custom stop predicates`() {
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

        var cur = grid.find('S') ?: error("Cannot find start Point")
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
