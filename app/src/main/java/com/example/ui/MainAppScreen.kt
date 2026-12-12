package com.example.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.data.LocalStorageManager
import com.example.model.AddressItem
import com.example.model.CartItem
import com.example.model.Order
import com.example.model.Product
import com.example.model.UserProfile
import com.example.ui.screens.*
import com.example.ui.theme.GreenPrimary

@Composable
fun MainAppScreen(localStorage: LocalStorageManager) {
  var selectedTab by remember { mutableStateOf(0) }
  var cartItems by remember { mutableStateOf(localStorage.loadCart()) }
  var orders by remember { mutableStateOf(localStorage.loadOrders()) }
  var userProfile by remember { mutableStateOf(localStorage.loadUser()) }
  var selectedDeliveryAddress by remember { mutableStateOf(localStorage.loadSelectedAddress()) }
  var savedAddresses by remember { mutableStateOf(localStorage.loadSavedAddresses()) }
  var selectedCategoryFilter by remember { mutableStateOf<String?>(null) }
  var selectedProductForDetail by remember { mutableStateOf<Product?>(null) }

  // Save cart whenever changed
  fun updateCart(newCart: List<CartItem>) {
    cartItems = newCart
    localStorage.saveCart(newCart)
  }

  val cartMap = cartItems.associate { it.product.id to it.quantity }

  fun addToCart(product: Product) {
    val existing = cartItems.find { it.product.id == product.id }
    val newCart = if (existing != null) {
      cartItems.map { if (it.product.id == product.id) it.copy(quantity = it.quantity + 1) else it }
    } else {
      cartItems + CartItem(product, 1)
    }
    updateCart(newCart)
  }

  fun incrementProduct(product: Product) {
    addToCart(product)
  }

  fun decrementProduct(product: Product) {
    val existing = cartItems.find { it.product.id == product.id } ?: return
    val newCart = if (existing.quantity > 1) {
      cartItems.map { if (it.product.id == product.id) it.copy(quantity = it.quantity - 1) else it }
    } else {
      cartItems.filter { it.product.id != product.id }
    }
    updateCart(newCart)
  }

  fun incrementCartItem(item: CartItem) {
    addToCart(item.product)
  }

  fun decrementCartItem(item: CartItem) {
    decrementProduct(item.product)
  }

  fun removeCartItem(item: CartItem) {
    val newCart = cartItems.filter { it.product.id != item.product.id }
    updateCart(newCart)
  }

  Scaffold(
    bottomBar = {
      NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        tonalElevation = 8.dp
      ) {
        NavigationBarItem(
          icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
          label = { Text("Home") },
          selected = selectedTab == 0,
          onClick = { selectedTab = 0 },
          colors = NavigationBarItemDefaults.colors(selectedIconColor = GreenPrimary, indicatorColor = MaterialTheme.colorScheme.primaryContainer)
        )
        NavigationBarItem(
          icon = { Icon(Icons.Default.Category, contentDescription = "Categories") },
          label = { Text("Categories") },
          selected = selectedTab == 1,
          onClick = {
            selectedCategoryFilter = null
            selectedTab = 1
          },
          colors = NavigationBarItemDefaults.colors(selectedIconColor = GreenPrimary, indicatorColor = MaterialTheme.colorScheme.primaryContainer)
        )
        NavigationBarItem(
          icon = { Icon(Icons.Default.Search, contentDescription = "Search") },
          label = { Text("Search") },
          selected = selectedTab == 2,
          onClick = { selectedTab = 2 },
          colors = NavigationBarItemDefaults.colors(selectedIconColor = GreenPrimary, indicatorColor = MaterialTheme.colorScheme.primaryContainer)
        )
        NavigationBarItem(
          icon = {
            BadgedBox(
              badge = {
                val totalQty = cartItems.sumOf { it.quantity }
                if (totalQty > 0) {
                  Badge { Text("$totalQty") }
                }
              }
            ) {
              Icon(Icons.Default.ShoppingCart, contentDescription = "Cart")
            }
          },
          label = { Text("Cart") },
          selected = selectedTab == 3,
          onClick = { selectedTab = 3 },
          colors = NavigationBarItemDefaults.colors(selectedIconColor = GreenPrimary, indicatorColor = MaterialTheme.colorScheme.primaryContainer)
        )
        NavigationBarItem(
          icon = { Icon(Icons.Default.Person, contentDescription = "Profile") },
          label = { Text("Profile") },
          selected = selectedTab == 4,
          onClick = { selectedTab = 4 },
          colors = NavigationBarItemDefaults.colors(selectedIconColor = GreenPrimary, indicatorColor = MaterialTheme.colorScheme.primaryContainer)
        )
      }
    }
  ) { innerPadding ->
    Box(modifier = Modifier
      .fillMaxSize()
      .padding(innerPadding)) {
      when (selectedTab) {
        0 -> HomeScreen(
          cartMap = cartMap,
          selectedDeliveryAddress = selectedDeliveryAddress,
          savedAddresses = savedAddresses,
          onAddressChanged = { newAddr ->
            selectedDeliveryAddress = newAddr
            localStorage.saveSelectedAddress(newAddr)
          },
          onSaveNewAddress = { newAddr ->
            val updatedList = savedAddresses + newAddr
            savedAddresses = updatedList
            localStorage.saveSavedAddresses(updatedList)
            selectedDeliveryAddress = newAddr.getFormattedAddress()
            localStorage.saveSelectedAddress(selectedDeliveryAddress)
          },
          onDeleteAddress = { id ->
            val updatedList = savedAddresses.filter { it.id != id }
            savedAddresses = updatedList
            localStorage.saveSavedAddresses(updatedList)
          },
          onAddToCart = ::addToCart,
          onIncrement = ::incrementProduct,
          onDecrement = ::decrementProduct,
          onCategorySelected = { cat ->
            selectedCategoryFilter = cat
            selectedTab = 1
          },
          onSearchClicked = { selectedTab = 2 },
          onProductClick = { product -> selectedProductForDetail = product }
        )
        1 -> CategoriesScreen(
          initialCategory = selectedCategoryFilter,
          cartMap = cartMap,
          onAddToCart = ::addToCart,
          onIncrement = ::incrementProduct,
          onDecrement = ::decrementProduct,
          onProductClick = { product -> selectedProductForDetail = product }
        )
        2 -> SearchScreen(
          cartMap = cartMap,
          onAddToCart = ::addToCart,
          onIncrement = ::incrementProduct,
          onDecrement = ::decrementProduct,
          onProductClick = { product -> selectedProductForDetail = product }
        )
        3 -> CartScreen(
          cartItems = cartItems,
          selectedDeliveryAddress = selectedDeliveryAddress,
          onIncrement = ::incrementCartItem,
          onDecrement = ::decrementCartItem,
          onRemove = ::removeCartItem,
          onCheckoutSuccess = { newOrder ->
            val updatedOrders = listOf(newOrder) + orders
            orders = updatedOrders
            localStorage.saveOrders(updatedOrders)
            updateCart(emptyList())
          },
          onExploreClicked = { selectedTab = 1 }
        )
        4 -> ProfileScreen(
          userProfile = userProfile,
          orders = orders,
          onUpdateUser = { updated ->
            userProfile = updated
            localStorage.saveUser(updated)
          }
        )
      }

      // Product Detail Dialog
      selectedProductForDetail?.let { product ->
        val qty = cartMap[product.id] ?: 0
        ProductDetailModal(
          product = product,
          cartQuantity = qty,
          onAddToCart = { addToCart(product) },
          onIncrement = { incrementProduct(product) },
          onDecrement = { decrementProduct(product) },
          onDismiss = { selectedProductForDetail = null }
        )
      }
    }
  }
}
