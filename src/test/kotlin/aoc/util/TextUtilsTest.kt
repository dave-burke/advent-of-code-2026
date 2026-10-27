package aoc.util

import aoc.util.*
import kotlin.test.Ignore
import kotlin.test.Test
import kotlin.test.assertEquals

class TextUtilsTest {

	@Test
	fun testLines() {
		// given
		val input = """one
		two
		three
		"""

		// when
		val lines = input.splitLines()

		// then
		assertEquals(3, lines.size)
	}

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
