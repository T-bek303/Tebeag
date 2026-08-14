package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.i18n.AppLanguage
import com.example.data.i18n.AppStrings
import com.example.ui.components.*
import com.example.ui.theme.*

@Composable
fun StandaloneToolsScreen(
    onGenerateToolContent: (toolType: String, input: String, onResult: (String) -> Unit) -> Unit,
    currentLanguage: AppLanguage = AppLanguage.INDONESIAN,
    strings: AppStrings.StringsDefinition = AppStrings.get(currentLanguage),
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var selectedTool by remember { mutableStateOf("Hook Generator") }
    var inputText by remember { mutableStateOf("") }
    var outputText by remember { mutableStateOf("") }
    var isGenerating by remember { mutableStateOf(false) }

    fun copyToClipboard(text: String) {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        val clip = ClipData.newPlainText("TebeagStoryboard", text)
        clipboard.setPrimaryClip(clip)
        Toast.makeText(context, strings.copySuccess, Toast.LENGTH_SHORT).show()
    }

    val tools = if (currentLanguage == AppLanguage.INDONESIAN) {
        listOf(
            "Hook Generator",
            "Title Optimizer",
            "Midjourney Prompt",
            "Script Doctor"
        )
    } else {
        listOf(
            "Hook Generator",
            "Title Optimizer",
            "Midjourney Prompt",
            "Script Doctor"
        )
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp),
        contentPadding = PaddingValues(top = 12.dp, bottom = 100.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column {
                Text(
                    text = strings.toolsTitle,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = Slate100
                )
                Text(
                    text = strings.toolsSubtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = Slate400
                )
            }
        }

        // Tools Tabs
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(tools) { tool ->
                    val isSelected = selectedTool == tool
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (isSelected) StudioGold else FrostedGlassSurface,
                        border = BorderStroke(1.dp, if (isSelected) StudioGold else FrostedGlassBorder),
                        modifier = Modifier
                            .clickable {
                                selectedTool = tool
                                outputText = ""
                            }
                            .testTag("tool_chip_${tool.lowercase().replace(" ", "_")}")
                    ) {
                        Text(
                            text = tool,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                            color = if (isSelected) FrostedDarkBackground else Slate300,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                        )
                    }
                }
            }
        }

        // Input Box
        item {
            FrostedCard(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = when (selectedTool) {
                        "Hook Generator" -> if (currentLanguage == AppLanguage.INDONESIAN) "Masukkan Topik Video / Niche:" else "Enter Video Topic or Niche:"
                        "Title Optimizer" -> if (currentLanguage == AppLanguage.INDONESIAN) "Masukkan Draf Judul Video:" else "Enter Draft Video Title:"
                        "Midjourney Prompt" -> if (currentLanguage == AppLanguage.INDONESIAN) "Masukkan Ide Visual Adegan:" else "Enter Visual Scene Idea:"
                        else -> if (currentLanguage == AppLanguage.INDONESIAN) "Masukkan Paragraf Naskah untuk Dipoles:" else "Enter Script Paragraph to Polish:"
                    },
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = Slate200
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = inputText,
                    onValueChange = { inputText = it },
                    placeholder = {
                        Text(
                            when (selectedTool) {
                                "Hook Generator" -> if (currentLanguage == AppLanguage.INDONESIAN) "contoh: Rahasia Uang Dingin & Perputaran Modal Startup AI" else "e.g., How Dark Money Controls Silicon Valley AI Startups"
                                "Title Optimizer" -> if (currentLanguage == AppLanguage.INDONESIAN) "contoh: Mengapa 90% Orang Salah Saat Memulai Investasi" else "e.g., Why Apple is Secretly Losing the AI Race"
                                "Midjourney Prompt" -> if (currentLanguage == AppLanguage.INDONESIAN) "contoh: Ruang rapat megah di Zurich dengan grafik keuangan emas bercahaya" else "e.g., A shadowy boardroom in Zurich with golden digital charts"
                                else -> if (currentLanguage == AppLanguage.INDONESIAN) "contoh: Tempel bagian naskah Anda di sini untuk ditingkatkan retensinya" else "e.g., Paste your script section here for retention enhancement"
                            },
                            color = Slate500,
                            fontSize = 13.sp
                        )
                    },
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
                        .testTag("tool_input_field")
                )

                Spacer(modifier = Modifier.height(14.dp))
                Button(
                    onClick = {
                        if (inputText.isNotBlank()) {
                            isGenerating = true
                            onGenerateToolContent(selectedTool, inputText) { result ->
                                outputText = result
                                isGenerating = false
                            }
                        }
                    },
                    enabled = !isGenerating && inputText.isNotBlank(),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = StudioGold,
                        contentColor = FrostedDarkBackground
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("tool_generate_button")
                ) {
                    if (isGenerating) {
                        CircularProgressIndicator(
                            color = FrostedDarkBackground,
                            strokeWidth = 2.dp,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(strings.generatingStatus, fontWeight = FontWeight.Bold)
                    } else {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Icon(Icons.Default.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(strings.generateWithAi, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }

        // Result Box
        if (outputText.isNotBlank()) {
            item {
                FrostedCard(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (currentLanguage == AppLanguage.INDONESIAN) "Hasil AI Sinematik" else "AI Result",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = StudioGold
                        )
                        IconButton(
                            onClick = { copyToClipboard(outputText) },
                            modifier = Modifier.size(28.dp)
                        ) {
                            Icon(
                                Icons.Outlined.ContentCopy,
                                contentDescription = "Copy",
                                tint = StudioGold,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = outputText,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Slate200,
                        lineHeight = 22.sp,
                        fontFamily = if (selectedTool == "Midjourney Prompt") FontFamily.Monospace else FontFamily.Default
                    )
                }
            }
        }
    }
}
