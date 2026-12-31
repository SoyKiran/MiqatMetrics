package com.miqat.metrics.shared.model

import com.miqat.metrics.shared.sync.WearDataPaths
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SharedAlarmTest {

    @Test
    fun formattedTime_padsSingleDigits() {
        val alarm = SharedAlarm(
            id = "fajr-1",
            label = "İmsak",
            hour = 5,
            minute = 7,
        )
        assertEquals("05:07", alarm.formattedTime())
        assertTrue(alarm.enabled)
        assertTrue(alarm.showOnWatch)
    }

    @Test(expected = IllegalArgumentException::class)
    fun invalidHour_throws() {
        SharedAlarm(id = "bad", label = "Bad", hour = 24, minute = 0)
    }

    @Test(expected = IllegalArgumentException::class)
    fun invalidMinute_throws() {
        SharedAlarm(id = "bad", label = "Bad", hour = 12, minute = 60)
    }

    @Test
    fun dataPaths_startWithSlash() {
        assertTrue(WearDataPaths.ALARMS_SYNC_PATH.startsWith("/"))
        assertTrue(WearDataPaths.ALARM_TRIGGER_PATH.startsWith("/"))
        assertTrue(WearDataPaths.ALARM_DISMISS_PATH.startsWith("/"))
        assertTrue(WearDataPaths.SETTINGS_SYNC_PATH.startsWith("/"))
    }
}
