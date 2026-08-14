package com.example.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

@Composable
fun FrostedBackground(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(FrostedDarkBackground)
    ) {
        // Ambient Glowing Orbs
        Canvas(modifier = Modifier.fillMaxSize()) {
            val width = size.width
            val height = size.height

            // Top-left Amber glow
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        StudioGold.copy(alpha = 0.15f),
                        StudioOrange.copy(alpha = 0.08f),
                        Color.Transparent
                    ),
                    center = Offset(width * 0.1f, height * 0.05f),
                    radius = width * 0.75f
                ),
                radius = width * 0.75f,
                center = Offset(width * 0.1f, height * 0.05f)
            )

            // Bottom-right Blue glow
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        StudioBlue.copy(alpha = 0.14f),
                        StudioIndigoDark.copy(alpha = 0.06f),
                        Color.Transparent
                    ),
                    center = Offset(width * 0.9f, height * 0.95f),
                    radius = width * 0.8f
                ),
                radius = width * 0.8f,
                center = Offset(width * 0.9f, height * 0.95f)
            )
        }

        content()
    }
}

@Composable
fun FrostedCard(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(20.dp),
    border: BorderStroke? = BorderStroke(1.dp, FrostedGlassBorder),
    backgroundColor: Color = FrostedGlassSurface,
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    if (onClick != null) {
        Surface(
            onClick = onClick,
            modifier = modifier,
            shape = shape,
            color = backgroundColor,
            border = border
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                content = content
            )
        }
    } else {
        Surface(
            modifier = modifier,
            shape = shape,
            color = backgroundColor,
            border = border
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                content = content
            )
        }
    }
}

@Composable
fun FrostedHeader(
    title: String = "Tebeag",
    highlight: String = "Storyboard",
    notificationCount: Int = 0,
    currentLanguageName: String? = null,
    onToggleLanguage: (() -> Unit)? = null,
    onNotificationClick: () -> Unit = {},
    onProfileClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Logo & Brand Name
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(
                        Brush.linearGradient(
                            colors = listOf(StudioGold, StudioOrange)
                        )
                    )
                    .shadow(elevation = 8.dp, shape = RoundedCornerShape(10.dp), spotColor = StudioGold.copy(alpha = 0.4f)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "TS",
                    color = Color.White,
                    fontWeight = FontWeight.Black,
                    fontStyle = FontStyle.Italic,
                    fontSize = 13.sp
                )
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = Slate100,
                    letterSpacing = (-0.5).sp
                )
                Text(
                    text = highlight,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = StudioGold,
                    letterSpacing = (-0.5).sp
                )
            }
        }

        // Actions & Language Toggle
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Quick Language Switcher Pill
            if (currentLanguageName != null && onToggleLanguage != null) {
                Surface(
                    onClick = onToggleLanguage,
                    shape = RoundedCornerShape(10.dp),
                    color = FrostedGlassSurface,
                    border = BorderStroke(1.dp, StudioGold.copy(alpha = 0.4f)),
                    modifier = Modifier.testTag("quick_lang_toggle")
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Language,
                            contentDescription = "Language",
                            tint = StudioGold,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = currentLanguageName,
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                            fontWeight = FontWeight.Bold,
                            color = StudioGoldLight
                        )
                    }
                }
            }

            // Notification Bell with Frosted Round Pill
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(FrostedGlassSurface)
                    .border(BorderStroke(1.dp, FrostedGlassBorder), CircleShape)
                    .clickable { onNotificationClick() }
                    .testTag("notification_button"),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Outlined.Notifications,
                    contentDescription = "Notifications",
                    tint = Slate400,
                    modifier = Modifier.size(18.dp)
                )
                if (notificationCount > 0) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(top = 7.dp, end = 7.dp)
                            .size(7.dp)
                            .clip(CircleShape)
                            .background(StudioGold)
                    )
                }
            }

            // User Avatar with Ring
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(Slate700, Slate900)
                        )
                    )
                    .border(BorderStroke(1.dp, StudioGold.copy(alpha = 0.4f)), CircleShape)
                    .clickable { onProfileClick() }
                    .testTag("profile_button"),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(2.dp)
                        .clip(CircleShape)
                        .background(Slate800),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "TS",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = StudioGoldLight
                    )
                }
            }
        }
    }
}

