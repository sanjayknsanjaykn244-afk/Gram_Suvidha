package com.gramasuvidha.portal.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gramasuvidha.portal.data.local.repository.LocalRepository
import com.gramasuvidha.portal.data.remote.model.Project
import com.gramasuvidha.portal.data.remote.model.ProjectStatus
import com.gramasuvidha.portal.utils.LanguageManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class HomeUiState(
    val projects: List<Project> = emptyList(),
    val filteredProjects: List<Project> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val searchQuery: String = "",
    val selectedStatus: String? = null,
    val showFavoritesOnly: Boolean = false,
    val isRefreshing: Boolean = false
)

class HomeViewModel(
    private val repository: LocalRepository,
    private val languageManager: LanguageManager
) : ViewModel() {
    private val _uiState = MutableStateFlow(HomeUiState(isLoading = true))
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    private var allProjects = emptyList<Project>()

    init {
        loadProjects()
    }

    fun loadProjects() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            try {
                repository.loadMockData()
                repository.getAllProjects()
                    .catch { error ->
                        _uiState.update {
                            it.copy(isLoading = false, isRefreshing = false, error = error.message)
                        }
                    }
                    .collect { projects ->
                        allProjects = projects
                        applyFilters()
                        _uiState.update {
                            it.copy(projects = projects, isLoading = false, isRefreshing = false, error = null)
                        }
                    }
            } catch (error: Exception) {
                _uiState.update {
                    it.copy(isLoading = false, isRefreshing = false, error = error.message)
                }
            }
        }
    }

    fun searchProjects(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
        applyFilters()
    }

    fun filterByStatus(status: String?) {
        _uiState.update { it.copy(selectedStatus = status) }
        applyFilters()
    }

    fun toggleFavoritesFilter() {
        _uiState.update { it.copy(showFavoritesOnly = !it.showFavoritesOnly) }
        applyFilters()
    }

    fun refreshProjects() {
        _uiState.update { it.copy(isRefreshing = true) }
        loadProjects()
    }

    fun toggleFavorite(projectId: String) {
        viewModelScope.launch {
            val project = allProjects.firstOrNull { it.id == projectId } ?: return@launch
            repository.updateFavoriteStatus(projectId, !project.isFavorite)
        }
    }

    private fun applyFilters() {
        val state = _uiState.value
        var filtered = allProjects

        if (state.searchQuery.isNotBlank()) {
            val query = state.searchQuery.trim().lowercase()
            filtered = filtered.filter { project ->
                val title = if (languageManager.getCurrentLanguage() == "kn") project.titleKn else project.title
                title.lowercase().contains(query) ||
                    project.department.lowercase().contains(query) ||
                    project.contractorName.lowercase().contains(query)
            }
        }

        state.selectedStatus?.let { selected ->
            filtered = filtered.filter { it.status == selected }
        }

        if (state.showFavoritesOnly) {
            filtered = filtered.filter { it.isFavorite }
        }

        _uiState.update { it.copy(filteredProjects = filtered) }
    }

    fun getStatusOptions(): List<Pair<String, String?>> {
        return listOf(
            "All Projects" to null,
            "Planning" to ProjectStatus.PLANNING.name,
            "In Progress" to ProjectStatus.IN_PROGRESS.name,
            "Completed" to ProjectStatus.COMPLETED.name,
            "On Hold" to ProjectStatus.ON_HOLD.name
        )
    }
}
