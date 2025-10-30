package com.ihsan.ihsansurya_mandiri.adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.ihsan.ihsansurya_mandiri.DetailActivity
import com.ihsan.ihsansurya_mandiri.databinding.ItemHeadlineSliderBinding
import com.ihsan.ihsansurya_mandiri.model.Article

class HeadlineSliderAdapter(private val articles: List<Article>) :
    RecyclerView.Adapter<HeadlineSliderAdapter.HeadlineViewHolder>() {

    inner class HeadlineViewHolder(val binding: ItemHeadlineSliderBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HeadlineViewHolder {
        val binding = ItemHeadlineSliderBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return HeadlineViewHolder(binding)
    }

    override fun getItemCount() = articles.size

    override fun onBindViewHolder(holder: HeadlineViewHolder, position: Int) {
        val article = articles[position]
        holder.binding.apply {
            tvHeadlineTitle.text = article.title
            tvHeadlineSource.text = article.source.name

            Glide.with(holder.itemView.context)
                .load(article.urlToImage)
                .into(imgHeadline)

            // Klik listener
            root.setOnClickListener {
                val intent = Intent(holder.itemView.context, DetailActivity::class.java)
                intent.putExtra("EXTRA_ARTICLE", article)
                holder.itemView.context.startActivity(intent)
            }
        }
    }
}