package com.benjaminnkoa.mye_learning_application.model

data class User(
    val uid: String = "",
    val email: String = "",
    val displayName: String = "",
    val role: String = "student", // "student" or "admin"
    val createdAt: Long = System.currentTimeMillis()
)

data class Course(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val category: String = "",
    val thumbnailUrl: String = "",
    val authorId: String = "",
    val authorName: String = "",
    val createdAt: Long = System.currentTimeMillis(),
    val lessonCount: Int = 0
)

data class Lesson(
    val id: String = "",
    val courseId: String = "",
    val title: String = "",
    val description: String = "",
    val contentType: String = "video", // "video", "pdf", "text"
    val contentUrl: String = "",
    val duration: Int = 0,
    val order: Int = 0
)

data class Progress(
    val userId: String = "",
    val courseId: String = "",
    val lessonId: String = "",
    val completed: Boolean = false,
    val lastAccessed: Long = System.currentTimeMillis()
)