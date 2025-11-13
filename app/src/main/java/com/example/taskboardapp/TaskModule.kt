package com.example.taskboardapp

import android.content.Context
import androidx.room.Room
import com.example.taskboardapp.database.TaskDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object TaskModule {

    @Provides
    @Singleton
    fun roomDatabaseObject(@ApplicationContext app: Context) = Room.databaseBuilder(
        app,
        TaskDatabase::class.java,
        Constants.TASK_DATABASE
    ).build()

    @Provides
    @Singleton
    fun provideTaskDao(database: TaskDatabase) = database.myTaskDao()

}
