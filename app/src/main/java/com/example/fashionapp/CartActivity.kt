package com.example.fashionapp

import android.os.Bundle
import android.view.animation.Animation
import android.view.animation.AnimationUtils
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView

class CartActivity : AppCompatActivity() {

    private lateinit var tvCartEmpty: TextView
    private lateinit var rvCartItems: RecyclerView
    private lateinit var tvCartTotal: TextView
    private lateinit var btnCartCheckout: Button

    private lateinit var adapter: CartAdapter
    private val cartItems = mutableListOf<FashionItem>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        tvCartEmpty = findViewById(R.id.tvCartEmpty)
        rvCartItems = findViewById(R.id.rvCartItems)
        tvCartTotal = findViewById(R.id.tvCartTotal)
        btnCartCheckout = findViewById(R.id.btnCartCheckout)

        setupRecyclerView()
        updateUI()

        btnCartCheckout.setOnClickListener {
            if (cartItems.isEmpty()) {
                Toast.makeText(this, getString(R.string.cart_empty), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // אנימציית fade_in ואז slide_out
            val fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in)
            val slideOut = AnimationUtils.loadAnimation(this, R.anim.slide_out)

            fadeIn.setAnimationListener(object : Animation.AnimationListener {
                override fun onAnimationStart(animation: Animation?) {}
                override fun onAnimationEnd(animation: Animation?) {
                    btnCartCheckout.startAnimation(slideOut)
                }
                override fun onAnimationRepeat(animation: Animation?) {}
            })
            slideOut.setAnimationListener(object : Animation.AnimationListener {
                override fun onAnimationStart(animation: Animation?) {}
                override fun onAnimationEnd(animation: Animation?) {
                    Toast.makeText(this@CartActivity, getString(R.string.checkout_done_msg), Toast.LENGTH_SHORT).show()
                    CartManager.clearCart()
                    cartItems.clear()
                    adapter.notifyDataSetChanged()
                    updateUI()
                }
                override fun onAnimationRepeat(animation: Animation?) {}
            })

            btnCartCheckout.startAnimation(fadeIn)
        }
    }

    private fun setupRecyclerView() {
        rvCartItems.layoutManager = androidx.recyclerview.widget.LinearLayoutManager(this)
        cartItems.addAll(CartManager.getItems())

        adapter = CartAdapter(cartItems) { item ->
            // לחיצה ארוכה => הסרה מהעגלה
            CartManager.removeItem(item)
            adapter.remove(item)
            updateUI()
        }
        rvCartItems.adapter = adapter
    }

    private fun updateUI() {
        if (cartItems.isEmpty()) {
            tvCartEmpty.visibility = android.view.View.VISIBLE
            rvCartItems.visibility = android.view.View.GONE
        } else {
            tvCartEmpty.visibility = android.view.View.GONE
            rvCartItems.visibility = android.view.View.VISIBLE
        }
        tvCartTotal.text = "Total: ₪${CartManager.getTotalPrice()}"
    }
}
