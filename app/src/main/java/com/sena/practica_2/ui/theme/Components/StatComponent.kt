package com.sena.practica_2.ui.theme.Components

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@Composable
fun StatComponent(
    icono: String,
    numero: String,
    texto: String
) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = icono,
            fontSize = 34.sp
        )

        Text(
            text = numero,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = texto,
            fontSize = 16.sp
        )
    }
}