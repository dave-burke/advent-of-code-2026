package aoc.day08

import aoc.Day

object Day08 : Day {

    override fun part1(input: String): String {
        val lines = input.lines()
        val seed = lines[0].substring(lines[0].indexOf(": ") + 2)
        val start = lines[1].substring(lines[1].indexOf(": ") + 2).toInt()
        val len = lines[2].substring(lines[2].indexOf(": ") + 2).toInt()
        var extended = seed
        var i = 0
        while (extended.length < start + len) {
            val startIndex = i
            val endIndex = i + i + 1
            val next = extended.substring(startIndex, endIndex)
            extended += next.reversed()
            i++
        }
        return extended.substring(start - 1, start + len - 1)
    }

    override fun part2(input: String): String {
        TODO("Not unlocked")
    }

}

