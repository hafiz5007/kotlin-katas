package week05_backtracking

/*
 * Problem: 78. Subsets (LeetCode)
 *
 * Given an integer array `nums` of UNIQUE elements, return all possible
 * subsets (the power set).
 *
 * The solution set must not contain duplicate subsets. Return the solution
 * in any order.
 *
 *   nums = [1, 2, 3]
 *   Output: [[], [1], [2], [1, 2], [3], [1, 3], [2, 3], [1, 2, 3]]
 *
 *   nums = [0]
 *   Output: [[], [0]]
 *
 * Classic backtracking:
 *   At each index, you make a binary choice: include or exclude.
 *   Build up a current subset; snapshot it at each recursion step.
 *
 * Pattern: Subsets / Power Set
 * Time: O(n * 2^n), Space: O(n) recursion depth
 */
class P0078Subsets {
    fun subsets(nums: IntArray): List<List<Int>> {
        TODO("Your solution here")
    }
}
