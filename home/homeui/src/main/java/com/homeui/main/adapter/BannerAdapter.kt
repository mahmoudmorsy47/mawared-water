package com.homeui.main.adapter

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.aait.coreui.util.loadImageFromDrawable
import com.aait.homeui.R
import com.aait.homeui.databinding.ItemSliderBinding

class BannerAdapter :
    RecyclerView.Adapter<BannerAdapter.MyOrdersViewHolder>() {

    private val _bannerList = mutableListOf<String>()

    inner class MyOrdersViewHolder(private val binding: ItemSliderBinding) :
        RecyclerView.ViewHolder(binding.root) {
        @SuppressLint("SetTextI18n")
        fun bind(banner: String) {
            with(binding) {
                ivBanner.loadImageFromDrawable(itemView.context, R.drawable.img)
            }
        }
    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyOrdersViewHolder {
        return MyOrdersViewHolder(
            ItemSliderBinding.inflate(
                LayoutInflater.from(parent.context), parent, false
            )
        )
    }

    override fun onBindViewHolder(holder: MyOrdersViewHolder, position: Int) {
        holder.bind(_bannerList[position])
    }

    @SuppressLint("NotifyDataSetChanged")
    fun submitList(bannerList: List<String>) {
        _bannerList.clear()
        _bannerList.addAll(bannerList)
        notifyDataSetChanged()
    }

    override fun getItemCount(): Int = _bannerList.size
}