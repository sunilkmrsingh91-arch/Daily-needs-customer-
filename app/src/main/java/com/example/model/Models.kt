package com.example.model

data class Product(
  val id: String,
  val name: String,
  val category: String,
  val price: Double,
  val mrp: Double,
  val unit: String,
  val description: String,
  val rating: Float = 4.5f,
  val reviewCount: Int = 120,
  val isBestSeller: Boolean = false,
  val isPopular: Boolean = false,
  val isSpecialOffer: Boolean = false,
  val imageEmoji: String = "🛒"
)

data class CartItem(
  val product: Product,
  var quantity: Int
)

data class Order(
  val orderId: String,
  val date: String,
  val items: List<CartItem>,
  val totalAmount: Double,
  val deliveryAddress: String,
  val status: String
)

data class UserProfile(
  val name: String = "Rahul Sharma",
  val phone: String = "+91 98765 43210",
  val email: String = "rahul.sharma@gmail.com",
  val address: String = "Flat 402, Green Valley Apartments, Connaught Place, New Delhi - 110001",
  val isLoggedIn: Boolean = true
)
