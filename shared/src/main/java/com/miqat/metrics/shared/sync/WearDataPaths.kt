package com.miqat.metrics.shared.sync

/**
 * Shared Wearable Data Layer paths and capability identifiers used when
 * optionally synchronizing alarms and preferences between phone and watch.
 *
 * The Wear OS app remains standalone; sync is strictly optional.
 */
object WearDataPaths {
    const val ALARMS_SYNC_PATH = "/miqat/alarms"
    const val ALARM_TRIGGER_PATH = "/miqat/alarm/trigger"
    const val ALARM_DISMISS_PATH = "/miqat/alarm/dismiss"
    const val SETTINGS_SYNC_PATH = "/miqat/settings"

    const val CAPABILITY_MOBILE_APP = "miqat_metrics_mobile"
    const val CAPABILITY_WEAR_APP = "miqat_metrics_wear"
}
