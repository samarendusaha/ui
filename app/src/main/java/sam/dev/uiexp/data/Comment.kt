package sam.dev.uiexp.data

import java.time.LocalDateTime

data class Comment(
    val id: Long,
    val taskId: Long,
    val comment: String,
    val createdBy: String,
    val createdOn: LocalDateTime,
    val emoji: String
)
