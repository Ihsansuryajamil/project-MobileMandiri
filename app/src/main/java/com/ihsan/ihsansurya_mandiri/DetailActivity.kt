package com.ihsan.ihsansurya_mandiri

import android.os.Build
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.ihsan.ihsansurya_mandiri.databinding.ActivityDetailBinding
import com.ihsan.ihsansurya_mandiri.model.Article

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Ambil data Artikel yang dikirim
        val article = if (Build.VERSION.SDK_INT >= 33) {
            intent.getParcelableExtra("EXTRA_ARTICLE", Article::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra<Article>("EXTRA_ARTICLE")
        }

        if (article != null) {
            setupView(article)
        }

        // Fungsi tombol kembali
        binding.btnBack.setOnClickListener {
            finish()
        }
    }

    private fun setupView(article: Article) {
        binding.apply {
            // Tampilkan data ke komponen layout
            tvDetailTitle.text = article.title
            tvDetailSource.text = "${article.source.name} • ${article.publishedAt}" // Format tanggal bisa diperbaiki nanti
            tvDetailContent.text = article.content ?: article.description ?: "Tidak ada konten tersedia."

            // Muat gambar
            Glide.with(this@DetailActivity)
                .load(article.urlToImage)
                .into(imgDetail)
        }
    }
}