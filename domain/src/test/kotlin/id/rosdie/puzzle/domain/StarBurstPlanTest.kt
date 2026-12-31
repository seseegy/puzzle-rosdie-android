package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.StarBurstPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class StarBurstPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(StarBurstPlan.particles(3) == 60)
        assertTrue(StarBurstPlan.particles(1) == 20)
        assertTrue(StarBurstPlan.particles(0) == 0)
        assertTrue(StarBurstPlan.rings(9) == 3)
    }
}
