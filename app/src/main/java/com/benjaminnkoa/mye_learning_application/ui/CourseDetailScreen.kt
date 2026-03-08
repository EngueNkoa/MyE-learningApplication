package com.benjaminnkoa.mye_learning_application.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.benjaminnkoa.mye_learning_application.model.Lesson
import com.benjaminnkoa.mye_learning_application.model.Result
import com.benjaminnkoa.mye_learning_application.viewmodel.CourseViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CourseDetailScreen(
    courseId: String,
    onLessonClick: (Lesson) -> Unit,
    onBack: () -> Unit,
    viewModel: CourseViewModel = hiltViewModel()
) {
    val lessonsState by viewModel.lessons.collectAsState()
    val course by viewModel.selectedCourse.collectAsState()

    LaunchedEffect(courseId) { viewModel.loadLessons(courseId) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(course?.title ?: "Cours") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, "Retour")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            course?.let {
                Text(text = it.description, style = MaterialTheme.typography.bodyMedium)
                Spacer(modifier = Modifier.height(8.dp))
                AssistChip(onClick = {}, label = { Text(it.category) })
                Spacer(modifier = Modifier.height(16.dp))
            }

            Text("Leçons", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))

            when (lessonsState) {
                is Result.Loading -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                }
                is Result.Error -> {
                    Text(
                        text = (lessonsState as Result.Error).message,
                        color = MaterialTheme.colorScheme.error
                    )
                }
                is Result.Success -> {
                    val lessons = (lessonsState as Result.Success<List<Lesson>>).data
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(lessons) { lesson ->
                            LessonItem(lesson = lesson, onClick = { onLessonClick(lesson) })
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun LessonItem(lesson: Lesson, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = when (lesson.contentType) {
                    "video" -> Icons.Default.PlayCircle
                    "pdf" -> Icons.Default.PictureAsPdf
                    else -> Icons.Default.Article
                },
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = lesson.title, fontWeight = FontWeight.Medium)
                Text(
                    text = lesson.contentType.uppercase(),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Icon(Icons.Default.ChevronRight, contentDescription = null)
        }
    }
}
