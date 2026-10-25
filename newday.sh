#!/usr/bin/env bash

set -e

if [[ $# == 0 ]]; then
	echo "Usage: newday.sh [daynum]"
	exit 1
fi

YEAR=2026
DAY="$1"
ZERO_DAY=$(printf %02d ${DAY})
SRC_DIR="src/main/kotlin/aoc/day${ZERO_DAY}"
mkdir -pv "${SRC_DIR}"

PUZZLE_DIR="src/main/resources/day${ZERO_DAY}"
PUZZLE_FILE="${PUZZLE_DIR}/puzzle.txt"
mkdir -pv "${PUZZLE_DIR}"

if [[ ! -r "${PUZZLE_FILE}" ]]; then
	curl "https://adventofcode.com/${YEAR}/day/${DAY}" | pandoc -f html -t markdown_github >"${PUZZLE_FILE}"
fi

DAY_SOURCE="${SRC_DIR}/Day${ZERO_DAY}.kt"

if [[ ! -r "${DAY_SOURCE}" ]]; then
	echo "package aoc.day${ZERO_DAY}

import aoc.Day

object Day${ZERO_DAY}: Day {

	override fun part1(input: List<String>): String {
	    TODO(\"Not started\")
	}

	override fun part2(input: List<String>): String {
	    TODO(\"Not unlocked\")
	}

}
" >"${DAY_SOURCE}"
fi

TEST_DIR="src/test/kotlin/aoc/day${ZERO_DAY}"
TEST_SOURCE="${TEST_DIR}/Day${ZERO_DAY}Test.kt"

mkdir -pv "${TEST_DIR}"

if [[ ! -r "${TEST_SOURCE}" ]]; then
	echo "package aoc.day${ZERO_DAY}

import aoc.AocTestUtil
import aoc.inputForDay
import kotlin.test.Test
import kotlin.test.Ignore
import kotlin.test.assertEquals

class Day${ZERO_DAY}Test {

	private val day = Day${ZERO_DAY}
	private val util: AocTestUtil = AocTestUtil(day)

	@Test
	fun testPart1_sample0() {
		util.testPart1(listOf(\"\"), \"\")
	}

	@Test
	@Ignore
	fun testPart1() {
		util.testPart1(inputForDay(${DAY}), \"TODO\")
	}

	@Test
	@Ignore
	fun testPart2_sample0() {
		util.testPart2(listOf(\"\"), \"TODO\")
	}

	@Test
	@Ignore
	fun testPart2() {
		util.testPart2(inputForDay(${DAY}), \"TODO\")
	}

}
" >"${TEST_SOURCE}"
fi

$EDITOR src/main/kotlin/aoc/App.kt
