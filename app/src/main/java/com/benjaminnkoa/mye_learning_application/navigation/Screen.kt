package com.benjaminnkoa.mye_learning_application.navigation

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Register : Screen("register")
    object CourseList : Screen("course_list")
    object CourseDetail : Screen("course_detail/{courseId}") {
        fun createRoute(courseId: String) = "course_detail/$courseId"
    }
    object LessonViewer : Screen("lesson_viewer/{lessonId}/{courseId}") {
        fun createRoute(lessonId: String, courseId: String) = "lesson_viewer/$lessonId/$courseId"
    }
    object Downloads : Screen("downloads")
    object Progress : Screen("progress")
    object Settings : Screen("settings")
    object AdminPanel : Screen("admin_panel")
}
