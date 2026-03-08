package com.benjaminnkoa.mye_learning_application.data

import com.benjaminnkoa.mye_learning_application.model.Result
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ProgressRepository @Inject constructor(
    private val progressDao: ProgressDao
) {
    fun getProgressByUser(userId: String): Flow<List<ProgressEntity>> =
        progressDao.getProgressByUser(userId)

    fun getProgressByCourse(userId: String, courseId: String): Flow<List<ProgressEntity>> =
        progressDao.getProgressByCourse(userId, courseId)

    suspend fun markLessonCompleted(
        userId: String,
        courseId: String,
        lessonId: String
    ): Result<Unit> {
        return try {
            val progress = ProgressEntity(
                id = "${userId}_${lessonId}",
                userId = userId,
                courseId = courseId,
                lessonId = lessonId,
                completed = true
            )
            progressDao.insertProgress(progress)
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error(e.message ?: "Unknown error")
        }
    }

    suspend fun getCompletionPercentage(
        userId: String,
        courseId: String,
        totalLessons: Int
    ): Float {
        if (totalLessons == 0) return 0f
        val completed = progressDao.getCompletedLessonsCount(userId, courseId)
        return (completed.toFloat() / totalLessons.toFloat()) * 100f
    }
}