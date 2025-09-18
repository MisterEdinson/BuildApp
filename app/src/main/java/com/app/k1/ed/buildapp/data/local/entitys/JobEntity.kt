package com.app.k1.ed.buildapp.data.local.entitys

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "jobs")
data class JobEntity(
    @PrimaryKey val id: String,
    val customerId: String,
    val title: String,
    val description: String?,
    val lat: Double,
    val lng: Double,
    val priceBudget: Long,
    val deadline: Long?,
    val createdAt: Long,
    val responsesCount: Int
)

