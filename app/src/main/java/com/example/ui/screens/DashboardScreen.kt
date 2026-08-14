package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.i18n.AppLanguage
import com.example.data.i18n.AppStrings
import com.example.data.model.Project
import com.example.ui.components.*
import com.example.ui.theme.*
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun DashboardScreen(
    projects: List<Project>,
    onNewProject: () -> Unit,
    onOpenProject: (Project) -> Unit,
    onDuplicateProject: (Project) -> Unit,
    onDeleteProject: (String) -> Unit,
    onQuickPreset: (String) -> Unit,
    onOpenAllProjects: () -> Unit,
    currentLanguage: AppLanguage = AppLanguage.INDONESIAN,
    strings: AppStrings.StringsDefinition = AppStrings.get(currentLanguage),
    modifier: Modifier = Modifier
) {
    val totalScripts = projects.count { it.script.mainStory.isNotBlank() }.coerceAtLeast(1)
    val totalScenes = projects.sumOf { it.scenes.size }.coerceAtLeast(4)

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp),
        contentPadding = PaddingValues(top = 10.dp, bottom = 100.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        // Welcome Hero Header
        item {
            Column(
                modifier = Modifier.padding(top = 4.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = strings.welcomeGreeting,
                    style = MaterialTheme.typography.labelSmall,
                    color = Slate400,
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = 2.sp
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = strings.createYourNext,
                        style = MaterialTheme.typography.headlineLarge,
                        fontWeight = FontWeight.Bold,
                        color = Slate100
                    )
                    Text(
                        text = strings.story,
                        style = MaterialTheme.typography.headlineLarge,
                        fontWeight = FontWeight.ExtraBold,
                        color = StudioGold
                    )
                }

                Text(
                    text = strings.heroSubtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Slate400,
                    lineHeight = 20.sp,
                    modifier = Modifier.padding(top = 2.dp)
                )
            }
        }

        // Primary Action Button (Amber Glow)
        item {
            FrostedPrimaryButton(
                text = strings.createNewProject,
                onClick = onNewProject,
                icon = Icons.Default.AddCircle,
                testTag = "create_new_project_hero_button"
            )
        }

        // Frosted Stat Cards Row
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                FrostedStatCard(
                    title = strings.statTotalScripts,
                    value = "$totalScripts",
                    badgeText = "+12%",
                    badgeColor = StudioEmerald,
                    modifier = Modifier.weight(1f)
                )
                FrostedStatCard(
                    title = strings.statScenesGenerated,
                    value = "$totalScenes",
                    badgeText = strings.statWeekly,
                    badgeColor = StudioGold,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // Studio Presets Section
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "⚡ ${strings.studioPresetsTitle}",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = Slate300
                    )
                    Text(
                        text = strings.highRetentionBadge,
                        style = MaterialTheme.typography.labelSmall,
                        color = StudioGold,
                        fontWeight = FontWeight.Bold
                    )
                }

                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    val presets = if (currentLanguage == AppLanguage.INDONESIAN) {
                        listOf(
                            Triple("Dokumenter Keuangan", "Keuangan Pribadi & Investasi", StudioGold),
                            Triple("Teknologi & AI", "Kecerdasan Buatan & Masa Depan", StudioIndigo),
                            Triple("Geopolitik & Sejarah", "Geopolitik & Sejarah Dunia", StudioCyan),
                            Triple("Misteri & Investigasi", "Kasus Nyata & Investigasi", StudioRose)
                        )
                    } else {
                        listOf(
                            Triple("Finance Documentary", "Personal Finance", StudioGold),
                            Triple("AI Tech Deep-Dive", "Artificial Intelligence", StudioIndigo),
                            Triple("Geopolitics & History", "Geopolitics & Power", StudioCyan),
                            Triple("True Mystery & Crime", "True Mystery & Espionage", StudioRose)
                        )
                    }

                    items(presets) { (name, niche, color) ->
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = FrostedGlassSurface,
                            border = BorderStroke(1.dp, FrostedGlassBorder),
                            modifier = Modifier
                                .clickable { onQuickPreset(niche) }
                                .testTag("preset_chip_${niche.lowercase().replace(" ", "_")}")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(8.dp)
                                        .clip(CircleShape)
                                        .background(color)
                                )
                                Text(
                                    text = name,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Slate200
                                )
                            }
                        }
                    }
                }
            }
        }

        // Recent Projects Section Header
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = strings.recentProjectsTitle,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = Slate300
                )
                Text(
                    text = strings.viewAll,
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp),
                    fontWeight = FontWeight.Bold,
                    color = StudioGold,
                    letterSpacing = 1.sp,
                    modifier = Modifier
                        .clickable { onOpenAllProjects() }
                        .padding(4.dp)
                )
            }
        }

        // Projects List
        if (projects.isEmpty()) {
            item {
                FrostedCard(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.VideoLibrary,
                            contentDescription = null,
                            tint = Slate500,
                            modifier = Modifier.size(44.dp)
                        )
                        Text(
                            text = strings.noProjectsYet,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Slate100
                        )
                        Text(
                            text = strings.noProjectsDesc,
                            style = MaterialTheme.typography.bodySmall,
                            color = Slate400
                        )
                    }
                }
            }
        } else {
            items(projects.take(5)) { project ->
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

@Composable
fun FrostedProjectCardItem(
    project: Project,
    strings: AppStrings.StringsDefinition,
    onOpen: () -> Unit,
    onDuplicate: () -> Unit,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier
) {
    var menuExpanded by remember { mutableStateOf(false) }

    FrostedCard(
        modifier = modifier
            .fillMaxWidth()
            .testTag("project_card_${project.id}"),
        shape = RoundedCornerShape(24.dp),
        onClick = onOpen
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            // Top row with status badge and options
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                FrostedBadge(
                    text = if (project.status == "Completed") strings.statusCompleted else strings.statusDraft,
                    color = if (project.status == "Completed") StudioEmerald else StudioGold
                )

                Box {
                    IconButton(
                        onClick = { menuExpanded = true },
                        modifier = Modifier.size(28.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.MoreVert,
                            contentDescription = "Options",
                            tint = Slate400,
                            modifier = Modifier.size(18.dp)
                        )
                    }

                    DropdownMenu(
                        expanded = menuExpanded,
                        onDismissRequest = { menuExpanded = false },
                        modifier = Modifier.background(FrostedNavBackground)
                    ) {
                        DropdownMenuItem(
                            text = { Text(strings.openStudio, color = Slate100) },
                            onClick = {
                                menuExpanded = false
                                onOpen()
                            },
                            leadingIcon = {
                                Icon(Icons.Default.MovieCreation, contentDescription = null, tint = StudioGold)
                            }
                        )
                        DropdownMenuItem(
                            text = { Text(strings.duplicate, color = Slate100) },
                            onClick = {
                                menuExpanded = false
                                onDuplicate()
                            },
                            leadingIcon = {
                                Icon(Icons.Default.ContentCopy, contentDescription = null, tint = StudioIndigoLight)
                            }
                        )
                        DropdownMenuItem(
                            text = { Text(strings.delete, color = StudioRose) },
                            onClick = {
                                menuExpanded = false
                                onDelete()
                            },
                            leadingIcon = {
                                Icon(Icons.Default.Delete, contentDescription = null, tint = StudioRose)
                            }
                        )
                    }
                }
            }

            // Main Content Row (Thumbnail placeholder + Info)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Thumbnail Box
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(Slate800)
                        .border(BorderStroke(1.dp, FrostedGlassBorder), RoundedCornerShape(14.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = if (project.videoRatio == "9:16") Icons.Outlined.StayCurrentPortrait else Icons.Outlined.Image,
                            contentDescription = null,
                            tint = Slate500,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = if (project.videoRatio == "9:16") "9:16" else "16:9",
                            fontSize = 8.sp,
                            fontWeight = FontWeight.Bold,
                            color = Slate500
                        )
                    }
                }

                // Project Details
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    Text(
                        text = project.name,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Slate100,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = "${project.niche} • ${project.durationMinutes} Min",
                        style = MaterialTheme.typography.bodySmall,
                        color = Slate500,
                        fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
                    )

                    // Progress Bar
                    val progressFloat = (project.progress / 100f).coerceIn(0.1f, 1f)
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 4.dp)
                            .height(6.dp)
                            .clip(RoundedCornerShape(3.dp))
                            .background(Color.White.copy(alpha = 0.05f))
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(progressFloat)
                                .fillMaxHeight()
                                .clip(RoundedCornerShape(3.dp))
                                .background(
                                    Brush.horizontalGradient(
                                        colors = listOf(StudioGold, StudioOrange)
                                    )
                                )
                        )
                    }

                    Text(
                        text = if (project.scenes.isNotEmpty()) "${project.scenes.size} Scenes • ${project.storyboardFrames.size} Storyboard Frames" else "Generating Storyboard scenes...",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Medium,
                        color = Slate400,
                        modifier = Modifier.padding(top = 2.dp)
                    )
                }
            }
        }
    }
}
