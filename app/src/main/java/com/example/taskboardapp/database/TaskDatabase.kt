package com.example.taskboardapp.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.taskboardapp.dao.TaskDao
import com.example.taskboardapp.model.User

@Database(entities = [User::class], version = 1)
abstract class TaskDatabase: RoomDatabase() {

    abstract fun myTaskDao(): TaskDao

}