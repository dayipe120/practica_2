package com.sena.practica_2.ui.theme.Screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.sena.practica_2.ui.theme.Sections.*

@Composable
fun DashboardScreen() {

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFFF5F7FF)
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
        ) {

            HeaderSection()

            Spacer(modifier = Modifier.height(20.dp))

            WelcomeSection()

            Spacer(modifier = Modifier.height(20.dp))

            StatsSection()

            Spacer(modifier = Modifier.height(20.dp))

            InfoSection()

            Spacer(modifier = Modifier.height(20.dp))

            FooterSection()
        }
    }
}