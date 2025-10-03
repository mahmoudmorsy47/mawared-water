package com.aait.splashui.intro

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import com.aait.coreui.base.BaseRecyclerAdapter
import com.aait.coreui.util.loadImageFromUrl
import com.aait.splashdomain.model.IntroItem
import com.aait.splashui.databinding.ItemIntroBinding

class IntroAdapter : BaseRecyclerAdapter<IntroItem, ItemIntroBinding>(
    diffCallback = object : DiffUtil.ItemCallback<IntroItem>() {
        override fun areItemsTheSame(oldItem: IntroItem, newItem: IntroItem): Boolean {
            return newItem.id == oldItem.id
        }

        override fun areContentsTheSame(oldItem: IntroItem, newItem: IntroItem): Boolean {
            return newItem == oldItem
        }
    }
) {
    override fun inflateBinding(
        inflater: LayoutInflater,
        parent: ViewGroup,
        viewType: Int
    ): ItemIntroBinding {
        return ItemIntroBinding.inflate(LayoutInflater.from(parent.context), parent, false)
    }

    override fun bindItem(
        binding: ItemIntroBinding,
        item: IntroItem,
        position: Int,
        viewType: Int
    ) {
        with(binding) {
            iv.loadImageFromUrl(item.image)
            tvTitle.text = item.title
            tvBody.text = item.desc
        }
    }
}