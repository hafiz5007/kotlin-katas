package week06_heap_intervals

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class P0253MeetingRoomsIITest {
    private val solution = P0253MeetingRoomsII()

    @Test fun `classic two rooms needed`() {
        val intervals = arrayOf(intArrayOf(0, 30), intArrayOf(5, 10), intArrayOf(15, 20))
        assertEquals(2, solution.minMeetingRooms(intervals))
    }

    @Test fun `non-overlapping only needs one room`() {
        val intervals = arrayOf(intArrayOf(7, 10), intArrayOf(2, 4))
        assertEquals(1, solution.minMeetingRooms(intervals))
    }

    @Test fun `two overlapping meetings need two rooms`() {
        val intervals = arrayOf(intArrayOf(9, 10), intArrayOf(4, 9), intArrayOf(4, 17))
        assertEquals(2, solution.minMeetingRooms(intervals))
    }

    @Test fun `empty input zero rooms`() {
        assertEquals(0, solution.minMeetingRooms(emptyArray()))
    }

    @Test fun `single meeting one room`() {
        assertEquals(1, solution.minMeetingRooms(arrayOf(intArrayOf(1, 5))))
    }

    @Test fun `all meetings at same time`() {
        val intervals = arrayOf(
            intArrayOf(1, 10), intArrayOf(1, 10), intArrayOf(1, 10)
        )
        assertEquals(3, solution.minMeetingRooms(intervals))
    }

    @Test fun `back to back no overlap`() {
        // [1,5] and [5,10] do not overlap; only 1 room
        val intervals = arrayOf(intArrayOf(1, 5), intArrayOf(5, 10))
        assertEquals(1, solution.minMeetingRooms(intervals))
    }

    @Test fun `complex overlapping pattern`() {
        val intervals = arrayOf(
            intArrayOf(1, 5), intArrayOf(2, 6),
            intArrayOf(8, 9), intArrayOf(3, 7)
        )
        // [1,5], [2,6], [3,7] all overlap between 3-5 -> 3 rooms
        assertEquals(3, solution.minMeetingRooms(intervals))
    }
}
