package week06_heap_intervals

/*
 * Problem: 56. Merge Intervals (LeetCode)
 *
 * Given an array of `intervals` where intervals[i] = [start_i, end_i],
 * merge all overlapping intervals and return an array of the non-overlapping
 * intervals that cover all the intervals in the input.
 *
 *   intervals = [[1,3], [2,6], [8,10], [15,18]]
 *   Output: [[1,6], [8,10], [15,18]]
 *
 *   intervals = [[1,4], [4,5]]
 *   Output: [[1,5]]        (touching intervals merge)
 *
 * Sort-then-sweep pattern:
 *   1. Sort intervals by start.
 *   2. Walk through; if current.start <= lastMerged.end -> extend end.
 *   3. Otherwise start a new merged interval.
 *
 * Pattern: Interval merging after sort
 * Time: O(n log n) sort + O(n) sweep, Space: O(n) output
 */
class P0056MergeIntervals {
    fun merge(intervals: Array<IntArray>): Array<IntArray> {
        TODO("Your solution here")
    }
}
