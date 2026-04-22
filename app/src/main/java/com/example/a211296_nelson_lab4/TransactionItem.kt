package com.example.a211296_nelson_lab4

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.a211296_nelson_lab4.data.RecyclingData
import androidx.compose.foundation.Image
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.background
import androidx.compose.ui.graphics.Color
import android.R.attr.scaleY
import android.R.attr.scaleX
import androidx.compose.ui.graphics.graphicsLayer

@Composable
fun TransactionItem(data: RecyclingData) {

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp)
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth(),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White.copy(alpha = 0.9f)
            )
        ) {
            Column(modifier = Modifier.padding(12.dp)) {

                Text("Transaction: ${data.transactionNo}", fontWeight = FontWeight.Bold)
                Text("Date: ${data.date}")
                Text("Category: ${data.category}")
                Text("KG: ${data.kg}")
                Text("RM: ${data.rm}")
                Text("Payment: ${data.payment}")
            }
        }
    }
}