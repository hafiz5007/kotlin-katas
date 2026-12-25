package week05_arrays_strings_hard

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class P0123BestTimeToBuyAndSellStockIIITest {
    private val solution = P0123BestTimeToBuyAndSellStockIII()

    @Test fun `classic two transaction profit of 6`() {
        // Buy 0 sell 3 (profit 3) + Buy 1 sell 4 (profit 3) = 6
        assertEquals(6, solution.maxProfit(intArrayOf(3, 3, 5, 0, 0, 3, 1, 4)))
    }

    @Test fun `monotonic increasing one transaction optimal`() {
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

    @Test fun `classic complex example profit 13`() {
        // Buy 1 sell 7 (profit 6) + Buy 2 sell 9 (profit 7) = 13
        assertEquals(13, solution.maxProfit(intArrayOf(1, 2, 4, 2, 5, 7, 2, 4, 9, 0)))
    }

    @Test fun `two days profitable`() {
        assertEquals(5, solution.maxProfit(intArrayOf(1, 6)))
    }

    @Test fun `V shape one transaction`() {
        // [5, 1, 5] -> buy at 1 sell at 5 = profit 4
        assertEquals(4, solution.maxProfit(intArrayOf(5, 1, 5)))
    }

    @Test fun `limited to at most 2 transactions`() {
        // Three profitable peaks but limited to 2 transactions:
        // [1, 10, 1, 10, 1, 10] -> pick best 2: (1->10) + (1->10) = 18
        assertEquals(18, solution.maxProfit(intArrayOf(1, 10, 1, 10, 1, 10)))
    }

    @Test fun `comparison with problem 122 unlimited transactions`() {
        // Same input as problem 122. Here limited to 2 transactions.
        // Best 2 trades: (1->5) + (3->6) = 4 + 3 = 7
        // (122 would also give 7 here since only 2 profitable segments)
        assertEquals(7, solution.maxProfit(intArrayOf(7, 1, 5, 3, 6, 4)))
    }

    @Test fun `three profitable segments pick best two`() {
        // Diffs allow 3 trades but limited to 2:
        // Best 2 trades should total more than any single trade
        val result = solution.maxProfit(intArrayOf(1, 5, 1, 5, 1, 10))
        // Trade 1: (1 -> 5) profit 4; Trade 2: (1 -> 10) profit 9. Total = 13.
        assertEquals(13, result)
    }
}
