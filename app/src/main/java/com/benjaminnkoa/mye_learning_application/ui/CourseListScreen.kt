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
import com.benjaminnkoa.mye_learning_application.model.Course
import com.benjaminnkoa.mye_learning_application.model.Result
import com.benjaminnkoa.mye_learning_application.viewmodel.CourseViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CourseListScreen(
    onCourseClick: (Course) -> Unit,
    onNavigateToDownloads: () -> Unit,
    onNavigateToProgress: () -> Unit,
    onNavigateToSettings: () -> Unit,
    onNavigateToAdmin: () -> Unit,
    isAdmin: Boolean = false,
    viewModel: CourseViewModel = hiltViewModel()
) {
    val coursesState by viewModel.courses.collectAsState()
    var searchQuery by remember { mutableStateOf("") }

    LaunchedEffect(Unit) { viewModel.loadCourses() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mes Cours") },
                actions = {
                    if (isAdmin) {
                        IconButton(onClick = onNavigateToAdmin) {
                            Icon(Icons.Default.AdminPanelSettings, "Admin")
                        }
                    }
                    IconButton(onClick = onNavigateToSettings) {
                        Icon(Icons.Default.Settings, "Settings")
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Home, "Cours") },
                    label = { Text("Cours") },
                    selected = true,
                    onClick = {}
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Download, "Téléchargements") },
                    label = { Text("Téléchargés") },
                    selected = false,
                    onClick = onNavigateToDownloads
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.BarChart, "Progression") },
                    label = { Text("Progression") },
                    selected = false,
                    onClick = onNavigateToProgress
                )
            }
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                label = { Text("Rechercher un cours...") },
                leadingIcon = { Icon(Icons.Default.Search, "Search") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))

            when (coursesState) {
                is Result.Loading -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                }
                is Result.Error -> {
                    Text(
                        text = (coursesState as Result.Error).message,
                        color = MaterialTheme.colorScheme.error
                    )
                }
                is Result.Success -> {
                    val courses = (coursesState as Result.Success<List<Course>>).data
                        .filter { it.title.contains(searchQuery, ignoreCase = true) }
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        items(courses) { course ->
                            CourseCard(course = course, onClick = { onCourseClick(course) })
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CourseCard(course: Course, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = course.title, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = course.description, style = MaterialTheme.typography.bodyMedium, maxLines = 2)
            Spacer(modifier = Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                AssistChip(onClick = {}, label = { Text(course.category) })
                Text(text = "${course.lessonCount} leçons", style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}
