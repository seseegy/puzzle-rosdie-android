package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.PracticePlaylist
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class PracticePlaylistTest {
    @Test
    fun `advance walks the queue`() {
        var p = PracticePlaylist(listOf("a", "b"))
        assertEquals("a", p.current)
        assertEquals(0, p.percent())
        p = p.advance()
        assertEquals("b", p.current)
        assertEquals(50, p.percent())
        p = p.advance()
        assertTrue(p.finished)
        assertNull(p.current)
        assertEquals(100, p.percent())
        assertEquals(p, p.advance())
    }

    @Test
    fun `warm up grows with size`() {
        assertEquals(3, PracticePlaylist.warmUp(3).drills.size)
        assertEquals(5, PracticePlaylist.warmUp(6).drills.size)
        assertFalse(PracticePlaylist.warmUp(4).finished)
    }
}
