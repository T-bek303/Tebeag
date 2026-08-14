package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.MainViewModel
import com.example.ui.components.*
import com.example.ui.screens.*
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                TebeagStoryboardApp(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun TebeagStoryboardApp(viewModel: MainViewModel) {
    val projects by viewModel.projects.collectAsStateWithLifecycle()
    val activeProject by viewModel.activeProject.collectAsStateWithLifecycle()
    val currentRoute by viewModel.currentRoute.collectAsStateWithLifecycle()
    val isGenerating by viewModel.isGenerating.collectAsStateWithLifecycle()
    val wizardInitialNiche by viewModel.wizardInitialNiche.collectAsStateWithLifecycle()
    val currentLanguage by viewModel.currentLanguage.collectAsStateWithLifecycle()
    val strings by viewModel.strings.collectAsStateWithLifecycle()

    FrostedBackground {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = androidx.compose.ui.graphics.Color.Transparent,
            topBar = {
                if (currentRoute != "studio" && currentRoute != "wizard") {
                    FrostedHeader(
                        title = "Tebeag",
                        highlight = "Storyboard",
                        notificationCount = 1,
                        currentLanguageName = if (currentLanguage == com.example.data.i18n.AppLanguage.INDONESIAN) "🇮🇩 ID" else "🇬🇧 EN",
                        onToggleLanguage = { viewModel.toggleLanguage() },
                        onNotificationClick = { /* Notifications */ },
                        onProfileClick = { viewModel.navigateTo("settings") }
                    )
                }
            },
            bottomBar = {
                if (currentRoute != "studio" && currentRoute != "wizard") {
                    FrostedBottomNav(
                        currentRoute = currentRoute,
                        onNavigate = { route -> viewModel.navigateTo(route) },
                        onCenterAction = { viewModel.startWizard() },
                        homeLabel = strings.navHome,
                        projectsLabel = strings.navProjects,
                        toolsLabel = strings.navTools,
                        settingsLabel = strings.navSettings
                    )
                }
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                when (currentRoute) {
                    "dashboard" -> {
                        DashboardScreen(
                            projects = projects,
                            onNewProject = { viewModel.startWizard() },
                            onOpenProject = { proj -> viewModel.openProject(proj) },
                            onDuplicateProject = { proj -> viewModel.duplicateProject(proj) },
                            onDeleteProject = { id -> viewModel.deleteProject(id) },
                            onQuickPreset = { niche -> viewModel.startWizard(niche) },
                            onOpenAllProjects = { viewModel.navigateTo("projects") },
                            currentLanguage = currentLanguage,
                            strings = strings
                        )
                    }

                    "projects" -> {
                        ProjectsListScreen(
                            projects = projects,
                            onOpenProject = { proj -> viewModel.openProject(proj) },
                            onNewProject = { viewModel.startWizard() },
                            onDuplicateProject = { proj -> viewModel.duplicateProject(proj) },
                            onDeleteProject = { id -> viewModel.deleteProject(id) },
                            currentLanguage = currentLanguage,
                            strings = strings
                        )
                    }

                    "wizard" -> {
                        ProjectWizardScreen(
                            initialNiche = wizardInitialNiche,
                            isGenerating = isGenerating,
                            onCancel = { viewModel.navigateTo("dashboard") },
                            onGenerateWithAi = { niche, topic, audience, ratio, duration, tone, charName, charDesc ->
                                viewModel.createProjectWithAi(
                                    niche = niche,
                                    topic = topic,
                                    targetAudience = audience,
                                    videoRatio = ratio,
                                    durationMinutes = duration,
                                    tone = tone,
                                    characterName = charName,
                                    characterDescription = charDesc
                                )
                            },
                            currentLanguage = currentLanguage,
                            strings = strings
                        )
                    }

                    "studio" -> {
                        activeProject?.let { project ->
                            ProjectStudioScreen(
                                project = project,
                                onBack = { viewModel.closeStudio() },
                                onUpdateProject = { updated -> viewModel.updateProject(updated) },
                                onRegenerateSection = { section -> /* Regeneration */ },
                                currentLanguage = currentLanguage,
                                strings = strings
                            )
                        } ?: run {
                            viewModel.navigateTo("dashboard")
                        }
                    }

                    "tools" -> {
                        StandaloneToolsScreen(
                            onGenerateToolContent = { toolType, input, onResult ->
                                viewModel.runStandaloneTool(toolType, input, onResult)
                            },
                            currentLanguage = currentLanguage,
                            strings = strings
                        )
                    }

                    "settings" -> {
                        SettingsScreen(
                            currentLanguage = currentLanguage,
                            onLanguageChange = { newLang -> viewModel.setLanguage(newLang) },
                            onResetSampleData = { viewModel.resetSampleData() },
                            strings = strings
                        )
                    }
                }
            }
        }
    }
}
