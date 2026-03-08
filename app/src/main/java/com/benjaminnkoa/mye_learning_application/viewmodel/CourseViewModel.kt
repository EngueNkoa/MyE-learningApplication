package com.benjaminnkoa.mye_learning_application.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.benjaminnkoa.mye_learning_application.data.CourseRepository
import com.benjaminnkoa.mye_learning_application.model.Course
import com.benjaminnkoa.mye_learning_application.model.Lesson
import com.benjaminnkoa.mye_learning_application.model.Result
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CourseViewModel @Inject constructor(
    private val courseRepository: CourseRepository
) : ViewModel() {

    private val _courses = MutableStateFlow<Result<List<Course>>>(Result.Loading)
    val courses: StateFlow<Result<List<Course>>> = _courses

    private val _lessons = MutableStateFlow<Result<List<Lesson>>>(Result.Loading)
    val lessons: StateFlow<Result<List<Lesson>>> = _lessons

    private val _selectedCourse = MutableStateFlow<Course?>(null)
    val selectedCourse: StateFlow<Course?> = _selectedCourse

    fun loadCourses() {
        viewModelScope.launch {
            _courses.value = Result.Loading
            _courses.value = courseRepository.getCourses()
        }
    }

    fun loadLessons(courseId: String) {
        viewModelScope.launch {
            _lessons.value = Result.Loading
            _lessons.value = courseRepository.getLessons(courseId)
        }
    }

    fun selectCourse(course: Course) {
        _selectedCourse.value = course
    }

    fun addCourse(course: Course) {
        viewModelScope.launch {
            courseRepository.addCourse(course)
            loadCourses()
        }
    }

    fun addLesson(courseId: String, lesson: Lesson) {
        viewModelScope.launch {
            courseRepository.addLesson(courseId, lesson)
            loadLessons(courseId)
        }
    }

    fun deleteCourse(courseId: String) {
        viewModelScope.launch {
            courseRepository.deleteCourse(courseId)
            loadCourses()
        }
    }
}
