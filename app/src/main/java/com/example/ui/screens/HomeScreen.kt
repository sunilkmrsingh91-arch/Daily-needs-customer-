package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.SampleData
import com.example.model.AddressItem
import com.example.model.Product
import com.example.ui.components.LocationBottomSheet
import com.example.ui.components.ProductCard
import com.example.ui.theme.*

@Composable
fun HomeScreen(
  cartMap: Map<String, Int>,
  selectedDeliveryAddress: String,
  savedAddresses: List<AddressItem>,
  onAddressChanged: (String) -> Unit,
  onSaveNewAddress: (AddressItem) -> Unit,
  onDeleteAddress: (String) -> Unit,
  onAddToCart: (Product) -> Unit,
  onIncrement: (Product) -> Unit,
  onDecrement: (Product) -> Unit,
  onCategorySelected: (String) -> Unit,
  onSearchClicked: () -> Unit,
  onProductClick: (Product) -> Unit
) {
  val scrollState = rememberScrollState()
  var showLocationModal by remember { mutableStateOf(false) }

  Column(
    modifier = Modifier
      .fillMaxSize()
      .background(MaterialTheme.colorScheme.background)
      .verticalScroll(scrollState)
      .padding(bottom = 80.dp)
  ) {
    // Top Bar: Location & Cart
    Surface(
      color = MaterialTheme.colorScheme.surface,
      tonalElevation = 2.dp,
      modifier = Modifier.fillMaxWidth()
    ) {
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .clickable { showLocationModal = true }
          .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          modifier = Modifier.weight(1f)
        ) {
          Box(
            modifier = Modifier
              .size(36.dp)
              .background(GreenLight, CircleShape),
            contentAlignment = Alignment.Center
          ) {
            Icon(
              imageVector = Icons.Default.LocationOn,
              contentDescription = "Location",
              tint = GreenPrimary,
              modifier = Modifier.size(20.dp)
            )
          }
          Spacer(modifier = Modifier.width(8.dp))
          Column(modifier = Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Text(
                text = "Delivery Time Will Be Confirmed",
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                color = GreenDark
              )
              Icon(
                imageVector = Icons.Default.KeyboardArrowDown,
                contentDescription = "Change Location",
                tint = GreenPrimary,
                modifier = Modifier.size(16.dp)
              )
            }
            Spacer(modifier = Modifier.height(2.dp))
            Text(
              text = selectedDeliveryAddress,
              fontSize = 11.sp,
              color = Color.Gray,
              maxLines = 1
            )
          }
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
          Surface(
            color = GreenLight,
            shape = CircleShape,
            modifier = Modifier.size(38.dp)
          ) {
            Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
              Text(text = "🛒", fontSize = 18.sp)
            }
          }
        }
      }
    }

    // Search Bar
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .padding(16.dp)
        .clip(RoundedCornerShape(12.dp))
        .background(Color.White)
        .clickable { onSearchClicked() }
        .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth()
      ) {
        Icon(
          imageVector = Icons.Default.Search,
          contentDescription = "Search",
          tint = GreenPrimary
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(
          text = "Search 'Aata, Milk, Fruits, Chocolate...'",
          color = Color.Gray,
          fontSize = 14.sp
        )
      }
    }

    // Promotional Banner
    Card(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 16.dp)
        .height(150.dp),
      shape = RoundedCornerShape(16.dp),
      colors = CardDefaults.cardColors(containerColor = GreenDark)
    ) {
      Box(
        modifier = Modifier
          .fillMaxSize()
          .background(
            Brush.horizontalGradient(
              colors = listOf(GreenDark, GreenPrimary)
            )
          )
          .padding(16.dp)
      ) {
        Column(
          modifier = Modifier.fillMaxHeight(),
          verticalArrangement = Arrangement.Center
        ) {
          Surface(
            color = AccentOrange,
            shape = RoundedCornerShape(4.dp)
          ) {
            Text(
              text = "DAILY NEEDS HEAD OFFICE • ROHTAS",
              color = White,
              fontSize = 10.sp,
              fontWeight = FontWeight.Bold,
              modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
            )
          }
          Spacer(modifier = Modifier.height(8.dp))
          Text(
            text = "Fresh Vegetables &\nGroceries in Rohtas & Bihar",
            color = White,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
          )
          Spacer(modifier = Modifier.height(4.dp))
          Text(
            text = "Use code: DAILY20 • Flat 20% OFF",
            color = GreenLight,
            fontSize = 12.sp
          )
        }
      }
    }

    Spacer(modifier = Modifier.height(20.dp))

    // Categories Section
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 16.dp),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Text(
        text = "Explore Categories",
        fontWeight = FontWeight.Bold,
        fontSize = 18.sp,
        color = DarkText
      )
    }

    Spacer(modifier = Modifier.height(12.dp))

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

    LazyRow(
      contentPadding = PaddingValues(horizontal = 12.dp),
      horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
      items(SampleData.categories) { cat ->
        Column(
          horizontalAlignment = Alignment.CenterHorizontally,
          modifier = Modifier
            .width(76.dp)
            .clickable { onCategorySelected(cat) }
        ) {
          Box(
            modifier = Modifier
              .size(64.dp)
              .background(GreenLight, RoundedCornerShape(16.dp)),
            contentAlignment = Alignment.Center
          ) {
            Text(
              text = categoryEmojis[cat] ?: "📦",
              fontSize = 28.sp
            )
          }
          Spacer(modifier = Modifier.height(6.dp))
          Text(
            text = cat,
            fontSize = 11.sp,
            fontWeight = FontWeight.Medium,
            color = DarkText,
            maxLines = 1,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
          )
        }
      }
    }

    Spacer(modifier = Modifier.height(24.dp))

    // Best Sellers Section
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 16.dp),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Text(
        text = "🔥 Best Selling Products",
        fontWeight = FontWeight.Bold,
        fontSize = 18.sp,
        color = DarkText
      )
    }

    Spacer(modifier = Modifier.height(10.dp))

    LazyRow(
      contentPadding = PaddingValues(horizontal = 12.dp),
      horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
      items(SampleData.products.filter { it.isBestSeller }) { product ->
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

    Spacer(modifier = Modifier.height(24.dp))

    // Special Offers Section
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 16.dp),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Text(
        text = "⚡ Special Discounts & Offers",
        fontWeight = FontWeight.Bold,
        fontSize = 18.sp,
        color = DarkText
      )
    }

    Spacer(modifier = Modifier.height(10.dp))

    LazyRow(
      contentPadding = PaddingValues(horizontal = 12.dp),
      horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
      items(SampleData.products.filter { it.isSpecialOffer || it.mrp > it.price }) { product ->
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

    Spacer(modifier = Modifier.height(24.dp))

    // All Popular Products Grid Header
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 16.dp),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Text(
        text = "🌿 All Daily Needs",
        fontWeight = FontWeight.Bold,
        fontSize = 18.sp,
        color = DarkText
      )
    }

    Spacer(modifier = Modifier.height(10.dp))

    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 12.dp),
      verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
      val chunkedProducts = SampleData.products.chunked(2)
      for (rowProducts in chunkedProducts) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween
        ) {
          for (product in rowProducts) {
            Box(modifier = Modifier.weight(1f)) {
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
          if (rowProducts.size == 1) {
            Spacer(modifier = Modifier.weight(1f))
          }
        }
      }
    }
  }

  if (showLocationModal) {
    LocationBottomSheet(
      currentSelectedAddress = selectedDeliveryAddress,
      savedAddresses = savedAddresses,
      onSelectAddress = { newAddr ->
        onAddressChanged(newAddr)
      },
      onSaveNewAddress = { newAddr ->
        onSaveNewAddress(newAddr)
      },
      onDeleteAddress = { id ->
        onDeleteAddress(id)
      },
      onDismiss = { showLocationModal = false }
    )
  }
}
