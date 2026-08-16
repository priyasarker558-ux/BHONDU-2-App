package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.*
import com.example.ui.components.CreatePostBar
import com.example.ui.components.CreatePostDialog
import com.example.ui.components.PostCard
import com.example.ui.components.StoryTray
import com.example.ui.theme.BhonduCyan
import com.example.ui.theme.BhonduMagenta

@Composable
fun HomeFeedScreen(
    currentUser: User,
    posts: List<Post>,
    stories: List<Story>,
    commentsMap: Map<String, List<Comment>>,
    feedFilter: String,
    onFilterChanged: (String) -> Unit,
    onAddStoryClick: () -> Unit,
    onStoryClick: (Int) -> Unit,
    onCreatePost: (String, PostType, List<String>, String?, String?, PostAudience) -> Unit,
    onReaction: (String, ReactionType) -> Unit,
    onVotePoll: (String, String) -> Unit,
    onSaveToggle: (String) -> Unit,
    onHidePost: (String) -> Unit,
    onReportPost: (String) -> Unit,
    onAddComment: (String, String) -> Unit,
    onLikeComment: (String, String) -> Unit,
    onProfileClick: () -> Unit
) {
    var showCreatePostDialog by remember { mutableStateOf(false) }

    val filteredPosts = when (feedFilter) {
        "FOLLOWING" -> posts.filter { it.authorId != currentUser.id }
        "FOR_YOU" -> posts.sortedByDescending { it.reactions.values.sum() }
        else -> posts
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .testTag("home_feed_screen")
    ) {
        // Feed Filter Tabs (Latest, For You, Following)
        Surface(
            color = MaterialTheme.colorScheme.surface,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = feedFilter == "LATEST",
                    onClick = { onFilterChanged("LATEST") },
                    label = { Text("Latest", fontWeight = FontWeight.Bold, fontSize = 12.sp) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = BhonduCyan,
                        selectedLabelColor = Color.Black
                    ),
                    modifier = Modifier.testTag("feed_filter_latest")
                )
                FilterChip(
                    selected = feedFilter == "FOR_YOU",
                    onClick = { onFilterChanged("FOR_YOU") },
                    label = { Text("For You ✨", fontWeight = FontWeight.Bold, fontSize = 12.sp) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = BhonduMagenta,
                        selectedLabelColor = Color.White
                    ),
                    modifier = Modifier.testTag("feed_filter_for_you")
                )
                FilterChip(
                    selected = feedFilter == "FOLLOWING",
                    onClick = { onFilterChanged("FOLLOWING") },
                    label = { Text("Following", fontWeight = FontWeight.Bold, fontSize = 12.sp) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                        selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                    ),
                    modifier = Modifier.testTag("feed_filter_following")
                )
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 80.dp)
        ) {
            // Stories Carousel
            item {
                StoryTray(
                    stories = stories,
                    onAddStoryClick = onAddStoryClick,
                    onStoryClick = onStoryClick
                )
            }

            // Create Post Bar
            item {
                CreatePostBar(
                    userName = currentUser.name,
                    onOpenCreatePost = { showCreatePostDialog = true }
                )
            }

            // Posts List
            items(filteredPosts, key = { it.id }) { post ->
                PostCard(
                    post = post,
                    comments = commentsMap[post.id] ?: emptyList(),
                    onReaction = { r -> onReaction(post.id, r) },
                    onVotePoll = { optId -> onVotePoll(post.id, optId) },
                    onSaveToggle = { onSaveToggle(post.id) },
                    onHidePost = { onHidePost(post.id) },
                    onReportPost = { onReportPost(post.id) },
                    onAddComment = { text -> onAddComment(post.id, text) },
                    onLikeComment = { commentId -> onLikeComment(post.id, commentId) },
                    onAuthorClick = onProfileClick
                )
            }
        }
    }

    if (showCreatePostDialog) {
        CreatePostDialog(
            onDismiss = { showCreatePostDialog = false },
            onPostCreated = onCreatePost
        )
    }
}
