package week05_arrays_strings_hard

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class P0122BestTimeToBuyAndSellStockIITest {
    private val solution = P0122BestTimeToBuyAndSellStockII()

    @Test fun `classic two transaction profit of 7`() {
        // Buy at 1 sell at 5 (profit 4) + buy at 3 sell at 6 (profit 3) = 7
        assertEquals(7, solution.maxProfit(intArrayOf(7, 1, 5, 3, 6, 4)))
    }

    @Test fun `monotonic increasing single transaction`() {
        // Single transaction buy day 1 sell day 5 = 4
        assertEquals(4, solution.maxProfit(intArrayOf(1, 2, 3, 4, 5)))
    }

    @Test fun `monotonic decreasing yields zero`() {
        assertEquals(0, solution.maxProfit(intArrayOf(7, 6, 4, 3, 1)))
    }

    @Test fun `single day no profit possible`() {
        assertEquals(0, solution.maxProfit(intArrayOf(5)))
    }

    @Test fun `all same price`() {
        assertEquals(0, solution.maxProfit(intArrayOf(3, 3, 3, 3)))
    }

    @Test fun `empty array`() {
        assertEquals(0, solution.maxProfit(intArrayOf()))
    }

    @Test fun `zigzag prices accumulate profits`() {
        // Diffs: +2, -1, +3, -2, +4 -> sum positives = 2 + 3 + 4 = 9
        assertEquals(9, solution.maxProfit(intArrayOf(1, 3, 2, 5, 3, 7)))
    }

    @Test fun `two days profitable`() {
        assertEquals(5, solution.maxProfit(intArrayOf(1, 6)))
    }

    @Test fun `two days unprofitable`() {
        assertEquals(0, solution.maxProfit(intArrayOf(6, 1)))
    }

    @Test fun `differs meaningfully from problem 121`() {
        // 121 would return 4 (one transaction: buy 1 sell 5)
        // 122 returns 7 because multiple transactions allowed
        assertEquals(7, solution.maxProfit(intArrayOf(7, 1, 5, 3, 6, 4)))
    }
}
