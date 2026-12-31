package com.miqat.metrics

import com.miqat.metrics.shared.model.SharedAlarm
import org.junit.Assert.assertEquals
import org.junit.Test

class WearSmokeTest {

    @Test
    fun sharedModule_isAccessibleFromWear() {
        val alarm = SharedAlarm(
            id = "wear-1",
            label = "Sabah",
            hour = 6,
            minute = 30,
        )
        assertEquals("06:30", alarm.formattedTime())
    }
}
