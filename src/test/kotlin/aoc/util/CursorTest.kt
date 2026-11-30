package aoc.util

import kotlin.test.Test
import kotlin.test.assertEquals

class CursorTest {

    @Test
    fun testTurnLeft() {
        // given
        val cursor = Cursor(Grid("."), Point(0, 0), Direction.RIGHT)

        // when
        cursor.turnLeft()

        // then
        assertEquals(Direction.UP, cursor.facing)
    }

    @Test
    fun testTurnRight() {
        // given
        val cursor = Cursor(Grid("."), Point(0, 0), Direction.LEFT)

        // when
        cursor.turnRight()

        // then
        assertEquals(Direction.UP, cursor.facing)
    }

    @Test
    fun testTurnAround() {
        // given
        val cursor = Cursor(Grid("."), Point(0, 0), Direction.UP)

        // when
        cursor.turnAround()

        // then
        assertEquals(Direction.DOWN, cursor.facing)
    }

    @Test
    fun testStep() {
        // given
        val cursor = Cursor(Grid(".."), Point(0, 0), Direction.RIGHT)

        // when
        cursor.step()

        // then
        assertEquals(Point(0, 1), cursor.position)
    }

    @Test
    fun testPeek() {
        // given
        val cursor = Cursor(Grid(".+"), Point(0, 0), Direction.RIGHT)

        // when
        val result = cursor.peek()

        // then
        assertEquals('+', result)
    }
}
