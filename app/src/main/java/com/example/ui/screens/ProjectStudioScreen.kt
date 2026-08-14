package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.compose.animation.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.*
import com.example.ui.components.*
import com.example.ui.theme.*

@Composable
fun ProjectStudioScreen(
    project: Project,
    onBack: () -> Unit,
    onUpdateProject: (Project) -> Unit,
    onRegenerateSection: (String) -> Unit,
    currentLanguage: com.example.data.i18n.AppLanguage = com.example.data.i18n.AppLanguage.INDONESIAN,
    strings: com.example.data.i18n.AppStrings.StringsDefinition = com.example.data.i18n.AppStrings.get(currentLanguage),
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var selectedTab by remember { mutableIntStateOf(0) }
    var showExportDialog by remember { mutableStateOf(false) }

    fun copyToClipboard(text: String, label: String = strings.copySuccess) {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        val clip = ClipData.newPlainText("TebeagStoryboard", text)
        clipboard.setPrimaryClip(clip)
        Toast.makeText(context, label, Toast.LENGTH_SHORT).show()
    }

    val tabs = if (currentLanguage == com.example.data.i18n.AppLanguage.INDONESIAN) {
        listOf(
            "Ringkasan",
            "Judul CTR",
            "Naskah",
            "Adegan",
            "Storyboard",
            "Prompt Video",
            "Karakter",
            "Thumbnail",
            "SEO & Tag"
        )
    } else {
        listOf(
            "Overview",
            "Titles",
            "Script",
            "Scenes",
            "Storyboard",
            "Video Prompts",
            "Characters",
            "Thumbnail",
            "SEO & Tags"
        )
    }

    Column(
        modifier = modifier
            .fillMaxSize()
    ) {
        // Top App Bar
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = FrostedNavBackground,
            border = BorderStroke(1.dp, FrostedGlassBorder)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(FrostedGlassSurface)
                            .border(BorderStroke(1.dp, FrostedGlassBorder), CircleShape)
                            .testTag("studio_back_button")
                    ) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = Slate300,
                            modifier = Modifier.size(18.dp)
                        )
                    }

                    Column {
                        Text(
                            text = project.name,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Slate100,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            FrostedBadge(
                                text = project.videoRatio,
                                color = StudioGold
                            )
                            Text(
                                text = "${project.durationMinutes} Min • ${project.scenes.size} Scenes",
                                style = MaterialTheme.typography.labelSmall,
                                color = Slate400
                            )
                        }
                    }
                }

                // Export Button
                Button(
                    onClick = { showExportDialog = true },
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = StudioGold,
                        contentColor = FrostedDarkBackground
                    ),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                    modifier = Modifier.testTag("studio_export_button")
                ) {
                    Icon(Icons.Default.FileDownload, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Export", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                }
            }
        }

        // Horizontal Tabs in Frosted Glass
        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .background(FrostedDarkBackground)
                .padding(vertical = 10.dp, horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            itemsIndexed(tabs) { index, title ->
                val isSelected = selectedTab == index
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = if (isSelected) StudioGold else FrostedGlassSurface,
                    border = BorderStroke(1.dp, if (isSelected) StudioGold else FrostedGlassBorder),
                    modifier = Modifier
                        .clickable { selectedTab = index }
                        .testTag("studio_tab_${title.lowercase().replace(" ", "_")}")
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        color = if (isSelected) FrostedDarkBackground else Slate300,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                    )
                }
            }
        }

        // Tab Content
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp)
        ) {
            when (selectedTab) {
                0 -> OverviewTab(project = project, onSelectTitle = { newTitle ->
                    onUpdateProject(project.copy(selectedTitle = newTitle))
                }, onCopy = ::copyToClipboard)

                1 -> TitlesTab(project = project, onSelectTitle = { newTitle ->
                    onUpdateProject(project.copy(selectedTitle = newTitle))
                }, onCopy = ::copyToClipboard)

                2 -> ScriptTab(project = project, onCopy = ::copyToClipboard)

                3 -> ScenesTab(project = project, onCopy = ::copyToClipboard)

                4 -> StoryboardTab(project = project, onCopy = ::copyToClipboard)

                5 -> VideoPromptsTab(project = project, onCopy = ::copyToClipboard)

                6 -> CharactersTab(project = project, onCopy = ::copyToClipboard)

                7 -> ThumbnailTab(project = project, onCopy = ::copyToClipboard)

                8 -> SeoTab(project = project, onCopy = ::copyToClipboard)
            }
        }
    }

    if (showExportDialog) {
        ExportDialog(
            project = project,
            currentLanguage = currentLanguage,
            onDismiss = { showExportDialog = false },
            onCopy = { text, label ->
                copyToClipboard(text, label)
            }
        )
    }
}

