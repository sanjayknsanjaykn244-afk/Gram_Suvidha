package com.gramasuvidha.portal.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.gramasuvidha.portal.data.remote.model.Feedback
import kotlinx.coroutines.flow.Flow

@Dao
interface FeedbackDao {
    @Query("SELECT * FROM feedbacks WHERE projectId = :projectId ORDER BY timestamp DESC")
    fun getFeedbacksForProject(projectId: String): Flow<List<Feedback>>

    @Query("SELECT * FROM feedbacks WHERE synced = 0")
    suspend fun getUnsyncedFeedbacks(): List<Feedback>

    @Insert
    suspend fun insertFeedback(feedback: Feedback): Long

    @Update
    suspend fun updateFeedback(feedback: Feedback)

    @Delete
    suspend fun deleteFeedback(feedback: Feedback)

    @Query("SELECT AVG(rating) FROM feedbacks WHERE projectId = :projectId")
    suspend fun getAverageRating(projectId: String): Double?

    @Query("SELECT COUNT(*) FROM feedbacks WHERE projectId = :projectId")
    suspend fun getFeedbackCount(projectId: String): Int

    @Query("SELECT rating, COUNT(*) as count FROM feedbacks WHERE projectId = :projectId GROUP BY rating")
    suspend fun getRatingDistribution(projectId: String): List<RatingCount>

    @Query("SELECT COUNT(*) FROM feedbacks WHERE projectId = :projectId AND issueReported = 1")
    suspend fun getIssueCount(projectId: String): Int

    @Query("UPDATE feedbacks SET synced = 1 WHERE synced = 0")
    suspend fun markAllAsSynced()
}

data class RatingCount(
    val rating: Int,
    val count: Int
)
