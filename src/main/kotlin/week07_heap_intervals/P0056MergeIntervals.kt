package week07_heap_intervals

/*
 * Problem: 56. Merge Intervals (LeetCode)
 *
 * Given an array of `intervals` where intervals[i] = [start_i, end_i], merge
 * all overlapping intervals and return a non-overlapping cover of the input.
 *
 *   intervals = [[1,3], [2,6], [8,10], [15,18]]
 *   Output:     [[1,6], [8,10], [15,18]]
 *
 *   intervals = [[1,4], [4,5]]
 *   Output:     [[1,5]]        (touching intervals merge)
 *
 * Sort-then-sweep:
 *   1. Sort by start.
 *   2. If current.start <= lastMerged.end -> extend end.
 *      Otherwise push a new merged interval.
 *
 * Pattern: Interval merging after sort
 * Time: O(n log n), Space: O(n) output
 */
class P0056MergeIntervals {
    fun merge(intervals: Array<IntArray>): Array<IntArray> {
        TODO("Your solution here")
    }
}
