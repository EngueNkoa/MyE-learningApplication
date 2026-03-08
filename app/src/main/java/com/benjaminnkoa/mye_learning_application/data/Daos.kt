package com.benjaminnkoa.mye_learning_application.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface DownloadDao {
    @Query("SELECT * FROM downloaded_lessons")
    fun getAllDownloads(): Flow<List<DownloadedLesson>>

    @Query("SELECT * FROM downloaded_lessons WHERE courseId = :courseId")
    fun getDownloadsByCourse(courseId: String): Flow<List<DownloadedLesson>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDownload(lesson: DownloadedLesson)

    @Delete
    suspend fun deleteDownload(lesson: DownloadedLesson)

    @Query("SELECT * FROM downloaded_lessons WHERE lessonId = :lessonId")
    suspend fun getDownloadByLessonId(lessonId: String): DownloadedLesson?
}

@Dao
interface ProgressDao {
    @Query("SELECT * FROM progress WHERE userId = :userId")
    fun getProgressByUser(userId: String): Flow<List<ProgressEntity>>

    @Query("SELECT * FROM progress WHERE userId = :userId AND courseId = :courseId")
    fun getProgressByCourse(userId: String, courseId: String): Flow<List<ProgressEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProgress(progress: ProgressEntity)

    @Query("SELECT COUNT(*) FROM progress WHERE userId = :userId AND courseId = :courseId AND completed = 1")
    suspend fun getCompletedLessonsCount(userId: String, courseId: String): Int
}