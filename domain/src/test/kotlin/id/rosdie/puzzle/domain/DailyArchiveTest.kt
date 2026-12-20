package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.DailyArchive
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class DailyArchiveTest {

    @Test
    fun `valid keys pass and invalid keys fail`() {
        assertTrue(DailyArchive.isValidKey(20261220))
        assertTrue(DailyArchive.isValidKey(20240229))
        assertFalse(DailyArchive.isValidKey(20260229))
        assertFalse(DailyArchive.isValidKey(20261301))
        assertFalse(DailyArchive.isValidKey(20261232))
        assertFalse(DailyArchive.isValidKey(20261200))
        assertFalse(DailyArchive.isValidKey(19991231))
        assertFalse(DailyArchive.isValidKey(0))
    }

    @Test
    fun `future keys are not playable`() {
        assertTrue(DailyArchive.isPlayable(20261220, 20261220))
        assertTrue(DailyArchive.isPlayable(20261219, 20261220))
        assertFalse(DailyArchive.isPlayable(20261221, 20261220))
        assertFalse(DailyArchive.isPlayable(20270101, 20261220))
    }

    @Test
    fun `days ago crosses months and years`() {
        assertEquals(0, DailyArchive.daysAgo(20261220, 20261220))
        assertEquals(1, DailyArchive.daysAgo(20261219, 20261220))
        assertEquals(30, DailyArchive.daysAgo(20261120, 20261220))
        assertEquals(365, DailyArchive.daysAgo(20251220, 20261220))
        assertEquals(366, DailyArchive.daysAgo(20231231, 20241231))
    }
}
