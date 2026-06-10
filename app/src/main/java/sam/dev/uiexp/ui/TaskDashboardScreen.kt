package sam.dev.uiexp.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import sam.dev.uiexp.data.Comment
import sam.dev.uiexp.data.DummyData
import sam.dev.uiexp.data.Task


@Composable
fun TaskDashboardScreen() {
    val tasks = remember {
        DummyData.generateTasks()
    }
    TaskDashboard(tasks)
}
@Composable
fun TaskDashboard(tasks: List<Task>) {
    val tasks = remember {
        tasks
    }
    val comments = remember {
        DummyData.generateComments(1)
    }
    LazyColumn {
        item {
            Text(
                "Latest Tasks",
                style = MaterialTheme.typography.headlineSmall
            )
        }
        items(tasks.take(1)) {
            TaskCard(it)
            Spacer(Modifier.height(4.dp))
        }
        item {
            Spacer(Modifier.height(16.dp))
            Text(
                "Completed Tasks",
                style = MaterialTheme.typography.headlineSmall
            )
        }
        items(tasks.filter { it.completed }.take(1)) {
            TaskCard(it)
            Spacer(Modifier.height(4.dp))
        }
        item {
            Spacer(Modifier.height(16.dp))
            Text(
                "Comments",
                style = MaterialTheme.typography.headlineSmall
            )
        }
        items(comments) {
            CommentCard(it)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TaskDashboardPreview() {
    MaterialTheme {
        TaskDashboard(DummyData.generateTasks())
    }
}



