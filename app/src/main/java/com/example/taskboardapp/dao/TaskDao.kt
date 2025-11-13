package com.example.taskboardapp.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.taskboardapp.model.User
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {

    @Query("SELECT * FROM Tasks")
     fun getTaskList(): Flow<List<User>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(user: User)

    @Update()
    suspend fun updateTask(user: User)

    @Query("DELETE FROM Tasks WHERE id = :id")
    suspend fun deleteTask(id: Int)

}