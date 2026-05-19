package com.gramasuvidha.portal.ui.screens.feedback

import android.text.format.DateFormat
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.gramasuvidha.portal.data.remote.model.Feedback

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FeedbackScreen(
    navController: NavController,
    viewModel: FeedbackViewModel,
    projectId: String
) {
    val uiState by viewModel.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(uiState.submitSuccess) {
        if (uiState.submitSuccess) {
            snackbarHostState.showSnackbar("Feedback submitted")
            viewModel.resetSubmitState()
        }
    }
    LaunchedEffect(uiState.error) {
        uiState.error?.let { snackbarHostState.showSnackbar(it) }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = { Text("Feedback", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Card(shape = RoundedCornerShape(8.dp), elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)) {
                    Column(Modifier.padding(16.dp)) {
                        Text("Rate this project", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(12.dp))
                        RatingPicker(rating = uiState.rating, onRatingChange = viewModel::updateRating)
                        Spacer(Modifier.height(12.dp))
                        OutlinedTextField(
                            value = uiState.comment,
                            onValueChange = viewModel::updateComment,
                            modifier = Modifier.fillMaxWidth(),
                            label = { Text("Comment") },
                            minLines = 3
                        )
                        Spacer(Modifier.height(8.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Checkbox(checked = uiState.isReportingIssue, onCheckedChange = { viewModel.toggleIssueReporting() })
                            Text("Report an issue")
                        }
                        if (uiState.isReportingIssue) {
                            OutlinedTextField(
                                value = uiState.issueDescription,
                                onValueChange = viewModel::updateIssueDescription,
                                modifier = Modifier.fillMaxWidth(),
                                label = { Text("Issue description") },
                                minLines = 2
                            )
                        }
                        Spacer(Modifier.height(16.dp))
                        Button(
                            onClick = { viewModel.submitFeedback(projectId) },
                            enabled = !uiState.isSubmitting,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(if (uiState.isSubmitting) "Submitting..." else "Submit Feedback")
                        }
                    }
                }
            }

            item {
                Text("Previous Feedback", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }

            if (uiState.existingFeedbacks.isEmpty()) {
                item {
                    Text("No feedback submitted yet.", color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            } else {
                items(uiState.existingFeedbacks, key = { it.id }) { feedback ->
                    FeedbackItem(feedback)
                }
            }
        }
    }
}

@Composable
private fun RatingPicker(rating: Int, onRatingChange: (Int) -> Unit) {
    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
        (1..5).forEach { index ->
            Icon(
                imageVector = if (index <= rating) Icons.Default.Star else Icons.Default.StarBorder,
                contentDescription = "$index star",
                tint = Color(0xFFFFB300),
                modifier = Modifier
                    .size(36.dp)
                    .clickable { onRatingChange(index) }
            )
        }
    }
}

@Composable
private fun FeedbackItem(feedback: Feedback) {
    Card(shape = RoundedCornerShape(8.dp), elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)) {
        Column(Modifier.padding(14.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("${feedback.rating} / 5", fontWeight = FontWeight.Bold)
                Text(DateFormat.format("dd MMM yyyy", feedback.timestamp).toString(), color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Spacer(Modifier.height(6.dp))
            Text(feedback.comment)
            if (feedback.issueReported) {
                Spacer(Modifier.height(6.dp))
                Text("Issue: ${feedback.issueDescription}", color = MaterialTheme.colorScheme.error)
            }
        }
    }
}
