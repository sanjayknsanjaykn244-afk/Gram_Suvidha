package com.gramasuvidha.portal.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.gramasuvidha.portal.data.local.repository.LocalRepository
import com.gramasuvidha.portal.ui.screens.detail.ProjectDetailScreen
import com.gramasuvidha.portal.ui.screens.detail.ProjectDetailViewModel
import com.gramasuvidha.portal.ui.screens.feedback.FeedbackScreen
import com.gramasuvidha.portal.ui.screens.feedback.FeedbackViewModel
import com.gramasuvidha.portal.ui.screens.home.HomeScreen
import com.gramasuvidha.portal.ui.screens.home.HomeViewModel
import com.gramasuvidha.portal.ui.screens.splash.SplashScreen
import com.gramasuvidha.portal.utils.LanguageManager
import com.gramasuvidha.portal.viewmodel.SharedViewModel

@Composable
fun NavGraph(
    navController: NavHostController,
    repository: LocalRepository,
    languageManager: LanguageManager,
    sharedViewModel: SharedViewModel
) {
    NavHost(navController = navController, startDestination = Screen.Splash.route) {
        composable(Screen.Splash.route) {
            SplashScreen {
                navController.navigate(Screen.Home.route) {
                    popUpTo(Screen.Splash.route) { inclusive = true }
                }
            }
        }

        composable(Screen.Home.route) {
            val viewModel = remember { HomeViewModel(repository, languageManager) }
            HomeScreen(navController, viewModel, sharedViewModel)
        }

        composable(
            route = Screen.ProjectDetail.route,
            arguments = listOf(navArgument(NavigationConstants.ARG_PROJECT_ID) { type = NavType.StringType })
        ) { entry ->
            val projectId = entry.arguments?.getString(NavigationConstants.ARG_PROJECT_ID).orEmpty()
            val viewModel = remember { ProjectDetailViewModel(repository) }
            LaunchedEffect(projectId) {
                viewModel.loadProject(projectId)
            }
            ProjectDetailScreen(navController, viewModel, projectId, sharedViewModel)
        }

        composable(
            route = Screen.Feedback.route,
            arguments = listOf(navArgument(NavigationConstants.ARG_PROJECT_ID) { type = NavType.StringType })
        ) { entry ->
            val projectId = entry.arguments?.getString(NavigationConstants.ARG_PROJECT_ID).orEmpty()
            val viewModel = remember { FeedbackViewModel(repository) }
            LaunchedEffect(projectId) {
                viewModel.loadFeedbacks(projectId)
            }
            FeedbackScreen(navController, viewModel, projectId)
        }
    }
}
