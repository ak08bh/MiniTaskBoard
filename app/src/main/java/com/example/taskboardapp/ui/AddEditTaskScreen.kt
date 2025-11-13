package com.example.taskboardapp.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.taskboardapp.R
import com.example.taskboardapp.Utilities.TaskBoardTopBar
import com.example.taskboardapp.model.UiEvent
import com.example.taskboardapp.model.User
import com.example.taskboardapp.theme.noteColorPalettes
import com.example.taskboardapp.viewmodel.TaskViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun AddEditTaskScreen(
    navController: NavHostController,
    currentRoute: String?,
    viewModel: TaskViewModel,
    task: User? = null
) {

    val colorSet  by remember { mutableStateOf( noteColorPalettes.random() ) }

    var title by rememberSaveable { mutableStateOf(task?.title ?: "") }
    var subtitle by rememberSaveable { mutableStateOf(task?.subTitle ?: "") }
    var description by rememberSaveable { mutableStateOf(task?.description ?: "") }

    val snackBarHostState = remember { SnackbarHostState() }

    val state by viewModel.uiState.collectAsState()
    val errorState by viewModel.inputErrors.collectAsState()

    val context = LocalContext.current

    LaunchedEffect(Unit) {
        viewModel.uiEvent.collect { event ->
            when (event) {
                is UiEvent.showMessage -> {
                    launch { snackBarHostState.showSnackbar(event.text) }
                    delay(400)
                    navController.popBackStack()
                }
            }
        }
    }

    TaskBoardTopBar(
        currentRoute = currentRoute,
        task = task,
        onDelete = {
            if (task != null) {
                viewModel.deleteTaskItem(task)
            }
        },
        content = { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .background(colorSet.background)
                    .verticalScroll(rememberScrollState())
            ) {
                Card(
                    modifier = Modifier
                        .padding(10.dp)
                        .fillMaxWidth()
                        .wrapContentHeight()
                        .background(colorSet.container, shape = RoundedCornerShape(10.dp))
                ) {
                    Spacer(modifier = Modifier.height(16.dp))
                    TaskText(
                        text = stringResource(R.string.title),
                        color = colorSet.text
                    )
                    EditTextField(
                        value = title,
                        onValueChange = {
                            title = it
                            viewModel.clearFieldError("title")
                        },
                        color = colorSet.container,
                        colorText = colorSet.text,
                        singleLine = false,
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                    )
                    if (errorState.titleError != null) {
                        Text(
                            text = errorState.titleError ?: "",
                            color = Color.Red,
                            modifier = Modifier.padding(start = 16.dp, bottom = 4.dp)
                        )
                    }
                    TaskText(
                        text = stringResource(R.string.sub_title),
                        color = colorSet.text
                    )
                    EditTextField(
                        value = subtitle,
                        onValueChange = {
                            subtitle = it
                            viewModel.clearFieldError("subtitle")
                        },
                        color = colorSet.container,
                        colorText = colorSet.text,
                        singleLine = false,
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                    )
                    if (errorState.subtitleError != null) {
                        Text(
                            text = errorState.subtitleError ?: "",
                            color = Color.Red,
                            modifier = Modifier.padding(start = 16.dp, bottom = 4.dp)
                        )
                    }
                    TaskText(
                        text = stringResource(R.string.desc),
                        color = colorSet.text
                    )
                    EditTextField(
                        value = description,
                        onValueChange = {
                            description = it
                            viewModel.clearFieldError("description")
                        },
                        color = colorSet.container,
                        colorText = colorSet.text,
                        singleLine = false,
                        minLines = 5,       // minimum visible height
                        maxLines = Int.MAX_VALUE ,// keeps growing,
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),

                        )
                    if (errorState.descriptionError != null) {
                        Text(
                            text = errorState.descriptionError ?: "",
                            color = Color.Red,
                            modifier = Modifier.padding(start = 16.dp, bottom = 4.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(100.dp))

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        OutlinedButton(
                            onClick = { viewModel.createTask(title, subtitle, description,task) },
                            modifier = Modifier
                                .fillMaxWidth(0.5f) // Optional: make it 50% of card width
                                .height(48.dp)
                                .background(colorSet.container, shape = RoundedCornerShape(20.dp))
                        ) {
                            Text(
                                text = if(task == null) "Add Task" else "Update Task",
                                style = MaterialTheme.typography.labelLarge,
                                color = colorSet.text
                            )
                        }
                    }

                    SnackbarHost(hostState = snackBarHostState)
                }
            }
        },
    )
}

@Composable
fun TaskText(text: String, color: Color) {
    Text(text = text, style = MaterialTheme.typography.headlineSmall, color = color,
        modifier = Modifier.padding(start = 10.dp)
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditTextField(
    value: String,
    onValueChange: (String) -> Unit,
    color: Color,       // background color
    colorText: Color,   // text color
    modifier: Modifier = Modifier,
    singleLine: Boolean = false,
    minLines: Int = 1,
    maxLines: Int = Int.MAX_VALUE,
    keyboardOptions: KeyboardOptions
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        keyboardOptions = KeyboardOptions(),
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 10.dp, vertical = 8.dp),
        shape = RoundedCornerShape(10.dp),
        colors = TextFieldDefaults.outlinedTextFieldColors(
            focusedTextColor = colorText,
            unfocusedTextColor = colorText,
            cursorColor = colorText,
            containerColor = color,
            focusedBorderColor = colorText.copy(alpha = 0.7f),
            unfocusedBorderColor = colorText.copy(alpha = 0.4f),
            focusedLabelColor = colorText,
            unfocusedLabelColor = colorText.copy(alpha = 0.6f)
        ),
        singleLine = singleLine,
        minLines = minLines,
        maxLines = maxLines
    )
}



