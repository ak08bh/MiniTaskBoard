package com.example.taskboardapp.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.taskboardapp.DestinationScreen
import com.example.taskboardapp.Utilities
import com.example.taskboardapp.Utilities.TaskBoardTopBar
import com.example.taskboardapp.model.NoteColorSet
import com.example.taskboardapp.model.UiState
import com.example.taskboardapp.model.User
import com.example.taskboardapp.theme.noteColorPalettes
import com.example.taskboardapp.viewmodel.TaskViewModel

@Composable
fun TaskListScreen(
    navController: NavHostController,
    currentRoute: String?,
    viewModel: TaskViewModel
) {
    val colorSet  by remember { mutableStateOf( noteColorPalettes.random() ) }
    val state by viewModel.uiState.collectAsState()

    val isSyncing by viewModel.isSync.collectAsState()

    TaskBoardTopBar( currentRoute = currentRoute,
        task = null,
        onDelete = null,
        onSync = { viewModel.syncTasks() },
        isSync = isSyncing
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {

            when (state) {
                is UiState.Loading -> {
                    Text("Loading...", modifier = Modifier.align(Alignment.Center), color = colorSet.text)
                }

                is UiState.Error -> {
                    Text(
                        text = (state as UiState.Error).message,
                        color = Color.Red,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                is UiState.Success -> {
                    val tasks = (state as UiState.Success).data

                    if (tasks.isEmpty()) {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "Nothing here.\nTap + to add a task.",
                                style = MaterialTheme.typography.titleMedium,
                                color = colorSet.text,
                                textAlign = TextAlign.Center
                            )
                        }
                    } else {
                        LazyColumn(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(10.dp)
                        ) {
                            items(tasks, key = { it.id ?: 0 }) { task ->
                                TaskItem(
                                    task = task,
                                    colorSet = colorSet,
                                    onCheckedChange = { isChecked ->
                                        viewModel.updateTaskStatus(task.copy(status = isChecked))
                                    },
                                    onClick = {
                                        navController.currentBackStackEntry?.savedStateHandle?.set("taskItem", task)
                                        navController.navigate(DestinationScreen.AddEditTaskScreen.route)
                                    }
                                )
                            }
                        }
                    }
                }

                else -> {}
            }
        }
    }

    MoveToCreateTaskScreen {
        navController.currentBackStackEntry?.savedStateHandle?.remove<User>("taskItem")
        Utilities.navigateTo(
            navController = navController,
            DestinationScreen.AddEditTaskScreen
        )
    }
}

@Composable
fun TaskItem(
    task: User,
    colorSet: NoteColorSet,
    onCheckedChange: (Boolean) -> Unit,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .background(colorSet.container, RoundedCornerShape(10.dp))
            .shadow(4.dp, RoundedCornerShape(10.dp))
            .clickable(
                onClick = onClick
            ),
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = task.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = colorSet.text,
                    maxLines = 2,
                    )
                Text(
                    text = task.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = colorSet.text.copy(alpha = 0.7f),
                    maxLines = 3,
                    )
                Text(
                    text = task.date,
                    style = MaterialTheme.typography.labelMedium,
                    color = colorSet.accent
                )
            }
            Column(
                horizontalAlignment = Alignment.End
            ) {
                if(task.status){
                    Text(
                        text = "Completed",
                        style = MaterialTheme.typography.labelMedium,
                        color = colorSet.accent
                    )
                }
                Checkbox(
                    checked = task.status,
                    onCheckedChange = onCheckedChange
                )
            }
        }
    }
}

@Composable
fun MoveToCreateTaskScreen(
    onButtonClicked: () -> Unit
) {
    Box(
        modifier = Modifier
            .padding(bottom = 26.dp, end = 26.dp)
            .fillMaxSize(),
        contentAlignment = Alignment.BottomEnd
    ) {

        val fabGradient = Brush.linearGradient(
            colors = listOf(
                MaterialTheme.colorScheme.primary,
                MaterialTheme.colorScheme.primary.copy(alpha = 0.85f),
                MaterialTheme.colorScheme.secondary
            )
        )
        Box(
            modifier = Modifier
                .size(64.dp)
                .shadow(8.dp, CircleShape)
                .background(
                    shape = CircleShape,
                    brush = fabGradient
                )
                .clickable() {
                    onButtonClicked()
                },
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = "Add Task",
                tint = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier.size(30.dp)
            )
        }
    }
}
