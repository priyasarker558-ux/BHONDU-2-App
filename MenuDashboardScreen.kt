package com.example.ui.screens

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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.AppLanguage
import com.example.data.model.ThemeMode
import com.example.data.model.User
import com.example.ui.theme.*

@Composable
fun MenuDashboardScreen(
    currentUser: User,
    themeMode: ThemeMode,
    currentLanguage: AppLanguage,
    onNavigateTab: (String) -> Unit,
    onToggleTheme: (ThemeMode) -> Unit,
    onToggleLanguage: (AppLanguage) -> Unit,
    onOpenSecuritySessions: () -> Unit,
    onOpenAdminPanel: () -> Unit,
    onLogout: () -> Unit
) {
    var showLogoutConfirm by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .testTag("menu_dashboard_screen"),
        contentPadding = PaddingValues(bottom = 80.dp)
    ) {
        // Bento User Profile Header Card
        item {
            Surface(
                shape = RoundedCornerShape(22.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.25f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 10.dp)
                    .clickable { onNavigateTab("PROFILE") }
                    .testTag("menu_profile_card")
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(54.dp)
                            .clip(CircleShape)
                            .background(Brush.linearGradient(listOf(BhonduCyan, BhonduMagenta))),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = currentUser.name.take(1),
                            fontWeight = FontWeight.Black,
                            fontSize = 22.sp,
                            color = Color.Black
                        )
                    }

                    Spacer(modifier = Modifier.width(14.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = currentUser.name,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            if (currentUser.isVerified) {
                                Spacer(modifier = Modifier.width(4.dp))
                                Icon(
                                    imageVector = Icons.Default.CheckCircle,
                                    contentDescription = "Verified",
                                    tint = BhonduCyan,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                        Text(
                            text = "@${currentUser.username} • View your profile",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    Icon(
                        imageVector = Icons.Default.ChevronRight,
                        contentDescription = "Go to Profile",
                        tint = BhonduCyan
                    )
                }
            }
        }

        // Section: Bento Feature Grid
        item {
            Text(
                text = "DISCOVER & SOCIAL HUB",
                fontSize = 12.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 1.sp,
                color = BhonduCyan,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
            )

            Column(
                modifier = Modifier.padding(horizontal = 14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Row 1: Groups (large tile) & Marketplace
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    BentoTile(
                        title = "Communities",
                        subtitle = "Groups & Topics",
                        icon = Icons.Default.Groups,
                        accentColor = BhonduCyan,
                        badge = "Active",
                        modifier = Modifier.weight(1f),
                        onClick = { onNavigateTab("GROUPS") }
                    )
                    BentoTile(
                        title = "Marketplace",
                        subtitle = "Buy & Sell Locally",
                        icon = Icons.Default.Storefront,
                        accentColor = BhonduOrange,
                        badge = "Nearby",
                        modifier = Modifier.weight(1f),
                        onClick = { onNavigateTab("MARKETPLACE") }
                    )
                }

                // Row 2: Live Room & Creator Studio
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    BentoTile(
                        title = "Live Studio",
                        subtitle = "Broadcast & Q&A",
                        icon = Icons.Default.LiveTv,
                        accentColor = BhonduMagenta,
                        badge = "🔴 LIVE",
                        modifier = Modifier.weight(1f),
                        onClick = { onNavigateTab("LIVE") }
                    )
                    BentoTile(
                        title = "Creator Studio",
                        subtitle = "Monetize & Coins",
                        icon = Icons.Default.Analytics,
                        accentColor = BhonduYellow,
                        badge = "$428.50",
                        modifier = Modifier.weight(1f),
                        onClick = { onNavigateTab("CREATOR_STUDIO") }
                    )
                }

                // Row 3: Ad Manager & Events
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    BentoTile(
                        title = "Ad Manager",
                        subtitle = "Boost Reach & ROI",
                        icon = Icons.Default.Campaign,
                        accentColor = BhonduPurple,
                        modifier = Modifier.weight(1f),
                        onClick = { onNavigateTab("ADS_MANAGER") }
                    )
                    BentoTile(
                        title = "Events",
                        subtitle = "Meetups & Online",
                        icon = Icons.Default.Event,
                        accentColor = Color(0xFF10B981),
                        modifier = Modifier.weight(1f),
                        onClick = { onNavigateTab("EVENTS") }
                    )
                }

                // Row 4: Pages & Admin Panel
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    BentoTile(
                        title = "Pages",
                        subtitle = "Brands & Artists",
                        icon = Icons.Default.Pages,
                        accentColor = Color(0xFF3B82F6),
                        modifier = Modifier.weight(1f),
                        onClick = { onNavigateTab("PAGES") }
                    )
                    BentoTile(
                        title = "Admin Panel",
                        subtitle = "Safety & Reports",
                        icon = Icons.Default.AdminPanelSettings,
                        accentColor = Color(0xFFEF4444),
                        badge = "Shield",
                        modifier = Modifier.weight(1f),
                        onClick = onOpenAdminPanel
                    )
                }
            }
        }

        // Section: Bento Preferences & Tools
        item {
            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = "PREFERENCES & SECURITY",
                fontSize = 12.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 1.sp,
                color = BhonduMagenta,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
            )

            Surface(
                shape = RoundedCornerShape(22.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 4.dp)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    // Theme Switcher Row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.DarkMode, contentDescription = null, tint = BhonduCyan)
                            Spacer(modifier = Modifier.width(10.dp))
                            Text("Theme Mode", fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                        }

                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            FilterChip(
                                selected = themeMode == ThemeMode.DARK,
                                onClick = { onToggleTheme(ThemeMode.DARK) },
                                label = { Text("Dark", fontSize = 11.sp) }
                            )
                            FilterChip(
                                selected = themeMode == ThemeMode.LIGHT,
                                onClick = { onToggleTheme(ThemeMode.LIGHT) },
                                label = { Text("Light", fontSize = 11.sp) }
                            )
                        }
                    }

                    Divider(modifier = Modifier.padding(vertical = 10.dp), color = MaterialTheme.colorScheme.outline.copy(alpha = 0.15f))

                    // Language Switcher Row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Language, contentDescription = null, tint = BhonduMagenta)
                            Spacer(modifier = Modifier.width(10.dp))
                            Text("Language", fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                        }

                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            FilterChip(
                                selected = currentLanguage == AppLanguage.ENGLISH,
                                onClick = { onToggleLanguage(AppLanguage.ENGLISH) },
                                label = { Text("EN", fontSize = 11.sp) }
                            )
                            FilterChip(
                                selected = currentLanguage == AppLanguage.BENGALI,
                                onClick = { onToggleLanguage(AppLanguage.BENGALI) },
                                label = { Text("বাংলা", fontSize = 11.sp) }
                            )
                        }
                    }

                    Divider(modifier = Modifier.padding(vertical = 10.dp), color = MaterialTheme.colorScheme.outline.copy(alpha = 0.15f))

                    // Active Sessions & 2FA
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onOpenSecuritySessions() }
                            .padding(vertical = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Security, contentDescription = null, tint = Color(0xFF10B981))
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text("Active Sessions & 2FA", fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                                Text("Manage devices & encrypted keys", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                        Icon(Icons.Default.ChevronRight, contentDescription = null)
                    }
                }
            }
        }

        // Section: Logout / Exit
        item {
            Spacer(modifier = Modifier.height(10.dp))
            Button(
                onClick = { showLogoutConfirm = true },
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant,
                    contentColor = MaterialTheme.colorScheme.error
                ),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 6.dp)
                    .testTag("menu_logout_btn")
            ) {
                Icon(Icons.Default.Logout, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("Log Out of BHONDU", fontWeight = FontWeight.Bold)
            }
        }
    }

    if (showLogoutConfirm) {
        AlertDialog(
            onDismissRequest = { showLogoutConfirm = false },
            title = { Text("Log Out?", fontWeight = FontWeight.Bold) },
            text = { Text("Are you sure you want to log out of your BHONDU account?", fontSize = 13.sp) },
            confirmButton = {
                Button(
                    onClick = {
                        showLogoutConfirm = false
                        onLogout()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                ) {
                    Text("Log Out")
                }
            },
            dismissButton = {
                TextButton(onClick = { showLogoutConfirm = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}

@Composable
fun BentoTile(
    title: String,
    subtitle: String,
    icon: ImageVector,
    accentColor: Color,
    badge: String? = null,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)),
        modifier = modifier
            .height(115.dp)
            .clickable { onClick() }
    ) {
        Box(modifier = Modifier.fillMaxSize().padding(14.dp)) {
            // Badge
            if (badge != null) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = accentColor.copy(alpha = 0.15f),
                    modifier = Modifier.align(Alignment.TopEnd)
                ) {
                    Text(
                        text = badge,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = accentColor,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
            }

            Column(modifier = Modifier.align(Alignment.BottomStart)) {
                Box(
                    modifier = Modifier
                        .size(34.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(accentColor.copy(alpha = 0.15f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(imageVector = icon, contentDescription = null, tint = accentColor, modifier = Modifier.size(18.dp))
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = title,
                    fontSize = 13.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = subtitle,
                    fontSize = 10.5.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
