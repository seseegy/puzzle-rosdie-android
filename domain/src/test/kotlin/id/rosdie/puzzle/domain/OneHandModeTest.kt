package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.OneHandMode
import id.rosdie.puzzle.domain.model.OneHandMode.Side
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class OneHandModeTest {

    @Test
    fun `board shrinks and shifts`() {
        assertEquals(1.0f, OneHandMode.boardWidthFraction(Side.OFF), 0.001f)
        assertEquals(0.78f, OneHandMode.boardWidthFraction(Side.RIGHT), 0.001f)
        assertEquals(0.11f, OneHandMode.horizontalShift(Side.RIGHT), 0.001f)
        assertEquals(-0.11f, OneHandMode.horizontalShift(Side.LEFT), 0.001f)
    }

    @Test
    fun `thumb reach is bottom thumb corner`() {
        assertTrue(OneHandMode.inThumbReach(15, 4, Side.RIGHT))
        assertFalse(OneHandMode.inThumbReach(0, 4, Side.RIGHT))
        assertTrue(OneHandMode.inThumbReach(12, 4, Side.LEFT))
        assertTrue(OneHandMode.inThumbReach(0, 4, Side.OFF))
    }
}
