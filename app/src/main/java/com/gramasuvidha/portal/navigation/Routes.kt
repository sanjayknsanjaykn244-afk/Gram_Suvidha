package com.gramasuvidha.portal.navigation

sealed class Screen(val route: String) {
    data object Splash : Screen("splash")
    data object Home : Screen("home")
    data object ProjectDetail : Screen("project_detail/{projectId}") {
        fun passId(projectId: String) = "project_detail/$projectId"
    }
    data object Feedback : Screen("feedback/{projectId}") {
        fun passId(projectId: String) = "feedback/$projectId"
    }
}
