package week06_heap_intervals

/*
 * Problem: 295. Find Median from Data Stream (LeetCode) — HARD
 *
 * The median is the middle value in an ordered integer list. If the size
 * of the list is even, there is no middle value and the median is the mean
 * of the two middle values.
 *
 * Implement the MedianFinder class:
 *   - MedianFinder() initialises the object.
 *   - void addNum(int num) adds the integer `num` from the data stream.
 *   - double findMedian() returns the median of all elements so far.
 *
 * Answers within 1e-5 are accepted.
 *
 *   addNum(1)           -> [1]
 *   addNum(2)           -> [1, 2]
 *   findMedian()        -> 1.5
 *   addNum(3)           -> [1, 2, 3]
 *   findMedian()        -> 2.0
 *
 * Two-heap pattern:
 *   max-heap `lower` for the smaller half,
 *   min-heap `upper` for the larger half.
 *   Keep sizes balanced (differ by at most 1).
 *
 *   If total count is odd -> median = root of the larger heap
 *   If total count is even -> median = average of both roots
 *
 * Pattern: Running median with two heaps
 * Time: O(log n) per add, O(1) per findMedian
 */
class P0295FindMedianFromDataStream {

    fun addNum(num: Int) {
        TODO("Your solution here")
    }

    fun findMedian(): Double {
        TODO("Your solution here")
    }
}
