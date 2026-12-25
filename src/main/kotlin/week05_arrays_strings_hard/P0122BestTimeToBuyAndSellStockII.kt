package week05_arrays_strings_hard

import kotlin.math.max
import kotlin.math.min

/*
 * Problem: 122. Best Time to Buy and Sell Stock II (LeetCode)
 *
 * You are given an integer array `prices` where prices[i] is the price of a
 * given stock on the ith day.
 *
 * On each day, you may decide to BUY and/or SELL the stock. You can only hold
 * AT MOST ONE share at a time. However, you can buy it then immediately sell
 * it on the same day.
 *
 * Find and return the MAXIMUM PROFIT you can achieve.
 *
 *   prices = [7, 1, 5, 3, 6, 4]
 *   Output: 7
 *   Explanation:
 *     Buy day 2 (price 1), sell day 3 (price 5)  -> profit 4
 *     Buy day 4 (price 3), sell day 5 (price 6)  -> profit 3
 *     Total = 7
 *
 *   prices = [1, 2, 3, 4, 5]
 *   Output: 4   (buy day 1, sell day 5)
 *
 *   prices = [7, 6, 4, 3, 1]
 *   Output: 0   (never profitable)
 *
 * ────────────────────────────────────────────────────────────────────────
 * COMPARISON with 121:
 *   - Problem 121: ONE transaction only. Track min-so-far + best profit.
 *   - Problem 122: UNLIMITED transactions. Sum every positive day-to-day diff.
 *
 * KEY INSIGHT (greedy):
 *   Any upward slope can be decomposed into back-to-back single-day trades.
 *   Sum all positive differences between consecutive days:
 *     if prices[i] > prices[i-1]: profit += prices[i] - prices[i-1]
 *
 * ALTERNATIVE (peak-valley):
 *   Find each valley (local min), then next peak (local max). Profit += peak - valley.
 *   Equivalent to the greedy approach but more verbose.
 *
 * ALTERNATIVE (DP state machine):
 *   State: holding = max profit while holding a share
 *          cash    = max profit while not holding
 *   Transitions:
 *     holding[i] = max(holding[i-1], cash[i-1] - prices[i])
 *     cash[i]    = max(cash[i-1], holding[i-1] + prices[i])
 *   Generalises to problems with transaction limits / cooldowns (309, 123, 188).
 *
 * Pattern: Greedy / sum of positive diffs (or DP state machine)
 * Time: O(n), Space: O(1)
 */
class P0122BestTimeToBuyAndSellStockII {
    fun maxProfit(prices: IntArray): Int {
        if(prices.isEmpty())
            return 0

        var maxProfit = 0


        for (i in 1 .. prices.count()-1)
        {
            if(prices[i-1] < prices[i])
            {
                maxProfit += (prices[i] - prices[i-1])
            }

        }


        return maxProfit
    }
}
