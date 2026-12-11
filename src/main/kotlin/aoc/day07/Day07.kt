package aoc.day07

import aoc.Day
import aoc.util.Point
import kotlin.math.abs
import kotlin.math.min

object Day07 : Day {

    private sealed interface Fact {
        val subject: String
    }

    private sealed interface FactParser {
        fun parseOrNull(line: String): Fact?
    }

    /*
     * A is at X,Y
     */
    private data class AtFact(override val subject: String, val coordinates: Point) : Fact {
        override fun toString() = "$subject is at $coordinates"
    }

    private object AtFactParser : FactParser {
        val regex = Regex("""([A-Z]+) is at (\d+),(\d+)""")
        override fun parseOrNull(line: String): AtFact? {
            val matchResult = regex.matchEntire(line) ?: return null
            val [subject, x, y] = matchResult.destructured
            return AtFact(subject, Point(x.toInt(), y.toInt()))
        }

    }

    /*
     * A is X,Y from B
     */
    private data class FromFact(override val subject: String, val distance: Point, val reference: String) : Fact {
        override fun toString() = "$subject is $distance from $reference"
    }

    private object FromFactParser : FactParser {
        val regex = Regex("""([A-Z]+) is ([+-])(\d+),([+-])(\d+) from ([A-Z]+)""")
        override fun parseOrNull(line: String): FromFact? {
            val matchResult = regex.matchEntire(line) ?: return null
            val [subject, xSign, x, ySign, y, reference] = matchResult.destructured
            return FromFact(
                subject,
                Point(
                    if (xSign == "-") -(x.toInt()) else x.toInt(),
                    if (ySign == "-") -(y.toInt()) else y.toInt()
                ),
                reference
            )
        }
    }

    /*
     * A is between B and C
     */
    private data class BetweenFact(override val subject: String, val referenceOne: String, val referenceTwo: String) :
        Fact {
        override fun toString() = "$subject is between $referenceOne and $referenceTwo"
    }

    private object BetweenFactParser : FactParser {
        val regex = Regex("""([A-Z]+) is between ([A-Z]+) and ([A-Z]+)""")
        override fun parseOrNull(line: String): BetweenFact? {
            val matchResult = regex.matchEntire(line) ?: return null
            val [subject, referenceOne, referenceTwo] = matchResult.destructured
            return BetweenFact(subject, referenceOne, referenceTwo)
        }
    }

    private val parsers = listOf(AtFactParser, FromFactParser, BetweenFactParser)

    private fun factPreference(fact: Fact): Int = when (fact) {
        is AtFact -> 2
        is FromFact -> 1
        is BetweenFact -> 0
    }

    private fun valBetween(a: Int, b: Int) = min(a, b) + (abs(a - b) / 2)

    private fun pointBetween(a: Point, b: Point): Point {
        val row = valBetween(a.row, b.row)
        val col = valBetween(a.col, b.col)
        return Point(row, col)
    }

    private fun search(destination: String, facts: Map<String, List<Fact>>): Point? {
        //println("Searching for $destination")
        val relevantFacts = facts[destination] ?: return null

        return relevantFacts.firstNotNullOf { fact ->
            //println("\t$fact")
            val result = when (fact) {
                is AtFact -> fact.coordinates
                is BetweenFact -> {
                    val refOne = search(fact.referenceOne, facts)
                        ?: throw IllegalStateException("Could nto find ${fact.referenceOne}")
                    val refTwo = search(fact.referenceTwo, facts)
                        ?: throw IllegalStateException("Could nto find ${fact.referenceTwo}")
                    pointBetween(refOne, refTwo)
                }

                is FromFact -> search(fact.reference, facts)?.plus(fact.distance)
            }
            //println("$destination is at $result")
            result
        }
    }

    override fun part1(input: String): String {
        val factsByLocation = input.lines()
            .map { line -> parsers.firstNotNullOf { parser -> parser.parseOrNull(line) } }
            .groupBy { fact -> fact.subject }

        val (row, col) = search("SHOVEL", factsByLocation) ?: throw IllegalStateException("Failed to find shovel")
        return "${row},${col}"
    }

    override fun part2(input: String): String {
        TODO("Not unlocked")
    }

}

