package com.gramasuvidha.portal.ui.screens.feedback

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gramasuvidha.portal.data.local.repository.LocalRepository
import com.gramasuvidha.portal.data.remote.model.Feedback
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class FeedbackUiState(
    val rating: Int = 0,
    val comment: String = "",
    val issueDescription: String = "",
    val isReportingIssue: Boolean = false,
    val isSubmitting: Boolean = false,
    val submitSuccess: Boolean = false,
    val error: String? = null,
    val existingFeedbacks: List<Feedback> = emptyList()
)

class FeedbackViewModel(private val repository: LocalRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(FeedbackUiState())
    val uiState: StateFlow<FeedbackUiState> = _uiState.asStateFlow()

    fun loadFeedbacks(projectId: String) {
        viewModelScope.launch {
            repository.getFeedbacksForProject(projectId).collect { feedbacks ->
                _uiState.update { it.copy(existingFeedbacks = feedbacks) }
            }
        }
    }

    fun updateRating(rating: Int) {
        _uiState.update { it.copy(rating = rating) }
    }

    fun updateComment(comment: String) {
        _uiState.update { it.copy(comment = comment) }
    }

    fun updateIssueDescription(description: String) {
        _uiState.update { it.copy(issueDescription = description) }
    }

    fun toggleIssueReporting() {
        _uiState.update { it.copy(isReportingIssue = !it.isReportingIssue) }
    }

    fun submitFeedback(projectId: String) {
        val state = _uiState.value
        if (state.rating !in 1..5) {
            _uiState.update { it.copy(error = "Please select a rating") }
            return
        }
        if (state.comment.trim().length < 3) {
            _uiState.update { it.copy(error = "Please enter a short comment") }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isSubmitting = true, error = null) }
            try {
                repository.submitFeedback(
                    Feedback(
                        projectId = projectId,
                        rating = state.rating,
                        comment = state.comment.trim(),
                        issueReported = state.isReportingIssue,
                        issueDescription = if (state.isReportingIssue) state.issueDescription.trim() else "",
                        synced = true
                    )
                )
                _uiState.update {
                    it.copy(
                        rating = 0,
                        comment = "",
                        issueDescription = "",
                        isReportingIssue = false,
                        isSubmitting = false,
                        submitSuccess = true
                    )
                }
            } catch (error: Exception) {
                _uiState.update { it.copy(isSubmitting = false, error = error.message) }
            }
        }
    }

    fun resetSubmitState() {
        _uiState.update { it.copy(submitSuccess = false, error = null) }
    }
}
