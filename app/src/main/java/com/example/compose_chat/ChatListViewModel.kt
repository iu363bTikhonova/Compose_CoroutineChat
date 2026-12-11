package com.example.compose_chat

import android.app.Application
import android.mtp.MtpDevice
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class ChatListViewModel (private val repository: ChatRepository,private val myDeviceId: String
): ViewModel(){
    val chats: Flow<List<ChatWithPreview>> =repository.chatListFlow(myDeviceId)
    init {
        viewModelScope.launch {
            repository.addTestData()
        }
    }




}