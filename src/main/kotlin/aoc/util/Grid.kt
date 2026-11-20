package aoc.util

import java.util.function.Predicate

data class Grid(val input: String) {
	val rows: Array<CharArray> = input.splitLines().map { it.toCharArray() }.toTypedArray()

	fun inBounds(p: Point): Boolean {
		return 0 <= p.row && p.row < rows.size
			&& 0 <= p.col && p.col < rows[p.row].size
	}

	operator fun get(p: Point): Char? {
		if (inBounds(p)) {
			return rows[p.row][p.col]
		}
		return null
	}

	operator fun set(p: Point, value: Char) {
		require(inBounds(p))
		rows[p.row][p.col] = value
	}

	fun peak(p: Point, dir: Direction): Char? {
		return this[p.go(dir)]
	}

	fun row(i: Int): CharArray {
		return rows[i]
	}

	fun col(i: Int): CharArray {
		return rows.map { col -> col[i] }.toCharArray()
	}

	fun find(value: Char, predicate: (Char) -> Boolean = { it == value }): Point? {
		for ([rowIndex, row] in rows.withIndex()) {
			for ([colIndex, colValue] in row.withIndex()) {
				if (predicate.invoke(colValue)) {
					return Point(rowIndex, colIndex)
				}
			}
		}
		return null
	}

	fun neighbors4(p: Point): List<Point> {
		return listOf(
			p + Point(-1, 0),
			p + Point(0, 1),
			p + Point(1, 0),
			p + Point(0, -1),
		)
			.filter { inBounds(it) }
	}

	fun neighbors8(p: Point): List<Point> {
		return listOf(
			p + Point(-1, 0),
			p + Point(-1, 1),
			p + Point(0, 1),
			p + Point(1, 1),
			p + Point(1, 0),
			p + Point(1, -1),
			p + Point(0, -1),
			p + Point(-1, -1),
		)
			.filter { inBounds(it) }
	}

	fun ray(
		p: Point,
		dir: Direction,
		stopPredicate: (Point) -> Boolean = { !this.inBounds(it) },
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
