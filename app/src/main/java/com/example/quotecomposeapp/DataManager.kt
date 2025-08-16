package com.example.quotecomposeapp

import android.content.Context
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import com.example.quotecomposeapp.models.Quote
import com.google.gson.Gson


object DataManager {
    var currentQuote :Quote?=null
    var isdataLoaded = mutableStateOf(false)
    var currentPage = mutableStateOf(Pages.LISTING)
    var data = emptyArray<Quote>()
    fun loadAssetsFromFile(context: Context) {
        val inputStream = context.assets.open("quotes.json")
        val size: Int = inputStream.available()
        val buffer = ByteArray(size)
        inputStream.read(buffer)
        inputStream.close()
        val json = String(buffer, Charsets.UTF_8)
        val gson = Gson()
        data = gson.fromJson(json, Array<Quote>::class.java)
        isdataLoaded.value = true
    }

    fun switchPages(quote:Quote?) {
        if (currentPage.value == Pages.LISTING) {
            currentQuote=quote
            currentPage.value = Pages.DETAIL
        } else {
            currentPage.value = Pages.LISTING
        }
    }
    /*

     loadAssetsFromFfle(context: Context)(
     val inputStream = conn.assets.open(fileName "quotes.json")




     val size: Int - inputStream.available()
     val buffer = ByteArray(size)
     inputStream.read(buffer)
     inputStream.close()
     val json = String(buffer, Charsets.UTF_8)
     val gson = Gson()
     data = gson.fromJson(json, Array<Quote>: :class.java)*/
}