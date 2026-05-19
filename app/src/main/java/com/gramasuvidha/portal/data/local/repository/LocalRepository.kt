package com.gramasuvidha.portal.data.local.repository

import com.google.gson.Gson
import com.gramasuvidha.portal.data.local.AppDatabase
import com.gramasuvidha.portal.data.local.entity.ProjectEntity
import com.gramasuvidha.portal.data.local.entity.toProject
import com.gramasuvidha.portal.data.remote.mock.MockDataProvider
import com.gramasuvidha.portal.data.remote.model.Feedback
import com.gramasuvidha.portal.data.remote.model.FeedbackStats
import com.gramasuvidha.portal.data.remote.model.Project
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

class LocalRepository(private val database: AppDatabase) {
    fun getAllProjects(): Flow<List<Project>> {
        return database.projectDao().getAllProjects().map { entities ->
            entities.map { it.toProject() }
        }
    }

    suspend fun getProjectById(projectId: String): Project? = withContext(Dispatchers.IO) {
        database.projectDao().getProjectById(projectId)?.toProject()
    }

    fun getFeedbacksForProject(projectId: String): Flow<List<Feedback>> {
        return database.feedbackDao().getFeedbacksForProject(projectId)
    }

    suspend fun insertAllProjects(projects: List<Project>) = withContext(Dispatchers.IO) {
        database.projectDao().insertAllProjects(projects.map { it.toEntity() })
    }

    suspend fun updateFavoriteStatus(projectId: String, isFavorite: Boolean) = withContext(Dispatchers.IO) {
        database.projectDao().updateFavoriteStatus(projectId, isFavorite)
    }

    suspend fun loadMockData() {
        val count = withContext(Dispatchers.IO) { database.projectDao().getProjectCount() }
        if (count == 0) {
            insertAllProjects(MockDataProvider.getMockProjects())
        }
    }

    suspend fun submitFeedback(feedback: Feedback): Long = withContext(Dispatchers.IO) {
        database.feedbackDao().insertFeedback(feedback)
    }

    suspend fun getFeedbackStats(projectId: String): FeedbackStats = withContext(Dispatchers.IO) {
        val average = database.feedbackDao().getAverageRating(projectId) ?: 0.0
        val count = database.feedbackDao().getFeedbackCount(projectId)
        val ratingMap = database.feedbackDao().getRatingDistribution(projectId)
            .associate { it.rating to it.count }
        FeedbackStats(
            averageRating = average,
            totalFeedbacks = count,
            ratingDistribution = (1..5).associateWith { ratingMap[it] ?: 0 },
            issuesReported = database.feedbackDao().getIssueCount(projectId)
        )
    }

    private fun Project.toEntity(): ProjectEntity {
        return ProjectEntity(
            id = id,
            title = title,
            titleKn = titleKn,
            department = department,
            departmentKn = departmentKn,
            budget = budget,
            budgetFormatted = getFormattedBudget(),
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
            timelineUpdatesJson = Gson().toJson(timelineUpdates),
            isFavorite = isFavorite
        )
    }
}
