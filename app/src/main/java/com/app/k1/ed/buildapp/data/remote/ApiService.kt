package com.app.k1.ed.buildapp.data.remote

import retrofit2.Response
import retrofit2.http.*

data class LoginRequest(val email: String, val password: String)
data class LoginResponse(val token: String, val userId: String)

data class JobDto(
    val id: String?,
    val customerId: String,
    val title: String,
    val description: String?,
    val lat: Double,
    val lng: Double,
    val priceBudget: Long,
    val deadline: String?, // ISO
    val createdAt: String?,
    val responsesCount: Int?
)

interface ApiService {
    @POST("auth/login")
    suspend fun login(@Body req: LoginRequest): Response<LoginResponse>

    @GET("jobs")
    suspend fun getJobs(@Header("Authorization") token: String?): Response<List<JobDto>>

    @POST("jobs")
    suspend fun createJob(@Header("Authorization") token: String, @Body job: JobDto): Response<JobDto>

//    @GET("users/{id}")
//    suspend fun getUser(@Path("id") id: String, @Header("Authorization") token: String?): Response<UserDto>

}