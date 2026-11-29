package week05_backtracking

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class P0051NQueensTest {
    private val solution = P0051NQueens()

    @Test fun `n equals 1`() {
        val expected = listOf(listOf("Q"))
        assertEquals(expected, solution.solveNQueens(1))
    }

    @Test fun `n equals 2 has no solution`() {
        assertEquals(emptyList(), solution.solveNQueens(2))
    }

    @Test fun `n equals 3 has no solution`() {
        assertEquals(emptyList(), solution.solveNQueens(3))
    }

    @Test fun `n equals 4 has 2 solutions`() {
        val result = solution.solveNQueens(4)
        assertEquals(2, result.size)
        // Each solution must be 4 rows of 4 chars
        for (board in result) {
            assertEquals(4, board.size)
            for (row in board) assertEquals(4, row.length)
        }
    }

    @Test fun `n equals 5 has 10 solutions`() {
        assertEquals(10, solution.solveNQueens(5).size)
    }

    @Test fun `n equals 6 has 4 solutions`() {
        assertEquals(4, solution.solveNQueens(6).size)
    }

    @Test fun `every solution has exactly n queens`() {
        val result = solution.solveNQueens(5)
        for (board in result) {
            val queenCount = board.sumOf { row -> row.count { it == 'Q' } }
            assertEquals(5, queenCount)
        }
    }
}
