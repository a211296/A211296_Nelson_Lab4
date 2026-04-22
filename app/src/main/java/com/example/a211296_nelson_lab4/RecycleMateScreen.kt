package com.example.a211296_nelson_lab4

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.navigation.NavHostController
import com.example.a211296_nelson_lab4.ui.theme.NotoSansDisplay
import com.example.a211296_nelson_lab4.ui.theme.PlayFairDisplay
import com.example.a211296_nelson_lab4.ui.theme.SairaStencil
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.a211296_nelson_lab4.data.PickupData
import com.example.a211296_nelson_lab4.data.User

@Composable
fun MainScreen(
    navController: NavHostController,
    viewModel: PickupViewModel,
    userViewModel: UserViewModel

) {

    var location by remember { mutableStateOf("") }
    var status by remember { mutableStateOf("Please enter your location ") }
    var showImage by remember { mutableStateOf(false) }
    var showPickupForm by remember { mutableStateOf(false) }
    var selectedCategory by remember { mutableStateOf("") }
    var quantity by remember { mutableStateOf("") }
    var selectedDate by remember { mutableStateOf("") }
    var selectedTime by remember { mutableStateOf("") }
    var selectedSlot by remember { mutableStateOf("") }
    var proofImageUri by remember { mutableStateOf<android.net.Uri?>(null) }
    val imagePicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        proofImageUri = uri
    }

    val ukmColleges = listOf(
        "kolej pendeta za'ba",
        "kolej keris mas",
        "kolej ibrahim yaakub",
        "kolej burhanuddin helmi",
        "kolej aminuddin baki",
        "kolej rahim kajai",
        "kolej ungku omar",
        "kolej tun hussein onn",
        "kolej 13",
        "kolej dato' onn",
        "kolej ibu zain",
        "kolej tun syed nasir",
        "kolej tun dr. ismail"
    )
    val user = userViewModel.user

    Box(
        modifier = Modifier.fillMaxSize()
            .blur(if (showImage) 15.dp else 0.dp)
    ) {
        Image(
            painter = painterResource(id =R.drawable.background_baru),
            contentDescription = "background",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Column(

            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {

            TopSection(
                user = user,
                location = location,
                status = status,
                onLocationChange = { location = it },
                onStatusChange = { status = it },
                onProfileClick= { showImage = true},
                onPickupClick = { showPickupForm = true },
                onRecycleClick = {
                    navController.navigate("features")
                },
                ukmColleges = ukmColleges
            )

            StatsCard()
            FeatureRow()
            HighlightSection()
            EventSection()
            if (showPickupForm) {

                Dialog(onDismissRequest = { showPickupForm = false }) {

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp)
                    ) {

                        Column(modifier = Modifier.padding(16.dp)) {

                            Text("♻️ Request Pickup Form", fontWeight = FontWeight.Bold)

                            Spacer(Modifier.height(10.dp))
                            Text("Matric: ${user?.matric ?: "-"} ")
                            Spacer(Modifier.height(10.dp))
                            Text("Location: $location")

                            Spacer(Modifier.height(10.dp))

                            Text("Category:")

                            val categories = listOf("Plastic", "Paper", "Glass", "Metal")
                            var selectedCategories by remember { mutableStateOf(setOf<String>()) }

                            categories.forEach { category ->
                                Row {
                                    Checkbox(
                                        checked = selectedCategories.contains(category),
                                        onCheckedChange = { isChecked ->
                                            selectedCategories = if (isChecked) {
                                                selectedCategories + category
                                            } else {
                                                selectedCategories - category
                                            }
                                        }
                                    )
                                    Text(category)
                                }
                            }
                            Spacer(Modifier.height(10.dp))

                            TextField(
                                value = quantity,
                                onValueChange = { quantity = it },
                                label = { Text("Estimated KG") }
                            )

                            Text("Select Pickup Slot:", fontWeight = FontWeight.Bold)

                            val slots = listOf(
                                "Monday 10:00 AM",
                                "Wednesday 5:00 PM",
                                "Friday 5:00 PM",
                                "Sunday 12:00 PM"
                            )

                            slots.forEach { slot ->
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    androidx.compose.material3.RadioButton(
                                        selected = selectedSlot == slot,
                                        onClick = { selectedSlot = slot }
                                    )
                                    Text(slot)
                                }
                            }

                            Button(
                                onClick = { imagePicker.launch("image/*") },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Upload Proof Image")
                            }
                            Spacer(Modifier.height(10.dp))

                            Button(
                                onClick = {

                                    val newPickup = PickupData(
                                        categories = selectedCategories.toList(),
                                        kg = quantity,
                                        slot = selectedSlot
                                    )

                                    viewModel.addPickup(newPickup)

                                    showPickupForm = false
                                    status = "✅ Pickup request submitted"

                                },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Confirm")
                            }
                        }
                    }
                }
            }
            if (showImage) {
                Dialog(
                    onDismissRequest = { showImage = false },
                    properties = DialogProperties(usePlatformDefaultWidth = false)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color.Black.copy(alpha = 0.5f))
                            .clickable { showImage = false },
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.irdina),
                            modifier = Modifier
                                .size(320.dp)
                                .clip(CircleShape)
                                .border(4.dp, Color.White, CircleShape),
                            contentScale = ContentScale.Crop,
                            contentDescription = "Profile Big"
                        )
                    }
                }
            }
        }
    }

}


