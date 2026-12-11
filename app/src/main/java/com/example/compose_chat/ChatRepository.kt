package com.example.compose_chat

import kotlinx.coroutines.flow.Flow
import androidx.room.*
import com.example.compose_chat.*


class ChatRepository(private val db: AppDatabase) {
    private val messageDao=db.messageDao()
    private val chatDao=db.chatDao()
    private val pendingOutboxDao=db.pendingOutboxDao()

    fun chatListFlow(myDeviceId: String): Flow<List<ChatWithPreview>> =
        chatDao.chatsWithPreview(myDeviceId)

    fun messagesFlow(chatId: String): Flow<List<MessageEntity>> =
        messageDao.messagesByChat(chatId)

    fun pendingMessagesFlow():Flow<List<PendingOutboxEntity>> =
        pendingOutboxDao.allPending()



    suspend fun saveMessage(
        messageId:String,
        chatId: String,
        myDeviceId: String,
        text:String
    ){
        val now= System.currentTimeMillis()
        db.withTransaction {
            messageDao.upsert(
                MessageEntity(
                    id=messageId,
                    chatId=chatId,
                    senderId = myDeviceId,
                    text=text,
                    timestamp = now,
                    status = MessageStatus.PENDING

                )
            )
            pendingOutboxDao.insert(
                PendingOutboxEntity(
                    messageId=messageId,
                    createdAt=now
                )
            )
        }
    }
    suspend fun confirmDelivery(messageId:String){
        db.withTransaction {
            messageDao.updateStatus(messageId, MessageStatus.SENT)
            pendingOutboxDao.deleteByMessageId(messageId)
        }
    }
    suspend fun addTestData(){
        chatDao.upsertSafe(ChatEntity(id="1", peerName = "Alice"))
        chatDao.upsertSafe(ChatEntity(id="2", peerName = "Bob"))

        messageDao.upsert(
            MessageEntity(
                id="m1", chatId = "1", senderId = "other", text = "hi", timestamp = System.currentTimeMillis(), status = MessageStatus.READ
            )
        )
        messageDao.upsert(
            MessageEntity(
                id="m2", chatId = "2", senderId = "other", text = "how are you?", timestamp = System.currentTimeMillis()-60_000, status = MessageStatus.DELIVERED
            )
        )
    }

}