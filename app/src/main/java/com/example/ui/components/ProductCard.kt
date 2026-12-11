package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.Product
import com.example.ui.theme.AccentOrange
import com.example.ui.theme.DarkText
import com.example.ui.theme.GreenLight
import com.example.ui.theme.GreenPrimary

@Composable
fun ProductCard(
  product: Product,
  cartQuantity: Int,
  onAddToCart: () -> Unit,
  onIncrement: () -> Unit,
  onDecrement: () -> Unit,
  onClick: () -> Unit
) {
  Card(
    modifier = Modifier
      .width(165.dp)
      .padding(4.dp)
      .clickable { onClick() },
    shape = RoundedCornerShape(12.dp),
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(10.dp)
    ) {
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .height(100.dp)
          .clip(RoundedCornerShape(8.dp))
          .background(GreenLight),
        contentAlignment = Alignment.Center
      ) {
        Text(
          text = product.imageEmoji,
          fontSize = 42.sp
        )
        if (product.mrp > product.price) {
          val discount = ((product.mrp - product.price) / product.mrp * 100).toInt()
          Surface(
            color = AccentOrange,
            shape = RoundedCornerShape(topStart = 8.dp, bottomEnd = 8.dp),
            modifier = Modifier.align(Alignment.TopStart)
          ) {
            Text(
              text = "$discount% OFF",
              color = Color.White,
              fontSize = 10.sp,
              fontWeight = FontWeight.Bold,
              modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
            )
          }
        }
      }

      Spacer(modifier = Modifier.height(8.dp))

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Text(
          text = product.unit,
          style = MaterialTheme.typography.bodySmall,
          color = Color.Gray,
          fontSize = 11.sp
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
          Icon(
            imageVector = Icons.Default.Star,
            contentDescription = "Rating",
            tint = AccentOrange,
            modifier = Modifier.size(12.dp)
          )
          Spacer(modifier = Modifier.width(2.dp))
          Text(
            text = "${product.rating}",
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.Bold,
            fontSize = 11.sp
          )
        }
      }

      Spacer(modifier = Modifier.height(4.dp))

      Text(
        text = product.name,
        style = MaterialTheme.typography.bodyMedium,
        fontWeight = FontWeight.SemiBold,
        maxLines = 2,
        overflow = TextOverflow.Ellipsis,
        color = DarkText,
        fontSize = 13.sp,
        modifier = Modifier.height(36.dp)
      )

      Spacer(modifier = Modifier.height(6.dp))

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Column {
          Text(
            text = "₹${product.price.toInt()}",
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp,
            color = GreenPrimary
          )
          if (product.mrp > product.price) {
            Text(
              text = "₹${product.mrp.toInt()}",
              textDecoration = TextDecoration.LineThrough,
              fontSize = 10.sp,
              color = Color.Gray
            )
          }
        }

        if (cartQuantity == 0) {
          Button(
            onClick = onAddToCart,
            colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
            modifier = Modifier.height(32.dp),
            shape = RoundedCornerShape(8.dp)
          ) {
            Text(text = "ADD", fontSize = 11.sp, fontWeight = FontWeight.Bold)
          }
        } else {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
              .background(GreenLight, RoundedCornerShape(8.dp))
              .padding(horizontal = 4.dp, vertical = 2.dp)
          ) {
            IconButton(
              onClick = onDecrement,
              modifier = Modifier.size(24.dp)
            ) {
              Text(text = "-", fontWeight = FontWeight.Bold, color = GreenPrimary)
            }
            Text(
              text = "$cartQuantity",
              fontWeight = FontWeight.Bold,
              fontSize = 12.sp,
              modifier = Modifier.padding(horizontal = 4.dp)
            )
            IconButton(
              onClick = onIncrement,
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
