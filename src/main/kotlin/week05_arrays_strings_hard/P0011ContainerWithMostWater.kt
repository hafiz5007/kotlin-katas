package week05_arrays_strings_hard

/*
 * Problem: 11. Container With Most Water (LeetCode)
 *
 * You are given an integer array `height` of length n. There are n vertical
 * lines drawn such that the two endpoints of the ith line are (i, 0) and
 * (i, height[i]).
 *
 * Find two lines that together with the x-axis form a container, such that
 * the container contains the MOST WATER. Return the maximum amount of water
 * a container can store.
 *
 * Notice that you may not slant the container.
 *
 *   height = [1, 8, 6, 2, 5, 4, 8, 3, 7]   -> 49   (between index 1 and 8)
 *   height = [1, 1]                         -> 1
 *   height = [4, 3, 2, 1, 4]                -> 16  (first and last)
 *
 * Two pointers:
 *   Start with left = 0, right = n - 1. Compute area = min(height[l], height[r]) * (r - l).
 *   Move the SHORTER side inward — moving the taller side cannot increase area.
 *   Track max area as you go.
 *
 * Pattern: Two pointers converging from both ends
 * Time: O(n), Space: O(1)
 */
class P0011ContainerWithMostWater {
    fun maxArea(height: IntArray): Int {
        TODO("Your solution here")
    }
}
