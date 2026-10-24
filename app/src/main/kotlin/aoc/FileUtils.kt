package aoc

import java.io.IOException
import java.io.UncheckedIOException
import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse
import java.net.http.HttpResponse.BodyHandlers
import java.nio.charset.StandardCharsets
import java.nio.file.Files
import java.nio.file.OpenOption
import java.nio.file.Path
import java.nio.file.Paths
import java.time.Duration
import kotlin.io.path.Path
import kotlin.io.path.absolutePathString
import kotlin.io.path.createDirectories
import kotlin.io.path.exists
import kotlin.streams.toList

const val YEAR = 2025
const val BASE_URI = "https://adventofcode.com"
const val COOKIE_FILE_NAME = "cookie.txt"
val RESOURCES_PATH: Path = Path.of("src/main/resources/")
const val INPUT_FILE_NAME = "input.txt"

fun inputForDay(day: Int): String {
	return readInputFile(day) ?: downloadInputAndSave(day)
}

private fun padded(day: Int): String {
	return day.toString().padStart(2, '0')
}

private fun readInputFile(day: Int): String? {
	val fileName = "day${padded(day)}/$INPUT_FILE_NAME"
	return ClassLoader.getSystemResourceAsStream(fileName)
		?.bufferedReader()
		?.readLines()
		?.joinToString()
}

private fun downloadInputAndSave(day: Int): String {
	if (!RESOURCES_PATH.exists()) throw IllegalStateException("No directory at $RESOURCES_PATH")

	val uri = URI.create("$BASE_URI/$YEAR/day/$day/input")
	val client = HttpClient.newBuilder().build()
	val response = client.send(buildRequest(uri), BodyHandlers.ofString(StandardCharsets.UTF_8))
	val body = response.body().toString()
	if (response.statusCode() != 200) {
		throw IOException("Download of input for day $day failed: ${response.statusCode()}")
	}
	val dayPath = RESOURCES_PATH.resolve("day${padded(day)}")
	dayPath.createDirectories()
	Files.writeString(dayPath.resolve(INPUT_FILE_NAME), body, StandardCharsets.UTF_8)
	return body
}

private fun buildRequest(uri: URI): HttpRequest {
	val cookie = readCookieFile()
	return HttpRequest.newBuilder(uri)
		.header("Cookie", cookie)
		.GET()
		.build()
}

private fun readCookieFile(): String {
	val cookie = ClassLoader.getSystemResourceAsStream(COOKIE_FILE_NAME)
		?.bufferedReader()
		?.readLine() ?: throw IllegalStateException("No cookie.txt file found on classpath (src/main/resources)")

	if (cookie.matches(Regex("session=[a-f0-9]*"))) {
		return cookie
	} else throw IllegalStateException("Malformed cookie.txt should be 'session=[token]'")
}

