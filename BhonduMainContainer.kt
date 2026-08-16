package com.example.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.MessageType
import com.example.data.model.PostAudience
import com.example.data.model.PostType
import com.example.data.model.ReactionType
import com.example.ui.components.BentoBottomNav
import com.example.ui.components.BhonduHeader
import com.example.ui.components.StoryViewerDialog
import com.example.ui.screens.*
import com.example.ui.theme.BhonduCyan
import com.example.ui.viewmodel.BhonduViewModel
import com.example.ui.viewmodel.ScreenTab

@Composable
fun BhonduMainContainer(
    viewModel: BhonduViewModel,
    onLogout: () -> Unit
) {
    val currentTab by viewModel.currentTab.collectAsState()
    val activeConversationId by viewModel.activeConversationId.collectAsState()
    val activeStoryIndex by viewModel.activeStoryIndex.collectAsState()
    val feedFilter by viewModel.feedFilter.collectAsState()

    val currentUser by viewModel.currentUser.collectAsState()
    val posts by viewModel.posts.collectAsState()
    val comments by viewModel.comments.collectAsState()
    val stories by viewModel.stories.collectAsState()
    val reels by viewModel.reels.collectAsState()
    val watchVideos by viewModel.watchVideos.collectAsState()
    val conversations by viewModel.conversations.collectAsState()
    val messages by viewModel.messages.collectAsState()
    val groups by viewModel.groups.collectAsState()
    val marketplaceItems by viewModel.marketplaceItems.collectAsState()
    val notifications by viewModel.notifications.collectAsState()
    val liveStream by viewModel.liveStream.collectAsState()
    val creatorAnalytics by viewModel.creatorAnalytics.collectAsState()
    val reports by viewModel.reports.collectAsState()
    val themeMode by viewModel.themeMode.collectAsState()
    val currentLanguage by viewModel.currentLanguage.collectAsState()

    var showSearchDialog by remember { mutableStateOf(false) }
    var searchInput by remember { mutableStateOf("") }

    val unreadConvos = conversations.count { it.unreadCount > 0 }
    val unreadNotifs = notifications.count { !it.isRead }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .testTag("bhondu_main_container")
    ) {
        // Chat Detail Overlay takes priority if active
        if (activeConversationId != null) {
            val activeConvo = conversations.find { it.id == activeConversationId }
            if (activeConvo != null) {
                val convoMessages = messages[activeConversationId] ?: emptyList()
                ChatDetailScreen(
                    conversation = activeConvo,
                    messages = convoMessages,
                    currentUser = currentUser,
                    onBack = { viewModel.closeConversation() },
                    onSendMessage = { text, type, duration ->
                        viewModel.repository.sendMessage(activeConversationId!!, text, type, duration)
                    },
                    onReactMessage = { msgId, reaction ->
                        viewModel.repository.reactToMessage(activeConversationId!!, msgId, reaction)
                    },
                    onDeleteMessage = {}
                )
            }
        } else {
            // Main App Scaffold
            Scaffold(
                topBar = {
                    if (currentTab != ScreenTab.LIVE) {
                        BhonduHeader(
                            onSearchClick = { showSearchDialog = true },
                            onMessengerClick = { viewModel.navigateToTab(ScreenTab.MESSENGER) },
                            onNotificationsClick = { viewModel.navigateToTab(ScreenTab.NOTIFICATIONS) },
                            onLiveClick = { viewModel.navigateToTab(ScreenTab.LIVE) },
                            unreadMessages = unreadConvos,
                            unreadNotifications = unreadNotifs
                        )
                    }
                },
                bottomBar = {
                    if (currentTab != ScreenTab.LIVE) {
                        BentoBottomNav(
                            currentTab = currentTab,
                            unreadMessages = unreadConvos,
                            unreadNotifications = unreadNotifs,
                            onTabSelected = { tab -> viewModel.navigateToTab(tab) }
                        )
                    }
                }
            ) { padding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                ) {
                    when (currentTab) {
                        ScreenTab.HOME -> {
                            HomeFeedScreen(
                                currentUser = currentUser,
                                posts = posts,
                                stories = stories,
                                commentsMap = comments,
                                feedFilter = feedFilter,
                                onFilterChanged = { viewModel.setFeedFilter(it) },
                                onAddStoryClick = { viewModel.repository.createStory("Excited to connect on BHONDU! ✨", "#Vibes") },
                                onStoryClick = { index -> viewModel.openStory(index) },
                                onCreatePost = { content, type, hashtags, location, feeling, audience ->
                                    viewModel.repository.createPost(content, type, hashtags, location, feeling, audience)
                                },
                                onReaction = { postId, r -> viewModel.repository.toggleReaction(postId, r) },
                                onVotePoll = { postId, optId -> viewModel.repository.votePoll(postId, optId) },
                                onSaveToggle = { postId -> viewModel.repository.toggleSavePost(postId) },
                                onHidePost = { postId -> viewModel.repository.hidePost(postId) },
                                onReportPost = { postId -> viewModel.repository.reportItem(com.example.data.model.ReportTargetType.POST, postId, "Inappropriate content", "Community Guidelines Violation") },
                                onAddComment = { postId, text -> viewModel.repository.addComment(postId, text) },
                                onLikeComment = { postId, commentId -> viewModel.repository.toggleLikeComment(postId, commentId) },
                                onProfileClick = { viewModel.navigateToTab(ScreenTab.PROFILE) }
                            )
                        }

                        ScreenTab.REELS -> {
                            ReelsScreen(
                                reels = reels,
                                onLikeReel = { id -> viewModel.repository.toggleLikeReel(id) },
                                onFollowCreator = { id -> viewModel.repository.toggleFollowCreator(id) },
                                onCreateReel = { cap, music -> viewModel.repository.createReel(cap, music) }
                            )
                        }

                        ScreenTab.WATCH -> {
                            WatchScreen(
                                videos = watchVideos,
                                onSubscribeToggle = { id -> viewModel.repository.toggleSubscribeChannel(id) },
                                onWatchLaterToggle = { id -> viewModel.repository.toggleWatchLater(id) }
                            )
                        }

                        ScreenTab.MESSENGER -> {
                            MessengerScreen(
                                conversations = conversations,
                                activeFriends = listOf(
                                    com.example.data.model.User("u1", "Tahsin Ahmed", "tahsin", "t@bhondu.io"),
                                    com.example.data.model.User("u2", "Nusrat Jahan", "nusrat", "n@bhondu.io"),
                                    com.example.data.model.User("u3", "Farhan Kabir", "farhan", "f@bhondu.io")
                                ),
                                onSelectConversation = { id -> viewModel.openConversation(id) }
                            )
                        }

                        ScreenTab.MENU -> {
                            MenuDashboardScreen(
                                currentUser = currentUser,
                                themeMode = themeMode,
                                currentLanguage = currentLanguage,
                                onNavigateTab = { tabName ->
                                    val targetTab = try {
                                        ScreenTab.valueOf(tabName)
                                    } catch (e: Exception) {
                                        ScreenTab.MENU
                                    }
                                    viewModel.navigateToTab(targetTab)
                                },
                                onToggleTheme = { mode -> viewModel.repository.setThemeMode(mode) },
                                onToggleLanguage = { lang -> viewModel.repository.setLanguage(lang) },
                                onOpenSecuritySessions = { viewModel.navigateToTab(ScreenTab.SETTINGS) },
                                onOpenAdminPanel = { viewModel.navigateToTab(ScreenTab.ADMIN_PANEL) },
                                onLogout = onLogout
                            )
                        }

                        ScreenTab.PROFILE -> {
                            ProfileScreen(
                                user = currentUser,
                                userPosts = posts.filter { it.authorId == currentUser.id },
                                onEditProfile = {},
                                onToggleCreatorMode = { viewModel.repository.toggleCreatorMode() },
                                onTogglePrivacy = {},
                                onLogout = onLogout,
                                onBack = { viewModel.navigateToTab(ScreenTab.HOME) }
                            )
                        }

                        ScreenTab.GROUPS -> {
                            GroupsScreen(
                                groups = groups,
                                onToggleJoinGroup = { id -> viewModel.repository.toggleJoinGroup(id) },
                                onCreateGroup = { name, desc, isPriv -> viewModel.repository.createGroup(name, desc, isPriv) },
                                onBack = { viewModel.navigateToTab(ScreenTab.MENU) }
                            )
                        }

                        ScreenTab.MARKETPLACE -> {
                            MarketplaceScreen(
                                items = marketplaceItems,
                                onSaveItem = { id -> viewModel.repository.toggleSaveMarketplaceItem(id) },
                                onContactSeller = { item ->
                                    viewModel.openConversation("c1")
                                },
                                onAddItem = { title, price, cat, desc ->
                                    viewModel.repository.createMarketplaceItem(title, price, cat, com.example.data.model.ItemCondition.NEW, "Local Area", desc)
                                },
                                onBack = { viewModel.navigateToTab(ScreenTab.MENU) }
                            )
                        }

                        ScreenTab.NOTIFICATIONS -> {
                            NotificationsScreen(
                                notifications = notifications,
                                onNotificationClick = { id -> viewModel.repository.markNotificationRead(id) },
                                onMarkAllRead = { viewModel.repository.markAllNotificationsRead() }
                            )
                        }

                        ScreenTab.LIVE -> {
                            LiveStreamScreen(
                                liveStream = liveStream,
                                currentUser = currentUser,
                                onSendComment = { text -> viewModel.repository.sendLiveComment(text) },
                                onSendGift = { gift -> viewModel.repository.sendLiveGift(gift) },
                                onBack = { viewModel.navigateToTab(ScreenTab.HOME) }
                            )
                        }

                        ScreenTab.CREATOR_STUDIO -> {
                            CreatorStudioScreen(
                                analytics = creatorAnalytics,
                                onBack = { viewModel.navigateToTab(ScreenTab.MENU) }
                            )
                        }

                        ScreenTab.ADMIN_PANEL -> {
                            AdminPanelScreen(
                                reports = reports,
                                onResolveReport = { id -> viewModel.repository.resolveReport(id, com.example.data.model.ReportStatus.RESOLVED) },
                                onDismissReport = { id -> viewModel.repository.dismissReport(id) },
                                onBack = { viewModel.navigateToTab(ScreenTab.MENU) }
                            )
                        }

                        else -> {
                            HomeFeedScreen(
                                currentUser = currentUser,
                                posts = posts,
                                stories = stories,
                                commentsMap = comments,
                                feedFilter = feedFilter,
                                onFilterChanged = { viewModel.setFeedFilter(it) },
                                onAddStoryClick = {},
                                onStoryClick = { index -> viewModel.openStory(index) },
                                onCreatePost = { _, _, _, _, _, _ -> },
                                onReaction = { pId, r -> viewModel.repository.toggleReaction(pId, r) },
                                onVotePoll = { pId, oId -> viewModel.repository.votePoll(pId, oId) },
                                onSaveToggle = { pId -> viewModel.repository.toggleSavePost(pId) },
                                onHidePost = { pId -> viewModel.repository.hidePost(pId) },
                                onReportPost = { pId -> },
                                onAddComment = { pId, t -> viewModel.repository.addComment(pId, t) },
                                onLikeComment = { pId, cId -> viewModel.repository.toggleLikeComment(pId, cId) },
                                onProfileClick = { viewModel.navigateToTab(ScreenTab.PROFILE) }
                            )
                        }
                    }
                }
            }
        }

        // Story Viewer Dialog if active
        if (activeStoryIndex != null) {
            StoryViewerDialog(
                stories = stories,
                initialIndex = activeStoryIndex!!,
                onDismiss = { viewModel.closeStory() }
            )
        }

        // Global Search Dialog
        if (showSearchDialog) {
            AlertDialog(
                onDismissRequest = { showSearchDialog = false },
                title = {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Search BHONDU", fontWeight = FontWeight.Black)
                        IconButton(onClick = { showSearchDialog = false }) {
                            Icon(Icons.Default.Close, contentDescription = "Close")
                        }
                    }
                },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        OutlinedTextField(
                            value = searchInput,
                            onValueChange = { searchInput = it },
                            placeholder = { Text("Search people, posts, hashtags...") },
                            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = BhonduCyan) },
                            singleLine = true,
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.fillMaxWidth()
                        )

                        Text("Recent searches", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = BhonduCyan)
                        val sampleHistory = listOf("#BHONDUcyber", "Tahsin Ahmed", "Tech Innovations", "#SocialFuture")
                        sampleHistory.forEach { h ->
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        searchInput = h
                                    }
                            ) {
                                Text(h, fontSize = 12.5.sp, modifier = Modifier.padding(10.dp))
                            }
                        }
                    }
                },
                confirmButton = {
                    Button(
                        onClick = { showSearchDialog = false },
                        colors = ButtonDefaults.buttonColors(containerColor = BhonduCyan, contentColor = Color.Black)
                    ) {
                        Text("Search", fontWeight = FontWeight.Bold)
                    }
                }
            )
        }
    }
}
