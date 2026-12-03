package aoc.day02

import aoc.Day

object Day02 : Day {

    private val charMap = "roygbv".withIndex().associate { (index, value) -> value to index }

    override fun part1(input: String): String {
        var pos = 0
        var total = 0
        for (c in input.toCharArray()) {
            val dest = charMap.getValue(c)
            val dist = if (dest <= pos) (dest + charMap.size) - pos else dest - pos
            total += dist
            pos = dest
        }
        return total.toString()
    }

    override fun part2(input: String): String {
        val order = "rvbgyo".toCharArray()
        val sorted = input.toCharArray()
            .sortedBy { order.indexOf(it) }
            .joinToString("")
        return part1(sorted)
    }

}

