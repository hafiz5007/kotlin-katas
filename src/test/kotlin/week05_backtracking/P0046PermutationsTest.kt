package week05_backtracking

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class P0046PermutationsTest {
    private val solution = P0046Permutations()

    private fun normalise(result: List<List<Int>>): Set<List<Int>> = result.toSet()

    @Test fun `classic three elements`() {
        val expected = listOf(
            listOf(1, 2, 3), listOf(1, 3, 2),
            listOf(2, 1, 3), listOf(2, 3, 1),
            listOf(3, 1, 2), listOf(3, 2, 1)
        )
        assertEquals(normalise(expected), normalise(solution.permute(intArrayOf(1, 2, 3))))
    }

    @Test fun `two elements`() {
        val expected = listOf(listOf(0, 1), listOf(1, 0))
        assertEquals(normalise(expected), normalise(solution.permute(intArrayOf(0, 1))))
    }

    @Test fun `single element`() {
        val expected = listOf(listOf(1))
        assertEquals(normalise(expected), normalise(solution.permute(intArrayOf(1))))
    }

    @Test fun `size equals n factorial`() {
        // n = 4 -> 4! = 24 permutations
        val result = solution.permute(intArrayOf(1, 2, 3, 4))
        assertEquals(24, result.size)
    }

    @Test fun `all permutations are unique`() {
        val result = solution.permute(intArrayOf(1, 2, 3, 4))
        assertEquals(result.size, result.toSet().size)
    }
}
