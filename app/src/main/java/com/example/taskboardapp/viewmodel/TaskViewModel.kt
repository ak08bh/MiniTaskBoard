package com.example.taskboardapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.taskboardapp.Utilities.getCurrentDate
import com.example.taskboardapp.model.TaskInputError
import com.example.taskboardapp.model.UiEvent
import com.example.taskboardapp.model.UiState
import com.example.taskboardapp.model.User
import com.example.taskboardapp.repository.TaskRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TaskViewModel @Inject constructor(
    private val repository: TaskRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState>(UiState.Loading)
    val uiState: StateFlow<UiState> = _uiState

    private val _inputErrors = MutableStateFlow(TaskInputError())
    val inputErrors: StateFlow<TaskInputError> = _inputErrors

    private val _uiEvent = MutableSharedFlow<UiEvent>()
    val uiEvent = _uiEvent.asSharedFlow()

    private val _isSyncing = MutableStateFlow(false)
     val isSync: StateFlow<Boolean> = _isSyncing

    init {
        viewModelScope.launch(Dispatchers.IO) {
            repository.getTaskList().collect { taskList ->
                _uiState.value = UiState.Success(taskList)
            }
        }
    }

    fun createTask(title: String, subtitle: String, description: String, existingTask: User?) {
        viewModelScope.launch {

            // ---------- INPUT VALIDATION ----------
            var hasError = false

            val titleErr = if (title.isBlank()) {
                hasError = true; "Please enter title"
            } else null

            val subtitleErr = if (subtitle.isBlank()) {
                hasError = true; "Please enter subtitle"
            } else null

            val descriptionErr = if (description.isBlank()) {
                hasError = true; "Please enter description"
            } else null

            _inputErrors.value = TaskInputError(
                titleError = titleErr,
                subtitleError = subtitleErr,
                descriptionError = descriptionErr
            )

            if (hasError) return@launch


            // ---------- UPDATE EXISTING ----------
            if (existingTask != null) {
                try {
                    val updated = existingTask.copy(
                        title = title,
                        subTitle = subtitle,
                        description = description
                    )
                    repository.updateTask(updated)
                    _uiEvent.emit(UiEvent.showMessage("Task updated successfully"))
                } catch (e: Exception) {
                    _uiEvent.emit(UiEvent.showMessage("Update failed: ${e.message}"))
                }
                return@launch
            }


            // ---------- CREATE NEW ----------
            try {
                val newTask = User(
                    title = title,
                    subTitle = subtitle,
                    description = description,
                    date = getCurrentDate(),
                    status = false
                )
                repository.insertTask(newTask)
                _uiEvent.emit(UiEvent.showMessage("Task added successfully"))
            } catch (e: Exception) {
                _uiEvent.emit(UiEvent.showMessage("Failed to add task: ${e.message}"))
            }
        }
    }

    fun updateTaskStatus(user: User) {
        viewModelScope.launch {
            repository.updateTask(user)
        }
    }

    fun clearFieldError(field: String) {
        val currentErrors = _inputErrors.value
        _inputErrors.value = when (field) {
            "title" -> currentErrors.copy(titleError = null)
            "subtitle" -> currentErrors.copy(subtitleError = null)
            "description" -> currentErrors.copy(descriptionError = null)
            else -> currentErrors
        }
    }

    fun deleteTaskItem(user: User) {
        viewModelScope.launch {
            user.id?.let {
                repository.deleteTask(it)
                _uiEvent.emit(UiEvent.showMessage("Task deleted successfully"))
            }
        }
    }

    fun syncTasks() {
        viewModelScope.launch {

            _isSyncing.value = true

            // Show loading state (optional)
            _uiEvent.emit(UiEvent.showMessage("Syncing..."))
            // Fake network delay
            delay(2000)

            val dummyList = repository.getDummyData()

            dummyList.forEach { task ->
                // Insert using REPLACE so no duplicates
                repository.insertTask(task)
            }

            _uiEvent.emit(UiEvent.showMessage("Sync completed"))
            _isSyncing.value = false

        }
    }


}


