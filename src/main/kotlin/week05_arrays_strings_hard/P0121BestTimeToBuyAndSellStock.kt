package week05_arrays_strings_hard

import kotlin.math.max
import kotlin.math.min

/*
 * Problem: 121. Best Time to Buy and Sell Stock (LeetCode)
 *
 * You are given an array `prices` where prices[i] is the price of a given
 * stock on the ith day.
 *
 * You want to maximize your profit by choosing a SINGLE DAY to buy one stock
 * and choosing a DIFFERENT DAY IN THE FUTURE to sell that stock.
 *
 * Return the maximum profit you can achieve from this transaction. If you
 * cannot achieve any profit, return 0.
 *
 *   prices = [7, 1, 5, 3, 6, 4]    -> 5  (buy day 2 at 1, sell day 5 at 6)
 *   prices = [7, 6, 4, 3, 1]       -> 0  (prices only drop)
 *   prices = [2, 4, 1]             -> 2  (buy day 1 at 2, sell day 2 at 4)
 *
 * Classic single-pass:
 *   Track the minimum price seen so far AND the max profit (= currentPrice - minSeen).
 *   One traversal, O(1) extra space.
 *
 * Pattern: Single pass with running minimum
 * Time: O(n), Space: O(1)
 */
class P0121BestTimeToBuyAndSellStock {
    fun maxProfit(prices: IntArray): Int {

        if(prices.isEmpty())
            return 0

        var maxProfit = 0
        var minPrice = prices[0]


        for (i in 1 .. prices.count()-1)
        {
            if(prices[i-1] < prices[i])
            {
                minPrice = min( prices[i-1], minPrice)
                maxProfit = max(prices[i] - minPrice, maxProfit)
            }
        }


        return maxProfit
    }
}
