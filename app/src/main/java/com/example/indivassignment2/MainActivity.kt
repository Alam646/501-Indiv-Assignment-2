package com.example.indivassignment2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.indivassignment2.ui.theme.IndivAssignment2Theme
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            IndivAssignment2Theme {
                // WIP
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    // Optional: you can set a background for the whole surface from the theme
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Let's use a Column to make it easy to add more cards later
                    // and to center the content on the screen.
                    Column(
                        modifier = Modifier.fillMaxSize(), // Column takes up the whole screen
                        horizontalAlignment = Alignment.CenterHorizontally, // Center children horizontally
                        verticalArrangement = Arrangement.Center // Center children vertically
                    ) {
                        // NOW we call your ColorCard!
                        ColorCard(color = Color.Magenta, label = "Magenta Card")
                    }
                }
            }
        }
    }


    @Composable
    fun ColorCard(color: Color, label: String) {
        Box(
            modifier = Modifier
                .size(width = 200.dp, height = 100.dp) // Start with fixed sizing
                .background(color)
                .padding(16.dp), // Padding inside the Box, around the Text
            contentAlignment = Alignment.Center // Center the content
        ) {
            Text(
                text = label,
                fontSize = 16.sp,
                color = Color.Blue //white for now
            )
        }
    }

    @Preview(showBackground = true)
    @Composable
    fun DefaultPreview() {
        IndivAssignment2Theme {
            ColorCard(color = Color.Green, label = "Preview Card")
        }
    }
}