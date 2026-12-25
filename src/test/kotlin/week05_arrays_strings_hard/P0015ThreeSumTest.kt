package week05_arrays_strings_hard

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class P0015ThreeSumTest {
    private val solution = P0015ThreeSum()

    private fun normalise(result: List<List<Int>>): Set<List<Int>> =
        result.map { it.sorted() }.toSet()

    @Test fun `classic example`() {
        val expected = listOf(listOf(-1, -1, 2), listOf(-1, 0, 1))
        assertEquals(normalise(expected), normalise(solution.threeSum(intArrayOf(-1, 0, 1, 2, -1, -4))))
    }

    @Test fun `no triplet exists`() {
        assertEquals(emptySet(), normalise(solution.threeSum(intArrayOf(0, 1, 1))))
    }

    @Test fun `three zeros`() {
        val expected = listOf(listOf(0, 0, 0))
        assertEquals(normalise(expected), normalise(solution.threeSum(intArrayOf(0, 0, 0))))
    }

    @Test fun `all positive no triplet`() {
        assertEquals(emptySet(), normalise(solution.threeSum(intArrayOf(1, 2, 3, 4, 5))))
    }

    @Test fun `empty array`() {
        assertEquals(emptySet(), normalise(solution.threeSum(intArrayOf())))
    }

    @Test fun `no duplicates in output`() {
        val input = intArrayOf(-2, 0, 1, 1, 2)
        val result = solution.threeSum(input)
        assertEquals(result.size, result.map { it.sorted() }.toSet().size)
    }
}
