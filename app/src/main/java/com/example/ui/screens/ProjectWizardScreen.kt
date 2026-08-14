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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.i18n.AppLanguage
import com.example.data.i18n.AppStrings
import com.example.data.model.*
import com.example.ui.components.*
import com.example.ui.theme.*

@Composable
fun ProjectWizardScreen(
    initialNiche: String = "Personal Finance",
    isGenerating: Boolean,
    onCancel: () -> Unit,
    onGenerateWithAi: (
        niche: String,
        topic: String,
        targetAudience: String,
        videoRatio: String,
        durationMinutes: Int,
        tone: String,
        characterName: String,
        characterDescription: String
    ) -> Unit,
    currentLanguage: AppLanguage = AppLanguage.INDONESIAN,
    strings: AppStrings.StringsDefinition = AppStrings.get(currentLanguage),
    modifier: Modifier = Modifier
) {
    var currentStep by remember { mutableStateOf(1) }

    var selectedNiche by remember { mutableStateOf(initialNiche) }
    var userTopic by remember { mutableStateOf("") }
    var targetAudience by remember(currentLanguage) {
        mutableStateOf(
            if (currentLanguage == AppLanguage.INDONESIAN) "Pekerja Muda, Profesional & Investor Pemula"
            else "Young Professionals & Investors"
        )
    }
    var videoRatio by remember { mutableStateOf("16:9") }
    var durationMinutes by remember { mutableIntStateOf(10) }
    var tone by remember(currentLanguage) {
        mutableStateOf(
            if (currentLanguage == AppLanguage.INDONESIAN) "Sinematik & Edukatif"
            else "Cinematic & Informative"
        )
    }
    var characterName by remember(currentLanguage) {
        mutableStateOf(
            if (currentLanguage == AppLanguage.INDONESIAN) "Arya Pratama"
            else "Marcus Thorne"
        )
    }
    var characterDescription by remember(currentLanguage) {
        mutableStateOf(
            if (currentLanguage == AppLanguage.INDONESIAN) "Pria presenter 35 tahun mengenakan blazer linen abu-abu modern, tatapan tajam dan berwibawa"
            else "A 35-year-old investigative journalist in a sharp charcoal blazer"
        )
    }

    val totalSteps = 3

    val niches = if (currentLanguage == AppLanguage.INDONESIAN) {
        listOf(
            "Keuangan & Investasi",
            "Kecerdasan Buatan & AI",
            "Geopolitik & Sejarah",
            "Misteri & Investigasi",
            "Dokumenter Sains & Alam",
            "Pengembangan Diri & Psikologi",
            "Teknologi Masa Depan"
        )
    } else {
        listOf(
            "Personal Finance",
            "Artificial Intelligence",
            "Geopolitics & Power",
            "True Mystery & Espionage",
            "Documentary & History",
            "Self-Improvement & Psychology",
            "Tech Gadgets & Future"
        )
    }

    val tones = if (currentLanguage == AppLanguage.INDONESIAN) {
        listOf(
            "Sinematik & Edukatif",
            "Gelap & Menegangkan (Suspense)",
            "Energik & Viral",
            "Tenang, Berwibawa & Berbobot",
            "Emosional & Story-Driven"
        )
    } else {
        listOf(
            "Cinematic & Informative",
            "Dark & Suspenseful",
            "Energetic & Viral",
            "Calm & Authoritative",
            "Story-Driven & Emotional"
        )
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp),
        contentPadding = PaddingValues(top = 16.dp, bottom = 120.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        // Wizard Header
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onCancel,
                    modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(FrostedGlassSurface)
                        .border(BorderStroke(1.dp, FrostedGlassBorder), CircleShape)
                        .testTag("wizard_back_button")
                ) {
                    Icon(Icons.Default.Close, contentDescription = "Close", tint = Slate400, modifier = Modifier.size(18.dp))
                }

                Text(
                    text = strings.wizardTitle,
                    style = MaterialTheme.typography.labelSmall,
                    color = StudioGold,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp
                )

                Text(
                    text = strings.wizardStepLabel(currentStep, totalSteps),
                    style = MaterialTheme.typography.labelSmall,
                    color = Slate400,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        // Progress Bar
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(3.dp))
                    .background(Color.White.copy(alpha = 0.05f))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(currentStep.toFloat() / totalSteps)
                        .fillMaxHeight()
                        .clip(RoundedCornerShape(3.dp))
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(StudioGold, StudioOrange)
                            )
                        )
                )
            }
        }

        when (currentStep) {
            1 -> {
                // Step 1: Niche, Format & Topic
                item {
                    Text(
                        text = strings.wizardStep1Title,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = Slate100
                    )
                    Text(
                        text = strings.wizardStep1Subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = Slate400,
                        modifier = Modifier.padding(top = 2.dp)
                    )
                }

                item {
                    FrostedCard(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = strings.contentNiche,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = Slate200
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(niches) { niche ->
                                val isSelected = selectedNiche == niche
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = if (isSelected) StudioGold else FrostedGlassSurface,
                                    border = BorderStroke(1.dp, if (isSelected) StudioGold else FrostedGlassBorder),
                                    modifier = Modifier
                                        .clickable { selectedNiche = niche }
                                        .testTag("wizard_niche_$niche")
                                ) {
                                    Text(
                                        text = niche,
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                        color = if (isSelected) FrostedDarkBackground else Slate200,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                item {
                    FrostedCard(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = strings.aspectRatioAndDuration,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = Slate200
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            // 16:9 Long Form
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = if (videoRatio == "16:9") StudioGold.copy(alpha = 0.15f) else FrostedGlassSurface,
                                border = BorderStroke(1.dp, if (videoRatio == "16:9") StudioGold else FrostedGlassBorder),
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { videoRatio = "16:9" }
                                    .testTag("ratio_16_9")
                            ) {
                                Column(
                                    modifier = Modifier.padding(14.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Tv,
                                        contentDescription = null,
                                        tint = if (videoRatio == "16:9") StudioGold else Slate400,
                                        modifier = Modifier.size(24.dp)
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "16:9 Landscape",
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = if (videoRatio == "16:9") StudioGold else Slate300
                                    )
                                    Text(
                                        text = "Long-form YouTube",
                                        fontSize = 9.sp,
                                        color = Slate500
                                    )
                                }
                            }

                            // 9:16 Shorts
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = if (videoRatio == "9:16") StudioGold.copy(alpha = 0.15f) else FrostedGlassSurface,
                                border = BorderStroke(1.dp, if (videoRatio == "9:16") StudioGold else FrostedGlassBorder),
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { videoRatio = "9:16" }
                                    .testTag("ratio_9_16")
                            ) {
                                Column(
                                    modifier = Modifier.padding(14.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.StayCurrentPortrait,
                                        contentDescription = null,
                                        tint = if (videoRatio == "9:16") StudioGold else Slate400,
                                        modifier = Modifier.size(24.dp)
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "9:16 Portrait",
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = if (videoRatio == "9:16") StudioGold else Slate300
                                    )
                                    Text(
                                        text = "Shorts / TikTok",
                                        fontSize = 9.sp,
                                        color = Slate500
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))
                        Text(
                            text = "${strings.targetVideoDuration}: $durationMinutes Menit",
                            style = MaterialTheme.typography.labelSmall,
                            color = Slate400
                        )
                        Slider(
                            value = durationMinutes.toFloat(),
                            onValueChange = { durationMinutes = it.toInt() },
                            valueRange = 1f..30f,
                            steps = 28,
                            colors = SliderDefaults.colors(
                                thumbColor = StudioGold,
                                activeTrackColor = StudioGold,
                                inactiveTrackColor = FrostedGlassBorder
                            ),
                            modifier = Modifier.testTag("duration_slider")
                        )
                    }
                }

                item {
                    FrostedCard(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = strings.videoTopicOptional,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = Slate200
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        OutlinedTextField(
                            value = userTopic,
                            onValueChange = { userTopic = it },
                            placeholder = {
                                Text(
                                    if (currentLanguage == AppLanguage.INDONESIAN)
                                        "contoh: Rahasia Perputaran Uang dan Inflasi yang Tidak Pernah Diajarkan"
                                    else
                                        "e.g., The Secret Gold Trade Behind Global Currency Wars",
                                    color = Slate500,
                                    fontSize = 13.sp
                                )
                            },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = Color.Transparent,
                                unfocusedContainerColor = Color.Transparent,
                                focusedBorderColor = StudioGold,
                                unfocusedBorderColor = FrostedGlassBorder,
                                focusedTextColor = Slate100,
                                unfocusedTextColor = Slate100
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("wizard_topic_field")
                        )
                    }
                }
            }

            2 -> {
                // Step 2: Tone & Narrative Style
                item {
                    Text(
                        text = strings.wizardStep2Title,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = Slate100
                    )
                    Text(
                        text = strings.wizardStep2Subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = Slate400,
                        modifier = Modifier.padding(top = 2.dp)
                    )
                }

                item {
                    FrostedCard(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = strings.storytellingTone,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = Slate200
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            tones.forEach { t ->
                                val isSelected = tone == t
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = if (isSelected) StudioGold.copy(alpha = 0.15f) else FrostedGlassSurface,
                                    border = BorderStroke(1.dp, if (isSelected) StudioGold else FrostedGlassBorder),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable { tone = t }
                                        .testTag("tone_option_${t.lowercase().replace(" ", "_")}")
                                ) {
                                    Row(
                                        modifier = Modifier.padding(14.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text(
                                            text = t,
                                            style = MaterialTheme.typography.bodyMedium,
                                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                            color = if (isSelected) StudioGold else Slate200
                                        )
                                        if (isSelected) {
                                            Icon(
                                                imageVector = Icons.Default.CheckCircle,
                                                contentDescription = null,
                                                tint = StudioGold,
                                                modifier = Modifier.size(18.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                item {
                    FrostedCard(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = strings.targetAudience,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = Slate200
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        OutlinedTextField(
                            value = targetAudience,
                            onValueChange = { targetAudience = it },
                            placeholder = { Text("e.g., Tech enthusiasts and startup founders", color = Slate500) },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = Color.Transparent,
                                unfocusedContainerColor = Color.Transparent,
                                focusedBorderColor = StudioGold,
                                unfocusedBorderColor = FrostedGlassBorder,
                                focusedTextColor = Slate100,
                                unfocusedTextColor = Slate100
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("wizard_audience_field")
                        )
                    }
                }
            }

            3 -> {
                // Step 3: Visual Consistency & Main Character DNA
                item {
                    Text(
                        text = strings.wizardStep3Title,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = Slate100
                    )
                    Text(
                        text = strings.wizardStep3Subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = Slate400,
                        modifier = Modifier.padding(top = 2.dp)
                    )
                }

                item {
                    FrostedCard(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = strings.leadCharacterName,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = Slate200
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        OutlinedTextField(
                            value = characterName,
                            onValueChange = { characterName = it },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = Color.Transparent,
                                unfocusedContainerColor = Color.Transparent,
                                focusedBorderColor = StudioGold,
                                unfocusedBorderColor = FrostedGlassBorder,
                                focusedTextColor = Slate100,
                                unfocusedTextColor = Slate100
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("wizard_character_name_field")
                        )

                        Spacer(modifier = Modifier.height(14.dp))
                        Text(
                            text = strings.characterVisualDna,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = Slate200
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        OutlinedTextField(
                            value = characterDescription,
                            onValueChange = { characterDescription = it },
                            minLines = 3,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = Color.Transparent,
                                unfocusedContainerColor = Color.Transparent,
                                focusedBorderColor = StudioGold,
                                unfocusedBorderColor = FrostedGlassBorder,
                                focusedTextColor = Slate100,
                                unfocusedTextColor = Slate100
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("wizard_character_desc_field")
                        )
                    }
                }
            }
        }

        // Navigation Buttons
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (currentStep > 1) {
                    OutlinedButton(
                        onClick = { currentStep -= 1 },
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, FrostedGlassBorder),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = Slate300),
                        modifier = Modifier
                            .weight(1f)
                            .height(52.dp)
                            .testTag("wizard_prev_step_button")
                    ) {
                        Text(strings.wizardBack, fontWeight = FontWeight.SemiBold)
                    }
                }

                if (currentStep < totalSteps) {
                    Button(
                        onClick = { currentStep += 1 },
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = StudioGold,
                            contentColor = FrostedDarkBackground
                        ),
                        modifier = Modifier
                            .weight(if (currentStep > 1) 2f else 1f)
                            .height(52.dp)
                            .testTag("wizard_next_step_button")
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Text(strings.wizardContinue, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(Icons.Default.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                        }
                    }
                } else {
                    Button(
                        onClick = {
                            val defaultFallback = if (currentLanguage == AppLanguage.INDONESIAN)
                                "Rahasia Perputaran Modal dan Kekuatan Industri $selectedNiche"
                            else
                                "The Hidden Multi-Billion Dollar Engine Behind $selectedNiche"
                            val topicFinal = if (userTopic.isNotBlank()) userTopic else defaultFallback
                            onGenerateWithAi(
                                selectedNiche,
                                topicFinal,
                                targetAudience,
                                videoRatio,
                                durationMinutes,
                                tone,
                                characterName,
                                characterDescription
                            )
                        },
                        enabled = !isGenerating,
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = StudioGold,
                            contentColor = FrostedDarkBackground
                        ),
                        modifier = Modifier
                            .weight(if (currentStep > 1) 2f else 1f)
                            .height(52.dp)
                            .testTag("wizard_generate_ai_button")
                    ) {
                        if (isGenerating) {
                            CircularProgressIndicator(
                                color = FrostedDarkBackground,
                                strokeWidth = 2.dp,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(strings.generatingStatus, fontWeight = FontWeight.Bold)
                        } else {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Icon(Icons.Default.AutoAwesome, contentDescription = null, modifier = Modifier.size(20.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(strings.generateFullStoryboard, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }
    }
}
