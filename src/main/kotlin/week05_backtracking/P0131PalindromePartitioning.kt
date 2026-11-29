package week05_backtracking

/*
 * Problem: 131. Palindrome Partitioning (LeetCode)
 *
 * Given a string `s`, partition `s` such that every substring of the
 * partition is a palindrome. Return all possible palindrome partitioning
 * of `s`.
 *
 *   s = "aab"
 *   Output: [["a", "a", "b"], ["aa", "b"]]
 *
 *   s = "a"
 *   Output: [["a"]]
 *
 *   s = "aaa"
 *   Output: [["a", "a", "a"], ["a", "aa"], ["aa", "a"], ["aaa"]]
 *
 * Backtracking + palindrome check:
 *   For each starting index, try every prefix. If prefix is a palindrome,
 *   recurse on the remainder. Collect the partition when you reach end.
 *
 * Pattern: Partition DFS with validation
 * Time: O(n * 2^n), Space: O(n) recursion depth
 */
class P0131PalindromePartitioning {
    fun partition(s: String): List<List<String>> {
        TODO("Your solution here")
    }
}
