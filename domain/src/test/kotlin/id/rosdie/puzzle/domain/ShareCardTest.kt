package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.ShareCard
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ShareCardTest {

    @Test
    fun `board fits inside the canvas with room for text`() {
        val board = ShareCard.boardRect()
        assertEquals(640, board.width)
        assertTrue(board.right <= ShareCard.CANVAS)
        assertTrue(board.bottom < ShareCard.CANVAS)
        assertTrue(board.top >= 200)
    }

    @Test
    fun `tiles stay inside the board and do not overlap`() {
        for (size in 2..6) {
            val rects = (0 until size * size).map { ShareCard.tileRect(it, size) }
            val board = ShareCard.boardRect()
            for (rect in rects) {
                assertTrue(rect.left >= board.left)
                assertTrue(rect.top >= board.top)
                assertTrue(rect.right <= board.right)
                assertTrue(rect.bottom <= board.bottom)
                assertTrue(rect.width > 0)
            }
            for (i in rects.indices) {
                for (j in i + 1 until rects.size) {
                    val a = rects[i]
                    val b = rects[j]
                    val overlap = a.left < b.right && b.left < a.right && a.top < b.bottom && b.top < a.bottom
                    assertTrue("size $size tiles $i and $j overlap", !overlap)
                }
            }
        }
    }

    @Test
    fun `star line and stat line format`() {
        assertEquals("★★★", ShareCard.starLine(3))
        assertEquals("★☆☆", ShareCard.starLine(1))
        assertEquals("☆☆☆", ShareCard.starLine(0))
        assertEquals("★★★", ShareCard.starLine(9))
        assertEquals("Langkah: 42", ShareCard.statLine("Langkah", "42"))
    }
}
