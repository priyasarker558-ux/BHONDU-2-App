package com.example.data.model

import java.util.UUID

enum class ReactionType(val label: String, val emoji: String) {
    NONE("Like", "👍"),
    LIKE("Like", "👍"),
    LOVE("Love", "❤️"),
    HAHA("Haha", "😂"),
    WOW("Wow", "😮"),
    SAD("Sad", "😢"),
    ANGRY("Angry", "😡")
}

enum class PostAudience(val label: String) {
    PUBLIC("Public"),
    FRIENDS("Friends"),
    ONLY_ME("Only Me")
}

enum class PostType {
    TEXT,
    PHOTO,
    MULTI_PHOTO,
    VIDEO,
    POLL,
    LOCATION,
    FEELING,
    LINK
}

data class PollOption(
    val id: String = UUID.randomUUID().toString(),
    val text: String,
    val votes: Int = 0,
    val voterIds: List<String> = emptyList()
)

data class User(
    val id: String,
    val name: String,
    val username: String,
    val email: String,
    val phone: String = "",
    val bio: String = "",
    val intro: String = "",
    val location: String = "",
    val website: String = "",
    val avatarUrl: String = "",
    val coverUrl: String = "",
    val isVerified: Boolean = false,
    val isCreator: Boolean = false,
    val is2FAEnabled: Boolean = false,
    val followersCount: Int = 0,
    val followingCount: Int = 0,
    val friendsCount: Int = 0,
    val postsCount: Int = 0,
    val coins: Int = 500,
    val earnings: Double = 0.0,
    val isOnline: Boolean = true,
    val lastSeen: String = "Just now",
    val closeFriendIds: List<String> = emptyList(),
    val blockedUserIds: List<String> = emptyList(),
    val friendIds: List<String> = emptyList(),
    val pendingFriendRequestIds: List<String> = emptyList(),
    val sentFriendRequestIds: List<String> = emptyList(),
    val savedPostIds: List<String> = emptyList(),
    val savedReelIds: List<String> = emptyList(),
    val savedMarketplaceIds: List<String> = emptyList()
)

data class Post(
    val id: String = UUID.randomUUID().toString(),
    val authorId: String,
    val authorName: String,
    val authorUsername: String,
    val authorAvatar: String,
    val isAuthorVerified: Boolean = false,
    val type: PostType = PostType.TEXT,
    val content: String,
    val mediaUrls: List<String> = emptyList(),
    val pollOptions: List<PollOption> = emptyList(),
    val locationName: String? = null,
    val feelingActivity: String? = null,
    val linkUrl: String? = null,
    val hashtags: List<String> = emptyList(),
    val reactions: Map<ReactionType, Int> = mapOf(ReactionType.LIKE to 0, ReactionType.LOVE to 0),
    val userReaction: ReactionType = ReactionType.NONE,
    val commentCount: Int = 0,
    val shareCount: Int = 0,
    val isSaved: Boolean = false,
    val isHidden: Boolean = false,
    val createdAt: String = "Just now",
    val audience: PostAudience = PostAudience.PUBLIC,
    val groupId: String? = null,
    val groupName: String? = null,
    val pageId: String? = null,
    val pageName: String? = null
)

data class Comment(
    val id: String = UUID.randomUUID().toString(),
    val postId: String,
    val parentCommentId: String? = null,
    val authorId: String,
    val authorName: String,
    val authorAvatar: String,
    val text: String,
    val imageUrl: String? = null,
    val gifUrl: String? = null,
    val likesCount: Int = 0,
    val userLiked: Boolean = false,
    val replies: List<Comment> = emptyList(),
    val createdAt: String = "Just now"
)

enum class StoryType {
    PHOTO,
    VIDEO,
    TEXT
}

data class Story(
    val id: String = UUID.randomUUID().toString(),
    val userId: String,
    val userName: String,
    val userAvatar: String,
    val type: StoryType = StoryType.PHOTO,
    val mediaUrl: String = "",
    val textOverlay: String? = null,
    val sticker: String? = null,
    val musicTrack: String? = null,
    val pollQuestion: String? = null,
    val pollYesVotes: Int = 0,
    val pollNoVotes: Int = 0,
    val isCloseFriendsOnly: Boolean = false,
    val isHighlight: Boolean = false,
    val highlightTitle: String? = null,
    val viewersCount: Int = 12,
    val reactionsCount: Int = 5,
    val createdAt: String = "2h ago",
    val isViewed: Boolean = false
)

