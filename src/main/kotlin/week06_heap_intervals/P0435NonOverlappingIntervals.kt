package week06_heap_intervals

/*
 * Problem: 435. Non-overlapping Intervals (LeetCode)
 *
 * Given an array of intervals `intervals` where intervals[i] = [start_i, end_i],
 * return the MINIMUM NUMBER of intervals you need to REMOVE to make the rest
 * of the intervals non-overlapping.
 *
 * Note: Intervals that only touch at a point (e.g. [1,2] and [2,3]) are
 * considered NON-overlapping.
 *
 *   intervals = [[1,2], [2,3], [3,4], [1,3]]
 *   Output: 1
 *   (Remove [1,3] to make the rest non-overlapping.)
 *
 *   intervals = [[1,2], [1,2], [1,2]]
 *   Output: 2
 *
 *   intervals = [[1,2], [2,3]]
 *   Output: 0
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
