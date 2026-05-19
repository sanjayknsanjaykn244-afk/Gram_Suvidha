package com.gramasuvidha.portal.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.gramasuvidha.portal.data.remote.model.Project
import com.gramasuvidha.portal.data.remote.model.TimelineUpdate

@Entity(tableName = "projects")
data class ProjectEntity(
    @PrimaryKey
    val id: String,
    val title: String,
    val titleKn: String,
    val department: String,
    val departmentKn: String,
    val budget: Double,
    val budgetFormatted: String,
    val status: String,
    val completionPercentage: Int,
    val expectedCompletionDate: Long,
    val description: String,
    val descriptionKn: String,
    val contractorName: String,
    val contractorContact: String,
    val beforeImageUrl: String,
    val afterImageUrl: String,
    val location: String,
    val startDate: Long,
    val lastUpdated: Long,
    val timelineUpdatesJson: String,
    val isFavorite: Boolean = false,
    val lastViewed: Long = System.currentTimeMillis()
)

private val timelineType = object : TypeToken<List<TimelineUpdate>>() {}.type

fun ProjectEntity.toProject(): Project {
    val updates = runCatching {
        Gson().fromJson<List<TimelineUpdate>>(timelineUpdatesJson, timelineType)
    }.getOrNull().orEmpty()

    return Project(
        id = id,
        title = title,
        titleKn = titleKn,
        department = department,
        departmentKn = departmentKn,
        budget = budget,
        budgetFormatted = budgetFormatted,
        status = status,
        completionPercentage = completionPercentage,
        expectedCompletionDate = expectedCompletionDate,
        description = description,
        descriptionKn = descriptionKn,
        contractorName = contractorName,
        contractorContact = contractorContact,
        beforeImageUrl = beforeImageUrl,
        afterImageUrl = afterImageUrl,
        location = location,
        startDate = startDate,
        lastUpdated = lastUpdated,
        timelineUpdates = updates,
        isFavorite = isFavorite
    )
}
