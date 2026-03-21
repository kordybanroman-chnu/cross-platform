package kordyban.crossplatform

import kotlinx.datetime.LocalDateTime

data class Task(
    val id: Int,
    val title: String,
    val description: String,
    val createdAt: LocalDateTime
)