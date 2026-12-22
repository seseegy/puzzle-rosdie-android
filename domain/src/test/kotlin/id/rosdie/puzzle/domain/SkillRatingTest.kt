package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.SkillRating
import org.junit.Assert.assertTrue
import org.junit.Test

class SkillRatingTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(kotlin.math.abs(SkillRating.expected(1200, 1200) - 0.5) < 0.001)
        assertTrue(SkillRating.update(1200, 1200, 1.0) == 1216)
        assertTrue(SkillRating.update(1200, 1200, 0.0) == 1184)
        assertTrue(SkillRating.update(1200, 1200, 0.5) == 1200)
        assertTrue(SkillRating.title(900) == "rookie")
        assertTrue(SkillRating.title(2300) == "grandmaster")
        assertTrue(SkillRating.update(2990, 400, 1.0) <= SkillRating.MAX)
    }
}
