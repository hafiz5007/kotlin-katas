package week05_backtracking

/*
 * Problem: 77. Combinations (LeetCode)
 *
 * Given two integers `n` and `k`, return all possible combinations of
 * `k` numbers chosen from the range [1, n].
 *
 * You may return the answer in any order.
 *
 *   n = 4, k = 2
 *   Output: [[1,2], [1,3], [1,4], [2,3], [2,4], [3,4]]
 *
 *   n = 1, k = 1
 *   Output: [[1]]
 *
 * Classic backtracking:
 *   Choose a start index to avoid duplicates (since order doesn't matter).
 *   Prune when remaining slots > remaining numbers.
 *
 * Pattern: Combinations (unordered selection — C(n, k) results)
 * Time: O(k * C(n, k)), Space: O(k) recursion depth
 */
class P0077Combinations {
    fun combine(n: Int, k: Int): List<List<Int>> {
        TODO("Your solution here")
    }
}
