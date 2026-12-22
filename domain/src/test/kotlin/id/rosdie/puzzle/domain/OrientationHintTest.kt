package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.OrientationHint
import org.junit.Assert.assertTrue
import org.junit.Test

class OrientationHintTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(OrientationHint.layout(400, 800, 4) == OrientationHint.Layout.STACKED)
        assertTrue(OrientationHint.layout(900, 500, 4) == OrientationHint.Layout.SIDE_BY_SIDE)
        assertTrue(OrientationHint.layout(650, 400, 6) == OrientationHint.Layout.COMPACT)
        assertTrue(OrientationHint.maxBoardDp(400, 800) == 368)
        assertTrue(OrientationHint.tileDp(400, 800, 4) == 92)
        assertTrue(OrientationHint.touchFriendly(400, 800, 4))
        assertTrue(!OrientationHint.touchFriendly(300, 500, 6))
    }
}
