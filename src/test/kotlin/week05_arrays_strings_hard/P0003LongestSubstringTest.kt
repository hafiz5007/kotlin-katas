package week05_arrays_strings_hard

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class P0003LongestSubstringTest {
    private val solution = P0003LongestSubstring()

    @Test fun `classic abcabcbb`() {
        assertEquals(3, solution.lengthOfLongestSubstring("abcabcbb"))
    }

    @Test fun `all same char`() {
        assertEquals(1, solution.lengthOfLongestSubstring("bbbbb"))
    }

    @Test fun `pwwkew`() {
        assertEquals(3, solution.lengthOfLongestSubstring("pwwkew"))
    }

    @Test fun `empty string`() {
        assertEquals(0, solution.lengthOfLongestSubstring(""))
    }

    @Test fun `single char`() {
        assertEquals(1, solution.lengthOfLongestSubstring("a"))
    }

    @Test fun `all distinct chars`() {
        assertEquals(26, solution.lengthOfLongestSubstring("abcdefghijklmnopqrstuvwxyz"))
    }

    @Test fun `spaces and symbols`() {
        assertEquals(3, solution.lengthOfLongestSubstring(" !! "))
    }
}
