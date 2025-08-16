package com.example.quotecomposeapp.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.quotecomposeapp.DataManager
import com.example.quotecomposeapp.models.Quote


@Composable
    fun QuoteDetail(quote: Quote) {
BackHandler ()
{DataManager.switchPages(null)  }
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .fillMaxSize(1f)
                .background(
                    Brush.sweepGradient(
                        colors = listOf(
                            Color(0xFFffffff),
                            Color(0xFFE3E3E3)
                        )
                    )
                )
        ) {
            Card(
                elevation = CardDefaults.cardElevation(4.dp),
                modifier = Modifier.padding(32.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)

            ) {
                Column(
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier

                        .padding(16.dp, 24.dp)

                ) {
                    Image(

                        imageVector = Icons.Filled.MoreVert,
                        contentDescription = "quote",
                        modifier = Modifier.size(60.dp)


                    )
                }
                Text(
                    text = quote.text,
                    Modifier.padding(12.dp),
                    style = MaterialTheme.typography.headlineSmall


                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = quote.author, Modifier.padding(start = 10.dp, bottom = 12.dp), style = MaterialTheme.typography.titleLarge
                )

            }

        }
    }
