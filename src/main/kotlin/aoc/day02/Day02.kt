package aoc.day02

import aoc.Day

object Day02 : Day {

    val charMap = mapOf(
        'r' to 0,
        'o' to 1,
        'y' to 2,
        'g' to 3,
        'b' to 4,
        'v' to 5,
    )

    override fun part1(input: String): String {
        var pos = 0
        var total = 0
        for (c in input.toCharArray()) {
            val dest = charMap.getValue(c)
            val dist = if (dest <= pos) (dest + 6) - pos else dest - pos
            total += dist
            pos = dest
        }
        return total.toString()
    }

    override fun part2(input: String): String {
        val order = "rvbgyo".toCharArray()
        val sorted = input.toCharArray()
            .sortedWith { pos, dest ->
                order.indexOf(pos) - order.indexOf(dest)
            }
            .joinToString("")
        println(sorted)
        return part1(sorted)
    }

}

