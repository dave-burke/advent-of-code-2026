package aoc.day04

import aoc.Day
import aoc.util.Counter

object Day04 : Day {

    private fun getDistinctChars(barcode: String): Set<Char> {
        return barcode.filter { it != '?' }.toSet()
    }

    fun isValidPattern(barcode: String, pattern: String): Boolean {
        for ([i] in pattern.withIndex()) {
            for (j in i..<barcode.length step pattern.length) {
                if (barcode[j] != '?' && barcode[j] != pattern[i]) return false
            }
        }
        return true
    }

    private fun findPattern(barcode: String): String {
        val validChars = getDistinctChars(barcode)
        if (validChars.size < 2) return "r"
        val counter = Counter(validChars.toCharArray())
        for (len in 1..barcode.length) {
            val result =
                counter.asSequence()
                    .takeWhile { it.value.size <= len }
                    .map { it.toString(len) }
                    .find { isValidPattern(barcode, it) }
            if (result != null) {
                return result
            }
        }
        throw IllegalStateException("Failed to find pattern for $barcode")
    }

    override fun part1(input: String): String {
        return input.lines().sumOf { findPattern(it).length }.toString()
    }

    override fun part2(input: String): String {
        TODO("Not unlocked")
    }

}

