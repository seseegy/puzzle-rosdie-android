package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.EndgameTrainer
import org.junit.Assert.assertTrue
import org.junit.Test

class EndgameTrainerTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(EndgameTrainer.endgameTiles(3) == listOf(4, 5, 6, 7, 8))
        assertTrue(EndgameTrainer.isEndgame(listOf(1,2,3,7,8,6,4,5,0), 3))
        assertTrue(!EndgameTrainer.isEndgame(listOf(2,1,3,4,5,6,7,8,0), 3))
        assertTrue(EndgameTrainer.endgamePercent(listOf(1,2,3,4,5,6,7,8,0), 3) == 100)
        assertTrue(EndgameTrainer.drillLevel(4) == "classic")
        assertTrue(EndgameTrainer.drillLevel(6) == "expert")
    }
}