@Composable
fun TopSection(
    user: User?,
    location: String,
    status: String,
    onLocationChange: (String) -> Unit,
    onStatusChange: (String) -> Unit,
    onProfileClick: () -> Unit,
    onPickupClick: () -> Unit,
    ukmColleges: List<String>,
    onRecycleClick: () -> Unit
){

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.primary)
            .padding(top = 2.dp, start = 16.dp, end = 16.dp, bottom = 8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween

        ) {
            Image(
                painter = painterResource(id = R.drawable.irdina),
                contentDescription = "profile",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(55.dp)
                    .clip(CircleShape)
                    .border(2.dp, Color.White, CircleShape)
            )

            Spacer(modifier = Modifier.width(5.dp))
            Text(
                text = "RecycleMate",
                color = MaterialTheme.colorScheme.secondary,
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                fontFamily =SairaStencil,
                modifier = Modifier.weight(1f) )

            Column(
                horizontalAlignment = Alignment.End

            ) {
                TextField(
                    value = location,
                    onValueChange = {

                        onLocationChange(it)

                        if (it.isBlank()) {
                            onStatusChange("Please enter your location",)
                        }
                    },
                    label = { Text("Location",fontWeight = FontWeight.Bold,
                        fontFamily = NotoSansDisplay,) },
                    singleLine = true,
                    shape = RoundedCornerShape(10.dp),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent
                    ),
                    modifier = Modifier
                        .width(110.dp)
                        .height(50.dp)
                )

                Spacer(modifier = Modifier.height(8.dp))

                Button(
                    onClick = {

                        val input = location.lowercase()

                        val result = if (input.isBlank()) {
                            "Please enter your location"
                        } else if (
                            input.contains("kolej pendeta za'ba") ||
                            input.contains("kolej keris mas") ||
                            input.contains("kolej ibrahim yaakub") ||
                            input.contains("kolej burhanuddin helmi") ||
                            input.contains("kolej aminuddin baki") ||
                            input.contains("kolej rahim kajai") ||
                            input.contains("kolej ungku omar") ||
                            input.contains("kolej tun hussein onn") ||
                            input.contains("kolej 13") ||
                            input.contains("kolej dato' onn") ||
                            input.contains("kolej ibu zain") ||
                            input.contains("kolej tun syed nasir") ||
                            input.contains("kolej tun dr. ismail")
                        ) {
                            "♻️ Pickup available at $location"
                        } else {
                            "⚠️ Sorry, we only cover UKM college area."
                        }

                        onStatusChange(result)
                    },
                    modifier = Modifier
                        .width(95.dp)
                        .height(33.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.tertiary,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(
                        "Check",
                        color = MaterialTheme.colorScheme.onSecondary,
                        fontWeight = FontWeight.Bold,
                        fontFamily = NotoSansDisplay,
                    )
                }
            }
        }


        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = "Hi, ${user?.name ?: "User"}.",
            color = MaterialTheme.colorScheme.onPrimary,
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = PlayFairDisplay

        )

        Text(
            text = "Current selected location: $location",
            color = MaterialTheme.colorScheme.onTertiary,
            fontWeight = FontWeight.Bold,
            fontFamily = NotoSansDisplay,
        )

        val statusColor = when {
            status.startsWith("♻️") -> MaterialTheme.colorScheme.secondary
            status.startsWith("⚠️") -> MaterialTheme.colorScheme.error
            status.contains("Please enter") -> MaterialTheme.colorScheme.secondary
            else -> MaterialTheme.colorScheme.secondary
        }

        Text(
            text = status,
            color = statusColor,
            fontWeight = FontWeight.Normal,
            fontFamily = NotoSansDisplay,
        )

        Text(
            text = "Consume wisely, care for tomorrow ♻\uFE0F",
            color = MaterialTheme.colorScheme.onTertiary,
            fontWeight = FontWeight.Normal,
            fontFamily = NotoSansDisplay,
        )

        Spacer(modifier = Modifier.height(13.dp))

        Row {
            Button(
                onClick = {

                    val input = location.lowercase().trim()

                    if (input.isBlank()) {
                        onStatusChange("⚠️ Please enter your location first")
                        return@Button
                    }

                    val isUKM = ukmColleges.any { college ->
                        input.contains(college.lowercase().trim())
                    }

                    if (isUKM) {
                        onStatusChange("✅ UKM area verified. Opening request form...")
                        onPickupClick()
                    } else {
                        onStatusChange("❌ Declined. We only cover UKM area. Go to Recycle Centre.")
                    }
                },
                modifier = Modifier
                    .weight(1f)
                    .height(36.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.onSecondary
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Request Pickup", color = MaterialTheme.colorScheme.primary,fontWeight = FontWeight.Bold,
                    fontFamily = NotoSansDisplay,)
            }

            Spacer(modifier = Modifier.width(8.dp))

            Button(
                onClick = {
                    onRecycleClick()

                },
                modifier = Modifier
                    .weight(1f)
                    .height(36.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.onSecondary
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Recycle Now", color = MaterialTheme.colorScheme.primary,fontWeight = FontWeight.Bold,
                    fontFamily = NotoSansDisplay,)
            }
        }
    }

}
data class RecyclingData(
    val date: String,
    val kg: Double,
    val rm: Double
)
@Composable
fun StatsCard() {

    var expanded by remember { mutableStateOf(false) }

    val dataList = listOf(
        RecyclingData("12 Apr", 2.0, 5.0),
        RecyclingData("11 Apr", 1.5, 3.0),
        RecyclingData("10 Apr", 3.0, 6.0)
    )

    val totalKg = dataList.sumOf { it.kg }
    val totalRm = dataList.sumOf { it.rm }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .animateContentSize(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.6f) //
        ),
        shape = RoundedCornerShape(50.dp),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {

        Column(modifier = Modifier.padding(16.dp)) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.Top
            ) {


                Column(horizontalAlignment = Alignment.CenterHorizontally) {

                    Text("$totalKg KG",fontWeight = FontWeight.Bold,
                        fontFamily = NotoSansDisplay,)
                    Text("Waste prevented",fontWeight = FontWeight.Bold,
                        fontFamily = NotoSansDisplay,)

                    AnimatedVisibility(visible = expanded) {
                        Column {
                            Spacer(modifier = Modifier.height(8.dp))
                            dataList.forEach {
                                Text("${it.date} - ${it.kg}kg",fontWeight = FontWeight.Normal,
                                    fontFamily = NotoSansDisplay,)
                            }
                        }
                    }
                }


                Column(horizontalAlignment = Alignment.CenterHorizontally) {

                    Text("RM $totalRm",fontWeight = FontWeight.Bold,
                        fontFamily = NotoSansDisplay,)
                    Text("Value recovered",fontWeight = FontWeight.Bold,
                        fontFamily = NotoSansDisplay,)

                    AnimatedVisibility(visible = expanded) {
                        Column {
                            Spacer(modifier = Modifier.height(8.dp))
                            dataList.forEach {
                                Text(" ${it.date} - RM${it.rm}",fontWeight = FontWeight.Normal,
                                    fontFamily = NotoSansDisplay,)
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = if (expanded) "▲" else "▼",
                fontSize = 20.sp,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .clickable {
                        expanded = !expanded
                    }
            )
        }
    }
}

@Composable
fun FeatureRow() {

    var expanded by remember { mutableStateOf(false) }

    val featureList = listOf(
        Triple("Recycle Centre", Icons.Default.Place, null),
        Triple("Eco Calculator", Icons.Default.Calculate, null),
        Triple("Connect", null, R.drawable.tng),
        Triple("Feedback", Icons.Default.Email, null),
        Triple("Report", Icons.Default.Warning, null),
        Triple("Bulk Request", Icons.Default.ShoppingCart, null),
        Triple("Event", Icons.Default.DateRange, null)
    )


    val visibleList = if (expanded) featureList else featureList.take(3)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .animateContentSize(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.6f)
        ),
        shape = RoundedCornerShape(50.dp),
        elevation = CardDefaults.cardElevation(0.dp)
    ){

        Column(modifier = Modifier.padding(16.dp)) {

            //GRID STYLE (2 ROW AUTO)
            visibleList.chunked(3).forEach { rowItems ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    rowItems.forEach {
                        FeatureItem(
                            title = it.first,
                            icon = it.second,
                            imageRes = it.third
                        )
                    }
                }
            }

            Text(
                text = if (expanded) "▲" else "▼",
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .clickable {
                        expanded = !expanded
                    }
            )
        }
    }
}

