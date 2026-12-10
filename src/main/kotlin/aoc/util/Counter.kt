package aoc.util

import kotlin.math.max

fun Counter(digits: String, initialValue: String = digits.first().toString()): Counter =
    Counter(digits.toCharArray(), initialValue.toCharArray())

class Counter(val digits: CharArray, initialValue: CharArray = charArrayOf(digits.first())) {

    init {
        check(digits.size > 1) { "Must have more than one digit" }
    }

    val indices = initialValue.map { digits.indexOf(it) }.toIntArray()

    private fun valueToIndices(value: CharArray) = value.map { digits.indexOf(it) }

    private fun indicesToValue(indices: IntArray) = indices.map { digits[it] }.toCharArray()

    val value get() = indicesToValue(indices)

    operator fun plus(other: Counter): Counter {
        check(other.digits.contentEquals(this.digits)) { "Cannot add Counters with different digits" }

        val top = this.indices.reversed()
        val bottom = other.indices.reversed()

        val len = max(this.indices.size, other.indices.size)
        var carry = 0
        val result = IntArray(len + 1)
        for (i in 0..len) {
            val topValue = top.getOrElse(i) { 0 }
            val bottomValue = bottom.getOrElse(i) { 0 }

            var colResult = topValue + bottomValue + carry
            carry = 0
            if (colResult >= digits.size) {
                colResult -= digits.size
                carry = 1
            }
            result[i] = colResult
        }
        val reversed = result.reversedArray()
            .dropWhile { it == 0 }
            .toIntArray()
        val values = indicesToValue(reversed)
        return Counter(digits, values)
    }

    operator fun inc(): Counter = plus(Counter(digits, charArrayOf(digits[1])))

    fun asSequence(): Sequence<Counter> = generateSequence(this) { it.inc() }

    override fun toString() = indicesToValue(indices).joinToString("")

    fun toString(length: Int, padChar: Char = digits.first()) = toString().padStart(length, padChar)

}
