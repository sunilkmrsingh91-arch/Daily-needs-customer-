package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.Order
import com.example.model.UserProfile
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
  userProfile: UserProfile,
  orders: List<Order>,
  onUpdateUser: (UserProfile) -> Unit
) {
  var currentTab by remember { mutableStateOf("menu") } // "menu", "orders", "address", "help", "about", "login"
  var phoneInput by remember { mutableStateOf("") }
  var otpInput by remember { mutableStateOf("") }
  var isOtpSent by remember { mutableStateOf(false) }

  Column(
    modifier = Modifier
      .fillMaxSize()
      .background(MaterialTheme.colorScheme.background)
  ) {
    TopAppBar(
      title = {
        Text(
          text = when (currentTab) {
            "orders" -> "My Orders"
            "address" -> "My Delivery Addresses"
            "help" -> "Help & Support"
            "about" -> "About Daily Needs"
            "login" -> "Login / Register"
            else -> "My Profile"
          },
          fontWeight = FontWeight.Bold,
          color = DarkText
        )
      },
      navigationIcon = {
        if (currentTab != "menu") {
          IconButton(onClick = { currentTab = "menu" }) {
            Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Back")
          }
        }
      },
      colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
    )

    when (currentTab) {
      "login" -> {
        Column(
          modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
          horizontalAlignment = Alignment.CenterHorizontally,
          verticalArrangement = Arrangement.Center
        ) {
          Box(
            modifier = Modifier
              .size(80.dp)
              .background(GreenLight, CircleShape),
            contentAlignment = Alignment.Center
          ) {
            Text(text = "🛒", fontSize = 36.sp)
          }
          Spacer(modifier = Modifier.height(16.dp))
          Text(text = "Welcome to Daily Needs", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = DarkText)
          Spacer(modifier = Modifier.height(4.dp))
          Text(text = "Enter your phone number to sign in", fontSize = 13.sp, color = Color.Gray)
          Spacer(modifier = Modifier.height(24.dp))

          if (!isOtpSent) {
            OutlinedTextField(
              value = phoneInput,
              onValueChange = { phoneInput = it },
              placeholder = { Text("Enter 10-digit mobile number") },
              leadingIcon = { Text("+91 ", fontWeight = FontWeight.Bold, modifier = Modifier.padding(start = 12.dp)) },
              modifier = Modifier.fillMaxWidth(),
              shape = RoundedCornerShape(12.dp),
              singleLine = true
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(
              onClick = { if (phoneInput.length >= 10) isOtpSent = true },
              modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
              colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
              shape = RoundedCornerShape(12.dp)
            ) {
              Text(text = "Continue", fontWeight = FontWeight.Bold)
            }
          } else {
            OutlinedTextField(
              value = otpInput,
              onValueChange = { otpInput = it },
              placeholder = { Text("Enter 4-digit OTP (e.g. 1234)") },
              modifier = Modifier.fillMaxWidth(),
              shape = RoundedCornerShape(12.dp),
              singleLine = true
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(
              onClick = {
                onUpdateUser(userProfile.copy(phone = "+91 $phoneInput", isLoggedIn = true))
                currentTab = "menu"
              },
              modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
              colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
              shape = RoundedCornerShape(12.dp)
            ) {
              Text(text = "Verify & Login", fontWeight = FontWeight.Bold)
            }
          }
        }
      }

      "orders" -> {
        if (orders.isEmpty()) {
          Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text(text = "No past orders found.", color = Color.Gray)
          }
        } else {
          LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.padding(bottom = 80.dp)
          ) {
            items(orders) { order ->
              Card(
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
              ) {
                Column(modifier = Modifier.padding(16.dp)) {
                  Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                  ) {
                    Text(text = order.orderId, fontWeight = FontWeight.Bold, fontSize = 15.sp, color = GreenDark)
                    Surface(
                      color = GreenLight,
                      shape = RoundedCornerShape(6.dp)
                    ) {
                      Text(
                        text = order.status,
                        color = GreenPrimary,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                      )
                    }
                  }
                  Spacer(modifier = Modifier.height(4.dp))
                  Text(text = order.date, fontSize = 12.sp, color = Color.Gray)
                  Spacer(modifier = Modifier.height(8.dp))
                  Text(text = "${order.items.size} items • Total: ₹${order.totalAmount.toInt()}", fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                  Spacer(modifier = Modifier.height(4.dp))
                  Text(text = "Delivery to: ${order.deliveryAddress}", fontSize = 12.sp, color = Color.Gray, maxLines = 1)
                }
              }
            }
          }
        }
      }

      "address" -> {
        Column(
          modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
        ) {
          Card(
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            modifier = Modifier.fillMaxWidth()
          ) {
            Row(
              modifier = Modifier.padding(16.dp),
              verticalAlignment = Alignment.CenterVertically
            ) {
              Icon(imageVector = Icons.Default.Home, contentDescription = "Home", tint = GreenPrimary)
              Spacer(modifier = Modifier.width(12.dp))
              Column(modifier = Modifier.weight(1f)) {
                Text(text = "Home Address", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(2.dp))
                Text(text = userProfile.address, fontSize = 12.sp, color = Color.Gray)
              }
            }
          }
        }
      }

      "help" -> {
        Column(
          modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
        ) {
          Card(
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            modifier = Modifier.fillMaxWidth()
          ) {
            Column(modifier = Modifier.padding(16.dp)) {
              Text(text = "Customer Support", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = DarkText)
              Spacer(modifier = Modifier.height(8.dp))
              Text(text = "📞 Call us: +91 1800-DAILY-NEEDS", fontSize = 13.sp, color = Color.Gray)
              Spacer(modifier = Modifier.height(4.dp))
              Text(text = "💬 WhatsApp Support: +91 98765 00000", fontSize = 13.sp, color = Color.Gray)
              Spacer(modifier = Modifier.height(4.dp))
              Text(text = "✉️ Email: support@dailyneeds.com", fontSize = 13.sp, color = Color.Gray)
            }
          }
        }
      }

      "about" -> {
        Column(
          modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
          horizontalAlignment = Alignment.CenterHorizontally
        ) {
          Box(
            modifier = Modifier
              .size(90.dp)
              .background(GreenLight, CircleShape),
            contentAlignment = Alignment.Center
          ) {
            Text(text = "🛒🌿", fontSize = 40.sp)
          }
          Spacer(modifier = Modifier.height(16.dp))
          Text(text = "Daily Needs", fontWeight = FontWeight.Bold, fontSize = 24.sp, color = DarkText)
          Text(text = "Version 0.0.1", fontSize = 12.sp, color = Color.Gray)
          Spacer(modifier = Modifier.height(12.dp))
          Text(
            text = "हर दिन की जरूरत, अब आपके मोबाइल पर।",
            fontWeight = FontWeight.Medium,
            fontSize = 15.sp,
            color = GreenPrimary,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
          )
          Spacer(modifier = Modifier.height(16.dp))
          Text(
            text = "Daily Needs is your premium Indian online grocery shopping app providing 10-minute delivery of fresh groceries, snacks, dairy, fruits, vegetables, and household essentials.",
            fontSize = 13.sp,
            color = Color.Gray,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
          )
        }
      }

      else -> {
        // Main Profile Menu
        Column(
          modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .padding(bottom = 80.dp)
        ) {
          // User Card
          Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            modifier = Modifier.fillMaxWidth()
          ) {
            Row(
              modifier = Modifier.padding(16.dp),
              verticalAlignment = Alignment.CenterVertically
            ) {
              Box(
                modifier = Modifier
                  .size(54.dp)
                  .background(GreenLight, CircleShape),
                contentAlignment = Alignment.Center
              ) {
                Text(text = "👤", fontSize = 26.sp)
              }
              Spacer(modifier = Modifier.width(16.dp))
              Column(modifier = Modifier.weight(1f)) {
                Text(text = userProfile.name, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = DarkText)
                Spacer(modifier = Modifier.height(2.dp))
                Text(text = userProfile.phone, fontSize = 13.sp, color = Color.Gray)
                Text(text = userProfile.email, fontSize = 12.sp, color = Color.Gray)
              }
            }
          }

          Spacer(modifier = Modifier.height(16.dp))

          // Menu Options
          val menuOptions = listOf(
            Triple("My Orders", Icons.Default.ShoppingBag, "orders"),
            Triple("Delivery Addresses", Icons.Default.Home, "address"),
            Triple("Help & Support", Icons.Default.Help, "help"),
            Triple("About Daily Needs", Icons.Default.Info, "about")
          )

          for (opt in menuOptions) {
            Card(
              onClick = { currentTab = opt.third },
              shape = RoundedCornerShape(12.dp),
              colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
              modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp)
            ) {
              Row(
                modifier = Modifier
                  .fillMaxWidth()
                  .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
              ) {
                Icon(imageVector = opt.second, contentDescription = opt.first, tint = GreenPrimary)
                Spacer(modifier = Modifier.width(16.dp))
                Text(text = opt.first, fontWeight = FontWeight.SemiBold, fontSize = 14.sp, color = DarkText, modifier = Modifier.weight(1f))
                Icon(imageVector = Icons.Default.ChevronRight, contentDescription = "Go", tint = Color.Gray)
              }
            }
          }

          Spacer(modifier = Modifier.height(16.dp))

          // Logout / Login button
          Button(
            onClick = {
              if (userProfile.isLoggedIn) {
                onUpdateUser(userProfile.copy(isLoggedIn = false))
                currentTab = "login"
              } else {
                currentTab = "login"
              }
            },
            modifier = Modifier
              .fillMaxWidth()
              .height(48.dp),
            colors = ButtonDefaults.buttonColors(containerColor = if (userProfile.isLoggedIn) Color(0xFFFEE2E2) else GreenPrimary),
            shape = RoundedCornerShape(12.dp)
          ) {
            Text(
              text = if (userProfile.isLoggedIn) "Logout" else "Login / Register",
              color = if (userProfile.isLoggedIn) ErrorRed else White,
              fontWeight = FontWeight.Bold
            )
          }
        }
      }
    }
  }
}