@Composable
private fun OverviewTab(
    project: Project,
    onSelectTitle: (String) -> Unit,
    onCopy: (String, String) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(top = 8.dp, bottom = 100.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            FrostedCard(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Active YouTube Title",
                        style = MaterialTheme.typography.labelSmall,
                        color = StudioGold,
                        fontWeight = FontWeight.Bold
                    )
                    IconButton(
                        onClick = { onCopy(project.selectedTitle.ifBlank { project.name }, "Title copied!") },
                        modifier = Modifier.size(28.dp)
                    ) {
                        Icon(Icons.Outlined.ContentCopy, contentDescription = "Copy", tint = Slate400, modifier = Modifier.size(16.dp))
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = project.selectedTitle.ifBlank { project.name },
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Slate100
                )
            }
        }

        item {
            FrostedCard(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Project Metadata",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = Slate200
                )
                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text("Niche", style = MaterialTheme.typography.labelSmall, color = Slate500)
                        Text(project.niche, style = MaterialTheme.typography.bodyMedium, color = Slate200, fontWeight = FontWeight.SemiBold)
                    }
                    Column {
                        Text("Target Audience", style = MaterialTheme.typography.labelSmall, color = Slate500)
                        Text(project.targetAudience, style = MaterialTheme.typography.bodyMedium, color = Slate200, fontWeight = FontWeight.SemiBold)
                    }
                    Column {
                        Text("Tone", style = MaterialTheme.typography.labelSmall, color = Slate500)
                        Text(project.tone, style = MaterialTheme.typography.bodyMedium, color = Slate200, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }

        item {
            FrostedCard(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Retention Hook (0-15s)",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = StudioGold
                    )
                    IconButton(
                        onClick = { onCopy(project.script.hook, "Hook copied!") },
                        modifier = Modifier.size(28.dp)
                    ) {
                        Icon(Icons.Outlined.ContentCopy, contentDescription = "Copy", tint = Slate400, modifier = Modifier.size(16.dp))
                    }
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = project.script.hook.ifBlank { "Hook is being formulated for viral retention." },
                    style = MaterialTheme.typography.bodyMedium,
                    color = Slate200,
                    lineHeight = 22.sp
                )
            }
        }
    }
}

@Composable
private fun TitlesTab(
    project: Project,
    onSelectTitle: (String) -> Unit,
    onCopy: (String, String) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(top = 8.dp, bottom = 100.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = "High-CTR Title Variations",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Slate100
            )
            Text(
                text = "Tap any title to select it as the primary video title.",
                style = MaterialTheme.typography.bodySmall,
                color = Slate400
            )
        }

        val titles = if (project.titleOptions.isNotEmpty()) {
            project.titleOptions.map { it.title }
        } else {
            listOf(project.name)
        }

        items(titles) { title ->
            val isSelected = project.selectedTitle == title
            FrostedCard(
                modifier = Modifier.fillMaxWidth(),
                backgroundColor = if (isSelected) StudioGold.copy(alpha = 0.12f) else FrostedGlassSurface,
                border = BorderStroke(1.dp, if (isSelected) StudioGold else FrostedGlassBorder),
                onClick = { onSelectTitle(title) }
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        modifier = Modifier.weight(1f),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = if (isSelected) Icons.Default.RadioButtonChecked else Icons.Default.RadioButtonUnchecked,
                            contentDescription = null,
                            tint = if (isSelected) StudioGold else Slate500,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = title,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                            color = if (isSelected) StudioGoldLight else Slate200
                        )
                    }

                    IconButton(
                        onClick = { onCopy(title, "Title copied!") },
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            Icons.Outlined.ContentCopy,
                            contentDescription = "Copy",
                            tint = Slate400,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ScriptTab(
    project: Project,
    onCopy: (String, String) -> Unit
) {
    val script = project.script

    LazyColumn(
        contentPadding = PaddingValues(top = 8.dp, bottom = 100.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Cinematic Video Script",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Slate100
                    )
                    Text(
                        text = "~${project.durationMinutes * 140} words • estimated ${project.durationMinutes} min read",
                        style = MaterialTheme.typography.bodySmall,
                        color = Slate400
                    )
                }

                Button(
                    onClick = {
                        val fullScript = """
                            # ${project.selectedTitle.ifBlank { project.name }}
                            
                            ## 1. HOOK
                            ${script.hook}
                            
                            ## 2. INTRO
                            ${script.introduction}
                            
                            ## 3. MAIN STORY
                            ${script.mainStory}
                            
                            ## 4. CLIMAX
                            ${script.climax}
                            
                            ## 5. OUTRO & CTA
                            ${script.conclusion}
                            ${script.callToAction}
                        """.trimIndent()
                        onCopy(fullScript, "Full script copied!")
                    },
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = FrostedGlassSurface,
                        contentColor = StudioGold
                    ),
                    border = BorderStroke(1.dp, StudioGold.copy(alpha = 0.5f)),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Icon(Icons.Outlined.ContentCopy, contentDescription = null, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Copy Script", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        item {
            ScriptSectionCard(title = "1. Retention Hook (0:00 - 0:15)", content = script.hook, onCopy = onCopy)
        }
        item {
            ScriptSectionCard(title = "2. Cold Open & Setup (0:15 - 1:00)", content = script.introduction, onCopy = onCopy)
        }
        item {
            ScriptSectionCard(title = "3. Deep-Dive & Main Narrative", content = script.mainStory, onCopy = onCopy)
        }
        item {
            ScriptSectionCard(title = "4. The Narrative Climax", content = script.climax, onCopy = onCopy)
        }
        item {
            ScriptSectionCard(title = "5. Outro & Call to Action (CTA)", content = "${script.conclusion}\n\n${script.callToAction}", onCopy = onCopy)
        }
    }
}

