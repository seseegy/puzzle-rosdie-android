package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.AccuracyGrade
import org.junit.Assert.assertTrue
import org.junit.Test

class AccuracyGradeTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(AccuracyGrade.percent(19, 20) == 95)
        assertTrue(AccuracyGrade.grade(19, 20) == "S")
        assertTrue(AccuracyGrade.grade(17, 20) == "A")
        assertTrue(AccuracyGrade.grade(1, 2) == "C")
        assertTrue(AccuracyGrade.grade(0, 0) == "D")
        assertTrue(AccuracyGrade.isPerfect(20, 20))
        assertTrue(AccuracyGrade.maxMistakesForA(20) == 3)
    }
}
