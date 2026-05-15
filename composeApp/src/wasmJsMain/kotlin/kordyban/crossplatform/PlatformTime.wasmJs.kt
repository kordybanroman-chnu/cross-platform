package kordyban.crossplatform

import co.touchlab.kermit.Logger
import kotlinx.datetime.TimeZone

actual object PlatformTime {
    actual fun getAvailableZoneIds(): List<String> {
        return try {
            TimeZone.availableZoneIds.toList()
        } catch (e: Exception) {
            Logger.e(e) { "Web PlatformTime: Failed to load available timezones. Returning fallbacks." }
            listOf("UTC", "Europe/Kyiv", "America/New_York", "Europe/London", "Asia/Tokyo")
        }
    }

    actual fun getCurrentTimeZone(): TimeZone {
        return try {
            TimeZone.currentSystemDefault()
        } catch (e: Exception) {
            Logger.e(e) { "Web PlatformTime: Failed to detect current timezone. Falling back to UTC." }
            TimeZone.UTC
        }
    }
}