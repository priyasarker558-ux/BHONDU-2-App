package com.example.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.VideoCategory
import com.example.data.model.WatchVideo
import com.example.ui.theme.BhonduCyan
import com.example.ui.theme.BhonduMagenta
import com.example.ui.theme.BhonduPurple

@Composable
fun WatchScreen(
    videos: List<WatchVideo>,
    onSubscribeToggle: (String) -> Unit,
    onWatchLaterToggle: (String) -> Unit
) {
    var selectedCategory by remember { mutableStateOf(VideoCategory.ALL) }
    var activePlayingVideo by remember { mutableStateOf<WatchVideo?>(null) }

    val filteredVideos = if (selectedCategory == VideoCategory.ALL) videos else videos.filter { it.category == selectedCategory }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .testTag("watch_screen")
    ) {
        // Video Categories
        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surface)
                .padding(vertical = 8.dp),
            contentPadding = PaddingValues(horizontal = 14.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(VideoCategory.values()) { cat ->
                FilterChip(
                    selected = selectedCategory == cat,
                    onClick = { selectedCategory = cat },
                    label = { Text(cat.title, fontSize = 12.sp, fontWeight = FontWeight.Bold) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = BhonduCyan,
                        selectedLabelColor = Color.Black
                    )
                )
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 80.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            items(filteredVideos, key = { it.id }) { video ->
                WatchVideoCard(
                    video = video,
                    onPlay = { activePlayingVideo = video },
                    onSubscribe = { onSubscribeToggle(video.id) },
                    onSaveLater = { onWatchLaterToggle(video.id) }
                )
            }
        }
    }

    // Active Video Player Modal
    if (activePlayingVideo != null) {
        val current = activePlayingVideo!!
        var isPlaying by remember { mutableStateOf(true) }
        var playProgress by remember { mutableFloatStateOf(0.4f) }

        AlertDialog(
            onDismissRequest = { activePlayingVideo = null },
            title = { Text(current.title, fontSize = 16.sp, fontWeight = FontWeight.Bold, maxLines = 2) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    // Video Viewport
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(190.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(Brush.linearGradient(current.gradientColors.map { Color(it) })),
                        contentAlignment = Alignment.Center
                    ) {
                        IconButton(
                            onClick = { isPlaying = !isPlaying },
                            modifier = Modifier
                                .size(56.dp)
                                .clip(CircleShape)
                                .background(Color.Black.copy(alpha = 0.6f))
                        ) {
                            Icon(
                                imageVector = if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                                contentDescription = "Play/Pause",
                                tint = BhonduCyan,
                                modifier = Modifier.size(32.dp)
                            )
                        }

                        // Duration / scrubber at bottom
                        Slider(
                            value = playProgress,
                            onValueChange = { playProgress = it },
                            colors = SliderDefaults.colors(
                                thumbColor = BhonduCyan,
                                activeTrackColor = BhonduCyan
                            ),
                            modifier = Modifier
                                .align(Alignment.BottomCenter)
                                .fillMaxWidth()
                                .padding(horizontal = 8.dp)
                        )
                    }

                    Text(
                        text = current.description,
                        fontSize = 12.5.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(32.dp)
                                    .clip(CircleShape)
                                    .background(BhonduPurple),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(current.channelName.take(1), fontWeight = FontWeight.Bold, color = Color.White, fontSize = 12.sp)
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(current.channelName, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        }

                        Button(
                            onClick = { onSubscribeToggle(current.id) },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (current.isSubscribed) MaterialTheme.colorScheme.surfaceVariant else BhonduMagenta,
                                contentColor = if (current.isSubscribed) MaterialTheme.colorScheme.onSurface else Color.White
                            ),
                            shape = RoundedCornerShape(20.dp),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                        ) {
                            Text(if (current.isSubscribed) "Subscribed" else "Subscribe", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { activePlayingVideo = null }) {
                    Text("Close")
                }
            }
        )
    }
}

@Composable
fun WatchVideoCard(
    video: WatchVideo,
    onPlay: () -> Unit,
    onSubscribe: () -> Unit,
    onSaveLater: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp)
            .clickable { onPlay() }
            .testTag("watch_card_${video.id}")
    ) {
        Column {
            // Video Thumbnail Box
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .background(Brush.linearGradient(video.gradientColors.map { Color(it) })),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.PlayCircle,
                    contentDescription = "Play Video",
                    tint = Color.White.copy(alpha = 0.85f),
                    modifier = Modifier.size(54.dp)
                )

                // Duration badge
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = Color.Black.copy(alpha = 0.8f),
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(8.dp)
                ) {
                    Text(
                        text = video.durationStr,
                        color = Color.White,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
            }

            // Video Details Row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(BhonduPurple),
                    contentAlignment = Alignment.Center
                ) {
                    Text(video.channelName.take(1), fontWeight = FontWeight.Black, fontSize = 15.sp, color = Color.White)
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = video.title,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "${video.channelName} • ${video.viewsCount} views • ${video.createdAt}",
                            fontSize = 11.5.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                IconButton(onClick = onSaveLater) {
                    Icon(
                        imageVector = if (video.isSavedLater) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                        contentDescription = "Save to Watch Later",
                        tint = BhonduCyan
                    )
                }
            }
        }
    }
}
