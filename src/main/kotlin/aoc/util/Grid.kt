package aoc.util

class Grid(input: String) {
	val rows: Array<CharArray> = input.splitLines().map(String::toCharArray).toTypedArray()

	fun inBounds(p: Point): Boolean =
		p.row in rows.indices &&
			p.col in rows[p.row].indices

	operator fun get(p: Point): Char? = if (inBounds(p)) rows[p.row][p.col] else null

	operator fun set(p: Point, value: Char) {
		require(inBounds(p)) { "Out of bounds: $p" }
		rows[p.row][p.col] = value
	}

	fun peek(p: Point, dir: Direction): Char? = this[p.go(dir)]

	fun row(i: Int): CharArray = rows[i]

	fun col(i: Int): CharArray = CharArray(rows.size) { row -> rows[row][i] }

	fun find(value: Char): Point? = find { it == value }

	fun find(predicate: (Char) -> Boolean): Point? {
		for ([rowIndex, row] in rows.withIndex()) {
			for ([colIndex, colValue] in row.withIndex()) {
				if (predicate(colValue)) {
					return Point(rowIndex, colIndex)
				}
			}
		}
		return null
	}

	fun neighbors4(p: Point): List<Point> = listOf(
		p + Point(-1, 0),
		p + Point(0, 1),
		p + Point(1, 0),
		p + Point(0, -1),
	)
		.filter(::inBounds)

	fun neighbors8(p: Point): List<Point> = listOf(
		p + Point(-1, 0),
		p + Point(-1, 1),
		p + Point(0, 1),
		p + Point(1, 1),
		p + Point(1, 0),
		p + Point(1, -1),
		p + Point(0, -1),
		p + Point(-1, -1),
	)
		.filter(::inBounds)

	fun ray(
		p: Point,
		dir: Direction,
		stopPredicate: (Point) -> Boolean = { !inBounds(it) },
		inclusive: Boolean = false
	): List<Point> {
		val result: MutableList<Point> = mutableListOf()
		var cur = p.go(dir)

		while (!stopPredicate(cur)) {
			result.add(cur)
			cur = cur.go(dir)
		}
		if (inclusive) result.add(cur)
		return result
	}

}
