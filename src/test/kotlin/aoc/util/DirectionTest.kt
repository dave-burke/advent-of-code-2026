package aoc.util

import kotlin.test.Test
import kotlin.test.assertEquals

class DirectionTest {

    @Test
    fun testFromChar() {
        assertEquals(Direction.UP, Direction.fromChar('^'))
        assertEquals(Direction.UP, Direction.fromChar('U'))
        assertEquals(Direction.UP, Direction.fromChar('N'))

        assertEquals(Direction.RIGHT, Direction.fromChar('>'))
        assertEquals(Direction.RIGHT, Direction.fromChar('R'))
        assertEquals(Direction.RIGHT, Direction.fromChar('E'))

        assertEquals(Direction.DOWN, Direction.fromChar('V'))
        assertEquals(Direction.DOWN, Direction.fromChar('D'))
        assertEquals(Direction.DOWN, Direction.fromChar('S'))

        assertEquals(Direction.LEFT, Direction.fromChar('<'))
        assertEquals(Direction.LEFT, Direction.fromChar('L'))
        assertEquals(Direction.LEFT, Direction.fromChar('W'))
    }

    @Test
    fun testTurnClockwise() {
        assertEquals(Direction.RIGHT, Direction.UP.turnClockwise())
        assertEquals(Direction.DOWN, Direction.RIGHT.turnClockwise())
        assertEquals(Direction.LEFT, Direction.DOWN.turnClockwise())
        assertEquals(Direction.UP, Direction.LEFT.turnClockwise())
    }

    @Test
    fun testTurnCounterClockwise() {
        assertEquals(Direction.LEFT, Direction.UP.turnCounterClockwise())
        assertEquals(Direction.DOWN, Direction.LEFT.turnCounterClockwise())
        assertEquals(Direction.RIGHT, Direction.DOWN.turnCounterClockwise())
        assertEquals(Direction.UP, Direction.RIGHT.turnCounterClockwise())
    }

    @Test
    fun testReverse() {
        assertEquals(Direction.DOWN, Direction.UP.reverse())
        assertEquals(Direction.UP, Direction.DOWN.reverse())
        assertEquals(Direction.RIGHT, Direction.LEFT.reverse())
        assertEquals(Direction.LEFT, Direction.RIGHT.reverse())
    }
}
