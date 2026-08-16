package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChatBubble
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.BhonduCyan
import com.example.ui.theme.BhonduMagenta

@Composable
fun BhonduHeader(
    onSearchClick: () -> Unit,
    onMessengerClick: () -> Unit,
    onNotificationsClick: () -> Unit,
    onLiveClick: () -> Unit,
    unreadMessages: Int = 2,
    unreadNotifications: Int = 3
) {
    Surface(
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 2.dp,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("bhondu_header")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            BhonduLogo(compact = true)

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Live Stream Bento Button
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = BhonduMagenta.copy(alpha = 0.12f),
                    modifier = Modifier
                        .size(38.dp)
                        .clickable { onLiveClick() }
                        .testTag("header_live_btn")
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.Videocam,
                            contentDescription = "Go Live",
                            tint = BhonduMagenta,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }

                // Search Bento Button
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier
                        .size(38.dp)
                        .clickable { onSearchClick() }
                        .testTag("header_search_btn")
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Search BHONDU",
                            tint = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.size(19.dp)
                        )
                    }
                }

                // Notifications Bento Button with badge
                Box {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        modifier = Modifier
                            .size(38.dp)
                            .clickable { onNotificationsClick() }
                            .testTag("header_notifications_btn")
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.Notifications,
                                contentDescription = "Notifications",
                                tint = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.size(19.dp)
                            )
                        }
                    }
                    if (unreadNotifications > 0) {
                        Badge(
                            containerColor = BhonduMagenta,
                            contentColor = Color.White,
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .offset(x = 2.dp, y = (-2).dp)
                        ) {
                            Text(unreadNotifications.toString(), fontSize = 9.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }

                // Messenger Bento Button with badge
                Box {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = BhonduCyan.copy(alpha = 0.12f),
                        modifier = Modifier
                            .size(38.dp)
                            .clickable { onMessengerClick() }
                            .testTag("header_messenger_btn")
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.ChatBubble,
                                contentDescription = "Messenger",
                                tint = BhonduCyan,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                    if (unreadMessages > 0) {
                        Badge(
                            containerColor = BhonduCyan,
                            contentColor = Color.Black,
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .offset(x = 2.dp, y = (-2).dp)
                        ) {
                            Text(unreadMessages.toString(), fontSize = 9.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}
