package com.app.k1.ed.buildapp.data.repository

import com.app.k1.ed.buildapp.data.local.dao.JobDao
import com.app.k1.ed.buildapp.data.mappers.toDomain
import com.app.k1.ed.buildapp.data.mappers.toDto
import com.app.k1.ed.buildapp.data.mappers.toEntity
import com.app.k1.ed.buildapp.data.remote.ApiService
import com.app.k1.ed.buildapp.domain.model.JobPoint
import com.app.k1.ed.buildapp.domain.repository.JobsRepository
import javax.inject.Inject

class JobsRepositoryImpl @Inject constructor(
    private val api: ApiService,
    private val jobDao: JobDao
): JobsRepository {
    override suspend fun getAllJobs(token: String?): Result<List<JobPoint>> {
        TODO("Not yet implemented")
    }
//    override suspend fun getAllJobs(token: String?): Result<List<JobPoint>> {
//        return try {
//            val resp = api.getJobs(token?.let { "Bearer $it" })
//            if (resp.isSuccessful) {
//                val dtos = resp.body() ?: emptyList()
//                val domain = dtos.map { it.toDomain() }
//                // cache
//                jobDao.insertAll(domain.map { it.toEntity() })
//                Result.success(domain)
//            } else {
//                // fallback cache
//                val cached = jobDao.getAll().map { it.toDomain() }
//                Result.success(cached)
//            }
//        } catch (e: Exception) {
//            val cached = jobDao.getAll().map { it.toDomain() }
//            if (cached.isNotEmpty()) Result.success(cached)
//            else Result.failure(e)
//        }
//    }

    override suspend fun createJob(token: String, job: JobPoint): Result<JobPoint> {
        return try {
            val resp = api.createJob("Bearer $token", job.toDto())
            if (resp.isSuccessful) {
                val created = resp.body()!!.toDomain()
                jobDao.insert(created.toEntity())
                Result.success(created)
            } else Result.failure(Exception("Create job failed: ${resp.code()}"))
        } catch (e: Exception) { Result.failure(e) }
    }

    override suspend fun respondToJob(token: String, jobId: String): Result<Unit> {
        TODO("Not yet implemented")
    }

    override suspend fun getJobById(jobId: String): Result<JobPoint> {
        TODO("Not yet implemented")
    }

    // implement other methods...
}