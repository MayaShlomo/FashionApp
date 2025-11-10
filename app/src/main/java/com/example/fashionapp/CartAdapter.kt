/*  app/src/main/java/com/example/fashionapp/CartAdapter.kt  */
package com.example.fashionapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AnimationUtils
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CartAdapter(
    private val items: MutableList<FashionItem>,
    private val onItemLongClick: (FashionItem) -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_fashion, parent, false)
        return CartViewHolder(view)
    }

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        holder.bind(items[position])
    }

    fun remove(item: FashionItem) {
        val index = items.indexOf(item)
        if (index != -1) {
            items.removeAt(index)
            notifyItemRemoved(index)
        }
    }

    inner class CartViewHolder(itemView: android.view.View): RecyclerView.ViewHolder(itemView) {
        private val imgItem: ImageView = itemView.findViewById(R.id.imgItem)
        private val tvName: TextView = itemView.findViewById(R.id.tvName)
        private val tvCategory: TextView = itemView.findViewById(R.id.tvBrand)
        private val tvPrice: TextView = itemView.findViewById(R.id.tvPrice)
        private val rootView: LinearLayout = itemView.findViewById(R.id.itemRoot)

        fun bind(item: FashionItem) {
            tvName.text = item.name
            tvCategory.text = item.category
            tvPrice.text = "₪${item.price}"

            imgItem.setImageResource(item.imageRes)

            // בעגלה => רקע ירוק
            rootView.setBackgroundColor(
                itemView.resources.getColor(android.R.color.holo_green_light)
            )

            // Fade In
            val fadeIn = AnimationUtils.loadAnimation(itemView.context, R.anim.fade_in)
            rootView.startAnimation(fadeIn)

            // לחיצה ארוכה => מסירים מהעגלה
            rootView.setOnLongClickListener {
                onItemLongClick(item)
                true
            }
        }
    }
}