@Composable
fun FrostedPrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: ImageVector? = Icons.Default.Add,
    testTag: String = "primary_button"
) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = StudioGold,
            contentColor = Color(0xFF0F1115)
        ),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 6.dp,
            pressedElevation = 2.dp
        ),
        modifier = modifier
            .fillMaxWidth()
            .height(54.dp)
            .shadow(
                elevation = 12.dp,
                shape = RoundedCornerShape(16.dp),
                spotColor = StudioGold.copy(alpha = 0.35f)
            )
            .testTag(testTag)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            if (icon != null) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    modifier = Modifier.size(22.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
            }
            Text(
                text = text,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF0F1115)
            )
        }
    }
}

@Composable
fun FrostedStatCard(
    title: String,
    value: String,
    badgeText: String,
    badgeColor: Color = StudioEmerald,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        color = FrostedGlassSurface,
        border = BorderStroke(1.dp, FrostedGlassBorder)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelSmall,
                color = Slate400,
                fontWeight = FontWeight.Medium
            )
            Row(
                verticalAlignment = Alignment.Bottom,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = value,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = Slate100
                )
                Text(
                    text = badgeText,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = badgeColor,
                    modifier = Modifier.padding(bottom = 4.dp)
                )
            }
        }
    }
}

@Composable
fun FrostedBadge(
    text: String,
    color: Color = StudioGold,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(6.dp),
        color = color.copy(alpha = 0.12f),
        border = BorderStroke(1.dp, color.copy(alpha = 0.25f)),
        modifier = modifier
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp),
            fontWeight = FontWeight.Black,
            color = color,
            modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp),
            letterSpacing = 0.5.sp
        )
    }
}

@Composable
fun FrostedBottomNav(
    currentRoute: String,
    onNavigate: (String) -> Unit,
    onCenterAction: () -> Unit,
    homeLabel: String = "Home",
    projectsLabel: String = "Projects",
    toolsLabel: String = "Tools",
    settingsLabel: String = "Settings",
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .navigationBarsPadding(),
        color = FrostedNavBackground,
        border = BorderStroke(1.dp, FrostedGlassBorder)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Home / Dashboard
            NavTabItem(
                label = homeLabel,
                icon = Icons.Default.Home,
                isSelected = currentRoute == "dashboard",
                onClick = { onNavigate("dashboard") },
                testTag = "nav_home"
            )

            // Projects
            NavTabItem(
                label = projectsLabel,
                icon = Icons.Default.Folder,
                isSelected = currentRoute == "projects",
                onClick = { onNavigate("projects") },
                testTag = "nav_projects"
            )

            // Center Primary Create Action
            Surface(
                onClick = onCenterAction,
                shape = CircleShape,
                color = StudioGold,
                shadowElevation = 8.dp,
                modifier = Modifier
                    .size(52.dp)
                    .testTag("nav_center_fab")
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.linearGradient(
                                colors = listOf(StudioGold, StudioOrange)
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Create Project",
                        tint = FrostedDarkBackground,
                        modifier = Modifier.size(28.dp)
                    )
                }
            }

            // Studio / Tools
            NavTabItem(
                label = toolsLabel,
                icon = Icons.Default.AutoFixHigh,
                isSelected = currentRoute == "tools",
                onClick = { onNavigate("tools") },
                testTag = "nav_tools"
            )

            // Settings
            NavTabItem(
                label = settingsLabel,
                icon = Icons.Default.Settings,
                isSelected = currentRoute == "settings",
                onClick = { onNavigate("settings") },
                testTag = "nav_settings"
            )
        }
    }
}

@Composable
private fun NavTabItem(
    label: String,
    icon: ImageVector,
    isSelected: Boolean,
    onClick: () -> Unit,
    testTag: String
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .clickable { onClick() }
            .padding(horizontal = 12.dp, vertical = 6.dp)
            .testTag(testTag)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = if (isSelected) StudioGold else Slate500,
            modifier = Modifier.size(22.dp)
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
            color = if (isSelected) StudioGold else Slate500
        )
    }
}
