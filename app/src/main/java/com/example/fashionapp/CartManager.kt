/*  app/src/main/java/com/example/fashionapp/CartManager.kt  */
package com.example.fashionapp

object CartManager {
    private val selectedItems = mutableListOf<FashionItem>()

    fun addItem(item: FashionItem) {
        if (!selectedItems.contains(item)) {
            selectedItems.add(item)
        }
    }

    fun removeItem(item: FashionItem) {
        selectedItems.remove(item)
    }

    fun getItems(): List<FashionItem> = selectedItems

    fun clearCart() {
        selectedItems.clear()
    }

    fun getTotalPrice(): Int {
        return selectedItems.sumOf { it.price }
    }
}