@Composable
fun FeatureItem(title: String, icon: ImageVector? = null, imageRes: Int? = null) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(8.dp)) {

        if (imageRes != null) {
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = title,
                modifier = Modifier
                    .size(28.dp)
            )
        } else if (icon != null) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = MaterialTheme.colorScheme.onSurface
            )
        }

        Text(
            text = title,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurface,
            fontFamily = NotoSansDisplay,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
fun HighlightSection() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text(
            text = "Highlight",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.tertiary,
            fontWeight = FontWeight.Bold,
            fontFamily = NotoSansDisplay,
        )
        Spacer(modifier = Modifier.height(4.dp))


        Row(
            modifier = Modifier
                .horizontalScroll(rememberScrollState())
        ) {
            PosterItem(R.drawable.posters2)
            PosterItem(R.drawable.posters1)

        }
    }
}

@Composable
fun PosterItem(imageRes: Int) {
    Card(
        modifier = Modifier
            .padding(end = 8.dp)
            .width(250.dp)
            .height(180.dp),
        border =BorderStroke(2.dp, MaterialTheme.colorScheme.primary)
    ) {
        Image(
            painter = painterResource(id = imageRes),
            contentDescription = "Poster",
            contentScale = ContentScale.Crop
        )
    }
}

@Composable
fun EventSection() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text(
            text = "Events",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.tertiary,
            fontWeight = FontWeight.Bold,
            fontFamily = NotoSansDisplay,
        )
        Spacer(modifier = Modifier.height(4.dp))

        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState())
        ) {
            EventItem(R.drawable.event1)
            EventItem(R.drawable.event2)
            EventItem(R.drawable.event3)
        }
    }
}

