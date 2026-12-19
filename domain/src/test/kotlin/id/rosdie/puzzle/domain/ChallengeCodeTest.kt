package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.ChallengeCode
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ChallengeCodeTest {

    @Test
    fun `encode then decode returns the same challenge`() {
        val tiles = listOf(1, 2, 3, 4, 5, 6, 7, 0, 8)
        val code = ChallengeCode.encode(3, tiles, 25)
        val decoded = ChallengeCode.decode(code)
        assertEquals(3, decoded?.size)
        assertEquals(tiles, decoded?.tiles)
        assertEquals(25, decoded?.targetMoves)
    }

    @Test
    fun `round trip works for every grid size`() {
        for (size in 2..6) {
            val n = size * size
            // Papan selesai dengan dua tile terakhir ditukar lewat kotak kosong:
            // geser tile terakhir ke kotak kosong (satu gerakan valid, tetap solvable).
            val tiles = MutableList(n) { if (it == n - 1) 0 else it + 1 }
            tiles[n - 1] = n - 1
            tiles[n - 2] = 0
            val decoded = ChallengeCode.decode(ChallengeCode.encode(size, tiles, 100))
            assertEquals(size, decoded?.size)
            assertEquals(tiles, decoded?.tiles)
            assertEquals(100, decoded?.targetMoves)
        }
    }

    @Test
    fun `decode ignores case dashes and spaces`() {
        val code = ChallengeCode.encode(2, listOf(1, 2, 0, 3), 8)
        assertTrue(ChallengeCode.isValid(code.lowercase()))
        assertTrue(ChallengeCode.isValid(code.replace("-", "")))
        assertTrue(ChallengeCode.isValid("  $code  "))
    }

    @Test
    fun `unsolvable and solved boards are rejected`() {
        // 2 dan 1 tertukar di 3x3: inversi ganjil, tidak solvable.
        assertNull(ChallengeCode.decode(ChallengeCode.encode(3, listOf(2, 1, 3, 4, 5, 6, 7, 8, 0), 20)))
        // Papan yang sudah selesai bukan tantangan.
        assertNull(ChallengeCode.decode(ChallengeCode.encode(3, listOf(1, 2, 3, 4, 5, 6, 7, 8, 0), 20)))
    }

    @Test
    fun `tampered codes are rejected`() {
        val code = ChallengeCode.encode(3, listOf(1, 2, 3, 4, 5, 6, 7, 0, 8), 25)
        val tampered = code.dropLast(1) + if (code.last() == '0') '1' else '0'
        assertNull(ChallengeCode.decode(tampered))
        assertNull(ChallengeCode.decode(""))
        assertNull(ChallengeCode.decode("RSDC-XXXX"))
        assertFalse(ChallengeCode.isValid("bukan kode"))
    }

    @Test
    fun `suggested target is twice the manhattan lower bound`() {
        // Jarak Manhattan 1 -> target minimum 5.
        assertEquals(5, ChallengeCode.suggestedTargetMoves(3, listOf(1, 2, 3, 4, 5, 6, 7, 0, 8)))
        // Jarak Manhattan 10 -> target 20.
        assertEquals(20, ChallengeCode.suggestedTargetMoves(3, listOf(2, 3, 1, 5, 6, 4, 8, 7, 0)))
    }
}
