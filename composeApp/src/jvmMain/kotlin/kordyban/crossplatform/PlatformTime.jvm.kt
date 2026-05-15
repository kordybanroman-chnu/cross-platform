package kordyban.crossplatform

import kotlinx.datetime.TimeZone

actual object PlatformTime {
    actual fun getAvailableZoneIds(): List<String> = TimeZone.availableZoneIds.toList()
    actual fun getCurrentTimeZone(): TimeZone = TimeZone.currentSystemDefault()
}