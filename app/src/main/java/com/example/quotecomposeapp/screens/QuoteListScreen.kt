package com.example.quotecomposeapp.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.quotecomposeapp.models.Quote


@Composable
fun QuoteListScreen (data:Array<Quote>,onClick:(quote:Quote)->Unit){
//screen/container on which my recylerview will be rendered
    Column {
        Text(text="QuotesApp",
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(8.dp,24.dp)
        )
        QuoteList (data=data,onClick)
    }

}