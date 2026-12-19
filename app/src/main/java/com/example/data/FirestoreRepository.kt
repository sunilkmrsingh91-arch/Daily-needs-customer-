package com.example.data

import com.example.model.Product
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class FirestoreRepository {
  private val firestore: FirebaseFirestore?
    get() = try {
      FirebaseFirestore.getInstance()
    } catch (e: Exception) {
      null
    }

  suspend fun fetchCustomerProducts(): List<Product> {
    val db = firestore ?: return emptyList()
    return try {
      val snapshot = db.collection("customer_products")
        .whereEqualTo("isAvailable", true)
        .get()
        .await()

      val list = mutableListOf<Product>()
      for (doc in snapshot.documents) {
        val id = doc.getString("productId") ?: doc.id
        val name = doc.getString("name") ?: "Product"
        val category = doc.getString("category") ?: "Grocery"
        val sellingPrice = doc.getDouble("sellingPrice") ?: 0.0
        val unit = doc.getString("unit") ?: "1 pc"
        val imageUri = doc.getString("imageUri") ?: "🛒"

        list.add(
          Product(
            id = id,
            name = name,
            category = category,
            price = sellingPrice,
            mrp = sellingPrice * 1.15,
            unit = unit,
            description = "Fresh stock from Daily Needs Shopkeeper",
            imageEmoji = if (imageUri.length <= 4) imageUri else "🛒"
          )
        )
      }
      list
    } catch (e: Exception) {
      e.printStackTrace()
      emptyList()
    }
  }

  suspend fun saveOrderToFirestore(orderData: Map<String, Any>): Boolean {
    val db = firestore ?: return false
    return try {
      db.collection("orders").add(orderData).await()
      true
    } catch (e: Exception) {
      e.printStackTrace()
      false
    }
  }
}
