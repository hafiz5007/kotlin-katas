package week06_heap_intervals

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class P0435NonOverlappingIntervalsTest {
    private val solution = P0435NonOverlappingIntervals()

    @Test fun `classic remove one overlap`() {
        val intervals = arrayOf(
            intArrayOf(1, 2), intArrayOf(2, 3),
            intArrayOf(3, 4), intArrayOf(1, 3)
        )
        assertEquals(1, solution.eraseOverlapIntervals(intervals))
    }

    @Test fun `all identical remove all but one`() {
        val intervals = arrayOf(
            intArrayOf(1, 2), intArrayOf(1, 2), intArrayOf(1, 2)
        )
        assertEquals(2, solution.eraseOverlapIntervals(intervals))
    }

    @Test fun `already non-overlapping`() {
        val intervals = arrayOf(intArrayOf(1, 2), intArrayOf(2, 3))
        assertEquals(0, solution.eraseOverlapIntervals(intervals))
    }

    @Test fun `single interval zero removals`() {
        val intervals = arrayOf(intArrayOf(1, 5))
        assertEquals(0, solution.eraseOverlapIntervals(intervals))
    }

    @Test fun `empty array zero removals`() {
        assertEquals(0, solution.eraseOverlapIntervals(emptyArray()))
    }

    @Test fun `all nested in one big interval`() {
        val intervals = arrayOf(
            intArrayOf(1, 100), intArrayOf(2, 3),
            intArrayOf(4, 5), intArrayOf(6, 7)
        )
        // Keep the three small disjoint ones; remove [1,100]
        assertEquals(1, solution.eraseOverlapIntervals(intervals))
    }

    @Test fun `disjoint plus one overlap`() {
        val intervals = arrayOf(
            intArrayOf(1, 2), intArrayOf(2, 3),
            intArrayOf(3, 4), intArrayOf(3, 5)
        )
        assertEquals(1, solution.eraseOverlapIntervals(intervals))
    }
}
