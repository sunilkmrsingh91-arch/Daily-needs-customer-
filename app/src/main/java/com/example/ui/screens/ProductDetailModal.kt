package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.Product
import com.example.ui.theme.*

@Composable
fun ProductDetailModal(
  product: Product,
  cartQuantity: Int,
  onAddToCart: () -> Unit,
  onIncrement: () -> Unit,
  onDecrement: () -> Unit,
  onDismiss: () -> Unit
) {
  AlertDialog(
    onDismissRequest = onDismiss,
    confirmButton = {},
    title = {
      Column(modifier = Modifier.fillMaxWidth()) {
        Box(
          modifier = Modifier
            .fillMaxWidth()
            .height(140.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(GreenLight),
          contentAlignment = Alignment.Center
        ) {
          Text(text = product.imageEmoji, fontSize = 64.sp)
        }
      }
    },
    text = {
      Column(modifier = Modifier.fillMaxWidth()) {
        Spacer(modifier = Modifier.height(8.dp))
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Surface(
            color = GreenLight,
            shape = RoundedCornerShape(6.dp)
          ) {
            Text(
              text = product.category,
              color = GreenPrimary,
              fontSize = 11.sp,
              fontWeight = FontWeight.Bold,
              modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
            )
          }
          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(imageVector = Icons.Default.Star, contentDescription = "Rating", tint = AccentOrange, modifier = Modifier.size(16.dp))
            Spacer(modifier = Modifier.width(2.dp))
            Text(text = "${product.rating} (${product.reviewCount} reviews)", fontSize = 12.sp, fontWeight = FontWeight.Bold)
          }
        }

        Spacer(modifier = Modifier.height(8.dp))
        Text(text = product.name, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = DarkText)
        Spacer(modifier = Modifier.height(4.dp))
        Text(text = product.unit, fontSize = 13.sp, color = Color.Gray)
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = product.description, fontSize = 13.sp, color = DarkText)
        Spacer(modifier = Modifier.height(16.dp))

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Column {
            Text(text = "₹${product.price.toInt()}", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = GreenPrimary)
            if (product.mrp > product.price) {
              Text(text = "MRP ₹${product.mrp.toInt()}", textDecoration = TextDecoration.LineThrough, fontSize = 12.sp, color = Color.Gray)
            }
          }

          if (cartQuantity == 0) {
            Button(
              onClick = onAddToCart,
              colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
              shape = RoundedCornerShape(10.dp)
            ) {
              Text(text = "Add to Cart", fontWeight = FontWeight.Bold)
            }
          } else {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              modifier = Modifier
                .background(GreenLight, RoundedCornerShape(10.dp))
                .padding(horizontal = 8.dp, vertical = 4.dp)
            ) {
              IconButton(onClick = onDecrement, modifier = Modifier.size(32.dp)) {
                Text(text = "-", fontWeight = FontWeight.Bold, color = GreenPrimary, fontSize = 18.sp)
              }
              Text(text = "$cartQuantity", fontWeight = FontWeight.Bold, fontSize = 16.sp, modifier = Modifier.padding(horizontal = 12.dp))
              IconButton(onClick = onIncrement, modifier = Modifier.size(32.dp)) {
                Text(text = "+", fontWeight = FontWeight.Bold, color = GreenPrimary, fontSize = 18.sp)
              }
            }
          }
        }
      }
    }
  )
}
