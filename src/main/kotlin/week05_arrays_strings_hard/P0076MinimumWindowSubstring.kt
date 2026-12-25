package week05_arrays_strings_hard

/*
 * Problem: 76. Minimum Window Substring (LeetCode) — HARD
 *
 * Given two strings `s` and `t` of lengths m and n respectively, return the
 * MINIMUM WINDOW SUBSTRING of s such that every character in t (INCLUDING
 * DUPLICATES) is included in the window. If there is no such substring,
 * return the empty string "".
 *
 * The testcases will be generated such that the answer is UNIQUE.
 *
 *   s = "ADOBECODEBANC", t = "ABC"   -> "BANC"
 *   s = "a", t = "a"                 -> "a"
 *   s = "a", t = "aa"                -> ""  (not enough 'a' in s)
 *
 * Sliding window with two hashmaps:
 *   1. Build frequency map `need` for t.
 *   2. Expand right pointer, decrementing counts in a `have` window map.
 *   3. When window contains all required chars, contract from the left to
 *      minimise while still valid. Track best window seen.
 *
 * Interview trick: track `formed` counter (how many unique chars satisfy
 * their required count) rather than comparing maps each iteration.
 *
 * Pattern: Sliding window with "formed" counter
 * Time: O(m + n), Space: O(alphabet)
 */
class P0076MinimumWindowSubstring {
    fun minWindow(s: String, t: String): String {
        TODO("Your solution here")
    }
}
