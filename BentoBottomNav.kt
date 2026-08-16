package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.BhonduCyan
import com.example.ui.theme.BhonduMagenta
import com.example.ui.viewmodel.ScreenTab

@Composable
fun BentoBottomNav(
    currentTab: ScreenTab,
    unreadMessages: Int = 0,
    unreadNotifications: Int = 0,
    onTabSelected: (ScreenTab) -> Unit
) {
    Surface(
        shape = RoundedCornerShape(26.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.95f),
        border = BorderStroke(
            1.dp,
            Brush.horizontalGradient(
                listOf(
                    MaterialTheme.colorScheme.outline.copy(alpha = 0.35f),
                    MaterialTheme.colorScheme.outline.copy(alpha = 0.15f),
                    MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)
                )
            )
        ),
        tonalElevation = 8.dp,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp, vertical = 10.dp)
            .navigationBarsPadding()
            .testTag("bento_bottom_nav")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 6.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            BentoNavItem(
                label = "Home",
                iconSelected = Icons.Filled.Home,
                iconUnselected = Icons.Outlined.Home,
                isSelected = currentTab == ScreenTab.HOME,
                onClick = { onTabSelected(ScreenTab.HOME) },
                testTag = "nav_home"
            )

            BentoNavItem(
                label = "Reels",
                iconSelected = Icons.Filled.VideoLibrary,
                iconUnselected = Icons.Outlined.VideoLibrary,
                isSelected = currentTab == ScreenTab.REELS,
                onClick = { onTabSelected(ScreenTab.REELS) },
                testTag = "nav_reels"
            )

            BentoNavItem(
                label = "Watch",
                iconSelected = Icons.Filled.SmartDisplay,
                iconUnselected = Icons.Outlined.SmartDisplay,
                isSelected = currentTab == ScreenTab.WATCH,
                onClick = { onTabSelected(ScreenTab.WATCH) },
                testTag = "nav_watch"
            )

            BentoNavItem(
                label = "Chats",
                iconSelected = Icons.Filled.ChatBubble,
                iconUnselected = Icons.Outlined.ChatBubbleOutline,
                isSelected = currentTab == ScreenTab.MESSENGER,
                badgeCount = unreadMessages,
                onClick = { onTabSelected(ScreenTab.MESSENGER) },
                testTag = "nav_messenger"
            )

            BentoNavItem(
                label = "Menu",
                iconSelected = Icons.Filled.GridView,
                iconUnselected = Icons.Outlined.GridView,
                isSelected = currentTab == ScreenTab.MENU,
                badgeCount = unreadNotifications,
                onClick = { onTabSelected(ScreenTab.MENU) },
                testTag = "nav_menu"
            )
        }
    }
}

@Composable
fun BentoNavItem(
    label: String,
    iconSelected: ImageVector,
    iconUnselected: ImageVector,
    isSelected: Boolean,
    badgeCount: Int = 0,
    onClick: () -> Unit,
    testTag: String
) {
    val bgColor by animateColorAsState(
        targetValue = if (isSelected) BhonduCyan.copy(alpha = 0.18f) else Color.Transparent,
        animationSpec = tween(200),
        label = "nav_bg"
    )
    val contentColor by animateColorAsState(
        targetValue = if (isSelected) BhonduCyan else MaterialTheme.colorScheme.onSurfaceVariant,
        animationSpec = tween(200),
        label = "nav_color"
    )

    Surface(
        shape = RoundedCornerShape(18.dp),
        color = bgColor,
        modifier = Modifier
            .clip(RoundedCornerShape(18.dp))
            .clickable { onClick() }
            .testTag(testTag)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box {
                Icon(
                    imageVector = if (isSelected) iconSelected else iconUnselected,
                    contentDescription = label,
                    tint = contentColor,
                    modifier = Modifier.size(22.dp)
                )

                if (badgeCount > 0) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .offset(x = 6.dp, y = (-4).dp)
                            .size(14.dp)
                            .clip(CircleShape)
                            .background(BhonduMagenta),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = if (badgeCount > 9) "9+" else "$badgeCount",
                            fontSize = 8.sp,
                            fontWeight = FontWeight.Black,
                            color = Color.White
                        )
                    }
                }
            }

            if (isSelected) {
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = label,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = contentColor
                )
            }
        }
    }
}
