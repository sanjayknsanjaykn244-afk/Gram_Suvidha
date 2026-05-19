package com.gramasuvidha.portal.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.gramasuvidha.portal.data.remote.model.ProjectStatus

@Composable
fun StatusChip(status: ProjectStatus, modifier: Modifier = Modifier) {
    val color = when (status) {
        ProjectStatus.COMPLETED -> Color(0xFF2E7D32)
        ProjectStatus.IN_PROGRESS -> Color(0xFF1976D2)
        ProjectStatus.PLANNING -> Color(0xFFFF8F00)
        ProjectStatus.ON_HOLD -> Color(0xFFF9A825)
        ProjectStatus.CANCELLED -> MaterialTheme.colorScheme.error
    }
    Surface(modifier = modifier, shape = RoundedCornerShape(6.dp), color = color.copy(alpha = 0.12f)) {
        Text(
            text = status.getDisplayText(),
            color = color,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}
