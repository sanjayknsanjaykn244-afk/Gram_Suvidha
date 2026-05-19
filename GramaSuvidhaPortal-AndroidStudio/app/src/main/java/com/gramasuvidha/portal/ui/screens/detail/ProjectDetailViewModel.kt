package com.gramasuvidha.portal.ui.screens.detail

import android.text.format.DateFormat
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gramasuvidha.portal.data.local.repository.LocalRepository
import com.gramasuvidha.portal.data.remote.model.FeedbackStats
import com.gramasuvidha.portal.data.remote.model.Project
import com.gramasuvidha.portal.data.remote.model.ProjectStatus
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ProjectDetailUiState(
    val project: Project? = null,
    val feedbackStats: FeedbackStats? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val isFavorite: Boolean = false
)

class ProjectDetailViewModel(private val repository: LocalRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(ProjectDetailUiState())
    val uiState: StateFlow<ProjectDetailUiState> = _uiState.asStateFlow()

    fun loadProject(projectId: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            try {
                val project = repository.getProjectById(projectId)
                if (project == null) {
                    _uiState.update { it.copy(isLoading = false, error = "Project not found") }
                } else {
                    val stats = repository.getFeedbackStats(projectId)
                    _uiState.update {
                        it.copy(
                            project = project,
                            feedbackStats = stats,
                            isFavorite = project.isFavorite,
                            isLoading = false
                        )
                    }
                }
            } catch (error: Exception) {
                _uiState.update { it.copy(isLoading = false, error = error.message) }
            }
        }
    }

    fun progressColor(percentage: Int): Color = when {
        percentage >= 75 -> Color(0xFF2E7D32)
        percentage >= 50 -> Color(0xFFFF8F00)
        percentage >= 25 -> Color(0xFFF9A825)
        else -> Color(0xFFF44336)
    }

    fun getStatusText(status: String): String {
        return runCatching { ProjectStatus.valueOf(status).getDisplayText() }.getOrDefault(status)
    }

    fun getFormattedDate(timestamp: Long): String {
        return DateFormat.format("dd MMM yyyy", timestamp).toString()
    }

    fun toggleFavorite() {
        viewModelScope.launch {
            val project = _uiState.value.project ?: return@launch
            val newFavoriteStatus = !_uiState.value.isFavorite
            repository.updateFavoriteStatus(project.id, newFavoriteStatus)
            _uiState.update {
                it.copy(isFavorite = newFavoriteStatus, project = project.copy(isFavorite = newFavoriteStatus))
            }
        }
    }
}
