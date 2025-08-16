package com.example.quotecomposeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.quotecomposeapp.screens.MainListItem
import com.example.quotecomposeapp.screens.QuoteDetail
import com.example.quotecomposeapp.screens.QuoteListScreen
import com.example.quotecomposeapp.ui.theme.QuoteComposeAppTheme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        CoroutineScope(Dispatchers.IO).launch {
            delay(500)
            DataManager.loadAssetsFromFile(applicationContext)
        }
        setContent {
            App()
        }
    }
}

@Composable
fun App() {
    if (DataManager.isdataLoaded.value) {
//when values of current page changes Recomposition takes place
        // and only the component involved will re render
        if (DataManager.currentPage.value == Pages.LISTING) {
            QuoteListScreen(data = DataManager.data) {
                DataManager.switchPages(it)
                //event happens at the bottom (list Item CLick)
            // but action is taken at the top
            }
        } else {
            DataManager.currentQuote?.let { QuoteDetail(quote = it) }
        }


    } else {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxSize(1f)

        ) {
            Text(
                text = "Loading...",
                style = MaterialTheme.typography.headlineMedium
            )
        }
    }
}

enum class Pages {
    LISTING,
    DETAIL
}