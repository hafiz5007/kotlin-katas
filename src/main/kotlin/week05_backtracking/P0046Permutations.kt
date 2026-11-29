package week05_backtracking

/*
 * Problem: 46. Permutations (LeetCode)
 *
 * Given an array `nums` of DISTINCT integers, return all the possible
 * permutations. You can return the answer in any order.
 *
 *   nums = [1, 2, 3]
 *   Output: [[1,2,3], [1,3,2], [2,1,3], [2,3,1], [3,1,2], [3,2,1]]
 *
 *   nums = [0, 1]
 *   Output: [[0, 1], [1, 0]]
 *
 *   nums = [1]
 *   Output: [[1]]
 *
 * Classic backtracking:
 *   Pick one element, recurse on remaining; backtrack by un-picking.
 *   Track "used" via a boolean array OR by removing from a working list.
 *
 * Pattern: Permutations (ordered arrangements — n! results)
 * Time: O(n * n!), Space: O(n) recursion depth
 */
class P0046Permutations {
    fun permute(nums: IntArray): List<List<Int>> {
        TODO("Your solution here")
    }
}
