package com.aait.coreui.base

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import androidx.viewbinding.ViewBinding

abstract class BaseRecyclerAdapter<T, VB : ViewBinding>(
    diffCallback: DiffUtil.ItemCallback<T>
) : ListAdapter<T, BaseRecyclerAdapter<T, VB>.ViewHolder>(diffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = inflateBinding(LayoutInflater.from(parent.context), parent, viewType)
        return ViewHolder(binding, viewType)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = getItem(position)
        holder.bind(item)
    }

    fun removeItem(item: T) {
        val newList = currentList.toMutableList() // Create a mutable copy of the current list
        newList.remove(item) // Remove the specified item
        submitList(newList) // Submit the updated list asynchronously
    }

    fun removeItemByIndex(index: Int) {
        val newList = currentList.toMutableList() // Create a mutable copy of the current list
        newList.removeAt(index) // Remove the specified item
        submitList(newList) // Submit the updated list asynchronously
    }

    fun addAtFirst(item: T) {
        val newList = currentList.toMutableList()
        newList.add(0, item) // Add item at the beginning
        submitList(newList) // Asynchronous update
    }

    fun addAtFirst(items: List<T>) {
        val newList = currentList.toMutableList()
        newList.addAll(0, items) // Add multiple items at the beginning
        submitList(newList)
    }

    fun addAtLast(item: T) {
        val newList = currentList.toMutableList()
        newList.add(item) // Add item at the end
        submitList(newList) // Asynchronous update
    }

    fun addAtLast(items: List<T>, clear: Boolean = false) {
        val newList = currentList.toMutableList()
        if (clear) newList.clear() // if (clear = true) to be new list
        newList.addAll(items) // Add multiple items at the end
        submitList(newList)
    }

    fun updateItem(index: Int, newItem: T) {
        currentList[index] = newItem
        notifyItemChanged(index)
    }

    inner class ViewHolder(val binding: VB, val viewType: Int) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(item: T) {
            bindItem(binding, item, layoutPosition, viewType) // Call the abstract binding function
        }
    }

    abstract fun inflateBinding(inflater: LayoutInflater, parent: ViewGroup, viewType: Int): VB

    abstract fun bindItem(binding: VB, item: T, position: Int, viewType: Int)
}