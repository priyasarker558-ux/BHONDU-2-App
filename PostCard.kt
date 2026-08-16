package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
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
import com.example.data.model.*
import com.example.ui.theme.*

@Composable
fun PostCard(
    post: Post,
    comments: List<Comment> = emptyList(),
    onReaction: (ReactionType) -> Unit,
    onVotePoll: (String) -> Unit,
    onSaveToggle: () -> Unit,
    onHidePost: () -> Unit,
    onReportPost: () -> Unit,
    onAddComment: (String) -> Unit,
    onLikeComment: (String) -> Unit,
    onAuthorClick: () -> Unit = {}
) {
    var showMenu by remember { mutableStateOf(false) }
    var showComments by remember { mutableStateOf(false) }
    var showReactionPicker by remember { mutableStateOf(false) }
    var showShareDialog by remember { mutableStateOf(false) }
    var commentInputText by remember { mutableStateOf("") }

    val totalReactions = post.reactions.values.sum()

    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(
            1.dp,
            Brush.verticalGradient(
                listOf(
                    MaterialTheme.colorScheme.outline.copy(alpha = 0.4f),
                    MaterialTheme.colorScheme.outline.copy(alpha = 0.1f)
                )
            )
        ),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp, vertical = 6.dp)
            .testTag("post_card_${post.id}")
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            // Header Row
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.clickable { onAuthorClick() }
                ) {
                    // Author Avatar
                    Box(
                        modifier = Modifier
                            .size(42.dp)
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
                            text = post.authorName.take(1),
                            fontWeight = FontWeight.Black,
                            fontSize = 16.sp,
                            color = BhonduCyan
                        )
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = post.authorName,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            if (post.isAuthorVerified) {
                                Spacer(modifier = Modifier.width(4.dp))
                                Icon(
                                    imageVector = Icons.Default.CheckCircle,
                                    contentDescription = "Verified",
                                    tint = BhonduCyan,
                                    modifier = Modifier.size(15.dp)
                                )
                            }
                        }

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "@${post.authorUsername} • ${post.createdAt}",
                                fontSize = 11.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(
                                imageVector = Icons.Default.Public,
                                contentDescription = "Public",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(11.dp)
                            )
                        }
                    }
                }

                // 3-dots Menu
                Box {
                    IconButton(
                        onClick = { showMenu = true },
                        modifier = Modifier.size(32.dp).testTag("post_menu_btn_${post.id}")
                    ) {
                        Icon(
                            imageVector = Icons.Default.MoreVert,
                            contentDescription = "More Options",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    DropdownMenu(
                        expanded = showMenu,
                        onDismissRequest = { showMenu = false }
                    ) {
                        DropdownMenuItem(
                            text = { Text(if (post.isSaved) "Remove from Saved" else "Save Post") },
                            leadingIcon = {
                                Icon(
                                    imageVector = if (post.isSaved) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                                    contentDescription = null,
                                    tint = BhonduCyan
                                )
                            },
                            onClick = {
                                showMenu = false
                                onSaveToggle()
                            }
                        )
                        DropdownMenuItem(
                            text = { Text("Hide Post") },
                            leadingIcon = { Icon(Icons.Default.VisibilityOff, contentDescription = null) },
                            onClick = {
                                showMenu = false
                                onHidePost()
                            }
                        )
                        DropdownMenuItem(
                            text = { Text("Report Post") },
                            leadingIcon = { Icon(Icons.Default.Flag, contentDescription = null, tint = BhonduMagenta) },
                            onClick = {
                                showMenu = false
                                onReportPost()
                            }
                        )
                    }
                }
            }

            // Feeling / Location Badge
            if (post.feelingActivity != null || post.locationName != null) {
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    if (post.feelingActivity != null) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = BhonduMagenta.copy(alpha = 0.12f)
                        ) {
                            Text(
                                text = "✨ ${post.feelingActivity}",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = BhonduMagenta,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }
                    if (post.locationName != null) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = BhonduCyan.copy(alpha = 0.12f)
                        ) {
                            Text(
                                text = "📍 ${post.locationName}",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = BhonduCyan,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
            }

            // Content Text
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = post.content,
                fontSize = 14.5.sp,
                lineHeight = 21.sp,
                color = MaterialTheme.colorScheme.onSurface
            )

            // Hashtags
            if (post.hashtags.isNotEmpty()) {
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    post.hashtags.forEach { tag ->
                        Text(
                            text = "#$tag",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = BhonduCyan
                        )
                    }
                }
            }

            // Poll Options Rendering
            if (post.type == PostType.POLL && post.pollOptions.isNotEmpty()) {
                Spacer(modifier = Modifier.height(12.dp))
                val totalVotes = post.pollOptions.sumOf { it.votes }.coerceAtLeast(1)

                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    post.pollOptions.forEach { option ->
                        val percent = ((option.votes.toFloat() / totalVotes.toFloat()) * 100).toInt()
                        val hasVoted = option.votes > 0

                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onVotePoll(option.id) }
                        ) {
                            Box(modifier = Modifier.fillMaxWidth()) {
                                // Progress fill
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth(option.votes.toFloat() / totalVotes.toFloat())
                                        .height(44.dp)
                                        .background(
                                            Brush.horizontalGradient(
                                                listOf(BhonduCyan.copy(alpha = 0.35f), BhonduPurple.copy(alpha = 0.35f))
                                            )
                                        )
                                )

                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 14.dp, vertical = 12.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = option.text,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = "$percent% (${option.votes})",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = BhonduCyan
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Photo Preview Placeholder
            if (post.type == PostType.PHOTO || post.type == PostType.MULTI_PHOTO) {
                Spacer(modifier = Modifier.height(10.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(
                            Brush.linearGradient(
                                listOf(Color(0xFF0F172A), Color(0xFF1E293B), Color(0xFF334155))
                            )
                        )
                        .border(
                            1.dp,
                            Brush.linearGradient(listOf(BhonduCyan.copy(alpha = 0.4f), BhonduMagenta.copy(alpha = 0.4f))),
                            RoundedCornerShape(14.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            imageVector = Icons.Default.Image,
                            contentDescription = null,
                            tint = BhonduCyan,
                            modifier = Modifier.size(40.dp)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "BHONDU High-Definition Media Preview",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color.White.copy(alpha = 0.8f)
                        )
                    }
                }
            }

            // Reactions Summary Bar
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("👍 ❤️ 🔥", fontSize = 13.sp)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "$totalReactions",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${post.commentCount} comments",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.clickable { showComments = !showComments }
                    )
                    Text(
                        text = "${post.shareCount} shares",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Divider(
                color = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f),
                modifier = Modifier.padding(vertical = 8.dp)
            )

            // Reaction Picker Popup
            if (showReactionPicker) {
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    shadowElevation = 8.dp,
                    modifier = Modifier.padding(bottom = 6.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        val reactions = listOf(
                            ReactionType.LIKE,
                            ReactionType.LOVE,
                            ReactionType.HAHA,
                            ReactionType.WOW,
                            ReactionType.SAD,
                            ReactionType.ANGRY
                        )
                        reactions.forEach { r ->
                            IconButton(
                                onClick = {
                                    onReaction(r)
                                    showReactionPicker = false
                                },
                                modifier = Modifier.size(36.dp)
                            ) {
                                Text(r.emoji, fontSize = 20.sp)
                            }
                        }
                    }
                }
            }

            // Interactive Action Buttons Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Like / React Button
                TextButton(
                    onClick = {
                        if (post.userReaction == ReactionType.NONE) onReaction(ReactionType.LIKE)
                        else onReaction(ReactionType.NONE)
                    },
                    modifier = Modifier.testTag("post_like_btn_${post.id}")
                ) {
                    val reactionEmoji = if (post.userReaction != ReactionType.NONE) post.userReaction.emoji else "👍"
                    val reactionColor = when (post.userReaction) {
                        ReactionType.LOVE -> BhonduMagenta
                        ReactionType.LIKE -> BhonduCyan
                        ReactionType.HAHA, ReactionType.WOW -> BhonduYellow
                        ReactionType.SAD -> BhonduOrange
                        ReactionType.ANGRY -> Color(0xFFEF4444)
                        ReactionType.NONE -> MaterialTheme.colorScheme.onSurfaceVariant
                    }
                    Text(reactionEmoji, fontSize = 16.sp)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = if (post.userReaction != ReactionType.NONE) post.userReaction.label else "Like",
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.5.sp,
                        color = reactionColor
                    )
                }

                // Long press reaction picker trigger
                IconButton(
                    onClick = { showReactionPicker = !showReactionPicker },
                    modifier = Modifier.size(36.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.AddReaction,
                        contentDescription = "Pick Reaction",
                        tint = BhonduCyan,
                        modifier = Modifier.size(18.dp)
                    )
                }

                // Comment Button
                TextButton(
                    onClick = { showComments = !showComments },
                    modifier = Modifier.testTag("post_comment_btn_${post.id}")
                ) {
                    Icon(
                        imageVector = Icons.Outlined.ChatBubbleOutline,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Comment",
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.5.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                // Share Button
                TextButton(
                    onClick = { showShareDialog = true },
                    modifier = Modifier.testTag("post_share_btn_${post.id}")
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Share,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Share",
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.5.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Inline Comments Section
            AnimatedVisibility(visible = showComments) {
                Column(modifier = Modifier.padding(top = 10.dp)) {
                    // Add Comment Input
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        TextField(
                            value = commentInputText,
                            onValueChange = { commentInputText = it },
                            placeholder = { Text("Write a comment...", fontSize = 12.sp) },
                            singleLine = true,
                            colors = TextFieldDefaults.colors(
                                focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                                unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                                focusedIndicatorColor = Color.Transparent,
                                unfocusedIndicatorColor = Color.Transparent
                            ),
                            shape = RoundedCornerShape(20.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("comment_input_${post.id}")
                        )

                        Spacer(modifier = Modifier.width(6.dp))

                        IconButton(
                            onClick = {
                                if (commentInputText.isNotBlank()) {
                                    onAddComment(commentInputText)
                                    commentInputText = ""
                                }
                            },
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(BhonduCyan)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Send,
                                contentDescription = "Send Comment",
                                tint = Color.Black,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Existing comments list
                    if (comments.isNotEmpty()) {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            comments.forEach { comment ->
                                Row(modifier = Modifier.fillMaxWidth()) {
                                    Box(
                                        modifier = Modifier
                                            .size(28.dp)
                                            .clip(CircleShape)
                                            .background(BhonduPurple),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(comment.authorName.take(1), fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.White)
                                    }

                                    Spacer(modifier = Modifier.width(8.dp))

                                    Column(modifier = Modifier.weight(1f)) {
                                        Surface(
                                            shape = RoundedCornerShape(14.dp),
                                            color = MaterialTheme.colorScheme.surfaceVariant
                                        ) {
                                            Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)) {
                                                Text(comment.authorName, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                                Text(comment.text, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurface)
                                            }
                                        }

                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                                            modifier = Modifier.padding(start = 4.dp, top = 2.dp)
                                        ) {
                                            Text(
                                                text = if (comment.userLiked) "Liked ❤️" else "Like",
                                                fontSize = 11.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = if (comment.userLiked) BhonduMagenta else MaterialTheme.colorScheme.onSurfaceVariant,
                                                modifier = Modifier.clickable { onLikeComment(comment.id) }
                                            )
                                            Text(comment.createdAt, fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                        }

                                        // Nested replies
                                        comment.replies.forEach { reply ->
                                            Spacer(modifier = Modifier.height(4.dp))
                                            Row(modifier = Modifier.fillMaxWidth().padding(start = 14.dp)) {
                                                Surface(
                                                    shape = RoundedCornerShape(12.dp),
                                                    color = MaterialTheme.colorScheme.surfaceVariant
                                                ) {
                                                    Column(modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)) {
                                                        Text(reply.authorName, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                                                        Text(reply.text, fontSize = 12.sp)
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    // Share Dialog
    if (showShareDialog) {
        AlertDialog(
            onDismissRequest = { showShareDialog = false },
            title = { Text("Share Post", fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    ListItem(
                        headlineContent = { Text("Share to Your Feed") },
                        leadingContent = { Icon(Icons.Default.Feed, contentDescription = null, tint = BhonduCyan) },
                        modifier = Modifier.clickable { showShareDialog = false }
                    )
                    ListItem(
                        headlineContent = { Text("Send in BHONDU Messenger") },
                        leadingContent = { Icon(Icons.Default.Send, contentDescription = null, tint = BhonduMagenta) },
                        modifier = Modifier.clickable { showShareDialog = false }
                    )
                    ListItem(
                        headlineContent = { Text("Share to a Group") },
                        leadingContent = { Icon(Icons.Default.Group, contentDescription = null, tint = BhonduPurple) },
                        modifier = Modifier.clickable { showShareDialog = false }
                    )
                    ListItem(
                        headlineContent = { Text("Copy Link") },
                        leadingContent = { Icon(Icons.Default.Link, contentDescription = null) },
                        modifier = Modifier.clickable { showShareDialog = false }
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = { showShareDialog = false }) {
                    Text("Close")
                }
            }
        )
    }
}
