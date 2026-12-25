package week07_heap_intervals

/*
 * Problem: 253. Meeting Rooms II (LeetCode)
 *
 * Given meeting time intervals where intervals[i] = [start_i, end_i], return
 * the MINIMUM NUMBER of conference rooms required.
 *
 *   intervals = [[0, 30], [5, 10], [15, 20]]   -> 2
 *   intervals = [[7, 10], [2, 4]]              -> 1
 *   intervals = [[9, 10], [4, 9], [4, 17]]     -> 2
 *
 * Min-heap of end times (classic):
 *   1. Sort by start.
 *   2. For each meeting: if heap root's end <= current start -> reuse (pop).
 *      Then push current end. Heap size = rooms needed concurrently.
 *   3. Max size reached = answer.
 *
 * Alternative: sweep-line with sorted start/end events.
 *
 * Pattern: Resource scheduling with min-heap
 * Time: O(n log n), Space: O(n)
 */
class P0253MeetingRoomsII {
    fun minMeetingRooms(intervals: Array<IntArray>): Int {
        TODO("Your solution here")
    }
}
