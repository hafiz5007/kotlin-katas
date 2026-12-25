package week06_backtracking

/*
 * Problem: 39. Combination Sum (LeetCode)
 *
 * Given an array of DISTINCT integers `candidates` and a target integer `target`,
 * return a list of all UNIQUE combinations of `candidates` where the chosen
 * numbers sum to `target`.
 *
 * The SAME number may be chosen from `candidates` an UNLIMITED number of times.
 *
 *   candidates = [2, 3, 6, 7], target = 7     -> [[2, 2, 3], [7]]
 *   candidates = [2, 3, 5],   target = 8      -> [[2, 2, 2, 2], [2, 3, 3], [3, 5]]
 *   candidates = [2],         target = 1      -> []
 *
 * Classic backtracking with repetition:
 *   At each step, REUSE current candidate (same index) or MOVE ON (index + 1).
 *   Terminate when target hits 0 or goes negative.
 *
 * Pattern: Unbounded combination sum (DP alternative possible)
 * Time: O(N^(T/M))
 */
class P0039CombinationSum {
    fun combinationSum(candidates: IntArray, target: Int): List<List<Int>> {
        TODO("Your solution here")
    }
}
