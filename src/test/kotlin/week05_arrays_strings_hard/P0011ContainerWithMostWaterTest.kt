package week05_arrays_strings_hard

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class P0011ContainerWithMostWaterTest {
    private val solution = P0011ContainerWithMostWater()

    @Test fun `classic nine element array`() {
        assertEquals(49, solution.maxArea(intArrayOf(1, 8, 6, 2, 5, 4, 8, 3, 7)))
    }

    @Test fun `two equal bars`() {
        assertEquals(1, solution.maxArea(intArrayOf(1, 1)))
    }

    @Test fun `first and last win over tall middle`() {
        assertEquals(16, solution.maxArea(intArrayOf(4, 3, 2, 1, 4)))
    }

    @Test fun `monotonic increasing bars`() {
        // [1,2,3,4,5] -> best is between index 0 and 4: min(1,5)*4 = 4; or index 3-4: min(4,5)*1 = 4
        assertEquals(6, solution.maxArea(intArrayOf(1, 2, 4, 3)))
    }

    @Test fun `all zeros`() {
        assertEquals(0, solution.maxArea(intArrayOf(0, 0, 0, 0)))
    }

    @Test fun `tall bars at edges`() {
        assertEquals(49, solution.maxArea(intArrayOf(7, 1, 1, 1, 1, 1, 1, 1, 7)))
    }
}
