package com.example.ui.components

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.example.model.AddressItem
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LocationBottomSheet(
  currentSelectedAddress: String,
  savedAddresses: List<AddressItem>,
  onSelectAddress: (String) -> Unit,
  onSaveNewAddress: (AddressItem) -> Unit,
  onDeleteAddress: (String) -> Unit,
  onDismiss: () -> Unit
) {
  var subView by remember { mutableStateOf("main") } // "main", "add", "search"
  var searchQuery by remember { mutableStateOf("") }
  val context = LocalContext.current

  // Form state for new address
  var fullName by remember { mutableStateOf("") }
  var phone by remember { mutableStateOf("") }
  var houseNumber by remember { mutableStateOf("") }
  var street by remember { mutableStateOf("") }
  var landmark by remember { mutableStateOf("") }
  var city by remember { mutableStateOf("") }
  var district by remember { mutableStateOf("Rohtas") }
  var state by remember { mutableStateOf("Bihar") }
  var pinCode by remember { mutableStateOf("") }
  var addressType by remember { mutableStateOf("Home") }

  val locationPermissionLauncher = rememberLauncherForActivityResult(
    contract = ActivityResultContracts.RequestPermission()
  ) { isGranted ->
    if (isGranted) {
      // GPS Location acquired successfully -> Set to current GPS location simulation in Rohtas / Bihar
      onSelectAddress("Maliabag, Chhitni, Rohtas, Bihar (GPS Detected)")
      onDismiss()
    } else {
      onSelectAddress("Maliabag, Chhitni, Rohtas, Bihar")
      onDismiss()
    }
  }

  ModalBottomSheet(
    onDismissRequest = onDismiss,
    containerColor = MaterialTheme.colorScheme.surface
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(20.dp)
        .navigationBarsPadding()
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Text(
          text = when (subView) {
            "add" -> "Add New Delivery Address"
            "search" -> "Search Location"
            else -> "Choose Delivery Location"
          },
          fontWeight = FontWeight.Bold,
          fontSize = 18.sp,
          color = DarkText
        )
        if (subView != "main") {
          TextButton(onClick = { subView = "main" }) {
            Text("Back", color = GreenPrimary)
          }
        }
      }

      Spacer(modifier = Modifier.height(16.dp))

      when (subView) {
        "add" -> {
          LazyColumn(
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier
              .fillMaxWidth()
              .height(450.dp)
          ) {
            item {
              OutlinedTextField(
                value = fullName,
                onValueChange = { fullName = it },
                label = { Text("Full Name") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                singleLine = true
              )
            }
            item {
              OutlinedTextField(
                value = phone,
                onValueChange = { phone = it },
                label = { Text("Mobile Number") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                singleLine = true
              )
            }
            item {
              OutlinedTextField(
                value = houseNumber,
                onValueChange = { houseNumber = it },
                label = { Text("House / Building Number") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                singleLine = true
              )
            }
            item {
              OutlinedTextField(
                value = street,
                onValueChange = { street = it },
                label = { Text("Street / Area / Village") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                singleLine = true
              )
            }
            item {
              OutlinedTextField(
                value = landmark,
                onValueChange = { landmark = it },
                label = { Text("Landmark (Optional)") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                singleLine = true
              )
            }
            item {
              Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                  value = city,
                  onValueChange = { city = it },
                  label = { Text("Village / City") },
                  modifier = Modifier.weight(1f),
                  shape = RoundedCornerShape(10.dp),
                  singleLine = true
                )
                OutlinedTextField(
                  value = pinCode,
                  onValueChange = { pinCode = it },
                  label = { Text("PIN Code") },
                  modifier = Modifier.weight(1f),
                  shape = RoundedCornerShape(10.dp),
                  singleLine = true
                )
              }
            }
            item {
              Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                  value = district,
                  onValueChange = { district = it },
                  label = { Text("District") },
                  modifier = Modifier.weight(1f),
                  shape = RoundedCornerShape(10.dp),
                  singleLine = true
                )
                OutlinedTextField(
                  value = state,
                  onValueChange = { state = it },
                  label = { Text("State") },
                  modifier = Modifier.weight(1f),
                  shape = RoundedCornerShape(10.dp),
                  singleLine = true
                )
              }
            }
            item {
              Spacer(modifier = Modifier.height(8.dp))
              Button(
                onClick = {
                  if (houseNumber.isNotBlank() && street.isNotBlank() && city.isNotBlank()) {
                    val newAddr = AddressItem(
                      id = "addr_" + System.currentTimeMillis(),
                      fullName = if (fullName.isBlank()) "Customer" else fullName,
                      phone = if (phone.isBlank()) "+91 9876543210" else phone,
                      houseNumber = houseNumber,
                      street = street,
                      landmark = landmark,
                      city = city,
                      district = district,
                      state = state,
                      pinCode = pinCode,
                      addressType = addressType,
                      isDefault = false
                    )
                    onSaveNewAddress(newAddr)
                    onSelectAddress(newAddr.getFormattedAddress())
                    onDismiss()
                  }
                },
                modifier = Modifier
                  .fillMaxWidth()
                  .height(48.dp),
                colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
                shape = RoundedCornerShape(10.dp)
              ) {
                Text("Save Address & Deliver Here", fontWeight = FontWeight.Bold)
              }
            }
          }
        }

        "search" -> {
          Column {
            OutlinedTextField(
              value = searchQuery,
              onValueChange = { searchQuery = it },
              placeholder = { Text("Search area, pincode (e.g. Chhitni, Rohtas)") },
              leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search", tint = GreenPrimary) },
              modifier = Modifier.fillMaxWidth(),
              shape = RoundedCornerShape(10.dp),
              singleLine = true
            )
            Spacer(modifier = Modifier.height(16.dp))
            val matchedLocations = listOf(
              "Maliabag, Chhitni, Rohtas, Bihar - 821301",
              "Chhitni Main Market, Rohtas, Bihar - 821301",
              "Sasaram Road, Chhitni, Rohtas, Bihar - 821305",
              "Dehri-on-Sone, Rohtas, Bihar - 821307"
            ).filter { it.contains(searchQuery, ignoreCase = true) || searchQuery.isBlank() }

            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
              items(matchedLocations) { loc ->
                Card(
                  onClick = {
                    onSelectAddress(loc)
                    onDismiss()
                  },
                  colors = CardDefaults.cardColors(containerColor = GreenLight),
                  shape = RoundedCornerShape(8.dp)
                ) {
                  Row(
                    modifier = Modifier
                      .fillMaxWidth()
                      .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                  ) {
                    Icon(Icons.Default.LocationOn, contentDescription = "Pin", tint = GreenPrimary)
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(text = loc, fontSize = 13.sp, fontWeight = FontWeight.Medium, color = DarkText)
                  }
                }
              }
            }
          }
        }

        else -> {
          // Main Options
          Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            // Use Current Location Option
            Card(
              onClick = {
                val permissionCheck = ContextCompat.checkSelfPermission(
                  context,
                  Manifest.permission.ACCESS_FINE_LOCATION
                )
                if (permissionCheck == PackageManager.PERMISSION_GRANTED) {
                  onSelectAddress("Maliabag, Chhitni, Rohtas, Bihar (GPS)")
                  onDismiss()
                } else {
                  locationPermissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
                }
              },
              colors = CardDefaults.cardColors(containerColor = GreenLight),
              shape = RoundedCornerShape(12.dp)
            ) {
              Row(
                modifier = Modifier
                  .fillMaxWidth()
                  .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically
              ) {
                Icon(Icons.Default.MyLocation, contentDescription = "GPS", tint = GreenPrimary)
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                  Text(text = "Use Current Location", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = GreenDark)
                  Text(text = "Using GPS / Device Location", fontSize = 11.sp, color = Color.Gray)
                }
              }
            }

            // Search Location Option
            Card(
              onClick = { subView = "search" },
              colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
              shape = RoundedCornerShape(12.dp),
              elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
              Row(
                modifier = Modifier
                  .fillMaxWidth()
                  .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically
              ) {
                Icon(Icons.Default.Search, contentDescription = "Search", tint = GreenPrimary)
                Spacer(modifier = Modifier.width(12.dp))
                Text(text = "Search Location or Pincode", fontWeight = FontWeight.SemiBold, fontSize = 14.sp, color = DarkText)
              }
            }

            // Add New Address Option
            Card(
              onClick = { subView = "add" },
              colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
              shape = RoundedCornerShape(12.dp),
              elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
              Row(
                modifier = Modifier
                  .fillMaxWidth()
                  .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically
              ) {
                Icon(Icons.Default.AddLocation, contentDescription = "Add", tint = GreenPrimary)
                Spacer(modifier = Modifier.width(12.dp))
                Text(text = "Add New Delivery Address", fontWeight = FontWeight.SemiBold, fontSize = 14.sp, color = DarkText)
              }
            }

            Spacer(modifier = Modifier.height(4.dp))
            Text(text = "Saved Addresses", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = DarkText)

            LazyColumn(
              verticalArrangement = Arrangement.spacedBy(8.dp),
              modifier = Modifier.height(220.dp)
            ) {
              items(savedAddresses) { addr ->
                val formatted = addr.getFormattedAddress()
                val isSelected = currentSelectedAddress == formatted || currentSelectedAddress.contains(addr.street)
                Card(
                  onClick = {
                    onSelectAddress(formatted)
                    onDismiss()
                  },
                  colors = CardDefaults.cardColors(
                    containerColor = if (isSelected) GreenLight else MaterialTheme.colorScheme.surface
                  ),
                  shape = RoundedCornerShape(10.dp),
                  elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                  Row(
                    modifier = Modifier
                      .fillMaxWidth()
                      .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                  ) {
                    Icon(
                      imageVector = if (isSelected) Icons.Default.RadioButtonChecked else Icons.Default.RadioButtonUnchecked,
                      contentDescription = "Selected",
                      tint = GreenPrimary
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                      Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = addr.fullName, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = DarkText)
                        Spacer(modifier = Modifier.width(8.dp))
                        Surface(
                          color = GreenPrimary,
                          shape = RoundedCornerShape(4.dp)
                        ) {
                          Text(
                            text = addr.addressType,
                            color = Color.White,
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 4.dp, vertical = 1.dp)
                          )
                        }
                      }
                      Spacer(modifier = Modifier.height(2.dp))
                      Text(text = formatted, fontSize = 11.sp, color = Color.Gray, maxLines = 2)
                    }

                    if (!addr.isDefault && savedAddresses.size > 1) {
                      IconButton(
                        onClick = { onDeleteAddress(addr.id) },
                        modifier = Modifier.size(28.dp)
                      ) {
                        Icon(Icons.Default.Delete, contentDescription = "Delete", tint = Color.Red, modifier = Modifier.size(16.dp))
                      }
                    }
                  }
                }
              }
            }
          }
        }
      }
    }
  }
}
