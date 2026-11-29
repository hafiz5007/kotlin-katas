package week05_backtracking

/*
 * Problem: 39. Combination Sum (LeetCode)
 *
 * Given an array of DISTINCT integers `candidates` and a target integer
 * `target`, return a list of all UNIQUE combinations of `candidates` where
 * the chosen numbers sum to `target`. You may return the combinations in
 * any order.
 *
 * The SAME number may be chosen from `candidates` an UNLIMITED number of
 * times. Two combinations are unique if the frequency of at least one
 * chosen number is different.
 *
 *   candidates = [2, 3, 6, 7], target = 7
 *   Output: [[2, 2, 3], [7]]
 *
 *   candidates = [2, 3, 5], target = 8
 *   Output: [[2, 2, 2, 2], [2, 3, 3], [3, 5]]
 *
 *   candidates = [2], target = 1
 *   Output: []
 *
 * Classic backtracking with repetition:
 *   At each step, you can REUSE the current candidate (pass same index)
 *   or MOVE ON (pass index + 1). Terminates when target hits 0 or goes negative.
 *
 * Pattern: Unbounded combination sum (DP alternative possible)
 * Time: O(N^(T/M)) where N = candidates count, T = target, M = min candidate
 */
class P0039CombinationSum {
    fun combinationSum(candidates: IntArray, target: Int): List<List<Int>> {
        TODO("Your solution here")
    }
}