@Composable
fun EventItem(imageRes: Int) {
    Card(
        modifier = Modifier
            .padding(end = 8.dp)
            .width(250.dp)
            .height(180.dp),
        border = BorderStroke(2.dp, MaterialTheme.colorScheme.primary)
    ) {
        Image(
            painter = painterResource(id = imageRes),
            contentDescription = "Event Poster",
            contentScale = ContentScale.Crop
        )
    }
}

@Composable
fun BottomNav(navController: NavHostController) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.primary)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            modifier = Modifier.weight(1f),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.clickable {
                    navController.navigate("home")
                }
            ) {
                Icon(
                    Icons.Default.Home,
                    contentDescription = "Home",
                    modifier = Modifier.size(18.dp)
                )
                Text("Home", color = MaterialTheme.colorScheme.onTertiary,fontWeight = FontWeight.Normal,
                    fontFamily = NotoSansDisplay,)
            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.clickable {
                    navController.navigate("features")
                }
            ) {
                Icon(
                    Icons.Default.Add,
                    contentDescription = "Scan",
                    modifier = Modifier.size(18.dp)
                )
                Text("Scan", color = MaterialTheme.colorScheme.onTertiary,fontWeight = FontWeight.Normal,
                    fontFamily = NotoSansDisplay,)
            }
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.clickable {
                navController.navigate("pickup_status")
            }) {
            Image(
                painter = painterResource(id = R.drawable.recyclemate_logo__1_),
                contentDescription = "Logo",
                modifier = Modifier
                    .size(70.dp)
                    .clip(CircleShape)
            )
        }
        Row(
            modifier = Modifier.weight(1f),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.clickable {
                    navController.navigate("stats")
                }
            ) {
                Icon(
                    Icons.Default.List,
                    contentDescription = "Transactions",
                    modifier = Modifier.size(18.dp)
                )
                Text("Transactions", color = MaterialTheme.colorScheme.onTertiary,fontWeight = FontWeight.Normal,
                    fontFamily = NotoSansDisplay,)
            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.clickable {
                    navController.navigate("profile")
                }
            ) {
                Icon(
                    Icons.Default.Person,
                    contentDescription = "Profile",
                    modifier = Modifier.size(18.dp)
                )
                Text("Profile", color = MaterialTheme.colorScheme.onTertiary,fontWeight = FontWeight.Normal,
                    fontFamily = NotoSansDisplay,)
            }
        }
    }
}
