package aoc.util

class Grid(input: String) {
    val rows: Array<CharArray> = input.lines().map(String::toCharArray).toTypedArray()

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

    fun col(i: Int): CharArray = CharArray(rows.size) { r -> rows[r][i] }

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

    fun findAll(predicate: (Char) -> Boolean): List<Point> {
        val results = mutableListOf<Point>()
        for ([rowIndex, row] in rows.withIndex()) {
            for ([colIndex, colValue] in row.withIndex()) {
                if (predicate(colValue)) {
                    results.add(Point(rowIndex, colIndex))
                }
            }
        }
        return results.toList()
    }

    fun neighbors4(p: Point): List<Point> = listOf(
        p.go(Direction.UP),
        p.go(Direction.RIGHT),
        p.go(Direction.DOWN),
        p.go(Direction.LEFT),
    )
        .filter(::inBounds)

    fun neighbors8(p: Point): List<Point> = listOf(
        p.go(Direction.UP),
        p.go(Direction.UP).go(Direction.RIGHT),
        p.go(Direction.RIGHT),
        p.go(Direction.RIGHT).go(Direction.DOWN),
        p.go(Direction.DOWN),
        p.go(Direction.DOWN).go(Direction.LEFT),
        p.go(Direction.LEFT),
        p.go(Direction.LEFT).go(Direction.UP),
    )
        .filter(::inBounds)

    fun ray(
        p: Point,
        dir: Direction,
        includeLast: Boolean = false,
        stopPredicate: (Point) -> Boolean = { !inBounds(it) }
    ): List<Point> = generateSequence(p) { cur ->
        val next = cur.go(dir)
        val candidate = if (includeLast) cur else next
        if (stopPredicate(candidate)) null else next
    }.drop(1).toList()

}
