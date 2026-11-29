package week05_backtracking

/*
 * Problem: 79. Word Search (LeetCode)
 *
 * Given an `m x n` grid of characters `board` and a string `word`,
 * return true if `word` exists in the grid.
 *
 * The word can be constructed from letters of SEQUENTIALLY ADJACENT cells,
 * where adjacent cells are horizontally or vertically neighbouring. The
 * same letter cell may NOT be used more than once.
 *
 *   board = [["A","B","C","E"],
 *            ["S","F","C","S"],
 *            ["A","D","E","E"]], word = "ABCCED"
 *   Output: true
 *
 *   board = [["A","B","C","E"],
 *            ["S","F","C","S"],
 *            ["A","D","E","E"]], word = "SEE"
 *   Output: true
 *
 *   board = [["A","B","C","E"],
 *            ["S","F","C","S"],
 *            ["A","D","E","E"]], word = "ABCB"
 *   Output: false
 *
 * Grid DFS + backtracking:
 *   For each cell matching word[0], DFS in 4 directions.
 *   Mark cell as visited (e.g., temporarily set to '#') then restore on backtrack.
 *
 * Pattern: Grid DFS with backtracking
 * Time: O(m * n * 4^L) where L = word length
 */
class P0079WordSearch {
    fun exist(board: Array<CharArray>, word: String): Boolean {
        TODO("Your solution here")
    }
}
