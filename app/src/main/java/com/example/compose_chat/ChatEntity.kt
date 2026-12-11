package com.example.compose_chat

import androidx.room.*

@Entity(tableName = "chats")
data class  ChatEntity(
    @PrimaryKey
    val id: String,
    val peerName: String,
    val peerAvatarUrl: String?=null
)
@Entity(
    tableName = "messages",
    foreignKeys =[ForeignKey(
        entity = ChatEntity::class,
        parentColumns = ["id"],
        childColumns = ["chatId"],
        onDelete = ForeignKey.CASCADE
    )],
    indices=[Index("chatId")]
)
data class MessageEntity(
    @PrimaryKey
    val id: String,
    val chatId: String,
    val senderId: String,
    val text: String,
    val timestamp: Long,
    val status: MessageStatus
)
enum class MessageStatus{
    PENDING,
    SENT,
    DELIVERED,
    READ
}
data class ChatWithPreview(
    val id: String,
    val peerName: String,
    val peerAvatarUrl: String?,
    val lastMessageText: String?,
    val lastMessageTimestamp:Long?,
    val unreadCount:Int
)
@Entity(tableName = "pending_outbox")
data class PendingOutboxEntity(
    @PrimaryKey
    val messageId: String,
    val createdAt: Long
)