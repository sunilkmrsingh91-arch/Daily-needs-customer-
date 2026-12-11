package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.SampleData
import com.example.model.Product
import com.example.ui.components.ProductCard
import com.example.ui.theme.DarkText
import com.example.ui.theme.GreenLight
import com.example.ui.theme.GreenPrimary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoriesScreen(
  initialCategory: String?,
  cartMap: Map<String, Int>,
  onAddToCart: (Product) -> Unit,
  onIncrement: (Product) -> Unit,
  onDecrement: (Product) -> Unit,
  onProductClick: (Product) -> Unit
) {
  var selectedCategory by remember { mutableStateOf(initialCategory) }

  val categoryEmojis = mapOf(
    "Grocery" to "🌾",
    "Snacks" to "🍟",
    "Biscuits" to "🍪",
    "Dairy Products" to "🥛",
    "Beverages" to "☕",
    "Fruits & Vegetables" to "🍎",
    "Personal Care" to "🧼",
    "Household Items" to "✨",
    "Bakery" to "🍞",
    "Chocolates" to "🍫"
  )

  Column(
    modifier = Modifier
      .fillMaxSize()
      .background(MaterialTheme.colorScheme.background)
  ) {
    TopAppBar(
      title = {
        Text(
          text = selectedCategory ?: "All Categories",
          fontWeight = FontWeight.Bold,
          color = DarkText
        )
      },
      navigationIcon = {
        if (selectedCategory != null) {
          IconButton(onClick = { selectedCategory = null }) {
            Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Back")
          }
        }
      },
      colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
    )

    if (selectedCategory == null) {
      // Grid of all 10 categories
      LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.padding(bottom = 80.dp)
      ) {
        items(SampleData.categories) { cat ->
          Card(
            onClick = { selectedCategory = cat },
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
          ) {
            Column(
              modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
              horizontalAlignment = Alignment.CenterHorizontally
            ) {
              Box(
                modifier = Modifier
                  .size(64.dp)
                  .background(GreenLight, RoundedCornerShape(16.dp)),
                contentAlignment = Alignment.Center
              ) {
                Text(
                  text = categoryEmojis[cat] ?: "📦",
                  fontSize = 32.sp
                )
              }
              Spacer(modifier = Modifier.height(12.dp))
              Text(
                text = cat,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                color = DarkText,
                textAlign = TextAlign.Center
              )
              Spacer(modifier = Modifier.height(4.dp))
              val count = SampleData.products.count { it.category == cat }
              Text(
                text = "$count items",
                fontSize = 11.sp,
                color = androidx.compose.ui.graphics.Color.Gray
              )
            }
          }
        }
      }
    } else {
      // Products in selected category
      val filteredProducts = SampleData.products.filter { it.category == selectedCategory }
      LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.padding(bottom = 80.dp)
      ) {
        items(filteredProducts) { product ->
          ProductCard(
            product = product,
            cartQuantity = cartMap[product.id] ?: 0,
            onAddToCart = { onAddToCart(product) },
            onIncrement = { onIncrement(product) },
            onDecrement = { onDecrement(product) },
            onClick = { onProductClick(product) }
          )
        }
      }
    }
  }
}
