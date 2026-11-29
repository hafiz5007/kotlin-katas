package week05_backtracking

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class P0077CombinationsTest {
    private val solution = P0077Combinations()

    private fun normalise(result: List<List<Int>>): Set<List<Int>> =
        result.map { it.sorted() }.toSet()

    @Test fun `classic 4 choose 2`() {
        val expected = listOf(
            listOf(1, 2), listOf(1, 3), listOf(1, 4),
            listOf(2, 3), listOf(2, 4), listOf(3, 4)
        )
        assertEquals(normalise(expected), normalise(solution.combine(4, 2)))
    }

    @Test fun `1 choose 1`() {
        assertEquals(normalise(listOf(listOf(1))), normalise(solution.combine(1, 1)))
    }

    @Test fun `5 choose 3 size`() {
        // C(5, 3) = 10
        assertEquals(10, solution.combine(5, 3).size)
    }

    @Test fun `n choose n gives single combination`() {
        assertEquals(normalise(listOf(listOf(1, 2, 3))), normalise(solution.combine(3, 3)))
    }

    @Test fun `n choose 1 gives n singletons`() {
        assertEquals(4, solution.combine(4, 1).size)
    }
}
