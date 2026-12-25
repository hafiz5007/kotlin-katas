package week06_backtracking

/*
 * Problem: 51. N-Queens (LeetCode) — HARD
 *
 * Place n queens on an n x n chessboard such that no two queens attack each other.
 * Return ALL distinct solutions, each as an n-row list of strings using 'Q' and '.'.
 *
 *   n = 4  -> 2 solutions
 *   n = 1  -> [["Q"]]
 *
 * Backtracking per row:
 *   Place queen in column c of current row IF no queen already in column c,
 *   left-diagonal (row - col) or right-diagonal (row + col). Recurse to next
 *   row; backtrack by unmarking. Collect snapshot when row == n.
 *
 * Pattern: Backtracking with 3 constraint sets (cols, diag1, diag2)
 * Time: O(n!), Space: O(n)
 */
class P0051NQueens {
    fun solveNQueens(n: Int): List<List<String>> {
        TODO("Your solution here")
    }
}
