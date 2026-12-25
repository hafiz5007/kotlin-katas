package week05_arrays_strings_hard

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class P0121BestTimeToBuyAndSellStockTest {
    private val solution = P0121BestTimeToBuyAndSellStock()

    @Test fun `classic profit of 5`() {
        assertEquals(5, solution.maxProfit(intArrayOf(7, 1, 5, 3, 6, 4)))
    }

    @Test fun `monotonic decreasing yields zero`() {
        assertEquals(0, solution.maxProfit(intArrayOf(7, 6, 4, 3, 1)))
    }

    @Test fun `small two day profit`() {
        assertEquals(2, solution.maxProfit(intArrayOf(2, 4, 1)))
    }

    @Test fun `single day no profit possible`() {
        assertEquals(0, solution.maxProfit(intArrayOf(5)))
    }

    @Test fun `all same price`() {
        assertEquals(0, solution.maxProfit(intArrayOf(3, 3, 3, 3)))
    }

    @Test fun `monotonic increasing`() {
        // Buy at 1, sell at 5 -> profit 4
        assertEquals(4, solution.maxProfit(intArrayOf(1, 2, 3, 4, 5)))
    }

    @Test fun `large drop then recover`() {
        // Buy at 1, sell at 10
        assertEquals(9, solution.maxProfit(intArrayOf(10, 1, 10)))
    }
}
