package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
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
import com.example.data.model.PostAudience
import com.example.data.model.PostType
import com.example.ui.theme.BhonduCyan
import com.example.ui.theme.BhonduMagenta
import com.example.ui.theme.BhonduOrange
import com.example.ui.theme.BhonduPurple

@Composable
fun CreatePostBar(
    userAvatarUrl: String = "",
    userName: String = "You",
    onOpenCreatePost: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(
            1.dp,
            MaterialTheme.colorScheme.outline.copy(alpha = 0.25f)
        ),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp, vertical = 6.dp)
            .testTag("create_post_bar")
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                // User Avatar
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .border(
                            1.5.dp,
                            Brush.linearGradient(listOf(BhonduCyan, BhonduMagenta)),
                            CircleShape
                        )
                        .background(MaterialTheme.colorScheme.surfaceVariant),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = userName.take(1),
                        fontWeight = FontWeight.Black,
                        fontSize = 15.sp,
                        color = BhonduCyan
                    )
                }

                Spacer(modifier = Modifier.width(10.dp))

                // Bento Input Trigger
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier
                        .weight(1f)
                        .height(44.dp)
                        .clickable { onOpenCreatePost() }
                        .testTag("whats_on_your_mind_trigger")
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(horizontal = 14.dp)
                    ) {
                        Text(
                            text = "What's on your mind, $userName?",
                            fontSize = 13.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Bento Quick Action Pills
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = BhonduCyan.copy(alpha = 0.1f),
                    modifier = Modifier
                        .weight(1f)
                        .clickable { onOpenCreatePost() }
                ) {
                    Row(
                        modifier = Modifier.padding(vertical = 8.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.PhotoLibrary,
                            contentDescription = "Photo/Video",
                            tint = BhonduCyan,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Photo", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = BhonduCyan)
                    }
                }

                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = BhonduMagenta.copy(alpha = 0.1f),
                    modifier = Modifier
                        .weight(1f)
                        .clickable { onOpenCreatePost() }
                ) {
                    Row(
                        modifier = Modifier.padding(vertical = 8.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Poll,
                            contentDescription = "Poll",
                            tint = BhonduMagenta,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Poll", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = BhonduMagenta)
                    }
                }

                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = BhonduOrange.copy(alpha = 0.1f),
                    modifier = Modifier
                        .weight(1f)
                        .clickable { onOpenCreatePost() }
                ) {
                    Row(
                        modifier = Modifier.padding(vertical = 8.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Mood,
                            contentDescription = "Feeling",
                            tint = BhonduOrange,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Feeling", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = BhonduOrange)
                    }
                }
            }
        }
    }
}

@Composable
fun CreatePostDialog(
    onDismiss: () -> Unit,
    onPostCreated: (String, PostType, List<String>, String?, String?, PostAudience) -> Unit
) {
    var contentText by remember { mutableStateOf("") }
    var postType by remember { mutableStateOf(PostType.TEXT) }
    var pollOption1 by remember { mutableStateOf("") }
    var pollOption2 by remember { mutableStateOf("") }
    var pollOption3 by remember { mutableStateOf("") }
    var locationText by remember { mutableStateOf("") }
    var feelingText by remember { mutableStateOf("") }
    var selectedAudience by remember { mutableStateOf(PostAudience.PUBLIC) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Create Post", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                // Audience chip
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant
                ) {
                    Text(
                        text = "🌐 ${selectedAudience.label}",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = BhonduCyan,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedTextField(
                    value = contentText,
                    onValueChange = { contentText = it },
                    placeholder = { Text("What would you like to share with the BHONDU community?") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 100.dp)
                        .testTag("create_post_text_field"),
                    shape = RoundedCornerShape(14.dp)
                )

                // Type toggles
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    FilterChip(
                        selected = postType == PostType.TEXT,
                        onClick = { postType = PostType.TEXT },
                        label = { Text("Text", fontSize = 11.sp) }
                    )
                    FilterChip(
                        selected = postType == PostType.POLL,
                        onClick = { postType = PostType.POLL },
                        label = { Text("Poll", fontSize = 11.sp) }
                    )
                    FilterChip(
                        selected = postType == PostType.PHOTO,
                        onClick = { postType = PostType.PHOTO },
                        label = { Text("Photo", fontSize = 11.sp) }
                    )
                }

                // Poll fields
                if (postType == PostType.POLL) {
                    OutlinedTextField(
                        value = pollOption1,
                        onValueChange = { pollOption1 = it },
                        placeholder = { Text("Option 1") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = pollOption2,
                        onValueChange = { pollOption2 = it },
                        placeholder = { Text("Option 2") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = pollOption3,
                        onValueChange = { pollOption3 = it },
                        placeholder = { Text("Option 3 (Optional)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                // Location / Feeling inputs
                OutlinedTextField(
                    value = locationText,
                    onValueChange = { locationText = it },
                    placeholder = { Text("📍 Add Location (e.g. San Francisco, CA)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = feelingText,
                    onValueChange = { feelingText = it },
                    placeholder = { Text("✨ Add Feeling/Activity (e.g. feeling inspired)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (contentText.isNotBlank() || (postType == PostType.POLL && pollOption1.isNotBlank())) {
                        val pollOptions = if (postType == PostType.POLL) {
                            listOf(pollOption1, pollOption2, pollOption3).filter { it.isNotBlank() }
                        } else emptyList()

                        onPostCreated(
                            contentText,
                            postType,
                            pollOptions,
                            locationText.ifBlank { null },
                            feelingText.ifBlank { null },
                            selectedAudience
                        )
                        onDismiss()
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = BhonduCyan, contentColor = Color.Black),
                modifier = Modifier.testTag("publish_post_btn")
            ) {
                Text("Post", fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}
