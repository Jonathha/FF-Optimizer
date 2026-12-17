package com.example.license

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class CreditsClientTest {
    @Test
    fun formatDisplayBalanceUses99PlusOnlyAtOrAbove99() {
        assertEquals("99+", CreditsClient.formatDisplayBalance(150))
        assertEquals("99+", CreditsClient.formatDisplayBalance(99))
        assertEquals("98", CreditsClient.formatDisplayBalance(98))
        assertEquals("0", CreditsClient.formatDisplayBalance(0))
    }

    @Test
    fun parseServerResponseReadsRealBalanceAndInsufficientCredits() {
        val okJson = JSONObject()
            .put("success", true)
            .put("balance", 150)
            .put("maxBalance", 300)
            .put("displayBalance", "99+")
        val ok = CreditsClient.parseServerResponse(200, okJson, isConsume = false)
        assertTrue(ok.ok)
        assertEquals(150, ok.balance)
        assertEquals(300, ok.maxBalance)
        assertEquals("99+", ok.displayBalance)
        assertFalse(ok.insufficientCredits)

        val deniedJson = JSONObject()
            .put("success", false)
            .put("code", "INSUFFICIENT_CREDITS")
            .put("balance", 0)
            .put("maxBalance", 300)
            .put("displayBalance", "0")
            .put("message", "Créditos insuficientes.")
        val denied = CreditsClient.parseServerResponse(402, deniedJson, isConsume = true)
        assertFalse(denied.ok)
        assertTrue(denied.insufficientCredits)
        assertEquals(0, denied.balance)
        assertEquals("0", denied.displayBalance)
    }

    @Test
    fun fetchBalanceWithoutLicenseDoesNotFake99Plus() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val result = CreditsClient.fetchBalance(context)
        assertFalse(result.ok)
        assertEquals("Sem licença", result.displayBalance)
    }
}