@Composable
private fun ScriptSectionCard(
    title: String,
    content: String,
    onCopy: (String, String) -> Unit
) {
    FrostedCard(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = StudioGold
            )
            IconButton(
                onClick = { onCopy(content, "$title copied!") },
                modifier = Modifier.size(26.dp)
            ) {
                Icon(Icons.Outlined.ContentCopy, contentDescription = "Copy", tint = Slate400, modifier = Modifier.size(15.dp))
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = content.ifBlank { "Content will be generated automatically." },
            style = MaterialTheme.typography.bodyMedium,
            color = Slate200,
            lineHeight = 22.sp
        )
    }
}

@Composable
private fun ScenesTab(
    project: Project,
    onCopy: (String, String) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(top = 8.dp, bottom = 100.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Text(
                text = "Scene Breakdown (${project.scenes.size} Scenes)",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Slate100
            )
        }

        items(project.scenes) { scene ->
            FrostedCard(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FrostedBadge(text = "SCENE ${scene.sceneNumber}", color = StudioGold)
                        Text(
                            text = scene.sceneTitle,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = Slate100
                        )
                    }
                    Text(
                        text = "${scene.durationSeconds}s",
                        style = MaterialTheme.typography.labelSmall,
                        color = Slate400
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    FrostedBadge(text = scene.cameraShot, color = StudioIndigoLight)
                    FrostedBadge(text = scene.cameraMovement, color = StudioCyan)
                    FrostedBadge(text = scene.lighting, color = StudioEmerald)
                }

                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "Visual Action:",
                    style = MaterialTheme.typography.labelSmall,
                    color = Slate400,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = scene.visualDescription,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Slate200
                )

                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Narration / Voiceover:",
                    style = MaterialTheme.typography.labelSmall,
                    color = Slate400,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "\"${scene.narration}\"",
                    style = MaterialTheme.typography.bodySmall,
                    color = StudioGoldLight,
                    fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
                )
            }
        }
    }
}

@Composable
private fun StoryboardTab(
    project: Project,
    onCopy: (String, String) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(top = 8.dp, bottom = 100.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "AI Image Prompts (Midjourney / Flux / DALL-E)",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Slate100
                    )
                    Text(
                        text = "Engineered with 8k resolution, photoreal lighting, and camera lens tags.",
                        style = MaterialTheme.typography.bodySmall,
                        color = Slate400
                    )
                }
            }
        }

        items(project.storyboardFrames) { frame ->
            FrostedCard(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    FrostedBadge(text = "FRAME #${frame.frameNumber}", color = StudioGold)

                    IconButton(
                        onClick = { onCopy(frame.promptMidjourney.ifBlank { frame.promptFlux }, "Image prompt #${frame.frameNumber} copied!") },
                        modifier = Modifier.size(28.dp)
                    ) {
                        Icon(Icons.Outlined.ContentCopy, contentDescription = "Copy Prompt", tint = StudioGold, modifier = Modifier.size(16.dp))
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = frame.promptMidjourney.ifBlank { frame.promptFlux },
                    style = MaterialTheme.typography.bodySmall,
                    color = Slate200,
                    fontFamily = FontFamily.Monospace,
                    fontSize = 12.sp,
                    lineHeight = 18.sp
                )
            }
        }
    }
}

