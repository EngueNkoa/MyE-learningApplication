package com.benjaminnkoa.mye_learning_application.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "downloaded_lessons")
data class DownloadedLesson(
    @PrimaryKey val lessonId: String,
    val courseId: String,
    val title: String,
    val contentType: String,
    val localPath: String,
    val downloadedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "progress")
data class ProgressEntity(
    @PrimaryKey val id: String, // userId_lessonId
    val userId: String,
    val courseId: String,
    val lessonId: String,
    val completed: Boolean = false,
    val lastAccessed: Long = System.currentTimeMillis()
)