package com.example.fashionapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AnimationUtils
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ItemAdapter(
    private val items: List<FashionItem>,
    private val onItemClick: (FashionItem) -> Unit,
    private val onItemLongClick: (FashionItem, View) -> Unit
) : RecyclerView.Adapter<ItemAdapter.ItemViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_fashion, parent, false)
        return ItemViewHolder(view)
    }

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: ItemViewHolder, position: Int) {
        holder.bind(items[position])
    }

    inner class ItemViewHolder(itemView: View): RecyclerView.ViewHolder(itemView) {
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

            // רקע ירוק אם כבר בעגלה
            if (CartManager.getItems().contains(item)) {
                rootView.setBackgroundColor(
                    itemView.resources.getColor(android.R.color.holo_green_light)
                )
            } else {
                rootView.setBackgroundColor(
                    itemView.resources.getColor(android.R.color.white)
                )
            }

            // אנימציית fade in לתצוגה
            val fadeIn = AnimationUtils.loadAnimation(itemView.context, R.anim.fade_in)
            rootView.startAnimation(fadeIn)

            // לחיצה רגילה על כל הפריט => הוספה/הסרה מעגלה
            rootView.setOnClickListener {
                onItemClick(item)
            }

            // לחיצה ארוכה על כל הפריט => דיאלוג הסרה
            rootView.setOnLongClickListener {
                onItemLongClick(item, rootView)
                true
            }

            // לחיצה על התמונה בלבד זה פתיחת דיאלוג תצוגה מוגדלת
            imgItem.setOnClickListener {
                showImagePreview(item)
            }
        }

        private fun showImagePreview(item: FashionItem) {
            val context = itemView.context

            // 1) inflate את הלייאאוט של הדיאלוג
            val dialogView = LayoutInflater.from(context)
                .inflate(R.layout.dialog_image_preview, null)

            // 2) השגת רפרנסים
            val previewImage = dialogView.findViewById<ImageView>(R.id.imgPreview)
            val btnClose = dialogView.findViewById<View>(R.id.btnClose)

            // 3) הצבת התמונה
            previewImage.setImageResource(item.imageRes)

            // 4) יצירת ה-Dialog
            val dialog = android.app.AlertDialog.Builder(context)
                .setView(dialogView)
                .create()

            // 5) כפתור סגירה
            btnClose.setOnClickListener {
                dialog.dismiss()
            }

            // 6) אפשר אנימציית כניסה
            previewImage.startAnimation(AnimationUtils.loadAnimation(context, R.anim.fade_in))

            // 7) הצגת הדיאלוג
            dialog.show()
        }
    }
}
