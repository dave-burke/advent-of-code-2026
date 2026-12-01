package aoc.day01

import aoc.Day

object Day01 : Day {

    override fun part1(input: String): String {
        return input.lines()
            .map { it.toInt() }
            .groupingBy { it }
            .eachCount()
            .asSequence()
            .sortedByDescending { it.value }
            .take(3)
            .map { it.key }
            .reduce { a, b -> a * b }
            .toString()
    }

    override fun part2(input: String): String {
        return input.lines()
            .map { it.toInt() }
            .groupingBy { it }
            .eachCount()
            .asSequence()
            .sortedBy { it.value }
            .take(3)
            .map { it.key }
            .reduce { a, b -> a * b }
            .toString()
    }
}
