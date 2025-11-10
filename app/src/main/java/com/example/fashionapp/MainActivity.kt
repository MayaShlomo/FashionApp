package com.example.fashionapp

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var spinnerCategory: Spinner
    private lateinit var switchSale: Switch
    private lateinit var seekBarPrice: SeekBar
    private lateinit var tvPriceRange: TextView
    private lateinit var rvItems: RecyclerView
    private lateinit var btnViewCart: Button

    private val allItems = mutableListOf<FashionItem>()
    private val displayedItems = mutableListOf<FashionItem>()
    private lateinit var adapter: ItemAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        spinnerCategory = findViewById(R.id.spinnerCategory)
        switchSale = findViewById(R.id.switchSale)
        seekBarPrice = findViewById(R.id.seekBarPrice)
        tvPriceRange = findViewById(R.id.tvPriceRange)
        rvItems = findViewById(R.id.rvItems)
        btnViewCart = findViewById(R.id.btnViewCart)

        initData()
        setupRecyclerView()
        setupSpinner()
        setupSeekBar()
        setupSwitch()
        setupViewCartButton()
    }

    private fun initData() {
        var idCounter = 1

        // cargo pants
        allItems.add(
            FashionItem(
                id = idCounter++,
                name = "Cargo Pants",
                category = "Pants",
                price = 160,
                imageRes = R.drawable.cargopants,
                isOnSale = false
            )
        )
        // dress.jpg
        allItems.add(
            FashionItem(
                id = idCounter++,
                name = "Dress (Summer)",
                category = "Dress",
                price = 120,
                imageRes = R.drawable.dress,
                isOnSale = false
            )
        )
        // dress2.jpg
        allItems.add(
            FashionItem(
                id = idCounter++,
                name = "Dress (Formal)",
                category = "Dress",
                price = 130,
                imageRes = R.drawable.dress2,
                isOnSale = true
            )
        )
        // dress3.jpg
        allItems.add(
            FashionItem(
                id = idCounter++,
                name = "Dress (Elegant)",
                category = "Dress",
                price = 150,
                imageRes = R.drawable.dress3,
                isOnSale = false
            )
        )
        // hawaiian2.jpg
        allItems.add(
            FashionItem(
                id = idCounter++,
                name = "Hawaiian Shirt",
                category = "Shirt",
                price = 90,
                imageRes = R.drawable.hawaiian2,
                isOnSale = false
            )
        )
        // hawaiian3.jpg
        allItems.add(
            FashionItem(
                id = idCounter++,
                name = "Hawaiian Shirt (Flowers)",
                category = "Shirt",
                price = 95,
                imageRes = R.drawable.hawaiian3,
                isOnSale = true
            )
        )
        // hawaiian_hirt.jpg (שגיאת כתיב בקובץ, אבל מציגים שם הגיוני)
        allItems.add(
            FashionItem(
                id = idCounter++,
                name = "Hawaiian Shirt (Tropical)",
                category = "Shirt",
                price = 100,
                imageRes = R.drawable.hawaiian_hirt,
                isOnSale = false
            )
        )
        // heels.jpg
        allItems.add(
            FashionItem(
                id = idCounter++,
                name = "Classic Heels",
                category = "Shoes",
                price = 200,
                imageRes = R.drawable.heels,
                isOnSale = false
            )
        )
        // heels1.jpg
        allItems.add(
            FashionItem(
                id = idCounter++,
                name = "Open-Toe Heels",
                category = "Shoes",
                price = 210,
                imageRes = R.drawable.heels1,
                isOnSale = true
            )
        )
        // heels4.jpg
        allItems.add(
            FashionItem(
                id = idCounter++,
                name = "Stiletto Heels",
                category = "Shoes",
                price = 220,
                imageRes = R.drawable.heels4,
                isOnSale = true
            )
        )
        // jeans.jpg
        allItems.add(
            FashionItem(
                id = idCounter++,
                name = "Classic Jeans",
                category = "Jeans",
                price = 180,
                imageRes = R.drawable.jeans,
                isOnSale = false
            )
        )
        // littleheels.jpg
        allItems.add(
            FashionItem(
                id = idCounter++,
                name = "Kitten Heels",
                category = "Shoes",
                price = 190,
                imageRes = R.drawable.littleheels,
                isOnSale = false
            )
        )
        // pants2.jpg
        allItems.add(
            FashionItem(
                id = idCounter++,
                name = "Chino Pants",
                category = "Pants",
                price = 120,
                imageRes = R.drawable.pants2,
                isOnSale = false
            )
        )
        // pants3.jpg
        allItems.add(
            FashionItem(
                id = idCounter++,
                name = "Casual Pants",
                category = "Pants",
                price = 130,
                imageRes = R.drawable.pants3,
                isOnSale = true
            )
        )
        // pants4.jpg
        allItems.add(
            FashionItem(
                id = idCounter++,
                name = "Straight Pants",
                category = "Pants",
                price = 140,
                imageRes = R.drawable.pants4,
                isOnSale = false
            )
        )
        // pants5.jpg
        allItems.add(
            FashionItem(
                id = idCounter++,
                name = "Skinny Pants",
                category = "Pants",
                price = 150,
                imageRes = R.drawable.pants5,
                isOnSale = true
            )
        )
        // shies6.jpg
        allItems.add(
            FashionItem(
                id = idCounter++,
                name = "Slip-On Shoes",
                category = "Shoes",
                price = 205,
                imageRes = R.drawable.shies6,
                isOnSale = false
            )
        )
        // shoes.jpg
        allItems.add(
            FashionItem(
                id = idCounter++,
                name = "Sneakers",
                category = "Shoes",
                price = 210,
                imageRes = R.drawable.shoes,
                isOnSale = false
            )
        )
        // shoes2.jpg
        allItems.add(
            FashionItem(
                id = idCounter++,
                name = "Running Shoes",
                category = "Shoes",
                price = 220,
                imageRes = R.drawable.shoes2,
                isOnSale = true
            )
        )
        // shoes3.jpg
        allItems.add(
            FashionItem(
                id = idCounter++,
                name = "Ankle Boots",
                category = "Shoes",
                price = 230,
                imageRes = R.drawable.shoes3,
                isOnSale = false
            )
        )
        // shoes5.jpg
        allItems.add(
            FashionItem(
                id = idCounter++,
                name = "Loafers",
                category = "Shoes",
                price = 240,
                imageRes = R.drawable.shoes5,
                isOnSale = true
            )
        )
        // tshirts.jpg
        allItems.add(
            FashionItem(
                id = idCounter++,
                name = "Basic T-Shirt",
                category = "T-Shirt",
                price = 60,
                imageRes = R.drawable.tshirts,
                isOnSale = false
            )
        )
        // tshirts1.jpg
        allItems.add(
            FashionItem(
                id = idCounter++,
                name = "Graphic T-Shirt",
                category = "T-Shirt",
                price = 65,
                imageRes = R.drawable.tshirts1,
                isOnSale = false
            )
        )
        // tshirts2.jpg
        allItems.add(
            FashionItem(
                id = idCounter++,
                name = "Long Sleeve T-Shirt",
                category = "T-Shirt",
                price = 70,
                imageRes = R.drawable.tshirts2,
                isOnSale = true
            )
        )
        // tshirts4.jpg
        allItems.add(
            FashionItem(
                id = idCounter++,
                name = "V-Neck T-Shirt",
                category = "T-Shirt",
                price = 75,
                imageRes = R.drawable.tshirts4,
                isOnSale = false
            )
        )

        // מעבירים הכל לרשימה שמוצגת
        displayedItems.addAll(allItems)
    }

    private fun setupRecyclerView() {
        rvItems.layoutManager = LinearLayoutManager(this)
        adapter = ItemAdapter(
            displayedItems,
            onItemClick = { item ->
                if (CartManager.getItems().contains(item)) {
                    CartManager.removeItem(item)
                } else {
                    CartManager.addItem(item)
                }
                adapter.notifyDataSetChanged()
            },
            onItemLongClick = { item, _ ->
                if (CartManager.getItems().contains(item)) {
                    showRemoveDialog(item)
                }
            }
        )
        rvItems.adapter = adapter
    }

    private fun setupSpinner() {
        val categories = listOf("All", "Dress", "Shirt", "Shoes", "Jeans", "Pants", "T-Shirt")
        val spinnerAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, categories)
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerCategory.adapter = spinnerAdapter

        spinnerCategory.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onNothingSelected(parent: AdapterView<*>?) {}
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                filterItems()
            }
        }
    }

    private fun setupSeekBar() {
        tvPriceRange.text = "Max Price: ${seekBarPrice.progress}"
        seekBarPrice.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                tvPriceRange.text = "Max Price: $progress"
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {
                filterItems()
            }
        })
    }

    private fun setupSwitch() {
        switchSale.setOnCheckedChangeListener { _, _ ->
            filterItems()
        }
    }

    private fun setupViewCartButton() {
        btnViewCart.setOnClickListener {
            val intent = Intent(this, CartActivity::class.java)
            startActivity(intent)
        }
    }

    private fun filterItems() {
        val selectedCategory = spinnerCategory.selectedItem.toString()
        val maxPrice = seekBarPrice.progress
        val saleOnly = switchSale.isChecked

        displayedItems.clear()
        displayedItems.addAll(
            allItems.filter { item ->
                (selectedCategory == "All" || item.category == selectedCategory) &&
                        item.price <= maxPrice &&
                        (!saleOnly || item.isOnSale)
            }
        )
        adapter.notifyDataSetChanged()
    }

    private fun showRemoveDialog(item: FashionItem) {
        val dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_remove_item, null)
        val dialog = android.app.AlertDialog.Builder(this)
            .setTitle(getString(R.string.remove_item_dialog_title))
            .setView(dialogView)
            .create()

        val btnYes = dialogView.findViewById<Button>(R.id.btnYes)
        val btnNo = dialogView.findViewById<Button>(R.id.btnNo)

        btnYes.setOnClickListener {
            CartManager.removeItem(item)
            adapter.notifyDataSetChanged()
            dialog.dismiss()
        }
        btnNo.setOnClickListener {
            dialog.dismiss()
        }

        dialog.show()
    }
}
