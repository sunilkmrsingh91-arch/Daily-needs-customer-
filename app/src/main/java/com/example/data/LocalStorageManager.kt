package com.example.data

import android.content.Context
import android.content.SharedPreferences
import com.example.model.AddressItem
import com.example.model.CartItem
import com.example.model.Order
import com.example.model.UserProfile
import org.json.JSONArray
import org.json.JSONObject

class LocalStorageManager(context: Context) {
  private val prefs: SharedPreferences =
    context.getSharedPreferences("daily_needs_prefs", Context.MODE_PRIVATE)

  fun saveCart(cartItems: List<CartItem>) {
    val jsonArray = JSONArray()
    for (item in cartItems) {
      val obj = JSONObject().apply {
        put("id", item.product.id)
        put("name", item.product.name)
        put("category", item.product.category)
        put("price", item.product.price)
        put("mrp", item.product.mrp)
        put("unit", item.product.unit)
        put("description", item.product.description)
        put("rating", item.product.rating.toDouble())
        put("emoji", item.product.imageEmoji)
        put("qty", item.quantity)
      }
      jsonArray.put(obj)
    }
    prefs.edit().putString("cart_items", jsonArray.toString()).apply()
  }

  fun loadCart(): List<CartItem> {
    val jsonStr = prefs.getString("cart_items", null) ?: return emptyList()
    val list = mutableListOf<CartItem>()
    try {
      val jsonArray = JSONArray(jsonStr)
      for (i in 0 until jsonArray.length()) {
        val obj = jsonArray.getJSONObject(i)
        val product = com.example.model.Product(
          id = obj.getString("id"),
          name = obj.getString("name"),
          category = obj.getString("category"),
          price = obj.getDouble("price"),
          mrp = obj.getDouble("mrp"),
          unit = obj.getString("unit"),
          description = obj.getString("description"),
          rating = obj.getDouble("rating").toFloat(),
          imageEmoji = obj.optString("emoji", "🛒")
        )
        val qty = obj.getInt("qty")
        list.add(CartItem(product, qty))
      }
    } catch (e: Exception) {
      e.printStackTrace()
    }
    return list
  }

  fun saveOrders(orders: List<Order>) {
    val jsonArray = JSONArray()
    for (order in orders) {
      val obj = JSONObject().apply {
        put("orderId", order.orderId)
        put("date", order.date)
        put("totalAmount", order.totalAmount)
        put("address", order.deliveryAddress)
        put("status", order.status)
        val itemsArray = JSONArray()
        for (item in order.items) {
          itemsArray.put(JSONObject().apply {
            put("name", item.product.name)
            put("price", item.product.price)
            put("unit", item.product.unit)
            put("qty", item.quantity)
            put("emoji", item.product.imageEmoji)
          })
        }
        put("items", itemsArray)
      }
      jsonArray.put(obj)
    }
    prefs.edit().putString("orders", jsonArray.toString()).apply()
  }

  fun loadOrders(): List<Order> {
    val jsonStr = prefs.getString("orders", null) ?: return listOf(
      Order(
        orderId = "DN-88421",
        date = "10 Dec 2026, 09:30 AM",
        items = listOf(
          CartItem(SampleData.products[0], 2),
          CartItem(SampleData.products[5], 1)
        ),
        totalAmount = 775.0,
        deliveryAddress = "छितनी, मलियाबाग, दावत, रोहतास, बिहार – 802211",
        status = "Delivered"
      )
    )
    val list = mutableListOf<Order>()
    try {
      val jsonArray = JSONArray(jsonStr)
      for (i in 0 until jsonArray.length()) {
        val obj = jsonArray.getJSONObject(i)
        val itemsList = mutableListOf<CartItem>()
        val itemsArray = obj.getJSONArray("items")
        for (j in 0 until itemsArray.length()) {
          val itemObj = itemsArray.getJSONObject(j)
          val p = com.example.model.Product(
            id = "ord_$j",
            name = itemObj.getString("name"),
            category = "Grocery",
            price = itemObj.getDouble("price"),
            mrp = itemObj.getDouble("price") * 1.2,
            unit = itemObj.getString("unit"),
            description = "",
            imageEmoji = itemObj.optString("emoji", "🛒")
          )
          itemsList.add(CartItem(p, itemObj.getInt("qty")))
        }
        list.add(
          Order(
            orderId = obj.getString("orderId"),
            date = obj.getString("date"),
            items = itemsList,
            totalAmount = obj.getDouble("totalAmount"),
            deliveryAddress = obj.getString("address"),
            status = obj.getString("status")
          )
        )
      }
    } catch (e: Exception) {
      e.printStackTrace()
    }
    return list
  }

