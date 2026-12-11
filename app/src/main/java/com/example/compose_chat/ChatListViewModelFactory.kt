package com.example.compose_chat

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider


class ChatListViewModelFactory (
    private val repository: ChatRepository,
    private val myDeviceId:String): ViewModelProvider.Factory{
        @Suppress("UNCHECKED_CAST")
        override fun <T: ViewModel> create(modelClass:Class<T>):T =
            ChatListViewModel(repository,myDeviceId) as T
    }