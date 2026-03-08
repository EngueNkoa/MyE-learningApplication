package com.benjaminnkoa.mye_learning_application.data

import com.benjaminnkoa.mye_learning_application.model.Course
import com.benjaminnkoa.mye_learning_application.model.Lesson
import com.benjaminnkoa.mye_learning_application.model.Result
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CourseRepository @Inject constructor(
    private val firestore: FirebaseFirestore
) {
    suspend fun getCourses(): Result<List<Course>> {
        return try {
            val snapshot = firestore.collection("courses").get().await()
            val courses = snapshot.toObjects(Course::class.java)
            Result.Success(courses)
        } catch (e: Exception) {
            Result.Error(e.message ?: "Unknown error")
        }
    }

    suspend fun getCourseById(courseId: String): Result<Course> {
        return try {
            val doc = firestore.collection("courses").document(courseId).get().await()
            val course = doc.toObject(Course::class.java) ?: return Result.Error("Course not found")
            Result.Success(course)
        } catch (e: Exception) {
            Result.Error(e.message ?: "Unknown error")
        }
    }

    suspend fun getLessons(courseId: String): Result<List<Lesson>> {
        return try {
            val snapshot = firestore.collection("courses")
                .document(courseId)
                .collection("lessons")
                .orderBy("order")
                .get().await()
            val lessons = snapshot.toObjects(Lesson::class.java)
            Result.Success(lessons)
        } catch (e: Exception) {
            Result.Error(e.message ?: "Unknown error")
        }
    }

    suspend fun addCourse(course: Course): Result<String> {
        return try {
            val docRef = firestore.collection("courses").add(course).await()
            Result.Success(docRef.id)
        } catch (e: Exception) {
            Result.Error(e.message ?: "Unknown error")
        }
    }

    suspend fun addLesson(courseId: String, lesson: Lesson): Result<String> {
        return try {
            val docRef = firestore.collection("courses")
                .document(courseId)
                .collection("lessons")
                .add(lesson).await()
            Result.Success(docRef.id)
        } catch (e: Exception) {
            Result.Error(e.message ?: "Unknown error")
        }
    }

    suspend fun deleteCourse(courseId: String): Result<Unit> {
        return try {
            firestore.collection("courses").document(courseId).delete().await()
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error(e.message ?: "Unknown error")
        }
    }
}