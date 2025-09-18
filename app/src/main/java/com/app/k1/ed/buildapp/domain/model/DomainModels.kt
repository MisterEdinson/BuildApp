package com.app.k1.ed.buildapp.domain.model

import java.util.*

data class User(
    val id: String,
    val firstName: String?,
    val lastName: String?,
    val age: Int?,
    val phone: String?,
    val hidePhone: Boolean = true,
    val rating: Float = 0f,
    val role: Role,
    val portfolioItems: List<PortfolioItem> = emptyList()
)

enum class Role { CUSTOMER, CONTRACTOR }

data class PortfolioItem(
    val id: String,
    val title: String,
    val description: String?,
    val images: List<String> = emptyList(),
    val type: String // e.g. "tiling", "roofing"
)

data class JobPoint(
    val id: String,
    val customerId: String,
    val title: String,
    val description: String?,
    val lat: Double,
    val lng: Double,
    val priceBudget: Long,
    val deadline: Date?,
    val createdAt: Date,
    val responsesCount: Int = 0
)

data class Review(
    val id: String,
    val fromUserId: String,
    val toUserId: String,
    val score: Float,
    val text: String?,
    val createdAt: Date
)

data class ChatMessage(
    val id: String,
    val chatId: String,
    val fromUserId: String,
    val text: String,
    val createdAt: Date
)