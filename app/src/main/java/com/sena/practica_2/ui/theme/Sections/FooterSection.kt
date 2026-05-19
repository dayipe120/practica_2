package com.sena.practica_2.ui.theme.Sections

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun FooterSection() {

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Color(0xFFE8F7FF),
                RoundedCornerShape(16.dp)
            )
            .padding(20.dp),
        contentAlignment = Alignment.Center
    ) {

        Text(
            text = "Sigue practicando Compose 🚀",
            fontSize = 18.sp
        )
    }
}