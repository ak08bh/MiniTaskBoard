package com.example.taskboardapp

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.taskboardapp.model.User
import com.example.taskboardapp.ui.AddEditTaskScreen
import com.example.taskboardapp.ui.TaskListScreen
import com.example.taskboardapp.ui.theme.TaskBoardTheme
import com.example.taskboardapp.viewmodel.TaskViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TaskBoardTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavHost()
                }
            }
        }
    }
}

sealed class DestinationScreen(val route: String) {
    object TaskListScreen : DestinationScreen("TaskList")
    object AddEditTaskScreen : DestinationScreen("AddEditTask")
}

@Composable
fun AppNavHost() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    NavHost(
        navController = navController,
        startDestination = DestinationScreen.TaskListScreen.route
    ) {
        composable(DestinationScreen.TaskListScreen.route) {
            val viewModel: TaskViewModel = hiltViewModel()
            TaskListScreen(navController, currentRoute, viewModel)
        }

        composable(DestinationScreen.AddEditTaskScreen.route) {
            val task = navController.previousBackStackEntry
                ?.savedStateHandle
                ?.get<User>("taskItem")

            val viewModel: TaskViewModel = hiltViewModel()
            AddEditTaskScreen(navController, currentRoute, viewModel, task)
        }

    }
}
