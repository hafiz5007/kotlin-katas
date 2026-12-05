package week04_recursion_dp

/*
 * Problem: 322. Coin Change (LeetCode)
 *
 * You are given an integer array `coins` representing coins of different
 * denominations and an integer `amount` representing a total amount of money.
 *
 * Return the FEWEST number of coins that you need to make up that amount.
 * If that amount of money cannot be made up by any combination of the
 * coins, return -1.
 *
 * You may assume that you have an infinite number of each kind of coin.
 *
 *   coins = [1, 2, 5], amount = 11  -> 3 (5 + 5 + 1)
 *   coins = [2],       amount = 3   -> -1 (impossible)
 *   coins = [1],       amount = 0   -> 0  (no coins needed)
 *
 * Unbounded knapsack DP:
 *   dp[a] = min coins to make amount `a`
 *   dp[a] = min(dp[a - c] + 1) for each coin c <= a
 */
class P0322CoinChange {
    fun coinChange(coins: IntArray, amount: Int): Int {
        if (amount == 0) return 0
        if (coins.isEmpty()) return -1

        // Size is amount + 1, filled with a placeholder larger than any valid answer
        val max = amount + 1
        val dp = IntArray(amount + 1) { max }
        dp[0] = 0

        // Outer loop: solve for every sub-amount from 1 to amount
        for (a in 1..amount) {
            // Inner loop: try every coin denomination
            for (coin in coins) {
                if (coin <= a) {
                    dp[a] = minOf(dp[a], dp[a - coin] + 1)
                }
            }
        }

        // If dp[amount] was never updated, the amount is impossible to make
        return if (dp[amount] > amount) -1 else dp[amount]
    }
}
