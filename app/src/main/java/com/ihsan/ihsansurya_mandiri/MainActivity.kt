package com.ihsan.ihsansurya_mandiri

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.ihsan.ihsansurya_mandiri.adapter.HeadlineSliderAdapter
import com.ihsan.ihsansurya_mandiri.adapter.NewsListAdapter
import com.ihsan.ihsansurya_mandiri.databinding.ActivityMainBinding
import com.ihsan.ihsansurya_mandiri.model.Article
import com.ihsan.ihsansurya_mandiri.model.NewsResponse
import com.ihsan.ihsansurya_mandiri.network.ApiClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    // API Key kamu
    private val API_KEY = "01fadad5a1d24a4ea5b965b6c8e2fe2f"

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Atur RecyclerView untuk "Semua Berita"
        binding.rvAllNews.layoutManager = LinearLayoutManager(this)

        // Panggil fungsi untuk mengambil data
        fetchNewsData()
    }

    private fun fetchNewsData() {
        // Panggil API menggunakan Retrofit Client
        ApiClient.api.getTopHeadlines(
            country = "us",
            category = "business",
            apiKey = API_KEY
        ).enqueue(object : Callback<NewsResponse> {

            // Saat respons berhasil didapat
            override fun onResponse(call: Call<NewsResponse>, response: Response<NewsResponse>) {
                if (response.isSuccessful) {
                    val articles = response.body()?.articles
                    if (!articles.isNullOrEmpty()) {
                        setupAdapters(articles)
                    } else {
                        showError("Tidak ada berita ditemukan")
                    }
                } else {
                    showError("Gagal mengambil data: ${response.code()}")
                }
            }

            // Saat gagal terhubung ke API
            override fun onFailure(call: Call<NewsResponse>, t: Throwable) {
                showError("Gagal terhubung ke jaringan: ${t.message}")
                Log.e("MainActivity", "onFailure: ", t)
            }
        })
    }

    private fun setupAdapters(articles: List<Article>) {
        // Asumsikan 5 berita pertama untuk headline, sisanya untuk list
        // Kamu bisa ubah logika ini
        val headlineArticles = articles.take(5)
        val listArticles = articles.drop(5)

        // Setup Headline Slider (ViewPager2)
        val headlineAdapter = HeadlineSliderAdapter(headlineArticles)
        binding.viewPagerHeadline.adapter = headlineAdapter

        // Setup List Berita (RecyclerView)
        val listAdapter = NewsListAdapter(listArticles)
        binding.rvAllNews.adapter = listAdapter
    }

    private fun showError(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}