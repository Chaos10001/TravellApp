package com.example.travellapp.screens.dashboard.component.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.travellapp.ui.theme.PrimaryColor
import com.example.travellapp.R
import com.example.travellapp.configs.Destination

@Composable
fun PopularCategory(navController: NavController) {
    val popularDestinations = listOf(
        Destination(1, "Popayan, Colombia", "Historical City", 4.9f, R.drawable.first),
        Destination(2, "Santorini, Greece", "Island Paradise", 4.7f, R.drawable.first),
        Destination(3, "Kyoto, Japan", "Ancient Temples", 4.8f, R.drawable.first),
        Destination(4, "Zermatt, Switzerland", "Alpine Village", 4.6f, R.drawable.first),
        Destination(5, "Machu Picchu, Peru", "Lost City", 4.9f, R.drawable.first),
        Destination(6, "Bali, Indonesia", "Tropical Escape", 4.5f, R.drawable.first),
    )

    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                "Popular ",
                fontWeight = FontWeight.SemiBold,
                color = Color.Black,
                fontSize = 23.sp
            )
            Text(
                "See all",
                fontWeight = FontWeight.Normal,
                color = PrimaryColor,
                fontSize = 15.sp
            )
        }
        Spacer(modifier = Modifier.height(20.dp))

        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            popularDestinations.chunked(2).forEach { rowItems ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    rowItems.forEach { destination ->
                        Box(
                            modifier = Modifier.weight(1f)
                        ) {
                            DestinationCard(
                                destination = destination,
                                onCardClick = {
                                    navController.navigate("travelDetails")
                                }
                            )
                        }
                    }
                    if (rowItems.size == 1) {
                        Box(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}