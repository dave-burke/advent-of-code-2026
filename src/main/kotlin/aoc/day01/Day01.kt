package aoc.day01

import aoc.Day

object Day01 : Day {

    override fun part1(input: String): String {
        return input.lines()
            .groupingBy { it }
            .eachCount()
            .asSequence()
            .sortedBy { -it.value }
            .take(3)
            .map { it.key }
            .map { it.toInt() }
            .reduce { a, b -> a * b }
            .toString()
    }

    override fun part2(input: String): String {
        return input.lines()
            .groupingBy { it }
            .eachCount()
            .asSequence()
            .sortedBy { it.value }
            .take(3)
            .map { it.key }
            .map { it.toInt() }
            .reduce { a, b -> a * b }
            .toString()
    }
}
