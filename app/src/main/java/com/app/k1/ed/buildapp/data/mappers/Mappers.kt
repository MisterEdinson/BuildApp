package com.app.k1.ed.buildapp.data.mappers

import com.app.k1.ed.buildapp.data.local.entitys.JobEntity
import com.app.k1.ed.buildapp.data.remote.JobDto
import com.app.k1.ed.buildapp.domain.model.JobPoint
import java.text.SimpleDateFormat
import java.util.*

private val iso = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US).apply { timeZone = TimeZone.getTimeZone("UTC") }

// Entity -> Domain
fun JobDto.toDomain(): JobPoint = JobPoint(
    id = id ?: UUID.randomUUID().toString(),
    customerId = customerId,
    title = title,
    description = description,
    lat = lat,
    lng = lng,
    priceBudget = priceBudget,
    deadline = deadline?.let { iso.parse(it) },
    createdAt = createdAt?.let { iso.parse(it) } ?: Date(),
    responsesCount = responsesCount ?: 0
)

// Domain -> Entity
fun JobPoint.toDto(): JobDto = JobDto(
    id = id,
    customerId = customerId,
    title = title,
    description = description,
    lat = lat,
    lng = lng,
    priceBudget = priceBudget,
    deadline = null, // format using iso if present
    createdAt = null,
    responsesCount = responsesCount
)

// Domain -> Entity
fun JobPoint.toEntity(): JobEntity = JobEntity(
    id = id,
    customerId = customerId,
    title = title,
    description = description,
    lat = lat,
    lng = lng,
    priceBudget = priceBudget,
    deadline = deadline?.time,
    createdAt = createdAt.time,
    responsesCount = responsesCount
)