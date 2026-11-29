package week06_heap_intervals

import week02_linkedlists_stacks.ListNode

/*
 * Problem: 23. Merge k Sorted Lists (LeetCode) — HARD
 *
 * You are given an array of `k` linked-lists, each linked-list is sorted
 * in ascending order.
 *
 * Merge all the linked-lists into one sorted linked-list and return it.
 *
 *   lists = [[1,4,5], [1,3,4], [2,6]]
 *   Output: [1, 1, 2, 3, 4, 4, 5, 6]
 *
 *   lists = []        -> []
 *   lists = [[]]      -> []
 *
 * Min-heap approach:
 *   Push the head of each list into a min-heap (ordered by node value).
 *   Repeatedly poll the smallest, append to result, and push its .next.
 *   O(N log k) where N = total nodes.
 *
 * Alternative: Divide-and-conquer (merge pairs recursively) — same complexity.
 *
 * Pattern: Multi-way merge with priority queue
 * Time: O(N log k), Space: O(k)
 */
class P0023MergeKSortedLists {
    fun mergeKLists(lists: Array<ListNode?>): ListNode? {
        TODO("Your solution here")
    }
}
