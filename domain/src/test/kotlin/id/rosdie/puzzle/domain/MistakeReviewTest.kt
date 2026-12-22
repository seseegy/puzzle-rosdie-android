package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.MistakeReview
import org.junit.Assert.assertTrue
import org.junit.Test

class MistakeReviewTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(MistakeReview.classify(-2) == MistakeReview.Kind.GREAT)
        assertTrue(MistakeReview.classify(1) == MistakeReview.Kind.MISTAKE)
        assertTrue(MistakeReview.classify(3) == MistakeReview.Kind.BLUNDER)
        assertTrue(MistakeReview.accuracy(listOf(-1, -1, 1, 0)) == 50)
        assertTrue(MistakeReview.accuracy(emptyList()) == 100)
        assertTrue(MistakeReview.worstIndex(listOf(-1, 3, 2)) == 1)
        assertTrue(MistakeReview.worstIndex(listOf(-1, 0)) == -1)
        assertTrue(MistakeReview.summarize(listOf(-1, -1, 2))[MistakeReview.Kind.GOOD] == 2)
    }
}
