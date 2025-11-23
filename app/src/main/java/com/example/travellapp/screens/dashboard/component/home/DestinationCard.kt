package com.example.travellapp.screens.dashboard.component.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.travellapp.R
import com.example.travellapp.configs.Destination

@Composable
fun DestinationCard(
    destination: Destination,
    onCardClick: () -> Unit
    ){
    Box(
        modifier = Modifier
            .clickable{onCardClick()}
    ){
        Image(
            painter = painterResource(destination.imageResId),
            contentDescription = "Popular Destination Image",
            modifier = Modifier
        )
        Box(
            modifier = Modifier
                .fillMaxSize(0.9f)
                .align(Alignment.BottomCenter)
                .clip(RoundedCornerShape(10.dp))
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.6f)),
                        startY = 0.0f,
                        endY = 300.dp.value
                    )
                )
        )
        Row (
            modifier = Modifier
                .fillMaxSize(1f)
                .align(Alignment.BottomCenter)
                .padding(14.dp),
            verticalAlignment = Alignment.Bottom,
        ){
            Text(
                text = destination.title,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                color = Color.White
            )

        }
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .padding(top = 12.dp)
        ) {
            Icon(
                imageVector = Icons.Filled.Star,
                contentDescription = destination.subtitle,
                tint = Color(0xFFFFC107),
                modifier = Modifier.height(18.dp)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = destination.rating.toString(),
                fontWeight = FontWeight.SemiBold,
                fontSize = 16.sp,
                color = Color.White,
                modifier = Modifier.padding(start = 4.dp)
            )
        }
    }
}