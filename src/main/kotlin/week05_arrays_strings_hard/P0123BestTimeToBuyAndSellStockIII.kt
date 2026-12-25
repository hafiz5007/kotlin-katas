package week05_arrays_strings_hard

import kotlin.math.max

/*
 * Problem: 123. Best Time to Buy and Sell Stock III (LeetCode) — HARD
 *
 * You are given an array `prices` where prices[i] is the price of a given
 * stock on the ith day.
 *
 * Find the MAXIMUM PROFIT you can achieve. You may complete AT MOST
 * TWO TRANSACTIONS.
 *
 * Note: You may NOT engage in multiple transactions simultaneously (you must
 * sell the stock before you buy again).
 *
 *   prices = [3, 3, 5, 0, 0, 3, 1, 4]
 *   Output: 6
 *   Explanation:
 *     Buy day 4 (price 0), sell day 6 (price 3) -> profit 3
 *     Buy day 7 (price 1), sell day 8 (price 4) -> profit 3
 *     Total = 6
 *
 *   prices = [1, 2, 3, 4, 5]
 *   Output: 4
 *   Explanation: Only one transaction needed (buy day 1, sell day 5).
 *   Doing two transactions wouldn't increase profit since prices rise linearly.
 *
 *   prices = [7, 6, 4, 3, 1]
 *   Output: 0
 *
 *   prices = [1, 2, 4, 2, 5, 7, 2, 4, 9, 0]
 *   Output: 13
 *
 * ────────────────────────────────────────────────────────────────────────
 * PROGRESSION — the stock-trading family:
 *   121: at most 1 transaction      -> single-pass min tracking
 *   122: unlimited transactions     -> greedy, sum positive diffs
 *   123: at most 2 transactions     -> ✨ this problem ✨
 *   188: at most K transactions     -> 3D DP generalisation
 *   309: unlimited + cooldown       -> DP state machine
 *   714: unlimited + fee            -> DP state machine
 *
 * KEY INSIGHT — DP state machine with 4 states:
 *   buy1  = max profit after the FIRST buy    (starts at -infinity)
 *   sell1 = max profit after the FIRST sell   (starts at 0)
 *   buy2  = max profit after the SECOND buy   (starts at -infinity)
 *   sell2 = max profit after the SECOND sell  (starts at 0)
 *
 *   For each price p, update IN ORDER:
 *     buy1  = max(buy1,  -p)          // best cost basis for first buy
 *     sell1 = max(sell1, buy1 + p)    // best profit after first sell
 *     buy2  = max(buy2,  sell1 - p)   // best cost basis for second buy (reinvest first profit)
 *     sell2 = max(sell2, buy2 + p)    // best final profit
 *
 *   Return sell2.
 *
 * ALTERNATIVE — Left-right DP (classic approach):
 *   leftProfit[i]  = max profit using one transaction in prices[0..i]
 *   rightProfit[i] = max profit using one transaction in prices[i..n-1]
 *   Answer = max over i of leftProfit[i] + rightProfit[i+1]
 *
 * Why state machine wins for interviews:
 *   - O(1) space
 *   - Generalises cleanly to 188, 309, 714
 *   - Easier to reason about transitions than two separate passes
 *
 * Pattern: 4-state DP (buy1/sell1/buy2/sell2)
 * Time: O(n), Space: O(1)
 */
class P0123BestTimeToBuyAndSellStockIII {
    fun maxProfit(prices: IntArray): Int {
        if (prices.isEmpty()) return 0

        var buy1  = Int.MIN_VALUE   // ← best cash position after first buy
        var sell1 = 0                // ← best profit after first sell
        var buy2  = Int.MIN_VALUE   // ← best cash position after second buy
        var sell2 = 0                // ← best profit after second sell (answer)

        for (p in prices) {

               buy1  = max(buy1,  -p)
               sell1 = max(sell1, buy1 + p)
               buy2  = max(buy2,  sell1 - p)
               sell2 = max(sell2, buy2 + p)
        }

        return sell2
    }

}
