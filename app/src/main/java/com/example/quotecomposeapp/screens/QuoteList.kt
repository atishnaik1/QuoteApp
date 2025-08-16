package com.example.quotecomposeapp.screens

import android.provider.ContactsContract.RawContacts.Data
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.quotecomposeapp.models.Quote


@Composable
fun QuoteList(data: Array<Quote>, onClick: (quote:Quote) -> Unit) {
//recyclerview or listview
    LazyColumn(content = {
        items(data) {
            MainListItem(quote = it,onClick)
        }
    })


}


