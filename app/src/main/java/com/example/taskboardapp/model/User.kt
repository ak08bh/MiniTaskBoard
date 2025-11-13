package com.example.taskboardapp.model

import android.os.Parcelable
import androidx.compose.ui.graphics.Color
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.taskboardapp.Constants.TASK_TABLE
import kotlinx.parcelize.Parcelize

@Entity(tableName = TASK_TABLE)
@Parcelize
data class User(
    @PrimaryKey(autoGenerate = true)
    val id: Int? = null,
    val title: String,
    val subTitle: String,
    val description: String,
    val date: String,
    val status: Boolean
) : Parcelable

data class NoteColorSet(
    val background: Color,
    val container: Color,
    val text: Color,
    val accent: Color
)

data class TaskInputError(
    val titleError: String? = null,
    val subtitleError: String? = null,
    val descriptionError: String? = null
)

sealed class UiState{
    object Loading : UiState()
    data class Success(val data: List<User>) : UiState()
    data class Error(val message: String) : UiState()
    data class Message(val text: String) : UiState()
}

sealed class UiEvent {
    data class showMessage(val text: String) : UiEvent()
}

