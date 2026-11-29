package week06_heap_intervals

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class P0057InsertIntervalTest {
    private val solution = P0057InsertInterval()

    private fun toLists(arr: Array<IntArray>): List<List<Int>> =
        arr.map { it.toList() }

    @Test fun `classic simple merge`() {
        val intervals = arrayOf(intArrayOf(1, 3), intArrayOf(6, 9))
        val newInterval = intArrayOf(2, 5)
        val expected = listOf(listOf(1, 5), listOf(6, 9))
        assertEquals(expected, toLists(solution.insert(intervals, newInterval)))
    }

    @Test fun `classic multi-merge`() {
        val intervals = arrayOf(
            intArrayOf(1, 2), intArrayOf(3, 5), intArrayOf(6, 7),
            intArrayOf(8, 10), intArrayOf(12, 16)
        )
        val newInterval = intArrayOf(4, 8)
        val expected = listOf(listOf(1, 2), listOf(3, 10), listOf(12, 16))
        assertEquals(expected, toLists(solution.insert(intervals, newInterval)))
    }

    @Test fun `empty intervals adds new one`() {
        val expected = listOf(listOf(5, 7))
        assertEquals(expected, toLists(solution.insert(emptyArray(), intArrayOf(5, 7))))
    }

    @Test fun `insert at beginning no merge`() {
        val intervals = arrayOf(intArrayOf(3, 5), intArrayOf(7, 9))
        val expected = listOf(listOf(1, 2), listOf(3, 5), listOf(7, 9))
        assertEquals(expected, toLists(solution.insert(intervals, intArrayOf(1, 2))))
    }

    @Test fun `insert at end no merge`() {
        val intervals = arrayOf(intArrayOf(1, 2), intArrayOf(3, 5))
        val expected = listOf(listOf(1, 2), listOf(3, 5), listOf(10, 12))
        assertEquals(expected, toLists(solution.insert(intervals, intArrayOf(10, 12))))
    }

    @Test fun `new interval swallows all`() {
        val intervals = arrayOf(
            intArrayOf(3, 4), intArrayOf(6, 7), intArrayOf(8, 9)
        )
        val expected = listOf(listOf(1, 20))
        assertEquals(expected, toLists(solution.insert(intervals, intArrayOf(1, 20))))
    }

    @Test fun `new interval between two without overlap`() {
        val intervals = arrayOf(intArrayOf(1, 2), intArrayOf(8, 10))
        val expected = listOf(listOf(1, 2), listOf(4, 6), listOf(8, 10))
        assertEquals(expected, toLists(solution.insert(intervals, intArrayOf(4, 6))))
    }
}
