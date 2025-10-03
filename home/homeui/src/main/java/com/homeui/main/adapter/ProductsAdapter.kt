package com.homeui.main.adapter

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.recyclerview.widget.RecyclerView
import com.aait.commonui.util.setPriceWithCurrencyIcon
import com.aait.coreui.util.fetchText
import com.aait.coreui.util.loadImageFromUrl
import com.aait.homeui.R
import com.aait.homeui.databinding.ItemProductsBinding
import com.homedomain.model.ProductsModel
import java.util.Locale

class ProductsAdapter(
    private val onAddProductClick: (Int) -> Unit,
    private val onAddClick: (Int) -> Unit,
    private val onMunsClick: (Int) -> Unit
) : RecyclerView.Adapter<ProductsAdapter.MenuViewHolder>() {

    var haveAddress: Boolean = false

    private var items: List<ProductsModel.Product> = emptyList()

    fun submitList(newItems: List<ProductsModel.Product>) {
        items = newItems
        notifyDataSetChanged()
    }

    inner class MenuViewHolder(private val binding: ItemProductsBinding) :
        RecyclerView.ViewHolder(binding.root) {

        @SuppressLint("DefaultLocale", "SetTextI18n")
        fun bind(item: ProductsModel.Product) = with(binding) {
            tvProductDesc.text =
                if (Locale.getDefault().language == "ar") item.title else item.titleEn
            tvProductPrice.setPriceWithCurrencyIcon(item.finalPrice ?: 0.0)
            ivProduct.loadImageFromUrl(item.img)

            if (item.inCartQuantity!! > 0) {
                llAddProduct.isVisible = true
                ivAddProduct.isVisible = false
                tvCount.text = item.inCartQuantity.toString()
            } else {
                llAddProduct.isVisible = false
                ivAddProduct.isVisible = true
            }

            ivAddProduct.setOnClickListener {
                if (haveAddress) {
                    llAddProduct.isVisible = true
                    ivAddProduct.isVisible = false
                    tvCount.text = (tvCount.fetchText().toInt() + 1).toString()
                    onAddProductClick(item.id!!)
                } else {
                    Toast.makeText(
                        itemView.context,
                        itemView.context.getString(R.string.please_add_address_first),
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }

            ivAdd.setOnClickListener {
                if (haveAddress) {
                    tvCount.text = (tvCount.fetchText().toInt() + 1).toString()
                    onAddClick(item.id!!)
                } else {
                    Toast.makeText(
                        itemView.context,
                        itemView.context.getString(R.string.please_add_address_first),
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }

            ivMinus.setOnClickListener {
                if (haveAddress) {
                    if (tvCount.fetchText().toInt() > 1) {
                        tvCount.text = (tvCount.fetchText().toInt() - 1).toString()
                    } else {
                        llAddProduct.isVisible = false
                        ivAddProduct.isVisible = true
                        tvCount.text = "0"
                    }
                    onMunsClick(item.id!!)
                } else {
                    Toast.makeText(
                        itemView.context,
                        itemView.context.getString(R.string.please_add_address_first),
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MenuViewHolder {
        val binding =
            ItemProductsBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return MenuViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MenuViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size
}
