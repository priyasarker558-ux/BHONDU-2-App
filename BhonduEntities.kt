package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "posts")
data class PostEntity(
    @PrimaryKey val id: String,
    val authorId: String,
    val authorName: String,
    val authorUsername: String,
    val content: String,
    val postType: String,
    val createdAt: String,
    val likesCount: Int = 0,
    val commentsCount: Int = 0,
    val sharesCount: Int = 0,
    val isSaved: Boolean = false,
    val userReaction: String = "NONE"
)

@Entity(tableName = "messages")
data class MessageEntity(
    @PrimaryKey val id: String,
    val conversationId: String,
    val senderId: String,
    val senderName: String,
    val text: String,
    val mediaType: String,
    val timestamp: String,
    val isRead: Boolean = true
)

@Entity(tableName = "notifications")
data class NotificationEntity(
    @PrimaryKey val id: String,
    val type: String,
    val title: String,
    val body: String,
    val timeStr: String,
    val isRead: Boolean = false
)

@Entity(tableName = "marketplace_items")
data class MarketplaceEntity(
    @PrimaryKey val id: String,
    val title: String,
    val price: Double,
    val category: String,
    val location: String,
    val description: String,
    val sellerName: String,
    val isSaved: Boolean = false
)
