package com.benjaminnkoa.mye_learning_application.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.benjaminnkoa.mye_learning_application.data.DownloadRepository
import com.benjaminnkoa.mye_learning_application.data.DownloadedLesson
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DownloadViewModel @Inject constructor(
    private val downloadRepository: DownloadRepository
) : ViewModel() {

    private val _downloads = MutableStateFlow<List<DownloadedLesson>>(emptyList())
    val downloads: StateFlow<List<DownloadedLesson>> = _downloads

    fun loadDownloads() {
        viewModelScope.launch {
            downloadRepository.getAllDownloads().collect {
                _downloads.value = it
            }
        }
    }

    fun saveDownload(lesson: DownloadedLesson) {
        viewModelScope.launch {
            downloadRepository.saveDownload(lesson)
        }
    }

    fun deleteDownload(lesson: DownloadedLesson) {
        viewModelScope.launch {
            downloadRepository.deleteDownload(lesson)
            loadDownloads()
        }
    }
}
