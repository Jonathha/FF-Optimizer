package com.example.security

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Test

/** A conta do cookie precisa ser idêntica à de integrity_guard.cpp (vetor gerado pelo teste nativo de host). */
class NativeGuardCookieTest {
    @Test
    fun matchesNativeVector() {
        val expected = java.lang.Long.parseUnsignedLong("14199390403232221346")
        assertEquals(expected, NativeGuard.expectedCookie(123456789L, 987654321L, 1L))
    }

    @Test
    fun cookieDependsOnNonceAndVerdict() {
        val ok = NativeGuard.expectedCookie(7L, 11L, 1L)
        assertNotEquals(ok, NativeGuard.expectedCookie(7L, 12L, 1L))
        assertNotEquals(ok, NativeGuard.expectedCookie(7L, 11L, 0L))
        assertNotEquals(ok, NativeGuard.expectedCookie(8L, 11L, 1L))
    }
}
