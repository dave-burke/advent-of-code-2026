package aoc.util

val PARAGRAPH_SPLIT = Regex("\r?\n\r?\n")

fun String.splitParagraphs(): List<String> {
    return this.trim('\r', '\n').split(PARAGRAPH_SPLIT)
}

