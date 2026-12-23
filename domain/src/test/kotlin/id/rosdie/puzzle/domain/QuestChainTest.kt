package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.QuestChain
import org.junit.Assert.assertTrue
import org.junit.Test

class QuestChainTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(QuestChain.percent(2, 5) == 40)
        assertTrue(QuestChain.percent(5, 5) == 100)
        assertTrue(QuestChain.bonusForStage(3) == 60)
        assertTrue(QuestChain.totalBonus(5) == 300)
        assertTrue(QuestChain.label(0, 5) == "start")
        assertTrue(QuestChain.label(5, 5) == "complete")
        assertTrue(QuestChain.label(2, 5) == "going")
    }
}
