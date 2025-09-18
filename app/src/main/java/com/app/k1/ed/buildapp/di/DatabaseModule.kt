package com.app.k1.ed.buildapp.di

import android.content.Context
import androidx.room.Room
import com.app.k1.ed.buildapp.data.local.AppDatabase
import com.app.k1.ed.buildapp.data.local.dao.JobDao
import com.app.k1.ed.buildapp.data.remote.ApiService
import com.app.k1.ed.buildapp.data.repository.JobsRepositoryImpl
import com.app.k1.ed.buildapp.domain.repository.JobsRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(appContext: Context): AppDatabase =
        Room.databaseBuilder(
            appContext,
            AppDatabase::class.java,
            AppDatabase.DATABASE_NAME
        ).build()

    @Provides fun provideJobDao(db: AppDatabase): JobDao = db.jobDao()

    @Provides @Singleton
    fun provideJobsRepository(api: ApiService, jobDao: JobDao): JobsRepository =
        JobsRepositoryImpl(api, jobDao)
}