@Composable
private fun VideoPromptsTab(
    project: Project,
    onCopy: (String, String) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(top = 8.dp, bottom = 100.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Text(
                text = "Video AI Prompts (Veo / Runway Gen-3 / Sora)",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Slate100
            )
            Text(
                text = "Dynamic cinematic camera movements & motion control syntax.",
                style = MaterialTheme.typography.bodySmall,
                color = Slate400
            )
        }

        items(project.videoPrompts) { prompt ->
            FrostedCard(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        FrostedBadge(text = prompt.targetEngine.uppercase(), color = StudioIndigoLight)
                        Text(
                            text = prompt.cameraMovement,
                            style = MaterialTheme.typography.labelSmall,
                            color = StudioCyan,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    IconButton(
                        onClick = { onCopy(prompt.promptText, "Video prompt copied!") },
                        modifier = Modifier.size(28.dp)
                    ) {
                        Icon(Icons.Outlined.ContentCopy, contentDescription = "Copy", tint = StudioGold, modifier = Modifier.size(16.dp))
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = prompt.promptText,
                    style = MaterialTheme.typography.bodySmall,
                    color = Slate200,
                    fontFamily = FontFamily.Monospace,
                    fontSize = 12.sp,
                    lineHeight = 18.sp
                )
            }
        }
    }
}

@Composable
private fun CharactersTab(
    project: Project,
    onCopy: (String, String) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(top = 8.dp, bottom = 100.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Text(
                text = "Character DNA & Consistency Engine",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Slate100
            )
        }

        items(project.characters) { character ->
            FrostedCard(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = character.name,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = StudioGold
                    )

                    FrostedBadge(text = character.occupation.ifBlank { character.personality }, color = StudioIndigoLight)
                }

                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Visual DNA & Wardrobe:",
                    style = MaterialTheme.typography.labelSmall,
                    color = Slate400,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = character.visualDna,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Slate200
                )

                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "Anchor Prompt Token:",
                    style = MaterialTheme.typography.labelSmall,
                    color = StudioCyan,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = character.consistencyPrompt,
                    style = MaterialTheme.typography.bodySmall,
                    fontFamily = FontFamily.Monospace,
                    color = Slate300
                )
            }
        }
    }
}

@Composable
private fun ThumbnailTab(
    project: Project,
    onCopy: (String, String) -> Unit
) {
    val thumb = project.thumbnail

    LazyColumn(
        contentPadding = PaddingValues(top = 8.dp, bottom = 100.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            FrostedCard(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "YouTube Thumbnail Blueprint",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = StudioGold
                )
                Spacer(modifier = Modifier.height(10.dp))

                Text("Hook Text Overlay (3-4 Words):", style = MaterialTheme.typography.labelSmall, color = Slate400)
                Text(
                    text = thumb.textOverlay.ifBlank { "THE BILLION DOLLAR LIE" },
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Black,
                    color = StudioGoldLight
                )

                Spacer(modifier = Modifier.height(12.dp))
                Text("Visual Composition:", style = MaterialTheme.typography.labelSmall, color = Slate400)
                Text(thumb.composition, style = MaterialTheme.typography.bodyMedium, color = Slate200)

                Spacer(modifier = Modifier.height(12.dp))
                Text("Facial Expression & Emotion:", style = MaterialTheme.typography.labelSmall, color = Slate400)
                Text(thumb.facialExpression, style = MaterialTheme.typography.bodyMedium, color = Slate200)

                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("AI Image Prompt for Thumbnail:", style = MaterialTheme.typography.labelSmall, color = StudioCyan, fontWeight = FontWeight.Bold)
                    IconButton(
                        onClick = { onCopy(thumb.imageGenerationPrompt, "Thumbnail prompt copied!") },
                        modifier = Modifier.size(24.dp)
                    ) {
                        Icon(Icons.Outlined.ContentCopy, contentDescription = "Copy", tint = StudioGold, modifier = Modifier.size(15.dp))
                    }
                }
                Text(
                    text = thumb.imageGenerationPrompt,
                    style = MaterialTheme.typography.bodySmall,
                    fontFamily = FontFamily.Monospace,
                    color = Slate300
                )
            }
        }
    }
}

