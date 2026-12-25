package week07_heap_intervals

/*
 * Problem: 57. Insert Interval (LeetCode)
 *
 * Given an array of non-overlapping intervals sorted ascending by start, and
 * a `newInterval = [start, end]`, insert the new interval such that the result
 * is still sorted and non-overlapping (merging as needed).
 *
 *   intervals = [[1,3], [6,9]], newInterval = [2,5]   -> [[1,5], [6,9]]
 *   intervals = [[1,2], [3,5], [6,7], [8,10], [12,16]], newInterval = [4,8]
 *     -> [[1,2], [3,10], [12,16]]
 *   intervals = [], newInterval = [5,7]   -> [[5, 7]]
 *
 * Three-phase sweep:
 *   1. Add intervals that end BEFORE newInterval.start (no overlap).
 *   2. Merge intervals that overlap with newInterval.
 *   3. Add intervals that start AFTER the merged newInterval.end.
 *
 * Pattern: Interval insertion with merge
 * Time: O(n), Space: O(n) output
 */
class P0057InsertInterval {
    fun insert(intervals: Array<IntArray>, newInterval: IntArray): Array<IntArray> {
        TODO("Your solution here")
    }
}
