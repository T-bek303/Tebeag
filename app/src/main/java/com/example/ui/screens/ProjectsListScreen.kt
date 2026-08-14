package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.i18n.AppLanguage
import com.example.data.i18n.AppStrings
import com.example.data.model.Project
import com.example.ui.components.*
import com.example.ui.theme.*

@Composable
fun ProjectsListScreen(
    projects: List<Project>,
    onOpenProject: (Project) -> Unit,
    onNewProject: () -> Unit,
    onDuplicateProject: (Project) -> Unit,
    onDeleteProject: (String) -> Unit,
    currentLanguage: AppLanguage = AppLanguage.INDONESIAN,
    strings: AppStrings.StringsDefinition = AppStrings.get(currentLanguage),
    modifier: Modifier = Modifier
) {
    var searchQuery by remember { mutableStateOf("") }
    val allLabel = if (currentLanguage == AppLanguage.INDONESIAN) "Semua" else "All"
    var selectedNicheFilter by remember(allLabel) { mutableStateOf(allLabel) }

    val allNiches = remember(projects, allLabel) {
        listOf(allLabel) + projects.map { it.niche }.filter { it.isNotBlank() }.distinct()
    }

    val filteredProjects = remember(projects, searchQuery, selectedNicheFilter, allLabel) {
        projects.filter { project ->
            val matchesQuery = project.name.contains(searchQuery, ignoreCase = true) ||
                    project.niche.contains(searchQuery, ignoreCase = true) ||
                    project.selectedTitle.contains(searchQuery, ignoreCase = true)
            val matchesNiche = selectedNicheFilter == allLabel || project.niche.equals(selectedNicheFilter, ignoreCase = true)
            matchesQuery && matchesNiche
        }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp),
        contentPadding = PaddingValues(top = 12.dp, bottom = 100.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Top Header
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = strings.projectsTitle,
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = Slate100
                    )
                    Text(
                        text = strings.projectsSubtitle(projects.size),
                        style = MaterialTheme.typography.bodySmall,
                        color = Slate400
                    )
                }

                Button(
                    onClick = onNewProject,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = StudioGold,
                        contentColor = FrostedDarkBackground
                    ),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
                    modifier = Modifier.testTag("new_project_header_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = strings.newProjectShort,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }
            }
        }

        // Search Bar in Frosted Glass
        item {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = {
                    Text(strings.searchPlaceholder, color = Slate500, fontSize = 14.sp)
                },
                leadingIcon = {
                    Icon(Icons.Default.Search, contentDescription = "Search", tint = Slate400)
                },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = { searchQuery = "" }) {
                            Icon(Icons.Default.Close, contentDescription = "Clear", tint = Slate400)
                        }
                    }
                },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = FrostedGlassSurface,
                    unfocusedContainerColor = FrostedGlassSurface,
                    focusedBorderColor = StudioGold,
                    unfocusedBorderColor = FrostedGlassBorder,
                    focusedTextColor = Slate100,
                    unfocusedTextColor = Slate100
                ),
                shape = RoundedCornerShape(16.dp),
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("project_search_field")
            )
        }

        // Niche Filters
        if (allNiches.size > 1) {
            item {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(allNiches) { niche ->
                        val isSelected = selectedNicheFilter == niche
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = if (isSelected) StudioGold else FrostedGlassSurface,
                            border = BorderStroke(
                                1.dp,
                                if (isSelected) StudioGold else FrostedGlassBorder
                            ),
                            modifier = Modifier
                                .clickable { selectedNicheFilter = niche }
                                .testTag("niche_filter_${niche.lowercase().replace(" ", "_")}")
                        ) {
                            Text(
                                text = niche,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                color = if (isSelected) FrostedDarkBackground else Slate300,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                            )
                        }
                    }
                }
            }
        }

        // Project Items
        if (filteredProjects.isEmpty()) {
            item {
                FrostedCard(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(32.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.SearchOff,
                            contentDescription = null,
                            tint = Slate500,
                            modifier = Modifier.size(44.dp)
                        )
                        Text(
                            text = strings.noMatchingProjects,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Slate100
                        )
                        Text(
                            text = strings.noMatchingProjectsDesc,
                            style = MaterialTheme.typography.bodySmall,
                            color = Slate400
                        )
                    }
                }
            }
        } else {
            items(filteredProjects) { project ->
                FrostedProjectCardItem(
                    project = project,
                    strings = strings,
                    onOpen = { onOpenProject(project) },
                    onDuplicate = { onDuplicateProject(project) },
                    onDelete = { onDeleteProject(project.id) }
                )
            }
        }
    }
}
