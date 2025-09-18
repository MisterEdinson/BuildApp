package com.app.k1.ed.buildapp.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.app.k1.ed.buildapp.data.local.entitys.JobEntity

@Dao
interface JobDao {
    @Query("SELECT * FROM jobs")
    suspend fun getAll(): List<JobEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<JobEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(job: JobEntity)
}