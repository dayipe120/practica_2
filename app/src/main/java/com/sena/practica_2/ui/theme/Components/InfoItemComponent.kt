package com.sena.practica_2.ui.theme.Components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun InfoItemComponent(
    icono: String,
    titulo: String,
    descripcion: String
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Text(
            text = icono,
            fontSize = 30.sp
        )

        Spacer(modifier = Modifier.width(12.dp))

        Column(
            modifier = Modifier.weight(1f)
        ) {

            Text(
                text = titulo,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )

            Text(
                text = descripcion,
                fontSize = 14.sp
            )
        }

        Text(
            text = "›",
            fontSize = 30.sp
        )
    }
}