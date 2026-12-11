package aoc.day05

import aoc.Day
import aoc.util.Counter

object Day05 : Day {

    // [*5] [oct] [7] [0->9] [bksp] [8] [1->9] [/3] [*6]

    fun parse(label: String): (Int) -> Int {
        check(label.isNotBlank()) { "label must not be blank" }
        val op = label.filterNot { it == '[' || it == ']' }
        if ("oct" == op) {
            return { it.toString(8).toInt() }
        }
        if ("bksp" == op) {
            return { it.toString().dropLast(1).ifEmpty { "0" }.toInt() }
        }
        if (op.startsWith('*')) {
            val param = op.drop(1).toInt()
            return { it * param }
        }
        if (op.startsWith('/')) {
            val param = op.drop(1).toInt()
            return { (it / param) }
        }
        if (op.contains("->")) {
            val first = op.takeWhile { it != '-' }
            val second = op.takeLastWhile { it != '>' }
            return { it.toString().replace(first, second).toInt() }
        }
        if (op.matches(Regex("[0-9]+"))) {
            return { if (it == 0) op.toInt() else (it.toString() + op).toInt() }
        }
        throw IllegalArgumentException("Could not parse $label")
    }

    override fun part1(input: String): String {
        val ops = input.split(" ").map(::parse)
        val counter = Counter(ops.indices.joinToString(""))
        val seq = counter.asSequence().map { it.toString(3) }.takeWhile { it.length <= 3 }
        val uniqueResults = mutableSetOf<Int>()
        for (combo in seq) {
            val result = combo.toCharArray().map { it.toString() }
                .map { Integer.parseInt(it) }
                .map { ops[it] }
                .fold(0) { acc, op -> op(acc) }
            uniqueResults.add(result)
        }
        return uniqueResults.sum().toString()
    }

    override fun part2(input: String): String {
        TODO("Not implemented")
    }

}

