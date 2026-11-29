package week04_recursion_dp

/*
 * Problem: 72. Edit Distance (LeetCode) — HARD
 *
 * Given two strings `word1` and `word2`, return the MINIMUM number of
 * operations required to convert `word1` to `word2`.
 *
 * You have the following three operations permitted on a word:
 *   - Insert a character
 *   - Delete a character
 *   - Replace a character
 *
 *   word1 = "horse", word2 = "ros"       -> 3
 *   word1 = "intention", word2 = "execution" -> 5
 *   word1 = "", word2 = "abc"             -> 3 (insert all)
 *
 * Classic 2D DP (Levenshtein distance):
 *   dp[i][j] = edit distance between word1[0..i-1] and word2[0..j-1]
 *
 *   If word1[i-1] == word2[j-1]:  dp[i][j] = dp[i-1][j-1]
 *   Else:                          dp[i][j] = 1 + min(
 *                                      dp[i-1][j],    // delete
 *                                      dp[i][j-1],    // insert
 *                                      dp[i-1][j-1]   // replace
 *                                  )
 */
class P0072EditDistance {
   fun minDistance(word1: String, word2: String): Int {
        val m = word1.length
        val n = word2.length

        // 1. Declare 2D DP array of size (m + 1) x (n + 1)
        val dp = Array(m + 1) { IntArray(n + 1) }

        // 2. Initialize base cases (first column and first row)
        for (i in 0..m) {
            dp[i][0] = i
        }
        for (j in 0..n) {
            dp[0][j] = j
        }

        // 3. Fill the DP table
        for (i in 1..m) {
            for (j in 1..n) {
                // TODO: Compare word1[i - 1] and word2[j - 1]
                // Hint: Use minOf(a, b, c) in Kotlin for the 3-way minimum

                if(word1[i-1] == word2[j-1]) {
                    dp[i][j] = dp[i-1][j-1]

                }
                else
                {
                    dp[i][j] = 1 + minOf(dp[i][j-1], dp[i-1][j], dp[i-1][j-1])
                }

            }
        }

        // 4. Return bottom-right cell
        return dp[m][n]
    }

}
