package week06_heap_intervals

/*
 * Problem: 253. Meeting Rooms II (LeetCode)
 *
 * Given an array of meeting time intervals where intervals[i] = [start_i, end_i],
 * return the MINIMUM NUMBER of conference rooms required.
 *
 *   intervals = [[0, 30], [5, 10], [15, 20]]
 *   Output: 2
 *   (Two rooms: one hosts [0,30], the other hosts [5,10] then [15,20].)
 *
 *   intervals = [[7, 10], [2, 4]]
 *   Output: 1
 *
 *   intervals = [[9, 10], [4, 9], [4, 17]]
 *   Output: 2
 *
 * Min-heap of end times (classic):
 *   1. Sort intervals by start.
 *   2. For each meeting: if heap root's end <= current start -> reuse (pop).
 *      Then push current end. Heap size = rooms needed concurrently.
 *   3. Max size reached = answer.
 *
 * Alternative: Chronological sort of start/end events (two-pointer / sweep line)
 *
 * Pattern: Resource scheduling with min-heap
 * Time: O(n log n), Space: O(n)
 */
class P0253MeetingRoomsII {
    fun minMeetingRooms(intervals: Array<IntArray>): Int {
        TODO("Your solution here")
    }
}
