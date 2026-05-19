package com.gramasuvidha.portal.data.remote.model

enum class ProjectStatus {
    PLANNING,
    IN_PROGRESS,
    COMPLETED,
    ON_HOLD,
    CANCELLED;

    fun getDisplayText(): String = when (this) {
        PLANNING -> "Planning"
        IN_PROGRESS -> "In Progress"
        COMPLETED -> "Completed"
        ON_HOLD -> "On Hold"
        CANCELLED -> "Cancelled"
    }
}

data class Project(
    val id: String,
    val title: String,
    val titleKn: String,
    val department: String,
    val departmentKn: String,
    val budget: Double,
    val budgetFormatted: String = "",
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
    val timelineUpdates: List<TimelineUpdate> = emptyList(),
    val isFavorite: Boolean = false
) {
    fun getFormattedBudget(): String {
        return budgetFormatted.ifEmpty { "Rs. ${String.format("%,.2f", budget)}" }
    }

    fun getStatusEnum(): ProjectStatus {
        return runCatching { ProjectStatus.valueOf(status.uppercase()) }
            .getOrDefault(ProjectStatus.PLANNING)
    }
}

data class TimelineUpdate(
    val date: Long,
    val title: String,
    val description: String,
    val updateType: String
)

data class ApiResponse(
    val success: Boolean,
    val message: String,
    val data: List<Project>,
    val timestamp: Long
)
