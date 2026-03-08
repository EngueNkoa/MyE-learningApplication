package com.benjaminnkoa.mye_learning_application.data

import com.benjaminnkoa.mye_learning_application.model.Result
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DownloadRepository @Inject constructor(
    private val downloadDao: DownloadDao
) {
    fun getAllDownloads(): Flow<List<DownloadedLesson>> =
        downloadDao.getAllDownloads()

    fun getDownloadsByCourse(courseId: String): Flow<List<DownloadedLesson>> =
        downloadDao.getDownloadsByCourse(courseId)

    suspend fun saveDownload(lesson: DownloadedLesson): Result<Unit> {
        return try {
            downloadDao.insertDownload(lesson)
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error(e.message ?: "Unknown error")
        }
    }

    suspend fun deleteDownload(lesson: DownloadedLesson): Result<Unit> {
        return try {
            downloadDao.deleteDownload(lesson)
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error(e.message ?: "Unknown error")
        }
    }

    suspend fun isLessonDownloaded(lessonId: String): Boolean =
        downloadDao.getDownloadByLessonId(lessonId) != null
}