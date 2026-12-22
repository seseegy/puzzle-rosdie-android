package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.DailyQuest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DailyQuestTest {
    @Test
    fun `three quests per day are stable`() {
        val a = DailyQuest.questsFor(20000)
        assertEquals(3, a.size)
        assertEquals(a, DailyQuest.questsFor(20000))
    }

    @Test
    fun `progress and reward`() {
        val q = DailyQuest.Quest(DailyQuest.Kind.SOLVE_BOARDS, 3)
        assertTrue(q.advance(3).done)
        assertEquals(3, q.advance(99).progress)
        assertEquals(100, DailyQuest.reward(listOf(q.advance(3))))
        assertEquals(0, DailyQuest.reward(listOf(q)))
    }
}
