package com.example.taskboardapp.repository

import com.example.taskboardapp.dao.TaskDao
import com.example.taskboardapp.model.DummyRemoteData
import com.example.taskboardapp.model.User
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class TaskRepository @Inject constructor(val dao: TaskDao){

    suspend fun insertTask(user: User) {
        dao.insertTask(user)
    }

     suspend fun deleteTask(id: Int) {
        dao.deleteTask(id)
    }

     suspend fun updateTask(user: User) {
        dao.updateTask(user)
    }

      fun getTaskList() : Flow<List<User>> {
        return dao.getTaskList()
    }

    suspend fun getDummyData(): List<User> {
        return DummyRemoteData.dummyTasks // static list
    }

}