data class Reel(
    val id: String = UUID.randomUUID().toString(),
    val authorId: String,
    val authorName: String,
    val authorUsername: String,
    val authorAvatar: String,
    val videoGradientColors: List<Long> = listOf(0xFF0F172A, 0xFF1E1B4B),
    val caption: String,
    val musicTitle: String = "BHONDU Trending Vibes 🎵",
    val hashtags: List<String> = emptyList(),
    val likesCount: Int = 128,
    val commentsCount: Int = 24,
    val sharesCount: Int = 15,
    val viewsCount: Int = 1420,
    val isLiked: Boolean = false,
    val isSaved: Boolean = false,
    val isFollowing: Boolean = false
)

enum class VideoCategory(val title: String) {
    ALL("All"),
    TRENDING("Trending"),
    TECH("Tech & AI"),
    MUSIC("Music"),
    GAMING("Gaming"),
    ENTERTAINMENT("Entertainment"),
    NEWS("News"),
    SPORTS("Sports")
}

data class WatchVideo(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val description: String,
    val channelId: String,
    val channelName: String,
    val channelAvatar: String,
    val isVerified: Boolean = false,
    val durationStr: String = "12:45",
    val gradientColors: List<Long> = listOf(0xFF1E293B, 0xFF0F172A),
    val viewsCount: Int = 5420,
    val likesCount: Int = 312,
    val category: VideoCategory = VideoCategory.TECH,
    val createdAt: String = "3 days ago",
    val isSubscribed: Boolean = false,
    val isSavedLater: Boolean = false
)

enum class MessageType {
    TEXT,
    IMAGE,
    VOICE,
    FILE,
    GIF
}

data class Message(
    val id: String = UUID.randomUUID().toString(),
    val conversationId: String,
    val senderId: String,
    val senderName: String,
    val senderAvatar: String,
    val text: String = "",
    val mediaUrl: String? = null,
    val mediaType: MessageType = MessageType.TEXT,
    val voiceDurationSec: Int = 0,
    val replyToMessageText: String? = null,
    val reaction: String? = null,
    val isRead: Boolean = true,
    val timestamp: String = "10:45 AM",
    val isEncrypted: Boolean = true
)

data class Conversation(
    val id: String = UUID.randomUUID().toString(),
    val isGroup: Boolean = false,
    val title: String,
    val avatarUrl: String,
    val participantIds: List<String>,
    val lastMessageText: String,
    val lastMessageTime: String,
    val unreadCount: Int = 0,
    val isOnline: Boolean = false,
    val isMuted: Boolean = false,
    val isPinned: Boolean = false,
    val isTyping: Boolean = false
)

data class Group(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val description: String,
    val avatarUrl: String = "",
    val coverGradient: List<Long> = listOf(0xFF0284C7, 0xFF0369A1),
    val isPrivate: Boolean = false,
    val memberCount: Int = 240,
    val adminIds: List<String> = emptyList(),
    val rules: List<String> = listOf("Be respectful", "No spam or hate speech", "Stay on topic"),
    val isMember: Boolean = true,
    val isAdmin: Boolean = false,
    val pendingApprovalCount: Int = 0
)

data class Page(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val category: String,
    val bio: String,
    val avatarUrl: String = "",
    val coverGradient: List<Long> = listOf(0xFF7C3AED, 0xFF4C1D95),
    val followersCount: Int = 1200,
    val isVerified: Boolean = true,
    val isFollowing: Boolean = false,
    val adminIds: List<String> = emptyList()
)

enum class EventRsvp {
    NONE,
    INTERESTED,
    GOING
}

data class EventItem(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val description: String,
    val dateStr: String,
    val timeStr: String,
    val location: String,
    val isOnline: Boolean = false,
    val interestedCount: Int = 45,
    val goingCount: Int = 88,
    val userStatus: EventRsvp = EventRsvp.NONE,
    val creatorName: String = "BHONDU Tech Community",
    val coverGradient: List<Long> = listOf(0xFFEA580C, 0xFFC2410C)
)

