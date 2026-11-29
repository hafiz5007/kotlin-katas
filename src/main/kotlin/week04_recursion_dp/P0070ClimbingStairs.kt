package week04_recursion_dp

/*
 * Problem: 70. Climbing Stairs (LeetCode)
 *
 * You are climbing a staircase. It takes `n` steps to reach the top.
 *
 * Each time you can either climb 1 or 2 steps. In how many distinct
 * ways can you climb to the top?
 *
 *   n = 2 -> 2 ways: (1+1) or (2)
 *   n = 3 -> 3 ways: (1+1+1), (1+2), (2+1)
 *   n = 5 -> 8 ways
 *
 * Classic 1D DP — equivalent to the Fibonacci sequence.
 * dp[i] = dp[i-1] + dp[i-2]
 */
class P0070ClimbingStairs {
    fun climbStairs(n: Int): Int {


        if(n <= 2)
            return  n


        // 1. Define DP array of size n + 1
        val dp = IntArray(n + 1)


        dp[1] = 1
        dp[2] = 2


        for (i in 3..n) {
            dp[i] = dp[i - 1] + dp[i - 2]
        }




        return dp[n]
    }
}
