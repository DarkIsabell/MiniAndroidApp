package com.example.miniandroidapp.ui.home

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.miniandroidapp.R
import com.example.miniandroidapp.databinding.ItemHomeBinding
import com.example.miniandroidapp.domain.model.PostDomain
import com.example.miniandroidapp.utils.DiffUtilCallback
import com.example.miniandroidapp.utils.load

class PostAdapter : ListAdapter<PostDomain, PostAdapter.PostViewHolder>(
    DiffUtilCallback(itemId = { it.id })
) {
    private var onItemClickCallback: OnItemClickCallback? = null

    fun setOnItemClickCallback(onItemClickCallback: OnItemClickCallback) {
        this.onItemClickCallback = onItemClickCallback
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PostViewHolder {
        val binding = ItemHomeBinding.inflate(
            LayoutInflater.from(parent.context),
            parent, false
        )

        return PostViewHolder(binding, parent.context)
    }

    override fun onBindViewHolder(
        holder: PostViewHolder,
        position: Int
    ) {
        holder.bind(getItem(position))
    }

    inner class PostViewHolder(
        private val binding: ItemHomeBinding,
        private val context: Context,
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(data: PostDomain) = with(binding) {
            tvTitle.text = data.title
            tvDesc.text = data.desc
            ivLogo.load(data.image)

            if (data.isFavorite) {
                ivFavorite.setImageDrawable(
                    ContextCompat.getDrawable(
                        context,
                        R.drawable.ic_favorite
                    )
                )
            } else {
                ivFavorite.setImageDrawable(
                    ContextCompat.getDrawable(
                        context,
                        R.drawable.ic_non_favorite
                    )
                )
            }

            ivFavorite.setOnClickListener {
                val position = bindingAdapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    val currentItem = getItem(position)
                    onItemClickCallback?.onFavoriteClicked(currentItem)
                }
            }
        }
    }
}

interface OnItemClickCallback {
    fun onFavoriteClicked(data: PostDomain)
}
