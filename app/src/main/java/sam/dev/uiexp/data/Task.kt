package sam.dev.uiexp.data
import java.time.LocalDateTime

data class Task(
    val id: Long,
    val title: String,
    val description: String,
    val assignedTo: String,
    val startDate: LocalDateTime,
    val endDate: LocalDateTime,
    val priority: Priority,
    val status: TaskStatus,
    val commentCount: Int,
    val active: Boolean,
    val completed: Boolean,
    val createdBy: String,
    val createdOn: LocalDateTime,
    val modifiedBy: String?,
    val modifiedOn: LocalDateTime?
)