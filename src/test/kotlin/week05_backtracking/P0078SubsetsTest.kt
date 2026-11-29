package week05_backtracking

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class P0078SubsetsTest {
    private val solution = P0078Subsets()

    private fun normalise(result: List<List<Int>>): Set<List<Int>> =
        result.map { it.sorted() }.toSet()

    @Test fun `classic three elements`() {
        val expected = listOf(
            listOf(), listOf(1), listOf(2), listOf(1, 2),
            listOf(3), listOf(1, 3), listOf(2, 3), listOf(1, 2, 3)
        )
        assertEquals(normalise(expected), normalise(solution.subsets(intArrayOf(1, 2, 3))))
    }

    @Test fun `single element`() {
        val expected = listOf(listOf(), listOf(0))
        assertEquals(normalise(expected), normalise(solution.subsets(intArrayOf(0))))
    }

    @Test fun `two elements`() {
        val expected = listOf(listOf(), listOf(1), listOf(2), listOf(1, 2))
        assertEquals(normalise(expected), normalise(solution.subsets(intArrayOf(1, 2))))
    }

    @Test fun `power set size equals 2 to the n`() {
        // n = 4 -> 16 subsets
        val result = solution.subsets(intArrayOf(1, 2, 3, 4))
        assertEquals(16, result.size)
    }

    @Test fun `empty subset is always included`() {
        val result = solution.subsets(intArrayOf(5, 6))
        assert(result.any { it.isEmpty() })
    }
}
