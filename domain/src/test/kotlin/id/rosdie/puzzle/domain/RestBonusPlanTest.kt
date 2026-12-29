package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.RestBonusPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class RestBonusPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(RestBonusPlan.bonus(2) == 0)
        assertTrue(RestBonusPlan.bonus(8) == 20)
        assertTrue(RestBonusPlan.bonus(30) == 60)
        assertTrue(RestBonusPlan.label(30) == "BACK")
    }
}
