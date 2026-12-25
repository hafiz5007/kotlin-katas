package week05_arrays_strings_hard

/*
 * ⚠️ SPACED REPETITION — RE-SOLVE FROM SCRATCH.
 *
 * You solved this in Week 1 as week01_arrays_hashmaps/P0003LongestSubstring.kt.
 * This Week 5 version is a DELIBERATE re-solve: sit down, do not peek at your
 * Week 1 solution, and solve it again from memory + intuition.
 *
 * After solving, open the Week 1 file and compare approaches. If you forgot
 * a technique (e.g., sliding-window index map), that's the exact gap this
 * exercise is designed to catch.
 *
 * ────────────────────────────────────────────────────────────────────────
 *
 * Problem: 3. Longest Substring Without Repeating Characters (LeetCode)
 *
 * Given a string `s`, find the length of the longest substring without
 * repeating characters.
 *
 *   s = "abcabcbb"   -> 3   ("abc")
 *   s = "bbbbb"      -> 1   ("b")
 *   s = "pwwkew"     -> 3   ("wke")
 *   s = ""           -> 0
 *
 * Classic sliding window:
 *   Maintain left pointer + a hashmap of char -> last seen index.
 *   On repeat within the window, advance left past the previous occurrence.
 *
 * Pattern: Sliding window with index map
 * Time: O(n), Space: O(min(n, alphabet size))
 */
class P0003LongestSubstring {
    fun lengthOfLongestSubstring(s: String): Int {
        TODO("Your solution here — do NOT peek at Week 1 file")
    }
}
