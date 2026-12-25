package week07_heap_intervals

/*
 * Problem: 295. Find Median from Data Stream (LeetCode) — HARD
 *
 * The median is the middle value in an ordered integer list. If the size is
 * even, the median is the mean of the two middle values.
 *
 * Implement MedianFinder:
 *   - MedianFinder()        initialises the object
 *   - void addNum(int num)  adds the integer from the data stream
 *   - double findMedian()   returns the median of all elements so far
 *
 *   addNum(1); addNum(2); findMedian() -> 1.5
 *   addNum(3); findMedian()            -> 2.0
 *
 * Two-heap pattern:
 *   Max-heap `lower` for the smaller half, min-heap `upper` for the larger half.
 *   Balance sizes so they differ by at most 1.
 *
 *   Odd count  -> median = root of the larger heap
 *   Even count -> median = average of both roots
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
