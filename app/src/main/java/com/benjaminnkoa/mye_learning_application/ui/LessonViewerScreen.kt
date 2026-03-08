package com.benjaminnkoa.mye_learning_application.ui

import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import com.benjaminnkoa.mye_learning_application.viewmodel.CourseViewModel
import com.benjaminnkoa.mye_learning_application.viewmodel.ProgressViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LessonViewerScreen(
    lessonId: String,
    courseId: String,
    onBack: () -> Unit,
    userId: String,
    courseViewModel: CourseViewModel = hiltViewModel(),
    progressViewModel: ProgressViewModel = hiltViewModel()
) {
    val lessonsState by courseViewModel.lessons.collectAsState()
    val context = LocalContext.current

    val lesson = remember(lessonsState) {
        val lessons = (lessonsState as? com.benjaminnkoa.mye_learning_application.model.Result.Success)?.data
        lessons?.find { it.id == lessonId }
    }

    val exoPlayer = remember {
        ExoPlayer.Builder(context).build()
    }

    DisposableEffect(lesson) {
        if (lesson?.contentType == "video" && lesson.contentUrl.isNotEmpty()) {
            exoPlayer.setMediaItem(MediaItem.fromUri(lesson.contentUrl))
            exoPlayer.prepare()
        }
        onDispose { exoPlayer.release() }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(lesson?.title ?: "Leçon") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, "Retour")
                    }
                },
                actions = {
                    IconButton(onClick = {
                        lesson?.let {
                            progressViewModel.markCompleted(userId, courseId, lessonId)
                        }
                    }) {
                        Icon(Icons.Default.CheckCircle, "Marquer terminé")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            when (lesson?.contentType) {
                "video" -> {
                    AndroidView(
                        factory = {
                            PlayerView(it).apply {
                                player = exoPlayer
                                layoutParams = FrameLayout.LayoutParams(
                                    ViewGroup.LayoutParams.MATCH_PARENT,
                                    600
                                )
                            }
                        },
                        modifier = Modifier.fillMaxWidth().height(220.dp)
                    )
                }
                "pdf" -> {
                    Box(
                        modifier = Modifier.fillMaxWidth().height(220.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(Icons.Default.PictureAsPdf, null, modifier = Modifier.size(64.dp))
                            Spacer(modifier = Modifier.height(8.dp))
                            Button(onClick = {}) { Text("Ouvrir le PDF") }
                        }
                    }
                }
                else -> {
                    Box(
                        modifier = Modifier.fillMaxWidth().height(100.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Article, null, modifier = Modifier.size(64.dp))
                    }
                }
            }

            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = lesson?.title ?: "",
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.titleLarge
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = lesson?.description ?: "",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}
