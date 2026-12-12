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
  var district by remember { mutableStateOf("रोहतास (Rohtas)") }
  var state by remember { mutableStateOf("बिहार (Bihar)") }
  var pinCode by remember { mutableStateOf("802211") }
  var addressType by remember { mutableStateOf("Home") }

  val locationPermissionLauncher = rememberLauncherForActivityResult(
    contract = ActivityResultContracts.RequestPermission()
  ) { isGranted ->
    if (isGranted) {
      onSelectAddress("छितनी, मलियाबाग, दावत, रोहतास, बिहार – 802211 (GPS)")
      onDismiss()
    } else {
      onSelectAddress("छितनी, मलियाबाग, दावत, रोहतास, बिहार – 802211")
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
      // Horizontal Top Bar with Title and optional Back button
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          if (subView != "main") {
            IconButton(
              onClick = { subView = "main" },
              modifier = Modifier.size(32.dp)
            ) {
              Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Back", tint = GreenPrimary)
            }
            Spacer(modifier = Modifier.width(8.dp))
          }
          Text(
            text = when (subView) {
              "add" -> "नया डिलीवरी पता जोड़ें (Add New Address)"
              "search" -> "लोकेशन खोजें (Search Location)"
              else -> "डिलीवरी लोकेशन चुनें (Choose Location)"
            },
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            color = DarkText
          )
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
                label = { Text("पूरा नाम (Full Name)") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                singleLine = true
              )
            }
            item {
              OutlinedTextField(
                value = phone,
                onValueChange = { phone = it },
                label = { Text("मोबाइल नंबर (Mobile Number)") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                singleLine = true
              )
            }
            item {
              OutlinedTextField(
                value = houseNumber,
                onValueChange = { houseNumber = it },
                label = { Text("मकान / दुकान संख्या (House / Building No.)") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                singleLine = true
              )
            }
            item {
              OutlinedTextField(
                value = street,
                onValueChange = { street = it },
                label = { Text("गाँव / मोहल्ला / मलियाबाग, छितनी") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                singleLine = true
              )
            }
            item {
              OutlinedTextField(
                value = landmark,
                onValueChange = { landmark = it },
                label = { Text("लैंडमार्क (दावत / Landmark)") },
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
                  label = { Text("शहर / क्षेत्र") },
                  modifier = Modifier.weight(1f),
                  shape = RoundedCornerShape(10.dp),
                  singleLine = true
                )
                OutlinedTextField(
                  value = pinCode,
                  onValueChange = { pinCode = it },
                  label = { Text("PIN कोड (802211)") },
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
                  label = { Text("जिला (Rohtas)") },
                  modifier = Modifier.weight(1f),
                  shape = RoundedCornerShape(10.dp),
                  singleLine = true
                )
                OutlinedTextField(
                  value = state,
                  onValueChange = { state = it },
                  label = { Text("राज्य (Bihar)") },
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
                  if (houseNumber.isNotBlank() && street.isNotBlank()) {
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
                Text("पता सेव करें और यहाँ डिलीवर करें", fontWeight = FontWeight.Bold)
              }
            }
          }
        }

        "search" -> {
          Column {
            OutlinedTextField(
              value = searchQuery,
              onValueChange = { searchQuery = it },
              placeholder = { Text("छितनी, मलियाबाग, दावत, रोहतास खोजें...") },
              leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search", tint = GreenPrimary) },
              modifier = Modifier.fillMaxWidth(),
              shape = RoundedCornerShape(10.dp),
              singleLine = true
            )
            Spacer(modifier = Modifier.height(16.dp))
            // Distinct non-duplicate location options
            val matchedLocations = listOf(
              "छितनी, मलियाबाग, दावत, रोहतास, बिहार – 802211",
              "मलियाबाग मुख्य बाजार, दावत, रोहतास, बिहार – 802211",
              "दावत ब्लॉक, रोहतास, बिहार – 802211",
              "Chhitni, Maliabag, Dawat, Rohtas, Bihar – 802211, India"
            ).distinct().filter { it.contains(searchQuery, ignoreCase = true) || searchQuery.isBlank() }

            LazyColumn(
              verticalArrangement = Arrangement.spacedBy(8.dp),
              modifier = Modifier.height(300.dp)
            ) {
              items(matchedLocations) { loc ->
                Card(
                  onClick = {
                    onSelectAddress(loc)
                    onDismiss()
                  },
                  colors = CardDefaults.cardColors(containerColor = GreenLight),
                  shape = RoundedCornerShape(8.dp),
                  modifier = Modifier.fillMaxWidth()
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
                  onSelectAddress("छितनी, मलियाबाग, दावत, रोहतास, बिहार – 802211 (GPS)")
                  onDismiss()
                } else {
                  locationPermissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
                }
              },
              colors = CardDefaults.cardColors(containerColor = GreenLight),
              shape = RoundedCornerShape(12.dp),
              modifier = Modifier.fillMaxWidth()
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
                  Text(text = "वर्तमान लोकेशन का उपयोग करें (Use Current Location)", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = GreenDark)
                  Text(text = "GPS / Device Location", fontSize = 11.sp, color = Color.Gray)
                }
              }
            }

            // Search Location Option
            Card(
              onClick = { subView = "search" },
              colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
              shape = RoundedCornerShape(12.dp),
              elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
              modifier = Modifier.fillMaxWidth()
            ) {
              Row(
                modifier = Modifier
                  .fillMaxWidth()
                  .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically
              ) {
                Icon(Icons.Default.Search, contentDescription = "Search", tint = GreenPrimary)
                Spacer(modifier = Modifier.width(12.dp))
                Text(text = "लोकेशन या पिनकोड खोजें (Search Location)", fontWeight = FontWeight.SemiBold, fontSize = 14.sp, color = DarkText)
              }
            }

            // Add New Address Option
            Card(
              onClick = { subView = "add" },
              colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
              shape = RoundedCornerShape(12.dp),
              elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
              modifier = Modifier.fillMaxWidth()
            ) {
              Row(
                modifier = Modifier
                  .fillMaxWidth()
                  .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically
              ) {
                Icon(Icons.Default.AddLocation, contentDescription = "Add", tint = GreenPrimary)
                Spacer(modifier = Modifier.width(12.dp))
                Text(text = "नया डिलीवरी पता जोड़ें (Add New Address)", fontWeight = FontWeight.SemiBold, fontSize = 14.sp, color = DarkText)
              }
            }

            Spacer(modifier = Modifier.height(4.dp))
            Text(text = "सहेजे गए पते (Saved Addresses)", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = DarkText)

            LazyColumn(
              verticalArrangement = Arrangement.spacedBy(8.dp),
              modifier = Modifier.height(200.dp)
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
                  elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                  modifier = Modifier.fillMaxWidth()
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
