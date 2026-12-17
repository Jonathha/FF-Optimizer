package com.example.data.logs

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ActiveAppsCollectorTest {
    @Test
    fun restrictsMonitoringToTargetFreeFirePackages() {
        assertEquals(
            setOf("com.dts.freefireth", "com.dts.freefiremax"),
            ActiveAppsCollector.TARGET_PACKAGES.keys
        )
        assertTrue("com.android.chrome" !in ActiveAppsCollector.TARGET_PACKAGES)
    }

    @Test
    fun parsesTopResumedPackageAndElapsedTime() {
        val sample = "topResumedActivity=ActivityRecord{123 u0 com.dts.freefireth/.FFMainActivity t45}"
        assertEquals("com.dts.freefireth", ActiveAppsCollector.parseTopResumedPackage(sample))
        assertEquals(90_000L, ActiveAppsCollector.parseElapsed("01:30"))
        assertEquals(3_661_000L, ActiveAppsCollector.parseElapsed("01:01:01"))
    }
}
