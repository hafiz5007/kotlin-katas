package week05_backtracking

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class P0131PalindromePartitioningTest {
    private val solution = P0131PalindromePartitioning()

    private fun normalise(result: List<List<String>>): Set<List<String>> = result.toSet()

    @Test fun `classic aab`() {
        val expected = listOf(
            listOf("a", "a", "b"),
            listOf("aa", "b")
        )
        assertEquals(normalise(expected), normalise(solution.partition("aab")))
    }

    @Test fun `single char`() {
        val expected = listOf(listOf("a"))
        assertEquals(normalise(expected), normalise(solution.partition("a")))
    }

    @Test fun `aaa gives four partitions`() {
        val expected = listOf(
            listOf("a", "a", "a"),
            listOf("a", "aa"),
            listOf("aa", "a"),
            listOf("aaa")
        )
        assertEquals(normalise(expected), normalise(solution.partition("aaa")))
    }

    @Test fun `all distinct chars only single-char partition`() {
        // "abc" -> only [[a, b, c]] (no multi-char palindromes)
        val expected = listOf(listOf("a", "b", "c"))
        assertEquals(normalise(expected), normalise(solution.partition("abc")))
    }

    @Test fun `every partition is palindromic`() {
        val result = solution.partition("aabb")
        for (partition in result) {
            for (piece in partition) {
                assertEquals(piece, piece.reversed())
            }
        }
    }
}