enum class ItemCondition(val label: String) {
    NEW("New (Sealed)"),
    LIKE_NEW("Used - Like New"),
    GOOD("Used - Good"),
    FAIR("Used - Fair")
}

data class MarketplaceItem(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val price: Double,
    val currency: String = "$",
    val category: String,
    val condition: ItemCondition = ItemCondition.LIKE_NEW,
    val location: String = "New York, NY",
    val description: String,
    val sellerId: String,
    val sellerName: String,
    val sellerAvatar: String,
    val gradientColors: List<Long> = listOf(0xFF0D9488, 0xFF115E59),
    val isSaved: Boolean = false,
    val isSold: Boolean = false,
    val createdAt: String = "1 day ago"
)

enum class NotificationType {
    LIKE,
    LOVE,
    COMMENT,
    FRIEND_REQUEST,
    FRIEND_ACCEPT,
    FOLLOW,
    MESSAGE,
    EVENT,
    MARKETPLACE,
    MONETIZATION,
    SYSTEM
}

data class AppNotification(
    val id: String = UUID.randomUUID().toString(),
    val type: NotificationType,
    val title: String,
    val body: String,
    val avatarUrl: String = "",
    val timeStr: String = "5m ago",
    val isRead: Boolean = false,
    val targetId: String? = null
)

data class LiveComment(
    val id: String = UUID.randomUUID().toString(),
    val senderName: String,
    val senderAvatar: String,
    val message: String
)

data class LiveStreamState(
    val id: String = UUID.randomUUID().toString(),
    val hostId: String = "user_creator",
    val hostName: String = "Ayesha Rahman",
    val hostAvatar: String = "",
    val title: String = "Live Q&A: Next-Gen Social Networking on BHONDU! ✨",
    val viewerCount: Int = 1420,
    val isLive: Boolean = true,
    val comments: List<LiveComment> = emptyList(),
    val heartCount: Int = 450,
    val giftsReceived: Int = 38
)

data class GiftItem(
    val id: String,
    val name: String,
    val emoji: String,
    val coinCost: Int
)

data class CreatorAnalytics(
    val totalFollowers: Int = 14200,
    val reachMonthly: Int = 98400,
    val totalViews: Int = 240500,
    val engagementRate: Double = 8.4,
    val watchTimeHours: Double = 1240.5,
    val estimatedEarnings: Double = 428.50,
    val coinsBalance: Int = 3200,
    val fanSubscribers: Int = 64,
    val isMonetizationApproved: Boolean = true
)

enum class AdStatus {
    ACTIVE,
    PAUSED,
    PENDING_APPROVAL,
    COMPLETED
}

data class AdCampaign(
    val id: String = UUID.randomUUID().toString(),
    val campaignName: String,
    val status: AdStatus = AdStatus.ACTIVE,
    val dailyBudget: Double = 25.0,
    val totalSpent: Double = 142.50,
    val targetAudience: String = "Tech Enthusiasts (Age 18-35)",
    val location: String = "Global",
    val impressions: Int = 18450,
    val clicks: Int = 920,
    val ctr: Double = 4.98
)

enum class ReportTargetType {
    POST,
    USER,
    COMMENT,
    REEL,
    GROUP,
    PAGE,
    MARKETPLACE,
    MESSAGE
}

enum class ReportStatus {
    PENDING,
    RESOLVED,
    DISMISSED
}

data class ReportItem(
    val id: String = UUID.randomUUID().toString(),
    val targetType: ReportTargetType,
    val targetId: String,
    val targetSummary: String,
    val reason: String,
    val reportedBy: String = "Anonymous Member",
    val status: ReportStatus = ReportStatus.PENDING,
    val timestamp: String = "10m ago"
)

enum class AppLanguage(val code: String, val displayName: String, val nativeName: String) {
    ENGLISH("en", "English", "English"),
    BENGALI("bn", "Bengali", "বাংলা")
}

enum class ThemeMode(val label: String) {
    SYSTEM("System Default"),
    DARK("Dark Mode"),
    LIGHT("Light Mode")
}

data class UserSession(
    val id: String = UUID.randomUUID().toString(),
    val deviceName: String,
    val location: String,
    val lastActive: String,
    val isCurrent: Boolean = false
)
