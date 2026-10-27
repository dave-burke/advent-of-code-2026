package aoc.util

fun String.splitLines(): List<String> {
	return this.trim().split(Regex("\r?\n"))
}

fun String.splitParagraphs(): List<String> {
	return this.trim().split(Regex("\r?\n\r?\n"))
}

