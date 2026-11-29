package week05_backtracking

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class P0079WordSearchTest {
    private val solution = P0079WordSearch()

    private fun board() = arrayOf(
        charArrayOf('A', 'B', 'C', 'E'),
        charArrayOf('S', 'F', 'C', 'S'),
        charArrayOf('A', 'D', 'E', 'E')
    )

    @Test fun `classic ABCCED present`() {
        assertEquals(true, solution.exist(board(), "ABCCED"))
    }

    @Test fun `SEE present via multiple paths`() {
        assertEquals(true, solution.exist(board(), "SEE"))
    }

    @Test fun `ABCB not present cannot reuse B`() {
        assertEquals(false, solution.exist(board(), "ABCB"))
    }

    @Test fun `single cell matches single char`() {
        val b = arrayOf(charArrayOf('A'))
        assertEquals(true, solution.exist(b, "A"))
    }

    @Test fun `single cell does not match different char`() {
        val b = arrayOf(charArrayOf('A'))
        assertEquals(false, solution.exist(b, "B"))
    }

    @Test fun `word longer than board returns false`() {
        val b = arrayOf(charArrayOf('A', 'B'))
        assertEquals(false, solution.exist(b, "ABC"))
    }
}
