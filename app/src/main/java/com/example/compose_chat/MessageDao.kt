package com.example.compose_chat

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface MessageDao {
    @Query("SELECT *FROM messages WHERE chatId=:chatId ORDER BY timestamp ASC ")
    fun messagesByChat(chatId: String): Flow<List<MessageEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(message: MessageEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(messages: List<MessageEntity>)

    @Query("UPDATE messages SET status=:status WHERE id=:messageId")
    suspend fun updateStatus(messageId:String,status: MessageStatus)

    @Query("SELECT * FROM messages WHERE id=:messageId")
    suspend fun getById(messageId: String): MessageEntity?
}