  fun saveUser(user: UserProfile) {
    prefs.edit()
      .putString("user_name", user.name)
      .putString("user_phone", user.phone)
      .putString("user_email", user.email)
      .putString("user_address", user.address)
      .putBoolean("user_logged_in", user.isLoggedIn)
      .apply()
  }

  fun loadUser(): UserProfile {
    return UserProfile(
      name = prefs.getString("user_name", "Rahul Sharma") ?: "Rahul Sharma",
      phone = prefs.getString("user_phone", "+91 98765 43210") ?: "+91 98765 43210",
      email = prefs.getString("user_email", "rahul.sharma@gmail.com") ?: "rahul.sharma@gmail.com",
      address = prefs.getString("user_address", "छितनी, मलियाबाग, दावत, रोहतास, बिहार – 802211") ?: "छितनी, मलियाबाग, दावत, रोहतास, बिहार – 802211",
      isLoggedIn = prefs.getBoolean("user_logged_in", true)
    )
  }

  fun saveSelectedAddress(address: String) {
    prefs.edit().putString("selected_delivery_address", address).apply()
  }

  fun loadSelectedAddress(): String {
    return prefs.getString("selected_delivery_address", null) ?: "छितनी, मलियाबाग, दावत, रोहतास, बिहार – 802211"
  }

  fun saveSavedAddresses(addresses: List<AddressItem>) {
    val jsonArray = JSONArray()
    for (addr in addresses) {
      val obj = JSONObject().apply {
        put("id", addr.id)
        put("fullName", addr.fullName)
        put("phone", addr.phone)
        put("houseNumber", addr.houseNumber)
        put("street", addr.street)
        put("landmark", addr.landmark)
        put("city", addr.city)
        put("district", addr.district)
        put("state", addr.state)
        put("pinCode", addr.pinCode)
        put("addressType", addr.addressType)
        put("isDefault", addr.isDefault)
      }
      jsonArray.put(obj)
    }
    prefs.edit().putString("saved_addresses_list", jsonArray.toString()).apply()
  }

  fun loadSavedAddresses(): List<AddressItem> {
    val jsonStr = prefs.getString("saved_addresses_list", null)
    if (jsonStr == null) {
      // Default Head Office Address (Chhitni, Maliabag, Dawat, Rohtas, Bihar 802211)
      return listOf(
        AddressItem(
          id = "head_office_chhitni",
          fullName = "Daily Needs Head Office",
          phone = "+91 98765 43210",
          houseNumber = "Head Office",
          street = "छितनी, मलियाबाग",
          landmark = "दावत",
          city = "रोहतास",
          district = "रोहतास",
          state = "बिहार",
          pinCode = "802211",
          addressType = "Work",
          isDefault = true
        )
      )
    }
    val list = mutableListOf<AddressItem>()
    try {
      val jsonArray = JSONArray(jsonStr)
      for (i in 0 until jsonArray.length()) {
        val obj = jsonArray.getJSONObject(i)
        list.add(
          AddressItem(
            id = obj.getString("id"),
            fullName = obj.getString("fullName"),
            phone = obj.getString("phone"),
            houseNumber = obj.getString("houseNumber"),
            street = obj.getString("street"),
            landmark = obj.optString("landmark", ""),
            city = obj.getString("city"),
            district = obj.getString("district"),
            state = obj.getString("state"),
            pinCode = obj.getString("pinCode"),
            addressType = obj.getString("addressType"),
            isDefault = obj.getBoolean("isDefault")
          )
        )
      }
    } catch (e: Exception) {
      e.printStackTrace()
    }
    return list
  }
}
