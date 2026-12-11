package com.example.compose_chat

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.*
import androidx.compose.foundation.lazy.items

@Composable
fun ChatListScreen(viewModel: ChatListViewModel) {
    val chats by viewModel.chats
        .collectAsState(initial = emptyList())
    LazyColumn {
        items(chats){
            chat-> ChatListItem(chat)
        }
    }
}
@Composable
fun ChatListItem(chat: ChatWithPreview){
    Text(
        text="${chat.peerName}: ${chat.lastMessageText ?: ""}",
        style = MaterialTheme.typography.titleLarge,
        modifier = Modifier.padding(16.dp)
    )
}