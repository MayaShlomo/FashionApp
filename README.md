# FashionApp 👗🛒

Android application for browsing fashion items with filters and a shopping cart.  
Built to demonstrate clean Android UI, RecyclerView with adapters, and basic state management (cart).

## Features
- **Item list** of fashion products (name, price, description, image)
- **Filters**:
  - Category (Spinner)
  - “On Sale” (Switch)
  - Max price (SeekBar)
- **Shopping Cart**:
  - Add item to cart
  - View cart in separate activity
  - Remove item from cart (with confirmation dialog)
  - Total price calculation
- **Dialogs** for item image / delete confirmation
- Kotlin + RecyclerView + custom adapters

## Tech Stack
- Kotlin
- Android Studio
- RecyclerView
- ViewBinding / findViewById
- Intents between activities

## Project Structure
- `MainActivity.kt` – shows the item list and filter controls
- `ItemAdapter.kt` – RecyclerView adapter for fashion items
- `FashionItem.kt` – data class (name, price, category, image, isOnSale)
- `CartActivity.kt` – displays items added to cart
- `CartAdapter.kt` – adapter for cart items
- `CartManager.kt` – manages cart items in memory
- `res/layout/...` – XML layouts for main screen, cart screen, and item rows

## How to Run
1. Clone the repo:
   ```bash
   git clone https://github.com/MayaShlomo/FashionApp.git