@Composable
private fun SeoTab(
    project: Project,
    onCopy: (String, String) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(top = 8.dp, bottom = 100.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            FrostedCard(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "YouTube Video Description",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = StudioGold
                    )
                    IconButton(
                        onClick = { onCopy(project.description, "Description copied!") },
                        modifier = Modifier.size(28.dp)
                    ) {
                        Icon(Icons.Outlined.ContentCopy, contentDescription = "Copy", tint = Slate400, modifier = Modifier.size(16.dp))
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = project.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Slate200,
                    lineHeight = 22.sp
                )
            }
        }

        item {
            FrostedCard(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "High-CTR Hashtags & Tags",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = StudioIndigoLight
                    )
                    IconButton(
                        onClick = { onCopy(project.hashtags.joinToString(" "), "Hashtags copied!") },
                        modifier = Modifier.size(28.dp)
                    ) {
                        Icon(Icons.Outlined.ContentCopy, contentDescription = "Copy", tint = Slate400, modifier = Modifier.size(16.dp))
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(project.hashtags) { tag ->
                        FrostedBadge(text = tag, color = StudioGoldLight)
                    }
                }
            }
        }
    }
}

@Composable
private fun ExportDialog(
    project: Project,
    currentLanguage: com.example.data.i18n.AppLanguage,
    onDismiss: () -> Unit,
    onCopy: (String, String) -> Unit
) {
    val strings = com.example.data.i18n.AppStrings.get(currentLanguage)
    var exportTab by remember { mutableIntStateOf(0) } // 0: Markdown, 1: JSON, 2: APK

    val fullMarkdown = """
# ${project.selectedTitle.ifBlank { project.name }}
**Niche:** ${project.niche} | **Duration:** ${project.durationMinutes} Min | **Aspect Ratio:** ${project.videoRatio}

---

## 🎬 HIGH-CTR TITLES
${project.titleOptions.joinToString("\n") { "- ${it.title}" }}

---

## 📜 COMPLETE SCRIPT
### 1. Retention Hook (0:00 - 0:15)
${project.script.hook}

### 2. Cold Open
${project.script.introduction}

### 3. Main Narrative
${project.script.mainStory}

### 4. Climax
${project.script.climax}

### 5. Outro & Call To Action
${project.script.conclusion}
${project.script.callToAction}

---

## 🎨 SCENES & SHOT LIST
${project.scenes.joinToString("\n\n") { scene ->
    "### Scene ${scene.sceneNumber}: ${scene.sceneTitle} [${scene.cameraShot}, ${scene.lighting}]\n- **Visual:** ${scene.visualDescription}\n- **Narration:** \"${scene.narration}\""
}}

---

## 🖼️ MIDJOURNEY / FLUX IMAGE PROMPTS
${project.storyboardFrames.joinToString("\n\n") { frame ->
    "**Frame ${frame.frameNumber}:**\n`${frame.promptMidjourney.ifBlank { frame.promptFlux }}`"
}}

---

## 🎥 VIDEO AI PROMPTS
${project.videoPrompts.joinToString("\n\n") { prompt ->
    "**${prompt.targetEngine} (${prompt.cameraMovement}):**\n`${prompt.promptText}`"
}}

---

## 🎯 THUMBNAIL CONCEPT
- **Overlay Text:** ${project.thumbnail.textOverlay}
- **Composition:** ${project.thumbnail.composition}
- **Prompt:** `${project.thumbnail.imageGenerationPrompt}`

---

## 🚀 SEO & DESCRIPTION
${project.description}

**Tags:** ${project.hashtags.joinToString(" ")}
    """.trimIndent()

    val jsonBackup = """
{
  "id": "${project.id}",
  "name": "${project.name.replace("\"", "\\\"")}",
  "niche": "${project.niche.replace("\"", "\\\"")}",
  "selectedTitle": "${project.selectedTitle.replace("\"", "\\\"")}",
  "durationMinutes": ${project.durationMinutes},
  "videoRatio": "${project.videoRatio}",
  "scenesCount": ${project.scenes.size},
  "storyboardFramesCount": ${project.storyboardFrames.size},
  "videoPromptsCount": ${project.videoPrompts.size},
  "status": "${project.status}"
}
    """.trimIndent()

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = FrostedNavBackground,
        title = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = strings.exportPackage,
                    color = Slate100,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
                FrostedBadge(text = project.videoRatio, color = StudioGold)
            }
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                // Segmented tab selectors
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(FrostedGlassSurface)
                        .padding(3.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    val tabLabels = listOf(
                        strings.exportMarkdownTab,
                        strings.exportJsonTab,
                        strings.exportApkTab
                    )
                    tabLabels.forEachIndexed { idx, label ->
                        val isSelected = exportTab == idx
                        Surface(
                            onClick = { exportTab = idx },
                            shape = RoundedCornerShape(8.dp),
                            color = if (isSelected) StudioGold else Color.Transparent,
                            modifier = Modifier.weight(1f)
                        ) {
                            Box(
                                modifier = Modifier.padding(vertical = 6.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = label,
                                    fontSize = 11.sp,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                    color = if (isSelected) FrostedDarkBackground else Slate300,
                                    maxLines = 1
                                )
                            }
                        }
                    }
                }

                when (exportTab) {
                    0 -> { // Markdown Bundle
                        Text(
                            text = "Export the entire production package (Script, Shot list, Midjourney prompts, Veo prompts, Thumbnail & SEO tags) formatted in clean Markdown.",
                            color = Slate300,
                            fontSize = 12.sp,
                            lineHeight = 17.sp
                        )
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = FrostedDarkBackground,
                            border = BorderStroke(1.dp, FrostedGlassBorder),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(10.dp)) {
                                Text(
                                    text = "# ${project.selectedTitle.ifBlank { project.name }}",
                                    color = StudioGoldLight,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp
                                )
                                Text(
                                    text = "Includes: ${project.scenes.size} Scenes • ${project.storyboardFrames.size} Prompts • Complete Script",
                                    color = Slate400,
                                    fontSize = 11.sp
                                )
                            }
                        }
                    }
                    1 -> { // JSON Backup
                        Text(
                            text = "Export project metadata and scene structures as a lightweight JSON schema for backups or API integration.",
                            color = Slate300,
                            fontSize = 12.sp,
                            lineHeight = 17.sp
                        )
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = FrostedDarkBackground,
                            border = BorderStroke(1.dp, FrostedGlassBorder),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(10.dp)) {
                                Text(
                                    text = jsonBackup,
                                    color = StudioIndigoLight,
                                    fontFamily = FontFamily.Monospace,
                                    fontSize = 10.sp,
                                    lineHeight = 14.sp
                                )
                            }
                        }
                    }
                    2 -> { // APK & Build Outputs
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                FrostedBadge(text = strings.apkBuildReady, color = StudioEmerald)
                                Text("app-debug.apk", color = Slate100, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                            }
                            Text(
                                text = strings.exportApkDesc,
                                color = Slate300,
                                fontSize = 12.sp,
                                lineHeight = 17.sp
                            )
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = FrostedDarkBackground,
                                border = BorderStroke(1.dp, StudioEmerald.copy(alpha = 0.4f)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(10.dp)) {
                                    Text(
                                        text = "Target APK Path:",
                                        color = Slate400,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = strings.exportApkPath,
                                        color = StudioEmerald,
                                        fontFamily = FontFamily.Monospace,
                                        fontSize = 11.sp
                                    )
                                }
                            }
                            Text(
                                text = strings.exportApkHowTo,
                                color = Slate400,
                                fontSize = 11.sp,
                                lineHeight = 15.sp
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {
            when (exportTab) {
                0 -> {
                    Button(
                        onClick = {
                            onCopy(fullMarkdown, strings.copySuccess)
                            onDismiss()
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = StudioGold, contentColor = FrostedDarkBackground),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Icon(Icons.Default.ContentCopy, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(strings.copyAllBundle, fontWeight = FontWeight.Bold)
                    }
                }
                1 -> {
                    Button(
                        onClick = {
                            onCopy(jsonBackup, strings.copySuccess)
                            onDismiss()
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = StudioIndigo, contentColor = Color.White),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Icon(Icons.Default.ContentCopy, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Copy JSON", fontWeight = FontWeight.Bold)
                    }
                }
                2 -> {
                    Button(
                        onClick = {
                            onCopy(strings.exportApkPath, "${strings.copyApkPath}: ${strings.exportApkPath}")
                            onDismiss()
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = StudioEmerald, contentColor = FrostedDarkBackground),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Icon(Icons.Default.Download, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(strings.copyApkPath, fontWeight = FontWeight.Bold)
                    }
                }
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(strings.cancel, color = Slate400)
            }
        }
    )
}
