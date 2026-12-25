package week05_arrays_strings_hard

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class P0076MinimumWindowSubstringTest {
    private val solution = P0076MinimumWindowSubstring()

    @Test fun `classic ADOBECODEBANC with ABC`() {
        assertEquals("BANC", solution.minWindow("ADOBECODEBANC", "ABC"))
    }

    @Test fun `single char match`() {
        assertEquals("a", solution.minWindow("a", "a"))
    }

    @Test fun `insufficient chars returns empty`() {
        assertEquals("", solution.minWindow("a", "aa"))
    }

    @Test fun `exact length match`() {
        assertEquals("abc", solution.minWindow("abc", "cba"))
    }

    @Test fun `t larger than s returns empty`() {
        assertEquals("", solution.minWindow("abc", "abcd"))
    }

    @Test fun `duplicate chars in t`() {
        // Need two 'a's and one 'b' from "aaflslflsldkalskaaa"
        assertEquals("aa", solution.minWindow("aa", "aa"))
    }

    @Test fun `window at the end`() {
        assertEquals("ba", solution.minWindow("xyzba", "ab"))
    }
}
