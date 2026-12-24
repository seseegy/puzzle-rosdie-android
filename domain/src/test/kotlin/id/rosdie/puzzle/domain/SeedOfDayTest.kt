package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.SeedOfDay
import org.junit.Assert.assertTrue
import org.junit.Test

class SeedOfDayTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(SeedOfDay.seed(100L, 4) == 100308L)
        assertTrue(SeedOfDay.code(100L, 4) == "D100-4")
        assertTrue(SeedOfDay.seed(100L, 3) != SeedOfDay.seed(100L, 4))
        assertTrue(SeedOfDay.sameSeed(100L, 100L, 4) && !SeedOfDay.sameSeed(100L, 101L, 4))
        assertTrue(SeedOfDay.code(5L, 9) == "D5-6")
    }
}
