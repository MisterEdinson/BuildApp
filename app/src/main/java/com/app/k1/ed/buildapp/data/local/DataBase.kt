package com.app.k1.ed.buildapp.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.app.k1.ed.buildapp.data.local.dao.JobDao
import com.app.k1.ed.buildapp.data.local.entitys.JobEntity

@Database(
    entities = [
        JobEntity::class,
    ],
    version = 1,
    exportSchema = true
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun jobDao(): JobDao

    companion object {
        const val DATABASE_NAME = "build_app_db"
    }
}