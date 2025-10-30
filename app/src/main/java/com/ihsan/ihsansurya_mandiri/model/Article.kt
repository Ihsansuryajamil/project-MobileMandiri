package com.ihsan.ihsansurya_mandiri.model

import com.google.gson.annotations.SerializedName

@kotlinx.parcelize.Parcelize
data class Article(
    @SerializedName("source")
    val source: Source,
    @SerializedName("author")
    val author: String?, // "author": "Rian Howlett"
    @SerializedName("title")
    val title: String, // "title": "Stock market today:..."
    @SerializedName("description")
    val description: String?, // "description": "Investors are looking..."
    @SerializedName("url")
    val url: String, // "url": "https://finance.yahoo.com/..."
    @SerializedName("urlToImage")
    val urlToImage: String?, // "urlToImage": "https://s.yimg.com/..."
    @SerializedName("publishedAt")
    val publishedAt: String, // "publishedAt": "2025-10-29T..."
    @SerializedName("content")
    val content: String? // "content": "Please note some..."
) : android.os.Parcelable