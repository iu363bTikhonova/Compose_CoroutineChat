package com.example.compose_chat

import androidx.room.*


@Database(
    entities = [
        ChatEntity::class,
        MessageEntity::class,
        PendingOutboxEntity::class
    ], version = 1, exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun messageDao(): MessageDao
    abstract fun chatDao(): ChatDao
    abstract fun pendingOutboxDao(): PendingOutboxDao

}