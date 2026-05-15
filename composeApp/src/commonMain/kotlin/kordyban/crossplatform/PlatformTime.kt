package kordyban.crossplatform

import kotlinx.datetime.TimeZone

expect object PlatformTime {
    fun getAvailableZoneIds(): List<String>
    fun getCurrentTimeZone(): TimeZone
}