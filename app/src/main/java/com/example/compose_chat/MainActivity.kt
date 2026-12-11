package com.example.compose_chat

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.room.*
import com.example.compose_chat.ui.theme.*

class MainActivity : ComponentActivity() {


    private  val viewModel: ChatListViewModel by viewModels(
        null, factoryProducer = {
            val db= Room.databaseBuilder(
                applicationContext,
                AppDatabase::class.java,
                "flowchat.db"
            ).build()
            val repository= ChatRepository(db)
            ChatListViewModelFactory(repository,"demo-device")
        }
    )

    override fun onCreate(savedInstanceState: Bundle?){
        super.onCreate(savedInstanceState)
        setContent {
            ChatListScreen(viewModel)
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Compose_chatTheme {
        Greeting("Android")
    }
}
