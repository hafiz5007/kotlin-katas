package week05_arrays_strings_hard

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class P0042TrappingRainWaterTest {
    private val solution = P0042TrappingRainWater()

    @Test fun `classic example of 6`() {
        assertEquals(6, solution.trap(intArrayOf(0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1)))
    }

    @Test fun `trap 9 units`() {
        assertEquals(9, solution.trap(intArrayOf(4, 2, 0, 3, 2, 5)))
    }

    @Test fun `trap 7 units`() {
        assertEquals(7, solution.trap(intArrayOf(3, 0, 2, 0, 4)))
    }

    @Test fun `monotonic increasing traps nothing`() {
        assertEquals(0, solution.trap(intArrayOf(1, 2, 3, 4, 5)))
    }

    @Test fun `monotonic decreasing traps nothing`() {
        assertEquals(0, solution.trap(intArrayOf(5, 4, 3, 2, 1)))
    }

    @Test fun `all zeros traps nothing`() {
        assertEquals(0, solution.trap(intArrayOf(0, 0, 0, 0)))
    }

    @Test fun `empty array`() {
        assertEquals(0, solution.trap(intArrayOf()))
    }

    @Test fun `single element`() {
        assertEquals(0, solution.trap(intArrayOf(5)))
    }

    @Test fun `V shaped valley`() {
        // Two walls of 5, valley of 0 in middle
        assertEquals(5, solution.trap(intArrayOf(5, 0, 0, 0, 0, 0, 5)))
    }
}
