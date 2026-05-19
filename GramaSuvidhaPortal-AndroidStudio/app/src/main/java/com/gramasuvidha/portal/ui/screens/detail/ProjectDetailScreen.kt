package com.gramasuvidha.portal.ui.screens.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.Feedback
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.gramasuvidha.portal.data.remote.model.Project
import com.gramasuvidha.portal.data.remote.model.TimelineUpdate
import com.gramasuvidha.portal.navigation.Screen
import com.gramasuvidha.portal.ui.components.ErrorScreen
import com.gramasuvidha.portal.ui.components.LoadingSpinner
import com.gramasuvidha.portal.ui.components.StatusChip
import com.gramasuvidha.portal.viewmodel.SharedViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProjectDetailScreen(
    navController: NavController,
    viewModel: ProjectDetailViewModel,
    projectId: String,
    sharedViewModel: SharedViewModel
) {
    val uiState by viewModel.uiState.collectAsState()
    val currentLanguage by sharedViewModel.currentLanguage.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Project Details", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = viewModel::toggleFavorite) {
                        Icon(
                            imageVector = if (uiState.isFavorite) Icons.Filled.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = "Favorite"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White,
                    actionIconContentColor = Color.White
                )
            )
        }
    ) { padding ->
        when {
            uiState.isLoading -> LoadingSpinner(Modifier.padding(padding))
            uiState.error != null -> ErrorScreen(
                message = uiState.error.orEmpty(),
                onRetry = { viewModel.loadProject(projectId) },
                modifier = Modifier.padding(padding)
            )
            uiState.project != null -> {
                val project = uiState.project!!
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    contentPadding = PaddingValues(bottom = 18.dp)
                ) {
                    item {
                        AsyncImage(
                            model = project.beforeImageUrl,
                            contentDescription = project.title,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(230.dp),
                            contentScale = ContentScale.Crop
                        )
                    }
                    item {
                        ProjectHeader(project, currentLanguage, viewModel)
                    }
                    item {
                        DetailCard(title = "Description") {
                            Text(
                                text = if (currentLanguage == "kn") project.descriptionKn else project.description,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    item {
                        DetailCard(title = "Contractor & Location") {
                            InfoRow(Icons.Default.Business, project.contractorName)
                            InfoRow(Icons.Default.Phone, project.contractorContact)
                            InfoRow(Icons.Default.LocationOn, project.location)
                        }
                    }
                    item {
                        DetailCard(title = "Timeline") {
                            if (project.timelineUpdates.isEmpty()) {
                                Text("No timeline updates yet.")
                            } else {
                                project.timelineUpdates.forEach { update ->
                                    TimelineItem(update, viewModel)
                                }
                            }
                        }
                    }
                    item {
                        DetailCard(title = "Citizen Feedback") {
                            val stats = uiState.feedbackStats
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("Average rating")
                                Text(
                                    text = if (stats == null || stats.totalFeedbacks == 0) "No ratings" else "%.1f / 5".format(stats.averageRating),
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Spacer(Modifier.height(8.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("Issues reported")
                                Text("${stats?.issuesReported ?: 0}", fontWeight = FontWeight.Bold)
                            }
                            Spacer(Modifier.height(16.dp))
                            Button(
                                onClick = { navController.navigate(Screen.Feedback.passId(project.id)) },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Icon(Icons.Default.Feedback, contentDescription = null)
                                Spacer(Modifier.size(8.dp))
                                Text("Submit Feedback")
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ProjectHeader(project: Project, currentLanguage: String, viewModel: ProjectDetailViewModel) {
    Column(Modifier.padding(16.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Top) {
            Text(
                text = if (currentLanguage == "kn") project.titleKn else project.title,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.weight(1f)
            )
            StatusChip(project.getStatusEnum())
        }
        Spacer(Modifier.height(14.dp))
        Text(project.getFormattedBudget(), color = MaterialTheme.colorScheme.primary, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(14.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Progress")
            Text("${project.completionPercentage}%", fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.height(8.dp))
        LinearProgressIndicator(
            progress = project.completionPercentage / 100f,
            modifier = Modifier
                .fillMaxWidth()
                .height(10.dp)
                .clip(RoundedCornerShape(5.dp)),
            color = viewModel.progressColor(project.completionPercentage)
        )
        Spacer(Modifier.height(8.dp))
        Text("Expected completion: ${viewModel.getFormattedDate(project.expectedCompletionDate)}")
    }
}

@Composable
private fun DetailCard(title: String, content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp),
        shape = RoundedCornerShape(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(title, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(12.dp))
            content()
        }
    }
}

@Composable
private fun InfoRow(icon: androidx.compose.ui.graphics.vector.ImageVector, text: String) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 5.dp)) {
        Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
        Spacer(Modifier.size(10.dp))
        Text(text)
    }
}

@Composable
private fun TimelineItem(update: TimelineUpdate, viewModel: ProjectDetailViewModel) {
    Row(Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
        Surface(shape = RoundedCornerShape(50), color = MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)) {
            Icon(
                imageVector = if (update.updateType == "COMPLETION") Icons.Default.Star else Icons.Default.Assignment,
                contentDescription = null,
                modifier = Modifier.padding(8.dp),
                tint = MaterialTheme.colorScheme.primary
            )
        }
        Spacer(Modifier.size(12.dp))
        Column {
            Text(update.title, fontWeight = FontWeight.SemiBold)
            Text(viewModel.getFormattedDate(update.date), fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(update.description, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
