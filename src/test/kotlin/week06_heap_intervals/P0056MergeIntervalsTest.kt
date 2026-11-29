package week06_heap_intervals

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class P0056MergeIntervalsTest {
    private val solution = P0056MergeIntervals()

    private fun toLists(arr: Array<IntArray>): List<List<Int>> =
        arr.map { it.toList() }

    @Test fun `classic overlapping and disjoint`() {
        val input = arrayOf(
            intArrayOf(1, 3), intArrayOf(2, 6),
            intArrayOf(8, 10), intArrayOf(15, 18)
        )
        val expected = listOf(listOf(1, 6), listOf(8, 10), listOf(15, 18))
        assertEquals(expected, toLists(solution.merge(input)))
    }

    @Test fun `touching intervals merge`() {
        val input = arrayOf(intArrayOf(1, 4), intArrayOf(4, 5))
        val expected = listOf(listOf(1, 5))
        assertEquals(expected, toLists(solution.merge(input)))
    }

    @Test fun `single interval unchanged`() {
        val input = arrayOf(intArrayOf(1, 10))
        val expected = listOf(listOf(1, 10))
        assertEquals(expected, toLists(solution.merge(input)))
    }

    @Test fun `all intervals merge into one`() {
        val input = arrayOf(
            intArrayOf(1, 4), intArrayOf(2, 5),
            intArrayOf(3, 6), intArrayOf(4, 7)
        )
        val expected = listOf(listOf(1, 7))
        assertEquals(expected, toLists(solution.merge(input)))
    }

    @Test fun `all disjoint intervals unchanged`() {
        val input = arrayOf(
            intArrayOf(1, 2), intArrayOf(3, 4), intArrayOf(5, 6)
        )
        val expected = listOf(listOf(1, 2), listOf(3, 4), listOf(5, 6))
        assertEquals(expected, toLists(solution.merge(input)))
    }

    @Test fun `unsorted input still produces sorted output`() {
        val input = arrayOf(
            intArrayOf(15, 18), intArrayOf(1, 3),
            intArrayOf(8, 10), intArrayOf(2, 6)
        )
        val expected = listOf(listOf(1, 6), listOf(8, 10), listOf(15, 18))
        assertEquals(expected, toLists(solution.merge(input)))
    }

    @Test fun `one interval fully contains another`() {
        val input = arrayOf(intArrayOf(1, 10), intArrayOf(2, 5))
        val expected = listOf(listOf(1, 10))
        assertEquals(expected, toLists(solution.merge(input)))
    }
}
