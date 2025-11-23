package com.example.travellapp.screens.splashscreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.travellapp.R
import com.example.travellapp.ui.theme.PrimaryColor


@Composable
@Preview
fun SplashScreen (
    onExploreClick: () -> Unit = {}
){
    Box(
        modifier = Modifier.fillMaxSize()
    ){
        Image(
            painter = painterResource(R.drawable.splash),
            contentDescription = "splash_screen",
            modifier= Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
        Column (modifier = Modifier
            .fillMaxSize()
            .padding(top = 30.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ){
            Image(
                painter = painterResource(R.drawable.aspen),
                contentDescription = "header_text",
                )

        }
        Column (
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 50.dp)
                .padding(horizontal = 30.dp),
            verticalArrangement = Arrangement
                .spacedBy(
                    20.dp,
                    Alignment.Bottom
                ),
            ) {
            Text(
                "Plan your",
                fontSize = 30.sp,
                color = Color.White,

                )
            Text(
                "Luxurious Vacation",
                fontSize = 40.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold,
            )
            Button(
                onClick = onExploreClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                ,
                colors = ButtonDefaults.buttonColors(
                    containerColor = PrimaryColor
                )
            ) {
                Text(
                    "Explore",
                    fontSize = 20.sp,
                    color = Color.White
                )
            }
        }
    }
}