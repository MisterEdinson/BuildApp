package com.app.k1.ed.buildapp.domain.repository

import com.app.k1.ed.buildapp.domain.model.*

interface AuthRepository {
    suspend fun login(email: String, password: String): Result<String> // token
    suspend fun register(user: User, password: String): Result<User>
    suspend fun getMe(): Result<User>
}

interface JobsRepository {
    suspend fun getAllJobs(token: String?): Result<List<JobPoint>>
    suspend fun createJob(token: String, job: JobPoint): Result<JobPoint>
    suspend fun respondToJob(token: String, jobId: String): Result<Unit>
    suspend fun getJobById(jobId: String): Result<JobPoint>
}

interface UsersRepository {
    suspend fun getUserById(id: String): Result<User>
    suspend fun updateProfile(token: String, user: User): Result<User>
}

interface ChatRepository {
    suspend fun getChats(token: String): Result<List<String>> // chat ids
    suspend fun getMessages(chatId: String, token: String): Result<List<ChatMessage>>
    suspend fun sendMessage(chatId: String, message: ChatMessage, token: String): Result<ChatMessage>
}