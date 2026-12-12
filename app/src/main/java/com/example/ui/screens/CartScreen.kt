package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.CartItem
import com.example.model.Order
import com.example.ui.theme.*
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(
  cartItems: List<CartItem>,
  selectedDeliveryAddress: String,
  onIncrement: (CartItem) -> Unit,
  onDecrement: (CartItem) -> Unit,
  onRemove: (CartItem) -> Unit,
  onCheckoutSuccess: (Order) -> Unit,
  onExploreClicked: () -> Unit
) {
  var showSuccessDialog by remember { mutableStateOf(false) }
  var placedOrder: Order? by remember { mutableStateOf(null) }

  val subtotal = cartItems.sumOf { it.product.price * it.quantity }
  val deliveryFee = if (subtotal > 199 || subtotal == 0.0) 0.0 else 25.0
  val handlingFee = if (cartItems.isEmpty()) 0.0 else 5.0
  val grandTotal = subtotal + deliveryFee + handlingFee

  Column(
    modifier = Modifier
      .fillMaxSize()
      .background(MaterialTheme.colorScheme.background)
  ) {
    TopAppBar(
      title = {
        Text(
          text = "My Shopping Cart (${cartItems.sumOf { it.quantity }})",
          fontWeight = FontWeight.Bold,
          color = DarkText
        )
      },
      colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
    )

    if (cartItems.isEmpty()) {
      Box(
        modifier = Modifier
          .fillMaxSize()
          .padding(32.dp),
        contentAlignment = Alignment.Center
      ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
          Box(
            modifier = Modifier
              .size(90.dp)
              .background(GreenLight, CircleShape),
            contentAlignment = Alignment.Center
          ) {
            Icon(
              imageVector = Icons.Default.ShoppingBag,
              contentDescription = "Empty Cart",
              tint = GreenPrimary,
              modifier = Modifier.size(44.dp)
            )
          }
          Spacer(modifier = Modifier.height(16.dp))
          Text(
            text = "Your cart is empty!",
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            color = DarkText
          )
          Spacer(modifier = Modifier.height(8.dp))
          Text(
            text = "Add fresh groceries, fruits, and snacks to start shopping.",
            color = Color.Gray,
            fontSize = 13.sp,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
          )
          Spacer(modifier = Modifier.height(24.dp))
          Button(
            onClick = onExploreClicked,
            colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
            shape = RoundedCornerShape(12.dp)
          ) {
            Text(text = "Explore Products", fontWeight = FontWeight.Bold)
          }
        }
      }
    } else {
      Box(
        modifier = Modifier
          .fillMaxSize()
          .weight(1f)
      ) {
        LazyColumn(
          contentPadding = PaddingValues(16.dp),
          verticalArrangement = Arrangement.spacedBy(10.dp),
          modifier = Modifier.padding(bottom = 160.dp)
        ) {
          // Delivery address preview card in cart
          item {
            Card(
              shape = RoundedCornerShape(12.dp),
              colors = CardDefaults.cardColors(containerColor = GreenLight),
              modifier = Modifier.fillMaxWidth()
            ) {
              Row(
                modifier = Modifier.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
              ) {
                Icon(Icons.Default.LocationOn, contentDescription = "Location", tint = GreenPrimary)
                Spacer(modifier = Modifier.width(8.dp))
                Column(modifier = Modifier.weight(1f)) {
                  Text(text = "Delivering to:", fontSize = 11.sp, color = Color.Gray)
                  Text(text = selectedDeliveryAddress, fontWeight = FontWeight.SemiBold, fontSize = 12.sp, color = DarkText, maxLines = 2)
                }
              }
            }
          }

          items(cartItems) { item ->
            Card(
              shape = RoundedCornerShape(12.dp),
              colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
              elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
              Row(
                modifier = Modifier
                  .fillMaxWidth()
                  .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
              ) {
                Box(
                  modifier = Modifier
                    .size(60.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(GreenLight),
                  contentAlignment = Alignment.Center
                ) {
                  Text(text = item.product.imageEmoji, fontSize = 28.sp)
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                  Text(
                    text = item.product.name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    color = DarkText,
                    maxLines = 1
                  )
                  Spacer(modifier = Modifier.height(2.dp))
                  Text(
                    text = item.product.unit,
                    fontSize = 12.sp,
                    color = Color.Gray
                  )
                  Spacer(modifier = Modifier.height(4.dp))
                  Text(
                    text = "₹${(item.product.price * item.quantity).toInt()}",
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    color = GreenPrimary
                  )
                }

                Column(
                  horizontalAlignment = Alignment.End
                ) {
                  IconButton(
                    onClick = { onRemove(item) },
                    modifier = Modifier.size(28.dp)
                  ) {
                    Icon(
                      imageVector = Icons.Default.Delete,
                      contentDescription = "Remove",
                      tint = ErrorRed,
                      modifier = Modifier.size(18.dp)
                    )
                  }

                  Spacer(modifier = Modifier.height(4.dp))

                  Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                      .background(GreenLight, RoundedCornerShape(8.dp))
                      .padding(horizontal = 4.dp, vertical = 2.dp)
                  ) {
                    IconButton(
                      onClick = { onDecrement(item) },
                      modifier = Modifier.size(24.dp)
                    ) {
                      Text(text = "-", fontWeight = FontWeight.Bold, color = GreenPrimary)
                    }
                    Text(
                      text = "${item.quantity}",
                      fontWeight = FontWeight.Bold,
                      fontSize = 12.sp,
                      modifier = Modifier.padding(horizontal = 4.dp)
                    )
                    IconButton(
                      onClick = { onIncrement(item) },
                      modifier = Modifier.size(24.dp)
                    ) {
                      Text(text = "+", fontWeight = FontWeight.Bold, color = GreenPrimary)
                    }
                  }
                }
              }
            }
          }
        }

        // Bottom Bill Summary & Checkout Button
        Surface(
          modifier = Modifier
            .align(Alignment.BottomCenter)
            .fillMaxWidth(),
          color = MaterialTheme.colorScheme.surface,
          tonalElevation = 8.dp,
          shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp)
        ) {
          Column(
            modifier = Modifier
              .fillMaxWidth()
              .padding(16.dp)
          ) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween
            ) {
              Text(text = "Item Total", fontSize = 13.sp, color = Color.Gray)
              Text(text = "₹${subtotal.toInt()}", fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
            }
            Spacer(modifier = Modifier.height(4.dp))
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween
            ) {
              Text(text = "Delivery Fee", fontSize = 13.sp, color = Color.Gray)
              Text(
                text = if (deliveryFee == 0.0) "FREE" else "₹25",
                fontWeight = FontWeight.SemiBold,
                fontSize = 13.sp,
                color = if (deliveryFee == 0.0) GreenPrimary else DarkText
              )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween
            ) {
              Text(text = "Handling Charge", fontSize = 13.sp, color = Color.Gray)
              Text(text = "₹5", fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
            }
            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp), color = GrayBorder)
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween
            ) {
              Text(text = "Grand Total", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = DarkText)
              Text(text = "₹${grandTotal.toInt()}", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = GreenPrimary)
            }
            Spacer(modifier = Modifier.height(12.dp))
            Button(
              onClick = {
                val orderId = "DN-" + (10000..99999).random()
                val dateFormat = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault())
                val dateStr = dateFormat.format(Date())
                val newOrder = Order(
                  orderId = orderId,
                  date = dateStr,
                  items = cartItems.toList(),
                  totalAmount = grandTotal,
                  deliveryAddress = selectedDeliveryAddress,
                  status = "Order Placed"
                )
                placedOrder = newOrder
                onCheckoutSuccess(newOrder)
                showSuccessDialog = true
              },
              modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
              colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
              shape = RoundedCornerShape(12.dp)
            ) {
              Text(text = "Proceed to Checkout • ₹${grandTotal.toInt()}", fontSize = 15.sp, fontWeight = FontWeight.Bold)
            }
          }
        }
      }
    }
  }

  // Order Success Dialog
  if (showSuccessDialog && placedOrder != null) {
    AlertDialog(
      onDismissRequest = { showSuccessDialog = false },
      confirmButton = {
        Button(
          onClick = { showSuccessDialog = false },
          colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary)
        ) {
          Text("View Orders")
        }
      },
      title = {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
          Text(text = "🎉", fontSize = 48.sp)
          Spacer(modifier = Modifier.height(8.dp))
          Text(text = "Order Placed Successfully!", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = DarkText)
        }
      },
      text = {
        Column(modifier = Modifier.fillMaxWidth()) {
          Text(
            text = "Order ID: ${placedOrder?.orderId}",
            fontWeight = FontWeight.SemiBold,
            fontSize = 14.sp,
            color = GreenDark
          )
          Spacer(modifier = Modifier.height(4.dp))
          Text(
            text = "Delivery Time Will Be Confirmed. Delivering to: ${placedOrder?.deliveryAddress}",
            fontSize = 13.sp,
            color = Color.Gray
          )
          Spacer(modifier = Modifier.height(8.dp))
          Text(
            text = "Total Paid: ₹${placedOrder?.totalAmount?.toInt()}",
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp,
            color = DarkText
          )
        }
      }
    )
  }
}
