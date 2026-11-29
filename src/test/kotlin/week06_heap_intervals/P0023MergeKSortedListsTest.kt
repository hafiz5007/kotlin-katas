package week06_heap_intervals

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import week02_linkedlists_stacks.ListNode

class P0023MergeKSortedListsTest {
    private val solution = P0023MergeKSortedLists()

    private fun toList(head: ListNode?): List<Int> {
        val out = mutableListOf<Int>()
        var cur = head
        while (cur != null) { out.add(cur.`val`); cur = cur.next }
        return out
    }

    private fun fromArray(arr: IntArray): ListNode? {
        if (arr.isEmpty()) return null
        val dummy = ListNode(0)
        var cur = dummy
        for (v in arr) { cur.next = ListNode(v); cur = cur.next!! }
        return dummy.next
    }

    @Test fun `classic three lists`() {
        val lists = arrayOf(
            fromArray(intArrayOf(1, 4, 5)),
            fromArray(intArrayOf(1, 3, 4)),
            fromArray(intArrayOf(2, 6))
        )
        assertEquals(listOf(1, 1, 2, 3, 4, 4, 5, 6), toList(solution.mergeKLists(lists)))
    }

    @Test fun `empty array returns null`() {
        assertEquals(emptyList(), toList(solution.mergeKLists(emptyArray())))
    }

    @Test fun `single empty list`() {
        assertEquals(emptyList(), toList(solution.mergeKLists(arrayOf<ListNode?>(null))))
    }

    @Test fun `single non-empty list unchanged`() {
        val lists = arrayOf(fromArray(intArrayOf(1, 2, 3)))
        assertEquals(listOf(1, 2, 3), toList(solution.mergeKLists(lists)))
    }

    @Test fun `all lists empty`() {
        val lists = arrayOf<ListNode?>(null, null, null)
        assertEquals(emptyList(), toList(solution.mergeKLists(lists)))
    }

    @Test fun `mixed empty and non-empty lists`() {
        val lists = arrayOf(
            null,
            fromArray(intArrayOf(1, 5)),
            null,
            fromArray(intArrayOf(2, 3))
        )
        assertEquals(listOf(1, 2, 3, 5), toList(solution.mergeKLists(lists)))
    }

    @Test fun `negative numbers`() {
        val lists = arrayOf(
            fromArray(intArrayOf(-5, -2)),
            fromArray(intArrayOf(-3, 0, 4))
        )
        assertEquals(listOf(-5, -3, -2, 0, 4), toList(solution.mergeKLists(lists)))
    }
}
