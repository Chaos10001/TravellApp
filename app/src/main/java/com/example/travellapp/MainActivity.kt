package com.example.travellapp

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.travellapp.naviagtion.NavGraph
import com.example.travellapp.ui.theme.TravellAppTheme

class MainActivity : ComponentActivity() {
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TravellAppTheme {
                Scaffold { paddingValues ->
                    Column(modifier = Modifier
                        .padding(paddingValues)
                    ) {
                        NavGraph()
                    }
                }
            }
        }
    }
}
