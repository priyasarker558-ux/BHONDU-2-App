package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.AppNotification
import com.example.data.model.NotificationType
import com.example.ui.theme.BhonduCyan
import com.example.ui.theme.BhonduMagenta
import com.example.ui.theme.BhonduPurple

@Composable
fun NotificationsScreen(
    notifications: List<AppNotification>,
    onNotificationClick: (String) -> Unit,
    onMarkAllRead: () -> Unit
) {
    var selectedFilter by remember { mutableStateOf("ALL") }

    val filtered = when (selectedFilter) {
        "UNREAD" -> notifications.filter { !it.isRead }
        "SOCIAL" -> notifications.filter { it.type in listOf(NotificationType.LIKE, NotificationType.COMMENT, NotificationType.LOVE) }
        "COMMUNITIES" -> notifications.filter { it.type in listOf(NotificationType.FRIEND_REQUEST, NotificationType.EVENT, NotificationType.FOLLOW) }
        else -> notifications
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .testTag("notifications_screen")
    ) {
        // Bento Top Filter Bar
        Surface(
            color = MaterialTheme.colorScheme.surface,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                FilterChip(
                    selected = selectedFilter == "ALL",
                    onClick = { selectedFilter = "ALL" },
                    label = { Text("All", fontSize = 11.5.sp) }
                )
                FilterChip(
                    selected = selectedFilter == "UNREAD",
                    onClick = { selectedFilter = "UNREAD" },
                    label = { Text("Unread", fontSize = 11.5.sp) }
                )
                FilterChip(
                    selected = selectedFilter == "SOCIAL",
                    onClick = { selectedFilter = "SOCIAL" },
                    label = { Text("Reactions", fontSize = 11.5.sp) }
                )
                Spacer(modifier = Modifier.weight(1f))
                TextButton(onClick = onMarkAllRead) {
                    Text("Read all", fontSize = 11.sp, color = BhonduCyan)
                }
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(filtered, key = { it.id }) { notif ->
                val icon = when (notif.type) {
                    NotificationType.LIKE -> Icons.Default.ThumbUp
                    NotificationType.LOVE -> Icons.Default.Favorite
                    NotificationType.COMMENT -> Icons.Default.ChatBubble
                    NotificationType.FRIEND_REQUEST, NotificationType.FRIEND_ACCEPT -> Icons.Default.PersonAdd
                    NotificationType.MONETIZATION -> Icons.Default.MonetizationOn
                    NotificationType.EVENT -> Icons.Default.Event
                    else -> Icons.Default.Notifications
                }

                val iconTint = when (notif.type) {
                    NotificationType.LOVE -> BhonduMagenta
                    NotificationType.LIKE -> BhonduCyan
                    NotificationType.MONETIZATION -> Color(0xFFFBBF24)
                    else -> BhonduPurple
                }

                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = if (!notif.isRead) MaterialTheme.colorScheme.surfaceVariant else MaterialTheme.colorScheme.surface,
                    border = BorderStroke(
                        1.dp,
                        if (!notif.isRead) BhonduCyan.copy(alpha = 0.3f) else MaterialTheme.colorScheme.outline.copy(alpha = 0.15f)
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onNotificationClick(notif.id) }
                        .testTag("notif_item_${notif.id}")
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(iconTint.copy(alpha = 0.15f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(imageVector = icon, contentDescription = null, tint = iconTint, modifier = Modifier.size(20.dp))
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = notif.title,
                                fontWeight = if (!notif.isRead) FontWeight.Bold else FontWeight.Medium,
                                fontSize = 13.5.sp,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = notif.body,
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 2
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = notif.timeStr,
                                fontSize = 10.5.sp,
                                color = BhonduCyan
                            )
                        }

                        if (!notif.isRead) {
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .clip(CircleShape)
                                    .background(BhonduCyan)
                            )
                        }
                    }
                }
            }
        }
    }
}
