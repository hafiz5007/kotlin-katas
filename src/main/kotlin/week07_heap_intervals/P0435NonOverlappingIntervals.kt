package week07_heap_intervals

/*
 * Problem: 435. Non-overlapping Intervals (LeetCode)
 *
 * Given intervals[i] = [start_i, end_i], return the MINIMUM NUMBER of intervals
 * to REMOVE to make the rest non-overlapping.
 * Touching intervals ([1,2] and [2,3]) are NON-overlapping.
 *
 *   intervals = [[1,2], [2,3], [3,4], [1,3]]   -> 1  (remove [1,3])
 *   intervals = [[1,2], [1,2], [1,2]]          -> 2
 *   intervals = [[1,2], [2,3]]                 -> 0
 *
 * Greedy — classic "activity selection":
 *   Sort by END time. Walk through, counting how many intervals fit without
 *   overlap (always take the one ending earliest that doesn't conflict).
 *   Removals = total - kept.
 *
 * Pattern: Greedy interval selection (sort-by-end)
 * Time: O(n log n), Space: O(1)
 */
class P0435NonOverlappingIntervals {
    fun eraseOverlapIntervals(intervals: Array<IntArray>): Int {
        TODO("Your solution here")
    }
}
