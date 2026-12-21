package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.SessionSummary
import id.rosdie.puzzle.domain.model.SessionSummary.Game
import org.junit.Assert.assertEquals
import org.junit.Test

class SessionSummaryTest {

    @Test
    fun `summary aggregates games`() {
        val s = SessionSummary.summarize(listOf(
            Game(40, 60_000, true, 3),
            Game(60, 90_000, true, 2),
            Game(10, 5_000, false, 0),
        ))
        assertEquals(3, s.games)
        assertEquals(2, s.solved)
        assertEquals(110, s.totalMoves)
        assertEquals(155_000L, s.totalMs)
        assertEquals(3, s.bestStars)
        assertEquals(50f, s.avgMovesPerSolved, 0.01f)
    }

    @Test
    fun `empty session`() {
        val s = SessionSummary.summarize(emptyList())
        assertEquals(0, s.games)
        assertEquals(0f, s.avgMovesPerSolved, 0.01f)
        assertEquals(66, SessionSummary.winPercent(listOf(Game(1, 1, true, 1), Game(1, 1, true, 1), Game(1, 1, false, 0))))
        assertEquals(0, SessionSummary.winPercent(emptyList()))
    }
}
