package week05_arrays_strings_hard

/*
 * Problem: 15. 3Sum (LeetCode)
 *
 * Given an integer array `nums`, return all the triplets
 * [nums[i], nums[j], nums[k]] such that i != j, i != k, j != k, and
 * nums[i] + nums[j] + nums[k] == 0.
 *
 * The solution set must NOT contain duplicate triplets.
 *
 *   nums = [-1, 0, 1, 2, -1, -4]
 *   Output: [[-1, -1, 2], [-1, 0, 1]]
 *
 *   nums = [0, 1, 1]
 *   Output: []
 *
 *   nums = [0, 0, 0]
 *   Output: [[0, 0, 0]]
 *
 * Classic "sort + two pointers":
 *   1. Sort nums.
 *   2. For each i, run two pointers (left, right) in the remaining array
 *      to find pairs that sum to -nums[i].
 *   3. Skip duplicate values at i, left, right to avoid duplicate triplets.
 *
 * Pattern: Sort then two pointers (reduces 3-sum to repeated 2-sum)
 * Time: O(n^2), Space: O(1) ignoring output
 */
class P0015ThreeSum {
    fun threeSum(nums: IntArray): List<List<Int>> {
        TODO("Your solution here")
    }
}
