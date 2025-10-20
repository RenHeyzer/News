package com.example.news.presentation.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.news.base.BaseDiffUtilCallback
import com.example.news.databinding.ItemSourcesBinding
import com.example.news.domain.models.Sources

class SourcesAdapter :
    ListAdapter<Sources, RecyclerView.ViewHolder>(
        BaseDiffUtilCallback<Sources>()
    ) {

    class SourcesViewHolder(
        private val itemBinding: ItemSourcesBinding,
    ) :
        RecyclerView.ViewHolder(itemBinding.root) {
        fun onBind(item: Sources) {
            itemBinding.apply {
                itemName.text = item.name
                itemDescription.text = item.description
                itemCountry.text = item.country
                itemCategory.text = item.category
                itemLanguage.text = item.language
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ItemSourcesBinding.inflate(inflater, parent, false)
        return SourcesViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val viewHolder: SourcesViewHolder = holder as SourcesViewHolder
        viewHolder.onBind(getItem(position))
    }
}