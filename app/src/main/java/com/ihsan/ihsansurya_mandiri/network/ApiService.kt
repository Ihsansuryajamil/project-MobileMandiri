package com.ihsan.ihsansurya_mandiri.network

import com.ihsan.ihsansurya_mandiri.model.NewsResponse
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    // Ini adalah 'endpoint' dari URL-mu
    // https://newsapi.org/v2/top-headlines
    @GET("v2/top-headlines")
    fun getTopHeadlines(
        // Ini adalah parameter kueri
        @Query("country") country: String,
        @Query("category") category: String,
        @Query("apiKey") apiKey: String
    ): Call<NewsResponse> // Tipe data kembaliannya adalah NewsResponse
}