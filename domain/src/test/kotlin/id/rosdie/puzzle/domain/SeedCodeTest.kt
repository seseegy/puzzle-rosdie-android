package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.engine.SeedCode
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class SeedCodeTest {

    @Test
    fun `encode then parse returns the same seed`() {
        for (seed in listOf(0L, 1L, -1L, 42L, Long.MAX_VALUE, Long.MIN_VALUE, 0x123456789ABCDEFL, -987654321L)) {
            assertEquals(seed, SeedCode.parse(SeedCode.encode(seed)))
        }
    }

    @Test
    fun `code has prefix and fixed length`() {
        val code = SeedCode.encode(12345L)
        assertTrue(code.startsWith("RSD-"))
        assertEquals(18, code.length)
    }

    @Test
    fun `parse ignores case dashes and spaces`() {
        val seed = 777L
        val code = SeedCode.encode(seed)
        assertEquals(seed, SeedCode.parse(code.lowercase()))
        assertEquals(seed, SeedCode.parse(code.replace("-", "")))
        assertEquals(seed, SeedCode.parse("  ${code.lowercase()}  "))
        assertEquals(seed, SeedCode.parse(code.removePrefix("RSD-")))
    }

    @Test
    fun `plain number is a raw seed`() {
        assertEquals(20261220L, SeedCode.parse("20261220"))
        assertEquals(-5L, SeedCode.parse("-5"))
    }

    @Test
    fun `invalid codes are rejected`() {
        assertNull(SeedCode.parse(""))
        assertNull(SeedCode.parse("RSD-"))
        assertNull(SeedCode.parse("RSD-!!!!!!!!!!!!!"))
        assertNull(SeedCode.parse("bukan kode"))
        assertFalse(SeedCode.isValid("RSD-0000000000000"))
    }

    @Test
    fun `checksum catches a changed character`() {
        val code = SeedCode.encode(424242L)
        val tampered = code.dropLast(1) + if (code.last() == '0') '1' else '0'
        assertNull(SeedCode.parse(tampered))
    }
}
