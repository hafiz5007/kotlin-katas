package week05_arrays_strings_hard

/*
 * Problem: 42. Trapping Rain Water (LeetCode) — HARD
 *
 * Given n non-negative integers representing an elevation map where the
 * width of each bar is 1, compute how much water it can trap after raining.
 *
 *   height = [0,1,0,2,1,0,1,3,2,1,2,1]   -> 6
 *   height = [4,2,0,3,2,5]               -> 9
 *   height = [3,0,2,0,4]                 -> 7
 *
 * KEY INSIGHT: at position i, trapped water = min(maxLeft, maxRight) - height[i]
 * (where maxLeft is the tallest bar to the left including i, same for right).
 *
 * THREE common approaches (all valid; two-pointer is the elegant one):
 *   A) Brute force — for each i, scan left+right for maxes. O(n^2).
 *   B) Pre-compute prefix maxLeft[] and suffix maxRight[] arrays. O(n) time, O(n) space.
 *   C) Two pointers converging + running maxes. O(n) time, O(1) space.
 *
 * Two-pointer rule:
 *   Maintain leftMax and rightMax. Move whichever pointer has the smaller
 *   wall — the water at that position is bounded by that smaller max, so we
 *   can compute it immediately.
 *
 * Pattern: Two pointers with running maxes (interview favourite)
 * Time: O(n), Space: O(1) with approach C
 */
class P0042TrappingRainWater {
    fun trap(height: IntArray): Int {
        TODO("Your solution here")
    }
}
