package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.HomeWidgetStatus
import id.rosdie.puzzle.domain.model.HomeWidgetStatus.DailyState
import id.rosdie.puzzle.domain.model.HomeWidgetStatus.Snapshot
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class HomeWidgetStatusTest {

    @Test
    fun `headline follows daily state`() {
        assertEquals("Puzzle harian selesai", HomeWidgetStatus.headline(Snapshot(DailyState.DONE, 3, false, 0)))
        assertEquals("Puzzle harian menunggu", HomeWidgetStatus.headline(Snapshot(DailyState.NOT_STARTED, 0, false, 0)))
    }

    @Test
    fun `play prompt and streak label`() {
        assertTrue(HomeWidgetStatus.showPlayPrompt(Snapshot(DailyState.NOT_STARTED, 0, false, 0)))
        assertFalse(HomeWidgetStatus.showPlayPrompt(Snapshot(DailyState.DONE, 5, false, 0)))
        assertTrue(HomeWidgetStatus.showPlayPrompt(Snapshot(DailyState.DONE, 5, true, 12)))
        assertEquals("5 hari beruntun", HomeWidgetStatus.streakLabel(Snapshot(DailyState.DONE, 5, false, 0)))
        assertEquals("", HomeWidgetStatus.streakLabel(Snapshot(DailyState.DONE, 0, false, 0)))
    }

    @Test
    fun `refresh only on change`() {
        val s = Snapshot(DailyState.IN_PROGRESS, 2, true, 7)
        assertFalse(HomeWidgetStatus.needsRefresh(s, s.copy()))
        assertTrue(HomeWidgetStatus.needsRefresh(s, s.copy(activeMoves = 8)))
        assertTrue(HomeWidgetStatus.needsRefresh(null, s))
    }
}
