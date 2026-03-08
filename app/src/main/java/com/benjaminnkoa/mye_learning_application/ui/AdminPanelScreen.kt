package com.benjaminnkoa.mye_learning_application.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.benjaminnkoa.mye_learning_application.model.Course
import com.benjaminnkoa.mye_learning_application.viewmodel.CourseViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminPanelScreen(
    onBack: () -> Unit,
    viewModel: CourseViewModel = hiltViewModel()
) {
    var showAddCourse by remember { mutableStateOf(false) }
    var courseTitle by remember { mutableStateOf("") }
    var courseDesc by remember { mutableStateOf("") }
    var courseCategory by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Panel Admin") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, "Retour")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showAddCourse = true }) {
                Icon(Icons.Default.Add, "Ajouter cours")
            }
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            Text("Gestion des contenus", fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(16.dp))

            Card(modifier = Modifier.fillMaxWidth()) {
                ListItem(
                    headlineContent = { Text("Ajouter un cours") },
                    leadingContent = { Icon(Icons.Default.Add, null) },
                    trailingContent = { Icon(Icons.Default.ChevronRight, null) },
                    modifier = Modifier.clickable { showAddCourse = true }
                )
                HorizontalDivider()
                ListItem(
                    headlineContent = { Text("Gérer les utilisateurs") },
                    leadingContent = { Icon(Icons.Default.People, null) },
                    trailingContent = { Icon(Icons.Default.ChevronRight, null) }
                )
                HorizontalDivider()
                ListItem(
                    headlineContent = { Text("Statistiques") },
                    leadingContent = { Icon(Icons.Default.BarChart, null) },
                    trailingContent = { Icon(Icons.Default.ChevronRight, null) }
                )
            }
        }
    }

    if (showAddCourse) {
        AlertDialog(
            onDismissRequest = { showAddCourse = false },
            title = { Text("Nouveau cours") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = courseTitle,
                        onValueChange = { courseTitle = it },
                        label = { Text("Titre") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = courseDesc,
                        onValueChange = { courseDesc = it },
                        label = { Text("Description") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = courseCategory,
                        onValueChange = { courseCategory = it },
                        label = { Text("Catégorie") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(onClick = {
                    if (courseTitle.isNotEmpty()) {
                        viewModel.addCourse(
                            Course(
                                title = courseTitle,
                                description = courseDesc,
                                category = courseCategory
                            )
                        )
                        showAddCourse = false
                        courseTitle = ""
                        courseDesc = ""
                        courseCategory = ""
                    }
                }) { Text("Ajouter") }
            },
            dismissButton = {
                TextButton(onClick = { showAddCourse = false }) { Text("Annuler") }
            }
        )
    }
}
