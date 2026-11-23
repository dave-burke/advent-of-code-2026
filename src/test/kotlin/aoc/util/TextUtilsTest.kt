package aoc.util

import kotlin.test.Test
import kotlin.test.assertEquals

class TextUtilsTest {

    @Test
    fun testParagraphs() {
        // given
        val input = """one
        two
        three

        four
        five
        six
        """

        // when
        val paragraphs = input.splitParagraphs()

        // then
        assertEquals(2, paragraphs.size)
    }

}
