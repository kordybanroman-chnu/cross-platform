package kordyban.crossplatform

import kotlin.time.Clock
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime

interface DateTimeManager {
    fun getCurrentTime(): LocalDateTime
    fun getCurrentTimeZone(): TimeZone
    fun getAvailableZoneIds(): List<String>
}

class DateTimeManagerImpl : DateTimeManager {
    override fun getCurrentTime(): LocalDateTime {
        return Clock.System.now().toLocalDateTime(TimeZone.currentSystemDefault())
    }

    override fun getCurrentTimeZone(): TimeZone {
        return TimeZone.currentSystemDefault()
    }

    override fun getAvailableZoneIds(): List<String> {
        return TimeZone.availableZoneIds.toList()
    }
}