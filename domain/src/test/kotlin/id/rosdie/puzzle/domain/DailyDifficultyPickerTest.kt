package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.DailyDifficultyPicker
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DailyDifficultyPickerTest {
    @Test
    fun `sizes grow with level`() {
        assertEquals(3, DailyDifficultyPicker.boardSize(DailyDifficultyPicker.Level.EASY))
        assertEquals(6, DailyDifficultyPicker.boardSize(DailyDifficultyPicker.Level.EXPERT))
        assertTrue(DailyDifficultyPicker.scrambleMoves(DailyDifficultyPicker.Level.HARD) >
            DailyDifficultyPicker.scrambleMoves(DailyDifficultyPicker.Level.NORMAL))
    }

    @Test
    fun `seed differs per level`() {
        val a = DailyDifficultyPicker.seed(20000, DailyDifficultyPicker.Level.EASY)
        val b = DailyDifficultyPicker.seed(20000, DailyDifficultyPicker.Level.HARD)
        assertTrue(a != b)
        assertEquals(a, DailyDifficultyPicker.seed(20000, DailyDifficultyPicker.Level.EASY))
    }

    @Test
    fun `recommendation follows average`() {
        assertEquals(DailyDifficultyPicker.Level.HARD, DailyDifficultyPicker.recommended(50))
        assertEquals(DailyDifficultyPicker.Level.EASY, DailyDifficultyPicker.recommended(200))
        assertEquals(DailyDifficultyPicker.Level.NORMAL, DailyDifficultyPicker.recommended(0))
    }
}
