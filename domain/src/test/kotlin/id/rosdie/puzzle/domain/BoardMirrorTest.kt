package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.BoardMirror
import org.junit.Assert.assertEquals
import org.junit.Test

class BoardMirrorTest {
    private val board = listOf(1, 2, 3, 4, 5, 6, 7, 8, 0)

    @Test
    fun `mirror flips each row`() {
        assertEquals(listOf(3, 2, 1, 6, 5, 4, 0, 8, 7), BoardMirror.mirrorHorizontal(board, 3))
        assertEquals(board, BoardMirror.mirrorHorizontal(BoardMirror.mirrorHorizontal(board, 3), 3))
    }

    @Test
    fun `rotate turns the board`() {
        assertEquals(listOf(7, 4, 1, 8, 5, 2, 0, 6, 3), BoardMirror.rotate90(board, 3))
        assertEquals(board, BoardMirror.rotate(board, 3, 4))
        assertEquals(BoardMirror.rotate90(board, 3), BoardMirror.rotate(board, 3, 5))
    }

    @Test
    fun `invalid boards pass through`() {
        assertEquals(listOf(1, 2), BoardMirror.mirrorHorizontal(listOf(1, 2), 3))
        assertEquals(board, BoardMirror.rotate90(board, 0))
    }
}
