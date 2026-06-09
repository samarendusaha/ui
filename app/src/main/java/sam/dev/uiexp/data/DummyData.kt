package sam.dev.uiexp.data

import java.time.LocalDateTime
import kotlin.random.Random

object DummyData {

    private val users = listOf(
        "John",
        "Sarah",
        "Mike",
        "Emma",
        "David",
        "Sophia"
    )

    private val emojis = listOf(
        "😀",
        "👍",
        "🔥",
        "🚀",
        "✅",
        "🎉"
    )

    fun generateTasks(count: Int = 100): List<Task> {
        return (1..count).map { id ->

            val start = LocalDateTime.now().minusDays(Random.nextLong(1, 30))
            val end = start.plusDays(Random.nextLong(1, 10))
            val isCompleted = Random.nextBoolean()

            Task(
                id = id.toLong(),
                title = "Task #$id",
                description = "Description for task $id",
                startDate = start,
                endDate = end,
                createdBy = users.random(),
                createdOn = start,
                modifiedBy = users.random(),
                modifiedOn = end.minusHours(2),
                assignedTo = users.random(),
                active = Random.nextBoolean(),
                completed = isCompleted,
                priority = Priority.entries.random(),
                status = if (isCompleted) TaskStatus.COMPLETED else TaskStatus.entries.filter { it != TaskStatus.COMPLETED }.random(),
                commentCount = Random.nextInt(0, 10)
            )
        }
    }

    fun generateComments(taskId: Long): List<Comment> {
        return (1..5).map {
            Comment(
                id = it.toLong(),
                taskId = taskId,
                comment = "Comment $it for Task $taskId",
                createdBy = users.random(),
                createdOn = LocalDateTime.now().minusHours(it.toLong()),
                emoji = emojis.random()
            )
        }
    }
}