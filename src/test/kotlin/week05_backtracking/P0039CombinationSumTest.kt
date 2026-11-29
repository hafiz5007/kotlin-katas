package week05_backtracking

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class P0039CombinationSumTest {
    private val solution = P0039CombinationSum()

    private fun normalise(result: List<List<Int>>): Set<List<Int>> =
        result.map { it.sorted() }.toSet()

    @Test fun `target 7 from 2 3 6 7`() {
        val expected = listOf(listOf(2, 2, 3), listOf(7))
        assertEquals(normalise(expected), normalise(solution.combinationSum(intArrayOf(2, 3, 6, 7), 7)))
    }

    @Test fun `target 8 from 2 3 5`() {
        val expected = listOf(listOf(2, 2, 2, 2), listOf(2, 3, 3), listOf(3, 5))
        assertEquals(normalise(expected), normalise(solution.combinationSum(intArrayOf(2, 3, 5), 8)))
    }

    @Test fun `impossible target returns empty`() {
        assertEquals(emptyList(), solution.combinationSum(intArrayOf(2), 1))
    }

    @Test fun `single candidate that exactly matches`() {
        val expected = listOf(listOf(5))
        assertEquals(normalise(expected), normalise(solution.combinationSum(intArrayOf(5), 5)))
    }

    @Test fun `single candidate that divides target`() {
        // target 6 from [2] -> [[2,2,2]]
        val expected = listOf(listOf(2, 2, 2))
        assertEquals(normalise(expected), normalise(solution.combinationSum(intArrayOf(2), 6)))
    }
}
