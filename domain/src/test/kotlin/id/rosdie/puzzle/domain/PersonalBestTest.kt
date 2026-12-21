package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.PersonalBest
import id.rosdie.puzzle.domain.model.PersonalBest.Record
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PersonalBestTest {

    @Test
    fun `first result is always a best`() {
        assertTrue(PersonalBest.isNewBest(Record(50, 1000), null))
        assertEquals(Record(50, 1000), PersonalBest.updated(Record(50, 1000), null))
    }

    @Test
    fun `fewer moves wins then faster time`() {
        val best = Record(50, 1000)
        assertTrue(PersonalBest.isNewBest(Record(49, 5000), best))
        assertFalse(PersonalBest.isNewBest(Record(51, 100), best))
        assertTrue(PersonalBest.isNewBest(Record(50, 900), best))
        assertFalse(PersonalBest.isNewBest(Record(50, 1000), best))
    }

    @Test
    fun `delta sign`() {
        assertEquals(-5, PersonalBest.moveDelta(Record(45, 0), Record(50, 0)))
        assertEquals(0, PersonalBest.moveDelta(Record(45, 0), null))
    }
}
