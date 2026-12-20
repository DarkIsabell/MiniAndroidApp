package com.example.miniandroidapp.utils

import androidx.recyclerview.widget.DiffUtil

class DiffUtilCallback<T : Any> (
    private val itemId: (T) -> Any,
    private val areSameContent: (T, T) -> Boolean = { old, new ->
        old == new
    }
) : DiffUtil.ItemCallback<T>() {
    override fun areItemsTheSame(oldItem: T, newItem: T): Boolean =
        itemId(oldItem) == itemId(newItem)

    override fun areContentsTheSame(oldItem: T, newItem: T): Boolean =
        areSameContent(oldItem, newItem)
}