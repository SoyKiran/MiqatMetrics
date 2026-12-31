package com.miqat.metrics.shared.model

/**
 * Represents a user-configured alarm that can be displayed on the phone
 * and optionally mirrored to the Wear OS watch.
 */
data class SharedAlarm(
    val id: String,
    val label: String,
    val hour: Int,
    val minute: Int,
    val enabled: Boolean = true,
    val showOnWatch: Boolean = true,
) {
    init {
        require(id.isNotBlank()) { "Alarm id must not be blank" }
        require(hour in 0..23) { "Hour must be in 0..23, was $hour" }
        require(minute in 0..59) { "Minute must be in 0..59, was $minute" }
    }

    fun formattedTime(): String = "%02d:%02d".format(hour, minute)
}
