package week05_backtracking

/*
 * Problem: 51. N-Queens (LeetCode) — HARD
 *
 * The n-queens puzzle is the problem of placing n queens on an n x n
 * chessboard such that no two queens attack each other.
 *
 * Given an integer `n`, return ALL distinct solutions to the n-queens
 * puzzle. You may return the answer in any order.
 *
 * Each solution contains a distinct board configuration of the n-queens'
 * placement, where 'Q' and '.' both indicate a queen and an empty space,
 * respectively.
 *
 *   n = 4
 *   Output: [
 *     [".Q..",
 *      "...Q",
 *      "Q...",
 *      "..Q."],
 *     ["..Q.",
 *      "Q...",
 *      "...Q",
 *      ".Q.."]
 *   ]
 *
 *   n = 1
 *   Output: [["Q"]]
 *
 * Backtracking per row:
 *   Place queen in column c of current row IF no queen already in column c,
 *   left-diagonal (row - col) or right-diagonal (row + col). Recurse to next
 *   row; backtrack by unmarking. Collect snapshot when row == n.
 *
 * Pattern: Backtracking with 3 constraint sets (cols, diag1, diag2)
 * Time: O(n!), Space: O(n) recursion depth
 */
class P0051NQueens {
    fun solveNQueens(n: Int): List<List<String>> {
        TODO("Your solution here")
    }
}
