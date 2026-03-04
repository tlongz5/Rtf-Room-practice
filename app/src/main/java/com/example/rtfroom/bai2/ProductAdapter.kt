package com.example.rtfroom.bai2

import android.content.res.ColorStateList
import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.rtfroom.databinding.ItemProductBinding

class ProductAdapter(private val callback: (Product) -> Unit) : ListAdapter<Product, ProductAdapter.ProductViewHoder>(DIFFUTIL) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ProductViewHoder {
        return ProductViewHoder(
            ItemProductBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(
        holder: ProductViewHoder,
        position: Int
    ) {
        val product = getItem(position)
        Glide.with(holder.binding.root)
            .load(product.image)
            .into(holder.binding.ivProductImage)
        holder.binding.tvProductTitle.text = product.title
        holder.binding.tvProductPrice.text = "$${product.price}"
        holder.binding.ivFavorite.imageTintList = ColorStateList.valueOf(
            if (product.isFavorite) Color.RED else Color.GRAY
        )
        holder.binding.ivFavorite.setOnClickListener {
            callback(product)
        }
    }

    class ProductViewHoder(val binding: ItemProductBinding) : RecyclerView.ViewHolder(binding.root)

    companion object{
        val DIFFUTIL = object : DiffUtil.ItemCallback<Product>(){
            override fun areItemsTheSame(oldItem: Product, newItem: Product): Boolean
            {
                return oldItem.id == newItem.id
            }
            override fun areContentsTheSame(oldItem: Product, newItem: Product): Boolean
            {
                return oldItem == newItem
            }
        }
    }

}


