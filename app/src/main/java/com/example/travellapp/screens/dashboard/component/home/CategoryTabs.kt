package com.example.travellapp.screens.dashboard.component.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.travellapp.ui.theme.PrimaryColor

val  categories=listOf("Location", "Hotel", "Food", "Adventure", "Action")
@Composable
fun CategoryTabs(
    onCategorySelected: (String) -> Unit
){
    var selectedIndex by remember { mutableIntStateOf(0) }

    val ActiveTabCOlor= Color(0xFFD0E7FF)
    val ActiveTextColor= PrimaryColor
    val InactiveTabColor = Color(0xFFF0F0F0)
    val InactiveTextColor = Color(0xFF606060)

    LazyRow (
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),

    ) {
        itemsIndexed(categories){ index, category ->
            val isSelected = index == selectedIndex
            val backgroundColor= if (isSelected) ActiveTabCOlor else InactiveTabColor
            val textColor = if(isSelected) ActiveTextColor else InactiveTextColor

            Box(
                modifier = Modifier
                    .height(40.dp)
                    .clickable{
                        selectedIndex = index
                        onCategorySelected(category)
                    }
                    .background(
                        color = backgroundColor,
                        shape = RoundedCornerShape(12.dp)
                    )
                    .padding(horizontal = 20.dp),
                contentAlignment = Alignment.Center
            ){
                Text(
                    text = category,
                    color = textColor,
                    fontSize = 14.sp
                )
            }
        }
    }
}