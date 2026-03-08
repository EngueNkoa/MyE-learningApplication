package com.benjaminnkoa.mye_learning_application.navigation

import androidx.compose.runtime.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.hilt.navigation.compose.hiltViewModel
import com.benjaminnkoa.mye_learning_application.ui.*
import com.benjaminnkoa.mye_learning_application.viewmodel.AuthViewModel
import com.benjaminnkoa.mye_learning_application.model.Result

@Composable
fun AppNavHost() {
    val navController = rememberNavController()
    val authViewModel: AuthViewModel = hiltViewModel()
    val startDestination = if (authViewModel.isLoggedIn) Screen.CourseList.route else Screen.Login.route
    var currentUserId by remember { mutableStateOf("") }
    var isAdmin by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        authViewModel.getCurrentUser()
    }

    val authState by authViewModel.authState.collectAsState()
    LaunchedEffect(authState) {
        val state = authState
        if (state is Result.Success) {
            currentUserId = state.data.uid
            isAdmin = state.data.role == "admin"
        }
    }

    NavHost(navController = navController, startDestination = startDestination) {
        composable(Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Screen.CourseList.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onNavigateToRegister = { navController.navigate(Screen.Register.route) }
            )
        }
        composable(Screen.Register.route) {
            RegisterScreen(
                onRegisterSuccess = {
                    navController.navigate(Screen.CourseList.route) {
                        popUpTo(Screen.Register.route) { inclusive = true }
                    }
                },
                onNavigateToLogin = { navController.popBackStack() }
            )
        }
        composable(Screen.CourseList.route) {
            CourseListScreen(
                onCourseClick = { course ->
                    navController.navigate(Screen.CourseDetail.createRoute(course.id))
                },
                onNavigateToDownloads = { navController.navigate(Screen.Downloads.route) },
                onNavigateToProgress = { navController.navigate(Screen.Progress.route) },
                onNavigateToSettings = { navController.navigate(Screen.Settings.route) },
                onNavigateToAdmin = { navController.navigate(Screen.AdminPanel.route) },
                isAdmin = isAdmin
            )
        }
        composable(Screen.CourseDetail.route) { backStackEntry ->
            val courseId = backStackEntry.arguments?.getString("courseId") ?: ""
            CourseDetailScreen(
                courseId = courseId,
                onLessonClick = { lesson ->
                    navController.navigate(Screen.LessonViewer.createRoute(lesson.id, lesson.courseId))
                },
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.LessonViewer.route) { backStackEntry ->
            val lessonId = backStackEntry.arguments?.getString("lessonId") ?: ""
            val courseId = backStackEntry.arguments?.getString("courseId") ?: ""
            LessonViewerScreen(
                lessonId = lessonId,
                courseId = courseId,
                onBack = { navController.popBackStack() },
                userId = currentUserId
            )
        }
        composable(Screen.Downloads.route) {
            DownloadsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Progress.route) {
            ProgressScreen(
                userId = currentUserId,
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.Settings.route) {
            SettingsScreen(
                onBack = { navController.popBackStack() },
                onLogout = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.AdminPanel.route) {
            AdminPanelScreen(onBack = { navController.popBackStack() })
        }
    }
}
