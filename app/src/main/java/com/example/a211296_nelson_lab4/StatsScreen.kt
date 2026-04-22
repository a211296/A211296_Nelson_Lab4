package com.example.a211296_nelson_lab4

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.graphicsLayer
import com.example.a211296_nelson_lab4.data.RecyclingData

@Composable
fun StatsScreen() {

    var selectedPayment by remember { mutableStateOf("All") }

    val transactionList = listOf(
        RecyclingData("TXN001", "12 Apr 2026", "Plastic", 2.0, 5.0, "TNG"),
        RecyclingData("TXN002", "11 Apr 2026", "Paper", 1.5, 3.0, "Cash"),
        RecyclingData("TXN003", "10 Apr 2026", "Metal", 3.0, 6.0, "TNG")
    )

    val filteredList = transactionList.filter {
        selectedPayment == "All" || it.payment == selectedPayment
    }

    Box(modifier = Modifier.fillMaxSize()) {


        Image(
            painter = painterResource(id = R.drawable.background_baru),
            contentDescription = "background",
            modifier = Modifier
                .matchParentSize()
                .graphicsLayer {
                    scaleX = 1.2f
                    scaleY = 1.2f
                },
            contentScale = ContentScale.Crop
        )


        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)
                )
        )

        Column {


            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {

                listOf("All", "TNG", "Cash").forEach { type ->

                    Button(
                        onClick = { selectedPayment = type },
                        colors = ButtonDefaults.buttonColors(
                            containerColor =
                                if (selectedPayment == type)
                                    MaterialTheme.colorScheme.primary
                                else
                                    MaterialTheme.colorScheme.secondary,
                            contentColor = MaterialTheme.colorScheme.onPrimary
                        )
                    ) {
                        Text(
                            text = type,
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }
            }


            LazyColumn {
                items(filteredList) { item ->
                    TransactionItem(item)
                }
            }
        }
    }
}