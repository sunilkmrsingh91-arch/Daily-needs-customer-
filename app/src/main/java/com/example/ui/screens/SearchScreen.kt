package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.SampleData
import com.example.model.Product
import com.example.ui.components.ProductCard
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(
  cartMap: Map<String, Int>,
  onAddToCart: (Product) -> Unit,
  onIncrement: (Product) -> Unit,
  onDecrement: (Product) -> Unit,
  onProductClick: (Product) -> Unit
) {
  var searchQuery by remember { mutableStateOf("") }
  var selectedCategoryFilter by remember { mutableStateOf("All") }

  val categories = listOf("All") + SampleData.categories

  val filteredProducts = remember(searchQuery, selectedCategoryFilter) {
    var list = SampleData.products
    if (selectedCategoryFilter != "All") {
      list = list.filter { it.category.equals(selectedCategoryFilter, ignoreCase = true) }
    }
    if (searchQuery.isNotBlank()) {
      val query = searchQuery.trim().lowercase()
      list = list.filter {
        it.name.lowercase().contains(query) ||
          it.category.lowercase().contains(query) ||
          it.description.lowercase().contains(query) ||
          it.unit.lowercase().contains(query)
      }
    }
    list
  }

  Column(
    modifier = Modifier
      .fillMaxSize()
      .background(MaterialTheme.colorScheme.background)
  ) {
    // Top Search Bar
    Surface(
      color = MaterialTheme.colorScheme.surface,
      tonalElevation = 2.dp
    ) {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(16.dp)
      ) {
        OutlinedTextField(
          value = searchQuery,
          onValueChange = { searchQuery = it },
          placeholder = { Text("Search groceries, milk, fruits, snacks...") },
          leadingIcon = { Icon(imageVector = Icons.Default.Search, contentDescription = "Search", tint = GreenPrimary) },
          trailingIcon = {
            if (searchQuery.isNotEmpty()) {
              IconButton(onClick = { searchQuery = "" }) {
                Icon(imageVector = Icons.Default.Clear, contentDescription = "Clear")
              }
            }
          },
          modifier = Modifier.fillMaxWidth(),
          shape = RoundedCornerShape(12.dp),
          colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = GreenPrimary,
            unfocusedBorderColor = Color.LightGray
          ),
          singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Category Filter Chips
        LazyRow(
          horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          items(categories) { cat ->
            val isSelected = selectedCategoryFilter == cat
            FilterChip(
              selected = isSelected,
              onClick = { selectedCategoryFilter = cat },
              label = { Text(cat) },
              colors = FilterChipDefaults.filterChipColors(
                selectedContainerColor = GreenPrimary,
                selectedLabelColor = Color.White,
                containerColor = GreenLight,
                labelColor = DarkText
              )
            )
          }
        }
      }
    }

    // Results info
    if (searchQuery.isNotBlank() || selectedCategoryFilter != "All") {
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Text(
          text = "Found ${filteredProducts.size} results",
          fontSize = 13.sp,
          color = Color.Gray,
          fontWeight = FontWeight.Medium
        )
        if (searchQuery.isNotBlank() || selectedCategoryFilter != "All") {
          TextButton(onClick = {
            searchQuery = ""
            selectedCategoryFilter = "All"
          }) {
            Text("Clear All", color = GreenPrimary, fontSize = 12.sp)
          }
        }
      }
    }

    if (filteredProducts.isEmpty()) {
      Box(
        modifier = Modifier
          .fillMaxSize()
          .padding(32.dp),
        contentAlignment = Alignment.Center
      ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
          Text(text = "🔍", fontSize = 48.sp)
          Spacer(modifier = Modifier.height(12.dp))
          Text(
            text = "No products found for \"$searchQuery\"",
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            color = DarkText,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
          )
          Spacer(modifier = Modifier.height(8.dp))
          Text(
            text = "Try searching with another keyword or check category filters.",
            fontSize = 13.sp,
            color = Color.Gray,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
          )
          Spacer(modifier = Modifier.height(16.dp))
          Button(
            onClick = {
              searchQuery = ""
              selectedCategoryFilter = "All"
            },
            colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
            shape = RoundedCornerShape(10.dp)
          ) {
            Text("Reset Search")
          }
        }
      }
    } else {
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
