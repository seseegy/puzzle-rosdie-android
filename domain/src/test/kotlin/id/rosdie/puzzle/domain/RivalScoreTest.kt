package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.RivalScore
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class RivalScoreTest {
    @Test
    fun `score grows with time and level`() {
        assertEquals(0, RivalScore.scoreAt(RivalScore.Level.PRO, 0))
        assertEquals(80, RivalScore.scoreAt(RivalScore.Level.PRO, 10_000))
        assertTrue(RivalScore.scoreAt(RivalScore.Level.MASTER, 60_000) >
            RivalScore.scoreAt(RivalScore.Level.ROOKIE, 60_000))
    }

    @Test
    fun `burst and lead`() {
        // 30s pro: 30*8 + 50 = 290
        assertEquals(290, RivalScore.scoreAt(RivalScore.Level.PRO, 30_000))
        assertEquals(10, RivalScore.lead(300, RivalScore.Level.PRO, 30_000))
    }
}
