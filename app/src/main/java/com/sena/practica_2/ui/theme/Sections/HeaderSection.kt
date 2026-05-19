package com.sena.practica_2.ui.theme.Sections


import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@Composable
fun HeaderSection() {

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {

        Text(
            text = "🔔",
            fontSize = 30.sp
        )

        Text(
            text = "Dashboard Estudiantil",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "👤",
            fontSize = 30.sp
        )
    }
}