package com.example.data.repository

import com.example.data.local.BhonduDao
import com.example.data.local.MarketplaceEntity
import com.example.data.local.MessageEntity
import com.example.data.local.NotificationEntity
import com.example.data.local.PostEntity
import com.example.data.model.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID

class BhonduRepository(
    private val dao: BhonduDao? = null,
    private val scope: CoroutineScope = CoroutineScope(Dispatchers.IO)
) {
    // Current authenticated user
    private val _currentUser = MutableStateFlow(
        User(
            id = "user_me",
            name = "Priya Sarker",
            username = "priya_sarker",
            email = "sarkerpriya558@gmail.com",
            phone = "+1 (555) 389-2045",
            bio = "Tech Explorer 🚀 | Building the next generation of social connection on BHONDU ✨",
            intro = "Software Engineer & Digital Creator • Passionate about AI, Design, and Open Communities",
            location = "Silicon Valley, CA",
            website = "https://bhondu.social/@priya",
            isVerified = true,
            isCreator = true,
            is2FAEnabled = true,
            followersCount = 14200,
            followingCount = 482,
            friendsCount = 890,
            postsCount = 46,
            coins = 2450,
            earnings = 582.40,
            friendIds = listOf("user_alex", "user_ayesha", "user_devin", "user_maya"),
            closeFriendIds = listOf("user_ayesha", "user_maya"),
            savedPostIds = listOf("post_1", "post_4")
        )
    )
    val currentUser: StateFlow<User> = _currentUser.asStateFlow()

    // Auth State
    private val _isAuthenticated = MutableStateFlow(true)
    val isAuthenticated: StateFlow<Boolean> = _isAuthenticated.asStateFlow()

    // Language & Theme
    private val _currentLanguage = MutableStateFlow(AppLanguage.ENGLISH)
    val currentLanguage: StateFlow<AppLanguage> = _currentLanguage.asStateFlow()

    private val _themeMode = MutableStateFlow(ThemeMode.DARK)
    val themeMode: StateFlow<ThemeMode> = _themeMode.asStateFlow()

    // Sessions
    private val _sessions = MutableStateFlow(
        listOf(
            UserSession(deviceName = "Google Pixel 9 Pro (This Device)", location = "Silicon Valley, USA", lastActive = "Active now", isCurrent = true),
            UserSession(deviceName = "MacBook Pro 16\"", location = "San Francisco, USA", lastActive = "2 hours ago"),
            UserSession(deviceName = "iPad Air M2", location = "San Jose, USA", lastActive = "Yesterday")
        )
    )
    val sessions: StateFlow<List<UserSession>> = _sessions.asStateFlow()

    // Feed Posts
    private val _posts = MutableStateFlow<List<Post>>(emptyList())
    val posts: StateFlow<List<Post>> = _posts.asStateFlow()

    // Feed Comments
    private val _comments = MutableStateFlow<Map<String, List<Comment>>>(emptyMap())
    val comments: StateFlow<Map<String, List<Comment>>> = _comments.asStateFlow()

    // Stories
    private val _stories = MutableStateFlow<List<Story>>(emptyList())
    val stories: StateFlow<List<Story>> = _stories.asStateFlow()

    // Reels
    private val _reels = MutableStateFlow<List<Reel>>(emptyList())
    val reels: StateFlow<List<Reel>> = _reels.asStateFlow()

    // Watch Videos
    private val _watchVideos = MutableStateFlow<List<WatchVideo>>(emptyList())
    val watchVideos: StateFlow<List<WatchVideo>> = _watchVideos.asStateFlow()

    // Messenger & Conversations
    private val _conversations = MutableStateFlow<List<Conversation>>(emptyList())
    val conversations: StateFlow<List<Conversation>> = _conversations.asStateFlow()

    private val _messages = MutableStateFlow<Map<String, List<Message>>>(emptyMap())
    val messages: StateFlow<Map<String, List<Message>>> = _messages.asStateFlow()

    // Groups
    private val _groups = MutableStateFlow<List<Group>>(emptyList())
    val groups: StateFlow<List<Group>> = _groups.asStateFlow()

    // Pages
    private val _pages = MutableStateFlow<List<Page>>(emptyList())
    val pages: StateFlow<List<Page>> = _pages.asStateFlow()

    // Events
    private val _events = MutableStateFlow<List<EventItem>>(emptyList())
    val events: StateFlow<List<EventItem>> = _events.asStateFlow()

    // Marketplace
    private val _marketplaceItems = MutableStateFlow<List<MarketplaceItem>>(emptyList())
    val marketplaceItems: StateFlow<List<MarketplaceItem>> = _marketplaceItems.asStateFlow()

    // Notifications
    private val _notifications = MutableStateFlow<List<AppNotification>>(emptyList())
    val notifications: StateFlow<List<AppNotification>> = _notifications.asStateFlow()

    // Live Stream
    private val _liveStream = MutableStateFlow(LiveStreamState())
    val liveStream: StateFlow<LiveStreamState> = _liveStream.asStateFlow()

    // Creator Analytics
    private val _creatorAnalytics = MutableStateFlow(CreatorAnalytics())
    val creatorAnalytics: StateFlow<CreatorAnalytics> = _creatorAnalytics.asStateFlow()

    // Ads
    private val _ads = MutableStateFlow<List<AdCampaign>>(emptyList())
    val ads: StateFlow<List<AdCampaign>> = _ads.asStateFlow()

    // Reports / Moderation
    private val _reports = MutableStateFlow<List<ReportItem>>(emptyList())
    val reports: StateFlow<List<ReportItem>> = _reports.asStateFlow()

    // Search History
    private val _searchHistory = MutableStateFlow(listOf("Kotlin Compose", "#BhonduConnect", "Pixel 9", "Ayesha Rahman", "Tech Summit"))
    val searchHistory: StateFlow<List<String>> = _searchHistory.asStateFlow()

    // Suggested Friends
    private val _suggestedUsers = MutableStateFlow<List<User>>(emptyList())
    val suggestedUsers: StateFlow<List<User>> = _suggestedUsers.asStateFlow()

    init {
        seedInitialData()
    }

    private fun seedInitialData() {
        // Suggested users
        _suggestedUsers.value = listOf(
            User(
                id = "user_ayesha",
                name = "Ayesha Rahman",
                username = "ayesha_r",
                email = "ayesha@bhondu.social",
                bio = "AI Engineer & UI Crafter 🎨",
                isVerified = true,
                followersCount = 8920,
                friendsCount = 412
            ),
            User(
                id = "user_alex",
                name = "Alex Vance",
                username = "alexv_dev",
                email = "alex@bhondu.social",
                bio = "Mobile Architect & Open Source Enthusiast ⚡",
                isVerified = true,
                followersCount = 12400,
                friendsCount = 530
            ),
            User(
                id = "user_maya",
                name = "Maya Lin",
                username = "maya_visuals",
                email = "maya@bhondu.social",
                bio = "Photographer & Visual Storyteller 📸",
                isVerified = false,
                followersCount = 4200,
                friendsCount = 290
            ),
            User(
                id = "user_devin",
                name = "Devin Brooks",
                username = "devin_codes",
                email = "devin@bhondu.social",
                bio = "Game Developer & Synth Musician 🎧",
                isVerified = false,
                followersCount = 3100,
                friendsCount = 180
            )
        )

        // Seed Stories
        _stories.value = listOf(
            Story(
                id = "story_1",
                userId = "user_me",
                userName = "Your Story",
                userAvatar = "",
                type = StoryType.PHOTO,
                textOverlay = "Launching the new BHONDU Official experience! 🚀✨",
                sticker = "🔥 Trending",
                musicTrack = "Midnight Neon - Cyber Groove",
                pollQuestion = "Are you loving the new BHONDU design?",
                pollYesVotes = 142,
                pollNoVotes = 8,
                createdAt = "Just now"
            ),
            Story(
                id = "story_2",
                userId = "user_ayesha",
                userName = "Ayesha Rahman",
                userAvatar = "",
                type = StoryType.PHOTO,
                textOverlay = "Live coding session starts in 10 minutes! Join the stream 💻",
                sticker = "✨ Live Soon",
                musicTrack = "Lo-Fi Beats for Coding",
                createdAt = "45m ago"
            ),
            Story(
                id = "story_3",
                userId = "user_alex",
                userName = "Alex Vance",
                userAvatar = "",
                type = StoryType.PHOTO,
                textOverlay = "Jetpack Compose + Material 3 = Pure joy ❤️",
                sticker = "⚡ 100%",
                createdAt = "2h ago"
            ),
            Story(
                id = "story_4",
                userId = "user_maya",
                userName = "Maya Lin",
                userAvatar = "",
                type = StoryType.PHOTO,
                textOverlay = "Sunset over the digital horizon 🌅",
                sticker = "📸 Shot on Pixel",
                createdAt = "5h ago"
            )
        )

        // Seed Posts
        _posts.value = listOf(
            Post(
                id = "post_1",
                authorId = "user_me",
                authorName = "Priya Sarker",
                authorUsername = "priya_sarker",
                authorAvatar = "",
                isAuthorVerified = true,
                type = PostType.POLL,
                content = "Welcome to BHONDU: Connect • Share • Belong! 🌟\n\nWe designed BHONDU from the ground up for authentic creators, real-time community chats, high-speed reels, and vibrant community circles.\n\nWhich feature are you most excited to explore first?",
                pollOptions = listOf(
                    PollOption(text = "📱 Vertical Short Reels & Watch", votes = 342),
                    PollOption(text = "💬 Shield Encrypted Messenger & Voice Chat", votes = 289),
                    PollOption(text = "🎨 Creator Studio & Direct Monetization", votes = 412),
                    PollOption(text = "🛒 Next-Gen BHONDU Marketplace", votes = 120)
                ),
                reactions = mapOf(
                    ReactionType.LIKE to 248,
                    ReactionType.LOVE to 184,
                    ReactionType.WOW to 62
                ),
                userReaction = ReactionType.LOVE,
                commentCount = 54,
                shareCount = 38,
                isSaved = true,
                createdAt = "10m ago",
                hashtags = listOf("BHONDU", "SocialMedia", "AndroidDev", "ConnectShareBelong")
            ),
            Post(
                id = "post_2",
                authorId = "user_ayesha",
                authorName = "Ayesha Rahman",
                authorUsername = "ayesha_r",
                authorAvatar = "",
                isAuthorVerified = true,
                type = PostType.FEELING,
                feelingActivity = "feeling energized ✨ with Priya Sarker",
                locationName = "San Francisco Innovation Lab",
                content = "Testing out the new end-to-end encrypted messaging engine and live audio filters! The neon gradients and real-time state sync feel buttery smooth on Android. Proud to be part of the BHONDU pioneer circle!",
                mediaUrls = listOf("demo_preview_1"),
                reactions = mapOf(
                    ReactionType.LIKE to 134,
                    ReactionType.LOVE to 92,
                    ReactionType.HAHA to 14
                ),
                userReaction = ReactionType.LIKE,
                commentCount = 28,
                shareCount = 12,
                createdAt = "1h ago",
                hashtags = listOf("TechCommunity", "Innovation", "NextGen")
            ),
            Post(
                id = "post_3",
                authorId = "user_alex",
                authorName = "Alex Vance",
                authorUsername = "alexv_dev",
                authorAvatar = "",
                isAuthorVerified = true,
                type = PostType.TEXT,
                content = "Quick tip for developers: Never settle for generic UI defaults. A carefully chosen color scheme, balanced negative space, and custom brand identity make an application feel truly alive. BHONDU is living proof! 🚀",
                reactions = mapOf(
                    ReactionType.LIKE to 88,
                    ReactionType.LOVE to 45
                ),
                commentCount = 15,
                shareCount = 9,
                createdAt = "3h ago",
                hashtags = listOf("DesignSystems", "CleanCode")
            ),
            Post(
                id = "post_4",
                authorId = "user_maya",
                authorName = "Maya Lin",
                authorUsername = "maya_visuals",
                authorAvatar = "",
                isAuthorVerified = false,
                type = PostType.PHOTO,
                locationName = "Tokyo, Japan",
                content = "Neon city lights reflecting after a summer rain. The energy here is unbelievable! 🏮✨",
                mediaUrls = listOf("photo_tokyo_1", "photo_tokyo_2"),
                reactions = mapOf(
                    ReactionType.LOVE to 310,
                    ReactionType.WOW to 85
                ),
                userReaction = ReactionType.LOVE,
                commentCount = 42,
                shareCount = 25,
                isSaved = true,
                createdAt = "6h ago",
                hashtags = listOf("Photography", "Cyberpunk", "Tokyo")
            )
        )

        // Seed Comments
        _comments.value = mapOf(
            "post_1" to listOf(
                Comment(
                    id = "c_1",
                    postId = "post_1",
                    authorId = "user_ayesha",
                    authorName = "Ayesha Rahman",
                    authorAvatar = "",
                    text = "Voted for Creator Studio! Can't wait to launch my live workshops here 💖",
                    likesCount = 24,
                    userLiked = true,
                    createdAt = "8m ago",
                    replies = listOf(
                        Comment(
                            id = "c_1_1",
                            postId = "post_1",
                            parentCommentId = "c_1",
                            authorId = "user_me",
                            authorName = "Priya Sarker",
                            authorAvatar = "",
                            text = "@ayesha_r Absolutely! Let's co-host the first official session this weekend!",
                            likesCount = 8,
                            createdAt = "5m ago"
                        )
                    )
                ),
                Comment(
                    id = "c_2",
                    postId = "post_1",
                    authorId = "user_alex",
                    authorName = "Alex Vance",
                    authorAvatar = "",
                    text = "The UI responsiveness is top notch. Love the neon cyan aesthetic!",
                    likesCount = 16,
                    createdAt = "6m ago"
                )
            )
        )

        // Seed Reels
        _reels.value = listOf(
            Reel(
                id = "reel_1",
                authorId = "user_ayesha",
                authorName = "Ayesha Rahman",
                authorUsername = "ayesha_r",
                authorAvatar = "",
                videoGradientColors = listOf(0xFF06B6D4, 0xFF3B82F6, 0xFF9333EA),
                caption = "Building smooth animations with Jetpack Compose & BHONDU ✨ Watch how fluid the gesture transitions are!",
                musicTitle = "BHONDU Cyber Beat - Original Mix 🎵",
                hashtags = listOf("Coding", "AndroidDev", "UIAnimation"),
                likesCount = 1840,
                commentsCount = 230,
                sharesCount = 145,
                viewsCount = 18900,
                isLiked = true,
                isFollowing = true
            ),
            Reel(
                id = "reel_2",
                authorId = "user_maya",
                authorName = "Maya Lin",
                authorUsername = "maya_visuals",
                authorAvatar = "",
                videoGradientColors = listOf(0xFFEC4899, 0xFF8B5CF6, 0xFF1E1B4B),
                caption = "3 Composition secrets every mobile photographer must know in 2026 📸 Save this for later!",
                musicTitle = "Summer Breeze - Instrumental",
                hashtags = listOf("Photography", "CreatorTips", "Visuals"),
                likesCount = 3420,
                commentsCount = 410,
                sharesCount = 380,
                viewsCount = 42100,
                isLiked = false,
                isFollowing = false
            ),
            Reel(
                id = "reel_3",
                authorId = "user_devin",
                authorName = "Devin Brooks",
                authorUsername = "devin_codes",
                authorAvatar = "",
                videoGradientColors = listOf(0xFFF97316, 0xFFEF4444, 0xFF4C0519),
                caption = "Analog Synthesizer Jam session with custom modular patch cables 🎹🔊 Turn the volume UP!",
                musicTitle = "Devin Brooks - Neon Waves Live",
                hashtags = listOf("Synth", "MusicProduction", "LiveJam"),
                likesCount = 920,
                commentsCount = 88,
                sharesCount = 64,
                viewsCount = 8500,
                isLiked = true,
                isFollowing = false
            )
        )

        // Seed Watch Videos
        _watchVideos.value = listOf(
            WatchVideo(
                id = "vid_1",
                title = "The Architecture of Next-Gen Social Networks: Privacy, Real-Time Sync & AI",
                description = "Deep dive into scalable social app architecture, offline-first Room databases, end-to-end encrypted messaging, and interactive live streams.",
                channelId = "user_me",
                channelName = "BHONDU Official Tech",
                channelAvatar = "",
                isVerified = true,
                durationStr = "18:24",
                gradientColors = listOf(0xFF0F172A, 0xFF0284C7),
                viewsCount = 28400,
                likesCount = 1840,
                category = VideoCategory.TECH,
                isSubscribed = true
            ),
            WatchVideo(
                id = "vid_2",
                title = "Future Soundscapes: Cyberpunk Synthesizer Masterclass",
                description = "Learn modular patch programming, generative arpeggiators, and atmospheric pads in 20 minutes.",
                channelId = "user_devin",
                channelName = "Devin Brooks Audio",
                channelAvatar = "",
                isVerified = false,
                durationStr = "24:10",
                gradientColors = listOf(0xFF4C1D95, 0xFFBE185D),
                viewsCount = 14200,
                likesCount = 890,
                category = VideoCategory.MUSIC,
                isSubscribed = false
            ),
            WatchVideo(
                id = "vid_3",
                title = "Top 10 Productivity Workflows for Modern Remote Creators",
                description = "How to balance content creation, community engagement, and engineering without burning out.",
                channelId = "user_ayesha",
                channelName = "Ayesha Rahman Studio",
                channelAvatar = "",
                isVerified = true,
                durationStr = "14:05",
                gradientColors = listOf(0xFF065F46, 0xFF047857),
                viewsCount = 19800,
                likesCount = 1240,
                category = VideoCategory.TRENDING,
                isSubscribed = true
            )
        )

        // Seed Conversations
        _conversations.value = listOf(
            Conversation(
                id = "convo_ayesha",
                isGroup = false,
                title = "Ayesha Rahman",
                avatarUrl = "",
                participantIds = listOf("user_me", "user_ayesha"),
                lastMessageText = "The encrypted voice filter sounds crystal clear!",
                lastMessageTime = "10:42 AM",
                unreadCount = 2,
                isOnline = true,
                isPinned = true
            ),
            Conversation(
                id = "convo_bhondu_team",
                isGroup = true,
                title = "BHONDU Pioneer Circle 🚀",
                avatarUrl = "",
                participantIds = listOf("user_me", "user_ayesha", "user_alex", "user_maya"),
                lastMessageText = "Alex: Pushed the latest M3 theme changes.",
                lastMessageTime = "Yesterday",
                unreadCount = 0,
                isOnline = true
            ),
            Conversation(
                id = "convo_alex",
                isGroup = false,
                title = "Alex Vance",
                avatarUrl = "",
                participantIds = listOf("user_me", "user_alex"),
                lastMessageText = "Let me know when you test the Room database sync.",
                lastMessageTime = "Oct 14",
                unreadCount = 0,
                isOnline = false
            ),
            Conversation(
                id = "convo_maya",
                isGroup = false,
                title = "Maya Lin",
                avatarUrl = "",
                participantIds = listOf("user_me", "user_maya"),
                lastMessageText = "Sent 3 new sample photos for the Tokyo gallery.",
                lastMessageTime = "Oct 12",
                unreadCount = 0,
                isOnline = true
            )
        )

        // Seed Messages
        _messages.value = mapOf(
            "convo_ayesha" to listOf(
                Message(
                    id = "m_1",
                    conversationId = "convo_ayesha",
                    senderId = "user_ayesha",
                    senderName = "Ayesha Rahman",
                    senderAvatar = "",
                    text = "Hey Priya! Did you see the new BHONDU logo integration?",
                    timestamp = "10:30 AM"
                ),
                Message(
                    id = "m_2",
                    conversationId = "convo_ayesha",
                    senderId = "user_me",
                    senderName = "Priya Sarker",
                    senderAvatar = "",
                    text = "Yes! The neon cyan and magenta glow is iconic. The B badge with the community silhouette is perfect.",
                    timestamp = "10:35 AM",
                    reaction = "❤️"
                ),
                Message(
                    id = "m_3",
                    conversationId = "convo_ayesha",
                    senderId = "user_ayesha",
                    senderName = "Ayesha Rahman",
                    senderAvatar = "",
                    text = "Sending you a quick audio note with the streaming parameters:",
                    timestamp = "10:40 AM"
                ),
                Message(
                    id = "m_4",
                    conversationId = "convo_ayesha",
                    senderId = "user_ayesha",
                    senderName = "Ayesha Rahman",
                    senderAvatar = "",
                    text = "Voice message",
                    mediaType = MessageType.VOICE,
                    voiceDurationSec = 18,
                    timestamp = "10:41 AM"
                ),
                Message(
                    id = "m_5",
                    conversationId = "convo_ayesha",
                    senderId = "user_ayesha",
                    senderName = "Ayesha Rahman",
                    senderAvatar = "",
                    text = "The encrypted voice filter sounds crystal clear!",
                    timestamp = "10:42 AM"
                )
            )
        )

        // Seed Groups
        _groups.value = listOf(
            Group(
                id = "group_1",
                name = "BHONDU Tech & Creators Hub",
                description = "The premier global community for developers, designers, and multimedia creators building on BHONDU.",
                memberCount = 14200,
                isPrivate = false,
                isMember = true,
                isAdmin = true
            ),
            Group(
                id = "group_2",
                name = "Android & Kotlin Architecture",
                description = "Modern Jetpack Compose, Room persistence, Coroutines, and scalable Clean Architecture discussions.",
                memberCount = 8900,
                isPrivate = false,
                isMember = true,
                isAdmin = false
            ),
            Group(
                id = "group_3",
                name = "Dhaka & Global Bengali Network 🇧🇩",
                description = "A thriving cultural and professional circle for Bengali professionals, artists, and innovators worldwide.",
                memberCount = 6500,
                isPrivate = true,
                isMember = true,
                isAdmin = false
            )
        )

        // Seed Pages
        _pages.value = listOf(
            Page(
                id = "page_1",
                name = "BHONDU Official",
                category = "Social Network & Technology",
                bio = "Official page of BHONDU. Connect • Share • Belong.",
                followersCount = 184000,
                isVerified = true,
                isFollowing = true
            ),
            Page(
                id = "page_2",
                name = "Neon Beats Studio",
                category = "Music & Production",
                bio = "Curated ambient synthwaves, electronic soundscapes, and live broadcasts.",
                followersCount = 34500,
                isVerified = true,
                isFollowing = false
            )
        )

        // Seed Events
        _events.value = listOf(
            EventItem(
                id = "event_1",
                title = "BHONDU Global Creator Summit 2026",
                description = "Join top creators, engineers, and digital innovators for keynotes, live masterclasses, and networking.",
                dateStr = "Sat, Oct 24, 2026",
                timeStr = "10:00 AM - 4:00 PM EST",
                location = "Grand Convention Hall & Online Live Stream",
                isOnline = true,
                interestedCount = 412,
                goingCount = 890,
                userStatus = EventRsvp.GOING
            ),
            EventItem(
                id = "event_2",
                title = "Modern Android & Compose Workshop",
                description = "Hands-on deep dive building high-performance reactive applications with Material Design 3.",
                dateStr = "Fri, Nov 6, 2026",
                timeStr = "2:00 PM - 5:30 PM PST",
                location = "Silicon Valley Tech Center",
                isOnline = false,
                interestedCount = 180,
                goingCount = 240,
                userStatus = EventRsvp.INTERESTED
            )
        )

        // Seed Marketplace
        _marketplaceItems.value = listOf(
            MarketplaceItem(
                id = "item_1",
                title = "Sony Alpha A7 IV Mirrorless Camera (Brand New)",
                price = 1899.00,
                category = "Electronics & Cameras",
                condition = ItemCondition.NEW,
                location = "San Francisco, CA",
                description = "Factory sealed with 28-70mm lens kit, original warranty and BHONDU buyer protection badge.",
                sellerId = "user_maya",
                sellerName = "Maya Lin",
                sellerAvatar = ""
            ),
            MarketplaceItem(
                id = "item_2",
                title = "Apple Studio Display 27-inch 5K Retina",
                price = 1199.00,
                category = "Computers & Tech",
                condition = ItemCondition.LIKE_NEW,
                location = "Silicon Valley, CA",
                description = "Flawless condition, nano-texture glass with tilt and height adjustable stand.",
                sellerId = "user_alex",
                sellerName = "Alex Vance",
                sellerAvatar = "",
                isSaved = true
            ),
            MarketplaceItem(
                id = "item_3",
                title = "Sequential Prophet-6 6-Voice Polyphonic Synthesizer",
                price = 2250.00,
                category = "Musical Instruments",
                condition = ItemCondition.LIKE_NEW,
                location = "Austin, TX",
                description = "Vintage warm analog sound, rarely used in smoke-free home studio.",
                sellerId = "user_devin",
                sellerName = "Devin Brooks",
                sellerAvatar = ""
            ),
            MarketplaceItem(
                id = "item_4",
                title = "Herman Miller Embody Ergonomic Office Chair",
                price = 850.00,
                category = "Furniture & Home",
                condition = ItemCondition.GOOD,
                location = "New York, NY",
                description = "Black balance fabric, fully adjustable arms, perfect for long coding sessions.",
                sellerId = "user_ayesha",
                sellerName = "Ayesha Rahman",
                sellerAvatar = ""
            )
        )

        // Seed Notifications
        _notifications.value = listOf(
            AppNotification(
                id = "notif_1",
                type = NotificationType.LOVE,
                title = "Ayesha Rahman loved your post",
                body = "\"Welcome to BHONDU: Connect • Share • Belong! 🌟\"",
                timeStr = "10m ago",
                isRead = false,
                targetId = "post_1"
            ),
            AppNotification(
                id = "notif_2",
                type = NotificationType.COMMENT,
                title = "Alex Vance commented on your post",
                body = "\"The UI responsiveness is top notch. Love the neon cyan aesthetic!\"",
                timeStr = "25m ago",
                isRead = false,
                targetId = "post_1"
            ),
            AppNotification(
                id = "notif_3",
                type = NotificationType.FRIEND_REQUEST,
                title = "Devin Brooks sent you a friend request",
                body = "You have 3 mutual friends including Ayesha Rahman.",
                timeStr = "1h ago",
                isRead = false,
                targetId = "user_devin"
            ),
            AppNotification(
                id = "notif_4",
                type = NotificationType.MONETIZATION,
                title = "Creator Monetization Reward Credited",
                body = "$42.80 in ad revenue was deposited to your BHONDU Creator Balance.",
                timeStr = "3h ago",
                isRead = true
            )
        )

        // Seed Live Stream Initial Comments
        _liveStream.value = _liveStream.value.copy(
            comments = listOf(
                LiveComment(senderName = "Alex Vance", senderAvatar = "", message = "Great stream! What bitrate are you broadcasting at?"),
                LiveComment(senderName = "Maya Lin", senderAvatar = "", message = "The colors in your studio look amazing! ❤️"),
                LiveComment(senderName = "Devin Brooks", senderAvatar = "", message = "Sent 100 BHONDU Coins! Keep it up 🔥🚀")
            )
        )

        // Seed Ads
        _ads.value = listOf(
            AdCampaign(
                campaignName = "BHONDU Creator Network Launch",
                status = AdStatus.ACTIVE,
                dailyBudget = 50.0,
                totalSpent = 312.40,
                targetAudience = "Tech, Creators & Social Innovators",
                impressions = 45200,
                clicks = 2410,
                ctr = 5.33
            ),
            AdCampaign(
                campaignName = "Mobile Developers Meetup Fall 2026",
                status = AdStatus.PAUSED,
                dailyBudget = 20.0,
                totalSpent = 140.00,
                targetAudience = "Android & Kotlin Devs",
                impressions = 12900,
                clicks = 780,
                ctr = 6.04
            )
        )

        // Seed Reports
        _reports.value = listOf(
            ReportItem(
                targetType = ReportTargetType.POST,
                targetId = "rep_sample_1",
                targetSummary = "Suspicious external crypto promotion link",
                reason = "Spam / Automated solicitation",
                status = ReportStatus.PENDING
            ),
            ReportItem(
                targetType = ReportTargetType.USER,
                targetId = "user_spammer_9",
                targetSummary = "Multiple bulk message dispatches",
                reason = "Harassment / Mass spam",
                status = ReportStatus.PENDING
            )
        )
    }

    // ==========================================
    // AUTHENTICATION & ACCOUNT
    // ==========================================
    fun login(email: String, password: String):Boolean {
        _isAuthenticated.value = true
        return true
    }

    fun signUp(name: String, username: String, email: String, password: String): Boolean {
        _currentUser.value = _currentUser.value.copy(
            name = name.ifBlank { "New Member" },
            username = username.ifBlank { "user_${System.currentTimeMillis() % 10000}" },
            email = email
        )
        _isAuthenticated.value = true
        return true
    }

    fun logout() {
        _isAuthenticated.value = false
    }

    fun toggleTwoFactor(enabled: Boolean) {
        _currentUser.update { it.copy(is2FAEnabled = enabled) }
    }

    fun updateProfile(name: String, username: String, bio: String, location: String, website: String) {
        _currentUser.update {
            it.copy(name = name, username = username, bio = bio, location = location, website = website)
        }
    }

    fun setLanguage(language: AppLanguage) {
        _currentLanguage.value = language
    }

    fun setThemeMode(mode: ThemeMode) {
        _themeMode.value = mode
    }

    // ==========================================
    // FEED & POSTS
    // ==========================================
    fun createPost(
        content: String,
        type: PostType = PostType.TEXT,
        pollOptions: List<String> = emptyList(),
        locationName: String? = null,
        feelingActivity: String? = null,
        audience: PostAudience = PostAudience.PUBLIC
    ) {
        val user = _currentUser.value
        val newPost = Post(
            id = "post_${UUID.randomUUID().toString().take(8)}",
            authorId = user.id,
            authorName = user.name,
            authorUsername = user.username,
            authorAvatar = user.avatarUrl,
            isAuthorVerified = user.isVerified,
            type = type,
            content = content,
            pollOptions = pollOptions.filter { it.isNotBlank() }.map { PollOption(text = it, votes = 0) },
            locationName = locationName,
            feelingActivity = feelingActivity,
            createdAt = "Just now",
            audience = audience,
            reactions = mapOf(ReactionType.LIKE to 1),
            userReaction = ReactionType.LIKE
        )
        _posts.update { listOf(newPost) + it }
        _currentUser.update { it.copy(postsCount = it.postsCount + 1) }

        // Sync to local Room entity if DAO is available
        scope.launch {
            dao?.insertPost(
                PostEntity(
                    id = newPost.id,
                    authorId = newPost.authorId,
                    authorName = newPost.authorName,
                    authorUsername = newPost.authorUsername,
                    content = newPost.content,
                    postType = newPost.type.name,
                    createdAt = newPost.createdAt,
                    likesCount = 1,
                    userReaction = "LIKE"
                )
            )
        }
    }

    fun reactToPost(postId: String, reactionType: ReactionType) {
        _posts.update { list ->
            list.map { post ->
                if (post.id == postId) {
                    val currentReaction = post.userReaction
                    val updatedReactions = post.reactions.toMutableMap()

                    // Remove previous reaction if any
                    if (currentReaction != ReactionType.NONE) {
                        val currentCount = updatedReactions[currentReaction] ?: 1
                        updatedReactions[currentReaction] = (currentCount - 1).coerceAtLeast(0)
                    }

                    // Apply new reaction or toggle off
                    val newReaction = if (currentReaction == reactionType) ReactionType.NONE else reactionType
                    if (newReaction != ReactionType.NONE) {
                        val count = updatedReactions[newReaction] ?: 0
                        updatedReactions[newReaction] = count + 1
                    }

                    post.copy(reactions = updatedReactions, userReaction = newReaction)
                } else post
            }
        }
    }

    fun votePollOption(postId: String, optionId: String) {
        val user = _currentUser.value
        _posts.update { list ->
            list.map { post ->
                if (post.id == postId) {
                    val updatedOptions = post.pollOptions.map { option ->
                        val hasVoted = option.voterIds.contains(user.id)
                        if (option.id == optionId) {
                            if (!hasVoted) {
                                option.copy(votes = option.votes + 1, voterIds = option.voterIds + user.id)
                            } else option
                        } else {
                            if (hasVoted) {
                                option.copy(votes = (option.votes - 1).coerceAtLeast(0), voterIds = option.voterIds - user.id)
                            } else option
                        }
                    }
                    post.copy(pollOptions = updatedOptions)
                } else post
            }
        }
    }

    fun toggleSavePost(postId: String) {
        _posts.update { list ->
            list.map { post ->
                if (post.id == postId) {
                    val newSaved = !post.isSaved
                    _currentUser.update { u ->
                        val saved = if (newSaved) u.savedPostIds + postId else u.savedPostIds - postId
                        u.copy(savedPostIds = saved.distinct())
                    }
                    post.copy(isSaved = newSaved)
                } else post
            }
        }
    }

    fun hidePost(postId: String) {
        _posts.update { list -> list.filterNot { it.id == postId } }
    }

    // ==========================================
    // COMMENTS
    // ==========================================
    fun addComment(postId: String, text: String, parentCommentId: String? = null) {
        val user = _currentUser.value
        val newComment = Comment(
            postId = postId,
            parentCommentId = parentCommentId,
            authorId = user.id,
            authorName = user.name,
            authorAvatar = user.avatarUrl,
            text = text,
            createdAt = "Just now"
        )
        _comments.update { map ->
            val existing = map[postId] ?: emptyList()
            if (parentCommentId == null) {
                map + (postId to (existing + newComment))
            } else {
                val updated = existing.map { c ->
                    if (c.id == parentCommentId) {
                        c.copy(replies = c.replies + newComment)
                    } else c
                }
                map + (postId to updated)
            }
        }
        _posts.update { list ->
            list.map { if (it.id == postId) it.copy(commentCount = it.commentCount + 1) else it }
        }
    }

    fun likeComment(postId: String, commentId: String) {
        _comments.update { map ->
            val existing = map[postId] ?: emptyList()
            val updated = existing.map { c ->
                if (c.id == commentId) {
                    val userLiked = !c.userLiked
                    val likes = if (userLiked) c.likesCount + 1 else (c.likesCount - 1).coerceAtLeast(0)
                    c.copy(userLiked = userLiked, likesCount = likes)
                } else c
            }
            map + (postId to updated)
        }
    }

    // ==========================================
    // STORIES
    // ==========================================
    fun createStory(textOverlay: String, sticker: String? = null, pollQuestion: String? = null) {
        val user = _currentUser.value
        val newStory = Story(
            userId = user.id,
            userName = "Your Story",
            userAvatar = user.avatarUrl,
            textOverlay = textOverlay,
            sticker = sticker,
            pollQuestion = pollQuestion,
            createdAt = "Just now"
        )
        _stories.update { listOf(newStory) + it }
    }

    fun voteStoryPoll(storyId: String, isYes: Boolean) {
        _stories.update { list ->
            list.map { s ->
                if (s.id == storyId) {
                    if (isYes) s.copy(pollYesVotes = s.pollYesVotes + 1)
                    else s.copy(pollNoVotes = s.pollNoVotes + 1)
                } else s
            }
        }
    }

    // ==========================================
    // REELS
    // ==========================================
    fun createReel(caption: String, musicTitle: String) {
        val user = _currentUser.value
        val newReel = Reel(
            authorId = user.id,
            authorName = user.name,
            authorUsername = user.username,
            authorAvatar = user.avatarUrl,
            caption = caption,
            musicTitle = musicTitle.ifBlank { "Original Audio" },
            likesCount = 1,
            isLiked = true
        )
        _reels.update { listOf(newReel) + it }
    }

    fun toggleLikeReel(reelId: String) {
        _reels.update { list ->
            list.map { r ->
                if (r.id == reelId) {
                    val isLiked = !r.isLiked
                    val count = if (isLiked) r.likesCount + 1 else (r.likesCount - 1).coerceAtLeast(0)
                    r.copy(isLiked = isLiked, likesCount = count)
                } else r
            }
        }
    }

    fun toggleFollowReelAuthor(reelId: String) {
        _reels.update { list ->
            list.map { r ->
                if (r.id == reelId) r.copy(isFollowing = !r.isFollowing) else r
            }
        }
    }

    // ==========================================
    // WATCH
    // ==========================================
    fun toggleSubscribeChannel(videoId: String) {
        _watchVideos.update { list ->
            list.map { v ->
                if (v.id == videoId) v.copy(isSubscribed = !v.isSubscribed) else v
            }
        }
    }

    fun toggleWatchLater(videoId: String) {
        _watchVideos.update { list ->
            list.map { v ->
                if (v.id == videoId) v.copy(isSavedLater = !v.isSavedLater) else v
            }
        }
    }

    // ==========================================
    // MESSENGER & CHAT
    // ==========================================
    fun sendMessage(conversationId: String, text: String, mediaType: MessageType = MessageType.TEXT, voiceDurationSec: Int = 0) {
        val user = _currentUser.value
        val newMsg = Message(
            conversationId = conversationId,
            senderId = user.id,
            senderName = user.name,
            senderAvatar = user.avatarUrl,
            text = text,
            mediaType = mediaType,
            voiceDurationSec = voiceDurationSec,
            timestamp = "Just now"
        )
        _messages.update { map ->
            val list = map[conversationId] ?: emptyList()
            map + (conversationId to (list + newMsg))
        }
        _conversations.update { convos ->
            convos.map { c ->
                if (c.id == conversationId) {
                    c.copy(lastMessageText = if (mediaType == MessageType.VOICE) "🎤 Voice message ($voiceDurationSec s)" else text, lastMessageTime = "Just now")
                } else c
            }
        }

        scope.launch {
            dao?.insertMessage(
                MessageEntity(
                    id = newMsg.id,
                    conversationId = conversationId,
                    senderId = user.id,
                    senderName = user.name,
                    text = text,
                    mediaType = mediaType.name,
                    timestamp = newMsg.timestamp
                )
            )
        }
    }

    fun reactToMessage(conversationId: String, messageId: String, emoji: String) {
        _messages.update { map ->
            val list = map[conversationId] ?: emptyList()
            val updated = list.map { m ->
                if (m.id == messageId) m.copy(reaction = if (m.reaction == emoji) null else emoji) else m
            }
            map + (conversationId to updated)
        }
    }

    fun deleteMessage(conversationId: String, messageId: String) {
        _messages.update { map ->
            val list = map[conversationId] ?: emptyList()
            map + (conversationId to list.filterNot { it.id == messageId })
        }
    }

    // ==========================================
    // GROUPS & PAGES & EVENTS
    // ==========================================
    fun toggleJoinGroup(groupId: String) {
        _groups.update { list ->
            list.map { g ->
                if (g.id == groupId) {
                    val isMember = !g.isMember
                    val count = if (isMember) g.memberCount + 1 else (g.memberCount - 1).coerceAtLeast(1)
                    g.copy(isMember = isMember, memberCount = count)
                } else g
            }
        }
    }

    fun createGroup(name: String, description: String, isPrivate: Boolean) {
        val newGroup = Group(
            name = name,
            description = description,
            isPrivate = isPrivate,
            memberCount = 1,
            isMember = true,
            isAdmin = true
        )
        _groups.update { listOf(newGroup) + it }
    }

    fun toggleFollowPage(pageId: String) {
        _pages.update { list ->
            list.map { p ->
                if (p.id == pageId) {
                    val isFollowing = !p.isFollowing
                    val count = if (isFollowing) p.followersCount + 1 else (p.followersCount - 1).coerceAtLeast(0)
                    p.copy(isFollowing = isFollowing, followersCount = count)
                } else p
            }
        }
    }

    fun createPage(name: String, category: String, bio: String) {
        val newPage = Page(
            name = name,
            category = category,
            bio = bio,
            followersCount = 1,
            isFollowing = true,
            isVerified = false
        )
        _pages.update { listOf(newPage) + it }
    }

    fun rsvpEvent(eventId: String, status: EventRsvp) {
        _events.update { list ->
            list.map { e ->
                if (e.id == eventId) {
                    val prevStatus = e.userStatus
                    var going = e.goingCount
                    var interested = e.interestedCount

                    if (prevStatus == EventRsvp.GOING) going--
                    if (prevStatus == EventRsvp.INTERESTED) interested--

                    if (status == EventRsvp.GOING) going++
                    if (status == EventRsvp.INTERESTED) interested++

                    e.copy(userStatus = status, goingCount = going.coerceAtLeast(0), interestedCount = interested.coerceAtLeast(0))
                } else e
            }
        }
    }

    fun createEvent(title: String, description: String, dateStr: String, timeStr: String, location: String, isOnline: Boolean) {
        val newEvent = EventItem(
            title = title,
            description = description,
            dateStr = dateStr,
            timeStr = timeStr,
            location = location,
            isOnline = isOnline,
            userStatus = EventRsvp.GOING,
            goingCount = 1
        )
        _events.update { listOf(newEvent) + it }
    }

    // ==========================================
    // MARKETPLACE
    // ==========================================
    fun createMarketplaceItem(title: String, price: Double, category: String, condition: ItemCondition, location: String, description: String) {
        val user = _currentUser.value
        val newItem = MarketplaceItem(
            title = title,
            price = price,
            category = category,
            condition = condition,
            location = location,
            description = description,
            sellerId = user.id,
            sellerName = user.name,
            sellerAvatar = user.avatarUrl
        )
        _marketplaceItems.update { listOf(newItem) + it }

        scope.launch {
            dao?.insertMarketplaceItem(
                MarketplaceEntity(
                    id = newItem.id,
                    title = newItem.title,
                    price = newItem.price,
                    category = newItem.category,
                    location = newItem.location,
                    description = newItem.description,
                    sellerName = newItem.sellerName
                )
            )
        }
    }

    fun toggleSaveMarketplaceItem(itemId: String) {
        _marketplaceItems.update { list ->
            list.map { it.copy(isSaved = if (it.id == itemId) !it.isSaved else it.isSaved) }
        }
    }

    // ==========================================
    // FRIENDS & SUGGESTIONS
    // ==========================================
    fun acceptFriendRequest(userId: String) {
        _currentUser.update { u ->
            u.copy(
                friendIds = (u.friendIds + userId).distinct(),
                friendsCount = u.friendsCount + 1,
                pendingFriendRequestIds = u.pendingFriendRequestIds - userId
            )
        }
        _notifications.update { list -> list.filterNot { it.targetId == userId } }
    }

    fun rejectFriendRequest(userId: String) {
        _currentUser.update { u ->
            u.copy(pendingFriendRequestIds = u.pendingFriendRequestIds - userId)
        }
        _notifications.update { list -> list.filterNot { it.targetId == userId } }
    }

    fun sendFriendRequest(userId: String) {
        _currentUser.update { u ->
            u.copy(sentFriendRequestIds = (u.sentFriendRequestIds + userId).distinct())
        }
    }

    // ==========================================
    // LIVE STREAM
    // ==========================================
    fun sendLiveComment(message: String) {
        val user = _currentUser.value
        val comment = LiveComment(senderName = user.name, senderAvatar = user.avatarUrl, message = message)
        _liveStream.update { it.copy(comments = it.comments + comment) }
    }

    fun sendLiveHeart() {
        _liveStream.update { it.copy(heartCount = it.heartCount + 1) }
    }

    fun sendLiveGift(gift: GiftItem): Boolean {
        val user = _currentUser.value
        if (user.coins >= gift.coinCost) {
            _currentUser.update { it.copy(coins = it.coins - gift.coinCost) }
            _liveStream.update { it.copy(giftsReceived = it.giftsReceived + 1) }
            sendLiveComment("Sent a gift: ${gift.emoji} ${gift.name}!")
            return true
        }
        return false
    }

    // ==========================================
    // ADS MANAGER
    // ==========================================
    fun createAdCampaign(name: String, dailyBudget: Double, targetAudience: String) {
        val newAd = AdCampaign(
            campaignName = name,
            dailyBudget = dailyBudget,
            targetAudience = targetAudience,
            status = AdStatus.ACTIVE
        )
        _ads.update { listOf(newAd) + it }
    }

    fun toggleAdCampaignStatus(adId: String) {
        _ads.update { list ->
            list.map { ad ->
                if (ad.id == adId) {
                    val nextStatus = if (ad.status == AdStatus.ACTIVE) AdStatus.PAUSED else AdStatus.ACTIVE
                    ad.copy(status = nextStatus)
                } else ad
            }
        }
    }

    // ==========================================
    // ADMIN PANEL & MODERATION
    // ==========================================
    fun reportContent(targetType: ReportTargetType, targetId: String, reason: String) {
        val newReport = ReportItem(
            targetType = targetType,
            targetId = targetId,
            targetSummary = "Reported $targetType ($targetId)",
            reason = reason,
            status = ReportStatus.PENDING
        )
        _reports.update { listOf(newReport) + it }
    }

    fun resolveReport(reportId: String, action: ReportStatus) {
        _reports.update { list ->
            list.map { r -> if (r.id == reportId) r.copy(status = action) else r }
        }
    }

    fun toggleReaction(postId: String, reactionType: ReactionType) = reactToPost(postId, reactionType)
    fun votePoll(postId: String, optionId: String) = votePollOption(postId, optionId)
    fun toggleLikeComment(postId: String, commentId: String) = likeComment(postId, commentId)
    fun toggleFollowCreator(reelId: String) = toggleFollowReelAuthor(reelId)
    fun toggleCreatorMode() { _currentUser.update { it.copy(isCreator = !it.isCreator) } }
    fun markNotificationRead(id: String) { _notifications.update { list -> list.map { if (it.id == id) it.copy(isRead = true) else it } } }
    fun dismissReport(reportId: String) = resolveReport(reportId, ReportStatus.DISMISSED)
    fun reportItem(targetType: ReportTargetType, targetId: String, summary: String, reason: String) {
        val newReport = ReportItem(
            targetType = targetType,
            targetId = targetId,
            targetSummary = summary,
            reason = reason,
            status = ReportStatus.PENDING
        )
        _reports.update { listOf(newReport) + it }
    }

    // ==========================================
    // NOTIFICATIONS
    // ==========================================
    fun markAllNotificationsRead() {
        _notifications.update { list -> list.map { it.copy(isRead = true) } }
    }
}
