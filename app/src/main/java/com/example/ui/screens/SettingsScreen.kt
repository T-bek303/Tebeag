package com.example.ui.screens

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.i18n.AppLanguage
import com.example.data.i18n.AppStrings
import com.example.ui.components.*
import com.example.ui.theme.*

@Composable
fun SettingsScreen(
    currentLanguage: AppLanguage,
    onLanguageChange: (AppLanguage) -> Unit,
    onResetSampleData: () -> Unit,
    strings: AppStrings.StringsDefinition = AppStrings.get(currentLanguage),
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var defaultAspectRatio by remember { mutableStateOf("16:9") }
    var autoSaveEnabled by remember { mutableStateOf(true) }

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
                    text = strings.settingsTitle,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = Slate100
                )
                Text(
                    text = strings.settingsSubtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = Slate400
                )
            }
        }

        // Language Switcher Section (Bahasa Indonesia & English)
        item {
            FrostedCard(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(StudioGold.copy(alpha = 0.15f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.Language, contentDescription = null, tint = StudioGold, modifier = Modifier.size(20.dp))
                        }
                        Column {
                            Text(
                                text = strings.languageSelectorTitle,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = Slate100
                            )
                            Text(
                                text = strings.languageSelectorDesc,
                                style = MaterialTheme.typography.labelSmall,
                                color = Slate400
                            )
                        }
                    }
                    FrostedBadge(
                        text = currentLanguage.shortLabel,
                        color = StudioGold
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Language Option Buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    AppLanguage.entries.forEach { lang ->
                        val isSelected = currentLanguage == lang
                        Surface(
                            onClick = {
                                onLanguageChange(lang)
                                val toastMsg = if (lang == AppLanguage.INDONESIAN) {
                                    "Bahasa diubah ke Bahasa Indonesia"
                                } else {
                                    "Language switched to English"
                                }
                                Toast.makeText(context, toastMsg, Toast.LENGTH_SHORT).show()
                            },
                            shape = RoundedCornerShape(12.dp),
                            color = if (isSelected) StudioGold.copy(alpha = 0.18f) else FrostedGlassSurface,
                            border = BorderStroke(
                                1.dp,
                                if (isSelected) StudioGold else FrostedGlassBorder
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("lang_btn_${lang.code}")
                        ) {
                            Row(
                                modifier = Modifier.padding(vertical = 12.dp, horizontal = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Text(
                                    text = lang.flagEmoji,
                                    fontSize = 18.sp
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Column {
                                    Text(
                                        text = lang.displayName,
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                        color = if (isSelected) StudioGold else Slate200
                                    )
                                    if (isSelected) {
                                        Text(
                                            text = strings.activeLanguage,
                                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp),
                                            color = StudioEmerald,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // AI Engine Status
        item {
            FrostedCard(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(StudioGold.copy(alpha = 0.15f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = StudioGold, modifier = Modifier.size(20.dp))
                        }
                        Column {
                            Text(
                                text = strings.aiEngineStatus,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = Slate100
                            )
                            Text(
                                text = "Fast Multimodal & Storyboard Architecture",
                                style = MaterialTheme.typography.labelSmall,
                                color = Slate400
                            )
                        }
                    }
                    FrostedBadge(text = strings.aiEngineActive, color = StudioEmerald)
                }
            }
        }

        // Default Generation Preferences
        item {
            FrostedCard(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = strings.defaultsTitle,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = Slate200
                )

                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(strings.defaultRatio, style = MaterialTheme.typography.bodyMedium, color = Slate200)
                        Text("16:9 / 9:16", style = MaterialTheme.typography.labelSmall, color = Slate500)
                    }
                    FrostedBadge(text = defaultAspectRatio, color = StudioGold)
                }

                Spacer(modifier = Modifier.height(14.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(strings.autoSave, style = MaterialTheme.typography.bodyMedium, color = Slate200)
                        Text(strings.autoSaveDesc, style = MaterialTheme.typography.labelSmall, color = Slate500)
                    }
                    Switch(
                        checked = autoSaveEnabled,
                        onCheckedChange = { autoSaveEnabled = it },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = FrostedDarkBackground,
                            checkedTrackColor = StudioGold,
                            uncheckedThumbColor = Slate400,
                            uncheckedTrackColor = FrostedGlassSurface
                        ),
                        modifier = Modifier.testTag("autosave_switch")
                    )
                }
            }
        }

        // Storage & Database
        item {
            FrostedCard(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = strings.localStorageTitle,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = Slate200
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = strings.localStorageDesc,
                    style = MaterialTheme.typography.bodySmall,
                    color = Slate400,
                    lineHeight = 18.sp
                )
                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = {
                        onResetSampleData()
                        Toast.makeText(context, strings.reloadSuccess, Toast.LENGTH_SHORT).show()
                    },
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = FrostedGlassSurface,
                        contentColor = StudioGold
                    ),
                    border = BorderStroke(1.dp, StudioGold.copy(alpha = 0.5f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("reload_sample_data_button")
                ) {
                    Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(strings.reloadSampleData, fontWeight = FontWeight.Bold)
                }
            }
        }

        // APK & Build Artifacts Card
        item {
            FrostedCard(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(StudioEmerald.copy(alpha = 0.15f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.Android, contentDescription = null, tint = StudioEmerald, modifier = Modifier.size(20.dp))
                        }
                        Column {
                            Text(
                                text = strings.apkBuildCardTitle,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = Slate100
                            )
                            Text(
                                text = strings.apkBuildReady,
                                style = MaterialTheme.typography.labelSmall,
                                color = StudioEmerald,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                    FrostedBadge(text = "DEBUG APK", color = StudioEmerald)
                }

                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = strings.apkBuildCardDesc,
                    style = MaterialTheme.typography.bodySmall,
                    color = Slate300,
                    fontSize = 12.sp,
                    lineHeight = 17.sp
                )

                Spacer(modifier = Modifier.height(10.dp))
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = FrostedDarkBackground,
                    border = BorderStroke(1.dp, StudioEmerald.copy(alpha = 0.3f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(10.dp)) {
                        Text(
                            text = "Output Artifact Path:",
                            color = Slate400,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = strings.exportApkPath,
                            color = StudioEmerald,
                            fontSize = 11.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))
                Button(
                    onClick = {
                        val clipboard = context.getSystemService(android.content.Context.CLIPBOARD_SERVICE) as android.content.ClipboardManager
                        val clip = android.content.ClipData.newPlainText("APK Path", strings.exportApkPath)
                        clipboard.setPrimaryClip(clip)
                        Toast.makeText(context, "${strings.copyApkPath}: ${strings.exportApkPath}", Toast.LENGTH_SHORT).show()
                    },
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = StudioEmerald.copy(alpha = 0.2f),
                        contentColor = StudioEmerald
                    ),
                    border = BorderStroke(1.dp, StudioEmerald.copy(alpha = 0.6f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("copy_apk_path_button")
                ) {
                    Icon(Icons.Default.Download, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(strings.copyApkPath, fontWeight = FontWeight.Bold)
                }
            }
        }

        // About & Version
        item {
            FrostedCard(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "TebeagStoryboard",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = Slate100
                        )
                        Text(
                            text = strings.appVersion,
                            style = MaterialTheme.typography.labelSmall,
                            color = Slate500
                        )
                    }
                    FrostedBadge(text = "PRO EDITION", color = StudioGold)
                }
            }
        }
    }
}
