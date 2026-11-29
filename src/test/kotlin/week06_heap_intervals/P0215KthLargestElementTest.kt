package week06_heap_intervals

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class P0215KthLargestElementTest {
    private val solution = P0215KthLargestElement()

    @Test fun `classic k 2 from mixed array`() {
        assertEquals(5, solution.findKthLargest(intArrayOf(3, 2, 1, 5, 6, 4), 2))
    }

    @Test fun `classic k 4 with duplicates`() {
        assertEquals(4, solution.findKthLargest(intArrayOf(3, 2, 3, 1, 2, 4, 5, 5, 6), 4))
    }

    @Test fun `k equals 1 returns max`() {
        assertEquals(6, solution.findKthLargest(intArrayOf(3, 2, 1, 5, 6, 4), 1))
    }

    @Test fun `k equals n returns min`() {
        assertEquals(1, solution.findKthLargest(intArrayOf(3, 2, 1, 5, 6, 4), 6))
    }

    @Test fun `single element`() {
        assertEquals(42, solution.findKthLargest(intArrayOf(42), 1))
    }

    @Test fun `all identical elements`() {
        assertEquals(7, solution.findKthLargest(intArrayOf(7, 7, 7, 7, 7), 3))
    }

    @Test fun `negative numbers`() {
        assertEquals(-2, solution.findKthLargest(intArrayOf(-1, -2, -3, -4), 2))
    }

    @Test fun `already sorted ascending`() {
        assertEquals(4, solution.findKthLargest(intArrayOf(1, 2, 3, 4, 5), 2))
    }
}
