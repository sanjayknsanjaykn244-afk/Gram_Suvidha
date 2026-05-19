package com.gramasuvidha.portal.data.remote.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "feedbacks")
data class Feedback(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val projectId: String,
    val rating: Int,
    val comment: String,
    val issueReported: Boolean = false,
    val issueDescription: String = "",
    val timestamp: Long = System.currentTimeMillis(),
    val synced: Boolean = false
)

data class FeedbackStats(
    val averageRating: Double,
    val totalFeedbacks: Int,
    val ratingDistribution: Map<Int, Int>,
    val issuesReported: Int
)
