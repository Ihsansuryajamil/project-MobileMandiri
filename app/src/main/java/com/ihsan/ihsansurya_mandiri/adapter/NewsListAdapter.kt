package com.ihsan.ihsansurya_mandiri.adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.ihsan.ihsansurya_mandiri.DetailActivity
import com.ihsan.ihsansurya_mandiri.databinding.ItemListBeritaBinding
import com.ihsan.ihsansurya_mandiri.model.Article
import com.bumptech.glide.load.resource.bitmap.RoundedCorners

class NewsListAdapter(private val articles: List<Article>) :
    RecyclerView.Adapter<NewsListAdapter.NewsViewHolder>() {

    inner class NewsViewHolder(val binding: ItemListBeritaBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NewsViewHolder {
        val binding = ItemListBeritaBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return NewsViewHolder(binding)
    }

    override fun getItemCount() = articles.size

    override fun onBindViewHolder(holder: NewsViewHolder, position: Int) {
        val article = articles[position]
        holder.binding.apply {
            tvListTitle.text = article.title
            tvListAuthor.text = article.author ?: article.source.name

            Glide.with(holder.itemView.context)
                .load(article.urlToImage)
                .centerCrop() // Pastikan gambar mengisi ImageView
                .transform(RoundedCorners(24)) // 24 adalah radius (dalam piksel)
                .into(imgList)

            // Klik listener
            root.setOnClickListener {
                val intent = Intent(holder.itemView.context, DetailActivity::class.java)
                intent.putExtra("EXTRA_ARTICLE", article) // Kirim data artikel
                holder.itemView.context.startActivity(intent)
            }
        }
    }
}