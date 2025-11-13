package com.example.taskboardapp

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.navigation.NavHostController
import com.example.taskboardapp.model.User
import com.example.taskboardapp.viewmodel.TaskViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object Utilities {

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun TaskBoardTopBar(
        currentRoute: String?,
        task: User? = null,
        onDelete: (() -> Unit)? = null,
        onSync: (() -> Unit)? = null,
        isSync: Boolean = false,      // new
        content: @Composable (PaddingValues) -> Unit
    ) {
        Scaffold(
            topBar = {
                CenterAlignedTopAppBar(
                    title = {
                        Text(
                            text = currentRoute ?: "",
                            textAlign = TextAlign.Center,
                            style = MaterialTheme.typography.headlineSmall,
                            modifier = Modifier.fillMaxWidth()
                        )
                    },
                    actions = {
                        if (onSync != null) {

                            val rotation by animateFloatAsState(
                                targetValue = if(isSync) 360f else 0f,
                                animationSpec = if(isSync) infiniteRepeatable(
                                    animation = tween(durationMillis = 900, easing = LinearEasing)
                                )
                                else tween(0), label = ""
                            )
                            IconButton(onClick = {if(!isSync) onSync() },
                                    enabled = !isSync
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Sync,
                                    contentDescription = "Sync",
                                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.rotate(rotation)
                                )
                            }
                        }

                        if (task != null && onDelete != null) {
                            IconButton(onClick = onDelete) {
                                Icon(
                                    imageVector = Icons.Default.Delete,
                                    contentDescription = "Delete task",
                                    tint = Color.Red
                                )
                            }
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    )
                )
            }
        ) {
            content(it)
        }
    }

    fun navigateTo(navController: NavHostController, screen: DestinationScreen) {
        navController.navigate(screen.route)
    }

    fun getCurrentDate(): String {
        val dateFormat = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
        return dateFormat.format(Date())
    }
}
