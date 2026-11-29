package week06_heap_intervals

/*
 * Problem: 215. Kth Largest Element in an Array (LeetCode)
 *
 * Given an integer array `nums` and an integer `k`, return the `k`th largest
 * element in the array.
 *
 * Note that it is the kth largest element in the SORTED ORDER, not the kth
 * distinct element.
 *
 * Can you solve it WITHOUT sorting the entire array?
 *
 *   nums = [3, 2, 1, 5, 6, 4], k = 2
 *   Output: 5
 *
 *   nums = [3, 2, 3, 1, 2, 4, 5, 5, 6], k = 4
 *   Output: 4
 *
 * Min-heap of size k approach:
 *   Maintain a min-heap of size k. For each element, push; if size > k, poll.
 *   At end, heap root is the kth largest.
 *
 * Alternative: Quickselect (O(n) average, O(n^2) worst)
 *
 * Pattern: Top-K via Heap
 * Time: O(n log k), Space: O(k)
 */
class P0215KthLargestElement {
    fun findKthLargest(nums: IntArray, k: Int): Int {
        TODO("Your solution here")
    }
}
