package com.benjaminnkoa.mye_learning_application.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.benjaminnkoa.mye_learning_application.data.ProgressRepository
import com.benjaminnkoa.mye_learning_application.data.ProgressEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProgressViewModel @Inject constructor(
    private val progressRepository: ProgressRepository
) : ViewModel() {

    private val _progress = MutableStateFlow<List<ProgressEntity>>(emptyList())
    val progress: StateFlow<List<ProgressEntity>> = _progress

    private val _completionPercent = MutableStateFlow(0f)
    val completionPercent: StateFlow<Float> = _completionPercent

    fun loadProgress(userId: String) {
        viewModelScope.launch {
            progressRepository.getProgressByUser(userId).collect {
                _progress.value = it
            }
        }
    }

    fun loadCourseProgress(userId: String, courseId: String, totalLessons: Int) {
        viewModelScope.launch {
            _completionPercent.value = progressRepository
                .getCompletionPercentage(userId, courseId, totalLessons)
        }
    }

    fun markCompleted(userId: String, courseId: String, lessonId: String) {
        viewModelScope.launch {
            progressRepository.markLessonCompleted(userId, courseId, lessonId)
        }
    }
}
