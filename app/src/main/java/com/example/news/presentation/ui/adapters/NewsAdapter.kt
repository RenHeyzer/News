package com.example.news.presentation.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.paging.PagingDataAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.news.base.BaseDiffUtilCallback
import com.example.news.common.extensions.dateFormatter
import com.example.news.common.extensions.loadImage
import com.example.news.databinding.ItemEverythingBinding
import com.example.news.databinding.ItemLoadingBinding
import com.example.news.domain.models.Everything

class NewsAdapter :
    PagingDataAdapter<Everything, NewsAdapter.NewsViewHolder>(
        BaseDiffUtilCallback()
    ) {

    class NewsViewHolder(
        private val itemBinding: ItemEverythingBinding
    ) :
        RecyclerView.ViewHolder(itemBinding.root) {
        fun onBind(article: Everything) {
            itemBinding.apply {
                if (article.equals("null")) {
                    itemImage.loadImage(null)
                    published.isVisible = false
                    name.isVisible = false
                    author.isVisible = false
                    itemTitle.isVisible = false
                    itemDescription.isVisible = false
                } else {
                    itemImage.loadImage(article.urlToImage)
                    published.text = dateFormatter(article.publishedAt)
                    name.text = article.source?.name
                    author.text = article.author
                    itemTitle.text = article.title
                    itemDescription.text = article.description
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NewsViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ItemEverythingBinding.inflate(inflater, parent, false)
        return NewsViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NewsViewHolder, position: Int) {
        getItem(position)?.let { holder.onBind(it) }
    }
}
