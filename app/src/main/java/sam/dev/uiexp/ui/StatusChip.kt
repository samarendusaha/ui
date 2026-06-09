package sam.dev.uiexp.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import sam.dev.uiexp.data.TaskStatus

@Composable
fun StatusChip(
    status: TaskStatus
) {

    val color = when (status) {
        TaskStatus.PENDING -> Color(0xFFFF9800)
        TaskStatus.IN_PROGRESS -> Color(0xFF1976D2)
        TaskStatus.COMPLETED -> Color(0xFF2E7D32)
        TaskStatus.BLOCKED -> Color(0xFFD32F2F)
    }

    Surface(
        color = color.copy(alpha = .12f),
        shape = RoundedCornerShape(16.dp)
    ) {

        Text(
            text = status.name.replace("_", " "),
            modifier = Modifier.padding(
                horizontal = 12.dp,
                vertical = 6.dp
            ),
            color = color,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Medium
        )
    }
}