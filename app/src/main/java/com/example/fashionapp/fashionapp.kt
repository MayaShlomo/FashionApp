package com.example.fashionapp

data class FashionItem(
    val id: Int,
    val name: String,
    val category: String,
    val price: Int,
    val imageRes: Int,
    val isOnSale: Boolean = false
)
